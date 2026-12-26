package com.nightmare.client;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

import com.nightmare.HorrorEntity;
import com.nightmare.Kind;
import com.nightmare.Nightmare;

public class HorrorRenderer extends MobRenderer<HorrorEntity, HorrorRenderState, HorrorModel> {
	private final Identifier texture;

	public HorrorRenderer(EntityRendererProvider.Context context, Kind kind) {
		super(context, new HorrorModel(context.bakeLayer(NightmareClient.LAYERS.get(kind)), kind), kind.width * 0.6F);
		this.texture = Nightmare.id("textures/entity/" + kind.id + ".png");
		RenderType eyes = RenderTypes.eyes(Nightmare.id("textures/entity/" + kind.id + "_eyes.png"));
		this.addLayer(new EyesLayer<HorrorRenderState, HorrorModel>(this) {
			@Override
			public RenderType renderType() {
				return eyes;
			}
		});
	}

	@Override
	public HorrorRenderState createRenderState() {
		return new HorrorRenderState();
	}

	@Override
	public void extractRenderState(HorrorEntity entity, HorrorRenderState state, float partialTick) {
		super.extractRenderState(entity, state, partialTick);
		state.casting = entity.isCasting();
	}

	@Override
	public Identifier getTextureLocation(HorrorRenderState state) {
		return texture;
	}
}
