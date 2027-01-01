## Learning Progress System (LPS)

Versão: 1.0.x.0 
Data: janeiro de 2027  
Status: Projeto inicial  
Tipo: Sistema de gerenciamento e acompanhamento de aprendizagem

---

# 1. Visão Geral

O Learning Progress System (LPS) é uma aplicação destinada ao planejamento, acompanhamento e análise de processos de aprendizagem de longo prazo.

O sistema tem como objetivo equilibrar três dimensões:

1. Progresso — acompanhar o avanço em relação às tarefas e aos objetivos estabelecidos;

2. Aprendizagem — registrar indicadores relacionados à compreensão, dificuldade, erros e retenção;

3. Sustentabilidade — evitar que o cumprimento de prazos transforme o estudo em um processo excessivamente mecânico ou gere pressão desnecessária.


O sistema não deverá tratar o prazo como uma obrigação rígida. Em vez disso, deverá utilizar o prazo como referência para calcular ritmos, margens e projeções, permitindo que o usuário ajuste o planejamento conforme seu desempenho real.

---

# 2. Problema

Processos de estudo de longo prazo apresentam uma dificuldade recorrente:

Como acompanhar um objetivo quantitativo sem transformar o aprendizado em uma simples sequência de tarefas?

Um sistema tradicional de tarefas normalmente responde apenas:

“Quantas tarefas foram concluídas?”

Essa informação é insuficiente para avaliar a qualidade do processo de aprendizagem.

Por exemplo:

- o usuário pode concluir muitas tarefas, mas apresentar baixa retenção;

- uma tarefa pode consumir mais tempo por ser conceitualmente complexa;

- uma semana abaixo da meta pode ser compensada por uma margem construída anteriormente;

- aumentar a velocidade pode prejudicar a compreensão;

- determinados erros podem se repetir mesmo com aumento da quantidade de estudo.


O LPS pretende representar essas diferentes dimensões.

---

# 3. Objetivo Geral

Desenvolver uma aplicação capaz de acompanhar um processo de aprendizagem de longo prazo, relacionando:

objetivos → tarefas → sessões de estudo → desempenho → aprendizagem → projeção.

O sistema deverá fornecer informações suficientes para que o próprio usuário tome decisões sobre seu ritmo de estudo.

---

# 4. Objetivos Específicos

O sistema deverá permitir:

- cadastrar objetivos de aprendizagem;

- definir tarefas associadas aos objetivos;

- registrar sessões de estudo;

- acompanhar o progresso;

- calcular o ritmo de execução;

- calcular o ritmo necessário para atingir determinado prazo;

- estimar datas de conclusão;

- registrar dificuldade e compreensão;

- registrar erros e resultados;

- acompanhar metas semanais;

- calcular margens de segurança;

- identificar tendências;

- apresentar indicadores de aprendizagem;

- revisar o planejamento periodicamente.


---

# 5. Princípio Fundamental

O sistema deverá seguir o princípio:

“O prazo orienta o planejamento; o aprendizado determina o ritmo.”

Portanto, o LPS não deverá incentivar simplesmente o aumento da quantidade de tarefas.

A aplicação deve apresentar o contexto necessário para que o usuário avalie se determinado ritmo continua sustentável.

---

# 6. Público-Alvo

Inicialmente, o sistema será direcionado a:

- estudantes autodidatas;

- candidatos a concursos públicos;

- estudantes de programação;

- estudantes universitários;

- pessoas envolvidas em projetos de aprendizagem de médio ou longo prazo.


O projeto poderá posteriormente ser adaptado para outros contextos de aprendizagem.

---

# 7. Exemplo de Uso

Considere o seguinte cenário:

Tarefa atual: 36  
Tarefa final: 301  
Prazo desejado: junho de 2027

O sistema identifica:

Tarefas restantes: 265  
Dias disponíveis: aproximadamente 274  
Dias de estudo planejados: aproximadamente 235

A aplicação calcula um ritmo necessário próximo de:

1,13 tarefa/dia

Em vez de apresentar isso como uma obrigação diária, o sistema poderá transformar o valor em uma meta semanal aproximada:

≈ 7 tarefas/semana

Após algumas semanas, o sistema poderá comparar:

Ritmo planejado  
      ×  
Ritmo realizado  
      ×  
Qualidade da aprendizagem

---

# 8. Escopo do Produto

## 8.1 Dentro do escopo

- gerenciamento de objetivos;

- gerenciamento de tarefas;

- registro de sessões de estudo;

- acompanhamento de progresso;

- métricas;

- metas;

- projeções;

- registro de desempenho;

- método I.R.E.;

- dashboard;

- histórico.


## 8.2 Fora do escopo inicial

- inteligência artificial;

- integração com plataformas externas;

- aplicativo mobile nativo;

- sincronização entre múltiplos usuários;

- gamificação complexa;

- recomendações automáticas de conteúdo;

- geração automática de questões.

- Técnica Pomodoro integrada às sessões de estudo;


Esses recursos poderão ser considerados posteriormente.

---

# 9. Conceitos Principais

## 9.1 Objetivo

Representa o resultado que o usuário pretende alcançar.

Exemplo:

Objetivo:  
Concluir programa de estudos de TI

Tarefa inicial:  
1

Tarefa final:  
301

Prazo:  
30/06/2027

---

## 9.2 Tarefa

Representa uma unidade de trabalho.

Exemplo:

Tarefa 36  
Título:  
Lógica Proposicional

Status:  
Concluída

Data de conclusão:  
26/09/2026

---

## 9.3 Sessão de Estudo

Representa uma atividade de estudo realizada pelo usuário.

A sessão poderá registrar:

- data;

- duração;

- tarefa relacionada;

- compreensão;

- dificuldade;

- observações.


---

## 9.4 Meta

Representa uma quantidade planejada para determinado período.

Exemplo:

Meta semanal:  
7 tarefas

A meta não deve ser interpretada como uma obrigação absoluta, mas como referência de planejamento.

---

## 9.5 Margem

Representa a diferença acumulada entre o progresso planejado e o progresso realizado.

Exemplo:

Meta:  
7 tarefas

Realizado:  
9 tarefas

Margem:  
+2

Se posteriormente forem realizadas apenas 5:

5 - 7 = -2

Margem acumulada:  
0

---

# 10. Método I.R.E.

O sistema deverá incorporar o método de resolução desenvolvido pelo usuário:

I.R.E. = Identificar → Relacionar → Eliminar

## 10.1 Identificar

Registrar:

- assunto;

- palavras-chave;

- objetivo da questão;

- informações relevantes.


## 10.2 Relacionar

Registrar:

- conceito relacionado;

- regra;

- fórmula;

- conhecimento anterior.


## 10.3 Eliminar

Registrar:

- alternativas incorretas;

- informações irrelevantes;

- distratores;

- hipóteses descartadas.


---

# 11. Modelo Conceitual

O relacionamento inicial entre as entidades será:

USER  
│  
├── GOAL  
│     │  
│     ├── TASK  
│     │      │  
│     │      └── STUDY_SESSION  
│     │  
│     ├── WEEKLY_TASK_TARGET  
│     │  
│     └── GOAL_METRIC  
│  
└── QUESTION  
        │  
        └── IRE_ANALYSIS

---

# 12. Modelo de Dados Inicial

## 12.1 User

User
----------------  
id  
name  
email  
createdAt

---

## 12.2 Goal

Goal
----------------  
id  
name  
description  
startDate  
targetDate
tasks  
startTask  
targetTask  
status  
createdAt

---

## 12.3 Task

Task
----------------  
id  
goalId  
number  
title  
description  
status  
startDate
dueDate
completedDate  
difficulty  
createdAt
contentLink
note
category
module

---

## 12.4 StudySession

StudySession
----------------  
id  
taskId  
date  
durationMinutes  
comprehension  
difficulty  
notes

---

## 12.5 WeeklyTaskTarget

WeeklyTaskTarget
----------------  
id  
goalId  
weekStartDate  
targetTasks  
createdAt  
updatedAt

---

## 12.6 Question

Question
----------------  
id  
subject  
topic  
statement  
answer  
result  
createdAt

---

## 12.7 IREAnalysis

IREAnalysis
----------------  
id  
questionId  
identify  
relate  
eliminate  
errorType  
notes

---

# 13. Estados de uma Tarefa

Uma tarefa poderá possuir os seguintes estados:
```mermaid
graph TD

PLANNED --> IN_PROGRESS --> COMPLETED
```

Também poderá existir:

PAUSED  
CANCELLED

```mermaid
stateDiagram-v2 [*] --> PLANNED PLANNED --> IN_PROGRESS IN_PROGRESS --> PAUSED PAUSED --> IN_PROGRESS IN_PROGRESS --> COMPLETED COMPLETED --> [*]
```

---

# 14. Requisitos Funcionais

## RF01 — Gerenciar objetivos

O sistema deverá permitir:

- criar objetivo;

- consultar objetivo;

- alterar objetivo;

- encerrar objetivo.


---

## RF02 — Gerenciar tarefas

O sistema deverá permitir:

- criar tarefas;

- editar tarefas;

- concluir tarefas;

- reabrir tarefas;

- consultar tarefas;

- filtrar tarefas por status.


---

## RF03 — Registrar sessões de estudo

O sistema deverá permitir registrar:

- data;

- duração;

- tarefa;

- compreensão;

- dificuldade;

- observações.


---

## RF04 — Calcular progresso

O sistema deverá calcular:

progresso =  
tarefas concluídas / tarefas totais

---

## RF05 — Calcular ritmo

O sistema deverá calcular:

ritmo =  
tarefas concluídas / dias de estudo

---

## RF06 — Calcular ritmo necessário

O sistema deverá calcular:

tarefas restantes /  
dias disponíveis de estudo

---

## RF07 — Calcular projeção

O sistema deverá estimar a data de conclusão com base no ritmo histórico.

---

## RF08 — Calcular margem

O sistema deverá comparar:

progresso planejado  
        ×  
progresso realizado

---

## RF09 — Gerenciar metas semanais

O sistema deverá permitir definir e consultar metas semanais por objetivo.

A meta semanal deverá estar associada ao objetivo e à semana iniciada na segunda-feira.

O sistema deverá calcular:

- tarefas planejadas na semana;

- tarefas concluídas na semana;

- margem da semana;

margem =  
meta semanal - tarefas concluídas

Quando não existir uma meta específica para a semana, o sistema poderá utilizar a meta semanal anterior.

---

## RF10 — Registrar desempenho

O usuário deverá poder registrar:

- compreensão;

- dificuldade;

- acertos;

- erros;

- tipo de erro.


---

## RF11 — Registrar I.R.E.

O sistema deverá permitir registrar uma análise I.R.E. para uma questão.

---

## RF12 — Dashboard

O sistema deverá apresentar:

- progresso;

- ritmo;

- meta;

- margem;

- previsão;

- indicadores de aprendizagem.


---

# 15. Requisitos Não Funcionais

## RNF01 — Plataforma

A aplicação deverá inicialmente ser desenvolvida como aplicação web.

---

## RNF02 — Backend

Tecnologia principal:

Java + Spring Boot

---

## RNF03 — Banco de Dados

Banco inicialmente planejado:

MySQL

---

## RNF04 — API

A comunicação deverá utilizar:

REST + JSON

---

## RNF05 — Testes

O backend deverá possuir testes automatizados utilizando:

- JUnit;

- Spock, quando aplicável.


---

## RNF06 — Código

O projeto deverá utilizar:

- Git;

- Conventional Commits;

- organização por camadas;

- princípios de código limpo.


---

# 16. Arquitetura Inicial

A arquitetura proposta é:
```mermaid
graph TD

CLIENT --> API["REST API"] --> CONTROLLER --> SERVICE --> REPOSITORY --> MySQL
```
---

# 17. Estrutura de Pacotes

Uma estrutura inicial possível:
```text
com.app.lps 
│  
├── goal  
│   ├── Goal  
│   ├── GoalController  
│   ├── GoalService  
│   └── GoalRepository  
│  
├── task  
│   ├── Task  
│   ├── TaskController  
│   ├── TaskService  
│   └── TaskRepository  
│  
├── study  
│   ├── StudySession  
│   ├── StudySessionController  
│   ├── StudySessionService  
│   └── StudySessionRepository  
│  
├── weeklytasktarget  
│   ├── WeeklyTaskTarget  
│   ├── WeeklyProgressSummary  
│   ├── WeeklyTaskTargetController  
│   ├── WeeklyTaskTargetService  
│   └── WeeklyTaskTargetRepository  
│  
├── question  
│   ├── Question  
│   ├── QuestionController  
│   └── QuestionService  
│  
├── ire  
│   ├── IREAnalysis  
│   └── IREService  
│  
└── metrics  
    ├── MetricsController  
    └── MetricsService
```
---

# 18. API Inicial

## Goals

POST /lps/api/v1/goals  
GET /lps/api/v1/goals  
GET /lps/api/v1/goals/{id}  
PUT /lps/api/v1/goals/{id}  
PATCH /lps/api/v1/goals/{id}  
DELETE /lps/api/v1/goals/{id}

## Tasks

POST /lps/api/v1/tasks  
GET /lps/api/v1/tasks  
GET /lps/api/v1/tasks/{id}  
PUT /lps/api/v1/tasks/{id}  
PATCH /lps/api/v1/tasks/{id}
PATCH lps/api/v1/tasks/{id}/complete
DELETE /lps/api/v1/tasks/{id}

## Study Sessions

POST /lps/api/v1/study-sessions  
GET /lps/api/v1/study-sessions  
GET /lps/api/v1/study-sessions/{id}  
PATCH /lps/api/v1/study-sessions/{id}  
DELETE /lps/api/v1/study-sessions/{id}

## Metrics

GET /lps/api/v1/goals/{goalId}/metrics/progress  
GET /lps/api/v1/goals/{goalId}/metrics/pace
GET /metrics/rate  
GET /metrics/forecast  
GET /metrics/weekly  
GET /metrics/learning

## Questions

POST /questions  
GET /questions  
GET /questions/{id}

## I.R.E.

POST /questions/{id}/ire  
GET /questions/{id}/ire

## Weekly Task Targets

PUT /lps/api/v1/goals/{goalId}/weekly-task-targets  
GET /lps/api/v1/goals/{goalId}/weekly-task-targets  
GET /lps/api/v1/goals/{goalId}/weekly-task-targets/progress

---

# 19. Indicadores

## 19.1 Progresso

Percentual de tarefas concluídas.

36 / 301 = 11,96%

---

## 19.2 Ritmo atual

Quantidade média de tarefas realizadas por dia de estudo.

---

## 19.3 Ritmo necessário

Quantidade média necessária para alcançar o objetivo dentro do prazo.

---

## 19.4 Margem

Diferença entre progresso planejado e realizado.

---

## 19.5 Meta semanal

Quantidade de tarefas planejadas para uma semana.

Também poderá ser utilizada uma meta semanal anterior como referência quando não houver uma meta definida para a semana atual.

---

## 19.6 Margem semanal

Diferença entre a quantidade de tarefas planejada na semana e a quantidade concluída.

margem semanal =  
meta semanal - tarefas concluídas

---

## 19.7 Compreensão

Média das avaliações de compreensão registradas.

Escala inicial:

1 — Muito baixa  
2 — Baixa  
3 — Média  
4 — Boa  
5 — Muito boa

---

## 19.6 Dificuldade

Escala:

1 — Muito fácil  
2 — Fácil  
3 — Moderada  
4 — Difícil  
5 — Muito difícil

---

## 19.7 Taxa de erro

questões erradas /  
questões respondidas

---

# 20. Sistema de Alertas

O sistema deverá evitar mensagens que possam gerar pressão desnecessária.

Em vez de:

“Você está atrasado!”

utilizar:

**“Seu ritmo recente está abaixo do ritmo planejado. Considere revisar o planejamento.”**

Exemplos:

ℹ️ INFORMAÇÃO

O ritmo atual está abaixo  
do ritmo necessário.

ℹ️ TENDÊNCIA

A dificuldade média aumentou  
nas últimas semanas.

ℹ️ CONSOLIDAÇÃO

A quantidade de tarefas aumentou,  
mas a compreensão média diminuiu.

Os alertas deverão apresentar **informações e tendências**, e não julgamentos sobre o desempenho do usuário.

---

# 21. Dashboard

O dashboard principal deverá conter:

| 📊 LEARNING PROGRESS                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Objetivo                                  <br> Preparação TI                             <br>                                            <br> PROGRESSO                                 <br> 36 / 301                                   <br> ███████░░░░░░░░░░░                          <br>                                           <br> RITMO                                       <br> Atual:       1,18/dia                       <br> Necessário:  1,13/dia                       <br>                                             <br> META SEMANAL                                <br> 6 / 7                                       <br>                                             <br> MARGEM                                    <br> +3 tarefas                                 <br>                                            <br> PREVISÃO                                 <br> Junho/2027 |
| APRENDIZAGEM                               <br>                                           <br> Compreensão: 4,1 / 5                        <br> Dificuldade: 3,2 / 5                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |

---

# 22. Roadmap de Desenvolvimento

O projeto será desenvolvido incrementalmente.

## Fase 1 — MVP

Objetivo: possuir um sistema funcional mínimo.

Implementar:

- Spring Boot;

- MySQL;

- Goal;

- Task;

- CRUD;

- conclusão de tarefas;

- cálculo de progresso.


---

## Fase 2 — Registro de Estudo

Implementar:

- StudySession;

- duração;

- compreensão;

- dificuldade;

- observações.


---

## Fase 3 — Métricas

Implementar:

- ritmo;

- ritmo necessário;

- progresso;

- margem;

- metas semanais;

- progresso semanal;

- margem semanal.


---

## Fase 4 — Projeção

Implementar:

- previsão de conclusão;

- histórico;

- comparação entre ritmo planejado e realizado.


---

## Fase 5 — I.R.E.

Implementar:

- Question;

- IREAnalysis;

- tipos de erro;

- histórico de questões.


---

## Fase 6 — Dashboard

Implementar interface visual para:

- progresso;

- métricas;

- gráficos;

- histórico.


---

## Fase 7 — Análise de Sustentabilidade

Implementar indicadores relacionados a:

- compreensão;

- dificuldade;

- ritmo;

- variações de desempenho.


O sistema deverá identificar tendências, sem transformar essas métricas em julgamentos automáticos.

---

# 23. Evolução Tecnológica

O projeto também poderá acompanhar a evolução técnica do desenvolvedor.

### Nível 1

Java  
Spring Boot  
REST  
JPA  
MySQL

### Nível 2

DTO  
Validation  
Exception Handling  
Testes  
OpenAPI

### Nível 3

Security  
JWT  
Docker  
CI/CD

### Nível 4

Frontend  
React  
TypeScript  
Charts

### Nível 5

Observabilidade  
Caching  
Mensageria  
Arquitetura distribuída

Essas tecnologias não fazem parte do MVP e deverão ser incorporadas somente quando houver justificativa técnica.

---

# 24. Critérios de Sucesso

O projeto será considerado funcional quando o usuário conseguir:

1. criar um objetivo;

2. definir uma quantidade de tarefas;

3. estabelecer uma data-alvo;

4. registrar tarefas concluídas;

5. registrar sessões de estudo;

6. visualizar seu progresso;

7. visualizar o ritmo atual;

8. visualizar o ritmo necessário;

9. visualizar uma previsão;

10. acompanhar sua margem;

11. acompanhar sua meta semanal;

12. registrar indicadores de aprendizagem;

13. analisar seu histórico.


---

# 25. Princípios de Design do Sistema

O LPS deverá seguir os seguintes princípios:

### 25.1 Quantidade não é sinônimo de aprendizagem

A quantidade de tarefas deverá ser analisada junto aos indicadores de compreensão e retenção.

### 25.2 Prazo é referência

O prazo deverá orientar projeções e planejamento, mas não representar uma obrigação absoluta.

### 25.3 Tendências são mais importantes que eventos isolados

Uma semana abaixo da meta não deverá gerar conclusões sobre o processo inteiro.

### 25.4 O sistema deve informar, não julgar

Os dados deverão auxiliar o usuário na tomada de decisões.

### 25.5 O planejamento deve ser adaptativo

Quando a realidade mudar, o planejamento poderá ser recalculado.

### 25.6 O sistema deve favorecer autonomia

O usuário deverá compreender por que determinado indicador foi calculado.

---

# 26. Exemplo de Fluxo Completo
```mermaid

flowchart TD
    subgraph Planejamento
        A[CRIAR OBJETIVO] --> B[DEFINIR PRAZO]
        B --> C[DEFINIR TAREFAS]
    end

    subgraph Execução
        C --> D[ESTUDAR]
        D --> E[REGISTRAR SESSÃO]
        E --> F[CONCLUIR TAREFA]
    end

    subgraph Análise e Ajuste
        F --> G[ATUALIZAR MÉTRICAS]
        G --> H[PROGRESSO]
        G --> I[APRENDIZAGEM]
        H --> J[ANALISAR RITMO]
        I --> J
        J --> K[ATUALIZAR PROJEÇÃO]
        K --> L[REVISAR PLANO]
    end

    L --> M([NOVO CICLO])
    M -.-> C

```

---

# 27. Visão de Longo Prazo

A evolução pretendida para o LPS é transformar o sistema de um simples rastreador de tarefas em uma plataforma pessoal de acompanhamento da aprendizagem.

A evolução conceitual será:
```mermaid
flowchart TD 
A[Task Tracker] --> B[Study Tracker] 
B --> C[Progress Tracker] 
C --> D[Learning Analytics] 
D --> E[Adaptive Study Planner]
```

O sistema deverá permanecer centrado no usuário e utilizar os dados principalmente para **dar visibilidade ao processo de aprendizagem**, permitindo que o próprio usuário decida quando acelerar, manter ou reduzir o ritmo.

---

# 28. Primeira Entrega Recomendada

A primeira versão do projeto deverá ser deliberadamente pequena.

### MVP

Goal  
  │  
  └── Task  
        │  
        └── StudySession

Com apenas:

POST /lps/api/v1/goals  
POST /lps/api/v1/tasks  
GET /lps/api/v1/tasks  
PATCH /lps/api/v1/tasks/{id}  
POST /lps/api/v1/study-sessions  
GET /lps/api/v1/goals/{goalId}/metrics/progress  
GET /lps/api/v1/goals/{goalId}/metrics/pace

Isso permite construir uma primeira versão funcional sem tentar implementar todo o sistema de uma vez.

A partir dessa base, cada nova funcionalidade poderá representar uma etapa concreta de aprendizado de desenvolvimento backend.

---

# 29. Conclusão

O **Learning Progress System** será uma aplicação de acompanhamento de aprendizagem orientada por dados, cujo propósito central é equilibrar:

**PRAZO + PROGRESSO + APRENDIZAGEM + SUSTENTABILIDADE**

O sistema deverá evitar a lógica de que estudar consiste simplesmente em aumentar a quantidade de tarefas concluídas.

Seu principal diferencial será relacionar o avanço quantitativo com indicadores qualitativos, permitindo que o usuário compreenda não apenas quanto estudou, mas também **como está aprendendo** e **como seu ritmo influencia o planejamento futuro**.

Dessa forma, o próprio desenvolvimento do sistema poderá servir como projeto prático para evolução nas tecnologias de backend Java, enquanto a aplicação simultaneamente funciona como uma ferramenta real para gerenciamento do processo de aprendizagem.