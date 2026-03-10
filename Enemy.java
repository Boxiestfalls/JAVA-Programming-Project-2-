public class Enemy {
    private int level;
    public int eAttack;
    public int eHp;
    public int eMaxHp;
    public String eName;
    String[] enemyNames = {"Goblin", "Skeleton", "Bandit"};

    public Enemy (int charLevel){
        level = charLevel;
        eAttack = 4+level;
        eMaxHp = 20+(level*3);
        eHp = eMaxHp;
        eName = enemyNames[(int)(Math.random() * enemyNames.length)];
    }

    public int attackDamage(){
        return eAttack + ((int)(Math.random() * 2));
    }

    public void takeDamage(int dam){
        eHp-= dam;
        if (eHp < 0){
            eHp = 0;
        }
    }

    public boolean isAlive(){
        if(eHp>0){
            return true;
        }
        return false;
    }
}
