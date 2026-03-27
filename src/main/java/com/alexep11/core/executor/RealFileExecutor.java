package com.alexep11.core.executor;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class RealFileExecutor implements FileExecutor {

    private final boolean overwrite;

    public RealFileExecutor(boolean overwrite) {
        this.overwrite = overwrite;
    }

    @Override
    public void move(Path source, Path target) throws IOException {

        Files.createDirectories(target.getParent());

        if (overwrite) {
            Files.move(source, target, StandardCopyOption.REPLACE_EXISTING);
        } else {
            Files.move(source, target);
        }
    }
}
