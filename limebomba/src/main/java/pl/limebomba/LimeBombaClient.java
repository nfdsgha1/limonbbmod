package pl.limebomba;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import pl.limebomba.client.KeyBindings;
import pl.limebomba.client.LicenseScreen;
import pl.limebomba.license.LicenseManager;

public class LimeBombaClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        KeyBindings.register();

        // Pokazuj ekran licencji przy starcie gry, jesli nie ma aktywnej licencji
        ClientLifecycleEvents.CLIENT_STARTED.register(client -> {
            if (!LicenseManager.isLicensed()) {
                client.execute(() -> client.setScreen(new LicenseScreen(null)));
            }
        });
    }
}
