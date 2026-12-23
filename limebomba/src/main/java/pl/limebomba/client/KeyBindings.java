package pl.limebomba.client;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class KeyBindings {
    public static KeyBinding openLicenseKey;

    public static void register() {
        openLicenseKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.limebomba.license",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_J,
                "category.limebomba"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openLicenseKey.wasPressed()) {
                if (client.currentScreen == null) {
                    client.setScreen(new LicenseScreen(null));
                }
            }
        });
    }
}
