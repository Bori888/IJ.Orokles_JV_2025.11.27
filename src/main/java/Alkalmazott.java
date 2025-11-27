public class Alkalmazott {
    private  int munkaEv;

    public Alkalmazott(int munkaEv ,String nev,int szulEv) {
        super(nev,szulEv);
        this.munkaEv=munkaEv;
    }

    public void kiir() {
        System.out.println(munkaEv);

    }


}
