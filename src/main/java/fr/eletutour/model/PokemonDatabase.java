package fr.eletutour.model;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class PokemonDatabase {
        private static final List<PokemonFamily> FAMILIES = Arrays.asList(
                        // Bulbasaur family
                        new PokemonFamily(
                                        "Bulbasaur",
                                        new PokemonSpecies("Oeuf", "/images/egg.png"),
                                        new PokemonSpecies("Bulbizarre", "/images/bulbasaur.png"),
                                        new PokemonSpecies("Herbizarre", "/images/ivysaur.png"),
                                        new PokemonSpecies("Florizarre", "/images/venusaur.png")),

                        // Charmander family
                        new PokemonFamily(
                                        "Charmander",
                                        new PokemonSpecies("Oeuf", "/images/egg.png"),
                                        new PokemonSpecies("Salamèche", "/images/charmander.png"),
                                        new PokemonSpecies("Reptincel", "/images/charmeleon.png"),
                                        new PokemonSpecies("Dracaufeu", "/images/charizard.png")),

                        // Squirtle family
                        new PokemonFamily(
                                        "Squirtle",
                                        new PokemonSpecies("Oeuf", "/images/egg.png"),
                                        new PokemonSpecies("Carapuce", "/images/squirtle.png"),
                                        new PokemonSpecies("Carabaffe", "/images/wartortle.png"),
                                        new PokemonSpecies("Tortank", "/images/blastoise.png")),

                        // Famille Pikachu
                        new PokemonFamily("Pikachu",
                                        new PokemonSpecies("Oeuf", "/images/egg.png"),
                                        new PokemonSpecies("Pichu", "/images/pichu.png"),
                                        new PokemonSpecies("Pikachu", "/images/pikachu.png"),
                                        new PokemonSpecies("Raichu", "/images/raichu.png")),

                        // Famille Ectoplasma (Spectre)
                        new PokemonFamily("Gastly",
                                        new PokemonSpecies("Oeuf", "/images/egg.png"),
                                        new PokemonSpecies("Fantominus", "/images/gastly.png"),
                                        new PokemonSpecies("Spectrum", "/images/haunter.png"),
                                        new PokemonSpecies("Ectoplasma", "/images/gengar.png")),

                        // Famille Dracolosse (Dragon)
                        new PokemonFamily("Dratini",
                                        new PokemonSpecies("Oeuf", "/images/egg.png"),
                                        new PokemonSpecies("Minidraco", "/images/dratini.png"),
                                        new PokemonSpecies("Draco", "/images/dragonair.png"),
                                        new PokemonSpecies("Dracolosse", "/images/dragonite.png")),

                        // Famille Mackogneur (Combat)
                        new PokemonFamily("Machop",
                                        new PokemonSpecies("Oeuf", "/images/egg.png"),
                                        new PokemonSpecies("Machoc", "/images/machop.png"),
                                        new PokemonSpecies("Machopeur", "/images/machoke.png"),
                                        new PokemonSpecies("Mackogneur", "/images/machamp.png")),

                        // Famille Alakazam (Psy)
                        new PokemonFamily("Abra",
                                        new PokemonSpecies("Oeuf", "/images/egg.png"),
                                        new PokemonSpecies("Abra", "/images/abra.png"),
                                        new PokemonSpecies("Kadabra", "/images/kadabra.png"),
                                        new PokemonSpecies("Alakazam", "/images/alakazam.png")),

                        // Famille Grolem (Roche)
                        new PokemonFamily("Geodude",
                                        new PokemonSpecies("Oeuf", "/images/egg.png"),
                                        new PokemonSpecies("Racaillou", "/images/geodude.png"),
                                        new PokemonSpecies("Gravalanch", "/images/graveler.png"),
                                        new PokemonSpecies("Grolem", "/images/golem.png")));

        private static final Random RANDOM = new Random();

        public static PokemonFamily getRandomFamily() {
                return FAMILIES.get(RANDOM.nextInt(FAMILIES.size()));
        }

        public static List<PokemonFamily> getAllFamilies() {
                return FAMILIES;
        }
}
