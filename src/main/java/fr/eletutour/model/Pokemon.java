package fr.eletutour.model;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;

public class Pokemon {
    private final PokemonFamily family;
    private final ObjectProperty<EvolutionStage> evolutionStage = new SimpleObjectProperty<>(EvolutionStage.EGG);

    // Stats are between 0 and 100
    private final DoubleProperty hunger = new SimpleDoubleProperty(100.0);
    private final DoubleProperty thirst = new SimpleDoubleProperty(100.0);
    private final DoubleProperty fun = new SimpleDoubleProperty(100.0);
    private final DoubleProperty cleanliness = new SimpleDoubleProperty(100.0);
    private final DoubleProperty health = new SimpleDoubleProperty(100.0);

    private final IntegerProperty age = new SimpleIntegerProperty(0); // In ticks or seconds

    // Rates of decay
    private static final double HUNGER_DECAY = 0.5;
    private static final double THIRST_DECAY = 0.8;
    private static final double FUN_DECAY = 0.3;
    private static final double CLEANLINESS_DECAY = 0.5;
    private static final double HEALTH_REGEN = 0.1;
    private static final double HEALTH_DECAY_RATE = 1.0;

    // Evolution thresholds
    private static final int STAGE_1_AGE = 50;
    private static final int STAGE_2_AGE = 300;
    private static final int STAGE_3_AGE = 600;

    public Pokemon() {
        // Select a random Pokemon family
        this.family = PokemonDatabase.getRandomFamily();

        // Initial state
        setEvolutionStage(EvolutionStage.EGG);
        setHunger(90); // Start hungry
    }

    public PokemonSpecies getCurrentSpecies() {
        return family.getSpeciesByStage(getEvolutionStage());
    }

    public PokemonFamily getFamily() {
        return family;
    }

    public void update() {
        // Only update if alive
        if (getHealth() <= 0)
            return;

        // Age increases
        setAge(getAge() + 1);

        // Stats decay
        decreaseStat(hunger, HUNGER_DECAY);
        decreaseStat(thirst, THIRST_DECAY);
        decreaseStat(fun, FUN_DECAY);
        decreaseStat(cleanliness, CLEANLINESS_DECAY);

        // Health logic
        if (getHunger() < 20 || getThirst() < 20 || getCleanliness() < 20) {
            decreaseStat(health, HEALTH_DECAY_RATE);
        } else {
            increaseStat(health, HEALTH_REGEN);
        }

        // Check for evolution
        checkEvolution();
    }

    private void checkEvolution() {
        EvolutionStage current = getEvolutionStage();
        if (current == EvolutionStage.EGG && getAge() >= STAGE_1_AGE) {
            setEvolutionStage(EvolutionStage.STAGE_1);
        } else if (current == EvolutionStage.STAGE_1 && getAge() >= STAGE_2_AGE) {
            setEvolutionStage(EvolutionStage.STAGE_2);
        } else if (current == EvolutionStage.STAGE_2 && getAge() >= STAGE_3_AGE) {
            setEvolutionStage(EvolutionStage.STAGE_3);
        }
    }

    // Actions
    public void feed() {
        if (getEvolutionStage() == EvolutionStage.EGG)
            return;
        increaseStat(hunger, 20.0);
        decreaseStat(cleanliness, 10.0); // Poop risk increases?
    }

    public void drink() {
        if (getEvolutionStage() == EvolutionStage.EGG)
            return;
        increaseStat(thirst, 20.0);
    }

    public void play() {
        if (getEvolutionStage() == EvolutionStage.EGG)
            return;
        increaseStat(fun, 25.0);
        decreaseStat(hunger, 5.0);
        decreaseStat(thirst, 5.0);
        decreaseStat(cleanliness, 10.0);
    }

    public void clean() {
        if (getEvolutionStage() == EvolutionStage.EGG)
            return;
        setCleanliness(100.0);
    }

    // Helpers
    private void decreaseStat(DoubleProperty stat, double amount) {
        double newValue = stat.get() - amount;
        if (newValue < 0)
            newValue = 0;
        stat.set(newValue);
    }

    private void increaseStat(DoubleProperty stat, double amount) {
        double newValue = stat.get() + amount;
        if (newValue > 100)
            newValue = 100;
        stat.set(newValue);
    }

    // Getters and Setters for Properties (JavaFX Bindings)
    public ObjectProperty<EvolutionStage> evolutionStageProperty() {
        return evolutionStage;
    }

    public EvolutionStage getEvolutionStage() {
        return evolutionStage.get();
    }

    public void setEvolutionStage(EvolutionStage stage) {
        this.evolutionStage.set(stage);
    }

    public DoubleProperty hungerProperty() {
        return hunger;
    }

    public double getHunger() {
        return hunger.get();
    }

    public void setHunger(double value) {
        this.hunger.set(value);
    }

    public DoubleProperty thirstProperty() {
        return thirst;
    }

    public double getThirst() {
        return thirst.get();
    }

    public void setThirst(double value) {
        this.thirst.set(value);
    }

    public DoubleProperty funProperty() {
        return fun;
    }

    public double getFun() {
        return fun.get();
    }

    public void setFun(double value) {
        this.fun.set(value);
    }

    public DoubleProperty cleanlinessProperty() {
        return cleanliness;
    }

    public double getCleanliness() {
        return cleanliness.get();
    }

    public void setCleanliness(double value) {
        this.cleanliness.set(value);
    }

    public DoubleProperty healthProperty() {
        return health;
    }

    public double getHealth() {
        return health.get();
    }

    public void setHealth(double value) {
        this.health.set(value);
    }

    public IntegerProperty ageProperty() {
        return age;
    }

    public int getAge() {
        return age.get();
    }

    public void setAge(int value) {
        this.age.set(value);
    }
}
