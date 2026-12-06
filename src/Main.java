import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String name = askName(input);
        Point start = askPoint(input, "Стартовая позиция");
        if (start == null) {
            return;
        }

        Hero hero = new Hero(name, new WalkStrategy());
        System.out.printf("%s отправляется в путь из %s, режим движения: %s%n", hero.getName(), start, hero.getMoveStrategy().getName());

        runMenu(input, hero, start);
    }

    private static void runMenu(Scanner input, Hero hero, Point position) {
        Point dest = null;

        while (true) {
            showMenu(hero, position, dest);
            String command = askLine(input, "Команда: ");
            if (command == null) {
                return;
            }
            if (command.isEmpty()) {
                continue;
            }

            switch (command) {
                case "1" -> hero.setMoveStrategy(new WalkStrategy());
                case "2" -> hero.setMoveStrategy(new HorseRideStrategy());
                case "3" -> hero.setMoveStrategy(new FlyStrategy());
                case "4" -> {
                    Point next = askPoint(input, "Куда двигаться");
                    if (next == null) {
                        return;
                    }
                    dest = next;
                    System.out.println("Цель установлена: " + dest);
                }
                case "5" -> {
                    Point target = dest;
                    if (target == null) {
                        target = askPoint(input, "Куда двигаться");
                        if (target == null) {
                            return;
                        }
                    }
                    hero.move(position, target);
                    position = target;
                    dest = null;
                }
                case "0" -> {
                    System.out.println("Завершение работы.");
                    return;
                }
                default -> System.out.println("Такой команды нет.");
            }
        }
    }

    private static void showMenu(Hero hero, Point position, Point dest) {
        MoveStrategy strategy = hero.getMoveStrategy();
        String currentStrategy = strategy != null ? strategy.getName() : "не выбран";
        String target = dest != null ? dest.toString() : "пока нет";

        System.out.println();
        System.out.println("Персонаж: " + hero.getName());
        System.out.println("Позиция: " + position);
        System.out.println("Режим движения: " + currentStrategy);
        System.out.println("Цель: " + target);
        System.out.println("1 — идти пешком");
        System.out.println("2 — ехать верхом");
        System.out.println("3 — лететь");
        System.out.println("4 — задать цель");
        System.out.println("5 — двигаться");
        System.out.println("0 — выйти");
    }

    private static String askName(Scanner input) {
        while (true) {
            String name = askLine(input, "Как зовут героя: ");
            if (name != null && !name.isEmpty()) {
                return name;
            }
            System.out.println("Имя не должно быть пустым.");
        }
    }

    private static Point askPoint(Scanner input, String label) {
        System.out.println(label);
        while (true) {
            String xLine = askLine(input, "Координата X: ");
            if (xLine == null) {
                return null;
            }
            String yLine = askLine(input, "Координата Y: ");
            if (yLine == null) {
                return null;
            }
            try {
                double x = Double.parseDouble(xLine.replace(',', '.'));
                double y = Double.parseDouble(yLine.replace(',', '.'));
                return new Point(x, y);
            } catch (NumberFormatException exception) {
                System.out.println("Нужны два числа, например 10 и 5.");
            }
        }
    }

    private static String askLine(Scanner input, String prompt) {
        System.out.print(prompt);
        if (!input.hasNextLine()) {
            return null;
        }
        return input.nextLine().trim();
    }
}