package br.edu.calc.plus.controller;

import br.edu.calc.plus.service.JogoService;
import br.edu.calc.plus.service.PartidaService;
import br.edu.calc.plus.service.UsuarioService;
import br.edu.calc.plus.util.LogadoUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

/** Handles the home page and login-related views. */
@Controller
public class HomeController {

  @Autowired LogadoUtil userLogado;

  @Autowired UsuarioService userService;
  @Autowired PartidaService partidaService;
  @Autowired JogoService jogoService;

  /**
   * Displays application statistics on the home page.
   *
   * @param authentication the current authentication
   * @param model the view model
   * @return the home view
   */
  @RequestMapping(
      path = {"/", "/home"},
      method = {RequestMethod.GET, RequestMethod.POST})
  public String home(Authentication authentication, ModelMap model) {

    model.addAttribute("numeroUsers", userService.getCountUsers());
    model.addAttribute("premiacaoUsers", partidaService.getPremioUsers());
    model.addAttribute("numeroErros", jogoService.getAllErros());
    model.addAttribute("numeroAcertos", jogoService.getAllAcertos());
    return "home";
  }

  @GetMapping("/login")
  public String login() {
    return "login";
  }

  /**
   * Displays the login page with an authentication error message.
   *
   * @param model the view model
   * @return the login view
   */
  @RequestMapping("/login-error")
  public String loginError(Model model) {
    model.addAttribute("msgError", "Login ou senha incorreta");
    return "login";
  }
}
