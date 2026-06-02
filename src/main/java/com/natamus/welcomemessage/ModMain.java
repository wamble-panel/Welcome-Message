package com.natamus.welcomemessage;

import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import com.natamus.welcomemessage.config.ConfigHandler;
import com.natamus.welcomemessage.data.Constants;
import com.natamus.welcomemessage.event.RegisterPlayerEvents;
import com.natamus.welcomemessage.util.Reference;
import com.natamus.hybrid.functions.ConfigFunctions;

import javax.annotation.Nonnull;

public class ModMain extends JavaPlugin {

    private static ModMain INSTANCE;

    public ModMain(@Nonnull JavaPluginInit init) {
        super(init);

        INSTANCE = this;

        ConfigHandler.config = this.withConfig(ConfigFunctions.getConfigName(Reference.NAME), new ConfigHandler().getCodec());
    }

    @Override
    protected void setup() {
        Constants.LOGGER.atInfo().log("Loading " + Reference.NAME + " version " + Reference.VERSION + ".");

        ConfigFunctions.processConfigSetup(this, ConfigHandler.config);

        RegisterPlayerEvents.init(this.getEventRegistry());
    }

    public static ModMain getInstance() {
        return INSTANCE;
    }
}