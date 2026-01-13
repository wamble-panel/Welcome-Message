package com.natamus.welcomemessage.util;

import com.natamus.welcomemessage.config.ConfigHandler;
import com.natamus.hybrid.functions.ColourFunctions;

import javax.annotation.Nullable;
import java.awt.*;

public class Util [1m{[0m
        public static String [1;35mgetWelcomeMessage[0m[1m([0mint i[1m)[0m [1m{[0m
        return switch [1m([0mi[1m)[0m [1m{[0m
                        case [1;36m1[0m -> [1;35mConfigHandler.getConfigHandler[0m[1m([0m[1m)[0m.welcomeMessageLine1;
                        case [1;36m2[0m -> [1;35mConfigHandler.getConfigHandler[0m[1m([0m[1m)[0m.welcomeMessageLine2;
                        case [1;36m3[0m -> [1;35mConfigHandler.getConfigHandler[0m[1m([0m[1m)[0m.welcomeMessageLine3;
                        case [1;36m4[0m -> [1;35mConfigHandler.getConfigHandler[0m[1m([0m[1m)[0m.welcomeMessageLine4;
                        default -> [32m""[0m;
                [1m}[0m;
        [1m}[0m

        @Nullable
        public static Color [1;35mgetWelcomeMessageConfigColour[0m[1m([0mint i[1m)[0m [1m{[0m
                String rawRGBString = switch [1m([0mi[1m)[0m [1m{[0m
                        case [1;36m1[0m -> [1;35mConfigHandler.getConfigHandler[0m[1m([0m[1m)[0m.welcomeMessageRGBLine1;
                        case [1;36m2[0m -> [1;35mConfigHandler.getConfigHandler[0m[1m([0m[1m)[0m.welcomeMessageRGBLine2;
                        case [1;36m3[0m -> [1;35mConfigHandler.getConfigHandler[0m[1m([0m[1m)[0m.welcomeMessageRGBLine3;
                        case [1;36m4[0m -> [1;35mConfigHandler.getConfigHandler[0m[1m([0m[1m)[0m.welcomeMessageRGBLine4;
                        default -> [32m""[0m;
                [1m}[0m;

                String[1m[[0m[1m][0m rgbSplit = [1;35mrawRGBString.split[0m[1m([0m[32m","[0m[1m)[0m;
                if [1m([0mrgbSplit.length != [1;36m3[0m[1m)[0m [1m{[0m
                        return null;
                [1m}[0m

                int r, g, b;
                try [1m{[0m
                        r = [1;35mInteger.parseInt[0m[1m([0mrgbSplit[1m[[0m[1;36m0[0m[1m][0m[1m)[0m;
                        g = [1;35mInteger.parseInt[0m[1m([0mrgbSplit[1m[[0m[1;36m1[0m[1m][0m[1m)[0m;
                        b = [1;35mInteger.parseInt[0m[1m([0mrgbSplit[1m[[0m[1;36m2[0m[1m][0m[1m)[0m;
                [1m}[0m
                catch [1m([0mNumberFormatException ex[1m)[0m [1m{[0m
                        return null;
                [1m}[0m

                return [1;35mColourFunctions.getSafeColour[0m[1m([0mr, g, b[1m)[0m;
        [1m}[0m
[1m}[0m