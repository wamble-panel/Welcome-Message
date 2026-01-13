package com.natamus.welcomemessage.event;

import com.hypixel.hytale.event.EventRegistry;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.event.events.player.PlayerReadyEvent;
import com.natamus.welcomemessage.util.Util;

import java.awt.*;

public class RegisterPlayerEvents [1m{[0m
        public static void [1;35minit[0m[1m([0mEventRegistry eventRegistry[1m)[0m [1m{[0m
                [1;35meventRegistry.registerGlobal[0m[1m([0mPlayerReadyEvent.class, RegisterPlayerEvents::onPlayerReadyEvent[1m)[0m;
        [1m}[0m

        private static void [1;35monPlayerReadyEvent[0m[1m([0mPlayerReadyEvent e[1m)[0m [1m{[0m
                Player player = [1;35me.getPlayer[0m[1m([0m[1m)[0m;

                for [1m([0mint i = [1;36m1[0m; i <= [1;36m4[0m; i++[1m)[0m [1m{[0m
                        String welcomeMessage = [1;35mUtil.getWelcomeMessage[0m[1m([0mi[1m)[0m;
                        welcomeMessage = [1;35mwelcomeMessage.replace[0m[1m([0m[32m"%username%"[0m, [1;35mplayer.getDisplayName[0m[1m([0m[1m)[0m[1m)[0m;

                        if [1m([0m![1;35mwelcomeMessage.isEmpty[0m[1m([0m[1m)[0m[1m)[0m [1m{[0m
                                Color messageColour = [1;35mUtil.getWelcomeMessageConfigColour[0m[1m([0mi[1m)[0m;
                                if [1m([0mmessageColour == null[1m)[0m [1m{[0m
                                        continue;
                                [1m}[0m

                                [1;35mplayer.sendMessage[0m[1m([0m[1;35mMessage.raw[0m[1m([0mwelcomeMessage[1m)[0m[1;35m.color[0m[1m([0mmessageColour[1m)[0m[1m)[0m;
                        [1m}[0m
                [1m}[0m
        [1m}[0m
[1m}[0m
