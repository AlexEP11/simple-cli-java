package com.alexep11.commands;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Optional;

import picocli.CommandLine.Command;
import picocli.CommandLine.Option;

@Command(name = "count", description = "Count how many words are in a text file (.txt)")
public class CountWordsCommand implements Runnable {

    @Option(names = { "--p", "--path" }, description = "The path file", required = true)
    String path;

    @Option(names = { "--w", "--word" }, description = "The word to count")
    Optional<String> word;

    @Override
    public void run() {

        if (path == null || path.trim().isEmpty()) {
            System.out.println("You need to put a file path");
            return;
        }

        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(path), StandardCharsets.UTF_8))) {

            String line;
            int total = 0;
            int count = 0;

            while ((line = br.readLine()) != null) {
                String[] splitWords = line.split("[^\\p{L}\\p{N}]+");
                for (String w : splitWords) {
                    System.out.println(w);
                    if (!w.trim().isEmpty()) {
                        total++;
                    }

                    if (word.isPresent() && word.get().trim().equalsIgnoreCase(w.trim())) {
                        count++;
                    }
                }
            }

            if (word.isPresent()) {

                System.out.println("The word: " + word.get().trim() + " apears " + count + " times");
            } else {
                System.out.println("The file cointains " + total + " words");
            }

        } catch (IOException e) {
            System.out.println("Invalid path file: " + e.getMessage());
        }

    }
}
