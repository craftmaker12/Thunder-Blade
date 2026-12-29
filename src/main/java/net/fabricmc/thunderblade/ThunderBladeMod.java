package net.fabricmc.thunderblade;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.thunderblade.item.ThunderBladeItem;
import net.fabricmc.thunderblade.item.ThunderBladeMaterial;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;

public class ThunderBladeMod implements ModInitializer {
    public static final String MOD_ID = "mod_thunder_blade";

    public static final Item THUNDER_BLADE = new ThunderBladeItem(
            new ThunderBladeMaterial(),
            6,
            -2.4F,
            new FabricItemSettings().rarity(Rarity.EPIC)
    );

    @Override
    public void onInitialize() {
        Registry.register(Registries.ITEM, new Identifier(MOD_ID, "thunder_blade"), THUNDER_BLADE);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(entries -> {
            entries.add(THUNDER_BLADE);
        });
    }
}