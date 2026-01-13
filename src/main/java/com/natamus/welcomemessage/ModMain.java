package com.natamus.welcomemessage;

import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import com.natamus.welcomemessage.config.ConfigHandler;
import com.natamus.welcomemessage.data.Constants;
import com.natamus.welcomemessage.event.RegisterPlayerEvents;
import com.natamus.welcomemessage.util.Reference;
import com.natamus.hybrid.functions.ConfigFunctions;

import javax.annotation.Nonnull;

public class ModMain extends JavaPlugin [1m{[0m

    private static ModMain INSTANCE;

    public [1;35mModMain[0m[1m([0m@Nonnull JavaPluginInit init[1m)[0m [1m{[0m
        [1;35msuper[0m[1m([0minit[1m)[0m;

        INSTANCE = this;

        ConfigHandler.config = [1;35mthis.withConfig[0m[1m([0m[1;35mConfigFunctions.getConfigName[0m[1m([0mReference.NAME[1m)[0m, new [1;35mConfigHandler[0m[1m([0m[1m)[0m[1;35m.getCodec[0m[1m([0m[1m)[0m[1m)[0m;
    [1m}[0m

    @Override
    protected void [1;35msetup[0m[1m([0m[1m)[0m [1m{[0m
        [1;35mConstants.LOGGER.atInfo[0m[1m([0m[1m)[0m[1;35m.log[0m[1m([0m[32m"Loading "[0m + Reference.NAME + [32m" version "[0m + Reference.VERSION + [32m"."[0m[1m)[0m;

        [1;35mConfigFunctions.processConfigSetup[0m[1m([0mthis, ConfigHandler.config[1m)[0m;

        [1;35mRegisterPlayerEvents.init[0m[1m([0m[1;35mthis.getEventRegistry[0m[1m([0m[1m)[0m[1m)[0m;
    [1m}[0m

    public static ModMain [1;35mgetInstance[0m[1m([0m[1m)[0m [1m{[0m
        return INSTANCE;
    [1m}[0m
[1m}[0m