package com.arctic.events;

import com.arctic.NoBypass;
import com.arctic.util.Util;
import io.papermc.paper.event.player.AsyncChatEvent;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

import java.util.Set;

public class PlayerChat implements Listener {

    private final NoBypass main;
    private final Util util;

    public PlayerChat(NoBypass main, Util util) {
        this.main = main;
        this.util = util;
    }

    @EventHandler
    public void onPlayerChat(AsyncChatEvent event) {
        if (event.isCancelled()) return;

        Player player = event.getPlayer();
        String message = event.message().toString();

        Set<String> found = main.findSwearWords(message);

        if (!found.isEmpty()) {
            event.setCancelled(true);
            main.onSwearWord(player, false, found, util);
        }
    }

}
