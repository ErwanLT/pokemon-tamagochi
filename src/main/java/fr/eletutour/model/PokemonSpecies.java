package fr.eletutour.model;

public class PokemonSpecies {
    private final String name;
    private final String spritePath;

    public PokemonSpecies(String name, String spritePath) {
        this.name = name;
        this.spritePath = spritePath;
    }

    public String getName() {
        return name;
    }

    public String getSpritePath() {
        return spritePath;
    }
}
