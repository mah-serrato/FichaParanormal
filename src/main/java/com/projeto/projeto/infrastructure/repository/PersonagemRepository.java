package com.projeto.projeto.infrastructure.repository;

import com.projeto.projeto.infrastructure.entitys.Personagem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Repository;

import java.util.Optional;

// MUDANÇA 1: Nome da interface alterado de 'UsuarioRepository' para 'PersonagemRepository'
// MUDANÇA 2: Chave primária mantida como 'Integer' (se seu Personagem.java usa 'Integer')
@Repository
public interface PersonagemRepository extends JpaRepository<Personagem, Integer> {

    // MUDANÇA 3: Método de busca alterado de 'findByEmail' para 'findByNome'
    Optional<Personagem> findByNome(String nome);

    // MUDANÇA 4: Método de deleção alterado de 'deleteByEmail' para 'deleteByNome'
    // O @Transactional aqui é necessário apenas porque o Spring Data JPA pode precisar dele
    // para deleções diretas, mas o Service já lida com a transação na deleção por nome.
    @Transactional
    void deleteByNome(String nome);
}