package br.edu.calc.plus.service;

import br.edu.calc.plus.domain.Usuario;
import br.edu.calc.plus.domain.dto.UserDto;
import br.edu.calc.plus.repo.UsuarioRepo;
import javax.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Handles persistence and aggregate queries for registered users. */
@Service
public class UsuarioService {

  @Autowired private UsuarioRepo usuarioRepo;

  public long getCountUsers() {

    return usuarioRepo.count();
  }

  /**
   * Saves the user details submitted during registration.
   *
   * @param usuario the validated registration details
   */
  @Transactional
  public void save(@Valid UserDto usuario) {

    Usuario user = usuario.convertUsuario();

    usuarioRepo.save(user);
  }
}
