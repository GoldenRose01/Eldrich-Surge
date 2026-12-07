package eldritch.surge.enchantment.ench;

import eldritch.surge.enchantment.mechanics.ModEnchantmentDefinition;
import java.util.List;

public final class CriticalChanceEnchantment {
    public static final ModEnchantmentDefinition DEFINITION = new ModEnchantmentDefinition(
            "critical_chance", "Critical Hit", "WEAPONS", 5, "Rare", "Normal Advanced",
            List.of("#minecraft:enchantable/weapon", "#minecraft:enchantable/bow", "#minecraft:enchantable/crossbow"),
            List.of("mainhand"),
            "eldrich-surge:critical_damage",
            "Increases chance to deal critical hits."
    );

    private CriticalChanceEnchantment() {}
}
