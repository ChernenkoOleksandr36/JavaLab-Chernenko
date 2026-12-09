package org.example.task2_3;

import java.io.IOException;
import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ShapeController {
    private static final Logger logger = LoggerConfig.getLogger();
    private static final String BUNDLE_BASE_NAME = "location.messages";

    private Shape[] model;
    private ShapeView view;
    private ShapeService service;
    private ShapeFileService fileService;
    private ResourceBundle bundle;

    public ShapeController(Shape[] model, ShapeView view, ShapeService service, ShapeFileService fileService) {
        this.model = model;
        this.view = view;
        this.service = service;
        this.fileService = fileService;
        // Мова за замовчуванням — українська
        this.bundle = ResourceBundle.getBundle(BUNDLE_BASE_NAME, Locale.of("uk"));
    }

    private void changeLanguage(Scanner scanner) {
        view.printMessage("\n" + bundle.getString("lang.title"));
        view.printMessage(bundle.getString("lang.uk"));
        view.printMessage(bundle.getString("lang.en"));
        view.printMessage(bundle.getString("lang.prompt"));

        String langChoice = scanner.nextLine();
        switch (langChoice) {
            case "1":
                bundle = ResourceBundle.getBundle(BUNDLE_BASE_NAME, Locale.of("uk"));
                view.printMessage(bundle.getString("lang.changed"));
                logger.info("Мову інтерфейсу змінено на українську (uk)");
                break;
            case "2":
                bundle = ResourceBundle.getBundle(BUNDLE_BASE_NAME, Locale.of("en"));
                view.printMessage(bundle.getString("lang.changed"));
                logger.info("Мову інтерфейсу змінено на англійську (en)");
                break;
            default:
                view.printMessage(bundle.getString("invalid.choice"));
                logger.warning("Введено некоректний вибір мови: " + langChoice);
        }
    }

    public void execute() {
        logger.info("Запуск програми роботи з фігурами");
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            logger.fine("Відображення головного меню користувачу");
            view.printMessage("\n" + bundle.getString("menu.title"));
            view.printMessage(bundle.getString("menu.show"));
            view.printMessage(bundle.getString("menu.save"));
            view.printMessage(bundle.getString("menu.load"));
            view.printMessage(bundle.getString("menu.lang"));
            view.printMessage(bundle.getString("menu.exit"));
            view.printMessage(bundle.getString("menu.prompt"));

            String choice = scanner.nextLine();
            logger.info("Користувач обрав пункт меню: " + choice);

            try {
                switch (choice) {
                    case "1":
                        view.printMessage(bundle.getString("shapes.header"));
                        view.printShapes(model);
                        break;
                    case "2":
                        view.printMessage(bundle.getString("save.prompt"));
                        String savePath = scanner.nextLine();
                        fileService.saveShapes(model, savePath);
                        view.printMessage(bundle.getString("save.success") + savePath);
                        break;
                    case "3":
                        view.printMessage(bundle.getString("load.prompt"));
                        String loadPath = scanner.nextLine();
                        model = fileService.loadShapes(loadPath);
                        view.printMessage(bundle.getString("load.success") + loadPath);
                        break;
                    case "4":
                        changeLanguage(scanner);
                        break;
                    case "0":
                        running = false;
                        view.printMessage(bundle.getString("exit.message"));
                        logger.info("Завершення роботи програми");
                        break;
                    default:
                        view.printMessage(bundle.getString("invalid.choice"));
                        logger.warning("Введено некоректний пункт меню: " + choice);
                }
            } catch (IOException e) {
                view.printMessage(bundle.getString("error.io") + e.getMessage());
                logger.log(Level.SEVERE, "Помилка вводу/виводу при роботі з файлом", e);
            } catch (ClassNotFoundException e) {
                view.printMessage(bundle.getString("error.class"));
                logger.log(Level.SEVERE, "Не знайдено клас під час десеріалізації", e);
            } catch (Exception e) {
                view.printMessage(bundle.getString("error.unexpected") + e.getMessage());
                logger.log(Level.SEVERE, "Непередбачена помилка виконання", e);
            }
        }

        scanner.close();
    }
}