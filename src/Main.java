package lab01.src;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, "Cp866");
        Hero hero = new Hero("Артур", new WalkStrategy());
        String[] strategyNames = {"Пешком", "На лошади", "Лететь"};
        String currentLocation = "Тропа";

        System.out.println("~~Путешествие героя Артура~~");
        while (true) {
            System.out.println("\nТекущее местоположение: " + currentLocation + ".");
            System.out.println("Выберите способ перемещения:");
            for (int i = 0; i < strategyNames.length; i++) {
                System.out.println((i + 1) + ". " + strategyNames[i]);
            }
            System.out.println("0. Выход");
            System.out.print("Ваш выбор: ");
            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Неверный ввод. Попробуйте снова.");
                continue;
            }

            if (choice == 0) {
                break;
            }

            if (choice < 1 || choice > strategyNames.length) {
                System.out.println("Неверный номер. Попробуйте снова.");
                continue;
            }

            MoveStrategy newStrategy = getStrategy(choice);
            hero.setMoveStrategy(newStrategy);

            System.out.print("Куда Артур направляется: ");
            String destination = scanner.nextLine().trim();

            if (destination.isEmpty()) {
                System.out.println("Пункт назначения не может быть пустым.");
                continue;
            }

            hero.move(currentLocation, destination);
            currentLocation = destination;
        }

        scanner.close();
    }

    private static MoveStrategy getStrategy(int choice) {
        switch (choice) {
            case 1: return new WalkStrategy();
            case 2: return new HorseStrategy();
            case 3: return new FlyStrategy();
            default: return new WalkStrategy();
        }
    }
}