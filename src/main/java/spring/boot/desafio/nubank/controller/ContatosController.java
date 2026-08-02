package spring.boot.desafio.nubank.controller;


import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import spring.boot.desafio.nubank.dto.ContatosDTO;
import spring.boot.desafio.nubank.model.Clientes;
import spring.boot.desafio.nubank.model.Contatos;
import spring.boot.desafio.nubank.repository.ClientesRepository;
import spring.boot.desafio.nubank.repository.ContatosRepository;

import java.util.Optional;

@RestController
@RequestMapping("/contatos")
public class ContatosController {


    @Autowired
    private ContatosRepository contatosRepository;

    @Autowired
    private ClientesRepository clientesRepository;

    @PostMapping()
    public ResponseEntity<?> criar(@RequestBody ContatosDTO dto){

        Optional<Clientes> clientesOptional = clientesRepository.findById(dto.getClienteId());
        if(clientesOptional.isEmpty()){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Cliente não encontrado.");
        }

        Contatos contato = new Contatos();
        contato.setTelefone(dto.getTelefone());
        contato.setEmail(dto.getEmail());
        contato.setClientes(clientesOptional.get());

        return ResponseEntity.status(HttpStatus.CREATED).body(contato);
    }


}
