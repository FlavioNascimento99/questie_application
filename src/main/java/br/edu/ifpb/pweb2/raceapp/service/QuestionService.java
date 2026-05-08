package br.edu.ifpb.pweb2.raceapp.service;

import br.edu.ifpb.pweb2.raceapp.dto.QuestionDto;
import br.edu.ifpb.pweb2.raceapp.model.Question;
import br.edu.ifpb.pweb2.raceapp.model.Race;
import br.edu.ifpb.pweb2.raceapp.repository.QuestionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class QuestionService {

    private final QuestionRepository questionRepository;
    private final RaceService raceService;

    @Transactional
    public Question saveQuestion(QuestionDto questionDto, Long raceId) {
        Race race = raceService.findById(raceId);

        Question question = new Question();
        question.setStatement(questionDto.getStatement());
        question.setOptions(List.of(
                questionDto.getOption1(),
                questionDto.getOption2(),
                questionDto.getOption3(),
                questionDto.getOption4()
        ));
        question.setAnswer(questionDto.getAnswer());
        question.setRace(race);

        race.setActive(true);

        return questionRepository.save(question);
    }

    public List<Question> findByRace(Race race) {
        return questionRepository.findByRace(race);
    }

}
