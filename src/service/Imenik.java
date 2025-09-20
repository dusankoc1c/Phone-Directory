package service;

import java.io.*;

public class Imenik implements ImenikService{

    public String name;
    public String getName(){
        return name;
    }
    public void setName(){
        this.name =  name;
    }

    public Imenik(String name) {
        this.name = name;
    }
    @Override
    public void searchByName(String name){
        boolean found = false;
        try (BufferedReader reader = new BufferedReader(new FileReader("datoteka.txt"))) {
            String linija;
            System.out.println("Rezultati za ime : " + name);
            System.out.println("________________________________");
            while((linija = reader.readLine()) != null){
                if (!linija.trim().isEmpty()){ // <--- PROVERAVA SE DA LI UOPSTE IMA NECEGA U LINIJI
                    String[] red = linija.split("\\|");
                    if(red[0].equalsIgnoreCase(name)){
                        System.out.println("\n-------->" + linija);
                        found = true;
                    }
                }
            }
            if (!found){
                System.out.println("Nema kontakta sa '" + name +"'" );
            }
        } catch (IOException e) {
            System.out.println("Greška pri pronalazku imena : " + e.getMessage());
        }
    }
}
