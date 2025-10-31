package com.projeto.projeto.controller;

import com.projeto.projeto.business.PersonagemService;
import com.projeto.projeto.infrastructure.entitys.Personagem;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/personagem")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE})
public class PersonagemController {

    private final PersonagemService personagemService;

    // 1. CREATE (POST /personagem)
    @PostMapping
    public ResponseEntity<Void> salvarPersonagem(@RequestBody Personagem personagem){
        try {
            personagemService.salvarPersonagem(personagem);
            return new ResponseEntity<>(HttpStatus.CREATED); // 201
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST); // 400
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.CONFLICT); // 409 (Nome duplicado)
        }
    }

    // 2. READ ONE (GET /personagem?nome=...)
    @GetMapping
    public ResponseEntity<Personagem> buscarPersonagemPorNome(@RequestParam String nome){
        try {
            return ResponseEntity.ok(personagemService.buscarPersonagemPorNome(nome)); // 200
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND); // 404
        }
    }

    // 2. READ ALL (GET /personagem/todos) - PARA LISTAGEM NO HTML
    @GetMapping("/todos")
    public ResponseEntity<List<Personagem>> buscarTodosPersonagens(){
        List<Personagem> personagens = personagemService.buscarTodos();
        return ResponseEntity.ok(personagens); // 200
    }

    // 3. UPDATE (PUT /personagem?nome=...)
    @PutMapping
    public ResponseEntity<Void> atualizarPersonagemPorNome(@RequestParam String nome, @RequestBody Personagem personagem){
        try {
            personagemService.atualizarPersonagemPorNome(nome, personagem);
            return ResponseEntity.ok().build(); // 200
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND); // 404
        }
    }

    // 4. DELETE (DELETE /personagem?nome=...)
    @DeleteMapping
    public ResponseEntity<Void> deletarPersonagemPorNome(@RequestParam String nome){
        try {
            personagemService.deletarPersonagemPorNome(nome);
            return ResponseEntity.ok().build(); // 200
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND); // 404
        }
    }
}