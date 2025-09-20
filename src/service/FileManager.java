package service;

import model.Kontakt;
import model.PoslovniKontakt;
import model.PrivatniKontakt;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileManager {
    private String filePath;

    public FileManager(String filePath) {
        this.filePath = filePath;
    }

    public void upisi(List<String> tekst) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, true))) {
            for (String linija : tekst){
                writer.write(linija);
                System.out.println("Upisujem u fajl...");
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Greška pri pisanju u fajl: " + e.getMessage());
        }
    }

    public List<Kontakt> ispis() {
        List<Kontakt> kontakti = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String linija;
            while ((linija = reader.readLine()) != null) {
                String[] delovi = linija.split("\\|");
                String ime = delovi[0].trim();
                String prezime = delovi[1].trim();
                String brojTelefona = delovi[2].trim();
                String dodatno = delovi[3].trim();
                Kontakt kontakt;
                if(dodatno.contains("@")){
                    kontakt = new PoslovniKontakt(ime, prezime, brojTelefona, dodatno);
                }else{
                    kontakt = new PrivatniKontakt(ime, prezime, brojTelefona, dodatno);
                }
                kontakti.add(kontakt);
            }
        } catch (IOException e) {
            System.out.println("Greška pri čitanju fajla: " + e.getMessage());
        }
        return kontakti;
    }

    public void obrisi(){
        try(FileWriter writer = new FileWriter(filePath, false)){
            System.out.println("Sadrzaj fajla je obrisan");
        }catch (Exception e){
            System.out.println("Neuspesno brisanje fajla" + e.getMessage());
        }
    }
}