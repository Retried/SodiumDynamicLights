package toni.sodiumdynamiclights.compat;

// Forge (1.19.2, 1.20.1): Embeddium 0.3 has its own options API (OptionGUIConstructionEvent), so the page needs no
// other library there. The same page as OptionsPage (Sodium Options API), which the other loaders use.
//? if forge {
/*import com.google.common.collect.ImmutableList;
import me.jellysquid.mods.sodium.client.gui.options.OptionGroup;
import me.jellysquid.mods.sodium.client.gui.options.OptionImpl;
import me.jellysquid.mods.sodium.client.gui.options.OptionPage;
import me.jellysquid.mods.sodium.client.gui.options.control.CyclingControl;
import me.jellysquid.mods.sodium.client.gui.options.control.TickBoxControl;
import me.jellysquid.mods.sodium.client.gui.options.storage.OptionStorage;
import net.minecraft.network.chat.Component;
import org.embeddedt.embeddium.api.OptionGUIConstructionEvent;
import org.embeddedt.embeddium.client.gui.options.OptionIdentifier;
import toni.sodiumdynamiclights.DynamicLightsConfig;
import toni.sodiumdynamiclights.DynamicLightsMode;
import toni.sodiumdynamiclights.ExplosiveLightingMode;
import toni.sodiumdynamiclights.SodiumDynamicLights;

// The "Dynamic Lights" page in Embeddium's video settings. Only loaded when Embeddium is installed
// (SodiumDynamicLightsClient reaches it by name).
public final class EmbeddiumOptionsPage {
    // Every option writes the config file when Embeddium applies the changes.
    private static final OptionStorage<Object> STORAGE = new OptionStorage<>() {
        private final Object data = new Object();

        @Override
        public Object getData() {
            return this.data;
        }

        @Override
        public void save() {
            DynamicLightsConfig.save();
        }
    };

    private EmbeddiumOptionsPage() {
    }

    private static Component text(String key) {
        return Component.translatable("sodium.dynamiclights.options." + key);
    }

    private static <T> OptionIdentifier<T> id(String path, Class<T> type) {
        return OptionIdentifier.create(SodiumDynamicLights.MOD_ID, path, type);
    }

    public static void register() {
        OptionGUIConstructionEvent.BUS.addListener(event -> event.addPage(new OptionPage(
            OptionIdentifier.create(SodiumDynamicLights.MOD_ID, "dynamic_lights"), text("page"), ImmutableList.of(
                OptionGroup.createBuilder()
                    .setId(OptionIdentifier.create(SodiumDynamicLights.MOD_ID, "mode_group"))
                    .add(OptionImpl.createBuilder(DynamicLightsMode.class, STORAGE)
                        .setId(id("mode", DynamicLightsMode.class))
                        .setName(text("mode"))
                        .setTooltip(text("mode.desc"))
                        .setControl(option -> new CyclingControl<>(option, DynamicLightsMode.class, names(DynamicLightsMode.values())))
                        .setBinding((s, value) -> {
                            DynamicLightsConfig.DYNAMIC_LIGHTS_MODE.set(value);
                            if (!value.isEnabled() && SodiumDynamicLights.get() != null) SodiumDynamicLights.get().clearLightSources();
                        }, s -> DynamicLightsConfig.DYNAMIC_LIGHTS_MODE.get())
                        .build())
                    .build(),
                OptionGroup.createBuilder()
                    .setId(OptionIdentifier.create(SodiumDynamicLights.MOD_ID, "sources"))
                    .add(toggle("self", "self", DynamicLightsConfig.SELF_LIGHT_SOURCE))
                    .add(toggle("entities", "entities", DynamicLightsConfig.ENTITIES_LIGHT_SOURCE))
                    .add(toggle("block_entities", "blockentities", DynamicLightsConfig.BLOCK_ENTITIES_LIGHT_SOURCE))
                    .add(toggle("water_sensitive_check", "underwater", DynamicLightsConfig.WATER_SENSITIVE_CHECK))
                    .build(),
                OptionGroup.createBuilder()
                    .setId(OptionIdentifier.create(SodiumDynamicLights.MOD_ID, "explosives"))
                    .add(explosive("tnt", DynamicLightsConfig.TNT_LIGHTING_MODE))
                    .add(explosive("creeper", DynamicLightsConfig.CREEPER_LIGHTING_MODE))
                    .build()))));
    }

    private static Component[] names(DynamicLightsMode[] modes) {
        Component[] names = new Component[modes.length];
        for (int i = 0; i < modes.length; i++) names[i] = modes[i].getTranslatedText();
        return names;
    }

    private static OptionImpl<Object, Boolean> toggle(String path, String key, DynamicLightsConfig.BooleanValue value) {
        return OptionImpl.createBuilder(Boolean.class, STORAGE)
            .setId(id(path, Boolean.class))
            .setName(text(key))
            .setTooltip(text(key + ".desc"))
            .setControl(TickBoxControl::new)
            .setBinding((s, v) -> value.set(v), s -> value.get())
            .build();
    }

    private static OptionImpl<Object, ExplosiveLightingMode> explosive(String key, DynamicLightsConfig.EnumValue<ExplosiveLightingMode> value) {
        ExplosiveLightingMode[] modes = ExplosiveLightingMode.values();
        Component[] names = new Component[modes.length];
        for (int i = 0; i < modes.length; i++) names[i] = modes[i].getTranslatedText();
        return OptionImpl.createBuilder(ExplosiveLightingMode.class, STORAGE)
            .setId(id(key, ExplosiveLightingMode.class))
            .setName(text(key))
            .setTooltip(text(key + ".desc"))
            .setControl(option -> new CyclingControl<>(option, ExplosiveLightingMode.class, names))
            .setBinding((s, v) -> value.set(v), s -> value.get())
            .build();
    }
}
*///?}
