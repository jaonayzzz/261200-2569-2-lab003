public class WizardRPG{
    private int level;
    private int hp;
    private Wand wand;
    private Pet pet;

    public WizardRPG(int level){
        this.level = level;
        this.hp = getMaxHp();
    }

    public int getLevel(){ return level; }
    public int getMaxHp(){ return 100+(9*level); }
    public int getHp(){return hp;}
    public void levelUp(){ level++; hp = getMaxHp();}
    public void equipWand(Wand w){this.wand = new Wand(w);}
    public void unequipWand(){this.wand = null;}
    public void equipPet(Pet p ){this.pet = new Pet(p);}
    public void unequipPet(){ this.pet=null; }
    public void takeHitPet(Pet enemyPet){ takeDamage(enemyPet.getDmg());}
    public void upgradeWand(){
        if(wand != null) wand.levelUp();
    }
    public void upgradePet(){
        if(pet != null) pet.levelUp();
    }
    public void takeHit(Wand enemy){
        takeDamage(enemy.getDmg());
    }
    private void takeDamage(int dmg){
        if(pet != null){
            pet.takeDamage(dmg);
            if(pet.getHp() == 0){
                pet = null;
            }
        }else{
            hp -= dmg;
            if(hp < 0) hp=0;
        }
    }
}
