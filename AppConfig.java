package edu.ccrm.config;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Instant;

/**
 * AppConfig - Singleton that holds application configuration.
 */
public class AppConfig {
    private static AppConfig instance;
    private final Path dataFolder;
    private final Instant startedAt;

    private AppConfig() {
        // Default data folder inside current working directory
        this.dataFolder = Paths.get(System.getProperty("user.dir"), "ccrm_data");
        this.startedAt = Instant.now();
    }

    public static synchronized AppConfig getInstance() {
        if (instance == null) {
            instance = new AppConfig();
        }
        return instance;
    }

    public Path getDataFolder() {
        return dataFolder;
    }

    public Instant getStartedAt() {
        return startedAt;
    }
}
