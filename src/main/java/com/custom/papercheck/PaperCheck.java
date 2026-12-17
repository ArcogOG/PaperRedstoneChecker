package com.custom.papercheck;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public class PaperCheck extends JavaPlugin implements CommandExecutor, TabCompleter {

    @Override
    public void onEnable() {
        if (getCommand("papercheck") != null) {
            getCommand("papercheck").setExecutor(this);
            getCommand("papercheck").setTabCompleter(this);
        }
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (args.length == 0) {
            sender.sendMessage(Component.text("Usage: /papercheck <arrowcannon|orbitaltntcannon|stringduper|ender pearl stasis>", NamedTextColor.YELLOW));
            return true;
        }

        // Joins multi-word arguments like "ender pearl stasis"
        String input = String.join(" ", args).toLowerCase().trim();

        switch (input) {
            case "arrowcannon" -> 
                sender.sendMessage(Component.text("Arrow cannon works on your server", NamedTextColor.GREEN));
            case "orbitaltntcannon" -> 
                sender.sendMessage(Component.text("Orbital TNT cannons do not work on your server", NamedTextColor.RED));
            case "stringduper" -> 
                sender.sendMessage(Component.text("string dupers do not work on your server", NamedTextColor.RED));
            case "ender pearl stasis" -> 
                sender.sendMessage(Component.text("Stasis chamber work on your server", NamedTextColor.GREEN));
            default -> 
                sender.sendMessage(Component.text("Unknown check. Options: arrowcannon, orbitaltntcannon, stringduper, ender pearl stasis", NamedTextColor.YELLOW));
        }

        return true;
    }

    @Override
    public List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command, @NotNull String alias, @NotNull String[] args) {
        List<String> options = List.of("arrowcannon", "orbitaltntcannon", "stringduper", "ender pearl stasis");
        List<String> completions = new ArrayList<>();

        if (args.length == 1) {
            String current = args[0].toLowerCase();
            for (String option : options) {
                if (option.startsWith(current)) {
                    completions.add(option);
                }
            }
        }
        return completions;
    }
}
