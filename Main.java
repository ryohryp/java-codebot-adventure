public class Main {
    public static void main(String[] args) {
        String name = "コードボット";
        int level = 1;
        int hp = 0;
        int maxHp = 100;

        System.out.println("名前：" + name);
        System.out.println("レベル：" + level);
        System.out.println("HP：" + hp + "/" + maxHp);

        hp = maxHp;

        System.out.println("回復後のHP：" + hp + "/" + maxHp);
    }
}
