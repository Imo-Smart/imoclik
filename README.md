# 🏠 Sistema Imoclik

> **Sistema único e poderoso para imobiliária** - Desenvolvido por CMS Business

Um sistema revolucionário que conecta proprietários e interessados diretamente, com contratos flexíveis e processos 100% digitais.

## 🚀 Características Principais

- **🤝 Negociação Direta** - Sem intermediários desnecessários
- **📋 Contratos Flexíveis** - Personalizáveis com assinatura digital
- **🔒 Segurança Total** - Verificação de identidade e sistema de reputação
- **💻 100% Digital** - Processos completamente digitais

## 🛠️ Tecnologias Utilizadas

### Backend
- **Java 11** com Spring Boot 2.7.18
- **Spring Security** para autenticação
- **JPA/Hibernate** para persistência
- **H2 Database** (desenvolvimento)
- **Maven** para gerenciamento de dependências

### Frontend
- **HTML5** semântico e acessível
- **CSS3** com Grid e Flexbox
- **JavaScript ES6+** vanilla
- **Font Awesome** para ícones
- **Google Fonts** (Inter)

## 📁 Estrutura do Projeto

```
imoclik/
├── imoclik-backend/          # Aplicação Spring Boot
│   ├── src/main/java/
│   │   └── com/cmsbusiness/imoclik/
│   │       ├── controller/   # Controllers REST
│   │       ├── model/        # Entidades JPA
│   │       ├── repository/   # Repositórios Spring Data
│   │       └── config/       # Configurações
│   └── pom.xml
├── imoclik-frontend/         # Interface web
│   ├── index.html           # Página principal
│   ├── styles.css           # Estilos CSS
│   └── script.js            # JavaScript
└── DOCUMENTACAO_IMOCLIK.md  # Documentação completa
```

## 🚀 Como Executar

### Pré-requisitos
- Java 11+
- Maven 3.6+
- Navegador moderno

### Backend
```bash
cd imoclik-backend
mvn clean install
mvn spring-boot:run
```
O backend estará disponível em `http://localhost:8080`

### Frontend
```bash
cd imoclik-frontend
# Servir arquivos estáticos (exemplo com Python)
python -m http.server 8000
```
O frontend estará disponível em `http://localhost:8000`

## 🎯 Funcionalidades

### ✅ Implementadas
- [x] Sistema de busca avançada com filtros
- [x] Cadastro e autenticação de usuários
- [x] Gestão completa de imóveis
- [x] Interface responsiva e moderna
- [x] APIs RESTful documentadas
- [x] Dados de teste integrados

### 🔄 Em Desenvolvimento
- [ ] Sistema de mensagens
- [ ] Integração com mapas
- [ ] Notificações push
- [ ] Aplicativo mobile
- [ ] Contratos inteligentes

## 📊 APIs Disponíveis

### Usuários
- `GET /api/usuarios` - Listar usuários
- `POST /api/usuarios` - Criar usuário

### Imóveis
- `GET /api/imoveis` - Listar imóveis
- `GET /api/imoveis/tipo/{tipo}` - Buscar por tipo
- `GET /api/imoveis/cidade/{cidade}` - Buscar por cidade

### Teste
- `GET /api/test/health` - Status do sistema
- `GET /api/test/imoveis` - Dados de teste

## 🎨 Design

### Paleta de Cores
- **Primária:** #2563eb (Azul)
- **Secundária:** #64748b (Cinza)
- **Sucesso:** #10b981 (Verde)
- **Fundo:** #f8fafc (Cinza claro)

### Tipografia
- **Fonte:** Inter (Google Fonts)
- **Tamanhos:** 72px (Hero), 36px (Títulos), 24px (Subtítulos), 16px (Corpo)

## 📱 Responsividade

- **Desktop:** Layout completo com grid de 3 colunas
- **Tablet:** Adaptação para 2 colunas
- **Mobile:** Layout de coluna única otimizado

## 🔒 Segurança

- Autenticação JWT
- Criptografia de senhas (BCrypt)
- Validação de entrada
- Proteção CORS
- Sanitização de dados

## 📈 Dados de Teste

O sistema inclui 6 imóveis de exemplo:
- Casa Moderna no Centro (São Paulo/SP)
- Apartamento Luxuoso (Rio de Janeiro/RJ)
- Casa de Campo (Campinas/SP)
- Loft Moderno (Belo Horizonte/MG)
- Casa Familiar (Porto Alegre/RS)
- Terreno Comercial (São Paulo/SP)

## 🤝 Contribuição

1. Fork o projeto
2. Crie uma branch para sua feature (`git checkout -b feature/AmazingFeature`)
3. Commit suas mudanças (`git commit -m 'Add some AmazingFeature'`)
4. Push para a branch (`git push origin feature/AmazingFeature`)
5. Abra um Pull Request

## 📞 Suporte

- **Empresa:** CMS Business
- **Website:** [cmsbusiness.com.br](https://cmsbusiness.com.br)
- **Email:** contato@cmsbusiness.com.br

## 📄 Licença

Este projeto é propriedade da CMS Business. Todos os direitos reservados.

---

**Desenvolvido com ❤️ pela equipe CMS Business**

# imoclik
