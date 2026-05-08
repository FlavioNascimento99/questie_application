package br.edu.ifpb.pweb2.raceapp.repository;

import br.edu.ifpb.pweb2.raceapp.model.Race;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RaceRepository extends JpaRepository<Race, Long> {

    List<Race> findByActiveTrue();

    Optional<Race> findByTitleIgnoreCase(String title);

    long countByActiveTrue();

}
