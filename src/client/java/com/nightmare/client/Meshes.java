package com.nightmare.client;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

import com.nightmare.Kind;

public final class Meshes {
	private Meshes() { }

	public static LayerDefinition create(Kind kind) {
		return switch (kind) {
			case WATCHER -> watcher();
			case SPIDER_HEAD -> spider_head();
			case BRIDE -> bride();
			case BUTCHER -> butcher();
			case DEVOURER -> devourer();
			case SHADOW -> shadow();
			case BROOD -> brood();
			case HAND -> hand();
			case DEMON -> demon();
		};
	}

	public static String[] parts(Kind kind) {
		return switch (kind) {
			case WATCHER -> new String[] {"head", "body", "arm_l", "arm_r", "leg_l", "leg_r"};
			case SPIDER_HEAD -> new String[] {"body", "head", "leg_l0", "leg_l1", "leg_l2", "leg_l3", "leg_r0", "leg_r1", "leg_r2", "leg_r3"};
			case BRIDE -> new String[] {"head", "hair_b", "hair_l", "hair_r", "body", "dress", "arm_l", "arm_r"};
			case BUTCHER -> new String[] {"head", "body", "arm_l", "arm_r", "leg_l", "leg_r"};
			case DEVOURER -> new String[] {"head", "jaw", "leg_l", "leg_r", "arm_l", "arm_r"};
			case SHADOW -> new String[] {"head", "body", "arm_l", "arm_r", "tentacle_0", "tentacle_1", "tentacle_2", "tentacle_3"};
			case BROOD -> new String[] {"head", "body", "sac_a", "sac_b", "arm_l", "arm_r", "leg_l", "leg_r"};
			case HAND -> new String[] {"head", "wrist", "leg_0", "leg_1", "leg_2", "leg_3", "leg_t"};
			case DEMON -> new String[] {"head", "horn_l", "horn_r", "body", "arm_l", "arm_r", "arm_l2", "arm_r2", "leg_l", "leg_r", "wing_l", "wing_r"};
		};
	}

	public static LayerDefinition watcher() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-3F, -9F, -3F, 6F, 9F, 6F),
			PartPose.offsetAndRotation(0F, -20F, 0F, 0F, 0F, 0F));
		root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(12, 58).addBox(-3F, 0F, -2F, 6F, 22F, 4F),
			PartPose.offsetAndRotation(0F, -20F, 0F, 0F, 0F, 0F));
		root.addOrReplaceChild("arm_l", CubeListBuilder.create().texOffs(58, 47).addBox(-1.0F, 0F, -1.0F, 2F, 34F, 2F),
			PartPose.offsetAndRotation(-4.5F, -19F, 0F, 0F, 0F, 0F));
		root.addOrReplaceChild("arm_r", CubeListBuilder.create().texOffs(96, 80).addBox(-1.0F, 0F, -1.0F, 2F, 34F, 2F),
			PartPose.offsetAndRotation(4.5F, -19F, 0F, 0F, 0F, 0F));
		root.addOrReplaceChild("leg_l", CubeListBuilder.create().texOffs(49, 60).addBox(-1.0F, 0F, -1.0F, 2F, 22F, 2F),
			PartPose.offsetAndRotation(-2F, 2F, 0F, 0F, 0F, 0F));
		root.addOrReplaceChild("leg_r", CubeListBuilder.create().texOffs(91, 79).addBox(-1.0F, 0F, -1.0F, 2F, 22F, 2F),
			PartPose.offsetAndRotation(2F, 2F, 0F, 0F, 0F, 0F));
		return LayerDefinition.create(mesh, 128, 128);
	}

	public static LayerDefinition spider_head() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(75, 92).addBox(-5F, -4F, -4F, 10F, 8F, 12F),
			PartPose.offsetAndRotation(0F, 16F, 4F, 0F, 0F, 0F));
		root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4F, -8F, -4F, 8F, 8F, 8F),
			PartPose.offsetAndRotation(0F, 16F, -1F, 0F, 0F, 0F));
		root.addOrReplaceChild("leg_l0", CubeListBuilder.create().texOffs(67, 51).addBox(0F, -1F, -1F, 13F, 2F, 2F),
			PartPose.offsetAndRotation(5F, 16F, -2F, 0F, 0.6F, 0.55F));
		root.addOrReplaceChild("leg_l1", CubeListBuilder.create().texOffs(76, 77).addBox(0F, -1F, -1F, 13F, 2F, 2F),
			PartPose.offsetAndRotation(5F, 16F, 2F, 0F, 0.19999999999999996F, 0.55F));
		root.addOrReplaceChild("leg_l2", CubeListBuilder.create().texOffs(71, 116).addBox(0F, -1F, -1F, 13F, 2F, 2F),
			PartPose.offsetAndRotation(5F, 16F, 6F, 0F, -0.20000000000000007F, 0.55F));
		root.addOrReplaceChild("leg_l3", CubeListBuilder.create().texOffs(89, 62).addBox(0F, -1F, -1F, 13F, 2F, 2F),
			PartPose.offsetAndRotation(5F, 16F, 10F, 0F, -0.6000000000000002F, 0.55F));
		root.addOrReplaceChild("leg_r0", CubeListBuilder.create().texOffs(68, 109).addBox(-13F, -1F, -1F, 13F, 2F, 2F),
			PartPose.offsetAndRotation(-5F, 16F, -2F, 0F, -0.6F, -0.55F));
		root.addOrReplaceChild("leg_r1", CubeListBuilder.create().texOffs(50, 115).addBox(-13F, -1F, -1F, 13F, 2F, 2F),
			PartPose.offsetAndRotation(-5F, 16F, 2F, 0F, -0.19999999999999996F, -0.55F));
		root.addOrReplaceChild("leg_r2", CubeListBuilder.create().texOffs(93, 119).addBox(-13F, -1F, -1F, 13F, 2F, 2F),
			PartPose.offsetAndRotation(-5F, 16F, 6F, 0F, 0.20000000000000007F, -0.55F));
		root.addOrReplaceChild("leg_r3", CubeListBuilder.create().texOffs(25, 117).addBox(-13F, -1F, -1F, 13F, 2F, 2F),
			PartPose.offsetAndRotation(-5F, 16F, 10F, 0F, 0.6000000000000002F, -0.55F));
		return LayerDefinition.create(mesh, 128, 128);
	}

	public static LayerDefinition bride() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4F, -8F, -4F, 8F, 8F, 8F),
			PartPose.offsetAndRotation(0F, -4F, 0F, 0F, 0F, 0F));
		root.addOrReplaceChild("hair_b", CubeListBuilder.create().texOffs(34, 48).addBox(-5F, -2F, 0F, 10F, 22F, 1F),
			PartPose.offsetAndRotation(0F, -10F, 4F, 0.15F, 0F, 0F));
		root.addOrReplaceChild("hair_l", CubeListBuilder.create().texOffs(82, 89).addBox(-1F, -2F, -4F, 1F, 18F, 7F),
			PartPose.offsetAndRotation(-4.5F, -10F, 0F, 0F, 0F, 0F));
		root.addOrReplaceChild("hair_r", CubeListBuilder.create().texOffs(83, 83).addBox(0F, -2F, -4F, 1F, 18F, 7F),
			PartPose.offsetAndRotation(4.5F, -10F, 0F, 0F, 0F, 0F));
		root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(32, 46).addBox(-4F, 0F, -2F, 8F, 11F, 4F),
			PartPose.offsetAndRotation(0F, -4F, 0F, 0F, 0F, 0F));
		root.addOrReplaceChild("dress", CubeListBuilder.create().texOffs(1, 91).addBox(-5F, 0F, -3F, 10F, 7F, 6F).texOffs(72, 71).addBox(-6F, 7F, -4F, 12F, 7F, 8F),
			PartPose.offsetAndRotation(0F, 7F, 0F, 0F, 0F, 0F));
		root.addOrReplaceChild("arm_l", CubeListBuilder.create().texOffs(46, 72).addBox(-1.0F, 0F, -1.0F, 2F, 16F, 2F),
			PartPose.offsetAndRotation(-5F, -3F, 0F, 0F, 0F, 0F));
		root.addOrReplaceChild("arm_r", CubeListBuilder.create().texOffs(31, 69).addBox(-1.0F, 0F, -1.0F, 2F, 16F, 2F),
			PartPose.offsetAndRotation(5F, -3F, 0F, 0F, 0F, 0F));
		return LayerDefinition.create(mesh, 128, 128);
	}

	public static LayerDefinition butcher() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-3F, -6F, -3F, 6F, 6F, 6F),
			PartPose.offsetAndRotation(0F, -4F, -3F, 0F, 0F, 0F));
		root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(61, 81).addBox(-9F, 0F, -5F, 18F, 10F, 10F).texOffs(49, 62).addBox(-7F, 10F, -6F, 14F, 8F, 11F),
			PartPose.offsetAndRotation(0F, -4F, 0F, 0F, 0F, 0F));
		root.addOrReplaceChild("arm_l", CubeListBuilder.create().texOffs(19, 65).addBox(-3F, 0F, -3F, 6F, 18F, 6F),
			PartPose.offsetAndRotation(-11F, -2F, 0F, 0F, 0F, 0F));
		root.addOrReplaceChild("arm_r", CubeListBuilder.create().texOffs(99, 81).addBox(-3F, 0F, -3F, 6F, 18F, 6F).texOffs(11, 82).addBox(-1F, 17F, -2F, 2F, 4F, 2F).texOffs(66, 48).addBox(-1F, 18F, -13F, 2F, 9F, 11F),
			PartPose.offsetAndRotation(11F, -2F, 0F, 0F, 0F, 0F));
		root.addOrReplaceChild("leg_l", CubeListBuilder.create().texOffs(3, 78).addBox(-3.0F, 0F, -3.0F, 6F, 10F, 6F),
			PartPose.offsetAndRotation(-4F, 14F, 0F, 0F, 0F, 0F));
		root.addOrReplaceChild("leg_r", CubeListBuilder.create().texOffs(0, 42).addBox(-3.0F, 0F, -3.0F, 6F, 10F, 6F),
			PartPose.offsetAndRotation(4F, 14F, 0F, 0F, 0F, 0F));
		return LayerDefinition.create(mesh, 128, 128);
	}

	public static LayerDefinition devourer() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-8F, -10F, -8F, 16F, 10F, 16F).texOffs(10, 98).addBox(-7F, 0F, -8F, 1F, 3F, 1F).texOffs(86, 63).addBox(-4F, 0F, -8F, 1F, 3F, 1F).texOffs(30, 61).addBox(-1F, 0F, -8F, 1F, 3F, 1F).texOffs(91, 64).addBox(2F, 0F, -8F, 1F, 3F, 1F).texOffs(115, 80).addBox(5F, 0F, -8F, 1F, 3F, 1F),
			PartPose.offsetAndRotation(0F, 8F, 0F, 0F, 0F, 0F));
		root.addOrReplaceChild("jaw", CubeListBuilder.create().texOffs(59, 58).addBox(-8F, 0F, -14F, 16F, 4F, 15F).texOffs(35, 67).addBox(-6F, -3F, -14F, 1F, 3F, 1F).texOffs(55, 42).addBox(-3F, -3F, -14F, 1F, 3F, 1F).texOffs(31, 68).addBox(0F, -3F, -14F, 1F, 3F, 1F).texOffs(78, 61).addBox(3F, -3F, -14F, 1F, 3F, 1F).texOffs(29, 53).addBox(6F, -3F, -14F, 1F, 3F, 1F),
			PartPose.offsetAndRotation(0F, 10F, 6F, 0.35F, 0F, 0F));
		root.addOrReplaceChild("leg_l", CubeListBuilder.create().texOffs(27, 49).addBox(-1.5F, 0F, -1.5F, 3F, 11F, 3F),
			PartPose.offsetAndRotation(-6F, 13F, 0F, 0F, 0F, 0F));
		root.addOrReplaceChild("leg_r", CubeListBuilder.create().texOffs(103, 102).addBox(-1.5F, 0F, -1.5F, 3F, 11F, 3F),
			PartPose.offsetAndRotation(6F, 13F, 0F, 0F, 0F, 0F));
		root.addOrReplaceChild("arm_l", CubeListBuilder.create().texOffs(88, 88).addBox(-1.0F, 0F, -1.0F, 2F, 18F, 2F),
			PartPose.offsetAndRotation(-9F, 4F, 0F, 0F, 0F, 0.4F));
		root.addOrReplaceChild("arm_r", CubeListBuilder.create().texOffs(28, 58).addBox(-1.0F, 0F, -1.0F, 2F, 18F, 2F),
			PartPose.offsetAndRotation(9F, 4F, 0F, 0F, 0F, -0.4F));
		return LayerDefinition.create(mesh, 128, 128);
	}

	public static LayerDefinition shadow() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4F, -8F, -4F, 8F, 8F, 8F),
			PartPose.offsetAndRotation(0F, -6F, 0F, 0F, 0F, 0F));
		root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(20, 56).addBox(-5F, 0F, -2F, 10F, 14F, 4F).texOffs(51, 114).addBox(-4F, 14F, -1F, 8F, 8F, 2F),
			PartPose.offsetAndRotation(0F, -6F, 0F, 0F, 0F, 0F));
		root.addOrReplaceChild("arm_l", CubeListBuilder.create().texOffs(48, 72).addBox(-1.5F, 0F, -1.5F, 3F, 24F, 3F),
			PartPose.offsetAndRotation(-6.5F, -5F, 0F, 0F, 0F, 0F));
		root.addOrReplaceChild("arm_r", CubeListBuilder.create().texOffs(11, 68).addBox(-1.5F, 0F, -1.5F, 3F, 24F, 3F),
			PartPose.offsetAndRotation(6.5F, -5F, 0F, 0F, 0F, 0F));
		root.addOrReplaceChild("tentacle_0", CubeListBuilder.create().texOffs(64, 97).addBox(-0.5F, 0F, -0.5F, 1F, 8F, 1F),
			PartPose.offsetAndRotation(-4.0F, 16F, 0F, 0F, 0F, 0F));
		root.addOrReplaceChild("tentacle_1", CubeListBuilder.create().texOffs(123, 96).addBox(-0.5F, 0F, -0.5F, 1F, 8F, 1F),
			PartPose.offsetAndRotation(-1.2999999999999998F, 16F, 0F, 0F, 0F, 0F));
		root.addOrReplaceChild("tentacle_2", CubeListBuilder.create().texOffs(95, 117).addBox(-0.5F, 0F, -0.5F, 1F, 8F, 1F),
			PartPose.offsetAndRotation(1.4000000000000004F, 16F, 0F, 0F, 0F, 0F));
		root.addOrReplaceChild("tentacle_3", CubeListBuilder.create().texOffs(95, 81).addBox(-0.5F, 0F, -0.5F, 1F, 8F, 1F),
			PartPose.offsetAndRotation(4.100000000000001F, 16F, 0F, 0F, 0F, 0F));
		return LayerDefinition.create(mesh, 128, 128);
	}

	public static LayerDefinition brood() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4F, -7F, -6F, 8F, 8F, 8F),
			PartPose.offsetAndRotation(0F, 0F, -6F, 0.25F, 0F, 0F));
		root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(35, 107).addBox(-7F, 0F, -5F, 14F, 8F, 10F).texOffs(30, 63).addBox(-9F, 6F, -10F, 18F, 12F, 17F),
			PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
		root.addOrReplaceChild("sac_a", CubeListBuilder.create().texOffs(74, 87).addBox(-4F, -4F, -3F, 7F, 7F, 7F),
			PartPose.offsetAndRotation(-7F, 2F, 2F, 0F, 0F, 0F));
		root.addOrReplaceChild("sac_b", CubeListBuilder.create().texOffs(53, 66).addBox(-3F, -5F, -3F, 8F, 8F, 8F),
			PartPose.offsetAndRotation(6F, 0F, 3F, 0F, 0F, 0F));
		root.addOrReplaceChild("arm_l", CubeListBuilder.create().texOffs(11, 56).addBox(-1.5F, 0F, -1.5F, 3F, 15F, 3F),
			PartPose.offsetAndRotation(-9F, 1F, 0F, 0F, 0F, 0F));
		root.addOrReplaceChild("arm_r", CubeListBuilder.create().texOffs(72, 52).addBox(-1.5F, 0F, -1.5F, 3F, 15F, 3F),
			PartPose.offsetAndRotation(9F, 1F, 0F, 0F, 0F, 0F));
		root.addOrReplaceChild("leg_l", CubeListBuilder.create().texOffs(56, 105).addBox(-2.0F, 0F, -2.0F, 4F, 7F, 4F),
			PartPose.offsetAndRotation(-5F, 17F, 0F, 0F, 0F, 0F));
		root.addOrReplaceChild("leg_r", CubeListBuilder.create().texOffs(20, 60).addBox(-2.0F, 0F, -2.0F, 4F, 7F, 4F),
			PartPose.offsetAndRotation(5F, 17F, 0F, 0F, 0F, 0F));
		return LayerDefinition.create(mesh, 128, 128);
	}

	public static LayerDefinition hand() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4F, -2F, -3F, 8F, 4F, 7F),
			PartPose.offsetAndRotation(0F, 21F, 0F, 0F, 0F, 0F));
		root.addOrReplaceChild("wrist", CubeListBuilder.create().texOffs(69, 48).addBox(-3F, -2F, 0F, 6F, 4F, 5F),
			PartPose.offsetAndRotation(0F, 21F, 4F, 0F, 0F, 0F));
		root.addOrReplaceChild("leg_0", CubeListBuilder.create().texOffs(22, 73).addBox(-0.5F, -1F, -6F, 1F, 2F, 6F),
			PartPose.offsetAndRotation(-3F, 21F, -3F, 0.35F, 0.30000000000000004F, 0F));
		root.addOrReplaceChild("leg_1", CubeListBuilder.create().texOffs(12, 92).addBox(-0.5F, -1F, -6F, 1F, 2F, 6F),
			PartPose.offsetAndRotation(-1F, 21F, -3F, 0.35F, 0.1F, 0F));
		root.addOrReplaceChild("leg_2", CubeListBuilder.create().texOffs(86, 103).addBox(-0.5F, -1F, -6F, 1F, 2F, 6F),
			PartPose.offsetAndRotation(1F, 21F, -3F, 0.35F, -0.1F, 0F));
		root.addOrReplaceChild("leg_3", CubeListBuilder.create().texOffs(82, 102).addBox(-0.5F, -1F, -6F, 1F, 2F, 6F),
			PartPose.offsetAndRotation(3F, 21F, -3F, 0.35F, -0.30000000000000004F, 0F));
		root.addOrReplaceChild("leg_t", CubeListBuilder.create().texOffs(8, 81).addBox(0F, -1F, -4F, 2F, 2F, 5F),
			PartPose.offsetAndRotation(4F, 22F, 1F, 0.2F, -0.7F, 0F));
		return LayerDefinition.create(mesh, 128, 128);
	}

	public static LayerDefinition demon() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4F, -8F, -4F, 8F, 8F, 8F),
			PartPose.offsetAndRotation(0F, -14F, 0F, 0F, 0F, 0F));
		root.addOrReplaceChild("horn_l", CubeListBuilder.create().texOffs(91, 90).addBox(-6F, -1F, -1F, 6F, 2F, 2F).texOffs(75, 89).addBox(-6F, -8F, -1F, 2F, 7F, 2F),
			PartPose.offsetAndRotation(-4F, -20F, 0F, 0F, 0F, 0F));
		root.addOrReplaceChild("horn_r", CubeListBuilder.create().texOffs(103, 68).addBox(0F, -1F, -1F, 6F, 2F, 2F).texOffs(109, 50).addBox(4F, -8F, -1F, 2F, 7F, 2F),
			PartPose.offsetAndRotation(4F, -20F, 0F, 0F, 0F, 0F));
		root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(78, 99).addBox(-8F, 0F, -4F, 16F, 11F, 8F).texOffs(91, 58).addBox(-4F, 11F, -3F, 8F, 9F, 6F),
			PartPose.offsetAndRotation(0F, -14F, 0F, 0F, 0F, 0F));
		root.addOrReplaceChild("arm_l", CubeListBuilder.create().texOffs(15, 56).addBox(-2.0F, 0F, -2.0F, 4F, 26F, 4F),
			PartPose.offsetAndRotation(-10F, -13F, 0F, 0F, 0F, 0F));
		root.addOrReplaceChild("arm_r", CubeListBuilder.create().texOffs(7, 87).addBox(-2.0F, 0F, -2.0F, 4F, 26F, 4F),
			PartPose.offsetAndRotation(10F, -13F, 0F, 0F, 0F, 0F));
		root.addOrReplaceChild("arm_l2", CubeListBuilder.create().texOffs(109, 83).addBox(-1.0F, 0F, -1.0F, 2F, 18F, 2F),
			PartPose.offsetAndRotation(-7F, -7F, 0F, -0.6F, 0F, 0.7F));
		root.addOrReplaceChild("arm_r2", CubeListBuilder.create().texOffs(54, 68).addBox(-1.0F, 0F, -1.0F, 2F, 18F, 2F),
			PartPose.offsetAndRotation(7F, -7F, 0F, -0.6F, 0F, -0.7F));
		root.addOrReplaceChild("leg_l", CubeListBuilder.create().texOffs(111, 48).addBox(-2.0F, 0F, -2.0F, 4F, 18F, 4F),
			PartPose.offsetAndRotation(-3F, 6F, 0F, 0F, 0F, 0F));
		root.addOrReplaceChild("leg_r", CubeListBuilder.create().texOffs(2, 63).addBox(-2.0F, 0F, -2.0F, 4F, 18F, 4F),
			PartPose.offsetAndRotation(3F, 6F, 0F, 0F, 0F, 0F));
		root.addOrReplaceChild("wing_l", CubeListBuilder.create().texOffs(49, 101).addBox(-22F, -4F, 0F, 22F, 16F, 1F),
			PartPose.offsetAndRotation(-5F, -12F, 4F, 0F, 0.5F, 0F));
		root.addOrReplaceChild("wing_r", CubeListBuilder.create().texOffs(16, 109).addBox(0F, -4F, 0F, 22F, 16F, 1F),
			PartPose.offsetAndRotation(5F, -12F, 4F, 0F, -0.5F, 0F));
		return LayerDefinition.create(mesh, 128, 128);
	}
}
