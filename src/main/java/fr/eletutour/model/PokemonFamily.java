package fr.eletutour.model;

public class PokemonFamily {
    private final String familyName;
    private final PokemonSpecies eggStage;
    private final PokemonSpecies stage1;
    private final PokemonSpecies stage2;
    private final PokemonSpecies stage3;

    public PokemonFamily(String familyName, PokemonSpecies eggStage,
            PokemonSpecies stage1, PokemonSpecies stage2, PokemonSpecies stage3) {
        this.familyName = familyName;
        this.eggStage = eggStage;
        this.stage1 = stage1;
        this.stage2 = stage2;
        this.stage3 = stage3;
    }

    public String getFamilyName() {
        return familyName;
    }

    public PokemonSpecies getSpeciesByStage(EvolutionStage stage) {
        switch (stage) {
            case EGG:
                return eggStage;
            case STAGE_1:
                return stage1;
            case STAGE_2:
                return stage2;
            case STAGE_3:
                return stage3;
            default:
                return eggStage;
        }
    }
}
