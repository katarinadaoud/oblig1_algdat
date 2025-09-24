package no.oslomet.cs.algdat;
import java.util.*;

import static java.util.Collections.reverse;

public class Oblig1 {

    private Oblig1() {}

    // Oppgave 0
    public static int gruppeMedlemmer() {
        return 1;
    }

    //Hvis du har to ulike lister kan du fint dele det opp i de to metodene int maks og int ombyttinger

    // Oppgave 1c //boblesortering
    public static int maks(int[] a) {
            if (a.length == 0) throw new NoSuchElementException("Tabellen er tom");
            for (int i = 1; i < a.length; i++) {
                if (a[i - 1] > a[i]) {
                    int tmp = a[i - 1];
                    a[i - 1] = a[i];
                }
            }
            return a[a.length - 1]; //siste verdi returneres/maksverdien. Dersom vi skulle returnert hele det muterte arrayet hadde vi skrevet return a;
        }

//antall ombyttinger
        public static int ombyttinger(int[] a) {
        int antall=0;

        for(int i=1; i<a.length; i++){
            if (a[i-1] >a[i]){
                int tmp=a[i-1];
                a[i-1]=a[i];
                a[i]=tmp;
                antall++;
            }
        }
        return antall;

    }

    //dersom du vil ha returnert antall og bytter fra samme liste så burde du ha en samlet kode for å unngå mutasjon:

    public record MaxOgBytter(int maks, int bytter){}//fungerer som en beholder, returnerer både ombyttinger og det muterte arrayet,
    //altså en liten beholder med to feil: maks og bytter. Brukes for å returnere begge verdiene fra en metode.
    public static MaxOgBytter bubblePassMaxOgBytterInPlace(int[] a) { //metode som kjører én boblegang "in place" endrer arrayet a.
        if (a.length == 0) throw new NoSuchElementException("Tom");
        int bytter = 0; //teller antall bytter vi gjør i denne passeringen.
        for (int i = 1; i < a.length; i++) {
            if (a[i - 1] > a[i]) {
                int tmp = a[i - 1];
                a[i - 1] = a[i];
                a[i] = tmp;
                bytter++;
            }
        }
        return new MaxOgBytter(a[a.length - 1], bytter); //etter en boblegang ligger største verdi i siste posisjon. Returnerer både maks (siste element) og antall bytter i en record
    }
            public static MaxOgBytter bubblePassMaxOgBytterNoMutate(int[] a){// samme resultat som over, men uten å endre orginalen a
                    return bubblePassMaxOgBytterInPlace(a.clone()); //lager en kopi av a og kjører in place varianten på kopien.
                //orginalen a forblir urørt. Vi gjør dete for å gjenbruke koden uten bivirkninger.
            }

/*
“In place” = algoritmen jobber direkte på samme array og skriver tilbake i det (muterer det), i stedet for å lage en ny struktur.
I boble-pass-kode betyr det:
-bytter elementer i a (a[i-1] = a[i]; a[i] = tmp;)
- ekstra minnebruk er O(1) (bare tmp og tellere)
-bivirkning: a er endret etterpå (maks havner sist)

Kontrast:
- No-mutate: kjør på en kopi (a.clone()) → originalen a bevares.
-Simulering: beregn maks/bytter uten å skrive til arrayet (ingen kopi, ingen mutasjon), men da må du kode logikken litt annerledes.
bubblePassMaxOgBytterNoMutate(int[] a) (kloner før in-place)

Minnebruk: O(n) ekstra for kopien (a.clone()), i tillegg til O(1) for selve passet (tmp, tellere).
Tidskost: O(n) for klonen + O(n) for boble-pass = fortsatt O(n) totalt (med større konstantledd).
Bivirkninger: Ingen på originalen a. All mutasjon skjer på kopien. Ingen alias-problemer, trygg å bruke når andre deler referansen til a.
Praktiske trade-offs: + enkel, gjenbruker samme logikk; − mer allokering/GC, kan være dyrt for veldig store arrayer.

Alternativ for helt uten kopi

Simuler uten skriving (bær “boblen” i variabler):
Minnebruk: O(1). Bivirkninger: ingen.
Ulempen er at du må vedlikeholde en egen implementasjon (ikke samme in-place-kode).
 */

    // Oppgave 2 //dette er ikke en sorteringsalgoritme men en lineær skann over en allerede sortert tabell for å
    //telle antall distinkte verdier. Den utnytter sorteringsforutsetningen a[i]<a[i-1], hvis ikke kaster den unntak.
    //kompleksitet: O(n) tidm O(1) minne, ingen mutasjon
    public static int antallUlikeSortert(int[] a) {
        if (a.length ==0) return 0;

        int antall=1;
        for(int i=1; i < a.length; i++){
            if (a[i]<a[i-1]){
                throw new IllegalStateException("Arrayet er ikke sortert!");
            }
            if (a[i] !=a[i-1]) {
                antall++; //Ny unik verdi funnet
            }
        }
        return antall;
    }

    // Oppgave 3
/* Dette er ikke en sortering, men en lineær skann med HashSet for å telle unike verdier.
 Hashset er en samling uten duplikater basert på hashing. Passer å bruke dette når du vil telle antall distinkte verdier
 i en usortert liste uten å sortere hele greia: altså når du vil fjerne/unngå duplikater eller sjekke om jeg har sett denne verdien før raskt, og du ikke bryr deg om rekkefølgen
Haash lager et tall ( en fingeravtrykk kode" fra verdien din og bruker tallet til å finne hvilken bøtte i en tabell den skal ligge i.
Når to verdier havner i samme bøtte sjekkes de med equals() for å se om de faktisk er like før man lagrer eller sier "finnes allerede"
 */
    public static int antallUlikeUsortert(int[] a) {
        Set<Integer> unike= new HashSet<>();
        for (int verdi : a) {
            unike.add(verdi);
        }
        return unike.size();
    }

// oppgave 4
public static void delsortering(int[] a) {
    if (a.length <= 1) return;

    int i = 0, j = a.length - 1;
    while (i <= j) {
        while (i <= j && (a[i] % 2 != 0)) i++;
        while (i <= j && (a[j] % 2 == 0)) j--;
        if (i < j) bytt(a, i++, j--);
    }
    int grense = i;

    quicksort(a, 0, grense - 1);
    quicksort(a, grense, a.length - 1);
}

    private static void bytt(int[] a, int i, int j) {
        int t = a[i]; a[i] = a[j]; a[j] = t;
    }

    private static void quicksort(int[] a, int lo, int hi) {
        if (lo >= hi) return;
        if (hi - lo <= 16) { insertionsort(a, lo, hi); return; }
        int p = parti(a, lo, hi);
        quicksort(a, lo, p);
        quicksort(a, p + 1, hi);
    }

    private static int parti(int[] a, int lo, int hi) {
        int pivot = a[lo + (hi - lo) / 2];
        int i = lo - 1, j = hi + 1;
        while (true) {
            do { i++; } while (a[i] < pivot);
            do { j--; } while (a[j] > pivot);
            if (i >= j) return j;
            bytt(a, i, j);
        }
    }

    private static void insertionsort(int[] a, int lo, int hi) {
        for (int k = lo + 1; k <= hi; k++) {
            int x = a[k], i = k - 1;
            while (i >= lo && a[i] > x) {
                a[i + 1] = a[i];
                i--;
            }
            a[i + 1] = x;
        }
    }


    // Oppgave 5
    public static void rotasjon(char[] a) {
        if (a.length<=1)return;
        char siste= a[a.length-1];

        for (int i=a.length -1; i>=1; i--){
            a[i]=a[i-1];
        }
        a[0]=siste;
    }

    // Oppgave 6
    public static void rotasjon(char[] a, int k) {
        int n= a.length; if (n<=1)return;
        k %= n;
        if (k<0) k+=n;

        if (k==0)return;

        reverse(a,0,n-1);
        reverse(a,0,k-1);
        reverse(a,k,n-1);

    }
    private static void reverse(char[] a, int l, int r){
        while (l<r){
            char tmp=a[l];
            a[l]=a[r];
            a[r]=tmp;
            l++; r--;

        }
    }

    // Oppgave 7
    public static String flett(String s, String t) {
     int lengthFirst= s.length();
     int lengthSecond= t.length();
     StringBuilder result = new StringBuilder(lengthFirst + lengthSecond);

     int indexFirst=0;
     int indexSecond=0;

     while (indexFirst < lengthFirst || indexSecond < lengthSecond){
         if(indexFirst < lengthFirst){
             result.append(s.charAt(indexFirst++));
         }
         if(indexSecond < lengthSecond){
             result.append(t.charAt(indexSecond++));
         }
     }
     return result.toString();
    }

    public static String flett(String... s) {
        int maxLength=0;
        for (String str: s){
            if(str.length()> maxLength){
                maxLength=str.length();
            }

        }
        StringBuilder result=new StringBuilder();
        for (int charIndex=0; charIndex<maxLength; charIndex++){
            for (String str: s){
                if (charIndex<str.length()){
                    result.append(str.charAt(charIndex));
                }
            }
        }
        return result.toString();

    }

    // Oppgave 8
    public static int[] indeksSortering(int[] a) {
        if (a==null){
            throw new NullPointerException("Indekssortering: input-tabellen er null.");
        }
        final int n = a.length;
        if(n<=1){
            int [] indekser = new int[n];
            for(int i=0; i<n; i++) indekser[i]=i;
            return indekser;
        }
        int [] indekser= new int[n];
        for(int i =0; i<n; i++){
            indekser[i]=i;
        }
        for (int i=1; i<n; i++){
            int indeksSomSettesInn= indekser[i];
            int verdiSomSettesInn=a[indeksSomSettesInn];

            int j = i-1;
            while(j>=0 && a[indekser[j]] > verdiSomSettesInn){
                indekser[j+1]=indekser[j];
                j--;
            }
            indekser[j+1]=indeksSomSettesInn;
        }
        return indekser;
        }

    // Oppgave 9
    public static int[] tredjeMin(int[] a) {
        if(a==null|| a.length<3){
            throw new NoSuchElementException("Tabellen må ha minst tre verdier");
        }
        int min1Idx=0, min2Idx=1, min3Idx=2;
        if (a[min2Idx] < a[min1Idx]) { int t = min1Idx; min1Idx = min2Idx; min2Idx = t; }
        if (a[min3Idx] < a[min2Idx]) { int t = min2Idx; min2Idx = min3Idx; min3Idx = t; }
        if (a[min2Idx] < a[min1Idx]) { int t = min1Idx; min1Idx = min2Idx; min2Idx = t; }

        for(int i =3; i<a.length; i++){
            int x=a[i];

            if(x<a[min1Idx]){
                min3Idx = min2Idx;
                min2Idx = min1Idx;
                min1Idx = i;
            } else if (x < a[min2Idx]) {          // Mellom minste og nest minste
                min3Idx = min2Idx;
                min2Idx = i;
            } else if (x < a[min3Idx]) {          // Mellom nest minste og tredje minste
                min3Idx = i;
            }
        }

        return new int[] { min1Idx, min2Idx, min3Idx };

    }


    // Oppgave 10
    public static boolean inneholdt(String a, String b) {throw new UnsupportedOperationException();}
}