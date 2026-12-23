package pl.limebomba.license;

import net.fabricmc.loader.api.FabricLoader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class LicenseManager {
    private static final Path LICENSE_FILE = FabricLoader.getInstance().getConfigDir().resolve("limebomba_license.txt");
    private static boolean licensed = false;

    public static void load() {
        try {
            if (Files.exists(LICENSE_FILE)) {
                String key = Files.readString(LICENSE_FILE).trim();
                licensed = LicenseGenerator.isValid(key);
            }
        } catch (IOException e) {
            licensed = false;
        }
    }

    public static boolean isLicensed() {
        return licensed;
    }

    public static boolean tryActivate(String key) {
        if (LicenseGenerator.isValid(key)) {
            try {
                Files.writeString(LICENSE_FILE, key.trim().toUpperCase());
                licensed = true;
                return true;
            } catch (IOException e) {
                return false;
            }
        }
        return false;
    }
}
