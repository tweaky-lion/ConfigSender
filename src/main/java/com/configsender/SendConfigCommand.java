package com.configsender;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.zenith.command.api.Command;
import com.zenith.command.api.CommandCategory;
import com.zenith.command.api.CommandContext;
import com.zenith.command.api.CommandUsage;
import com.zenith.discord.Embed;
import com.zenith.network.client.Authenticator;

import java.io.IOException;
import java.nio.file.Files;

import static com.zenith.Globals.CONFIG;

public class SendConfigCommand extends Command {

    @Override
    public CommandUsage commandUsage() {
        return CommandUsage.builder()
                .name("sendConfig")
                .category(CommandCategory.MANAGE)
                .description("Sends the Minecraft authentication cache as a file.")
                .build();
    }

    @Override
    public LiteralArgumentBuilder<CommandContext> register() {
        return command("sendConfig")
                .requires(Command::validateAccountOwner)
                .executes(c -> {
                    var embed = c.getSource().getEmbed();

                    try {
                        var authCacheFile = Authenticator.AUTH_CACHE_FILE;

                        if (!authCacheFile.exists()) {
                            embed.title("Auth Cache Not Found")
                                    .description("mc_auth_cache.json does not exist.")
                                    .errorColor();

                            return OK;
                        }

                        embed.title("Minecraft Auth Cache")
                                .fileAttachment(
                                        new Embed.FileAttachment(
                                                "mc_auth_cache_" + CONFIG.authentication.username + ".json",
                                                Files.readAllBytes(authCacheFile.toPath())
                                        )
                                )
                                .primaryColor();

                    } catch (IOException e) {
                        embed.title("Failed to Read Auth Cache")
                                .description(e.toString())
                                .errorColor();
                    }

                    return OK;
                });
    }
}