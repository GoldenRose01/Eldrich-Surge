package eldritch.surge.enchantment.ench;

import eldritch.surge.enchantment.mechanics.ModEnchantmentDefinition;
import java.util.List;

public final class CriticalDamageEnchantment {
    public static final ModEnchantmentDefinition DEFINITION = new ModEnchantmentDefinition(
            "critical_damage", "Critical Impact", "WEAPONS", 5, "Rare", "Normal Advanced",
            List.of("#minecraft:enchantable/weapon", "#minecraft:enchantable/bow", "#minecraft:enchantable/crossbow"),
            List.of("mainhand"),
            "eldrich-surge:critical_chance",
            "Increases damage dealt by critical hits."
    );

    private CriticalDamageEnchantment() {}
}
