package br.edu.ifpb.pweb2.raceapp.repository;

import br.edu.ifpb.pweb2.raceapp.model.Question;
import br.edu.ifpb.pweb2.raceapp.model.Race;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Long> {

    List<Question> findByRace(Race race);

    boolean existsByRaceAndStatement(Race race, String statement);

}
