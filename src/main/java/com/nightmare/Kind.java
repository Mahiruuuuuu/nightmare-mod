package com.nightmare;

public enum Kind {
	WATCHER("watcher", 40, 9, 0.36, 1.0, 0.6F, 2.9F),
	SPIDER_HEAD("spider_head", 26, 5, 0.33, 1.1, 1.2F, 0.9F),
	BRIDE("bride", 34, 6, 0.27, 1.05, 0.6F, 2.2F),
	BUTCHER("butcher", 70, 11, 0.26, 1.25, 0.9F, 2.3F),
	DEVOURER("devourer", 45, 8, 0.3, 1.15, 1.1F, 1.6F),
	SHADOW("shadow", 24, 7, 0.32, 1.0, 0.6F, 2.3F),
	BROOD("brood", 55, 6, 0.2, 1.2, 1.0F, 1.8F),
	HAND("hand", 8, 3, 0.4, 1.0, 0.5F, 0.4F),
	DEMON("demon", 220, 14, 0.31, 1.6, 0.9F, 2.8F);

	public final String id;
	public final double health, damage, speed, scale;
	public final float width, height;

	Kind(String id, double health, double damage, double speed, double scale, float width, float height) {
		this.id = id;
		this.health = health;
		this.damage = damage;
		this.speed = speed;
		this.scale = scale;
		this.width = width;
		this.height = height;
	}
}
