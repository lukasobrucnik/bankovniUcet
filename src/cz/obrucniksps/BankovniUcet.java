package cz.obrucniksps;

public class BankovniUcet {
    private final String cisloUctu;
    private String jmenoMajitele;
    private double stavUctu;


    //vytuvrim construktor. Konstruktor se spousti pouze pri vzniku
    public BankovniUcet(String cisloUctu, String jmenoMajitele, double stavUctu) {
        this.cisloUctu = cisloUctu;
        this.jmenoMajitele = jmenoMajitele;
        this.stavUctu = stavUctu;
    }
    public void vypisInfo(){
        System.out.println("Číslo účtu je:" + cisloUctu);
        System.out.println("Jmeno uzivatele je:" + jmenoMajitele);
        System.out.println("Stav uctu je:" + stavUctu);
    }
}
