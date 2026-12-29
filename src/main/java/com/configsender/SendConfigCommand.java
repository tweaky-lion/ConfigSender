package com.configsender;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.zenith.command.api.Command;
import com.zenith.command.api.CommandCategory;
import com.zenith.command.api.CommandContext;
import com.zenith.command.api.CommandUsage;
import com.zenith.discord.Embed;

import java.io.IOException;
import java.nio.file.Files;

import static com.zenith.Globals.CONFIG;
import static com.zenith.Globals.CONFIG_FILE;

public class SendConfigCommand extends Command {
    @Override
    public CommandUsage commandUsage() {
        return CommandUsage.builder()
            .name("sendConfig")
            .category(CommandCategory.MANAGE)
            .description("Sends the proxy's config.json as a file. It contains secrets such as the Discord bot token.")
            .build();
    }

    @Override
    public LiteralArgumentBuilder<CommandContext> register() {
        // config.json holds the bot token and login details, so account owner only
        return command("sendConfig").requires(Command::validateAccountOwner).executes(c -> {
            var embed = c.getSource().getEmbed();
            try {
                var name = "config_" + CONFIG.authentication.username + ".json";
                embed.title("Config")
                    .fileAttachment(new Embed.FileAttachment(name, Files.readAllBytes(CONFIG_FILE.toPath())))
                    .primaryColor();
            } catch (IOException e) {
                embed.title("Failed to read config")
                    .description(e.toString())
                    .errorColor();
            }
            return OK;
        });
    }
}
