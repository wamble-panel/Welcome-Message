package com.natamus.welcomemessage.config;

import com.hypixel.hytale.codec.builder.BuilderCodec;
import com.hypixel.hytale.server.core.util.Config;
import com.natamus.hybrid.functions.ConfigFunctions;

public class ConfigHandler [1m{[0m
    [35m/[0m[35m/[0m Config
    public static Config[1m<[0m[1;95mConfigHandler[0m[1m>[0m config;

    [35m/[0m[35m/[0m Fields
    public String welcomeMessageLine1 = [32m"Welcome, %username%!"[0m;
    public String welcomeMessageRGBLine1 = [32m"255,170,0"[0m;

    public String welcomeMessageLine2 = [32m""[0m;
    public String welcomeMessageRGBLine2 = [32m"0,0,0"[0m;

    public String welcomeMessageLine3 = [32m""[0m;
    public String welcomeMessageRGBLine3 = [32m"0,0,0"[0m;

    public String welcomeMessageLine4 = [32m""[0m;
    public String welcomeMessageRGBLine4 = [32m"0,0,0"[0m;

    [35m/[0m[35m/[0m Internal
    private final BuilderCodec[1m<[0m[1;95mConfigHandler[0m[1m>[0m codec;

    public [1;35mConfigHandler[0m[1m([0m[1m)[0m [1m{[0m
        this.codec = [1;35mConfigFunctions.buildCodec[0m[1m([0mConfigHandler.class[1m)[0m;
    [1m}[0m

        public BuilderCodec[1m<[0m[1;95mConfigHandler[0m[1m>[0m [1;35mgetCodec[0m[1m([0m[1m)[0m [1m{[0m
                return codec;
        [1m}[0m

    public static ConfigHandler [1;35mgetConfigHandler[0m[1m([0m[1m)[0m [1m{[0m
        return [1;35mconfig.get[0m[1m([0m[1m)[0m;
    [1m}[0m
[1m}[0m