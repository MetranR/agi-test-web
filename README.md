# Resumo
Repositório dedicado à elaboração de desafio técnico. Foi iniciado a partir do gitHub, contemplando o arquivo de exceção (ignore) e o arquivo guia (readme), neste estarão descritos os passos para configurar e executar o projeto, além da stack escolhida e a abordagem que será seguida.

# Configuração do projeto
...em construção:
    Versão java
    Navegador x Ambiente
    DriverConfig


# Estrutura de projeto
### Stack
Para elaboração do desafio, optei por:
- **Java** como liguagem para o desenvolvimento;
- **InteliJ** como a IDE;
- **Maven** para gerenciamento de dependëncias;
- **JUnit** como framework de test;
- **Selenium** para integração com o navegador.

*Conforme a proposta do desafio, não identifico a necessidade de integração com Banco de Dados e não serão explorados testes de API.*

### Padrão de projeto
Visando validações Web, optei pela aplicação de uma variação do **Page Object Model** (POM). As packages seguem a abstração do Selenium porém serão divididas de maneira granular, seguindo a estrutura de "pastas" abaixo:
- **pages**: apenas os mapeamentos dos elementos;
- **tasks**: as ações relacionadas aos elementos;
- **validations**: as validações que contemplam o objetivo dos testes;
- **tests**: agrupamento das "partes" necessárias para estruturar o teste (ações + validação);
- **utils**: código complementar aos testes - implementações que favoreçam  o re-uso e reaproveitamento de código.

*Essa flexão da estrutura do "POM" garante uma segregação de responsabilidade relacionada com cada package.*

### Conceitos Considerados:
- Clean Code: Boas práticas para elaboração de código;
- Git Flow: Prática para fluxo de código entre branchs e feature-branchs;
- Commit Semantico: Prática de aplicação de tags para facilitar a leitura de commits;
- Comentários mais extensos: mesmo divergindo das boas práticas, estarão sendo aplicados comentários para detalhar o formato de trabalho e decisões.
