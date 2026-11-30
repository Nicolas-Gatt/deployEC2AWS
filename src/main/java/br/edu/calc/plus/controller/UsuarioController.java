package br.edu.calc.plus.controller;

import br.edu.calc.plus.domain.dto.UserDto;
import br.edu.calc.plus.service.UsuarioService;
import javax.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/** Handles user registration pages and submissions. */
@Controller
@RequestMapping("/user")
public class UsuarioController {

  @Autowired UsuarioService userService;
  @Autowired private PasswordEncoder password;

  @GetMapping("")
  public String cadastro(@ModelAttribute("usuario") UserDto usuario, ModelMap model) {
    return "cadastro";
  }

  /**
   * Validates and saves a submitted user registration.
   *
   * @param usuario the submitted registration details
   * @param result validation results for the submitted details
   * @param attr redirect attributes for feedback
   * @param model the view model
   * @param authentication the current authentication
   * @return the registration view or the home-page redirect
   */
  @PostMapping("")
  public String saveUser(
      @Valid @ModelAttribute("usuario") UserDto usuario,
      BindingResult result,
      RedirectAttributes attr,
      ModelMap model,
      Authentication authentication) {

    if (result.hasErrors()) {
      return "cadastro";
    }

    usuario.setSenha(password.encode(usuario.getSenha()));

    userService.save(usuario);

    attr.addFlashAttribute("success", "cadastro criado com sucesso.");

    return "redirect:/home";
  }
}
