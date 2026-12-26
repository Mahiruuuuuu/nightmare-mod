package com.nightmare.client;

import java.util.EnumMap;
import java.util.Map;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;

import com.nightmare.HorrorEntity;
import com.nightmare.Kind;
import com.nightmare.Nightmare;

public class NightmareClient implements ClientModInitializer {
	public static final Map<Kind, ModelLayerLocation> LAYERS = new EnumMap<>(Kind.class);

	private double nearest = 999;
	private boolean bossNear;
	private int heartTimer;
	private int scareTicks;
	private int scareCooldown;

	@Override
	public void onInitializeClient() {
		for (Kind kind : Kind.values()) {
			ModelLayerLocation layer = new ModelLayerLocation(Nightmare.id(kind.id), "main");
			LAYERS.put(kind, layer);
			ModelLayerRegistry.registerModelLayer(layer, () -> Meshes.create(kind));
			EntityRenderers.register(Nightmare.TYPES.get(kind), context -> new HorrorRenderer(context, kind));
		}
		ClientTickEvents.END_CLIENT_TICK.register(this::tick);
		HudElementRegistry.attachElementBefore(VanillaHudElements.CHAT, Nightmare.id("horror_overlay"), this::overlay);
	}

	private void tick(Minecraft client) {
		if (client.player == null || client.level == null) {
			nearest = 999;
			scareTicks = 0;
			return;
		}
		nearest = 999;
		bossNear = false;
		for (Entity entity : client.level.entitiesForRendering()) {
			if (!(entity instanceof HorrorEntity horror) || !horror.isAlive()) continue;
			double distance = client.player.distanceTo(horror);
			nearest = Math.min(nearest, distance);
			if (horror.kind() == Kind.DEMON && distance < 64) bossNear = true;
		}

		// The heartbeat speeds up as something gets closer.
		if (nearest < 20 && --heartTimer <= 0) {
			client.player.playSound(Nightmare.HEARTBEAT, 1.0F, 1.0F);
			heartTimer = 10 + (int) nearest;
		}

		if (scareTicks > 0) scareTicks--;
		if (scareCooldown > 0) scareCooldown--;
		if (client.player.hurtTime > 0 && nearest < 4 && scareCooldown == 0) {
			scareTicks = 12;
			scareCooldown = 600;
		}
	}

	private void overlay(GuiGraphicsExtractor graphics, DeltaTracker delta) {
		Minecraft client = Minecraft.getInstance();
		if (client.player == null) return;
		int width = graphics.guiWidth();
		int height = graphics.guiHeight();

		if (bossNear) graphics.fill(0, 0, width, height, 0x38700000);
		full(graphics, Nightmare.id("textures/gui/vignette.png"), width, height);
		if (nearest < 10) full(graphics, Nightmare.id("textures/gui/vignette.png"), width, height);

		if (scareTicks > 0) {
			graphics.fill(0, 0, width, height, 0xC0000000);
			int size = height;
			graphics.blit(RenderPipelines.GUI_TEXTURED, Nightmare.id("textures/gui/jumpscare.png"),
					(width - size) / 2, 0, 0, 0, size, size, size, size);
		}
	}

	private static void full(GuiGraphicsExtractor graphics, Identifier texture, int width, int height) {
		graphics.blit(RenderPipelines.GUI_TEXTURED, texture, 0, 0, 0, 0, width, height, width, height);
	}
}
