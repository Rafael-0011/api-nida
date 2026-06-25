# Nida – Sistema Integrado de Gestão de RH e Onboarding 🚀

O **Nida** é uma solução Full Stack desenvolvida para centralizar, organizar e facilitar a comunicação entre o setor de Recursos Humanos (recrutadores) e os colaboradores (candidatos e funcionários). 

A plataforma resolve o problema de processos admissionais descentralizados, permitindo que o candidato, logo após receber o feedback positivo, realize seu pré-cadastro, envie documentos essenciais e acompanhe sua evolução de carreira e o dia a dia na empresa em um único lugar.

---

## 💻 Sobre o Projeto & Fluxo de Negócio

1. **Acesso do Candidato/Funcionário:** Ao avançar no processo seletivo, o profissional recebe um link exclusivo para cadastrar seus dados e documentos de contratação.
2. **Portal do Colaborador:** Uma vez contratado, o usuário tem acesso ao painel onde pode visualizar datas de reuniões, entrevistas, acompanhar vagas internas para evolução de carreira e enviar atestados médicos diretamente para validação do RH.
3. **Painel do RH:** O recrutador consegue gerenciar o funil de contratação, alterar o *stage* (status) do usuário (ex: de *Candidato* para *Empregado*), validar documentos/atestados enviados e disparar e-mails automáticos de comunicação.

---

## 🛠️ Stack Tecnológica

### Backend (Em produção/finalizado)
*   **Java 17** & **Spring Boot**
*   **Spring Security & JWT** (Autenticação e controle de acessos baseados em perfis: ROLE_RH, ROLE_USER)
*   **PostgreSQL** (Banco de dados relacional para persistência de dados e históricos)
*   **Flyway** (Gerenciamento e versionamento de schemas de banco)

### Frontend (Em desenvolvimento)
*   **Angular** (Construção de uma SPA responsiva com dashboards administrativos)
*   **TypeScript** & **RxJS**

---

## 🗺️ Roadmap de Desenvolvimento (Status do Projeto)

O projeto está sendo construído em módulos, seguindo boas práticas de arquitetura e Clean Code.

- [x] **Módulo de Autenticação:** Configuração do Spring Security + JWT para segurança das rotas.
- [x] **Modelagem de Dados:** Criação das tabelas de Usuários, Vagas, Stages e Documentos via Flyway.
- [x] **API de Endpoints (Backend):** CRUD de vagas, controle de status do funcionário e rotas de comunicação.
- [ ] **Upload de Arquivos (Em progresso):** Implementação do fluxo para armazenamento e validação de documentos admissionais e atestados.
- [ ] **Interface Web (Angular):** Desenvolvimento do dashboard do RH e a tela de perfil do funcionário.
- [ ] **Módulo de Notificação:** Integração com serviço de envio de e-mails para agendamentos e feedbacks.

## 📂 Estratégia de Armazenamento de Documentos

O módulo de documentos do Nida foi projetado utilizando **PostgreSQL para armazenamento dos metadados** e **MinIO como serviço de armazenamento de objetos**, separando as informações de negócio dos arquivos físicos enviados pelos colaboradores.

### Decisão Arquitetural

Durante o desenvolvimento foram avaliadas três abordagens para armazenamento de documentos:

| Solução                   | Vantagens                                                                            | Desvantagens                                                                                  |
| ------------------------- | ------------------------------------------------------------------------------------ | --------------------------------------------------------------------------------------------- |
| PostgreSQL (`BYTEA`)      | Implementação simples e backup centralizado                                          | Crescimento acelerado do banco de dados e maior complexidade de manutenção em grandes volumes |
| Sistema de Arquivos Local | Fácil implementação inicial                                                          | Dependência do servidor, menor portabilidade e escalabilidade limitada                        |
| MinIO (Compatível com S3) | Escalabilidade, separação de responsabilidades e compatibilidade com cloud providers | Necessidade de um serviço adicional na infraestrutura                                         |

### Trade-off da Escolha

Embora armazenar arquivos diretamente no PostgreSQL utilizando `BYTEA` seja uma alternativa válida para aplicações com baixo volume documental, o Nida foi concebido como uma plataforma de gestão de RH com crescimento contínuo do acervo de documentos.

Cada colaborador pode possuir diversos documentos admissionais, tais como:

* RG
* CPF
* Comprovante de residência
* Contrato de trabalho
* Certificados
* Exames admissionais
* Atestados médicos
* Outros documentos exigidos pela empresa

Além disso, novos documentos podem ser adicionados ao longo do vínculo empregatício.

Considerando um cenário de:

```text
1000 colaboradores
20 documentos por colaborador

= 20.000 documentos
```

e a possibilidade de expansão para múltiplas empresas utilizando a plataforma, optou-se por uma solução preparada para crescimento sem impactar a camada de persistência principal.

### Benefícios da Solução

* Banco de dados focado exclusivamente em regras de negócio e metadados.
* Redução do tamanho e do custo de manutenção dos backups do PostgreSQL.
* Melhor gerenciamento de grandes volumes de arquivos.
* Escalabilidade horizontal do armazenamento.
* Facilidade de migração futura para provedores compatíveis com S3.
* Menor impacto no banco de dados conforme a plataforma evolui.

### Arquitetura

```text
Angular
    │
Spring Boot
    │
    ├── PostgreSQL
    │     └── Metadados dos documentos
    │
    └── MinIO
          └── Arquivos físicos
```

O PostgreSQL armazena apenas informações de controle:

```text
id
nome_original
content_type
tamanho
object_key
usuario_id
data_upload
```

Enquanto os arquivos são armazenados no MinIO através de uma camada de abstração (`StorageService`), permitindo a substituição futura por Amazon S3 ou outro provedor compatível sem necessidade de alterações significativas na regra de negócio da aplicação.
