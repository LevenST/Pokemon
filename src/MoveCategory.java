public enum MoveCategory {
    PHYSICAL, SPECIAL, STATUS;

    public static final int size;
    static {
        size = values().length;
    }
}
