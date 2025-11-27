public class Szemely {
    protected String nev;
    protected int szulEv;

    public Szemely(int szulEv, String nev) {
        this.szulEv = szulEv;
        this.nev = nev;
    }

    public void kiir() {
        System.out.println(nev+" "+szulEv);

    }
}
