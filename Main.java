import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;
import java.nio.file.Path;
import java.nio.file.Files;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class Main {
    static class Hero {
        String name;
        int level = 1;
        int maxHp = 100;
        int hp = maxHp;
        int attack = 30;
        List<String> items = new ArrayList<>();

        Hero(String name) {
            this.name = name;
            items.add("回復薬");
            items.add("回復薬");
        }
    }

    static class Enemy {
        String name;
        int hp;
        int attack;

        Enemy(String name, int hp, int attack) {
            this.name = name;
            this.hp = hp;
            this.attack = attack;
        }
    }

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

    static void save(Hero hero) {
        Path path = Path.of("codebot-save.txt");
        String data = hero.name + "\n" + hero.hp + "\n" + hero.level + "\n";
        try {
            Files.writeString(path, data, StandardCharsets.UTF_8);
            System.out.println("保存しました：" + path.toAbsolutePath());
        } catch (IOException e) {
            System.out.println("保存できませんでした。");
        }
    }

    static void load(Hero hero) {
        Path path = Path.of("codebot-save.txt");
        try {
            List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);
            if (lines.size() != 3) {
                System.out.println("正しいセーブデータではありません。");
                return;
            }
            String savedName = lines.get(0);
            int savedHp = Integer.parseInt(lines.get(1));
            int savedLevel = Integer.parseInt(lines.get(2));
            if (savedName.isBlank() || savedHp < 1 || savedHp > hero.maxHp || savedLevel < 1) {
                System.out.println("正しいセーブデータではありません。");
                return;
            }
            // 検査が済んでから、三つとも上書きする。
            hero.name = savedName;
            hero.hp = savedHp;
            hero.level = savedLevel;
            System.out.println("復元：" + hero.name + " HP " + hero.hp + " レベル " + hero.level);
        } catch (IOException | NumberFormatException e) {
            System.out.println("読み込めませんでした。現在の状態はそのままです。");
        }
    }

    static boolean isDefeated(int hp) {
        return hp <= 0;
    }

    static int failures = 0;

    static void check(String title, boolean passed) {
        if (passed) {
            System.out.println(title + "：OK");
        } else {
            System.out.println(title + "：NG");
            failures = failures + 1;
        }
    }

    static void runTests() {
        check("HPが0なら敗北", isDefeated(0));
        check("HPが-5でも敗北", isDefeated(-5));
        check("HPが1なら生存", !isDefeated(1));
        check("ダメージ後のHPは0未満にならない", damage(25, 30) == 0);
        check("回復は最大HPを超えない", heal(95, 100, 20) == 100);
        System.out.println("失敗：" + failures + "件");
        if (failures > 0) System.exit(1);
    }

    public static void main(String[] args) {
        if (args.length > 0 && args[0].equals("--test")) {
            runTests();
            return;
        }
        Hero hero = new Hero("コードボット");
        Enemy enemy = new Enemy("鏡の勇者", 85, 12);
        int turn = 0;
        Scanner scanner = new Scanner(System.in);
        System.out.println("名前：" + hero.name + " レベル：" + hero.level);
        System.out.println("相手：" + enemy.name);
        while (!isDefeated(hero.hp) && !isDefeated(enemy.hp) && turn < 10) {
            System.out.println("道具：" + hero.items);
            System.out.println("1：攻撃  2：回復薬  3：保存  4：読込  0：終了");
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
            if (command.equals("3")) {
                save(hero);
                continue;
            } else if (command.equals("4")) {
                load(hero);
                continue;
            }
            if (command.equals("1")) {
                enemy.hp = enemy.hp - hero.attack;
                if (isDefeated(enemy.hp)) {
                    enemy.hp = 0;
                }
            } else if (command.equals("2")) {
                if (hero.items.isEmpty()) {
                    System.out.println("回復薬がありません。");
                    continue;
                }
                hero.items.remove(0);
                hero.hp = heal(hero.hp, hero.maxHp, 20);
                System.out.println("残りの薬：" + hero.items.size());
            } else {
                System.out.println("1〜4、0のどれかを入力してね。");
                continue;
            }
            if (!isDefeated(enemy.hp)) {
                hero.hp = damage(hero.hp, enemy.attack);
            }
            System.out.println("ターン" + turn + "：自分HP " + hero.hp + " / 敵HP " + enemy.hp);
        }
        if (isDefeated(enemy.hp)) {
            System.out.println("勝利！");
        } else if (isDefeated(hero.hp)) {
            System.out.println("敗北……");
        } else if (turn >= 10) {
            System.out.println("10回の入力で戦闘を終了した。");
        }
        scanner.close();
    }
}
