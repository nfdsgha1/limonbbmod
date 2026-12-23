package pl.limebomba.license;

import java.util.Random;

public class LicenseGenerator {
    private static final String CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    public static String generate() {
        Random r = new Random();
        StringBuilder sb = new StringBuilder("LIME");
        for (int i = 0; i < 4; i++) {
            sb.append("-");
            for (int j = 0; j < 5; j++) {
                sb.append(CHARS.charAt(r.nextInt(CHARS.length())));
            }
        }
        return sb.toString();
    }

    public static boolean isValid(String key) {
        if (key == null) return false;
        return key.trim().toUpperCase().matches("^LIME-[A-Z0-9]{5}-[A-Z0-9]{5}-[A-Z0-9]{5}-[A-Z0-9]{5}$");
    }
}
