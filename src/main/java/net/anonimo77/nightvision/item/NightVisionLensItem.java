
package net.anonimo77.nightvision.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;

import java.util.WeakHashMap;

public class NightVisionLensItem extends Item {

	private static final int EFFECT_INTERVAL_TICKS = 5380;
	private static final int EFFECT_DURATION_TICKS = 6000;
	private static final int EFFECT_AMPLIFIER = 254;

	private static final WeakHashMap<Player, Integer> cooldownMap = new WeakHashMap<>();
	
	public NightVisionLensItem() {
		super(new Item.Properties()
				.tab(CreativeModeTab.TAB_TOOLS)
				.stacksTo(1)
				.rarity(Rarity.RARE));
	}

	@Override
	public void inventoryTick(ItemStack itemstack, Level world, Entity entity, int slot, boolean selected) {
		if (world.isClientSide || !(entity instanceof Player player)) return;

		int cooldown = cooldownMap.getOrDefault(player, 0);
		if (cooldown > 0) {
			cooldownMap.put(player, cooldown - 1);
			return;
		}

		player.addEffect(new MobEffectInstance(
			MobEffects.NIGHT_VISION,
			EFFECT_DURATION_TICKS,
			EFFECT_AMPLIFIER,
			false,
			false
		));

		cooldownMap.put(player, EFFECT_INTERVAL_TICKS);
	}
}
