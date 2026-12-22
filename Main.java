import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class Main {
    static int damage(int hp, int amount) {
        int result = hp - amount;
        if (result < 0) result = 0;
        return result;
    }

    static int heal(int hp, int maxHp, int amount) {
        int result = hp + amount;
        if (result > maxHp) result = maxHp;
        return result;
    }

    public static void main(String[] args) {
        String name = "コードボット";
        int level = 1;
        int maxHp = 100;
        int hp = maxHp;
        int enemyHp = 65;
        int attack = 30;
        int turn = 0;
        List<String> items = new ArrayList<>();
        items.add("回復薬");
        items.add("回復薬");
        Scanner scanner = new Scanner(System.in);
        System.out.println("名前：" + name + " レベル：" + level);
        while (hp > 0 && enemyHp > 0 && turn < 10) {
            System.out.println("道具：" + items);
            System.out.println("1：攻撃  2：回復薬  0：終了");
            if (!scanner.hasNextLine()) {
                System.out.println("入力が終わりました。");
                break;
            }
            String command = scanner.nextLine();
            if (command.equals("0")) {
                System.out.println("戦闘を中断した。");
                break;
            }
            turn = turn + 1;
            if (command.equals("1")) {
                enemyHp = damage(enemyHp, attack);
            } else if (command.equals("2")) {
                if (items.isEmpty()) {
                    System.out.println("回復薬がありません。");
                    continue;
                }
                items.remove(0);
                hp = heal(hp, maxHp, 20);
                System.out.println("残りの薬：" + items.size());
            } else {
                System.out.println("1、2、0のどれかを入力してね。");
                continue;
            }
            if (enemyHp > 0) {
                hp = damage(hp, 8);
            }
            System.out.println("ターン" + turn + "：自分HP " + hp + " / 敵HP " + enemyHp);
        }
        if (enemyHp <= 0) {
            System.out.println("勝利！");
        } else if (hp <= 0) {
            System.out.println("敗北……");
        } else if (turn >= 10) {
            System.out.println("10回の入力で戦闘を終了した。");
        }
        scanner.close();
    }
}
