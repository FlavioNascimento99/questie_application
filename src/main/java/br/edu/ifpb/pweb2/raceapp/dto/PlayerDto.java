package br.edu.ifpb.pweb2.raceapp.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlayerDto {

    @NotBlank(message = "Nome é obrigatório")
    @Size(max = 50, message = "Nome não pode exceder 50 caracteres")
    private String name;

    private String email;

    private Boolean admin = false;

}
