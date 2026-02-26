package it.prova.studente.model;

public class Studente {
    private String nome;
    private String cognome;
    private int eta;
    private float mediaScolastica;

    public Studente(String nome, String cognome, int eta, float mediaScolastica) {
        this.nome = nome;
        this.cognome = cognome;
        this.eta = eta;
        this.mediaScolastica = mediaScolastica;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCognome() {
        return cognome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public int getEta() {
        return eta;
    }

    public void setEta(int eta) {
        this.eta = eta;
    }

    public float getMediaScolastica() {
        return mediaScolastica;
    }

    public void setMediaScolastica(float mediaScolastica) {
        this.mediaScolastica = mediaScolastica;
    }

    @Override
    public String toString() {
        return "TestStudente{" +
                "nome='" + nome + '\'' +
                ", cognome='" + cognome + '\'' +
                ", eta=" + eta +
                ", mediaScolastica=" + mediaScolastica +
                '}';
    }

    /**
     * Verifica se tutti gli studenti sono piu giovani di me
     * @param corso --> array di studenti.
     * @return --> true se tutti sono piu giovani di me, false altrimenti.
     */
    public boolean sonoTuttiPiuGiovaniDiMe(Studente[] corso){
        if(corso == null || corso.length == 0) return false;
        for(Studente element : corso) {
            if(element.getEta() > this.eta) return false;
        }
        return true;
    }

    /**
     * Verifica se almeno uno degli studenti ha la media migliore della mia.
     * @param corso --> array di studenti.
     * @return --> true se almeno uno ha la media migliore della mia, false altrimenti.
     */
    public boolean almenoUnoHaLaMediaMiglioreDellaMia(Studente [] corso){
        if(corso == null) return false;
        for (Studente studente : corso) {
            if(studente.getMediaScolastica() > this.mediaScolastica) {
                return true;
            }
        }
        return false;
    }

    /**
     * Conta quanti studenti sono omonimi con il mio nome e cognome.
     * @param studenti --> array di studenti.
     * @return --> quanti studenti sono omonimi con il mio nome e cognome (ma minorenni).
     */
    public int quantiStudentiSonoOmonimiMinorenni(Studente[] studenti){
        if(studenti == null) return 0;
        int contatore = 0;
        for (Studente studente : studenti) {
            if(studente.getEta() < 18 && studente.getNome().equals(this.nome) && studente.getCognome().equals(this.cognome)) {
                contatore++;
            }
        }
        return contatore;
    }


    /**
     * Conta quanti studenti hanno la media sopra la sufficienza.
     * @param studenti --> array di studenti.
     * @return --> quanti studenti hanno la media sopra la sufficienza.
     */
    public static int quantiHannoLaMediaSopraLaSufficienza(Studente[] studenti){
        if(studenti == null) return 0;
        int contatore = 0;
        for (Studente studente : studenti) {
            if(studente.getMediaScolastica() > 6) {
                contatore++;
            }
        }
        return contatore;
    }
}
