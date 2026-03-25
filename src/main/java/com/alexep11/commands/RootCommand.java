package com.alexep11.commands;

import picocli.CommandLine.Command;

@Command(name = "app", description = "main CLI", subcommands = {
        PingPongCommand.class,
        CountWordsCommand.class,
        OrginizeFilesCommand.class
})
public class RootCommand implements Runnable {
    @Override
    public void run() {
    }
}
