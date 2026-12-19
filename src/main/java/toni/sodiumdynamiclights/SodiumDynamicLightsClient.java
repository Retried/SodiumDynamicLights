package toni.sodiumdynamiclights;

import toni.sodiumdynamiclights.platform.Platform;

/** Client-only setup, called by each loader's client entry after {@link SodiumDynamicLights#init}. Never runs on a dedicated server. */
public final class SodiumDynamicLightsClient {
    private SodiumDynamicLightsClient() {
    }

    public static void init() {
        new SodiumDynamicLights().onInitializeClient();

        // The settings page: through Embeddium's own options API on Forge, through Sodium Options API elsewhere
        // (both reached by name: the mods are optional at run time).
        boolean forge = "forge".equals(Platform.get().loader());
        String page = forge ? "toni.sodiumdynamiclights.compat.EmbeddiumOptionsPage" : "toni.sodiumdynamiclights.compat.OptionsPage";
        if (Platform.get().isModLoaded(forge ? "embeddium" : "sodium_options_api")) {
            try {
                Class.forName(page).getMethod("register").invoke(null);
            } catch (ReflectiveOperationException | LinkageError e) {
                SodiumDynamicLights.LOG.warn("Could not add the settings page to the video settings", e);
            }
        } else {
            SodiumDynamicLights.LOG.info("{} is not installed: settings are in config/{} only", forge ? "Embeddium" : "Sodium Options API", DynamicLightsConfig.FILE_NAME);
        }

        SodiumDynamicLights.LOG.info("{} client ready", SodiumDynamicLights.NAME);
    }
}
