package spring.boot.desafio.nubank.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
@AllArgsConstructor
public class ContatosResponseDTO {

    private long Id;
    private String telefone;
    private String email;
    private long clienteId;
}
