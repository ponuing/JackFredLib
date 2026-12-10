package red.jackf.jackfredlib.api.colour;

import net.minecraft.world.item.DyeColor;

/**
 * Collection of common colour values.
 */
@SuppressWarnings("unused")
public class Colours {
    /**
     * The colour red.
     */
    public static final Colour RED = Colour.fromRGB(255, 0, 0);
    /**
     * The colour orange.
     */
    public static final Colour ORANGE = Colour.fromRGB(255, 106, 0);
    /**
     * The colour yellow.
     */
    public static final Colour YELLOW = Colour.fromRGB(255, 216, 0);
    /**
     * The colour lime.
     */
    public static final Colour LIME = Colour.fromRGB(182, 255, 0);
    /**
     * The colour green.
     */
    public static final Colour GREEN = Colour.fromRGB(0, 255, 0);
    /**
     * The colour dark green.
     */
    public static final Colour DARK_GREEN = Colour.fromRGB(0, 153, 0);
    /**
     * The colour aquamarine.
     */
    public static final Colour AQUAMARINE = Colour.fromRGB(0, 255, 144);
    /**
     * The colour cyan.
     */
    public static final Colour CYAN = Colour.fromRGB(0, 255, 255);
    /**
     * The colour light blue.
     */
    public static final Colour LIGHT_BLUE = Colour.fromRGB(0, 148, 255);
    /**
     * The colour blue.
     */
    public static final Colour BLUE = Colour.fromRGB(0, 38, 255);
    /**
     * The colour purple.
     */
    public static final Colour PURPLE = Colour.fromRGB(170, 0, 255);
    /**
     * The colour magenta.
     */
    public static final Colour MAGENTA = Colour.fromRGB(255, 0, 255);
    /**
     * The colour pink.
     */
    public static final Colour PINK = Colour.fromRGB(255, 127, 237);
    /**
     * The colour hot pink.
     */
    public static final Colour HOT_PINK = Colour.fromRGB(255, 0, 110);
    /**
     * The colour white.
     */
    public static final Colour WHITE = Colour.fromRGB(255, 255, 255);
    /**
     * The colour light gray.
     */
    public static final Colour LIGHT_GRAY = WHITE.scaleBrightness(0.75f);
    /**
     * The colour gray.
     */
    public static final Colour GRAY = WHITE.scaleBrightness(0.5f);
    /**
     * The colour dark gray.
     */
    public static final Colour DARK_GRAY = WHITE.scaleBrightness(0.25f);
    /**
     * The colour black.
     */
    public static final Colour BLACK = Colour.fromRGB(0, 0, 0);

    /**
     * Set of colours matching the colours for Minecraft's {@link DyeColor}s, using their text colour value.
     */
    public static class TextColours {
        /**
         * Equal to Minecraft's red dye text colour.
         */
        public static final Colour RED = Colour.fromInt(0xFFFF0000);
        /**
         * Equal to Minecraft's orange dye text colour.
         */
        public static final Colour ORANGE = Colour.fromInt(0xFFFF681F);
        /**
         * Equal to Minecraft's yellow dye text colour.
         */
        public static final Colour YELLOW = Colour.fromInt(0xFFFFFF00);
        /**
         * Equal to Minecraft's lime dye text colour.
         */
        public static final Colour LIME = Colour.fromInt(0xFFBFFF00);
        /**
         * Equal to Minecraft's green dye text colour.
         */
        public static final Colour GREEN = Colour.fromInt(0xFF00FF00);
        /**
         * Equal to Minecraft's cyan dye text colour.
         */
        public static final Colour CYAN = Colour.fromInt(0xFF00FFFF);
        /**
         * Equal to Minecraft's light blue dye text colour.
         */
        public static final Colour LIGHT_BLUE = Colour.fromInt(0xFF9AC0CD);
        /**
         * Equal to Minecraft's blue dye text colour.
         */
        public static final Colour BLUE = Colour.fromInt(0xFF0000FF);
        /**
         * Equal to Minecraft's purple dye text colour.
         */
        public static final Colour PURPLE = Colour.fromInt(0xFFA020F0);
        /**
         * Equal to Minecraft's magenta dye text colour.
         */
        public static final Colour MAGENTA = Colour.fromInt(0xFFFF00FF);
        /**
         * Equal to Minecraft's pink dye text colour.
         */
        public static final Colour PINK = Colour.fromInt(0xFFFF69B4);
        /**
         * Equal to Minecraft's brown dye text colour.
         */
        public static final Colour BROWN = Colour.fromInt(0xFF8B4513);
        /**
         * Equal to Minecraft's white dye text colour.
         */
        public static final Colour WHITE = Colour.fromInt(0xFFFFFFFF);
        /**
         * Equal to Minecraft's light gray dye text colour.
         */
        public static final Colour LIGHT_GRAY = Colour.fromInt(0xFFD3D3D3);
        /**
         * Equal to Minecraft's gray dye text colour.
         */
        public static final Colour GRAY = Colour.fromInt(0xFF808080);
        /**
         * Equal to Minecraft's black dye text colour.
         */
        public static final Colour BLACK = Colour.fromInt(0xFF000000);
    }
}
