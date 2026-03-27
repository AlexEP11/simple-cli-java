package com.alexep11.commands;

import picocli.CommandLine.Command;

@Command(name = "yan", description = "main CLI", version = "yan 1.1.0", mixinStandardHelpOptions = true, subcommands = {
        PingPongCommand.class,
        OrginizeFilesCommand.class
})
public class RootCommand implements Runnable {
    @Override
    public void run() {
        System.out.println("Use --help to see available commands.");
    }
}
