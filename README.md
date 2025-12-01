# 💬 Chat Distribuído  
**Disciplina: Processamento Paralelo e Distribuído — Turma 01 — 1º Semestre / 2018**

## 🚀 Sobre o Projeto
Este projeto implementa um **sistema de chat distribuído**, desenvolvido como parte da disciplina de *Processamento Paralelo e Distribuído*.  
O objetivo é permitir comunicação em tempo real entre vários clientes conectados simultaneamente a um servidor central.

A aplicação demonstra conceitos importantes como:
- Comunicação entre processos  
- Concorrência e threads  
- Arquitetura cliente-servidor  
- Distribuição de mensagens (broadcast)  
- Gerenciamento de múltiplas conexões  

## 🧠 Tecnologias Utilizadas
- **Java**  
- **Sockets / Threads** (dependendo da implementação do seu trabalho)  
- Estruturas para controle de clientes e broadcast de mensagens  

## 🛠️ Como Compilar
Abra o terminal no diretório onde estão seus arquivos `.java` e execute:

```bash
javac *.java
```
Isso irá gerar os arquivos .class necessários para rodar o sistema.

## ▶️ Como Executar
### 1) Iniciar o servidor
No terminal, execute:

```bash
java ChatServer
```
O servidor ficará aguardando conexões de clientes.

### 2) Iniciar um cliente
Abra outro terminal e execute:

```bash
java ChatClient SeuNome
```
Substitua SeuNome pelo nome que deseja exibir no chat.

Você pode abrir vários clientes simultaneamente, cada em um terminal diferente.

## 💬 Como o Chat Funciona
O cliente se conecta ao servidor e informa seu nome.

O servidor mantém uma lista de clientes conectados.

Toda mensagem enviada por um cliente é enviada para todos os outros (broadcast).

Quando o cliente encerra, o servidor é notificado e remove a conexão da lista.

Simples, direto e eficaz — exatamente como um chat distribuído deve ser.

## 🎯 Melhorias Futuras
- Salas múltiplas
- Histórico de mensagens
- Interface gráfica (Swing/JavaFX)
- Criptografia na comunicação
- Suporte a comandos especiais (listar usuários, limpar chat etc.)

## 📜 Créditos
Projeto desenvolvido para a disciplina Processamento Paralelo e Distribuído,
Turma 01 — 1º Semestre / 2018.
