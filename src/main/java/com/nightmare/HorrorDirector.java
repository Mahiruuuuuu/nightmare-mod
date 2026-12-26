package com.nightmare;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Difficulty;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.Heightmap;

/** Controls spawning, ambience and blood moons. */
public class HorrorDirector {
	private int ticks;
	private int nights;
	private boolean wasDark;
	private boolean bloodMoon;

	public void tick(MinecraftServer server) {
		if (++ticks % 20 != 0) return;
		ServerLevel overworld = server.overworld();
		boolean dark = overworld.isDarkOutside();

		if (dark && !wasDark) {
			// Every third night is a blood moon.
			bloodMoon = ++nights % 3 == 0 && overworld.getDifficulty() != Difficulty.PEACEFUL;
			if (bloodMoon) startBloodMoon(server);
		}
		if (!dark) bloodMoon = false;
		wasDark = dark;

		for (ServerPlayer player : server.getPlayerList().getPlayers()) {
			ServerLevel level = player.level();
			if (player.isSpectator() || level.dimension() != Level.OVERWORLD) continue;
			boolean scary = dark || level.getMaxLocalRawBrightness(player.blockPosition()) <= 7;
			if (!scary) continue;
			ambience(level, player);
			if (ticks % 100 == 0 && level.getDifficulty() != Difficulty.PEACEFUL) trySpawn(level, player);
		}
	}

	private void startBloodMoon(MinecraftServer server) {
		for (ServerPlayer player : server.getPlayerList().getPlayers()) {
			player.sendSystemMessage(Component.literal("§4§lTrăng máu đã lên... Đừng quay đầu lại."));
			ServerLevel level = player.level();
			if (level.dimension() != Level.OVERWORLD) continue;
			level.playSound(null, player.getX(), player.getY(), player.getZ(), Nightmare.SCREAM, SoundSource.AMBIENT, 2.0F, 0.4F);
		}
		for (ServerPlayer player : server.getPlayerList().getPlayers()) {
			if (player.level().dimension() == Level.OVERWORLD && spawnNear(player.level(), player, Kind.DEMON)) break;
		}
	}

	private void ambience(ServerLevel level, ServerPlayer player) {
		RandomSource random = level.getRandom();
		level.sendParticles(bloodMoon ? ParticleTypes.SOUL : ParticleTypes.ASH,
				player.getX(), player.getY() + 1, player.getZ(), bloodMoon ? 6 : 40, 8, 3, 8, 0.01);

		if (random.nextInt(25) == 0) {
			var sound = random.nextBoolean() ? Nightmare.DRONE : Nightmare.WHISPER;
			level.playSound(null, player.getX() + random.nextInt(17) - 8, player.getY(),
					player.getZ() + random.nextInt(17) - 8, sound, SoundSource.AMBIENT, 1.0F, 0.6F + random.nextFloat() * 0.5F);
		}
		if (random.nextInt(90) == 0) {
			player.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 100, 0));
		}
	}

	private void trySpawn(ServerLevel level, ServerPlayer player) {
		int limit = bloodMoon ? 7 : 3;
		int count = level.getEntitiesOfClass(HorrorEntity.class, player.getBoundingBox().inflate(64)).size();
		if (count >= limit || level.getRandom().nextInt(bloodMoon ? 2 : 4) != 0) return;

		// Everything except the hand and the boss spawns naturally.
		Kind[] pool = {Kind.WATCHER, Kind.SPIDER_HEAD, Kind.BRIDE, Kind.BUTCHER, Kind.DEVOURER, Kind.SHADOW, Kind.BROOD};
		spawnNear(level, player, pool[level.getRandom().nextInt(pool.length)]);
	}

	private boolean spawnNear(ServerLevel level, ServerPlayer player, Kind kind) {
		RandomSource random = level.getRandom();
		EntityType<HorrorEntity> type = Nightmare.TYPES.get(kind);
		boolean surface = level.canSeeSky(player.blockPosition());

		for (int attempt = 0; attempt < 30; attempt++) {
			double angle = random.nextDouble() * Math.PI * 2;
			double range = 18 + random.nextInt(14);
			BlockPos pos = BlockPos.containing(player.getX() + Math.cos(angle) * range,
					player.getY() + (surface ? 0 : random.nextInt(9) - 4),
					player.getZ() + Math.sin(angle) * range);
			if (!level.hasChunkAt(pos)) continue;
			if (surface) pos = level.getHeightmapPos(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, pos);

			if (!level.getBlockState(pos.below()).isFaceSturdy(level, pos.below(), Direction.UP)) continue;
			if (level.getMaxLocalRawBrightness(pos) > 7) continue;
			if (!level.getFluidState(pos).isEmpty()) continue;
			if (!level.noCollision(type.getSpawnAABB(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5))) continue;

			return type.spawn(level, pos, EntitySpawnReason.EVENT) != null;
		}
		return false;
	}
}
