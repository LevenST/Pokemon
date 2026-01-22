import java.util.ArrayList;

public class Evolution {
    private EvolutionMethod[] evolutionMethods;
    private ArrayList<Object> evoParams;
    private String targetPokemon;

    public Evolution(EvolutionMethod[] evolutionMethods, ArrayList<Object> evoParams, String targetPokemon) {
        if (evolutionMethods.length != evoParams.size()) {
            throw new IllegalArgumentException("Evolution methods and parameters do not match");
        }
        this.evolutionMethods = evolutionMethods;
        this.evoParams = evoParams;
        this.targetPokemon = targetPokemon;
    }

    public Evolution(EvolutionMethod evolutionMethod, Object evoParam, String targetPokemon) {
        evolutionMethods = new EvolutionMethod[]{evolutionMethod};
        evoParams = new ArrayList<Object>();
        evoParams.add(evoParam);
        this.targetPokemon = targetPokemon;
    }

    public Evolution(int level, String targetPokemon) {
        evolutionMethods = new EvolutionMethod[]{EvolutionMethod.LEVEL};
        evoParams = new ArrayList<Object>();
        evoParams.add(level);
        this.targetPokemon = targetPokemon;
    }

    public EvolutionMethod[] getEvolutionMethods() {
        return evolutionMethods;
    }

    public ArrayList<Object> getEvoParams() {
        return evoParams;
    }

    public String getTargetPokemon() {
        return targetPokemon;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        for (int i = 0; i < evolutionMethods.length; i++) {
            sb.append(evolutionMethods[i]).append(": ").append(evoParams.get(i)).append("\n");
        }
        sb.append("into ").append(targetPokemon);
        return sb.toString();
    }
}
