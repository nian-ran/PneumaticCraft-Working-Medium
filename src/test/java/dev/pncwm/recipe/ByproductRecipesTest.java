package dev.pncwm.recipe;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.junit.jupiter.api.Test;

class ByproductRecipesTest {
    @Test
    void byproductSinksAreShipped() throws Exception {
        assertRecipe("neutralize.json", "scrubber_tower", "workingmedium:acid_mist", "workingmedium:caustic", "workingmedium:brine");
        assertRecipe("steam_cyclone.json", "cyclone", "workingmedium:dusty_steam", "minecraft:water", "workingmedium:stone_dust");
        assertRecipe("electrowin.json", "electrolyzer", "workingmedium:byproduct_solution", "minecraft:copper_ingot", "workingmedium:hydrochloric");
        assertRecipe("cycle_hydrogen.json", "cycle_island", "workingmedium:hydrogen", "workingmedium:oxygen", "\"air\": -240");
        assertRecipe("crush_slag.json", "impact_crusher", "workingmedium:slag", "workingmedium:stone_dust", "minecraft:iron_nugget");
        assertRecipe("roast_cake.json", "residue_kiln", "workingmedium:filter_cake", "\"item_counts\": [2]", "workingmedium:metal_ash");
        String substrate = Files.readString(recipe("substrate_plastic.json"));
        assertTrue(substrate.contains("workingmedium:engineering_plastic"), substrate);
        assertTrue(substrate.contains("\"count\": 2"), substrate);
        assertRecipe("inert_sinter.json", "sinter_kiln", "workingmedium:metal_ash", "workingmedium:inerts", "\"count\": 2");
        assertRecipe("reclaim_wafer.json", "sinter_kiln", "workingmedium:waste_chip", "\"item_counts\": [4]", "workingmedium:substrate");
        assertRecipe("combine_acid.json", "electrolyzer", "workingmedium:hydrogen", "workingmedium:chlorine", "workingmedium:hydrochloric");
        assertRecipe("leach_copper.json", "leach_line", "workingmedium:purified_copper", "minecraft:copper_ingot", "\"count\": 3");
        assertRecipe("leach_gold.json", "leach_line", "workingmedium:purified_gold", "minecraft:gold_ingot", "\"count\": 3");
        assertRecipe("wash_ancient.json", "washer_tower", "workingmedium:crushed_ancient", "minecraft:netherite_scrap");
        assertRecipe("quench_cryo.json", "quench_well", "workingmedium:ceramic_alloy", "workingmedium:liquid_co2", "workingmedium:cryo_alloy");
        String critical = Files.readString(recipe("critical_window.json"));
        assertTrue(critical.contains("workingmedium:microfluidic_chip"), critical);
        assertTrue(critical.contains("\"item_counts\""), critical);
        assertRecipe("cycle_kerosene.json", "cycle_island", "pneumaticcraft:kerosene", "\"air\": -220");
        assertRecipe("cycle_gasoline.json", "cycle_island", "pneumaticcraft:gasoline", "\"air\": -240");
        assertRecipe("cycle_lpg.json", "cycle_island", "pneumaticcraft:lpg", "\"air\": -260");
        assertRecipe("cycle_diesel_oxygen.json", "cycle_island", "pneumaticcraft:diesel", "workingmedium:oxygen", "\"air\": -280");
        assertRecipe("crush_cobble.json", "impact_crusher", "minecraft:cobblestone", "workingmedium:stone_dust");
        assertRecipe("crush_stone.json", "impact_crusher", "minecraft:stone", "workingmedium:stone_dust");
        assertRecipe("crush_gravel.json", "impact_crusher", "minecraft:gravel", "workingmedium:stone_dust");
        assertRecipe("clay_dust.json", "lube_mixer", "workingmedium:stone_dust", "\"item_counts\": [4]", "minecraft:clay_ball");
        String cobble = Files.readString(recipe("stone_dust_block.json"));
        assertTrue(cobble.contains("workingmedium:stone_dust"), cobble);
        assertTrue(cobble.contains("minecraft:cobblestone"), cobble);
        assertRecipe("electro_water.json", "electrolyzer", "minecraft:water", "workingmedium:hydrogen", "workingmedium:oxygen");
        assertRecipe("cycle_kerosene_oxygen.json", "cycle_island", "pneumaticcraft:kerosene", "workingmedium:oxygen", "\"air\": -300");
        assertRecipe("cycle_gasoline_oxygen.json", "cycle_island", "pneumaticcraft:gasoline", "workingmedium:oxygen", "\"air\": -320");
        assertRecipe("cycle_lpg_oxygen.json", "cycle_island", "pneumaticcraft:lpg", "workingmedium:oxygen", "\"air\": -340");
        assertRecipe("brine_dried.json", "lube_mixer", "minecraft:dried_kelp", "workingmedium:brine");
        assertRecipe("crush_netherrack.json", "impact_crusher", "minecraft:netherrack", "workingmedium:stone_dust", "minecraft:gold_nugget");
        assertRecipe("crush_deepslate.json", "impact_crusher", "minecraft:deepslate", "workingmedium:stone_dust");
        assertRecipe("crush_cobbled_deepslate.json", "impact_crusher", "minecraft:cobbled_deepslate", "workingmedium:stone_dust");
        assertRecipe("crush_blackstone.json", "impact_crusher", "minecraft:blackstone", "workingmedium:stone_dust");
        assertRecipe("crush_andesite.json", "impact_crusher", "minecraft:andesite", "workingmedium:stone_dust");
        assertRecipe("crush_diorite.json", "impact_crusher", "minecraft:diorite", "workingmedium:stone_dust");
        assertRecipe("crush_granite.json", "impact_crusher", "minecraft:granite", "workingmedium:stone_dust");
        assertRecipe("crush_tuff.json", "impact_crusher", "minecraft:tuff", "workingmedium:stone_dust");
        assertRecipe("crush_basalt.json", "impact_crusher", "minecraft:basalt", "workingmedium:stone_dust");
        assertRecipe("crush_calcite.json", "impact_crusher", "minecraft:calcite", "workingmedium:stone_dust");
        assertRecipe("crush_end_stone.json", "impact_crusher", "minecraft:end_stone", "workingmedium:stone_dust");
        assertRecipe("crush_iron_ore.json", "impact_crusher", "minecraft:iron_ore", "workingmedium:crushed_iron", "\"count\": 2");
        assertRecipe("crush_deepslate_iron_ore.json", "impact_crusher", "minecraft:deepslate_iron_ore", "workingmedium:crushed_iron");
        assertRecipe("crush_copper_ore.json", "impact_crusher", "minecraft:copper_ore", "workingmedium:crushed_copper");
        assertRecipe("crush_gold_ore.json", "impact_crusher", "minecraft:gold_ore", "workingmedium:crushed_gold");
        assertRecipe("crush_nether_gold_ore.json", "impact_crusher", "minecraft:nether_gold_ore", "workingmedium:crushed_gold", "minecraft:gold_nugget");
        assertRecipe("kiln_glass.json", "residue_kiln", "minecraft:sand", "minecraft:glass", "\"count\": 3");
        assertRecipe("quench_ice.json", "quench_well", "minecraft:water", "workingmedium:liquid_co2", "minecraft:packed_ice");
        assertRecipe("quench_blue_ice.json", "quench_well", "minecraft:packed_ice", "workingmedium:liquid_co2", "minecraft:blue_ice");
        assertRecipe("cycle_oil.json", "cycle_island", "pneumaticcraft:oil", "\"air\": -160");
        assertRecipe("cycle_oil_oxygen.json", "cycle_island", "pneumaticcraft:oil", "workingmedium:oxygen", "\"air\": -220");
        assertRecipe("neutralize_acid.json", "scrubber_tower", "workingmedium:hydrochloric", "workingmedium:caustic", "workingmedium:brine");
        String asphalt = Files.readString(recipe("asphalt_mix.json"));
        org.junit.jupiter.api.Assertions.assertTrue(asphalt.contains("workingmedium:stone_dust"), asphalt);
        org.junit.jupiter.api.Assertions.assertTrue(asphalt.contains("workingmedium:heavy_wax"), asphalt);
        org.junit.jupiter.api.Assertions.assertTrue(asphalt.contains("workingmedium:asphalt"), asphalt);
        assertRecipe("crush_coal_ore.json", "impact_crusher", "minecraft:coal_ore", "minecraft:coal", "\"count\": 3");
        assertRecipe("crush_deepslate_coal_ore.json", "impact_crusher", "minecraft:deepslate_coal_ore", "minecraft:coal");
        assertRecipe("crush_redstone_ore.json", "impact_crusher", "minecraft:redstone_ore", "minecraft:redstone", "\"count\": 6");
        assertRecipe("crush_deepslate_redstone_ore.json", "impact_crusher", "minecraft:deepslate_redstone_ore", "minecraft:redstone");
        assertRecipe("crush_lapis_ore.json", "impact_crusher", "minecraft:lapis_ore", "minecraft:lapis_lazuli", "\"count\": 8");
        assertRecipe("crush_deepslate_lapis_ore.json", "impact_crusher", "minecraft:deepslate_lapis_ore", "minecraft:lapis_lazuli");
        assertRecipe("crush_diamond_ore.json", "impact_crusher", "minecraft:diamond_ore", "minecraft:diamond", "\"count\": 2");
        assertRecipe("crush_deepslate_diamond_ore.json", "impact_crusher", "minecraft:deepslate_diamond_ore", "minecraft:diamond");
        assertRecipe("crush_emerald_ore.json", "impact_crusher", "minecraft:emerald_ore", "minecraft:emerald");
        assertRecipe("crush_deepslate_emerald_ore.json", "impact_crusher", "minecraft:deepslate_emerald_ore", "minecraft:emerald");
        assertRecipe("crush_nether_quartz_ore.json", "impact_crusher", "minecraft:nether_quartz_ore", "minecraft:quartz", "\"count\": 3");
        assertRecipe("crush_glowstone.json", "impact_crusher", "minecraft:glowstone", "minecraft:glowstone_dust", "\"count\": 4");
        assertRecipe("crush_amethyst_block.json", "impact_crusher", "minecraft:amethyst_block", "minecraft:amethyst_shard");
        assertRecipe("crush_quartz_block.json", "impact_crusher", "minecraft:quartz_block", "minecraft:quartz");
        assertRecipe("kiln_red_sand.json", "residue_kiln", "minecraft:red_sand", "minecraft:glass", "\"count\": 3");
        assertRecipe("kiln_brick.json", "residue_kiln", "minecraft:clay_ball", "minecraft:brick", "\"count\": 3");
        assertRecipe("kiln_nether_brick.json", "residue_kiln", "minecraft:netherrack", "minecraft:nether_brick");
        assertRecipe("quench_obsidian.json", "quench_well", "minecraft:lava", "workingmedium:liquid_co2", "minecraft:obsidian");
        assertRecipe("wash_gravel.json", "washer_tower", "minecraft:gravel", "minecraft:flint", "workingmedium:stone_dust");
        assertRecipe("cycle_monomer.json", "cycle_island", "workingmedium:monomer", "\"air\": -140");
        assertRecipe("cycle_plasticizer.json", "cycle_island", "workingmedium:plasticizer", "\"air\": -120");
        assertRecipe("crush_sandstone.json", "impact_crusher", "minecraft:sandstone", "minecraft:sand", "\"count\": 4");
        assertRecipe("crush_red_sandstone.json", "impact_crusher", "minecraft:red_sandstone", "minecraft:red_sand");
        assertRecipe("crush_bone_block.json", "impact_crusher", "minecraft:bone_block", "minecraft:bone_meal", "\"count\": 9");
        assertRecipe("wash_sand.json", "washer_tower", "minecraft:sand", "minecraft:clay_ball");
        assertRecipe("wash_red_sand.json", "washer_tower", "minecraft:red_sand", "minecraft:clay_ball");
        assertRecipe("wash_concrete_white.json", "washer_tower", "minecraft:white_concrete_powder", "minecraft:white_concrete");
        assertRecipe("wash_concrete_black.json", "washer_tower", "minecraft:black_concrete_powder", "minecraft:black_concrete");
        assertRecipe("kiln_stone.json", "residue_kiln", "minecraft:cobblestone", "minecraft:stone", "\"count\": 3");
        assertRecipe("kiln_sponge.json", "residue_kiln", "minecraft:wet_sponge", "minecraft:sponge");
        assertRecipe("kiln_terracotta.json", "residue_kiln", "minecraft:clay", "minecraft:terracotta");
        assertRecipe("quench_obsidian_water.json", "quench_well", "minecraft:lava", "minecraft:water", "minecraft:obsidian", "\"count\": 1");
        assertRecipe("cycle_wax.json", "cycle_island", "workingmedium:heavy_wax", "workingmedium:flue_gas", "\"air\": -150");
        assertRecipe("neutralize_feed.json", "scrubber_tower", "workingmedium:acid_feed", "workingmedium:caustic", "workingmedium:brine");
        assertRecipe("crush_dripstone.json", "impact_crusher", "minecraft:dripstone_block", "minecraft:pointed_dripstone", "\"count\": 4");
        assertRecipe("crush_mossy_cobble.json", "impact_crusher", "minecraft:mossy_cobblestone", "workingmedium:stone_dust");
        assertRecipe("crush_mossy_stone_bricks.json", "impact_crusher", "minecraft:mossy_stone_bricks", "workingmedium:stone_dust");
        assertRecipe("crush_stone_bricks.json", "impact_crusher", "minecraft:stone_bricks", "workingmedium:stone_dust");
        assertRecipe("crush_cracked_stone_bricks.json", "impact_crusher", "minecraft:cracked_stone_bricks", "workingmedium:stone_dust");
        assertRecipe("crush_packed_ice.json", "impact_crusher", "minecraft:packed_ice", "minecraft:ice", "\"count\": 9");
        assertRecipe("crush_blue_ice.json", "impact_crusher", "minecraft:blue_ice", "minecraft:packed_ice", "\"count\": 9");
        assertRecipe("kiln_deepslate.json", "residue_kiln", "minecraft:cobbled_deepslate", "minecraft:deepslate", "\"count\": 3");
        assertRecipe("kiln_smooth_sandstone.json", "residue_kiln", "minecraft:sandstone", "minecraft:smooth_sandstone");
        assertRecipe("kiln_smooth_red_sandstone.json", "residue_kiln", "minecraft:red_sandstone", "minecraft:smooth_red_sandstone");
        assertRecipe("kiln_smooth_basalt.json", "residue_kiln", "minecraft:basalt", "minecraft:smooth_basalt");
        assertRecipe("kiln_smooth_quartz.json", "residue_kiln", "minecraft:quartz_block", "minecraft:smooth_quartz");
        assertRecipe("wash_dirt.json", "washer_tower", "minecraft:dirt", "minecraft:mud");
        assertRecipe("wash_coarse_dirt.json", "washer_tower", "minecraft:coarse_dirt", "minecraft:dirt");
        assertRecipe("quench_ice_nitrogen.json", "quench_well", "minecraft:water", "workingmedium:nitrogen", "minecraft:packed_ice", "\"count\": 1");
        assertRecipe("cycle_lubricant.json", "cycle_island", "pneumaticcraft:lubricant", "workingmedium:flue_gas", "\"air\": -100");
        assertRecipe("neutralize_chlorine.json", "scrubber_tower", "workingmedium:chlorine", "workingmedium:caustic", "workingmedium:brine");
        assertRecipe("cycle_diesel.json", "cycle_island", "pneumaticcraft:diesel", "\"air\": -200");
        assertRecipe("kiln_smooth_stone.json", "residue_kiln", "minecraft:stone", "minecraft:smooth_stone", "\"count\": 3");
        assertRecipe("kiln_cracked_stone_bricks.json", "residue_kiln", "minecraft:stone_bricks", "minecraft:cracked_stone_bricks");
        assertRecipe("kiln_cracked_deepslate_bricks.json", "residue_kiln", "minecraft:deepslate_bricks", "minecraft:cracked_deepslate_bricks");
        assertRecipe("kiln_cracked_deepslate_tiles.json", "residue_kiln", "minecraft:deepslate_tiles", "minecraft:cracked_deepslate_tiles");
        assertRecipe("kiln_cracked_nether_bricks.json", "residue_kiln", "minecraft:nether_bricks", "minecraft:cracked_nether_bricks");
        assertRecipe("kiln_cracked_polished_blackstone_bricks.json", "residue_kiln", "minecraft:polished_blackstone_bricks", "minecraft:cracked_polished_blackstone_bricks");
        assertRecipe("crush_glass.json", "impact_crusher", "minecraft:glass", "minecraft:sand");
        assertRecipe("crush_tinted_glass.json", "impact_crusher", "minecraft:tinted_glass", "minecraft:sand");
        assertRecipe("crush_white_stained_glass.json", "impact_crusher", "minecraft:white_stained_glass", "minecraft:sand");
        assertRecipe("crush_black_stained_glass.json", "impact_crusher", "minecraft:black_stained_glass", "minecraft:sand");
        assertRecipe("crush_clay.json", "impact_crusher", "minecraft:clay", "minecraft:clay_ball", "\"count\": 4");
        assertRecipe("crush_bricks.json", "impact_crusher", "minecraft:bricks", "minecraft:brick", "\"count\": 4");
        assertRecipe("crush_nether_bricks.json", "impact_crusher", "minecraft:nether_bricks", "minecraft:nether_brick");
        assertRecipe("crush_prismarine.json", "impact_crusher", "minecraft:prismarine", "minecraft:prismarine_shard");
        assertRecipe("crush_cut_sandstone.json", "impact_crusher", "minecraft:cut_sandstone", "minecraft:sand", "\"count\": 4");
        assertRecipe("crush_smooth_sandstone.json", "impact_crusher", "minecraft:smooth_sandstone", "minecraft:sand");
        assertRecipe("crush_chiseled_red_sandstone.json", "impact_crusher", "minecraft:chiseled_red_sandstone", "minecraft:red_sand");
        assertRecipe("wash_rooted_dirt.json", "washer_tower", "minecraft:rooted_dirt", "minecraft:dirt", "minecraft:hanging_roots");
        assertRecipe("wash_muddy_mangrove_roots.json", "washer_tower", "minecraft:muddy_mangrove_roots", "minecraft:mangrove_roots");
        assertRecipe("quench_blue_ice_nitrogen.json", "quench_well", "minecraft:packed_ice", "workingmedium:nitrogen", "minecraft:blue_ice", "\"count\": 1");
        assertRecipe("quench_ice_argon.json", "quench_well", "minecraft:water", "workingmedium:argon", "minecraft:packed_ice", "\"count\": 1");
        assertRecipe("quench_ice_pure_nitrogen.json", "quench_well", "minecraft:water", "workingmedium:pure_nitrogen", "minecraft:packed_ice");
        assertRecipe("quench_blue_ice_argon.json", "quench_well", "minecraft:packed_ice", "workingmedium:argon", "minecraft:blue_ice");
        assertRecipe("quench_blue_ice_pure_nitrogen.json", "quench_well", "minecraft:packed_ice", "workingmedium:pure_nitrogen", "minecraft:blue_ice");
        // Plasticizer is an item; the old recipe named a missing fluid and let an empty island run for free.
        assertRecipe("cycle_plasticizer.json", "cycle_island", "\"items\"", "\"item\": \"workingmedium:plasticizer\"");
        org.junit.jupiter.api.Assertions.assertFalse(Files.readString(recipe("cycle_plasticizer.json")).contains("\"fluid\": \"workingmedium:plasticizer\""));
        // The electrode has durability, so it stacks to one; a count of 2 made the whole recipe fail to load.
        assertTrue(Files.readString(recipe("electrode.json")).contains("\"id\": \"workingmedium:electrode\", \"count\": 1"));
        assertRecipe("cycle_biodiesel.json", "cycle_island", "pneumaticcraft:biodiesel", "workingmedium:flue_gas");
        assertRecipe("cycle_biodiesel_oxygen.json", "cycle_island", "pneumaticcraft:biodiesel", "workingmedium:oxygen");
        assertRecipe("cycle_ethanol.json", "cycle_island", "pneumaticcraft:ethanol", "workingmedium:flue_gas");
        assertRecipe("cycle_ethanol_oxygen.json", "cycle_island", "pneumaticcraft:ethanol", "workingmedium:oxygen");
    }

    @Test
    void langFilesStayInParityAndCoverNewKeys() throws Exception {
        Set<String> en = keys("en_us.json");
        Set<String> zh = keys("zh_cn.json");
        assertEquals(en, zh);
        for (String status : new String[] {"unformed", "idle", "running", "window", "pressure", "temperature", "clogged",
                "flood", "coking", "frozen", "leak", "no_lube", "no_vent", "no_air", "missing_part", "scrapped", "certified",
                "paused", "no_drain"}) {
            assertTrue(en.contains("hint.workingmedium." + status), status);
            assertTrue(en.contains("status.workingmedium." + status), "status " + status);
        }
        for (int page = 0; page < dev.pncwm.item.ManualItem.PAGES; page++) {
            assertTrue(en.contains("manual.workingmedium.page." + page), "page " + page);
        }
        for (String key : new String[] {"tooltip.workingmedium.certificate", "tooltip.workingmedium.certified",
                "tooltip.workingmedium.asphalt", "tooltip.workingmedium.pump", "tooltip.workingmedium.slide",
                "tooltip.workingmedium.nozzle", "tooltip.workingmedium.cylinder", "tooltip.workingmedium.diaphragm",
                "tooltip.workingmedium.gripper", "tooltip.workingmedium.electrode", "tooltip.workingmedium.cleaned",
                "tooltip.workingmedium.dirty_chip", "tooltip.workingmedium.program_sheet",
                "jei.workingmedium.info.asphalt", "jei.workingmedium.info.pump", "jei.workingmedium.info.slide",
                "jei.workingmedium.info.nozzle", "jei.workingmedium.info.cylinder", "jei.workingmedium.info.diaphragm",
                "jei.workingmedium.info.gripper", "jei.workingmedium.info.electrode", "jei.workingmedium.info.chip",
                "jei.workingmedium.info.program_sheet", "jei.workingmedium.info.hazard_fluid",
                "jei.workingmedium.info.hatch_heat", "jei.workingmedium.info.hatch_gauge",
                "jei.workingmedium.air_produce", "jei.workingmedium.air_cost",
                "message.workingmedium.certified", "message.workingmedium.already_certified",
                "message.workingmedium.certify_unformed", "message.workingmedium.cannot_certify",
                "jei.workingmedium.info.cryo_fluid", "jei.workingmedium.info.purge", "jei.workingmedium.info.flare",
                "jei.workingmedium.info.hatch_drain", "jei.workingmedium.info.hatch_io",
                "jei.workingmedium.info.redstone_pause", "jei.workingmedium.info.stone_dust",
                "jei.workingmedium.info.scald_fluid", "jei.workingmedium.info.flammable_fluid",
                "jei.workingmedium.info.oxidizer_fluid", "jei.workingmedium.info.probe",
                "tooltip.workingmedium.probe", "message.workingmedium.rotate_formed",
                "message.workingmedium.probe_unbound",
                "tooltip.workingmedium.pending_air_short", "tooltip.workingmedium.pending_vacuum_short"}) {
            assertTrue(en.contains(key), key);
        }
    }

    private static void assertRecipe(String name, String machine, String... needles) throws Exception {
        String json = Files.readString(recipe(name));
        assertTrue(json.contains("\"machine\": \"" + machine + "\""), json);
        for (String needle : needles) {
            assertTrue(json.contains(needle), name + " lacks " + needle);
        }
    }

    private static Set<String> keys(String file) throws Exception {
        String json = Files.readString(Path.of("src/main/resources/assets/workingmedium/lang").resolve(file));
        Matcher matcher = Pattern.compile("(?m)^\\s*\"([^\"]+)\"\\s*:").matcher(json);
        Set<String> keys = new TreeSet<>();
        while (matcher.find()) {
            keys.add(matcher.group(1));
        }
        return keys;
    }

    private static Path recipe(String name) {
        return Path.of("src/main/resources/data/workingmedium/recipe").resolve(name);
    }

    @Test
    void buildingBlockProcessingFrom0268IsShipped() throws Exception {
        assertRecipe("crush_ice.json", "impact_crusher", "minecraft:ice", "minecraft:snowball", "\"count\": 4");
        assertRecipe("crush_tuff_bricks.json", "impact_crusher", "minecraft:tuff_bricks", "workingmedium:stone_dust");
        assertRecipe("crush_polished_andesite.json", "impact_crusher", "minecraft:polished_andesite", "workingmedium:stone_dust");
        assertRecipe("crush_deepslate_bricks.json", "impact_crusher", "minecraft:deepslate_bricks", "workingmedium:stone_dust");
        assertRecipe("crush_prismarine_bricks.json", "impact_crusher", "minecraft:prismarine_bricks", "minecraft:prismarine_shard");
        assertRecipe("crush_quartz_bricks.json", "impact_crusher", "minecraft:quartz_bricks", "minecraft:quartz");
        assertRecipe("crush_terracotta.json", "impact_crusher", "minecraft:terracotta", "minecraft:clay_ball");
        assertRecipe("crush_concrete_white.json", "impact_crusher", "minecraft:white_concrete", "minecraft:white_concrete_powder");
        assertRecipe("kiln_glazed_white.json", "residue_kiln", "minecraft:white_terracotta", "minecraft:white_glazed_terracotta", "\"count\": 3");
        assertRecipe("kiln_glazed_black.json", "residue_kiln", "minecraft:black_terracotta", "minecraft:black_glazed_terracotta", "\"count\": 3");
        assertRecipe("crush_red_nether_bricks.json", "impact_crusher", "minecraft:red_nether_bricks", "minecraft:nether_brick");
        assertRecipe("crush_end_stone_bricks.json", "impact_crusher", "minecraft:end_stone_bricks", "workingmedium:stone_dust");
    }

    @Test
    void leftoverStoneFamilyCrushingFrom02610IsShipped() throws Exception {
        assertRecipe("crush_snow_block.json", "impact_crusher", "minecraft:snow_block", "minecraft:snowball", "\"count\": 4");
        for (String color : new String[] {"white", "light_gray", "gray", "black", "brown", "red", "orange", "yellow",
                "lime", "green", "cyan", "light_blue", "blue", "purple", "magenta", "pink"}) {
            assertRecipe("crush_terracotta_" + color + ".json", "impact_crusher",
                    "minecraft:" + color + "_terracotta", "minecraft:clay_ball", "\"count\": 4");
        }
        assertRecipe("crush_smooth_stone.json", "impact_crusher", "minecraft:smooth_stone", "workingmedium:stone_dust");
        assertRecipe("crush_smooth_basalt.json", "impact_crusher", "minecraft:smooth_basalt", "workingmedium:stone_dust");
        assertRecipe("crush_polished_blackstone_bricks.json", "impact_crusher", "minecraft:polished_blackstone_bricks", "workingmedium:stone_dust");
        assertRecipe("crush_cracked_polished_blackstone_bricks.json", "impact_crusher", "minecraft:cracked_polished_blackstone_bricks", "workingmedium:stone_dust");
        assertRecipe("crush_chiseled_polished_blackstone.json", "impact_crusher", "minecraft:chiseled_polished_blackstone", "workingmedium:stone_dust");
        assertRecipe("crush_cracked_deepslate_bricks.json", "impact_crusher", "minecraft:cracked_deepslate_bricks", "workingmedium:stone_dust");
        assertRecipe("crush_cracked_deepslate_tiles.json", "impact_crusher", "minecraft:cracked_deepslate_tiles", "workingmedium:stone_dust");
        assertRecipe("crush_cracked_nether_bricks.json", "impact_crusher", "minecraft:cracked_nether_bricks", "minecraft:nether_brick", "\"count\": 4");
        assertRecipe("crush_chiseled_nether_bricks.json", "impact_crusher", "minecraft:chiseled_nether_bricks", "minecraft:nether_brick");
    }

    @Test
    void leftoverFamilyRecipesFrom02611AreShipped() throws Exception {
        for (String color : new String[] {"white", "light_gray", "gray", "black", "brown", "red", "orange", "yellow",
                "lime", "green", "cyan", "light_blue", "blue", "purple", "magenta", "pink"}) {
            assertRecipe("crush_glazed_terracotta_" + color + ".json", "impact_crusher",
                    "minecraft:" + color + "_glazed_terracotta", "minecraft:clay_ball", "\"count\": 4");
        }
        assertRecipe("crush_gilded_blackstone.json", "impact_crusher", "minecraft:gilded_blackstone",
                "workingmedium:stone_dust", "minecraft:gold_nugget");
        assertRecipe("wash_grass_block.json", "washer_tower", "minecraft:grass_block", "minecraft:mud");
        assertRecipe("wash_podzol.json", "washer_tower", "minecraft:podzol", "minecraft:mud");
        assertRecipe("wash_mycelium.json", "washer_tower", "minecraft:mycelium", "minecraft:mud");
    }


    @Test
    void leftoverFamilyRecipesFrom02612AreShipped() throws Exception {
        assertRecipe("wash_mossy_cobblestone.json", "washer_tower", "minecraft:mossy_cobblestone",
                "minecraft:cobblestone", "minecraft:vine");
        assertRecipe("wash_mossy_stone_bricks.json", "washer_tower", "minecraft:mossy_stone_bricks",
                "minecraft:stone_bricks", "minecraft:vine");
        assertRecipe("wash_crimson_nylium.json", "washer_tower", "minecraft:crimson_nylium", "minecraft:netherrack");
        assertRecipe("wash_warped_nylium.json", "washer_tower", "minecraft:warped_nylium", "minecraft:netherrack");
        assertRecipe("wash_waxed_copper_block.json", "washer_tower", "minecraft:waxed_copper_block", "minecraft:copper_block");
        assertRecipe("wash_waxed_oxidized_copper.json", "washer_tower", "minecraft:waxed_oxidized_copper", "minecraft:oxidized_copper");
        assertRecipe("wash_exposed_copper.json", "washer_tower", "minecraft:exposed_copper", "minecraft:copper_block");
        assertRecipe("wash_weathered_cut_copper.json", "washer_tower", "minecraft:weathered_cut_copper", "minecraft:exposed_cut_copper");
        assertRecipe("wash_oxidized_chiseled_copper.json", "washer_tower", "minecraft:oxidized_chiseled_copper", "minecraft:weathered_chiseled_copper");
        assertRecipe("wash_waxed_exposed_copper_grate.json", "washer_tower", "minecraft:waxed_exposed_copper_grate", "minecraft:exposed_copper_grate");
        assertRecipe("wash_oxidized_copper_bulb.json", "washer_tower", "minecraft:oxidized_copper_bulb", "minecraft:weathered_copper_bulb");
        assertRecipe("wash_waxed_copper_door.json", "washer_tower", "minecraft:waxed_copper_door", "minecraft:copper_door");
        assertRecipe("wash_exposed_copper_trapdoor.json", "washer_tower", "minecraft:exposed_copper_trapdoor", "minecraft:copper_trapdoor");
        assertRecipe("crush_sea_lantern.json", "impact_crusher", "minecraft:sea_lantern",
                "minecraft:prismarine_crystal", "\"count\": 5", "minecraft:prismarine_shard", "\"count\": 4");
        assertRecipe("crush_purpur_block.json", "impact_crusher", "minecraft:purpur_block",
                "minecraft:popped_chorus_fruit", "\"count\": 4");
        assertRecipe("crush_purpur_pillar.json", "impact_crusher", "minecraft:purpur_pillar",
                "minecraft:popped_chorus_fruit", "\"count\": 4");
        assertRecipe("crush_magma_block.json", "impact_crusher", "minecraft:magma_block",
                "minecraft:magma_cream", "\"count\": 4");
        assertRecipe("crush_packed_mud.json", "impact_crusher", "minecraft:packed_mud", "minecraft:mud");
        assertRecipe("crush_mud_bricks.json", "impact_crusher", "minecraft:mud_bricks",
                "minecraft:packed_mud", "\"count\": 4");
    }

    @Test
    void leftoverFamilyRecipesFrom02613AreShipped() throws Exception {
        assertRecipe("crush_raw_iron_block.json", "impact_crusher", "minecraft:raw_iron_block",
                "workingmedium:crushed_iron", "\"count\": 9");
        assertRecipe("crush_raw_copper_block.json", "impact_crusher", "minecraft:raw_copper_block",
                "workingmedium:crushed_copper", "\"count\": 9");
        assertRecipe("crush_raw_gold_block.json", "impact_crusher", "minecraft:raw_gold_block",
                "workingmedium:crushed_gold", "\"count\": 9");
    }

    @Test
    void leftoverFamilyRecipesFrom02614AreShipped() throws Exception {
        String[][] copper = {
                {"wash_waxed_cut_copper_stairs.json", "minecraft:waxed_cut_copper_stairs", "minecraft:cut_copper_stairs"},
                {"wash_waxed_cut_copper_slab.json", "minecraft:waxed_cut_copper_slab", "minecraft:cut_copper_slab"},
                {"wash_waxed_exposed_cut_copper_stairs.json", "minecraft:waxed_exposed_cut_copper_stairs", "minecraft:exposed_cut_copper_stairs"},
                {"wash_waxed_exposed_cut_copper_slab.json", "minecraft:waxed_exposed_cut_copper_slab", "minecraft:exposed_cut_copper_slab"},
                {"wash_waxed_weathered_cut_copper_stairs.json", "minecraft:waxed_weathered_cut_copper_stairs", "minecraft:weathered_cut_copper_stairs"},
                {"wash_waxed_weathered_cut_copper_slab.json", "minecraft:waxed_weathered_cut_copper_slab", "minecraft:weathered_cut_copper_slab"},
                {"wash_waxed_oxidized_cut_copper_stairs.json", "minecraft:waxed_oxidized_cut_copper_stairs", "minecraft:oxidized_cut_copper_stairs"},
                {"wash_waxed_oxidized_cut_copper_slab.json", "minecraft:waxed_oxidized_cut_copper_slab", "minecraft:oxidized_cut_copper_slab"},
                {"wash_exposed_cut_copper_stairs.json", "minecraft:exposed_cut_copper_stairs", "minecraft:cut_copper_stairs"},
                {"wash_exposed_cut_copper_slab.json", "minecraft:exposed_cut_copper_slab", "minecraft:cut_copper_slab"},
                {"wash_weathered_cut_copper_stairs.json", "minecraft:weathered_cut_copper_stairs", "minecraft:exposed_cut_copper_stairs"},
                {"wash_weathered_cut_copper_slab.json", "minecraft:weathered_cut_copper_slab", "minecraft:exposed_cut_copper_slab"},
                {"wash_oxidized_cut_copper_stairs.json", "minecraft:oxidized_cut_copper_stairs", "minecraft:weathered_cut_copper_stairs"},
                {"wash_oxidized_cut_copper_slab.json", "minecraft:oxidized_cut_copper_slab", "minecraft:weathered_cut_copper_slab"}
        };
        for (String[] row : copper) {
            assertRecipe(row[0], "washer_tower", row[1], row[2]);
        }
        assertRecipe("wash_mossy_cobblestone_stairs.json", "washer_tower", "minecraft:mossy_cobblestone_stairs",
                "minecraft:cobblestone_stairs", "minecraft:vine");
        assertRecipe("wash_mossy_cobblestone_slab.json", "washer_tower", "minecraft:mossy_cobblestone_slab",
                "minecraft:cobblestone_slab", "minecraft:vine");
        assertRecipe("wash_mossy_cobblestone_wall.json", "washer_tower", "minecraft:mossy_cobblestone_wall",
                "minecraft:cobblestone_wall", "minecraft:vine");
        assertRecipe("wash_mossy_stone_brick_stairs.json", "washer_tower", "minecraft:mossy_stone_brick_stairs",
                "minecraft:stone_brick_stairs", "minecraft:vine");
        assertRecipe("wash_mossy_stone_brick_slab.json", "washer_tower", "minecraft:mossy_stone_brick_slab",
                "minecraft:stone_brick_slab", "minecraft:vine");
        assertRecipe("wash_mossy_stone_brick_wall.json", "washer_tower", "minecraft:mossy_stone_brick_wall",
                "minecraft:stone_brick_wall", "minecraft:vine");
    }

    @Test
    void leftoverFamilyRecipesFrom02615AreShipped() throws Exception {
        assertRecipe("crush_honeycomb_block.json", "impact_crusher", "minecraft:honeycomb_block",
                "minecraft:honeycomb", "\"count\": 4");
        assertRecipe("kiln_chorus_fruit.json", "residue_kiln", "minecraft:chorus_fruit",
                "\"item_counts\": [2]", "minecraft:popped_chorus_fruit", "\"count\": 3");
    }

    @Test
    void leftoverFamilyRecipesFrom02616AreShipped() throws Exception {
        assertRecipe("crush_amethyst_cluster.json", "impact_crusher", "minecraft:amethyst_cluster",
                "minecraft:amethyst_shard", "\"count\": 4");
        assertRecipe("crush_large_amethyst_bud.json", "impact_crusher", "minecraft:large_amethyst_bud",
                "minecraft:amethyst_shard", "\"count\": 2");
        assertRecipe("crush_medium_amethyst_bud.json", "impact_crusher", "minecraft:medium_amethyst_bud",
                "minecraft:amethyst_shard", "\"count\": 1");
        assertRecipe("crush_small_amethyst_bud.json", "impact_crusher", "minecraft:small_amethyst_bud",
                "minecraft:amethyst_shard", "\"count\": 1");
        assertRecipe("crush_cobweb.json", "impact_crusher", "minecraft:cobweb",
                "minecraft:string", "\"count\": 2");
        assertRecipe("kiln_kelp.json", "residue_kiln", "minecraft:kelp",
                "\"item_counts\": [2]", "minecraft:dried_kelp", "\"count\": 3");
        assertRecipe("kiln_cactus.json", "residue_kiln", "minecraft:cactus",
                "\"item_counts\": [2]", "minecraft:green_dye", "\"count\": 3");
        assertRecipe("kiln_sea_pickle.json", "residue_kiln", "minecraft:sea_pickle",
                "\"item_counts\": [2]", "minecraft:lime_dye", "\"count\": 3");
        String[] colors = {
                "orange", "magenta", "light_blue", "yellow", "lime", "pink", "gray",
                "light_gray", "cyan", "purple", "blue", "brown", "green", "red", "black"
        };
        for (String color : colors) {
            assertRecipe("wash_wool_" + color + ".json", "washer_tower",
                    "minecraft:" + color + "_wool", "minecraft:white_wool");
            assertRecipe("wash_carpet_" + color + ".json", "washer_tower",
                    "minecraft:" + color + "_carpet", "minecraft:white_carpet");
        }
    }

    @Test
    void leftoverFamilyRecipesFrom02617AreShipped() throws Exception {
        assertTrue(Files.notExists(recipe("cycle.json")), "stale diesel duplicate cycle.json must be gone");
        assertRecipe("cycle_diesel.json", "cycle_island", "pneumaticcraft:diesel",
                "workingmedium:flue_gas", "\"amount\": 90");
        int dieselOnly = 0;
        try (var paths = Files.list(Path.of("src/main/resources/data/workingmedium/recipe"))) {
            for (Path path : paths.toList()) {
                if (!path.getFileName().toString().endsWith(".json")) {
                    continue;
                }
                String body = Files.readString(path);
                if (!body.contains("\"machine\": \"cycle_island\"") || !body.contains("pneumaticcraft:diesel")) {
                    continue;
                }
                if (body.contains("workingmedium:oxygen")) {
                    continue;
                }
                dieselOnly++;
            }
        }
        assertEquals(1, dieselOnly);

        String[] colors = {
                "orange", "magenta", "light_blue", "yellow", "lime", "pink", "gray",
                "light_gray", "cyan", "purple", "blue", "brown", "green", "red", "black"
        };
        for (String color : colors) {
            assertRecipe("wash_bed_" + color + ".json", "washer_tower",
                    "minecraft:" + color + "_bed", "minecraft:white_bed");
            assertRecipe("wash_candle_" + color + ".json", "washer_tower",
                    "minecraft:" + color + "_candle", "minecraft:candle");
        }
        assertRecipe("wash_candle_white.json", "washer_tower",
                "minecraft:white_candle", "minecraft:candle");

        String zhStone = Files.readString(Path.of("src/main/resources/assets/workingmedium/lang/zh_cn.json"));
        String enStone = Files.readString(Path.of("src/main/resources/assets/workingmedium/lang/en_us.json"));
        assertTrue(zhStone.contains("一整块粗铁、粗铜或粗金能打成九份破碎矿"), zhStone);
        assertTrue(enStone.contains("A raw iron, copper or gold block crushes into nine crushed ore"), enStone);
        assertTrue(zhStone.contains("\"manual.workingmedium.page.37\""), zhStone);
        assertTrue(enStone.contains("\"manual.workingmedium.page.37\""), enStone);
    }

    @Test
    void leftoverFamilyRecipesFrom02618AreShipped() throws Exception {
        for (int grade = 2; grade <= 5; grade++) {
            assertTrue(Files.notExists(recipe("valve_g" + grade + ".json")),
                    "stale expensive vane-pump duplicate valve_g" + grade + ".json must be gone");
            String pump = Files.readString(recipe("pump_g" + grade + ".json"));
            assertTrue(pump.contains("minecraft:crafting_shaped"), pump);
            assertTrue(pump.contains("workingmedium:g" + grade + "_tube"), pump);
            assertTrue(pump.contains("workingmedium:g" + grade + "_pump"), pump);
        }
        int pumpCrafts = 0;
        try (var paths = Files.list(Path.of("src/main/resources/data/workingmedium/recipe"))) {
            for (Path path : paths.toList()) {
                if (!path.getFileName().toString().endsWith(".json")) {
                    continue;
                }
                String body = Files.readString(path);
                if (!body.contains("minecraft:crafting_shaped")) {
                    continue;
                }
                if (body.contains("\"id\": \"workingmedium:g2_pump\"")
                        || body.contains("\"id\": \"workingmedium:g3_pump\"")
                        || body.contains("\"id\": \"workingmedium:g4_pump\"")
                        || body.contains("\"id\": \"workingmedium:g5_pump\"")) {
                    pumpCrafts++;
                }
            }
        }
        assertEquals(4, pumpCrafts);

        String[] colors = {
                "white", "orange", "magenta", "light_blue", "yellow", "lime", "pink", "gray",
                "light_gray", "cyan", "purple", "blue", "brown", "green", "red", "black"
        };
        for (String color : colors) {
            assertRecipe("wash_glass_" + color + ".json", "washer_tower",
                    "minecraft:" + color + "_stained_glass", "minecraft:glass");
            assertRecipe("wash_glass_pane_" + color + ".json", "washer_tower",
                    "minecraft:" + color + "_stained_glass_pane", "minecraft:glass_pane");
        }

        String zh = Files.readString(Path.of("src/main/resources/assets/workingmedium/lang/zh_cn.json"));
        String en = Files.readString(Path.of("src/main/resources/assets/workingmedium/lang/en_us.json"));
        assertTrue(zh.contains("\"manual.workingmedium.page.38\""), zh);
        assertTrue(en.contains("\"manual.workingmedium.page.38\""), en);
        assertTrue(zh.contains("染色玻璃和染色玻璃板会洗回普通玻璃或普通玻璃板"), zh);
        assertTrue(en.contains("Stained glass and stained glass panes wash back to clear glass or a clear pane"), en);
        assertTrue(zh.contains("已经去掉贵的那条，只保留四件零件的配方"), zh);
        assertTrue(en.contains("The expensive leftovers are gone, so only the four-part recipe remains"), en);
    }

    @Test
    void leftoverFamilyRecipesFrom02619AreShipped() throws Exception {
        assertRecipe("crush_honey_block.json", "impact_crusher",
                "minecraft:honey_block", "minecraft:honey_bottle", "\"count\": 4");
        assertRecipe("crush_white_wool.json", "impact_crusher",
                "minecraft:white_wool", "minecraft:string", "\"count\": 4");
        assertRecipe("wash_sponge.json", "washer_tower",
                "minecraft:sponge", "minecraft:water", "minecraft:wet_sponge");

        String zh = Files.readString(Path.of("src/main/resources/assets/workingmedium/lang/zh_cn.json"));
        String en = Files.readString(Path.of("src/main/resources/assets/workingmedium/lang/en_us.json"));
        assertTrue(zh.contains("\"manual.workingmedium.page.39\""), zh);
        assertTrue(en.contains("\"manual.workingmedium.page.39\""), en);
        assertTrue(zh.contains("蜂蜜块打成四份蜂蜜瓶"), zh);
        assertTrue(en.contains("honey block into four honey bottles"), en);
        assertTrue(zh.contains("白色羊毛也能打成四根线"), zh);
        assertTrue(en.contains("White wool also breaks into four pieces of string"), en);
        assertTrue(zh.contains("干海绵浸湿成湿海绵"), zh);
        assertTrue(en.contains("wet a dry sponge into a wet sponge"), en);
        assertTrue(zh.contains("草方块、菌丝和灰化土"), zh);
        assertTrue(en.contains("grass blocks, mycelium and podzol"), en);
        assertTrue(zh.contains("荧石、紫水晶块、石英块、蜜脾块和蜂蜜块能打回四份"), zh);
        assertTrue(en.contains("honeycomb blocks and honey blocks break back into four pieces"), en);
    }
}
