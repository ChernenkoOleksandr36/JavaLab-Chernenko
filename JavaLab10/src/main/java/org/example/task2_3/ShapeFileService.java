package org.example.task2_3;

import java.io.*;
import java.util.logging.Logger;

public class ShapeFileService {
    private static final Logger logger = LoggerConfig.getLogger();

    public void saveShapes(Shape[] shapes, String fileName) throws IOException {
        logger.fine("Початок серіалізації масиву фігур у файл: " + fileName);
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(shapes);
            logger.info("Масив фігур (" + shapes.length + " шт.) успішно збережено у файл: " + fileName);
        }
    }

    public Shape[] loadShapes(String fileName) throws IOException, ClassNotFoundException {
        logger.fine("Початок десеріалізації масиву фігур із файлу: " + fileName);
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
            Shape[] loaded = (Shape[]) ois.readObject();
            logger.info("Масив фігур (" + loaded.length + " шт.) успішно завантажено з файлу: " + fileName);
            return loaded;
        }
    }
}
