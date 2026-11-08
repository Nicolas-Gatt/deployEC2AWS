# Plano e Documentação de Testes — CalculadoraWeb (CalculatorPlus)

**Projeto:** CalculadoraWeb (CalculatorPlus)
**Data de entrega:** 06/11/2026
**Etiqueta de entrega:** `02-Planejamento`
**Versão dos requisitos:** v1.0 (Retirando apenas as ambiguidade mapeadas na Etapa 01)
**Versão testada:** `main`

---

## 1. Plano de Testes

### 1.1 Objetivo
Definir estratégia, escopo e cenários para testar o CalculadoraWeb. O foco é validar as regras matemáticas e operacionais do sistema, tratar as ambiguidades levantadas na inspeção e manter cada teste ligado ao seu requisito.

### 1.2 Escopo
*   **O que será testado:** cadastro e autenticação, bloqueio por tentativas falhas, competição diária de 10 jogos, cálculo de bônus por tempo/operação, histórico de participações, ranking geral com desempate por menor tempo (RF16) e relatório de desempenho.
*   **O que fica de fora (adiado):**
    *   *Recuperação de senha por e-mail (RF05/RNF05):* a implementação do fluxo automatizado de envio por e-mail foi postergada para a próxima etapa por pendência na infraestrutura de serviços de e-mail e telas de redefinição no ambiente local.
    *   *Queda de conexão durante a prova (RN03):* a retomada da prova não possui regras e fluxos de interface definidos no protótipo atual (salvamento de estado), conflitando temporariamente com a trava de 24 horas (RF08).

### 1.3 Ambiente de Testes
*   **Endereço:** `http://localhost:8080` (local)
*   **Navegador:** Google Chrome (versão mais recente)
*   **Banco de dados:** em memória (ex.: H2), com *Fixtures* (DBUnit) para isolar os dados
*   **Automação:** Java. JUnit nos testes unitários, DBUnit e Mockito nos de integração (isolamento de dependências) e Selenium WebDriver com Page Object nos funcionais.

### 1.4 Critérios
*   **Entrada:** ambiente configurado, código da `main` compilando e banco iniciando pelo script padrão.
*   **Saída:** todos os casos P1 executados, com log e evidências (capturas de tela e logs de falha) e defeitos registrados nas Issues.
*   **Aprovação:** os fluxos essenciais (competição, cálculo e bloqueio) passam, ou os defeitos encontrados estão registrados e isolados e o sistema continua compilando.
*   **Suspensão:** exceção não tratada que impeça a aplicação de subir, ou falha geral de comunicação com o banco.
*   **Retomada:** achar a causa, corrigir a configuração, limpar o ambiente e reiniciar o servidor local.

### 1.5 Estratégia
*   **Testes manuais:** exploratórios, focados nos fluxos visuais, na navegação e na interface.
*   **Testes automatizados:** rodam com `mvn test`, no padrão *Arrange, Act, Assert*. Usamos testes parametrizados para valores-limite, mock e DBUnit para isolar o banco no teste de bloqueio e Selenium WebDriver com esperas explícitas (evita testes instáveis) na jornada completa pela interface.

### 1.6 Recursos, Responsáveis e Cronograma (até 13/11)
*   **Equipe:** Nicolas e Renata. A divisão é equilibrada, mas os dois conhecem o documento inteiro para a apresentação.
*   **Capacidade:** 8 casos manuais (CT-M) e 4 automatizados (CT-A) no prazo, cobrindo 100% dos cenários P1.
*   **Cronograma:**
    *   **06/11:** entrega do Plano (Etapa 2).
    *   **07/11 a 09/11:** escrita dos testes automatizados.
    *   **10/11 a 11/11:** execução dos testes manuais e coleta de evidências.
    *   **12/11 a 13/11:** revisão final e registro dos defeitos.

---

## 2. Catálogo de Cenários de Teste (SC-xx)

| ID | Requisito | Risco | Valor | Esforço | Decisão | Justificativa |
| :--- | :--- | :---: | :---: | :---: | :--- | :--- |
| **SC-01** | RF02 | Alto | P1 | Médio | Selecionado | O cadastro é o primeiro fluxo do sistema. |
| **SC-02** | RF04/RNF05 | Alto | P1 | Médio | Selecionado | Segurança: bloqueio após 5 falhas de login. |
| **SC-03** | RF08/RF11 | Alto | P1 | Alto | Selecionado | Competição de 10 jogos e trava de 24h. |
| **SC-04** | RF09 | Médio | P1 | Baixo | Selecionado | A geração aleatória torna a prova imprevisível. |
| **SC-05** | RF10/RF12 | Médio | P2 | Baixo | Selecionado | Divisões arredondadas para inteiro e feedback imediato das respostas. |
| **SC-06** | RF13/RF14 | Alto | P1 | Alto | Selecionado | Bônus por tempo e operação (regra crítica). |
| **SC-07** | RF15 | Alto | P1 | Médio | Selecionado | Resultado gravado no histórico ao fim do jogo. |
| **SC-08** | RF16 | Alto | P1 | Médio | Selecionado | Ranking ordenado por pontuação e desempate por menor tempo. |
| **SC-09** | RF18 | Médio | P2 | Médio | Selecionado | Relatório de evolução dos alunos para o professor. |
| **SC-10** | RF03/RN05 | Baixo | P3 | Baixo | Selecionado | Validação de força de senha no cadastro. |
| **SC-11** | RF05/RNF05 | Alto | P1 | Baixo | Adiado | Aguardando infraestrutura de serviços de envio de e-mail e tela de redefinição. |
| **SC-12** | RN03 | Médio | P2 | Médio | Adiado | Sem especificação de interface para manutenção de estado e retomada da prova. |

---

## 3. Casos de Teste

### 3.1 Casos de Teste Manuais (CT-M-xx)

**CT-M-01: Cadastro de estudante com dados válidos**
*   **Requisito:** RF02 (SC-01)
*   **Prioridade:** P1 | **Ambiente:** Chrome / Local
*   **Pré-condições:** o e-mail `aluno1@escola.com` não existe no banco.
*   **Dados de teste:** Nome: "João", E-mail: `aluno1@escola.com`, Senha: `Senha123`, Escola: "Escola Base".
*   **Passos:**
    1. Abrir a tela de cadastro.
    2. Preencher os campos com os dados de teste.
    3. Clicar em "Cadastrar".
*   **Resultado esperado:** o usuário é gravado no banco, aparece a mensagem de sucesso e o sistema redireciona para a tela de login.

**CT-M-02: Execução de competição diária completa**
*   **Requisito:** RF08/RF11 (SC-03)
*   **Prioridade:** P1 | **Ambiente:** Chrome / Local
*   **Pré-condições:** usuário autenticado, sem competição nas últimas 24 horas.
*   **Dados de teste:** respostas numéricas quaisquer.
*   **Passos:**
    1. Abrir o painel principal.
    2. Clicar em "Iniciar Competição".
    3. Responder as 10 questões em sequência.
    4. Clicar em "Finalizar" na última.
*   **Resultado esperado:** o sistema mostra a tela de resultado com total de acertos, total de erros, pontuação base e bônus recebido.

**CT-M-03: Geração aleatória e quantidade de jogos**
*   **Requisito:** RF09 (SC-04)
*   **Prioridade:** P1 | **Ambiente:** Chrome / Local
*   **Pré-condições:** usuário autenticado iniciando uma nova competição.
*   **Dados de teste:** N/A.
*   **Passos:**
    1. Iniciar uma nova competição.
    2. Passar pelas 10 questões conferindo a estrutura de cada uma.
*   **Resultado esperado:** aparecem exatamente 10 equações. Cada uma tem dois operandos entre 1 e 100 e um dos operadores +, -, * ou /, sem telas em branco.

**CT-M-04: Exibição imediata da correção de cada questão**
*   **Requisito:** RF12
*   **Prioridade:** P2 | **Ambiente:** Chrome / Local
*   **Pré-condições:** competição ativa, em uma questão (ex.: 2 + 2).
*   **Dados de teste:** "4" (correta) e "5" (incorreta).
*   **Passos:**
    1. Responder "4" e enviar.
    2. Na questão seguinte, responder "5" e enviar.
*   **Resultado esperado:** logo após o primeiro envio aparece ícone verde ou a mensagem "Correto"; após o segundo, ícone vermelho ou "Incorreto". Os dois feedbacks aparecem antes do fim da prova.

**CT-M-05: Gravação no histórico de participações**
*   **Requisito:** RF15 (SC-07)
*   **Prioridade:** P1 | **Ambiente:** Chrome / Local
*   **Pré-condições:** o estudante terminou uma competição com pontuação válida na sessão atual.
*   **Dados de teste:** N/A.
*   **Passos:**
    1. Abrir a aba "Meu Histórico".
*   **Resultado esperado:** uma tabela lista a participação recente com data do dia, horário de término, acertos, erros, pontuação e bônus de tempo.

**CT-M-06: Ordenação do ranking e critério de desempate**
*   **Requisito:** RF16 (SC-08)
*   **Prioridade:** P1 | **Ambiente:** Chrome / Local
*   **Pré-condições:** banco com três usuários: A (150 pontos em 5min), B (200 pontos) e C (150 pontos em 3min).
*   **Dados de teste:** N/A.
*   **Passos:**
    1. Abrir a tela de Ranking.
*   **Resultado esperado:** a tabela mostra B na primeira linha (200 pts), C na segunda linha (150 pts - menor tempo) e A na terceira linha (150 pts - maior tempo), aplicando o critério de desempate por menor tempo total.

**CT-M-07: Emissão do relatório do professor**
*   **Requisito:** RF18 (SC-09)
*   **Prioridade:** P2 | **Ambiente:** Chrome / Local
*   **Pré-condições:** usuário autenticado como Professor; a base tem alunos com histórico de jogos.
*   **Dados de teste:** um aluno escolhido na lista.
*   **Passos:**
    1. Abrir a tela "Relatórios".
    2. Selecionar um aluno.
    3. Clicar em "Gerar Relatório".
*   **Resultado esperado:** o sistema mostra em tela, ou baixa em arquivo, a evolução das notas e o tempo médio de resolução do aluno.

**CT-M-08: Validação do tamanho mínimo da senha**
*   **Requisito:** RF03 (SC-10)
*   **Prioridade:** P3 | **Ambiente:** Chrome / Local
*   **Pré-condições:** N/A.
*   **Dados de teste:** senha `12345` (5 caracteres).
*   **Passos:**
    1. Preencher o cadastro com `12345` no campo de senha.
    2. Tentar enviar o formulário.
*   **Resultado esperado:** o sistema bloqueia o envio, não cria o usuário e avisa que a senha precisa ter no mínimo 6 caracteres.

---

### 3.2 Casos de Teste Automatizados (CT-A-xx)

**CT-A-01: Cálculo da fórmula de bônus (nível: unitário)**
*   **Requisito:** RF13/RF14 (SC-06)
*   **Prioridade:** P1 | **Comando:** `mvn test`
*   **Pré-condições:** classe de cálculo instanciada isoladamente.
*   **Dados de teste:** resposta com tempo de resolução de 8 segundos e operação de multiplicação.
*   **Passos:**
    1. Montar o objeto (*Arrange*) e chamar o método de cálculo de bônus (*Act*).
*   **Resultado esperado:** o *Assert* confirma que o método retorna a pontuação base multiplicada pelo índice definido no requisito.

**CT-A-02: Arredondamento de divisão (nível: unitário)**
*   **Requisito:** RF10 (SC-05)
*   **Prioridade:** P2 | **Comando:** `mvn test`
*   **Pré-condições:** avaliador de operações instanciado.
*   **Dados de teste:** equação 7 / 2; resposta do estudante: 3.
*   **Passos:**
    1. Passar a operação e a resposta inteira para o avaliador.
*   **Resultado esperado:** o avaliador considera "3" correta, confirmando o arredondamento das casas decimais.

**CT-A-03: Bloqueio após 5 falhas de login (nível: integração)**
*   **Requisito:** RF04 (SC-02)
*   **Prioridade:** P1 | **Comando:** `mvn test`
*   **Pré-condições:** *Fixture* com um usuário que já tem 4 tentativas falhas registradas no banco.
*   **Dados de teste:** credenciais incorretas na requisição à rota de login.
*   **Passos:**
    1. Enviar a 5ª requisição com senha incorreta.
    2. Conferir no banco o estado da conta.
    3. Enviar a 6ª requisição com a senha correta.
*   **Resultado esperado:** a 5ª falha atualiza o campo de bloqueio no banco. A 6ª tentativa retorna falha de autorização (ex.: HTTP 403), mesmo com a senha correta.

**CT-A-04: Bloqueio de 24 horas na competição (nível: funcional)**
*   **Requisito:** RF08 (SC-03)
*   **Prioridade:** P1 | **Comando:** `mvn test`
*   **Pré-condições:** massa de dados com um usuário cuja última competição terminou há 2 horas.
*   **Dados de teste:** navegação via Page Object.
*   **Passos:**
    1. O Selenium WebDriver acessa o sistema.
    2. O script espera o painel carregar com esperas explícitas.
    3. O script tenta localizar e clicar no botão "Iniciar Competição".
*   **Resultado esperado:** o botão não aceita o clique, ou a rota é bloqueada com um aviso de que é preciso esperar 24 horas. Se o teste falhar, ele captura a tela como evidência.
