
# Plano de Arquitetura do Sistema Imoclik

## 1. Visão Geral da Arquitetura

O sistema Imoclik será construído com uma arquitetura em camadas, seguindo o padrão Model-View-Controller (MVC) para o backend e uma abordagem de frontend separada para a interface do usuário. Essa separação permitirá maior flexibilidade, escalabilidade e manutenibilidade do sistema. A comunicação entre o frontend e o backend será realizada através de APIs RESTful, garantindo uma interação eficiente e padronizada.

### 1.1. Camadas da Arquitetura

A arquitetura proposta para o Imoclik será dividida nas seguintes camadas:

*   **Camada de Apresentação (Frontend):** Responsável pela interface do usuário e pela interação com o cliente. Será desenvolvida utilizando HTML, CSS e JavaScript, garantindo uma experiência de usuário rica e responsiva.
*   **Camada de Aplicação (Backend):** Contém a lógica de negócio principal do sistema. Será desenvolvida em Java, expondo APIs RESTful para o frontend e interagindo com a camada de dados.
*   **Camada de Dados:** Responsável pelo armazenamento e recuperação de informações. Utilizará um banco de dados relacional para gerenciar os dados estruturados do sistema.

### 1.2. Fluxo de Dados

O fluxo de dados no sistema Imoclik seguirá o seguinte padrão:

1.  O usuário interage com a **Camada de Apresentação** (frontend) através de um navegador web.
2.  A **Camada de Apresentação** envia requisições HTTP (GET, POST, PUT, DELETE) para as APIs RESTful expostas pela **Camada de Aplicação** (backend).
3.  A **Camada de Aplicação** processa a requisição, aplica a lógica de negócio necessária e interage com a **Camada de Dados** para armazenar ou recuperar informações.
4.  A **Camada de Dados** executa as operações no banco de dados e retorna os resultados para a **Camada de Aplicação**.
5.  A **Camada de Aplicação** formata a resposta (geralmente em JSON) e a envia de volta para a **Camada de Apresentação**.
6.  A **Camada de Apresentação** renderiza os dados recebidos e atualiza a interface do usuário.

Essa abordagem modular facilitará o desenvolvimento paralelo do frontend e do backend, além de permitir a evolução independente de cada camada.



## 2. Tecnologias e Frameworks

### 2.1. Backend (Java)

Para o desenvolvimento do backend em Java, será utilizado o **Spring Boot** [1] como principal framework. O Spring Boot é amplamente reconhecido por sua capacidade de simplificar o desenvolvimento de aplicações Java baseadas em Spring, minimizando a configuração boilerplate e acelerando o tempo de desenvolvimento. Ele oferece um ecossistema robusto para a criação de microsserviços e APIs RESTful, que são essenciais para a arquitetura proposta do Imoclik.

Dentro do ecossistema Spring, serão utilizadas as seguintes ferramentas e módulos:

*   **Spring Web:** Para a criação de APIs RESTful, facilitando o mapeamento de requisições HTTP para métodos Java e o tratamento de JSON.
*   **Spring Data JPA:** Para a persistência de dados, abstraindo a complexidade das operações de banco de dados e permitindo o uso de objetos Java para representar as entidades do banco de dados (ORM - Object-Relational Mapping).
*   **Spring Security:** Para a implementação de mecanismos de autenticação e autorização, garantindo a segurança das APIs e o acesso controlado aos recursos do sistema.
*   **Maven:** Como ferramenta de gerenciamento de dependências e construção de projetos, padronizando o processo de build e facilitando a integração contínua.

### 2.2. Frontend (HTML, CSS, JavaScript)

O frontend será desenvolvido utilizando as tecnologias web padrão:

*   **HTML5:** Para a estruturação do conteúdo das páginas.
*   **CSS3:** Para a estilização e design responsivo, garantindo que o sistema seja visualmente atraente e funcional em diferentes dispositivos (desktops, tablets, smartphones).
*   **JavaScript:** Para adicionar interatividade às páginas, realizar requisições assíncronas (AJAX) para o backend e manipular o DOM (Document Object Model). Embora o escopo inicial não mencione um framework JavaScript específico, a utilização de bibliotecas como **jQuery** [2] ou frameworks mais modernos como **React** [3] (mencionado no documento de escopo como opção para o frontend, embora o pedido inicial tenha sido HTML/CSS puro) pode ser considerada em fases futuras para otimizar o desenvolvimento e a manutenção da interface do usuário, caso a complexidade aumente.

### 2.3. Banco de Dados

Para o armazenamento dos dados, será utilizado o **PostgreSQL** [4] como sistema de gerenciamento de banco de dados relacional (SGBDR). O PostgreSQL é uma escolha robusta, de código aberto e altamente escalável, conhecida por sua confiabilidade, conformidade com padrões SQL e suporte a recursos avançados. Ele será ideal para gerenciar informações estruturadas como dados de usuários, imóveis, contratos e transações.

### Referências

[1] Spring Boot: [https://spring.io/projects/spring-boot](https://spring.io/projects/spring-boot)
[2] jQuery: [https://jquery.com/](https://jquery.com/)
[3] React: [https://react.dev/](https://react.dev/)
[4] PostgreSQL: [https://www.postgresql.org/](https://www.postgresql.org/)




## 3. Estrutura do Banco de Dados

A estrutura do banco de dados para o Imoclik será projetada para suportar as funcionalidades de aluguel e venda de imóveis, gerenciamento de usuários, anúncios, contratos e pagamentos. Serão criadas tabelas para representar as principais entidades do sistema, com relacionamentos bem definidos para garantir a integridade e a eficiência na recuperação dos dados.

### 3.1. Diagrama de Entidade-Relacionamento (DER) Simplificado

Abaixo, um DER simplificado que ilustra as principais entidades e seus relacionamentos:

```mermaid
erDiagram
    USUARIOS ||--o{ IMOVEIS : possui
    USUARIOS ||--o{ CONTRATOS : participa
    IMOVEIS ||--o{ ANUNCIOS : possui
    IMOVEIS ||--o{ FOTOS : possui
    CONTRATOS ||--o{ PAGAMENTOS : gera

    USUARIOS {
        VARCHAR id PK
        VARCHAR nome
        VARCHAR email
        VARCHAR senha
        VARCHAR tipo_usuario (proprietario, locatario, comprador, vendedor)
        VARCHAR documento
        VARCHAR telefone
        TEXT reputacao
    }

    IMOVEIS {
        VARCHAR id PK
        VARCHAR proprietario_id FK
        VARCHAR titulo
        TEXT descricao
        VARCHAR tipo_imovel (casa, apartamento, terreno, comercial)
        VARCHAR endereco
        VARCHAR cidade
        VARCHAR estado
        VARCHAR cep
        DECIMAL area_m2
        INTEGER num_quartos
        INTEGER num_banheiros
        BOOLEAN aceita_pets
        BOOLEAN mobiliado
        DECIMAL preco_venda
        DECIMAL preco_aluguel
        VARCHAR status (disponivel, alugado, vendido)
        TIMESTAMP data_cadastro
    }

    ANUNCIOS {
        VARCHAR id PK
        VARCHAR imovel_id FK
        VARCHAR titulo_anuncio
        TEXT descricao_anuncio
        TIMESTAMP data_publicacao
        TIMESTAMP data_expiracao
        VARCHAR status_anuncio (ativo, inativo, pausado)
    }

    FOTOS {
        VARCHAR id PK
        VARCHAR imovel_id FK
        VARCHAR url_foto
        TEXT descricao_foto
    }

    CONTRATOS {
        VARCHAR id PK
        VARCHAR locador_id FK
        VARCHAR locatario_id FK
        VARCHAR imovel_id FK
        VARCHAR tipo_contrato (aluguel, venda)
        TIMESTAMP data_inicio
        TIMESTAMP data_fim
        DECIMAL valor_total
        TEXT clausulas
        VARCHAR status_contrato (ativo, encerrado, pendente)
        TIMESTAMP data_assinatura
    }

    PAGAMENTOS {
        VARCHAR id PK
        VARCHAR contrato_id FK
        DECIMAL valor
        TIMESTAMP data_vencimento
        TIMESTAMP data_pagamento
        VARCHAR status_pagamento (pendente, pago, atrasado)
        VARCHAR metodo_pagamento
    }
```

### 3.2. Considerações sobre o Modelo de Dados

*   **Normalização:** O modelo de dados buscará a normalização para evitar redundância e garantir a integridade dos dados. No entanto, em alguns casos, desnormalizações pontuais podem ser consideradas para otimização de performance em consultas frequentes.
*   **Tipos de Dados:** Serão utilizados tipos de dados apropriados para cada coluna (e.g., `VARCHAR` para textos, `DECIMAL` para valores monetários, `INTEGER` para números inteiros, `BOOLEAN` para flags, `TIMESTAMP` para datas e horas).
*   **Chaves Primárias e Estrangeiras:** Todas as tabelas terão chaves primárias (`PK`) e os relacionamentos entre as tabelas serão estabelecidos através de chaves estrangeiras (`FK`), garantindo a integridade referencial.
*   **Índices:** Índices serão criados em colunas frequentemente utilizadas em cláusulas `WHERE`, `JOIN` e `ORDER BY` para otimizar o desempenho das consultas.
*   **Segurança:** A segurança dos dados será uma prioridade, com a implementação de políticas de acesso, criptografia de informações sensíveis (como senhas) e backups regulares.

Este plano de arquitetura fornece uma base sólida para o desenvolvimento do sistema Imoclik, garantindo que ele seja escalável, seguro e atenda aos requisitos funcionais e não funcionais definidos.

