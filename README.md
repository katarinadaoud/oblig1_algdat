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
*0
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
Formålet med oppgaven er å sortere tabellen slik at alle oddetallene kommer først i stigende rekkefølge, deretter alle partall i stigende rekkefølge.
Sjekker først om arrayet allerede er delsortert.
Bruker forløkke til å sjekke om hvert tall er oddetall (v&1) eller partall(v&0) --> teller økes.
Lager midlertidig array tmp dre jeg bygger resultatet og definerer to pekere: oddetallIndeks og partallIndeks. 
NB!! ENDRET oppgaven:
        Partisjonerte tabellen etter paritet med bugger tmp: alle oddetall foran, alle partal bak.
        Deretter sorteres hver del separat med kvikkSorter/parterPåVerdi (pivot=siste element), altså endret her fra Arrays.Sort.
        Så kopieres resultatet tilbake til originaltabellen; håndterer tom/1-element-tilfeller og gir sortert [odd|partall] i O(nlogn).

### Oppgave 5
Metoden skulle rotere alle tegn i tabellen én plass mot høyre: det siste elementet flyttes til første plass, mens alle andre elementer skyves ett hakk til høyre. 
Sjekker om tabellen er tom eller bare har ett element --> ingen endring ved rotasjon. Lagrer det siste elementet i midlertidig variabel. 
Bruker så forløkke for å gå baklengs fra siste indeks til 1.
Tid: O(n): vi må flytte alle elementene én gang
Plass O(n): vi bruker kun én ekstra variabel (siste)

### Oppgave 6
Denne metoden roterer en tabell av tegn k plasser mot høyre. I stedet for å flytte ett og ett element, bruker vi reversering i 3 steg:
1: normalisere k: k%n: hvis k er større enn lengden, kuttes det ned til det som faktisk er relevant.
    hvis k er negativt gjør det om til en tilsvarende positiv rotasjon. 
2: reversere-hjelpemetode. Bruker to pekere der og bytter elementer på de to posisjonene. 

### Oppgave 7
Formålet er å flette sammen flere strenger til én. Første metoden er laget for to strenger og bygger resultatet ved å ta ett og ett tegn fra hver annenhver gang.
Den andre metoden er mer generell og håndterer et vilkårlig antall strenger. 

### Oppgave 8
Metoden skal returnere en tabell med indeksene til elementene i sortert rekkefølge, i stedet for å sortere selve tabellen.
Altså resultatet blir en tabell med indekser som peker til elementene i stigende rekkefølge i a, mens a selv forblir uendret.

### Oppgave 9
Metoden skulle finne indeksene til de tre minste elementene i en tabell. Den returnerer et array med 3 indekser, sortert etter stigende
verdi i tabellen (minst, nest minst, tredje minst.) Vi går gjennom tabellen kun én gang --> O(n) tid. 
Indeksene til de tre minste elementene lagres mens vi itererer. 

