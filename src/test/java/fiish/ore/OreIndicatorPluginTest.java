package fiish.ore;

import net.runelite.client.RuneLite;
import net.runelite.client.externalplugins.ExternalPluginManager;

public class OreIndicatorPluginTest
{
    public static void main(String[] args) throws Exception
    {
        ExternalPluginManager.loadBuiltin(OreIndicatorPlugin.class);
        RuneLite.main(args);
    }
}



