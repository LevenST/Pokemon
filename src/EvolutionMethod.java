public enum EvolutionMethod {
    LEVEL,
    USE_ITEM,
    LEVEL_UP,
    HAPPINESS,
    TRADE,
    HELD_ITEM,
    TIME_OF_DAY,
    DATE,
    KNOWS_MOVE,
    GENDER,
    SHEDINJA,
    IN_AREA,
    REGION;

    public static final int size;
    static {
        size = values().length;
    }
}
