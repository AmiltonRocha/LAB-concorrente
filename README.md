# LAB — matriz na rede (Java)

O trabalho sobre Soker em Java: manda duas matrizes pelo socket, o servidor multiplica e manda de volta. Usa TCP na porta **12345** e `ObjectInputStream` / `ObjectOutputStream` pra trocar os `int[][]`.

## O que tem aqui

- **`Classe Balanceador/BalanceadorDeCarga.java`** — o “servidor”. Fica ouvindo, recebe matriz A e B, faz o produto (aqueles três `for` clássicos) e devolve o resultado.
- **`Classe Trabalhador/Trabalhador.java`** — o cliente. Conecta no IP que você colocar, manda as matrizes de exemplo e imprime o que voltou.

## Fluxo rápido

Servidor liga → cliente conecta → manda A, manda B → servidor calcula → devolve a matriz → fecha a conexão e o servidor espera o próximo.

**Dica chata mas útil:** no cliente, cria **`ObjectOutputStream` antes** do `ObjectInputStream` no mesmo socket. Se inverter, dá pra travar tudo (deadlock) na hora de abrir o stream.

**Sobre o nome “balanceador”:** nessa versão ele não distribui carga entre várias máquinas; é mais um servidor que faz a conta. O nome pode ser do enunciado ou ideia pra evoluir depois.

## Rodar

Precisa de **JDK** (8+ tá bom) com `javac` e `java` no PATH.

Na pasta do projeto:

**Servidor:**

```bash
javac -d out "Classe Balanceador/BalanceadorDeCarga.java"
java -cp out BalanceadorDeCarga
```

**Cliente** (com o servidor já rodando):

```bash
javac -d out "Classe Trabalhador/Trabalhador.java"
java -cp out Trabalhador
```

No Windows PowerShell é a mesma coisa.

## IP e rede

No `Trabalhador.java` muda o `ipServidor`:

- Tudo na **mesma máquina** → `127.0.0.1`
- **Outro PC** → IP daquele PC (tipo o `172.19.7.95` que tá no código; confere com `ipconfig` / `ifconfig`)

Se não conectar, olha se o **firewall** não tá bloqueando a porta **12345** no PC do servidor.

## Exemplo de matriz no cliente

O cliente manda uma A **2×3** e uma B **3×2**; o resultado é **2×2** (regra básica de multiplicação).

## Coisas que o código não cuida muito

Se as dimensões não baterem pra multiplicar, ou se a matriz for esquisita (vazia, linhas com tamanhos diferentes), pode estourar exceção no servidor — não tem validação caprichada. Pra esse lab, normalmente você já manda matriz “bonitinha”.
