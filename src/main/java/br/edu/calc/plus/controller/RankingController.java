package br.edu.calc.plus.controller;



import br.edu.calc.plus.service.PartidaService;
import br.edu.calc.plus.util.LogadoUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/** Displays competition ranking information. */
@Controller
@RequestMapping("/ranking")
public class RankingController {

  @Autowired PartidaService partidaService;

  @Autowired LogadoUtil logado;

  /**
   * Displays the competition ranking.
   *
   * @param model the view model
   * @param authentication the authenticated user
   * @return the ranking view
   */
  @GetMapping("")
  public String ranking(ModelMap model, Authentication authentication) {

    model.addAttribute("lista", partidaService.getRanking());

    return "ranking";
  }
}
