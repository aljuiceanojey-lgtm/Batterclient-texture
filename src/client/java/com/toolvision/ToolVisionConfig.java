package com.toolvision;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.nio.file.Files;
import java.nio.file.Path;

public class ToolVisionConfig {
    public boolean enabled = true;
    public boolean hideHand = true;
    public boolean slowSwing = true;
    public int slowFactor = 7; // 1..10

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static ToolVisionConfig instance;

    private static Path path() {
        return FabricLoader.getInstance().getConfigDir().resolve("toolvision.json");
    }

    public static ToolVisionConfig get() {
        if (instance == null) load();
        return instance;
    }

    public static void load() {
        try {
            Path p = path();
            if (Files.exists(p)) {
                instance = GSON.fromJson(Files.readString(p), ToolVisionConfig.class);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (instance == null) instance = new ToolVisionConfig();
    }

    public static void save() {
        try {
            Files.writeString(path(), GSON.toJson(get()));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
