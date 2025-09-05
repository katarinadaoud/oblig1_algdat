[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/qC1JrQWB)
# Obligatorisk Oppgave 1 i DATS2300 - Algoritmer og Datastrukturer

Denne oppgaven er en innlevering i Algoritmer og Datastruktorer.
Oppgaven er levert av følgende studenter:
* kadao3333 kadao3333@oslomet.no

## Arbeidsfordeling
Siden jeg har jobbet alene er alle oppgavene utført av meg. 

## Oppgavebeskrivelser

### Oppgave 1
I oppgave 1 gikk jeg frem ved at jeg husket at jeg har gjort en lignende oppgave i boken.
Her skulle jeg finne selve maksimumverdien i tabellen.
Startet først med feilhåndtering, hvor jeg sjekket for tom tabell. Lagde deretter en forløkke som starter på index 1 (siden vi skal sammenligne index 0 og 1 først)
Sammenligner verdi til venstre i arrayet med verdien til høyre osv helt til tabellens slutt. Bytter plass hvis a[i]>a[i-1] Bruker så tmp som mellomlagring så a[i-1] blir lagret i tmp så vi ikke overskriver og mister verdien.
Returnerer så verdien som står på siste plass i arrayet nå - altså den høyeste verdien.

Så skulle jeg telle hvor mange ombyttinger som skjer i den samme prosessen. Initialiserte antall, Deretter forløkke som går gjennom arrayet og teller antall ombyttinger (basert på verdiene i arrayet sine størrelser).


### Oppgave 2
Her skulle jeg telle hvor mange ulike verdier det finnes i en tabell som er sortert stigende. Sjekker først for tomme tabeller. 
Starter på int antall= 1; fordi første element alltid teller som en unik verdi. Går så gjennom arrayet vha en forløkke. Sjekker om arrayet er sortert med den første if setningen.

Deretter sjekker vi om nåværende element er forskjellig fra det forrige --> hvis ja --> funnet ny verdi --> øker telleren.

### Oppgave 3
Skulle telle hvor mange ulike verdier i en tabell om ikke er sortert. Lagde et HashSet for å lagre verdiene fra tabellen. (fordi set bare kan inneholde unike elementer --> duplikater blir automatisk fjernet)
Valgte hashset fordi ellers måtte jeg ha brukt dobbel løkke for å sjekke hvert element mot alle tidligere.
Dette hadde gitt O(n^2) som ville vært ineffektivt. Med hashSet får vi derimot automatisk filtrerning av duplikater og O(n) gjennomsnittlig tid og O(n) ekstra minne. 

### Oppgave 4
M

