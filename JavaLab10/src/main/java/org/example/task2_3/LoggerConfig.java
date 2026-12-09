package org.example.task2_3;

import java.io.IOException;
import java.util.logging.*;

public class LoggerConfig {
    private static final Logger LOGGER = Logger.getLogger("org.example.task2_3");
    private static boolean configured = false;

    public static Logger getLogger() {
        if (!configured) {
            setup();
            configured = true;
        }
        return LOGGER;
    }

    private static void setup() {
        // Вимикаємо стандартний батьківський обробник, щоб уникнути дублювання
        LOGGER.setUseParentHandlers(false);
        LOGGER.setLevel(Level.ALL);

        // 1. Обробник для консолі: пропускає INFO, WARNING, SEVERE (блокує FINE)
        ConsoleHandler consoleHandler = new ConsoleHandler();
        consoleHandler.setLevel(Level.INFO);
        consoleHandler.setFormatter(new SimpleFormatter());
        LOGGER.addHandler(consoleHandler);

        // 2. Обробник для файлу: пропускає тільки WARNING та SEVERE (блокує INFO та FINE)
        try {
            FileHandler fileHandler = new FileHandler("app.log", true);
            fileHandler.setLevel(Level.WARNING);
            fileHandler.setFormatter(new SimpleFormatter());
            LOGGER.addHandler(fileHandler);
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Не вдалося ініціалізувати файловий логер", e);
        }
    }
}
