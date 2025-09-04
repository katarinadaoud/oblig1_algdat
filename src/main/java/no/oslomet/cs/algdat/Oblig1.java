package no.oslomet.cs.algdat;
import java.util.NoSuchElementException;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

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
            // Etter én passering ligger maksimum bakerst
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
                throw new IllegalArgumentException("Arrayet er ikke sortert!");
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
    public static void delsortering(int[] a) {
        List<Integer> oddetall= new ArrayList<>();
        List<Integer> partall = new ArrayList <>();

        for (int verdi:a){
            if (verdi %2 !=0){
                oddetall.add(verdi);
            } else {
                partall.add(verdi);
            }
        }
    }

    // Oppgave 5
    public static void rotasjon(char[] a) {throw new UnsupportedOperationException();}

    // Oppgave 6
    public static void rotasjon(char[] a, int k) {throw new UnsupportedOperationException();}

    // Oppgave 7
    public static String flett(String s, String t) {throw new UnsupportedOperationException();}

    public static String flett(String... s) {throw new UnsupportedOperationException();}

    // Oppgave 8
    public static int[] indeksSortering(int[] a) {throw new UnsupportedOperationException();}

    // Oppgave 9
    public static int[] tredjeMin(int[] a) {throw new UnsupportedOperationException();}

    // Oppgave 10
    public static boolean inneholdt(String a, String b) {throw new UnsupportedOperationException();}
}