public class PokemonEggTest {
    private static void assertTrue(boolean cond, String msg) {
        if (!cond) throw new AssertionError(msg);
    }

    private static void assertEquals(String expected, String actual, String msg) {
        if (expected == null ? actual != null : !expected.equals(actual)) {
            throw new AssertionError(msg + " expected=\"" + expected + "\" actual=\"" + actual + "\"");
        }
    }

    public static void main(String[] args) {
        // Arrange: create a real species but override hatch cycles for deterministic message buckets
        PokemonSpecies base = new PokemonSpecies(PokemonRepository.getPokemon("Bulbasaur"));
        base.eggCycles = 100;

        Pokemon mother = new Pokemon(PokemonRepository.getPokemon("Bulbasaur"));
        Pokemon father = new Pokemon(PokemonRepository.getPokemon("Bulbasaur"));

        PokemonEgg egg = new PokemonEgg(base, mother, father);

        // Basic invariants
        assertEquals("normal", egg.eggType, "eggType should be normal");
        assertTrue(egg.currentCycles == 0, "currentCycles should start at 0");
        assertTrue(egg.hatchCycles == 100, "hatchCycles should mirror species eggCycles");
        assertTrue(egg.gender != null, "gender should be initialized");
        assertTrue(egg.ability != null, "ability should be initialized");
        assertTrue(egg.nature != null, "nature should be initialized");
        assertTrue(egg.ivs != null, "ivs should be initialized");
        assertTrue(egg.moves != null, "moves should be initialized (possibly empty)");
        assertTrue(egg.ball != null, "ball should be initialized");

        // Hatch status message buckets (based on remaining cycles)
        egg.currentCycles = 0;   // remaining 100 (41+)
        assertEquals(
                "It looks like this Egg will take a long time to hatch.",
                egg.getHatchStatusText(),
                "remaining 41+ message mismatch"
        );

        egg.currentCycles = 60;  // remaining 40 (11-40)
        assertEquals(
                "What will hatch from this? It doesn't seem close to hatching.",
                egg.getHatchStatusText(),
                "remaining 11-40 message mismatch"
        );

        egg.currentCycles = 90;  // remaining 10 (6-10)
        assertEquals(
                "It appears to move occasionally. It may be close to hatching.",
                egg.getHatchStatusText(),
                "remaining 6-10 message mismatch"
        );

        egg.currentCycles = 95;  // remaining 5 (<=5)
        assertEquals(
                "Sounds can be heard coming from inside! It will hatch soon!",
                egg.getHatchStatusText(),
                "remaining <=5 message mismatch"
        );

        // shouldHatch
        egg.currentCycles = 99;
        assertTrue(!egg.shouldHatch(), "shouldHatch should be false when currentCycles < hatchCycles");
        egg.currentCycles = 100;
        assertTrue(egg.shouldHatch(), "shouldHatch should be true when currentCycles >= hatchCycles");

        System.out.println("PokemonEggTest PASSED");
    }
}
