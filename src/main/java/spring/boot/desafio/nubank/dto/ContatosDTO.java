package spring.boot.desafio.nubank.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@Setter
@Getter
@NoArgsConstructor
public class ContatosDTO {

    private String telefone;
    private String email;
    private Long clienteId;
}
