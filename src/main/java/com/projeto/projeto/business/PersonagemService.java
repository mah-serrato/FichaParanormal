package com.projeto.projeto.business;

import com.projeto.projeto.infrastructure.entitys.Personagem;
import com.projeto.projeto.infrastructure.repository.PersonagemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class PersonagemService {

    private final PersonagemRepository repository;

    public PersonagemService(PersonagemRepository repository) {
        this.repository = repository;
    }

    // CREATE
    @Transactional
    public Personagem salvarPersonagem(Personagem personagem){
        if (personagem.getNome() == null || personagem.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do personagem é obrigatório.");
        }
        if (repository.findByNome(personagem.getNome()).isPresent()) {
            throw new RuntimeException("Já existe um personagem com este nome.");
        }
        return repository.saveAndFlush(personagem);
    }

    // READ ONE
    public Personagem buscarPersonagemPorNome(String nome){
        return repository.findByNome(nome).orElseThrow(
                () -> new RuntimeException("Personagem com nome '" + nome + "' não encontrado")
        );
    }

    // READ ALL (Novo método para listar todos no HTML)
    public List<Personagem> buscarTodos() {
        return repository.findAll();
    }

    // DELETE
    @Transactional
    public void deletarPersonagemPorNome(String nome){
        Optional<Personagem> personagem = repository.findByNome(nome);
        if (personagem.isPresent()) {
            repository.delete(personagem.get());
        } else {
            throw new RuntimeException("Personagem com nome '" + nome + "' não encontrado para deletar");
        }
    }

    // UPDATE
    @Transactional
    public Personagem atualizarPersonagemPorNome(String nome, Personagem dadosAtualizados){
        Personagem personagemEntity = repository.findByNome(nome).orElseThrow(() ->
                new RuntimeException("Personagem com nome '" + nome + "' não encontrado"));

        // Variável de controle
        boolean nexAumentou = false;

        // --- 1. Atualiza NEX e verifica a condição de aumento ---
        if (dadosAtualizados.getNex() != null) {
            if (dadosAtualizados.getNex() > personagemEntity.getNex()) {
                nexAumentou = true;
            }
            personagemEntity.setNex(dadosAtualizados.getNex());
        }

        // --- 2. Atualiza campos simples (Vida, Sanidade, Defesa, PE, etc.) ---
        if (dadosAtualizados.getIdade() != null) personagemEntity.setIdade(dadosAtualizados.getIdade());
        if (dadosAtualizados.getClasse() != null && !dadosAtualizados.getClasse().isEmpty()) personagemEntity.setClasse(dadosAtualizados.getClasse());

        if (dadosAtualizados.getVida() != null) personagemEntity.setVida(dadosAtualizados.getVida());
        if (dadosAtualizados.getSanidade() != null) personagemEntity.setSanidade(dadosAtualizados.getSanidade());
        if (dadosAtualizados.getDefesa() != null) personagemEntity.setDefesa(dadosAtualizados.getDefesa());
        if (dadosAtualizados.getPontos_experiencia() != null) personagemEntity.setPontos_experiencia(dadosAtualizados.getPontos_experiencia());

        // --- 3. Lógica Condicional para Atributos ---
        if (dadosAtualizados.getAtributos() != null && !dadosAtualizados.getAtributos().isEmpty()) {
            if (nexAumentou) {
                // SE NEX AUMENTOU: Mescla os atributos enviados
                personagemEntity.getAtributos().putAll(dadosAtualizados.getAtributos());
                System.out.println("LOG: Atributos atualizados pois o NEX aumentou.");
            } else {
                // SE NEX NÃO AUMENTOU: Ignora a atualização dos atributos e apenas salva o resto
                System.out.println("LOG: Atributos ignorados pois o NEX não aumentou.");
            }
        }

        return repository.saveAndFlush(personagemEntity);
    }
}