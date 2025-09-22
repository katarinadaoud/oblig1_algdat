package no.oslomet.cs.algdat;
import java.util.*;

import static java.util.Collections.reverse;

public class Oblig1 {

    private Oblig1() {}

    // Oppgave 0
    public static int gruppeMedlemmer() {
        return 1;
    }

    // Oppgave 1
    public static int maks(int[] a) {
            if (a.length == 0) throw new NoSuchElementException("Tabellen er tom");
            for (int i = 1; i < a.length; i++) {
                if (a[i - 1] > a[i]) {
                    int tmp = a[i - 1];
                    a[i - 1] = a[i];
                    a[i] = tmp;
                }
            }
            return a[a.length - 1];
        }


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

    // Oppgave 2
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
    public static int antallUlikeUsortert(int[] a) {
        Set<Integer> unike= new HashSet<>();
        for (int verdi : a) {
            unike.add(verdi);
        }
        return unike.size();
    }

    // Oppgave 4
    private static void bytt(int[] tabell, int i, int j){
        int tmp = tabell[i];
        tabell[i]=tabell[j];
        tabell[j]=tmp;
    }
    private static int parterPåVerdi(int[] tabell, int fra, int til){
        int venstre = fra, høyre = til-1;
        int pivot = tabell[til];
        while(true){
            while (venstre <= høyre && tabell[venstre] < pivot) venstre++;
            while (venstre <= høyre && tabell[høyre] >= pivot) høyre--;
            if (venstre > høyre) break;
            bytt(tabell, venstre++, høyre--);
    }
    bytt(tabell, venstre, til);
    return venstre;
}

private static void kvikkSorter(int[] tabell, int fra, int til) {
    if (til - fra <= 0) return;
    int k = parterPåVerdi(tabell, fra, til);
    kvikkSorter(tabell, fra, k - 1);
    kvikkSorter(tabell, k + 1, til);
}

    public static void delsortering(int[] a) {
      int n= a.length;
      if (n<=1)return;

      int antallOddetall=0;
      for (int v:a) if ((v&1) !=0) antallOddetall++;

      int [] tmp = new int [n];

      int oddetallIndex=0;
      int partallIndex= antallOddetall;

      for (int verdi : a) {
            if ((verdi & 1) != 0) tmp[oddetallIndex++] = verdi;
            else                  tmp[partallIndex++] = verdi;
        }

      if (antallOddetall > 1)
            kvikkSorter(tmp, 0, antallOddetall - 1);
      if (n - antallOddetall > 1)
            kvikkSorter(tmp, antallOddetall, n - 1);

        // kopier tilbake
        System.arraycopy(tmp, 0, a, 0, n);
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