package com.alexep11.commands;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

import com.alexep11.core.executor.DryRunExecutor;
import com.alexep11.core.executor.FileExecutor;
import com.alexep11.core.executor.PlanExecutor;
import com.alexep11.core.executor.RealFileExecutor;
import com.alexep11.core.model.MoveOperation;
import com.alexep11.core.planner.OrganizerPlanner;
import com.alexep11.core.scanner.FileScanner;

import picocli.CommandLine.Command;
import picocli.CommandLine.Option;
import picocli.CommandLine.Parameters;

@Command(name = "organize", description = "Organize the files from a path into folders", mixinStandardHelpOptions = true)
public class OrginizeFilesCommand implements Runnable {

    @Parameters(index = "0", description = "The files path where will organize the files")
    String path;

    @Option(names = { "--overwrite" }, description = "Overwrite the files in the new directories")
    boolean overwrite;

    @Option(names = { "-e", "--extension" }, description = "Specify the extension that you want organize")
    String extension;

    @Option(names = "--dry-run", description = "Execute a test for a organize command")
    boolean dryRun;

    @Override
    public void run() {

        try {
            Path root = Path.of(path);

            if (!Files.exists(root) || !Files.isDirectory(root)) {
                System.out.println("Invalid directory");
                return;
            }

            List<Path> files = FileScanner.scan(root);

            List<MoveOperation> plan = OrganizerPlanner.buildPlan(files, root, Optional.ofNullable(extension));

            System.out.println("Planned operations: " + plan.size());

            FileExecutor executor = dryRun ? new DryRunExecutor() : new RealFileExecutor(overwrite);

            PlanExecutor.execute(plan, executor);

        } catch (IOException e) {
            System.out.println("Fatal error: " + e.getMessage());
        }

    }
}
