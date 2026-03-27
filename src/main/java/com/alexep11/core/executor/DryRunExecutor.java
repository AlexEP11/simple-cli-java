package com.alexep11.core.executor;

import java.io.IOException;
import java.nio.file.Path;

public class DryRunExecutor implements FileExecutor {

    @Override
    public void move(Path source, Path target) throws IOException {
        System.out.println("[DRY RUN]: Move " + source + " -> " + target);
    }
}
