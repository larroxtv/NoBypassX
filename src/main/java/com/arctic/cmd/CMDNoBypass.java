package com.arctic.cmd;

import com.arctic.NoBypass;
import com.arctic.util.Util;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;

import java.util.List;
import java.util.UUID;

public class CMDNoBypass implements CommandExecutor, TabCompleter {

    private final Util util;
    private final NoBypass main;

    public CMDNoBypass(NoBypass main, Util util) {
        this.main = main;
        this.util = util;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        if (!(sender instanceof Player player)) {
            sender.sendMessage("Nur Spieler können diesen Befehl nutzen.");
            return true;
        }

        if (args.length == 0) {
            sender.sendMessage(util.prefix + "Usage: §c/nobypass <reload|togglenotify>");
            return false;
        }

        if (args[0].equalsIgnoreCase("reload")) {
            main.reloadConfig();
            util.loadConfigValues();
            sender.sendMessage(util.prefix + "Config §asucessfully§7 reloaded.");
            return true;
        }

        if (args[0].equalsIgnoreCase("togglenotify")) {
            UUID uuid = player.getUniqueId();
            boolean currently = main.notifyToggles.getOrDefault(uuid, true);
            main.notifyToggles.put(uuid, !currently);

            if (!currently) {
                player.sendMessage(util.prefix + "§aBenachrichtigungen aktiviert.");
            } else {
                player.sendMessage(util.prefix + "§cBenachrichtigungen deaktiviert.");
            }
            return true;
        }

        sender.sendMessage(util.prefix + "Usage: §c/nobypass <reload|togglenotify>");
        return false;
    }

    @Override
    public List<String> onTabComplete(CommandSender commandSender, Command command, String s, String[] strings) {
        if (strings.length == 1) {
            return List.of("reload", "togglenotify");
        }
        return List.of();
    }
}
