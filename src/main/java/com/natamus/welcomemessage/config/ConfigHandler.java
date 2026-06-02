package com.natamus.welcomemessage.config;

import com.hypixel.hytale.codec.builder.BuilderCodec;
import com.hypixel.hytale.server.core.util.Config;
import com.natamus.hybrid.functions.ConfigFunctions;

public class ConfigHandler {
    // Config
    public static Config<ConfigHandler> config;

    // Fields
    public String welcomeMessageLine1 = "Welcome, %username%!";
    public String welcomeMessageRGBLine1 = "255,170,0";

    public String welcomeMessageLine2 = "";
    public String welcomeMessageRGBLine2 = "0,0,0";

    public String welcomeMessageLine3 = "";
    public String welcomeMessageRGBLine3 = "0,0,0";

    public String welcomeMessageLine4 = "";
    public String welcomeMessageRGBLine4 = "0,0,0";

    // Internal
    private final BuilderCodec<ConfigHandler> codec;

    public ConfigHandler() {
        this.codec = ConfigFunctions.buildCodec(ConfigHandler.class);
    }

        public BuilderCodec<ConfigHandler> getCodec() {
                return codec;
        }

    public static ConfigHandler getConfigHandler() {
        return config.get();
    }
}