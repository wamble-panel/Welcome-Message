package com.natamus.welcomemessage.util;

import com.natamus.welcomemessage.config.ConfigHandler;
import com.natamus.hybrid.functions.ColourFunctions;

import javax.annotation.Nullable;
import java.awt.*;

public class Util {
        public static String getWelcomeMessage(int i) {
        return switch (i) {
                        case 1 -> ConfigHandler.getConfigHandler().welcomeMessageLine1;
                        case 2 -> ConfigHandler.getConfigHandler().welcomeMessageLine2;
                        case 3 -> ConfigHandler.getConfigHandler().welcomeMessageLine3;
                        case 4 -> ConfigHandler.getConfigHandler().welcomeMessageLine4;
                        default -> "";
                };
        }

        @Nullable
        public static Color getWelcomeMessageConfigColour(int i) {
                String rawRGBString = switch (i) {
                        case 1 -> ConfigHandler.getConfigHandler().welcomeMessageRGBLine1;
                        case 2 -> ConfigHandler.getConfigHandler().welcomeMessageRGBLine2;
                        case 3 -> ConfigHandler.getConfigHandler().welcomeMessageRGBLine3;
                        case 4 -> ConfigHandler.getConfigHandler().welcomeMessageRGBLine4;
                        default -> "";
                };

                String[] rgbSplit = rawRGBString.split(",");
                if (rgbSplit.length != 3) {
                        return null;
                }

                int r, g, b;
                try {
                        r = Integer.parseInt(rgbSplit[0]);
                        g = Integer.parseInt(rgbSplit[1]);
                        b = Integer.parseInt(rgbSplit[2]);
                }
                catch (NumberFormatException ex) {
                        return null;
                }

                return ColourFunctions.getSafeColour(r, g, b);
        }
}