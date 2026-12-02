import model.Hero;
import model.Point;
import strategy.FlyStrategy;
import strategy.HorseStrategy;
import strategy.MovementStrategy;
import strategy.WalkStrategy;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String name = readName(scanner);
        Point start = readPoint(scanner, "Начальная точка");
        if (start == null) {
            return;
        }

        Hero hero = new Hero(name, new WalkStrategy());
        System.out.printf(
                "%s начинает путь из %s, способ перемещения: %s%n",
                hero.getName(),
                start,
                hero.getMovementStrategy().getName()
        );

        runInteractive(scanner, hero, start);
    }

    private static void runInteractive(Scanner scanner, Hero hero, Point current) {
        Point destination = null;

        while (true) {
            printMenu(hero, current, destination);
            String line = readLine(scanner, "Выбор: ");
            if (line == null) {
                return;
            }
            if (line.isEmpty()) {
                continue;
            }

            switch (line) {
                case "1" -> hero.setMovementStrategy(new WalkStrategy());
                case "2" -> hero.setMovementStrategy(new HorseStrategy());
                case "3" -> hero.setMovementStrategy(new FlyStrategy());
                case "4" -> {
                    Point next = readPoint(scanner, "Точка назначения");
                    if (next == null) {
                        return;
                    }
                    destination = next;
                    System.out.println("Точка назначения: " + destination);
                }
                case "5" -> {
                    if (destination == null) {
                        System.out.println("Сначала укажите точку назначения.");
                        break;
                    }
                    hero.move(current, destination);
                    current = destination;
                    destination = null;
                }
                case "0" -> {
                    System.out.println("Выход.");
                    return;
                }
                default -> System.out.println("Неизвестная команда.");
            }
        }
    }

    private static void printMenu(Hero hero, Point current, Point destination) {
        MovementStrategy strategy = hero.getMovementStrategy();
        String currentStrategy = strategy != null ? strategy.getName() : "не задан";
        String target = destination != null ? destination.toString() : "не задана";

        System.out.println();
        System.out.println("Герой: " + hero.getName());
        System.out.println("Текущая точка: " + current);
        System.out.println("Способ перемещения: " + currentStrategy);
        System.out.println("Точка назначения: " + target);
        System.out.println("1 — пешком");
        System.out.println("2 — на лошади");
        System.out.println("3 — полёт");
        System.out.println("4 — указать точку назначения");
        System.out.println("5 — переместиться");
        System.out.println("0 — выход");
    }

    private static String readName(Scanner scanner) {
        while (true) {
            String name = readLine(scanner, "Имя персонажа: ");
            if (name != null && !name.isEmpty()) {
                return name;
            }
            System.out.println("Имя не может быть пустым.");
        }
    }

    private static Point readPoint(Scanner scanner, String title) {
        System.out.println(title);
        while (true) {
            String xLine = readLine(scanner, "X: ");
            if (xLine == null) {
                return null;
            }
            String yLine = readLine(scanner, "Y: ");
            if (yLine == null) {
                return null;
            }
            try {
                double x = Double.parseDouble(xLine.replace(',', '.'));
                double y = Double.parseDouble(yLine.replace(',', '.'));
                return new Point(x, y);
            } catch (NumberFormatException exception) {
                System.out.println("Введите два числа, например 10 и 5.");
            }
        }
    }

    private static String readLine(Scanner scanner, String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextLine()) {
            return null;
        }
        return scanner.nextLine().trim();
    }
}
