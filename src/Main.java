package lab01.src;

public class Main {
    public static void main(String[] args) {
        Hero hero = new Hero("Артур", new WalkStrategy());

        hero.move("Деревня", "Лес");          // пешком
        hero.setMoveStrategy(new HorseStrategy());
        hero.move("Лес", "Горы");              // на лошади
        hero.setMoveStrategy(new FlyStrategy());
        hero.move("Горы", "Пропасть");            // летит
    }
}