package workspace;

public enum Status {
    NONE,
    BORN,
    LIFE,
    DIED;

    public Status step1 (int around) {
        switch (this) {
            case NONE -> {
                return  (around == 3) ? BORN : NONE;
            }
            case LIFE -> {
                return  (around <= 1 || around >= 4) ? DIED : LIFE;
            }
            default -> {
                return this;
            }

        }
    }

    public Status step2 () {
        switch (this) {
            case BORN -> {
                return LIFE;
            }
            case DIED -> {
                return NONE;
            }
            default -> {
                return this;
            }
        }
    }

    public boolean isCell() {
        return this == LIFE || this == DIED;
    }
}
