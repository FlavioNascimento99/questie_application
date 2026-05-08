package br.edu.ifpb.pweb2.raceapp.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RaceDto {

    @NotBlank(message = "Título é obrigatório")
    @Size(max = 100, message = "Título não pode exceder 100 caracteres")
    private String title;

    @NotBlank(message = "Descrição é obrigatória")
    @Size(max = 200, message = "Descrição não pode exceder 200 caracteres")
    private String description;

    @Min(value = 0, message = "Tempo deve ser zero ou positivo")
    private Integer timeSeconds;

    @NotNull(message = "Categoria e obrigatoria")
    private Long categoryId;

}
