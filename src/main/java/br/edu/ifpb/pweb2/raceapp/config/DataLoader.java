package br.edu.ifpb.pweb2.raceapp.config;

import br.edu.ifpb.pweb2.raceapp.model.Categorie;
import br.edu.ifpb.pweb2.raceapp.model.Player;
import br.edu.ifpb.pweb2.raceapp.model.Question;
import br.edu.ifpb.pweb2.raceapp.model.Race;
import br.edu.ifpb.pweb2.raceapp.repository.CategorieRepository;
import br.edu.ifpb.pweb2.raceapp.repository.PlayerRepository;
import br.edu.ifpb.pweb2.raceapp.repository.QuestionRepository;
import br.edu.ifpb.pweb2.raceapp.repository.RaceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final PlayerRepository playerRepository;
    private final RaceRepository raceRepository;
    private final QuestionRepository questionRepository;
    private final CategorieRepository categorieRepository;

    @Override
    public void run(String... args) {
        Categorie logicCategory = ensureCategory("Logica");
        Categorie knowledgeCategory = ensureCategory("Conhecimento");

        Player admin = playerRepository.findByName("admin")
                .orElseGet(() -> {
                    Player player = new Player();
                    player.setName("admin");
                    player.setEmail("admin@example.com");
                    player.setAdmin(true);
                    return playerRepository.save(player);
                });

        Race race1 = ensureRace("Sprint Logica", "Desafios rapidos de logica", 60, admin, logicCategory);
        Race race2 = ensureRace("Sprint Conhecimento", "Perguntas gerais de conhecimento", 90, admin, knowledgeCategory);

        ensureQuestion(race1, "Quanto e 2 + 2?", List.of("3", "4", "5", "6"), 1);
        ensureQuestion(race1, "Qual numero e par?", List.of("3", "7", "10", "11"), 2);
        ensureQuestion(race1, "Qual e o proximo da sequencia 2, 4, 6, ?", List.of("7", "8", "9", "10"), 1);
        ensureQuestion(race1, "Quanto e 5 * 3?", List.of("8", "12", "15", "18"), 2);
        ensureQuestion(race1, "Qual e o resultado de 9 - 4?", List.of("3", "4", "5", "6"), 2);
        ensureQuestion(race1, "Quanto e 12 / 3?", List.of("2", "3", "4", "5"), 2);
        ensureQuestion(race1, "Qual e a raiz quadrada de 81?", List.of("7", "8", "9", "10"), 2);
        ensureQuestion(race1, "Qual numero vem antes de 20?", List.of("18", "19", "20", "21"), 1);
        ensureQuestion(race1, "Quanto e 7 + 8?", List.of("13", "14", "15", "16"), 2);

        ensureQuestion(race2, "Qual e a capital do Brasil?", List.of("Rio de Janeiro", "Brasilia", "Sao Paulo", "Salvador"), 1);
        ensureQuestion(race2, "Qual planeta e conhecido como planeta vermelho?", List.of("Terra", "Marte", "Jupiter", "Venus"), 1);
        ensureQuestion(race2, "Qual e a cor do ceu em um dia claro?", List.of("Azul", "Verde", "Preto", "Rosa"), 0);
        ensureQuestion(race2, "Qual e o maior oceano?", List.of("Atlantico", "Indico", "Pacifico", "Artico"), 2);
        ensureQuestion(race2, "Quantos dias tem uma semana?", List.of("5", "6", "7", "8"), 2);
        ensureQuestion(race2, "Qual e o maior planeta do sistema solar?", List.of("Terra", "Jupiter", "Marte", "Saturno"), 1);
        ensureQuestion(race2, "Quantos continentes existem?", List.of("5", "6", "7", "8"), 2);
        ensureQuestion(race2, "Qual e a capital de Portugal?", List.of("Porto", "Lisboa", "Faro", "Braga"), 1);
        ensureQuestion(race2, "Qual e o idioma oficial do Brasil?", List.of("Espanhol", "Portugues", "Ingles", "Frances"), 1);
    }

    private Race ensureRace(String title, String description, int timeSeconds, Player createdBy, Categorie category) {
        return raceRepository.findByTitleIgnoreCase(title)
                .map(existing -> {
                    boolean changed = false;
                    if (existing.getCategory() == null) {
                        existing.setCategory(category);
                        changed = true;
                    }
                    if (existing.getCreatedBy() == null) {
                        existing.setCreatedBy(createdBy);
                        changed = true;
                    }
                    if (existing.getTimeSeconds() == null) {
                        existing.setTimeSeconds(timeSeconds);
                        changed = true;
                    }
                    return changed ? raceRepository.save(existing) : existing;
                })
                .orElseGet(() -> buildRace(title, description, timeSeconds, createdBy, category));
    }

    private Race buildRace(String title, String description, int timeSeconds, Player createdBy, Categorie category) {
        Race race = new Race();
        race.setTitle(title);
        race.setDescription(description);
        race.setTimeSeconds(timeSeconds);
        race.setActive(true);
        race.setCreatedBy(createdBy);
        race.setCategory(category);
        return raceRepository.save(race);
    }

    private Categorie ensureCategory(String name) {
        return categorieRepository.findByNameIgnoreCase(name)
                .orElseGet(() -> {
                    Categorie categorie = new Categorie();
                    categorie.setName(name);
                    return categorieRepository.save(categorie);
                });
    }

    private void ensureQuestion(Race race, String statement, List<String> options, int answerIndex) {
        if (questionRepository.existsByRaceAndStatement(race, statement)) {
            return;
        }

        createQuestion(race, statement, options, answerIndex);
    }

    private void createQuestion(Race race, String statement, List<String> options, int answerIndex) {
        Question question = new Question();
        question.setStatement(statement);
        question.setOptions(new ArrayList<>(options));
        question.setAnswer(answerIndex);
        question.setRace(race);
        questionRepository.save(question);
    }
}
