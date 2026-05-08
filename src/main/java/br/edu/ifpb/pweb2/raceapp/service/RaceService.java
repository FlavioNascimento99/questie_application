package br.edu.ifpb.pweb2.raceapp.service;

import br.edu.ifpb.pweb2.raceapp.dto.RaceDto;
import br.edu.ifpb.pweb2.raceapp.model.Categorie;
import br.edu.ifpb.pweb2.raceapp.model.Race;
import br.edu.ifpb.pweb2.raceapp.repository.CategorieRepository;
import br.edu.ifpb.pweb2.raceapp.repository.RaceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RaceService {

    private final RaceRepository raceRepository;
    private final CategorieRepository categorieRepository;

    public List<Race> allActiveRaces() {
        return raceRepository.findByActiveTrue();
    }

    public List<Race> findAll() {
        return raceRepository.findAll(Sort.by(Sort.Direction.ASC, "title"));
    }

    public Race saveRace(RaceDto raceDto) {
        try {
            Race race = new Race();
            race.setTitle(raceDto.getTitle());
            race.setDescription(raceDto.getDescription());
            Integer timeSeconds = raceDto.getTimeSeconds();
            race.setTimeSeconds(timeSeconds != null ? timeSeconds : 0);
            race.setActive(false);
            if (raceDto.getCategoryId() != null) {
                Categorie category = categorieRepository.findById(raceDto.getCategoryId())
                        .orElseThrow(() -> new RuntimeException("Categoria nao encontrada"));
                race.setCategory(category);
            }
            return raceRepository.save(race);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao salvar corrida", e);
        }
    }

    public Race findById(Long id) {
        return raceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Corrida não encontrada"));
    }

}
