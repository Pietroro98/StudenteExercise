package it.prova.studente.test;

import it.prova.studente.model.Studente;

public class TestStudente {
   public static void main(String[] args) {
       System.out.println("*** Inizio Test 1 ***");
       System.out.println("*** Test Studente con verifica se tutti gli studenti sono piu giovani di me ***");
       Studente meStesso = new Studente("Pietro", "Romano", 27,10);
       Studente studente1 = new Studente("Mario", "Rossi", 25,10);
       Studente studente2 = new Studente("Marco", "Bianchi", 26,10);
       Studente studente3 = new Studente("Giuseppe", "Verdi", 22,10);
       Studente[] studenti = {studente1, studente2, studente3};

       System.out.println("Mi aspetto come risultato true se tutti sono piu giovani di me, altrimenti false");
       System.out.println("Risultato: "+meStesso.sonoTuttiPiuGiovaniDiMe(studenti));
       System.out.println("*** Fine Test 1***");


        //--------------------------------


       System.out.println("\n *** Inizio Test 2 ***");
       System.out.println("*** Test Studente con verifica se almeno uno studente ha la media migliore della mia ***");
       Studente meStesso2 = new Studente("Pietro", "Romano", 27,9);

       Studente studente4 = new Studente("Aldo", "Gialli", 25,10);
       Studente studente5 = new Studente("Marco", "Arancioni", 26,10);
       Studente studente6 = new Studente("Giuseppe", "Blu", 22,10);

       Studente[] studenti2 = {studente4, studente5, studente6};
       System.out.println("Risultato: "+meStesso2.almenoUnoHaLaMediaMiglioreDellaMia(studenti2));
       System.out.println("Mi aspetto come risultato true se almeno uno ha la media migliore della mia, altrimenti false");
       System.out.println("\n *** Fine Test 2 ***");


       //--------------------------------


       System.out.println("\n *** Inizio Test 3 ***");
       System.out.println("Test Studente con verifica su studenti omonimi e minorenni");
       Studente meStesso3 = new Studente("Pietro", "Romano", 27,10);
       Studente studente7 = new Studente("Marta", "Bianchi", 25,10);
       Studente studente8 = new Studente("Pietro", "Romano", 16,10);
       Studente studente9 = new Studente("Giovanni", "Baldi", 22,10);
       Studente[] studenti3 = {studente7, studente8, studente9};

       System.out.println("Mi aspetto come risutato true se almeno uno studete e mio omonimo ma abbai eta < di 18, altrimenti false");
       System.out.println("risultato: " + meStesso3.quantiStudentiSonoOmonimiMinorenni(studenti3));
       System.out.println("\n *** Fine Test 3 ***");


       //--------------------------------



       System.out.println("\n *** Inizio Test 3 ***");
       System.out.println("Test su quanti studenti hanno la media sopra la sufficienza");
       Studente studente10 = new Studente("Sara", "Verdi", 24, 5.5f);
       Studente studente11 = new Studente("Fabio", "Rossi", 25, 6.0f);
       Studente studente12 = new Studente("Laura", "Bianchi", 26, 7.5f);
       Studente studente13 = new Studente("Andrea", "Neri", 23, 8.0f);
       Studente studente14 = new Studente("Chiara", "Gialli", 22, 9.5f);
       Studente[] studenti4 = {studente10, studente11, studente12, studente13, studente14};

       System.out.println("Risultato: " + Studente.quantiHannoLaMediaSopraLaSufficienza(studenti4));
       System.out.println("\n *** Fine Test 3 ***");
   }
}
