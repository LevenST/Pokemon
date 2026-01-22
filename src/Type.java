import java.util.Arrays;
import java.util.Objects;

public class Type {
    private int number;
    private Effectiveness[] effectiveness = new Effectiveness[17];
    private boolean isSpecial;
    private String name;

    public Type(){
        number = 0;
        Arrays.fill(effectiveness, Effectiveness.NORMAL);
        isSpecial = false;
        name = "";
    }
    public Type(int typeNumber, Effectiveness[] effect, boolean isSpecialType, String typeName){
        number = typeNumber;
        effectiveness = effect;
        isSpecial = isSpecialType;
        name = typeName;
    }
    public Type(int typeNumber, Effectiveness[] effect, String typeName){
        number = typeNumber;
        effectiveness = effect;
        name = typeName;
        isSpecial = false;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Type type = (Type) o;
        return number == type.number && isSpecial == type.isSpecial && Arrays.equals(effectiveness, type.effectiveness) && name.equals(type.name);
    }

    @Override
    public int hashCode() {
        int result = Objects.hash(number, isSpecial);
        result = 31 * result + Arrays.hashCode(effectiveness);
        return result;
    }

    public int getNumber() {
        return number;
    }

    public boolean isSpecial() {
        return isSpecial;
    }

    public Effectiveness[] getEffectiveness() {
        return effectiveness;
    }

    public String getName() { return name; }

    public void setNumber(int number) {
        this.number = number;
    }

    public void setEffectiveness(Effectiveness[] effectiveness) {
        this.effectiveness = effectiveness;
    }

    public void setSpecial(boolean special) {
        isSpecial = special;
    }

    public void setName(String name) { this.name = name; }


    /*
    0 Normal
    1 Fire
    2 Water
    3 Electric
    4 Grass
    5 Ice
    6 Fighting
    7 Poison
    8 Ground
    9 Flying
    10 Psychic
    11 Bug
    12 Rock
    13 Ghost
    14 Dragon
    15 Dark
    16 Steel
    17 Fairy
     */


}
