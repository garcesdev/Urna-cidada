# Diagrama de classes: Urna Cidadã

Diagrama atualizado conforme o código do repositório (pacotes `modelo`, `controlador`, `repositorio` e `visao`).

```mermaid
classDiagram
direction LR

    class Cargo {
        <<enumeration>>
        VEREADOR
        PREFEITO
        -String descricao
        -int digitos
        +getDescricao() String
        +getDigitos() int
    }

    class EstadoUrna {
        <<enumeration>>
        PARADA
        VOTANDO
        FINALIZADA
    }

    class Partido {
        -int numero
        -String nome
        -String sigla
        +getNumero() int
        +getNome() String
        +getSigla() String
    }

    class Candidato {
        <<abstract>>
        -String nome
        -String numero
        -Partido partido
        -String foto
        +validarNumero() boolean
        +getCargo() Cargo*
        +getTipo() String*
    }

    class CandidatoProporcional {
        +getCargo() Cargo
        +getTipo() String
    }

    class CandidatoMajoritario {
        +getCargo() Cargo
        +getTipo() String
    }

    class Voto {
        <<abstract>>
        -Cargo cargo
        -LocalDateTime timestamp
        +getCargo() Cargo
        +getTimestamp() LocalDateTime
        +getTipo() String*
    }

    class VotoCandidato {
        -Candidato candidato
        +obterCandidato() Candidato
        +getTipo() String
    }

    class VotoBranco {
        +getTipo() String
    }

    class VotoNulo {
        +getTipo() String
    }

    class Urna {
        -EstadoUrna estado
        -int indiceCargo
        -List~Cargo~ sequenciaCargos
        -RepositorioVotos repositorioVotos
        +iniciarSessao() void
        +finalizarSessao() void
        +registrarVoto(voto: Voto) void
        +obterCargoAtual() Cargo
        +proximoCargo() void
        +obterEstado() EstadoUrna
    }

    class ControladorVotacao {
        -Urna urna
        -RepositorioCandidatos repositorioCandidatos
        -String numeroDigitado
        -Candidato candidatoSelecionado
        -boolean brancoSelecionado
        +digitarNumero(digito: String) void
        +corrigirNumero() void
        +buscarCandidato() Candidato
        +votarEmBranco() void
        +confirmarVoto() boolean
        +reiniciar() void
    }

    class Apuracao {
        -RepositorioVotos repositorioVotos
        +obterContagem(cargo: Cargo) Map
        +obterVotosEmBranco(cargo: Cargo) int
        +obterVotosNulos(cargo: Cargo) int
        +obterResultado(cargo: Cargo) ResultadoApuracao
    }

    class ResultadoApuracao {
        -Cargo cargo
        -Map votos
        -int votosEmBranco
        -int votosNulos
        -int totalVotos
    }

    class RepositorioVotos {
        <<interface>>
        +salvar(voto: Voto) void
        +obterTodos() List
        +obterPorCargo(cargo: Cargo) List
        +limpar() void
    }

    class RepositorioCandidatos {
        <<interface>>
        +buscarPorNumero(numero: String, cargo: Cargo) Candidato
        +obterTodos(cargo: Cargo) List
    }

    class MemoriaRepositorio
    class MemoriaRepositorioCandidatos
    class FirebaseRepositorio
    class FirebaseRepositorioCandidatos

    class FirebaseConfig {
        -Firestore db$
        +getFirestore() Firestore$
    }

    class TelaUrna {
        -JLabel lblCargo
        -JLabel lblNumero
        -JLabel lblNome
        -JLabel lblPartido
        +atualizarTela() void
    }

    Candidato <|-- CandidatoProporcional
    Candidato <|-- CandidatoMajoritario
    Voto <|-- VotoCandidato
    Voto <|-- VotoBranco
    Voto <|-- VotoNulo
    RepositorioVotos <|.. MemoriaRepositorio
    RepositorioVotos <|.. FirebaseRepositorio
    RepositorioCandidatos <|.. MemoriaRepositorioCandidatos
    RepositorioCandidatos <|.. FirebaseRepositorioCandidatos

    Candidato --> Partido : pertence a
    Candidato ..> Cargo : concorre a
    Voto --> Cargo : pertence a
    VotoCandidato --> Candidato : registra
    Urna --> RepositorioVotos : utiliza
    Urna --> EstadoUrna : possui
    Urna --> Cargo : sequencia
    ControladorVotacao --> Urna : controla
    ControladorVotacao --> RepositorioCandidatos : consulta
    ControladorVotacao --> Candidato : seleciona
    Apuracao --> RepositorioVotos : consulta
    Apuracao --> ResultadoApuracao : gera
    FirebaseRepositorio --> FirebaseConfig : usa
    FirebaseRepositorioCandidatos --> FirebaseConfig : usa
    TelaUrna --> ControladorVotacao : aciona
    TelaUrna --> Urna : le o estado
    TelaUrna --> Apuracao : exibe
```
