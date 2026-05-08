package br.edu.ifpb.pweb2.raceapp.dto;

import br.edu.ifpb.pweb2.raceapp.model.Player;
import br.edu.ifpb.pweb2.raceapp.model.Race;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResultDto {

    private Player player;
    private Race race;
    private int correctAnswers;
    private int score;
    private LocalDateTime createdAt;

}
