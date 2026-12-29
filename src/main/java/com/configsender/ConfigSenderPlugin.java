package com.configsender;

import com.zenith.plugin.api.Plugin;
import com.zenith.plugin.api.PluginAPI;
import com.zenith.plugin.api.ZenithProxyPlugin;

@Plugin(
    id = BuildConstants.PLUGIN_ID,
    version = BuildConstants.VERSION,
    description = "Sends the proxy's config.json to Discord",
    authors = {"tweaky-lion"},
    mcVersions = {BuildConstants.MC_VERSION}
)
public class ConfigSenderPlugin implements ZenithProxyPlugin {
    @Override
    public void onLoad(PluginAPI api) {
        api.registerCommand(new SendConfigCommand());
    }
}
