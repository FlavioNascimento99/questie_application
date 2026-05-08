package br.edu.ifpb.pweb2.raceapp.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuestionDto {

    @NotBlank(message = "Enunciado é obrigatório")
    private String statement;

    @NotBlank(message = "Opção 1 é obrigatória")
    private String option1;

    @NotBlank(message = "Opção 2 é obrigatória")
    private String option2;

    @NotBlank(message = "Opção 3 é obrigatória")
    private String option3;

    @NotBlank(message = "Opção 4 é obrigatória")
    private String option4;

    @NotNull(message = "Resposta correta é obrigatória")
    @Min(value = 0, message = "Resposta deve ser entre 0 e 3")
    @Max(value = 3, message = "Resposta deve ser entre 0 e 3")
    private Integer answer;

}
