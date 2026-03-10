import java.util.InputMismatchException;
import java.util.Scanner;
public class RpgCharacter {
    //basic info
    private String name;
    private int level = 0;
    private int maxHp;
    private int hp;
    //resources 
    private int gold;
    private int xp = 5;
    //ability scores
    private int Str;
    private int Dex;
    private int Int;

    //constructor
    public RpgCharacter(String user){
        name = user;
        maxHp = 20;
        hp = 20;
        gold = 10;
        Str = 5;
        Dex = 5;
        Int = 5;
        System.out.println("Created " + name +" (Lv 1) with " + hp + "/" + maxHp + " HP || Gold: " + gold + " STR: " + Str + " | DEX: " + Dex + " | INT: " + Int + " XP: " + xp);
    }
    //view Stats
    public void ViewStats(){
        System.out.println("- - Stats - -");
        System.out.println("Name: " + name + " || Level: " + level);
        System.out.println("HP: " + hp + "/" + maxHp + " || Gold: " + gold);
        System.out.println("STR: " + Str + " | DEX: " + Dex + " | INT: " + Int);
        System.out.println("XP: " + xp);
    }
    //training
    public void train(){
        if (xp ==0){
            return;
        }
        Scanner scanStr = new Scanner(System.in);
        System.out.println("- - Training - - \n Allocate to: ");
        System.out.println("1) Strength (+1 STR | +2 Max HP)");
        System.out.println("2) Dexterity");
        System.out.println("3) Intelligence");
        System.out.println("0) Back");
        System.out.print("Choice: ");
        int choice = readInt(scanStr);
        scanStr.nextLine();
        switch (choice){
            case 1:
                Str+=1;
                maxHp+=2;
                hp+=2;
                xp-=1;
                System.out.println("Allocated 1 XP to Strength. STR = " + Str + "  || Max HP = " + maxHp + " || XP Remaining = " + xp);
                break;
            case 2:
                Dex+=1;
                xp-=1;
                System.out.println("Allocated 1 XP to Dexterity. DEX = " + Dex + " || XP Remaining = " + xp);
                break;
            case 3:
                Int+=1;
                xp-=1;
                System.out.println("Allocated 1 XP to Intelligence. INT = " + Int + " || XP Remaining = " + xp);
                break;
            case 0:
                break;
            default:
                    System.out.println("Invalid choice. Please enter 0-3");
        }
    }
    //rest
    public void rest(){
        if (gold < 2){
            System.out.println("Rests cost 2 gold, you only have " + gold);
            return;
        }
        gold -= 2;
        hp = maxHp;
        System.out.println(name + " Took a long nap and got all of their health back");
    }
    //get level (for scaling enemys)
    public int getLevel(){
        return level;
    }
    //fight
    public void fight(){
        Enemy quick = new Enemy(level);
        System.out.println("- - Quick Fight - -");
        System.out.println("A wild " + quick.eName + " appears! (HP " + quick.eHp + ")");
        battleRound(quick, 1);
        }
    private void battleRound(Enemy enemy, int round){
            if (!isAlive() || !enemy.isAlive()){
                return;
            }
            int dam = attackDamage();
            enemy.takeDamage(dam);
            System.out.println("[Round " + round + "] " + name + " attacks for " + dam + " damage. " + enemy.eName + " HP: " + enemy.eHp + "/" + enemy.eMaxHp);
            if (!enemy.isAlive()){
                System.out.print("You Win! ");
                levelUp();
                return;
            }

            int edam = enemy.attackDamage();
            takeDamage(edam);
            System.out.println("[Round " + round + "] " + enemy.eName + " attacks for " + edam + " damage. " + name + " HP: " + hp + "/" + maxHp);

            if (!isAlive()){
                System.out.println(name + " was defeated! Lost 3 gold.");
                gold = Math.max(0,gold-3);
                hp = 1;
                return;
            }
            battleRound(enemy, round+1);
    }
    
    public int attackDamage(){
        return Str + ((int)(Math.random() * 2));
    }

    public void takeDamage(int dam){
        hp-= dam;
        if (hp < 0){
            hp = 0;
        }
    }

    public boolean isAlive(){
        if(hp>0){
            return true;
        }
        return false;
    }

    public void levelUp(){
        System.out.println("LEVEL UP! +5 Gold || +1 XP");
        gold +=5;
        xp += 1;
        level += 1;
    }

    private static int readInt(Scanner scanner) {
        while (true) {
            try {
                return scanner.nextInt();
            } 
            catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine();
            }
        }
    }
}
