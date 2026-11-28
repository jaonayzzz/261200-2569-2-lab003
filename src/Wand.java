public class Wand {
    private int baseDmg;
    private int level;

    public Wand(int baseDmg, int level){
        this.baseDmg = baseDmg;
        this.level = level;
    }

    public Wand(Wand other) {
        this.baseDmg = other.baseDmg;
        this.level = other.level;
    }
    public int getDmg() {
        return baseDmg*(1+4*level);
    }
    public int getLevel(){ return level;}
    public void levelUp(){ level++; }
}
