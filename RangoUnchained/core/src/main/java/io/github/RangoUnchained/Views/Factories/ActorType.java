package io.github.RangoUnchained.Views.Factories;

public enum ActorType {

    // Input types
    TEXTBUTTON(Category.INPUT),
    TOUCHPAD(Category.INPUT),
    SHOOTBUTTON(Category.INPUT),
    PAUSEBUTTON(Category.INPUT),

    // Table types
    HEARTS(Category.TABLE),
    SCORE(Category.TABLE),
    TIME(Category.TABLE),
    POWERUP(Category.TABLE),
    TUTORIAL(Category.TABLE);

    private final Category category;

    ActorType(Category category) {
        this.category = category;
    }

    public Category getCategory() {
        return category;
    }

    public enum Category {
        INPUT,
        TABLE;
    }
}
