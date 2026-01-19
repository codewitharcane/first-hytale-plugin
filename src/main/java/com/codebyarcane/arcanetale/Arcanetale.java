package com.codebyarcane.arcanetale;

import com.codebyarcane.arcanetale.commands.HelloCommand;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;

public class Arcanetale extends JavaPlugin {

    public Arcanetale(@NonNullDecl JavaPluginInit init) {
        super(init);
    }

    @Override
    protected void setup() {
        super.setup();
        getCommandRegistry().registerCommand(new HelloCommand("hello", "says hello to the player!"));
                // /hello <- in chat
    }
}
