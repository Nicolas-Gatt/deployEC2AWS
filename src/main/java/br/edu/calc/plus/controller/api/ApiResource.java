package br.edu.calc.plus.controller.api;

import br.edu.calc.plus.service.JogoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** Exposes application data through REST endpoints. */
@RestController
@RequestMapping("/api")
public class ApiResource {

  @Autowired JogoService jogoService;

  /**
   * Returns correct and incorrect answer counts for the last ten days.
   *
   * @return the daily error and correct-answer series
   */
  @GetMapping("/data")
  public ResponseEntity<long[][]> getDataGraph() {

    long[][] vetor = new long[2][10];

    vetor[1] = jogoService.getAcertosUltimos10Dias();
    vetor[0] = jogoService.getErrosUltimos10Dias();

    return ResponseEntity.ok(vetor);
  }
}
