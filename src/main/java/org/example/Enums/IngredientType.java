package org.example.Enums;

public enum IngredientType {
    MEAT(IngredientCategory.MEAT, false),
    CHEESE(IngredientCategory.CHEESE, false),
    TOPPING(IngredientCategory.TOPPING, true),
    SAUCE(IngredientCategory.SAUCE, true);

    private final IngredientCategory category;
    private final boolean included;

    IngredientType(IngredientCategory category, boolean included) {
        this.category = category;
        this.included = included;
    }

    public IngredientCategory getCategory() {
        return category;
    }

    public boolean isIncluded() {
        return included;
    }
}
