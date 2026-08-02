package spring.boot.desafio.nubank.dto;


import lombok.*;

import java.util.List;

@AllArgsConstructor
@Setter
@Getter
@NoArgsConstructor
public class ClientesDTO {

    private String nome;
    private List<ContatosDTO> contatos;
}
