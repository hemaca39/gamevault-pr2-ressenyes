
# GameVault · PR2 · El DAO de ressenyes

Nom i cognoms: Héctor Magaña

## Com s'executa

1. Tingues MariaDB en marxa amb la base de dades `gamevault_proves`.
   Si l'has tocat, torna a executar `sql/01_gamevault_proves.sql` i
   `sql/03_procediments_gamevault.sql` (amb DBeaver o amb la consola).
2. Obre el projecte amb IntelliJ (és un projecte Maven).
3. Executa `cat.pratfp.gamevault.ressenyes.ProvaRessenyes`.

## FORAT 10 · Preguntes

**1. Connectors (CA 2.1).**

Un avantatge de JDBC és que permet connectar Java amb MariaDB i fer consultes i modificacions de dades fàcilment. Un inconvenient és que cal configurar correctament el connector i gestionar les connexions i els possibles errors.

**2. Encastat o independent (CA 2.2).**

MariaDB és independent perquè funciona com un servidor separat al qual es connecten diferents aplicacions. SQLite és encastat perquè funciona directament dins de l'aplicació, sense necessitar un servidor. A GameVault faria servir MariaDB per compartir dades entre usuaris i SQLite per a una aplicació local o de proves.

**3. L'estructura de la taula (CA 2.5).**

La restricció `UNIQUE (joc_id, jugador_id)` impedeix que un mateix jugador pugui escriure dues ressenyes del mateix joc. La ressenya dolenta falla per la clau forana `fk_res_jugador`, perquè el jugador amb id 99 no existeix a la taula `jugador`.

## Declaració d'ús d'IA

Resposta: [Indicar les eines utilitzades i per a quines tasques, d'acord amb el treball realitzat.]
