<p align="center">
  Language:
  <a href="README.md">English</a> |
  <a href="README.pt.md">Português</a>
</p>

# Conversion API
O **Conversion API** é uma API de conversão com tratamento de exceções, validação de entradas e documentação interativa.

## Tecnologias
- Java 21
- Spring Boot 3.5.10
- Springdoc-openapi 2.8.15 (Swagger UI / OpenAPI 3)
- Maven Wrapper

## Estrutura do projeto
```
📁 conversion-api/
├── 📁 src/
│   ├── 📁 main/
│   │   ├── 📁 java/
│   │   │   └── 📁 com.wxrley.conversionapi/
│   │   │       ├── 📁 controller/
│   │   │       │   └── ConversionController.java
│   │   │       │
│   │   │       ├── 📁 dto/
│   │   │       │   ├── ConversionDTO.java
│   │   │       │   └── ErrorDTO.java
│   │   │       │
│   │   │       ├── 📁 exception/
│   │   │       │   ├── ConversionRateNotFoundException.java
│   │   │       │   ├── GlobalExceptionHandler.java
│   │   │       │   ├── NegativeAmountNotAllowedException.java
│   │   │       │   └── UnsupportedUnitException.java
│   │   │       │
│   │   │       ├── 📁 service/
│   │   │       │   ├── CurrencyConversionService.java
│   │   │       │   └── UnitConversionService.java
│   │   │       │
│   │   │       ├── 📁 validator/
│   │   │       │   └── ConversionValidator.java
│   │   │       │
│   │   │       └── ConversionApiApplication.java
│   │   │
│   │   └── 📁 resources/
│   │       └── application.properties
│   │
│   └── 📁 test/
│       └── 📁 java/
│           └── 📁 com.wxrley.conversionapi/
│               └── ConversionApiApplicationTests.java
│
├── pom.xml
├── README.md
└── README.pt.md
```

## Instalação
**1.** Verifique se o **Java** está instalado em sua máquina:
> Para confirmar, execute no terminal:
> ```bash
> java -version
> ```
> Caso não esteja instalado, baixe o [Java](https://www.oracle.com/java/technologies/downloads).

> [!NOTE]
> **Maven não é necessário:** o projeto traz o **Maven Wrapper**. \
> Use sempre `./mvnw` no **Linux Ubuntu/macOS** ou `.\mvnw.cmd` no **Windows** — ele baixa e usa a versão correta do Maven automaticamente.

**2.** Baixe ou clone o repositório:
> ```bash
> git clone https://github.com/wxrley/conversion-api.git
> ```

## Execução
### Via Terminal (Maven)
**1.** Navegue até a raiz do projeto e execute o comando para iniciar a aplicação:
> ```bash
> ./mvnw spring-boot:run
> ```
**2.** O console exibe o log do Spring indicando que o servidor subiu.

### Como testar
> [!TIP]
> O projeto utiliza o **Swagger (OpenAPI)** para visualizar e executar todos os endpoints diretamente pelo navegador.

**1.** Certifique-se de que a aplicação está rodando. \
**2.** Acesse a documentação: http://localhost:8080/swagger-ui/index.html
