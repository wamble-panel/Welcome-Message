package com.natamus.welcomemessage.event;

import com.hypixel.hytale.event.EventRegistry;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.event.events.player.PlayerReadyEvent;
import com.natamus.welcomemessage.util.Util;

import java.awt.*;

public class RegisterPlayerEvents {
        public static void init(EventRegistry eventRegistry) {
                eventRegistry.registerGlobal(PlayerReadyEvent.class, RegisterPlayerEvents::onPlayerReadyEvent);
        }

        private static void onPlayerReadyEvent(PlayerReadyEvent e) {
                Player player = e.getPlayer();

                for (int i = 1; i <= 4; i++) {
                        String welcomeMessage = Util.getWelcomeMessage(i);
                        welcomeMessage = welcomeMessage.replace("%username%", player.getDisplayName());

                        if (!welcomeMessage.isEmpty()) {
                                Color messageColour = Util.getWelcomeMessageConfigColour(i);
                                if (messageColour == null) {
                                        continue;
                                }

                                player.sendMessage(Message.raw(welcomeMessage).color(messageColour));
                        }
                }
        }
}
