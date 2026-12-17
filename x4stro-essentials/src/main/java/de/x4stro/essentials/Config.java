package de.x4stro.essentials;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Config {
	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
	private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("x4stro_essentials.json");
	private static Config instance;

	public boolean enabled = true;
	public boolean invseeEnabled = true;
	public int theme = 0;

	public static Config get() {
		if (instance == null) load();
		return instance;
	}

	public static void load() {
		try {
			if (Files.exists(FILE)) {
				instance = GSON.fromJson(Files.readString(FILE), Config.class);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		if (instance == null) instance = new Config();
	}

	public void save() {
		try {
			Files.writeString(FILE, GSON.toJson(this));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
