package com.alexep11.commands;

import picocli.CommandLine.Command;

@Command(name = "ping", description = "Response with a 'pong!'")
public class PingPongCommand implements Runnable {
    @Override
    public void run() {
        System.out.println("pong!");
    }
}
