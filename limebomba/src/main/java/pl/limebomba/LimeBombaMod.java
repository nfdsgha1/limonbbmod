package pl.limebomba;

import net.fabricmc.api.ModInitializer;
import pl.limebomba.license.LicenseManager;

public class LimeBombaMod implements ModInitializer {
    public static final String MOD_ID = "limebomba";

    @Override
    public void onInitialize() {
        LicenseManager.load();
        System.out.println("[LimeBomba] Zaladowano. Licencja: " + (LicenseManager.isLicensed() ? "AKTYWNA" : "BRAK"));
    }
}
