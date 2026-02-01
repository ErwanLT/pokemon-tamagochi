package fr.eletutour.controller;

import fr.eletutour.model.EvolutionStage;
import fr.eletutour.model.Pokemon;
import fr.eletutour.model.PokemonSpecies;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.util.Duration;

import java.io.InputStream;

public class GameController {

    @FXML
    private ProgressBar hungerBar;
    @FXML
    private ProgressBar thirstBar;
    @FXML
    private ProgressBar funBar;
    @FXML
    private ProgressBar cleanlinessBar;
    @FXML
    private ProgressBar healthBar;

    @FXML
    private Label ageLabel;
    @FXML
    private Label stageLabel;
    @FXML
    private Label statusLabel;

    @FXML
    private ImageView pokemonImage;

    @FXML
    private Button feedButton;
    @FXML
    private Button drinkButton;
    @FXML
    private Button playButton;
    @FXML
    private Button cleanButton;

    @FXML
    private VBox gameContainer;

    private Pokemon pokemon;
    private Timeline gameLoop;

    @FXML
    public void initialize() {
        pokemon = new Pokemon();

        // Bind progress bars to pokemon properties (normalize 0-100 to 0-1)
        hungerBar.progressProperty().bind(pokemon.hungerProperty().divide(100.0));
        thirstBar.progressProperty().bind(pokemon.thirstProperty().divide(100.0));
        funBar.progressProperty().bind(pokemon.funProperty().divide(100.0));
        cleanlinessBar.progressProperty().bind(pokemon.cleanlinessProperty().divide(100.0));
        healthBar.progressProperty().bind(pokemon.healthProperty().divide(100.0));

        // Bind labels
        ageLabel.textProperty().bind(pokemon.ageProperty().asString("Age: %d"));

        // Listener for evolution stage to update image and label
        pokemon.evolutionStageProperty().addListener((obs, oldVal, newVal) -> updatePokemonView(newVal));

        // Initial view update
        updatePokemonView(pokemon.getEvolutionStage());

        // Start Game Loop
        gameLoop = new Timeline(new KeyFrame(Duration.seconds(1), e -> {
            pokemon.update();
            checkGameOver();
        }));
        gameLoop.setCycleCount(Timeline.INDEFINITE);
        gameLoop.play();
    }

    private void updatePokemonView(EvolutionStage stage) {
        PokemonSpecies species = pokemon.getCurrentSpecies();
        stageLabel.setText("Stage: " + species.getName());

        String imagePath = species.getSpritePath();
        try (InputStream is = getClass().getResourceAsStream(imagePath)) {
            if (is != null) {
                pokemonImage.setImage(new Image(is));
            } else {
                // Fallback if image not found
                pokemonImage.setImage(null);
                statusLabel.setText("Image not found: " + imagePath);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void checkGameOver() {
        if (pokemon.getHealth() <= 0) {
            statusLabel.setText("Pokemon has fainted! Game Over.");
            gameLoop.stop();
            disableControls();
        }
    }

    private void disableControls() {
        feedButton.setDisable(true);
        drinkButton.setDisable(true);
        playButton.setDisable(true);
        cleanButton.setDisable(true);
    }

    @FXML
    private void handleFeed() {
        pokemon.feed();
        statusLabel.setText("Yummy!");
    }

    @FXML
    private void handleDrink() {
        pokemon.drink();
        statusLabel.setText("Slurp!");
    }

    @FXML
    private void handlePlay() {
        pokemon.play();
        statusLabel.setText("Weee!");
    }

    @FXML
    private void handleClean() {
        pokemon.clean();
        statusLabel.setText("Sparkling clean!");
    }
}
