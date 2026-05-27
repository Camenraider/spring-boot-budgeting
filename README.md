# Spring AI - Transcrição de Áudio via REST API

Este projeto demonstra como utilizar o **Spring AI** para realizar a transcrição de arquivos de áudio (Speech-to-Text) utilizando inteligência artificial. A aplicação expõe um endpoint REST para receber o arquivo de áudio, processa a transcrição e armazena o resultado em um banco de dados relacional.

## 🚀 Tecnologias Utilizadas

*   **Java 21**
*   **Spring Boot 4.x**
*   **Spring AI** (Integração com modelos de IA como OpenAI Whisper)
*   **Spring Data JPA** (Persistência de dados)
*   **Banco de Dados** (MySQL)
*   **Gradle** (Gerenciador de dependências)

## 🛠️ Pré-requisitos

Antes de iniciar, você precisará configurar a chave de API do provedor de IA escolhido. Se estiver utilizando a OpenAI (Whisper), adicione a chave nas suas variáveis de ambiente:

```bash
export OPENAI_API_KEY="sua-chave-api-aqui"
```

## ⚙️ Configuração (`application.properties`)

Configure a integração do Spring AI e a conexão com o banco de dados no arquivo `src/main/resources/application.properties`:

```properties
# Configuração do Spring AI (Exemplo com OpenAI)
spring.ai.openai.api-key=\${OPENAI_API_KEY}

# Configuração do Banco de Dados (Exemplo H2 em memória)
spring.datasource.url=jdbc:h2:mem:transcricaodb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.hibernate.ddl-auto=update
```

## 🛣️ Endpoints da API

### Transcrever Áudio

Envia um arquivo de áudio para ser transcrito e salvo no banco de dados.

*   **URL:** `/api/transcricoes/upload`
*   **Método:** `POST`
*   **Content-Type:** `multipart/form-data`

#### Parâmetros da Requisição (Form Data)


| Campo  | Tipo   | Descrição |
| :--- | :--- | :--- |
| `file` | `file` | Arquivo de áudio (ex: `.mp3`) |

#### Exemplo de Resposta (`201 Created`)

```json
{
  "id": 1,
  "nomeArquivo": "reuniao_projeto.mp3",
  "textoTranscrito": "Olá a todos, bem-vindos à nossa reunião de alinhamento semanal...",
}
```

## 💻 Como Executar o Projeto

1. Clone o repositório:
   ```bash
   git clone https://github***
   ```
2. Acesse a pasta do projeto:
   ```bash
   cd nome-do-repositorio
   ```
3. Execute a aplicação utilizando o Maven:
   ```bash
   ./gradlew bootRun

   ```

## 🧬 Estrutura Principal do Código (Exemplo)

O fluxo principal utiliza o `AudioTranscriptionModel` do Spring AI para processar o arquivo recebido no `MultipartFile`:

```java
@RestController
@RequestMapping("/api/transcricoes")
public class TranscricaoController {

    @Autowired
    private AudioTranscriptionModel transcriptionModel;

    @Autowired
    private TranscricaoRepository repository;

    @PostMapping("/upload")
    public ResponseEntity<Transcricao> transcrever(@RequestParam("file") MultipartFile file) {
        // 1. Envia o áudio para a API do Spring AI
        var options = OpenAiAudioTranscriptionOptions.builder()
                .withResponseFormat(OpenAiAudioApi.TranscriptResponseFormat.TEXT)
                .build();
        
        var response = transcriptionModel.call(new AudioTranscriptionPrompt(file.getResource(), options));
        String textoResultado = response.getResult().getOutput();

        // 2. Salva a entidade no Banco de Dados
        Transcricao transcricao = new Transcricao(file.getOriginalFilename(), textoResultado);
        repository.save(transcricao);

        return ResponseEntity.status(HttpStatus.CREATED).body(transcricao);
    }
}
```

## 📝 Links Úteis

*   [Documentação Oficial do Spring AI](https://spring.io)
*   [Referência da API OpenAI Whisper](https://openai.com)
