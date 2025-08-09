package fiish.ore;

import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;
import net.runelite.client.config.Range;
import net.runelite.client.config.ConfigSection;

import javax.annotation.Nullable;
import java.awt.*;

@ConfigGroup("fiishore")
public interface OreIndicatorConfig extends Config
{
    @ConfigItem(
        keyName = "enabled",
        name = "Enable Ore Boxes",
        description = "Draw boxes around ore rocks in view",
        position = 0
    )
    default boolean enabled() { return true; }

    @ConfigItem(
        keyName = "color",
        name = "Box Color",
        description = "Color of the ore box outline",
        position = 1
    )
    @Nullable
    default Color color() { return new Color(0, 200, 255); }

    @ConfigItem(
        keyName = "strokeWidth",
        name = "Stroke Width",
        description = "Outline thickness in pixels",
        position = 2
    )
    @Range(min = 1, max = 6)
    default int strokeWidth() { return 2; }

    @ConfigItem(
        keyName = "fill",
        name = "Fill Box",
        description = "Fill the ore box with semi-transparent color",
        position = 3
    )
    default boolean fill() { return false; }

    @ConfigItem(
        keyName = "fillAlpha",
        name = "Fill Alpha",
        description = "Fill transparency (0-255)",
        position = 4
    )
    @Range(min = 0, max = 255)
    default int fillAlpha() { return 60; }

    // (master toggle removed per request)

    // ========================
    // Ore Filters
    // ========================
    @ConfigSection(
        name = "Ore Filters",
        description = "Choose which ores to highlight. XP shown on hover.",
        position = 20
    )
    String oreFilters = "oreFilters";


    @ConfigItem(keyName = "runeEssence", name = "Rune essence", description = "Level 1, 5 XP", section = oreFilters, position = 0)
    default boolean runeEssence() { return true; }

    @ConfigItem(keyName = "clay", name = "Clay", description = "Level 1, 5 XP", section = oreFilters, position = 1)
    default boolean clay() { return true; }

    @ConfigItem(keyName = "copper", name = "Copper", description = "Level 1, 17.5 XP", section = oreFilters, position = 2)
    default boolean copper() { return true; }

    @ConfigItem(keyName = "tin", name = "Tin", description = "Level 1, 17.5 XP", section = oreFilters, position = 3)
    default boolean tin() { return true; }

    @ConfigItem(keyName = "blurite", name = "Blurite ore", description = "Level 10, 17.5 XP", section = oreFilters, position = 4)
    default boolean blurite() { return true; }

    @ConfigItem(keyName = "limestone", name = "Limestone", description = "Level 10, 26.5 XP", section = oreFilters, position = 5)
    default boolean limestone() { return true; }

    @ConfigItem(keyName = "iron", name = "Iron", description = "Level 15, 35 XP", section = oreFilters, position = 6)
    default boolean iron() { return true; }

    @ConfigItem(keyName = "silver", name = "Silver ore", description = "Level 20, 40 XP", section = oreFilters, position = 7)
    default boolean silver() { return true; }

    @ConfigItem(keyName = "volcanicAsh", name = "Volcanic ash", description = "Level 22, 10 XP", section = oreFilters, position = 8)
    default boolean volcanicAsh() { return true; }

    @ConfigItem(keyName = "coal", name = "Coal", description = "Level 30, 50 XP", section = oreFilters, position = 9)
    default boolean coal() { return true; }

    @ConfigItem(keyName = "pureEssence", name = "Pure essence", description = "Level 30, 5 XP", section = oreFilters, position = 10)
    default boolean pureEssence() { return true; }

    @ConfigItem(keyName = "payDirt", name = "Pay-dirt", description = "Level 30, 60 XP", section = oreFilters, position = 11)
    default boolean payDirt() { return true; }

    @ConfigItem(keyName = "sandstone", name = "Sandstone", description = "Level 35, 30–60 XP", section = oreFilters, position = 12)
    default boolean sandstone() { return true; }

    @ConfigItem(keyName = "gold", name = "Gold ore", description = "Level 40, 65 XP", section = oreFilters, position = 13)
    default boolean gold() { return true; }

    @ConfigItem(keyName = "gemRocks", name = "Gem rocks", description = "Level 40, 65 XP", section = oreFilters, position = 14)
    default boolean gemRocks() { return true; }

    @ConfigItem(keyName = "granite", name = "Granite", description = "Level 45, 50–75 XP", section = oreFilters, position = 15)
    default boolean granite() { return true; }

    @ConfigItem(keyName = "mithril", name = "Mithril ore", description = "Level 55, 80 XP", section = oreFilters, position = 16)
    default boolean mithril() { return true; }

    @ConfigItem(keyName = "lovakite", name = "Lovakite ore", description = "Level 65, 60 XP", section = oreFilters, position = 17)
    default boolean lovakite() { return true; }

    @ConfigItem(keyName = "adamantite", name = "Adamantite", description = "Level 70, 95 XP", section = oreFilters, position = 18)
    default boolean adamantite() { return true; }

    @ConfigItem(keyName = "runite", name = "Runite", description = "Level 85, 125 XP", section = oreFilters, position = 19)
    default boolean runite() { return true; }

    @ConfigItem(keyName = "amethyst", name = "Amethyst", description = "Level 92, 240 XP", section = oreFilters, position = 20)
    default boolean amethyst() { return true; }
}


