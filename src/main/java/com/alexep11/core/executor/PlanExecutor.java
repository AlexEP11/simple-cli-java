package com.alexep11.core.executor;

import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

import com.alexep11.core.model.MoveOperation;

public class PlanExecutor {

    public static void execute(List<MoveOperation> plan, FileExecutor executor) {

        for (MoveOperation op : plan) {
            try {

                if (executor instanceof RealFileExecutor) {
                    if (Files.exists(op.getTarget())) {
                        System.out.println("Conflit with " + op.getTarget());
                    }
                }

                executor.move(op.getSource(), op.getTarget());
                System.out.println("Processed: " + op.getSource().getFileName());

            } catch (IOException e) {
                System.out.println("Error: " + op.getSource() + " -> " + e.getMessage());
            }
        }

    }
}