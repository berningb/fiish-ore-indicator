package fiish.ore;

import com.google.inject.Provides;
import javax.inject.Inject;
import lombok.extern.slf4j.Slf4j;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;
import net.runelite.client.ui.overlay.OverlayManager;
import net.runelite.client.eventbus.EventBus;

@Slf4j
@PluginDescriptor(
    name = "Fiish's Ore Indicator"
)
public class OreIndicatorPlugin extends Plugin
{
    @Inject private OverlayManager overlayManager;
    @Inject private OreIndicatorOverlay overlay;
    @Inject private OreIndicatorConfig config;
    @Inject private EventBus eventBus;

    @Override
    protected void startUp()
    {
        overlayManager.add(overlay);
        eventBus.register(overlay);
        log.info("Ore Indicator started");
    }

    @Override
    protected void shutDown()
    {
        overlayManager.remove(overlay);
        eventBus.unregister(overlay);
        log.info("Ore Indicator stopped");
    }

    @Provides
    OreIndicatorConfig provideConfig(ConfigManager configManager)
    {
        return configManager.getConfig(OreIndicatorConfig.class);
    }

    // removed master-toggle change handler
}


