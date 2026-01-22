public enum Gender {
    MALE, FEMALE, UNKNOWN;

    public static final int size;
    static {
        size = values().length;
    }
}
