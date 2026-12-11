package me.mrgeneralq.sleepmost.core.commands.subcommands;

import me.mrgeneralq.sleepmost.core.Sleepmost;
import me.mrgeneralq.sleepmost.core.interfaces.IMessageService;
import me.mrgeneralq.sleepmost.core.interfaces.ISubCommand;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;

public class VersionSubCommand implements ISubCommand {

    private final IMessageService messageService;

    public VersionSubCommand(IMessageService messageService) {
        this.messageService = messageService;
    }

    @Override
    public boolean executeCommand(CommandSender sender, Command cmd, String commandLabel, String[] args) {
        Sleepmost plugin = Sleepmost.getInstance();
        String version = plugin == null ? "unknown" : plugin.getDescription().getVersion();

        this.messageService.sendMessage(sender,
                messageService.getMessagePrefixed("&bYou are running TemsSleep version &c%version%&b.")
                        .setPlaceHolder("%version%", version)
                        .build());
        return true;
    }
}
