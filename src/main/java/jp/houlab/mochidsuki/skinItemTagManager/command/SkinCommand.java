package jp.houlab.mochidsuki.skinItemTagManager.command;

import jp.houlab.mochidsuki.skinItemTagManager.SkinItemTagManagerMain;
import jp.houlab.mochidsuki.skinItemTagManager.data.SkinType;
import jp.houlab.mochidsuki.skinItemTagManager.locker.HomeLocker;
import jp.houlab.mochidsuki.skinItemTagManager.manager.SkinDataManager;
import jp.houlab.mochidsuki.skinItemTagManager.util.SkinDisplayHelper;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

public class SkinCommand implements CommandExecutor, TabCompleter {

    private final SkinItemTagManagerMain plugin;
    private final SkinDataManager skinDataManager;

    public SkinCommand(SkinItemTagManagerMain plugin) {
        this.plugin = plugin;
        this.skinDataManager = plugin.getSkinDataManager();
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (args.length == 0) {
            if (sender instanceof Player player) {
                player.openInventory(new HomeLocker(player, plugin).getInventory());
                return true;
            } else {
                sender.sendMessage(Component.text("§cプレイヤーのみが実行できます"));
                return true;
            }
        }

        String subCommand = args[0].toLowerCase();

        switch (subCommand) {
            case "give" -> {
                return handleGiveCommand(sender, args);
            }
            case "remove" -> {
                return handleRemoveCommand(sender, args);
            }
            case "list" -> {
                return handleListCommand(sender, args);
            }
            case "reload" -> {
                return handleReloadCommand(sender);
            }
            default -> {
                sendHelpMessage(sender);
                return true;
            }
        }
    }

    private boolean handleGiveCommand(CommandSender sender, String[] args) {
        if (!sender.hasPermission("skinitemtagmanager.admin")) {
            sender.sendMessage(Component.text("§c権限がありません"));
            return true;
        }

        if (args.length < 4) {
            sender.sendMessage(Component.text("§c使用法: /skin give <プレイヤー> <スキンタイプ> <スキンID>"));
            return true;
        }

        Player target = Bukkit.getPlayer(args[1]);
        if (target == null) {
            sender.sendMessage(Component.text("§cプレイヤーが見つかりません: " + args[1]));
            return true;
        }

        SkinType skinType = parseSkinType(args[2]);
        if (skinType == null) {
            sender.sendMessage(Component.text("§c無効なスキンタイプ: " + args[2]));
            return true;
        }

        String skinId = args[3];

        // 防具装飾の場合、形式チェック
        if (skinType.isArmorTrim() && !isValidArmorTrimFormat(skinId)) {
            sender.sendMessage(Component.text("§c無効な防具装飾形式: " + skinId + " (正しい形式: pattern_material)"));
            return true;
        }

        skinDataManager.addSkinToPlayer(target.getUniqueId(), skinType, skinId);

        String displayName = SkinDisplayHelper.getDisplayName(skinType, skinId);
        sender.sendMessage(Component.text("§a" + target.getName() + " に " + skinType.getDisplayName() + "スキン「" + displayName + "」を付与しました"));
        target.sendMessage(Component.text("§a" + skinType.getDisplayName() + "スキン「" + displayName + "」を取得しました！"));

        return true;
    }

    private boolean handleRemoveCommand(CommandSender sender, String[] args) {
        if (!sender.hasPermission("skinitemtagmanager.admin")) {
            sender.sendMessage(Component.text("§c権限がありません"));
            return true;
        }

        if (args.length < 4) {
            sender.sendMessage(Component.text("§c使用法: /skin remove <プレイヤー> <スキンタイプ> <スキンID>"));
            return true;
        }

        Player target = Bukkit.getPlayer(args[1]);
        if (target == null) {
            sender.sendMessage(Component.text("§cプレイヤーが見つかりません: " + args[1]));
            return true;
        }

        SkinType skinType = parseSkinType(args[2]);
        if (skinType == null) {
            sender.sendMessage(Component.text("§c無効なスキンタイプ: " + args[2]));
            return true;
        }

        String skinId = args[3];
        if (!skinDataManager.hasOwnedSkin(target.getUniqueId(), skinType, skinId)) {
            sender.sendMessage(Component.text("§c" + target.getName() + " は「" + skinId + "」を所有していません"));
            return true;
        }

        skinDataManager.removeSkinFromPlayer(target.getUniqueId(), skinType, skinId);

        sender.sendMessage(Component.text("§a" + target.getName() + " から " + skinType.getDisplayName() + "スキン「" + skinId + "」を削除しました"));
        target.sendMessage(Component.text("§c" + skinType.getDisplayName() + "スキン「" + skinId + "」が削除されました"));

        return true;
    }

    private boolean handleListCommand(CommandSender sender, String[] args) {
        if (!sender.hasPermission("skinitemtagmanager.admin")) {
            sender.sendMessage(Component.text("§c権限がありません"));
            return true;
        }

        if (args.length < 2) {
            sender.sendMessage(Component.text("§c使用法: /skin list <プレイヤー>"));
            return true;
        }

        Player target = Bukkit.getPlayer(args[1]);
        if (target == null) {
            sender.sendMessage(Component.text("§cプレイヤーが見つかりません: " + args[1]));
            return true;
        }

        sender.sendMessage(Component.text("§6=== " + target.getName() + " のスキン一覧 ==="));

        for (SkinType skinType : SkinType.values()) {
            List<String> ownedSkins = skinDataManager.getOwnedSkins(target.getUniqueId(), skinType);
            String selectedSkin = skinDataManager.getSelectedSkin(target.getUniqueId(), skinType);

            sender.sendMessage(Component.text("§e" + skinType.getDisplayName() + ": " + ownedSkins.size() + "個"));
            if (selectedSkin != null) {
                sender.sendMessage(Component.text("  §a選択中: " + selectedSkin));
            }
            if (!ownedSkins.isEmpty()) {
                sender.sendMessage(Component.text("  §7所有: " + String.join(", ", ownedSkins)));
            }
        }

        return true;
    }

    private boolean handleReloadCommand(CommandSender sender) {
        if (!sender.hasPermission("skinitemtagmanager.admin")) {
            sender.sendMessage(Component.text("§c権限がありません"));
            return true;
        }

        plugin.getPluginConfig().loadConfig();
        sender.sendMessage(Component.text("§a設定ファイルをリロードしました"));

        return true;
    }

    private SkinType parseSkinType(String input) {
        return switch (input.toLowerCase()) {
            case "head", "helmet", "ヘルメット" -> SkinType.HEAD;
            case "chest", "chestplate", "チェストプレート" -> SkinType.CHEST_PLATE;
            case "legs", "leggings", "レギンス" -> SkinType.LEGGINGS;
            case "boots", "ブーツ" -> SkinType.BOOTS;
            case "jetpack", "elytra", "降下パーティクル" -> SkinType.JET_PACK;
            default -> null;
        };
    }

    private void sendHelpMessage(CommandSender sender) {
        sender.sendMessage(Component.text("§6=== SkinItemTagManager ヘルプ ==="));
        sender.sendMessage(Component.text("§e/skin §7- ロッカーを開く（プレイヤーのみ）"));
        if (sender.hasPermission("skinitemtagmanager.admin")) {
            sender.sendMessage(Component.text("§e/skin give <プレイヤー> <スキンタイプ> <スキンID> §7- スキンを付与"));
            sender.sendMessage(Component.text("§e/skin remove <プレイヤー> <スキンタイプ> <スキンID> §7- スキンを削除"));
            sender.sendMessage(Component.text("§e/skin list <プレイヤー> §7- プレイヤーのスキンを表示"));
            sender.sendMessage(Component.text("§e/skin reload §7- 設定リロード"));
            sender.sendMessage(Component.text(""));
            sender.sendMessage(Component.text("§7スキンタイプ: head, chest, legs, boots, jetpack"));
            sender.sendMessage(Component.text("§7防具装飾形式: pattern_material (例: coast_amethyst)"));
            sender.sendMessage(Component.text("§7パーティクル形式: 任意の文字列"));
        }
    }

    private boolean isValidArmorTrimFormat(String skinId) {
        if (skinId == null || skinId.isEmpty()) return false;
        String[] parts = skinId.split("_");
        return parts.length == 2 && !parts[0].isEmpty() && !parts[1].isEmpty();
    }

    @Override
    public @Nullable List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command, @NotNull String alias, @NotNull String[] args) {
        List<String> completions = new ArrayList<>();

        if (args.length == 1) {
            List<String> subCommands = Arrays.asList("give", "remove", "list", "reload");
            for (String subCommand : subCommands) {
                if (subCommand.startsWith(args[0].toLowerCase())) {
                    completions.add(subCommand);
                }
            }
        } else if (args.length == 2 && !args[0].equalsIgnoreCase("reload")) {
            for (Player player : Bukkit.getOnlinePlayers()) {
                if (player.getName().toLowerCase().startsWith(args[1].toLowerCase())) {
                    completions.add(player.getName());
                }
            }
        } else if (args.length == 3 && (args[0].equalsIgnoreCase("give") || args[0].equalsIgnoreCase("remove"))) {
            List<String> skinTypes = Arrays.asList("head", "chest", "legs", "boots", "jetpack");
            for (String skinType : skinTypes) {
                if (skinType.startsWith(args[2].toLowerCase())) {
                    completions.add(skinType);
                }
            }
        }

        return completions;
    }
}