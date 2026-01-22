public class MoveEffect {
    private int chance;
    private MoveEffectList effect;

    public MoveEffect(int chance, MoveEffectList effect) {
        this.chance = chance;
        this.effect = effect;
    }

    public int getChance() { return chance; }
    public MoveEffectList getEffect() { return effect; }
}
