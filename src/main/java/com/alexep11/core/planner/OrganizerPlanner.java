package com.alexep11.core.planner;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.alexep11.core.model.MoveOperation;

public class OrganizerPlanner {

    public static List<MoveOperation> buildPlan(List<Path> files, Path root, Optional<String> preferedExtension) {

        List<MoveOperation> plan = new ArrayList<>();

        for (Path file : files) {
            String extension = getExtension(file.getFileName().toString());

            if (extension == null) {
                extension = "no_extension";
            }

            extension = extension.toUpperCase();

            if (preferedExtension.isPresent() && !extension.equals(preferedExtension.get().toUpperCase())) {
                continue;
            }

            Path targetDir = root.resolve(extension);
            Path target = targetDir.resolve(file.getFileName());

            plan.add(new MoveOperation(file, target));

        }

        return plan;
    }

    private static String getExtension(String fileName) {
        int lastDot = fileName.lastIndexOf(".");
        if (lastDot <= 0 || lastDot == fileName.length() - 1) {
            return null;
        }
        return fileName.substring(lastDot + 1);
    }
}
