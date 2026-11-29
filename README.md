# Urna Cidadã

Simulador educativo de urna eletrônica desenvolvido em Java, como projeto de extensão da disciplina de **Programação Orientada a Objetos** (Análise e Desenvolvimento de Sistemas, semestre 2026.2).

O projeto tem dois objetivos: aplicar os conceitos de POO em um sistema real e levar a simulação de votação a estudantes do Ensino Médio, junto com uma conversa sobre desinformação eleitoral, fake news e conteúdos gerados por inteligência artificial (deepfakes).

> **Aviso:** todos os candidatos e partidos são **fictícios**. A simulação é apartidária e não tem validade eleitoral.

## Equipe

- Alan Lins
- Eduardo Santana
- José Ricardo Morais
- Vinicius Matos

## O que o simulador faz

- Votação em **dois cargos**, em sequência: Vereador (proporcional, número de 5 dígitos) e Prefeito (majoritário, número de 2 dígitos).
- Teclado numérico na tela (e também pelo teclado do computador: números, Enter para confirmar e Backspace para corrigir).
- Mostra o nome e o partido do candidato ao digitar o número.
- Voto em **branco** (só sem número digitado), **nulo** (número inexistente) e botão **corrige**.
- Tela de fim e **apuração** dos votos por cargo.
- Dados no **Cloud Firestore (Firebase)**: os candidatos são lidos do banco e cada voto é gravado nele, sem nenhuma informação do eleitor (sigilo do voto).
- Se o Firebase não estiver disponível (sem internet ou sem a chave), o simulador abre mesmo assim, usando a memória.

## Tecnologias

- Java (JDK 17 ou superior)
- Java Swing (interface gráfica)
- Maven
- Firebase Admin SDK e Cloud Firestore

## Como executar

1. Instale o **JDK 17 ou superior** (por exemplo, o Temurin) e o **Visual Studio Code** com a extensão *Extension Pack for Java*.
2. Clone o repositório e abra a pasta no VS Code:
   ```
   git clone https://github.com/garcesdev/Urna-cidada.git
   ```
3. Espere o Maven baixar as dependências (indicado na barra inferior do VS Code).
4. Para usar o Firebase, coloque o arquivo de chave **`serviceAccountKey.json`** na pasta raiz do projeto, ao lado do `pom.xml`. Esse arquivo **não** está no repositório, por segurança, e deve ser pedido à equipe. Sem ele, o simulador funciona em memória.
5. Abra `src/main/java/visao/Main.java` e clique em **Run**.

No Terminal, a mensagem `Conectado ao Firebase.` indica que o banco está em uso; `Sem Firebase (...)` indica que o simulador está usando a memória.

## Estrutura do projeto

```
src/main/java/
├── modelo/         Cargo, Partido, Candidato (e subclasses), Voto (e subclasses)
├── controlador/    Urna, ControladorVotacao, Apuracao, ResultadoApuracao, EstadoUrna
├── repositorio/    Interfaces dos repositórios, versões em memória e versões Firebase
└── visao/          TelaUrna (Swing) e Main
docs/               Diagrama de classes e diagrama de casos de uso
```

O diagrama de classes está em [`docs/diagrama-de-classes.md`](docs/diagrama-de-classes.md).

## Conceitos de POO aplicados

| Conceito | Onde aparece |
|---|---|
| **Abstração** | Classes abstratas `Candidato` e `Voto`; interfaces `RepositorioVotos` e `RepositorioCandidatos` |
| **Herança** | `CandidatoProporcional` e `CandidatoMajoritario` herdam de `Candidato`; `VotoCandidato`, `VotoBranco` e `VotoNulo` herdam de `Voto` |
| **Polimorfismo** | O sistema trata qualquer `Voto` e qualquer repositório pela mesma interface, seja em memória ou no Firebase |
| **Encapsulamento** | Atributos privados com acesso por métodos (getters) em todas as classes do modelo |

## Modelo de dados no Firestore

**Coleção `candidatos`**, com ID no formato `CARGO_numero` (ex.: `VEREADOR_01021`, `PREFEITO_31`):

| Campo | Tipo | Exemplo |
|---|---|---|
| `nome` | string | Maria Eduarda Macedo |
| `numero` | string | 31 |
| `cargo` | string | PREFEITO |
| `tipo` | string | MAJORITARIO |
| `foto` | string | mariaeduarda.png |
| `partido` | map | `nome`, `numero` (number) e `sigla` |

**Coleção `votos`**, um documento por voto, criado automaticamente:

| Campo | Tipo | Exemplo |
|---|---|---|
| `cargo` | string | VEREADOR |
| `tipo` | string | CANDIDATO, BRANCO ou NULO |
| `candidatoNumero` | string | 01021 (só quando o voto é em candidato) |
| `timestamp` | timestamp | data e hora do voto |

O documento do voto **não guarda nenhuma identificação do eleitor**.

## Segurança

A chave do Firebase (`serviceAccountKey.json`) dá acesso total ao banco e **nunca deve ser enviada ao GitHub**. Ela está listada no `.gitignore`. Se a chave for exposta por engano, apague-a no Google Cloud (IAM e admin > Contas de serviço > Chaves) e gere outra.

## Objetivos de Desenvolvimento Sustentável

O projeto se relaciona principalmente com o **ODS 16** (Paz, Justiça e Instituições Eficazes) e, secundariamente, com o **ODS 4** (Educação de Qualidade).
