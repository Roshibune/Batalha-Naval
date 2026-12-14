# java-Batalha Naval

## Sobre o projeto

Este projeto implementa uma interface gráfica para o jogo Batalha Naval, desenvolvido como trabalho da disciplina POO1. A interface foi feita em Java Swing e utiliza o código-base fornecido pelo professor.

O jogo permite que uma pessoa jogue contra o computador. A interface foi organizada no pacote `org.example.ui`, separado das classes do modelo.

grupo: Ianna Flayser, Iarley de Jesus e Letícia Grazielly

## Funcionalidades

- Tela inicial para iniciar ou sair da partida.
- Tabuleiro de ataque com indicação de linhas e colunas.
- Indicação visual de acerto ou água.
- Registro dos tiros e dos acertos da pessoa e do computador.
- Jogadas aleatórias do computador, sem repetir posições.
- Limite de jogadas configurável ao iniciar o programa.
- Exibição do resultado e do placar ao fim da partida.

## Tecnologias e ferramentas

- Java
- Java Swing
- Visual Studio Code (VS Code), utilizado como IDE
- Git e GitHub para controle de versão e colaboração
- ChatGPT

## Compilar e executar no PowerShell

É necessário ter o JDK instalado e os comandos `java` e `javac` disponíveis no PowerShell.

Na pasta principal do projeto, compile os arquivos Java:

```powershell
New-Item -ItemType Directory -Force -Path .\target\classes | Out-Null
$arquivosJava = Get-ChildItem -Path .\src\main\java -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -d .\target\classes $arquivosJava
```

Inicie o jogo com o limite padrão de 10 jogadas por jogador:

```powershell
java -cp .\target\classes org.example.ui.TelaPrincipal
```

Para iniciar com outro limite, informe um número inteiro positivo. Por exemplo, para usar 5 jogadas por jogador:

```powershell
java -cp .\target\classes org.example.ui.TelaPrincipal 5
```
