# Animação em Java

Círculos, quadrados e triângulos que se movem pela janela e mudam de direção ao tocar as bordas. Os círculos também colidem entre si.

<p align="center">
  <img src=".github/screenshot.png" alt="Círculos, quadrados e triângulos coloridos espalhados pela janela" width="700">
</p>

## Como usar

Clique na janela para criar uma forma. O tamanho, a cor e a velocidade são sorteados. Depois, pressione `p` para iniciar a animação.

| Tecla | Ação                             |
| ----- | -------------------------------- |
| `c`   | Escolhe o círculo (padrão)       |
| `s`   | Escolhe o quadrado               |
| `t`   | Escolhe o triângulo              |
| `p`   | Inicia ou pausa a animação       |
| `a`   | Ativa ou desativa o antialiasing |

## Tecnologias

- Java
- Swing e Java 2D

## Como rodar o projeto

É preciso ter o [JDK](https://adoptium.net/) 17 ou mais recente. Clone o repositório, compile e execute:

```bash
git clone https://github.com/diasjoaovitor/animacao.git
cd animacao
javac -encoding UTF-8 -d bin src/*.java
java -cp bin Window
```
