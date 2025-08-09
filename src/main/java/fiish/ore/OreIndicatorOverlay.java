package fiish.ore;

import net.runelite.api.Client;
import net.runelite.api.GameObject;
import net.runelite.api.ObjectComposition;
import net.runelite.api.Perspective;
import net.runelite.api.Tile;
import net.runelite.api.coords.LocalPoint;
import net.runelite.client.ui.overlay.Overlay;
import net.runelite.client.ui.overlay.OverlayLayer;
import net.runelite.client.ui.overlay.OverlayPosition;
import net.runelite.client.ui.overlay.OverlayPriority;

import javax.inject.Inject;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class OreIndicatorOverlay extends Overlay
{
    private final Client client;
    private final OreIndicatorConfig config;
    // no persistent tile memory; use simple heuristics only

    @Inject
    public OreIndicatorOverlay(Client client, OreIndicatorConfig config)
    {
        this.client = client;
        this.config = config;
        setPosition(OverlayPosition.DYNAMIC);
        setLayer(OverlayLayer.ABOVE_SCENE);
        setPriority(OverlayPriority.MED);
    }

    @Override
    public Dimension render(Graphics2D graphics)
    {
        if (!config.enabled())
        {
            return null;
        }

        graphics.setStroke(new BasicStroke(config.strokeWidth()));

        Tile[][][] tiles = client.getScene().getTiles();
        if (tiles == null)
        {
            return null;
        }

        for (int z = 0; z < tiles.length; z++)
        {
            Tile[][] plane = tiles[z];
            if (plane == null) continue;
            for (int x = 0; x < plane.length; x++)
            {
                Tile[] column = plane[x];
                if (column == null) continue;
                for (int y = 0; y < column.length; y++)
                {
                    Tile tile = column[y];
                    if (tile == null) continue;

                    GameObject[] gameObjects = tile.getGameObjects();
                    if (gameObjects == null) continue;

                    for (GameObject gameObject : gameObjects)
                    {
                        if (gameObject == null) continue;

                        int id = gameObject.getId();
                        ObjectComposition comp = client.getObjectDefinition(id);
                        if (comp == null) continue;
                        String name = comp.getName();
                        if (name == null) continue;

                        String lower = name.toLowerCase();

                        // Only highlight available ore nodes that match enabled filters
                        boolean isOre = isOreWeCareAbout(lower);
                        if (!isOre)
                        {
                            continue;
                        }
                        if (isDepletedRock(comp))
                        {
                            // skip depleted/empty rocks
                            continue;
                        }

                        LocalPoint localPoint = gameObject.getLocalLocation();
                        if (localPoint == null) continue;
                        Polygon poly = Perspective.getCanvasTilePoly(client, localPoint);
                        if (poly == null) continue;

                        Color outline = (config.color() != null ? config.color() : new Color(0, 200, 255));

                        if (config.fill())
                        {
                            Color fill = new Color(outline.getRed(), outline.getGreen(), outline.getBlue(), config.fillAlpha());
                            graphics.setColor(fill);
                            graphics.fillPolygon(poly);
                        }

                        graphics.setColor(outline);
                        graphics.drawPolygon(poly);
                    }
                }
            }
        }

        return null;
    }

    // removed tile-memory/events

    private boolean isOreWeCareAbout(String lowerName)
    {
        // Filter by name and user config toggles
        // no master toggle
        if (lowerName.contains("rune essence") || lowerName.equals("rune essence")) return config.runeEssence();
        if (lowerName.equals("clay rocks") || lowerName.equals("clay")) return config.clay();
        if (lowerName.contains("copper")) return config.copper();
        if (lowerName.contains("tin")) return config.tin();
        if (lowerName.contains("blurite")) return config.blurite();
        if (lowerName.contains("limestone")) return config.limestone();
        if (lowerName.contains("iron")) return config.iron();
        if (lowerName.contains("silver")) return config.silver();
        if (lowerName.contains("volcanic ash") || lowerName.contains("ash pile")) return config.volcanicAsh();
        if (lowerName.contains("coal")) return config.coal();
        if (lowerName.contains("pure essence") || lowerName.equals("pure essence")) return config.pureEssence();
        if (lowerName.contains("pay-dirt") || lowerName.contains("pay dirt") || lowerName.contains("paydirt")) return config.payDirt();
        if (lowerName.contains("sandstone")) return config.sandstone();
        if (lowerName.contains("gold")) return config.gold();
        if (lowerName.contains("gem rock") || lowerName.equals("gem rocks")) return config.gemRocks();
        if (lowerName.contains("granite")) return config.granite();
        if (lowerName.contains("mithril")) return config.mithril();
        if (lowerName.contains("lovakite")) return config.lovakite();
        if (lowerName.contains("adamantite") || lowerName.contains("adamant")) return config.adamantite();
        if (lowerName.contains("runite") || lowerName.contains("rune rock")) return config.runite();
        if (lowerName.contains("amethyst")) return config.amethyst();
        // Fallback generic rocks off
        return false;
    }

    // removed unused helpers

    private boolean isDepletedRock(ObjectComposition comp)
    {
        // Heuristic: many depleted rocks have "depleted", "empty", or specific depleted names
        String n = comp.getName();
        if (n == null) return false;
        String lower = n.toLowerCase();
        if (lower.contains("depleted") || lower.contains("empty")) return true;
        // Many empty rocks are just named "Rocks"
        if (lower.equals("rocks")) return true;
        return false;
    }
}


