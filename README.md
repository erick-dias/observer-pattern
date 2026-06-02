# Sistema de Notificações de Promoções — Padrão Observer

> Trabalho AVII — Programação Orientada a Objetos Avançada
> Padrão GoF **Observer** com **Reflection** e **Annotations** em Java

Este repositório demonstra a evolução de um sistema de notificações de promoções em **três etapas**, cada uma em uma branch separada. A ideia é mostrar, passo a passo, como o padrão Observer — combinado com Reflection e Annotations — resolve problemas de acoplamento.

---

## O problema

Uma loja virtual precisa avisar seus usuários sempre que uma nova promoção é cadastrada. As notificações devem chegar por três canais: **Email**, **SMS** e **Push**.

O desafio é fazer isso de forma que adicionar um novo canal (Telegram, WhatsApp, etc.) seja simples e não quebre o que já funciona.

---

## As três branches

O projeto está dividido em três branches que representam a evolução da solução:

| Branch | Etapa | O que demonstra |
|--------|-------|-----------------|
| `sem-padrao` | 1 — Problema | Solução acoplada, sem nenhum padrão |
| `projeto-com-padrao` | 2 — Observer | Padrão aplicado, registro manual |
| `projeto-com-padrao+anotação/reflexão` | 3 — Solução final | Observer + Reflection + Annotations |

### Branch `sem-padrao`

A versão inicial, **propositalmente mal projetada**. Toda a lógica de notificação está acoplada dentro do `PromocaoService`: o serviço conhece e dispara diretamente os três canais.

Serve para evidenciar os problemas:
- Alto acoplamento
- Violação do princípio Open/Closed
- Manutenção difícil
- Baixa testabilidade

### Branch `projeto-com-padrao`

A versão refatorada com o **padrão Observer**:
- `PromocaoService` vira o **Subject** — só conhece a interface `Observer`
- Cada canal (`EmailNotifier`, `SmsNotifier`, `PushNotifier`) é um **Observer** independente
- O `PromocaoService` fica desacoplado dos canais concretos

Limitação desta versão: o registro dos observers ainda é **manual** na classe `Main` (`addObserver(new EmailNotifier())`, etc.). O acoplamento não desapareceu — apenas se moveu do serviço para a `Main`.

### Branch `projeto-com-padrao+anotação/reflexão`

A versão **final**, que resolve o último ponto de acoplamento:
- Uma annotation personalizada `@Notificador` marca as classes notificadoras
- Um `ObserverLoader` usa **Reflection** para descobrir e registrar os notificadores automaticamente
- Adicionar um novo canal não exige modificar nenhuma classe existente

Esta é a solução que cumpre plenamente o princípio Open/Closed.

---

## Como navegar entre as branches

```bash
# Clonar o repositório
git clone <url-do-repositorio>
cd <pasta-do-repositorio>

# Ver as branches disponíveis
git branch -a

# Trocar para a versão sem padrão
git checkout sem-padrao

# Trocar para a versão com Observer (registro manual)
git checkout projeto-com-padrao

# Trocar para a versão final (com Reflection e Annotations)
git checkout "projeto-com-padrao+anotação/reflexão"
```

> Dica: para a apresentação, comece na branch `sem-padrao`, depois passe para `projeto-com-padrao` e termine na versão final. Isso conta a história da evolução do projeto.

---

## Tecnologias

- **Java 17** (compatível com 11 ou superior)
- **Maven 3.8+**
- **IntelliJ IDEA** (recomendado)

---

## Como executar

Cada branch é um projeto Maven independente e pode ser aberto diretamente no IntelliJ.

### Pela IDE (IntelliJ IDEA)

1. Faça checkout da branch desejada.
2. Abra a pasta do projeto no IntelliJ (a pasta que contém o `pom.xml`).
3. Aguarde o IntelliJ reconhecer o projeto Maven e indexar.
4. Abra `Main.java` e execute (botão ▶ ao lado do método `main`).

### Pela linha de comando

```bash
# Compilar
mvn compile

# Executar
mvn exec:java -Dexec.mainClass="com.poo.notificacoes.Main"

# Ou empacotar e rodar o JAR
mvn package
java -jar target/*.jar
```

---

## Saída esperada

### Branch `sem-padrao`

```
=== Sistema de Notificações de Promoções ===
(versão SEM padrão de projeto)

Email: 50% OFF em todos os produtos!
SMS:   50% OFF em todos os produtos!
Push:  50% OFF em todos os produtos!
```

### Branch `projeto-com-padrao`

```
=== Sistema de Notificações de Promoções ===
(versão COM padrão Observer, registro manual)

>> Nova promoção cadastrada: 50% OFF em todos os produtos!
[Email] 50% OFF em todos os produtos!
[SMS] 50% OFF em todos os produtos!
[Push] 50% OFF em todos os produtos!
```

### Branch `projeto-com-padrao+anotação/reflexão`

```
=== Sistema de Notificações de Promoções ===
(versão COM padrão Observer + Reflection)

Registrado via Reflection: EmailNotifier (tipo=email)
Registrado via Reflection: SmsNotifier (tipo=sms)
Registrado via Reflection: PushNotifier (tipo=push)

>> Nova promoção cadastrada: 50% OFF em todos os produtos!
[Email] 50% OFF em todos os produtos!
[SMS] 50% OFF em todos os produtos!
[Push] 50% OFF em todos os produtos!
```

---

## Princípios SOLID aplicados (branch final)

| Princípio | Como aparece |
|-----------|--------------|
| **Open/Closed (OCP)** | Novos canais são adicionados sem modificar código existente |
| **Dependency Inversion (DIP)** | O `PromocaoService` depende da abstração `Observer`, não das implementações |
| **Single Responsibility (SRP)** | Cada classe tem uma única responsabilidade |
| **Interface Segregation (ISP)** | A interface `Observer` tem apenas um método |

---

## Integrante

Erick Dias Rodrigues Da Silva

---

## Disciplina

Programação Orientada a Objetos Avançada — Trabalho AVII
