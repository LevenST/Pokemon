public class Move {
    private String name;
    private Types type;
    private int baseDamage;
    private int accuracy;
    protected int baseMaxPP;
    private MoveEffect[] moveEffects;
    private MoveCategory moveCategory;
    private String description;
    private int generation;

    public Move(String name, Types type, int baseDamage, int accuracy, int baseMaxPP, MoveEffect[] moveEffects,
                MoveCategory moveCategory, String description, int generation) {
        this.name = name;
        this.type = type;
        this.baseDamage = baseDamage;
        this.accuracy = accuracy;
        this.baseMaxPP = baseMaxPP;
        this.moveEffects = moveEffects;
        this.moveCategory = moveCategory;
        this.description = description;
        this.generation = generation;
    }

    public Move(String name, Types type, int baseDamage, int accuracy, int baseMaxPP, MoveEffect[] moveEffects,
                MoveCategory moveCategory, int generation) {
        this.name = name;
        this.type = type;
        this.baseDamage = baseDamage;
        this.accuracy = accuracy;
        this.baseMaxPP = baseMaxPP;
        this.moveEffects = moveEffects;
        this.moveCategory = moveCategory;
        this.description = "";
        this.generation = generation;
    }

    public Move(Move move) {
        this.name = move.name;
        this.type = move.type;
        this.baseDamage = move.baseDamage;
        this.accuracy = move.accuracy;
        this.baseMaxPP = move.baseMaxPP;
        this.moveEffects = move.moveEffects;
        this.moveCategory = move.moveCategory;
        this.description = move.description;
        this.generation = move.generation;
    }

    public String getName() { return name; }

    public String toString() {
        return name + " " + type + " " + baseDamage + "bd " + accuracy + "ac " + baseMaxPP + "pp " + description;
    }
}
