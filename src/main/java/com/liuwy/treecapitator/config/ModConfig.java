package com.liuwy.treecapitator.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.liuwy.treecapitator.ModShared;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;

public final class ModConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path CONFIG_PATH = FabricLoader.getInstance()
            .getConfigDir()
            .resolve(ModShared.MOD_ID + ".json");

    private static Data data = new Data();

    private ModConfig() {
    }

    public static void load() {
        if (Files.exists(CONFIG_PATH)) {
            try (Reader reader = Files.newBufferedReader(CONFIG_PATH)) {
                Data loaded = GSON.fromJson(reader, Data.class);
                if (loaded != null) {
                    data = loaded;
                }
            } catch (IOException exception) {
                ModShared.LOGGER.warn("Failed to read config, using defaults", exception);
            }
        }

        if (data.configVersion < 2) {
            data.requireSneak = true;
            data.naturalTreesOnly = true;
            data.autoReplant = true;
            data.configVersion = 2;
        }

        if (data.configVersion < 3) {
            data.massFarmingEnabled = true;
            data.massFarmRadius = 4;
            data.configVersion = 3;
        }

        if (data.configVersion < 4) {
            data.disassemblyEnabled = true;
            data.configVersion = 4;
        }

        save();
    }

    public static int maxBlocks() {
        return Math.max(1, data.maxBlocks);
    }

    public static boolean requireSneak() {
        return data.requireSneak;
    }

    public static boolean naturalTreesOnly() {
        return data.naturalTreesOnly;
    }

    public static boolean autoReplant() {
        return data.autoReplant;
    }

    public static int horizontalRange() {
        return Math.max(1, data.horizontalRange);
    }

    public static int upwardRange() {
        return Math.max(1, data.upwardRange);
    }

    public static boolean massFarmingEnabled() {
        return data.massFarmingEnabled;
    }

    public static int massFarmRadius() {
        return Math.max(0, Math.min(8, data.massFarmRadius));
    }

    public static boolean disassemblyEnabled() {
        return data.disassemblyEnabled;
    }

    private static void save() {
        try {
            Files.createDirectories(CONFIG_PATH.getParent());
            try (Writer writer = Files.newBufferedWriter(CONFIG_PATH)) {
                GSON.toJson(data, writer);
            }
        } catch (IOException exception) {
            ModShared.LOGGER.warn("Failed to save config", exception);
        }
    }

    private static final class Data {
        private int configVersion = 4;
        private int maxBlocks = 64;
        private boolean requireSneak = true;
        private boolean naturalTreesOnly = true;
        private boolean autoReplant = true;
        private boolean massFarmingEnabled = true;
        private int massFarmRadius = 4;
        private boolean disassemblyEnabled = true;
        private int horizontalRange = 4;
        private int upwardRange = 32;
    }
}
