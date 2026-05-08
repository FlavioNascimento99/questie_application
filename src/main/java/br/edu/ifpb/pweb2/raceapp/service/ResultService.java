package br.edu.ifpb.pweb2.raceapp.service;

import br.edu.ifpb.pweb2.raceapp.dto.ResultDto;
import br.edu.ifpb.pweb2.raceapp.model.Player;
import br.edu.ifpb.pweb2.raceapp.model.Race;
import br.edu.ifpb.pweb2.raceapp.model.Result;
import br.edu.ifpb.pweb2.raceapp.repository.ResultRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ResultService {

    private final ResultRepository resultRepository;
    private final ModelMapper modelMapper;

    public Result saveResult(ResultDto resultDto) {
        Result result = modelMapper.map(resultDto, Result.class);
        return resultRepository.save(result);
    }

    public Result findById(Long id) {
        return resultRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Resultado não encontrado"));
    }

    public List<Result> allOrderByScoreDesc() {
        return resultRepository.findAllByOrderByScoreDesc();
    }

    public List<Result> ranking(Race race, LocalDateTime createdAfter) {
        if (race != null && createdAfter != null) {
            return resultRepository.findByRaceAndCreatedAtAfterOrderByScoreDesc(race, createdAfter);
        }

        if (race != null) {
            return resultRepository.findByRaceOrderByScoreDesc(race);
        }

        if (createdAfter != null) {
            return resultRepository.findByCreatedAtAfterOrderByScoreDesc(createdAfter);
        }

        return resultRepository.findAllByOrderByScoreDesc();
    }

    public List<Result> findByPlayer(Player player) {
        return resultRepository.findByPlayerOrderByCreatedAtDesc(player);
    }

}
