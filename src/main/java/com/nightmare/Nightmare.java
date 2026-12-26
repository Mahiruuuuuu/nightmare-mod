package com.nightmare;

import java.util.EnumMap;
import java.util.Map;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;

public class Nightmare implements ModInitializer {
	public static final String ID = "nightmare";
	public static final Map<Kind, EntityType<HorrorEntity>> TYPES = new EnumMap<>(Kind.class);

	public static final SoundEvent HEARTBEAT = sound("heartbeat");
	public static final SoundEvent WHISPER = sound("whisper");
	public static final SoundEvent SCREAM = sound("scream");
	public static final SoundEvent GROWL = sound("growl");
	public static final SoundEvent GIGGLE = sound("giggle");
	public static final SoundEvent JUMPSCARE = sound("jumpscare");
	public static final SoundEvent DRONE = sound("drone");

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(ID, path);
	}

	private static SoundEvent sound(String name) {
		return Registry.register(BuiltInRegistries.SOUND_EVENT, id(name), SoundEvent.createVariableRangeEvent(id(name)));
	}

	@Override
	public void onInitialize() {
		for (Kind kind : Kind.values()) {
			ResourceKey<EntityType<?>> key = ResourceKey.create(Registries.ENTITY_TYPE, id(kind.id));
			EntityType<HorrorEntity> type = EntityType.Builder
					.<HorrorEntity>of((t, level) -> new HorrorEntity(t, level, kind), MobCategory.MONSTER)
					.sized(kind.width, kind.height)
					.clientTrackingRange(8)
					.build(key);
			Registry.register(BuiltInRegistries.ENTITY_TYPE, key, type);
			FabricDefaultAttributeRegistry.register(type, HorrorEntity.attributes(kind));
			TYPES.put(kind, type);
		}

		ServerTickEvents.END_SERVER_TICK.register(new HorrorDirector()::tick);
	}
}
