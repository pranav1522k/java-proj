package edu.ccrm.io;

import java.io.IOException;
import java.nio.file.*;
import java.time.format.DateTimeFormatter;
import java.time.LocalDateTime;

/**
 * Backup service that copies an exports folder into a timestamped backup folder.
 * Demonstrates Path, Files.walk and recursive size computation.
 */
public class BackupService {
    public Path backup(Path sourceFolder, Path targetBase) throws IOException {
        if (!Files.exists(sourceFolder)) throw new IllegalArgumentException("Source missing: " + sourceFolder);
        if (!Files.exists(targetBase)) Files.createDirectories(targetBase);
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        Path dest = targetBase.resolve("backup_" + timestamp);
        Files.createDirectories(dest);
        // copy recursively
        try (var stream = Files.walk(sourceFolder)) {
            stream.forEach(p -> {
                try {
                    Path rel = sourceFolder.relativize(p);
                    Path target = dest.resolve(rel.toString());
                    if (Files.isDirectory(p)) {
                        if (!Files.exists(target)) Files.createDirectories(target);
                    } else {
                        Files.copy(p, target);
                    }
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            });
        }
        return dest;
    }

    public long computeSize(Path folder) throws IOException {
        try (var stream = Files.walk(folder)) {
            return stream.filter(Files::isRegularFile).mapToLong(p -> {
                try { return Files.size(p); } catch (Exception e) { return 0L; }
            }).sum();
        }
    }
}
