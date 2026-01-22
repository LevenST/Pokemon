public class Stats {
    int hp;
    int attack;
    int defense;
    int specialAttack;
    int specialDefense;
    int speed;

    public Stats() {
        hp = 0;
        attack = 0;
        defense = 0;
        specialAttack = 0;
        specialDefense = 0;
        speed = 0;
    }

    public Stats(Stats s) {
        hp = s.hp;
        attack = s.attack;
        defense = s.defense;
        specialAttack = s.specialAttack;
        specialDefense = s.specialDefense;
        speed = s.speed;
    }

    public Stats(int hp, int attack, int defense, int specialAttack, int specialDefense, int speed) {
        this.hp = hp;
        this.attack = attack;
        this.defense = defense;
        this.specialAttack = specialAttack;
        this.specialDefense = specialDefense;
        this.speed = speed;
    }

    @Override
    public String toString() {
        return
                "HP: " + hp +
                ", Atk: " + attack +
                ", Def: " + defense +
                ", SAtk: " + specialAttack +
                ", SDef: " + specialDefense +
                ", Spd: " + speed
                ;
    }
}
