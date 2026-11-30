package br.edu.calc.plus.repo;

import br.edu.calc.plus.domain.Usuario;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

/** Provides persistence queries for registered users. */
public interface UsuarioRepo extends JpaRepository<Usuario, Integer> {

  public Optional<Usuario> findByNome(String nome);

  public Optional<Usuario> findByLogin(String login);
}
