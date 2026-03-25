package com.alexep11.commands;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

import picocli.CommandLine.Command;
import picocli.CommandLine.Option;

@Command(name = "organize", description = "Organize the files from a path into folders")
public class OrginizeFilesCommand implements Runnable {

    @Option(names = { "--path", "--p" }, description = "The files path where will organize the files", required = true)
    String path;

    @Option(names = { "--overwrite" }, description = "Overwrite the files in the new directories")
    boolean overwrite;

    @Override
    public void run() {

        File dirFile = new File(path);

        if (!dirFile.exists()) {
            System.out.println("The path file doesn't exist");
            return;
        }

        if (!dirFile.isDirectory()) {
            System.out.println("The path file isn't a directory");
            return;
        }

        File[] fileList = dirFile.listFiles();

        if (fileList == null) {
            System.out.println("The program doesn't have the permissions to access the directory");
            return;
        }

        if (fileList.length == 0) {
            System.out.println("The directory is empty");
            return;
        }

        for (File file : fileList) {

            if (!file.isFile())
                continue;

            String extension = getExtensions(file.getName());

            if (extension == null || extension.isEmpty()) {
                extension = "no_extension";
            }

            File directory = new File(path, extension.toUpperCase());

            if (!directory.exists()) {
                directory.mkdirs();
            }

            Path source = file.toPath();
            Path target = Path.of(directory.getPath(), file.getName());

            if (Files.exists(target) && !overwrite) {
                System.out.println("Skipping (already exist): " + target);
                continue;
            }
            try {
                if (overwrite) {
                    Files.move(source, target, StandardCopyOption.REPLACE_EXISTING);
                } else {
                    Files.move(source, target);
                }
                System.out.println("Moved: " + file.getName() + " -> " + extension + "/");
            } catch (IOException e) {
                System.out.println("Error moving the file: " + file.getName());
            }
        }

    }

    public static String getExtensions(String fileName) {
        int lastDot = fileName.lastIndexOf(".");
        if (lastDot <= 0 || lastDot == fileName.length() - 1) {
            return null;
        }
        return fileName.substring(lastDot + 1);
    }
}
