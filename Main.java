public class Main {
    public static void main(String[] args) {
        String name = "コードボット";
        int level = 1;
        int maxHp = 100;
        int hp = maxHp;
        int enemyHp = 65;
        int attack = 30;
        int turn = 0;
        System.out.println("名前：" + name + " レベル：" + level);
        while (hp > 0 && enemyHp > 0 && turn < 10) {
            turn = turn + 1;
            enemyHp = enemyHp - attack;
            if (enemyHp <= 0) {
                enemyHp = 0;
            } else {
                hp = hp - 8;
                if (hp < 0) hp = 0;
            }
            System.out.println("ターン" + turn + "：自分HP " + hp + " / 敵HP " + enemyHp);
        }
        if (enemyHp <= 0) {
            System.out.println("勝利！");
        } else if (hp <= 0) {
            System.out.println("敗北……");
        } else {
            System.out.println("10ターンで戦闘を終了した。");
        }
    }
}
