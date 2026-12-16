package lab1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите имя героя: ");
        String name = scanner.nextLine();

        Hero hero = new Hero(name, new WalkStrategy());

        while (true) {
            System.out.print("Выберите способ перемещения (walk/horse/fly/exit): ");
            String choice = scanner.nextLine().trim().toLowerCase();

            if (choice.equals("exit")) break;

            switch (choice) {
                case "walk" -> hero.setStrategy(new WalkStrategy());
                case "horse" -> hero.setStrategy(new HorseStrategy());
                case "fly" -> hero.setStrategy(new FlyStrategy());
                default -> {
                    System.out.println("Неизвестный способ: " + choice);
                    continue;
                }
            }

            System.out.print("Откуда: ");
            String from = scanner.nextLine();
            System.out.print("Куда: ");
            String to = scanner.nextLine();

            hero.move(from, to);
        }

        scanner.close();
    }
}