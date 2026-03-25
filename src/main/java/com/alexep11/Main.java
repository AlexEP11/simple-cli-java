package com.alexep11;

import com.alexep11.commands.RootCommand;

import picocli.CommandLine;

public class Main {
    public static void main(String[] args) {

        int exec = new CommandLine(new RootCommand()).execute(args);
        System.exit(exec);
    }
}