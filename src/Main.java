import java.util.Scanner;

import movement.FlyStrategy;
import movement.HorseStrategy;
import movement.MoveStrategy;
import movement.Point;
import movement.WalkStrategy;

public class Main {
    private static final MoveStrategy[] STRATEGIES = {
            new WalkStrategy(),
            new HorseStrategy(),
            new FlyStrategy()
    };

    private static final Scanner SCANNER = new Scanner(System.in);

    public static void main(String[] args) {
        Hero hero = new Hero(new Point(0, 0), STRATEGIES[0]);

        while (true) {
            System.out.println();
            System.out.println("Герой в точке " + hero.getPosition()
                    + ", способ перемещения: " + hero.getStrategy().getName());
            System.out.println("1 - переместиться");
            System.out.println("2 - сменить способ перемещения");
            System.out.println("0 - выход");

            switch (readInt("Выбор: ")) {
                case 1:
                    int x = readInt("x: ");
                    int y = readInt("y: ");
                    hero.move(new Point(x, y));
                    break;
                case 2:
                    chooseStrategy(hero);
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Нет такого пункта");
            }
        }
    }

    private static void chooseStrategy(Hero hero) {
        for (int i = 0; i < STRATEGIES.length; i++) {
            System.out.println((i + 1) + " - " + STRATEGIES[i].getName());
        }
        int choice = readInt("Способ: ");
        if (choice < 1 || choice > STRATEGIES.length) {
            System.out.println("Нет такого способа");
            return;
        }
        hero.setStrategy(STRATEGIES[choice - 1]);
    }

    /** Читает целое число, при ошибке ввода спрашивает еще раз. */
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            if (!SCANNER.hasNextLine()) {
                System.exit(0); // ввод закончился
            }
            try {
                return Integer.parseInt(SCANNER.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Нужно целое число");
            }
        }
    }
}
