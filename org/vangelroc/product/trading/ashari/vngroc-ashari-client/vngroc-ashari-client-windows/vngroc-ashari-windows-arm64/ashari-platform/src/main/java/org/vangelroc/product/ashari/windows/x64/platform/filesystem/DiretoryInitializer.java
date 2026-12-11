package org.vangelroc.product.ashari.windows.x64.platform.filesystem;


import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

@Component
public class DiretoryInitializer {

    public void initialize(List<Path> directories) {
        for (Path directory : directories) {
            try {
                Files.createDirectories(directory);

                if (!Files.isDirectory(directory)) {
                    throw new IOException("Path is not directory");
                }

                if (!Files.isWritable(directory)) {
                    throw new IOException("Directory is not writable");
                }

            } catch (IOException exception) {
                throw new IllegalArgumentException("Unable to initialize application directory: "
                        + directory, exception);
            }
        }
    }

}
