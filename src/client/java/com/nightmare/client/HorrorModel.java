package com.nightmare.client;

import java.util.LinkedHashMap;
import java.util.Map;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

import com.nightmare.Kind;

public class HorrorModel extends EntityModel<HorrorRenderState> {
	private final Map<String, ModelPart> parts = new LinkedHashMap<>();
	private final Kind kind;

	public HorrorModel(ModelPart root, Kind kind) {
		super(root);
		this.kind = kind;
		for (String name : Meshes.parts(kind)) parts.put(name, root.getChild(name));
	}

	@Override
	public void setupAnim(HorrorRenderState state) {
		super.setupAnim(state);
		float age = state.ageInTicks;
		float walk = state.walkAnimationPos * 0.66F;
		float power = state.walkAnimationSpeed;
		int i = 0;

		for (Map.Entry<String, ModelPart> entry : parts.entrySet()) {
			String name = entry.getKey();
			ModelPart part = entry.getValue();
			float side = (i++ % 2 == 0) ? 1.0F : -1.0F;

			if (name.equals("head")) {
				part.yRot += state.yRot * Mth.DEG_TO_RAD;
				part.xRot += state.xRot * Mth.DEG_TO_RAD;
				// Sudden neck twitches.
				if (Mth.sin(age * 0.11F) > 0.93F) part.zRot += Mth.sin(age * 2.7F) * 0.6F;
				if (kind == Kind.DEVOURER && state.casting) part.xRot -= 0.6F;
			} else if (name.startsWith("leg")) {
				part.xRot += Mth.cos(walk + (side > 0 ? 0 : Mth.PI)) * 1.1F * power;
			} else if (name.startsWith("arm")) {
				part.xRot += Mth.cos(walk + (side > 0 ? Mth.PI : 0)) * power + Mth.sin(age * 0.09F + i) * 0.12F;
				if (state.casting) part.xRot -= 2.0F;
			} else if (name.equals("jaw")) {
				part.xRot += Mth.abs(Mth.sin(age * (state.casting ? 0.9F : 0.15F))) * 0.5F;
			} else if (name.startsWith("tentacle") || name.startsWith("hair")) {
				part.xRot += Mth.sin(age * 0.15F + i) * 0.25F;
			} else if (name.startsWith("wing")) {
				part.yRot += Mth.sin(age * 0.2F) * 0.4F * side;
			} else if (name.startsWith("sac")) {
				part.xScale = part.yScale = part.zScale = 1.0F + Mth.sin(age * 0.2F + i) * 0.12F;
			}
		}
	}
}
