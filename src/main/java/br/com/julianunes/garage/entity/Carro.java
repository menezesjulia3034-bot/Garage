package br.com.julianunes.garage.entity;

import br.com.julianunes.garage.enums.StatusCarro;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Getter;
import lombok.Setter;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.NotNull;

@Getter
@Setter
@Entity
public class Carro {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "A marca é obrigatória. ")
    private String marca;

    @NotBlank(message = "O modelo é obrigatório. ")
    private String modelo;

    @Min(value = 1886, message = "O ano deve ser 1886 ou posterior." )
    private Integer ano;

    @Pattern(
            regexp = "^[A-Z]{3}-?[0-9]{4}$|^[A-Z]{3}[0-9][A-Z][0-9]{2}$",
            message = "A placa deve estar no formato ABC-123 ou ABC1D23."
    )
    private String placa;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "O status é obrigatório.")
    private StatusCarro status;

public Carro() {
}

public Carro(String marca, String modelo, Integer ano, String placa, StatusCarro status) {
    this.marca = marca;
    this.modelo = modelo;
    this.ano = ano;
    this.placa = placa;
    this.status = status;
}
}
