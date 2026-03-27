package com.alexep11.core.executor;

import java.io.IOException;
import java.nio.file.Path;

public interface FileExecutor {
    void move(Path source, Path target) throws IOException;
}
