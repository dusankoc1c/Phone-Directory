package model;

public class PoslovniKontakt extends Kontakt{
    private String email;
    public PoslovniKontakt(String ime, String brojTelefona, String prezime, String email ){
        super(ime, prezime, brojTelefona);
        this.email = email;
    }
    public String getEmail(){
        return email;
    }
    public void setEmail(){
        this.email = email;
    }

    @Override
    public boolean JePrivatni() {
        return false;
    }
    @Override
    public boolean JePoslovni() {
        return true;
    }

    @Override
    public String toString(){
        return "Poslovni kontakt : \n Ime: " + getIme() + "\n Prezime: " + getPrezime() + "\n | Telefon : " + getBrojTelefona() + "\n | email : " + email + "\n \n";
    }
    public String formatirajZaUpis() {
        return getIme() + "|" + getPrezime() + "|" + getBrojTelefona() + "|" + email;
    }
}
