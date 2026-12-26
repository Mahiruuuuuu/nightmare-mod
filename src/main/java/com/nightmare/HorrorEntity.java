package com.nightmare;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class HorrorEntity extends Monster {
	private static final EntityDataAccessor<Boolean> CASTING =
			SynchedEntityData.defineId(HorrorEntity.class, EntityDataSerializers.BOOLEAN);

	private final Kind kind;
	private int cooldown = 80;
	private int castTicks;

	public HorrorEntity(EntityType<? extends HorrorEntity> type, Level level, Kind kind) {
		super(type, level);
		this.kind = kind;
	}

	public Kind kind() {
		return kind;
	}

	public boolean isCasting() {
		return entityData.get(CASTING);
	}

	public static AttributeSupplier.Builder attributes(Kind kind) {
		return Monster.createMonsterAttributes()
				.add(Attributes.MAX_HEALTH, kind.health)
				.add(Attributes.ATTACK_DAMAGE, kind.damage)
				.add(Attributes.MOVEMENT_SPEED, kind.speed)
				.add(Attributes.SCALE, kind.scale)
				.add(Attributes.FOLLOW_RANGE, 48.0)
				.add(Attributes.STEP_HEIGHT, 1.0);
	}

	@Override
	protected void defineSynchedData(SynchedEntityData.Builder builder) {
		super.defineSynchedData(builder);
		builder.define(CASTING, false);
	}

	@Override
	protected void registerGoals() {
		goalSelector.addGoal(0, new FloatGoal(this));
		goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.0, true));
		goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.7));
		goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 32.0F));
		goalSelector.addGoal(7, new RandomLookAroundGoal(this));
		targetSelector.addGoal(1, new HurtByTargetGoal(this));
		targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
	}

	@Override
	public boolean onClimbable() {
		boolean climber = kind == Kind.SPIDER_HEAD || kind == Kind.HAND;
		return (climber && horizontalCollision) || super.onClimbable();
	}

	private boolean isWatched() {
		for (Player player : level().players()) {
			if (player.isSpectator() || distanceToSqr(player) > 48 * 48) continue;
			Vec3 to = getEyePosition().subtract(player.getEyePosition()).normalize();
			if (player.getViewVector(1.0F).dot(to) > 0.6 && player.hasLineOfSight(this)) return true;
		}
		return false;
	}

	@Override
	protected void customServerAiStep(ServerLevel level) {
		super.customServerAiStep(level);

		if (level.getDifficulty() == Difficulty.PEACEFUL) {
			discard();
			return;
		}

		// The Watcher freezes while someone is looking at it.
		if (kind == Kind.WATCHER) {
			getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(isWatched() ? 0.0 : kind.speed);
		}

		if (castTicks > 0 && --castTicks == 0) entityData.set(CASTING, false);
		if (cooldown > 0) {
			cooldown--;
			return;
		}

		LivingEntity target = getTarget();
		if (target == null || !target.isAlive() || distanceTo(target) > 24) return;
		if (useSkill(level, target, distanceTo(target))) {
			entityData.set(CASTING, true);
			castTicks = 25;
		}
	}

	private boolean useSkill(ServerLevel level, LivingEntity target, float distance) {
		Vec3 toward = target.position().subtract(position()).normalize();

		switch (kind) {
			case WATCHER -> {
				if (!hasLineOfSight(target)) return false;
				effect(target, new MobEffectInstance(MobEffects.DARKNESS, 120, 0));
				sound(level, Nightmare.WHISPER, 0.8F);
				cooldown = 220;
			}
			case SPIDER_HEAD -> {
				if (distance > 10 || !onGround()) return false;
				setDeltaMovement(toward.x * 1.1, 0.5, toward.z * 1.1);
				hurtMarked = true;
				sound(level, Nightmare.GIGGLE, 0.7F);
				cooldown = 80;
			}
			case BRIDE -> {
				if (distance > 9) return false;
				sound(level, Nightmare.SCREAM, 1.0F);
				particles(level, ParticleTypes.SONIC_BOOM, this, 1);
				effect(target, new MobEffectInstance(MobEffects.NAUSEA, 160, 0));
				effect(target, new MobEffectInstance(MobEffects.WEAKNESS, 140, 0));
				shove(target, toward.x * 1.2, 0.4, toward.z * 1.2);
				cooldown = 200;
			}
			case BUTCHER -> {
				// Chain hook: drag the victim in.
				if (distance < 5 || distance > 16 || !hasLineOfSight(target)) return false;
				shove(target, -toward.x * 1.6, 0.35, -toward.z * 1.6);
				effect(target, new MobEffectInstance(MobEffects.SLOWNESS, 60, 2));
				sound(level, Nightmare.GROWL, 0.6F);
				cooldown = 140;
			}
			case DEVOURER -> {
				if (distance > 14 || !onGround()) return false;
				setDeltaMovement(toward.x * 1.5, 0.3, toward.z * 1.5);
				hurtMarked = true;
				sound(level, Nightmare.GROWL, 1.4F);
				cooldown = 100;
			}
			case SHADOW -> {
				// Appear right behind the victim.
				Vec3 look = target.getViewVector(1.0F);
				Vec3 behind = target.position().subtract(look.x * 2.0, 0, look.z * 2.0);
				particles(level, ParticleTypes.LARGE_SMOKE, this, 30);
				if (!randomTeleport(behind.x, target.getY(), behind.z, false)) return false;
				effect(target, new MobEffectInstance(MobEffects.BLINDNESS, 50, 0));
				sound(level, Nightmare.WHISPER, 1.3F);
				cooldown = 160;
			}
			case BROOD -> {
				for (int i = 0; i < 2; i++) spawnHand(level);
				sound(level, Nightmare.SCREAM, 0.5F);
				cooldown = 260;
			}
			case HAND -> {
				if (distance > 5 || !onGround()) return false;
				setDeltaMovement(toward.x * 0.7, 0.55, toward.z * 0.7);
				hurtMarked = true;
				cooldown = 50;
			}
			case DEMON -> {
				sound(level, Nightmare.SCREAM, 0.6F);
				int roll = random.nextInt(3);
				if (roll == 0) {
					effect(target, new MobEffectInstance(MobEffects.LEVITATION, 40, 2));
					effect(target, new MobEffectInstance(MobEffects.DARKNESS, 140, 0));
				} else if (roll == 1) {
					effect(target, new MobEffectInstance(MobEffects.WITHER, 100, 1));
					particles(level, ParticleTypes.SOUL, target, 40);
				} else {
					for (int i = 0; i < 4; i++) spawnHand(level);
				}
				cooldown = 120;
			}
		}
		return true;
	}

	@Override
	public boolean doHurtTarget(ServerLevel level, Entity target) {
		if (kind == Kind.WATCHER && isWatched()) return false;
		boolean hit = super.doHurtTarget(level, target);
		if (hit && target instanceof LivingEntity victim) {
			particles(level, ParticleTypes.DAMAGE_INDICATOR, victim, 8);
			if (kind == Kind.SPIDER_HEAD) effect(victim, new MobEffectInstance(MobEffects.POISON, 80, 0));
			if (kind == Kind.DEVOURER) heal(8.0F);
			if (kind == Kind.BUTCHER) effect(victim, new MobEffectInstance(MobEffects.SLOWNESS, 60, 1));
			if (victim instanceof ServerPlayer) sound(level, Nightmare.JUMPSCARE, 1.0F);
		}
		return hit;
	}

	@Override
	public void die(DamageSource source) {
		super.die(source);
		// The Brood Mother bursts into crawling hands.
		if (kind == Kind.BROOD && level() instanceof ServerLevel server) {
			for (int i = 0; i < 4; i++) spawnHand(server);
		}
	}

	private void spawnHand(ServerLevel level) {
		int nearby = level.getEntitiesOfClass(HorrorEntity.class, getBoundingBox().inflate(16),
				e -> e.kind == Kind.HAND).size();
		if (nearby >= 8) return;
		Nightmare.TYPES.get(Kind.HAND).spawn(level, blockPosition(), EntitySpawnReason.EVENT);
	}

	private void effect(LivingEntity target, MobEffectInstance instance) {
		target.addEffect(instance, this);
	}

	private void shove(LivingEntity target, double x, double y, double z) {
		target.push(x, y, z);
		target.hurtMarked = true;
	}

	private void sound(ServerLevel level, SoundEvent event, float pitch) {
		level.playSound(null, getX(), getY(), getZ(), event, SoundSource.HOSTILE, 1.5F, pitch);
	}

	private void particles(ServerLevel level, net.minecraft.core.particles.SimpleParticleType type, Entity at, int count) {
		level.sendParticles(type, at.getX(), at.getY() + 1.0, at.getZ(), count, 0.4, 0.6, 0.4, 0.02);
	}

	@Override
	protected SoundEvent getAmbientSound() {
		return switch (kind) {
			case WATCHER, SHADOW -> Nightmare.WHISPER;
			case BRIDE, SPIDER_HEAD -> Nightmare.GIGGLE;
			default -> Nightmare.GROWL;
		};
	}

	@Override
	protected SoundEvent getHurtSound(DamageSource source) {
		return Nightmare.GROWL;
	}

	@Override
	protected SoundEvent getDeathSound() {
		return Nightmare.SCREAM;
	}

	@Override
	public int getAmbientSoundInterval() {
		return 160;
	}

	@Override
	public float getVoicePitch() {
		return switch (kind) {
			case HAND -> 1.8F;
			case DEMON, BUTCHER -> 0.6F;
			default -> 0.8F + random.nextFloat() * 0.3F;
		};
	}
}
