package br.edu.ifpb.pweb2.raceapp.repository;

import br.edu.ifpb.pweb2.raceapp.model.Player;
import br.edu.ifpb.pweb2.raceapp.model.Race;
import br.edu.ifpb.pweb2.raceapp.model.Result;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ResultRepository extends JpaRepository<Result, Long> {

    List<Result> findAllByOrderByScoreDesc();

    List<Result> findByPlayer(Player player);

    List<Result> findByPlayerOrderByCreatedAtDesc(Player player);

    List<Result> findByRaceOrderByScoreDesc(Race race);

    List<Result> findByCreatedAtAfterOrderByScoreDesc(LocalDateTime createdAt);

    List<Result> findByRaceAndCreatedAtAfterOrderByScoreDesc(Race race, LocalDateTime createdAt);

}
