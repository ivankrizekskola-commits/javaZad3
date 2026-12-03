
Autor:Ivan Križek

## Hijerarhija klasa

- `Oblik` (apstraktna klasa: `naziv`, `povrsina()`, `opseg()`)
  - `Krug` (polumjer; `promjer()`, `equals`/`hashCode` po polumjeru)
  - `Pravokutnik` (širina, visina; `jeLezeci()`)
    - `Kvadrat` (stranica)
  - `Trokut` (stranice a, b, c; površina po Heronovoj formuli)

`Main` sprema oblike svih vrsta u polje `Oblik[]`. Program ih ispisuje, zbraja njihove površine
i pronalazi oblik s najvećim opsegom. Za krugove ispisuje promjer, a za pravokutnike koji nisu
kvadrati ispisuje jesu li ležeći.

```sh
javac -d out src/*.java
java -cp out Main
```
