public class Main {
    public static void main(String[] args) {
        String name = "コードボット";
        int level = 1;
        int maxHp = 100;
        int hp = maxHp;
        int enemyHp = 25;
        int attack = 30;
        System.out.println("名前：" + name);
        System.out.println("レベル：" + level);
        System.out.println("HP：" + hp + "/" + maxHp);
        System.out.println("スライムのHP：" + enemyHp);
        enemyHp = enemyHp - attack;
        System.out.println("攻撃後：" + enemyHp);
        if (enemyHp <= 0) {
            enemyHp = 0;
            System.out.println("スライムを倒した！");
        } else {
            System.out.println("スライムはまだ元気だ！");
        }
        System.out.println("残りの敵HP：" + enemyHp);
    }
}
