package br.edu.ifpb.pweb2.raceapp.session;

import br.edu.ifpb.pweb2.raceapp.model.Question;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RaceSession {

    private Long raceId;
    private List<Question> questions;
    private int currentIndex;
    private int correctAnswers;
    private Instant raceStartedAt;

}
