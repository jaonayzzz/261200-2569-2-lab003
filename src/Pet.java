public class Pet {
    private int baseHp;
    private int currentHp;
    private int itsDmg;
    private int itsLevel;

    public Pet(int hp, int itsDmg, int itsLevel){
        this.baseHp=hp;
        this.itsDmg = itsDmg;
        this.itsLevel = itsLevel;
        this.currentHp=getMaxHp();
    }
    public Pet(Pet other) {
        this.baseHp = other.baseHp;
        this.itsDmg = other.itsDmg;
        this.itsLevel = other.itsLevel;
        this.currentHp = other.currentHp;
    }
    public int getHp(){return currentHp;}
    public int getMaxHp() {return baseHp*(2+3*itsLevel);}
    public int getDmg() {
        return itsDmg*(1+3*itsLevel);
    }
    public int getLevel(){ return itsLevel;}
    public void levelUp(){
        itsLevel++;
        currentHp=getMaxHp();
    }

    public void takeDamage(int dmg){
        currentHp -= dmg;
        if(currentHp<0) currentHp=0;
    }

}
