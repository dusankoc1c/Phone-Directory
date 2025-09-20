package model;

public abstract class Kontakt {
    private String ime;
    private String brojTelefona;
    private String prezime;

    public Kontakt (String ime, String brojTelefona, String prezime){
        this.ime = ime;
        this.brojTelefona = brojTelefona;
        this.prezime = prezime;
    }

    //PROVERAVAMO DA LI JE OBJEKAT PRIVATNI ILI POSLOVNI
    public abstract boolean JePoslovni();
    public abstract boolean JePrivatni();

    public String getIme(){
        return ime;
    }
    public void setIme(){
        this.ime = ime;
    }
    public String getPrezime(){
        return prezime;
    }
    public void setPrezime(){
        this.prezime = prezime;
    }
    public String getBrojTelefona(){
        return brojTelefona;
    }
    public void setBrojTelefona(){
        this.brojTelefona = brojTelefona;
    }

    public abstract String formatirajZaUpis();

    public String toString(){
        return ime + " " + prezime + " | Telefon : " + brojTelefona;
    }
}

