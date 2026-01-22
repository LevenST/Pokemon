public enum ExpCurve {
    ERRATIC {
        @Override
        public long calculateExp(int n) {
            n = clampLevel(n);
            if (n <= 1) return 0;
            if (n < 50) {
                return (long) (Math.pow(n, 3) * (100 - n) / 50.0);
            } else if (n < 68) {
                return (long) (Math.pow(n, 3) * (150 - n) / 100.0);
            } else if (n < 98) {
                double factor = Math.floor((1911 - 10.0 * n) / 3.0);
                return (long) (Math.pow(n, 3) * factor / 500.0);
            } else {
                return (long) (Math.pow(n, 3) * (160 - n) / 100.0);
            }
        }
    },
    FAST {
        @Override
        public long calculateExp(int n) {
            n = clampLevel(n);
            if (n <= 1) return 0;
            return (long) ((4 * Math.pow(n, 3)) / 5.0);
        }

        // Easily invertible function is more efficient than binary search
        @Override
        public int calculateLevel(long exp) {
            if (exp <= 0) return 1;
            return Math.min((int) Math.floor(Math.cbrt((5 * exp) / 4.0)), 100);
        }
    },
    MEDIUM_FAST {
        @Override
        public long calculateExp(int n) {
            n = clampLevel(n);
            if (n <= 1) return 0;
            return (long) Math.pow(n, 3);
        }

        // Easily invertible function is more efficient than binary search
        @Override
        public int calculateLevel(long exp) {
            if (exp <= 0) return 1;
            return Math.min((int) Math.floor(Math.cbrt(exp)), 100);
        }
    },
    MEDIUM_SLOW {
        @Override
        public long calculateExp(int n) {
            n = clampLevel(n);
            if (n <= 1) return 0;
            return (long) ((6.0 / 5) * Math.pow(n, 3) - 15 * Math.pow(n, 2) + 100 * n - 140);
        }
    },
    SLOW {
        @Override
        public long calculateExp(int n) {
            n = clampLevel(n);
            if (n <= 1) return 0;
            return (long) ((5 * Math.pow(n, 3)) / 4.0);
        }

        // Easily invertible function is more efficient than binary search
        @Override
        public int calculateLevel(long exp) {
            if (exp <= 0) return 1;
            return Math.min((int) Math.floor(Math.cbrt((4 * exp) / 5.0)), 100);
        }
    },
    FLUCTUATING {
        @Override
        public long calculateExp(int n) {
            n = clampLevel(n);
            if (n <= 1) return 0;
            if (n < 15) {
                double factor = Math.floor((n + 1.0) / 3.0) + 24;
                return (long) (Math.pow(n, 3) * factor / 50.0);
            } else if (n < 36) {
                return (long) (Math.pow(n, 3) * (n + 14) / 50.0);
            } else {
                double factor = Math.floor(n / 2.0) + 32;
                return (long) (Math.pow(n, 3) * factor / 50.0);
            }
        }
    };

    /**
     * Abstract method for calculating exp (implemented by each constant)
     * @param level The level of the Pokemon
     * @return The experience of the level
     */
    public abstract long calculateExp(int level);

    /**
     * Calculates the level based on the given experience points.
     * This is used for non-invertible exp curve functions, else this is overridden
     * Uses binary search to find the appropriate level.
     *
     * @param exp The experience points
     * @return The level corresponding to the experience
     */
    public int calculateLevel(long exp) {
        if (exp <= 0) return 1;

        int low = 1;
        int high = 100;

        while (low <= high) {
            int mid = (low + high) / 2;
            long expAtMid = calculateExp(mid);
            long expAtMidPlus1 = calculateExp(mid + 1);

            if (exp >= expAtMid && exp < expAtMidPlus1) {
                return mid;
            } else if (exp < expAtMid) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        // If we get here, the exp is beyond level 100
        return 100;
    }

    /**
     * Helper to clamp level between 1 and 100
     * @param n The level of the Pokemon
     * @return The level within the allowed bounds
     */
    private static int clampLevel(int n) {
        return Math.max(1, Math.min(100, n));
    }

    public static final int size;
    static {
        size = values().length;
    }
}
