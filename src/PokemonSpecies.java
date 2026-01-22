import java.util.Arrays;

public class PokemonSpecies {
    protected String name;
    protected String form;
    protected Types type1;
    protected Types type2;
    protected int dexNumber;
    protected int idNumber;
    protected int eggCycles;
    protected Stats baseStats;
    protected int catchRate;
    protected int genderRate;
    protected ExpCurve expCurve;
    protected Abilities ability1;
    protected Abilities ability2;
    protected Abilities ability3;
    protected EggGroup eggGroup1;
    protected EggGroup eggGroup2;
    protected int baseHappiness;
    protected boolean isLegendary;
    protected LearnsetMove[] learnSet;
    protected String[] TM_compatibility;
    protected Evolution[] evolutions;
    protected String dexEntry;
    protected int generation;
    protected int weight;
    protected int height;

    public PokemonSpecies(){
        name = "Missingno";
        type1 = Types.NORMAL;
        dexNumber = 0;
        idNumber = 0;
        eggCycles = 255;
        baseStats = new Stats();
    }

    public PokemonSpecies(
            String name, String form, Types type1, Types type2, int dexNumber, int idNumber, int eggCycles,
            Stats baseStats, int catchRate, int genderRate,  ExpCurve expCurve,
            Abilities ability1, Abilities ability2, Abilities ability3, EggGroup eggGroup1, EggGroup eggGroup2, int baseHappiness,
            boolean isLegendary, LearnsetMove[] learnSet, String[] TM_compatibility, Evolution[] evolutions, String dexEntry,
            int generation, int weight, int height
    ){
        this.name = name;
        this.form = form;
        this.type1 = type1;
        this.type2 = type2;
        this.dexNumber = dexNumber;
        this.idNumber = idNumber;
        this.eggCycles = eggCycles;
        this.baseStats = baseStats;
        this.catchRate = catchRate;
        this.genderRate = genderRate;
        this.expCurve = expCurve;
        this.ability1 = ability1;
        this.ability2 = ability2;
        this.ability3 = ability3;
        this.eggGroup1 = eggGroup1;
        this.eggGroup2 = eggGroup2;
        this.baseHappiness = baseHappiness;
        this.isLegendary = isLegendary;
        this.learnSet = learnSet;
        this.TM_compatibility = TM_compatibility;
        this.evolutions = evolutions;
        this.dexEntry = dexEntry;
        this.generation = generation;
    }

    public PokemonSpecies(PokemonSpecies species){
        this.name = species.name;
        this.form = species.form;
        this.type1 = species.type1;
        this.type2 = species.type2;
        this.dexNumber = species.dexNumber;
        this.idNumber = species.idNumber;
        this.eggCycles = species.eggCycles;
        this.baseStats = species.baseStats;
        this.catchRate = species.catchRate;
        this.genderRate = species.genderRate;
        this.expCurve = species.expCurve;
        this.ability1 = species.ability1;
        this.ability2 = species.ability2;
        this.ability3 = species.ability3;
        this.eggGroup1 = species.eggGroup1;
        this.eggGroup2 = species.eggGroup2;
        this.baseHappiness = species.baseHappiness;
        this.isLegendary = species.isLegendary;
        this.learnSet = species.learnSet;
        this.TM_compatibility = species.TM_compatibility;
        this.evolutions = species.evolutions;
        this.dexEntry = species.dexEntry;
        this.generation = species.generation;
        this.height = species.height;
        this.weight = species.weight;
    }

    public String learnsetString(){
        final StringBuilder sb = new StringBuilder();
        for (int i = 0; i < learnSet.length; i++) {
            sb.append(learnSet[i].toString()).append("\n");
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        return String.format(
                        "Species: %s\nForm: %s\nType1: %s\nType2: %s\nDex #: %d\nID #: %d\nHatch Cycles: %d\n" +
                        "Base Stats: %s\nCatch Rate: %d\nGender Rate: %d\nExp Curve: %s\n" +
                        "Ability1: %s\nAbility2: %s\nAbility3: %s\nEgg Group1: %s\nEgg Group2: %s\n" +
                        "Base Happiness: %d\nLegendary: %b\nLearnset: %s\nTMs: %s\nEvolutions: %s",
                name, form, type1, type2, dexNumber, idNumber, eggCycles,
                baseStats, catchRate, genderRate, expCurve,
                ability1, ability2, ability3, eggGroup1, eggGroup2,
                baseHappiness, isLegendary, learnsetString(), Arrays.toString(TM_compatibility), Arrays.toString(evolutions)
        );
    }
}
