package model;

public class PrivatniKontakt extends Kontakt {
    private String nadimak;
    public PrivatniKontakt(String ime, String prezime, String brojTelefona, String nadimak){
        super(ime, prezime, brojTelefona);
        this.nadimak = nadimak;
    }
    public String getNadimak(){
        return nadimak;
    }
    public void setNadimak(){
        this.nadimak = nadimak;
    }

    @Override
    public boolean JePrivatni() {
        return true;
    }

    @Override
    public boolean JePoslovni() {
        return false;
    }

    public String toString(){
        return "Privatni kontakt : \n Ime: " + getIme() + "\n Prezime: " + getPrezime() + "\n | Telefon : " + getBrojTelefona() + "\n | nadimak : " + nadimak + "\n \n";
    }
    @Override
    public String formatirajZaUpis() {
        return getIme() + "|" + getPrezime() + "|" + getBrojTelefona() + "|" + nadimak;
    }

}
