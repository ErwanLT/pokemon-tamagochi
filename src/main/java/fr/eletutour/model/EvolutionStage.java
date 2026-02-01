package fr.eletutour.model;

public enum EvolutionStage {
    EGG(0),
    STAGE_1(1),
    STAGE_2(2),
    STAGE_3(3);

    private final int stageLevel;

    EvolutionStage(int stageLevel) {
        this.stageLevel = stageLevel;
    }

    public int getStageLevel() {
        return stageLevel;
    }
}
