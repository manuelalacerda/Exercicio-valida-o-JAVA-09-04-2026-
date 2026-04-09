package br.fiap.com.rpg.character.validation;

import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Character {

    @NotBlank(message = "Nome é obrigatório")
    @Size(min = 3, max = 50, message = "Nome deve ter entre 3 e 50 caracteres")
    private String name;

    @NotBlank(message = "Email é obrigatório")
    @Email(message = "Email inválido")
    private String email;

    @NotNull(message = "Idade é obrigatória")
    @Min(12)
    @Max(120)
    private Integer age;

    @NotBlank(message = "Classe é obrigatória")
    @Pattern(regexp = "Warrior|Mage|Rogue|Paladin|Archer",
            message = "Classe inválida")
    private String characterClass;

    @NotNull
    @Min(1)
    @Max(100)
    private Integer level;

    @NotNull
    @DecimalMin("0.0")
    private Double hp;

    @NotNull
    @PastOrPresent(message = "Data não pode ser futura")
    private LocalDate createdAt;

    @NotBlank
    @Pattern(regexp = "CHAR-\\d{4}", message = "Formato: CHAR-1234")
    private String characterCode;
}