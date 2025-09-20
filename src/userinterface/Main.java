package userinterface;

import model.Kontakt;
import model.PoslovniKontakt;
import model.PrivatniKontakt;
import service.FileManager;
import service.Imenik;
import service.NevalidanFormat;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String imeFajla = "datoteka.txt";
        System.out.println("Putanja fajla: " + new File(imeFajla).getAbsolutePath());
        FileManager fileManager = new FileManager(imeFajla); //objekat klase FileManager
        List<Kontakt> kontakti = fileManager.ispis();
        while (true) {
            System.out.println("Dobro dosli u Telefomski imenik.");
            System.out.println("________________________________");
            System.out.println("Za UNOSENJE novog kontakta pritisnite taster 1");
            System.out.println("Za PREGLED svih kontakata pritisnite taster 2");
            System.out.println("Za PRETRAGU imenika PO IMENU pritisnite taster 3");
            System.out.println("Za BRISANJE celog imenika pritisnite 4");
            System.out.println("Za prikaz POSLOVNIH kontakata pritisnite taster 5");
            System.out.println("Za prikaz PRIVATNIH kontakata pritisnite taster 6");
            System.out.println("Za izlaz iz aplikacije pritisnite 0");
            System.out.println("________________________________\n");
            System.out.println("Unesite opciju ... \n");
            int odabirPrvi = 0;
            int izbor = 0;
            try {
                String opcija1 = input.nextLine();
                izbor = Integer.parseInt(opcija1);
                if (izbor == 0 || izbor == 1 || izbor == 2 || izbor == 3 || izbor == 4 || izbor == 5 || izbor == 6) {
                    switch (izbor) {
                        case 1:
                            // UPISIVANJE NOVOG KONTAKTA KROZ OBJEKATA U DATOTEKU
                            System.out.println("Unesite tip kontakta, pritisnite 1 za poslovni, a 2 za privatni");
                            String odabirKontakta = input.nextLine();
                            try {
                                odabirPrvi = Integer.parseInt(odabirKontakta);
                                if (odabirPrvi == 1 || odabirPrvi == 2) {
                                    System.out.println("Ime :");
                                    String ime = input.nextLine();
                                    System.out.println("Prezime :");
                                    String prezime = input.nextLine();
                                    System.out.println("Broj telefona :");
                                    String brojTelefona = input.nextLine();

                                    Kontakt noviKontakt;
                                    if (odabirPrvi == 1) {
                                        System.out.println("Email :");
                                        try {
                                            String email = input.nextLine();
                                            if (email.contains("@")) {
                                                noviKontakt = new PoslovniKontakt(ime, prezime, brojTelefona, email);
                                                ArrayList<String> linije = new ArrayList<>();
                                                linije.add(noviKontakt.formatirajZaUpis());
                                                fileManager.upisi(linije);
                                            } else {
                                                throw new NevalidanFormat("Email mora da sadrzi '@' ! ");
                                            }
                                        } catch (NevalidanFormat e) {
                                            System.out.println(e.getMessage());
                                        }

                                        System.out.println("------------ \n----------");

                                    } else if (odabirPrvi == 2) {
                                        System.out.println("Nadimak :");
                                        String nadimak = input.nextLine();
                                        noviKontakt = new PrivatniKontakt(ime, brojTelefona, prezime, nadimak);

                                        ArrayList<String> linije = new ArrayList<>();
                                        linije.add(noviKontakt.formatirajZaUpis());
                                        fileManager.upisi(linije);
                                        System.out.println("_________________________ \n_________________________\n");
                                    }
                                } else {
                                    System.out.println("Unesite ili 1 ili 2, drugi brojevi nisu u opticaju \n-------------------");
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Greska : Morate uneti broj, ne string \n--------------------------------");
                            }
                            break;
                        case 2:
                            //PRIKAZIVANJE IMENIKA IZ DATOTEKE
                            kontakti = fileManager.ispis();
                            for (Kontakt k1 : kontakti) {
                                System.out.println(k1);
                            }
                            System.out.println("_________________________ \n_________________________\n");
                            break;
                        case 3:
                            //PRETRAZIVANJE IZ DATOTEKE PO IMENU
                            System.out.println("Unesite ime za pretrazivanje :");
                            String pretragaImena = input.nextLine();
                            Imenik servis = new Imenik(pretragaImena);
                            if (pretragaImena.matches(".*\\d.*")) {
                                System.out.println("Ime ne sme sadrzati brojeve");
                                break;
                            }
                            servis.searchByName(pretragaImena);
                            System.out.println("_________________________ \n_________________________\n");
                            break;
                        case 0:
                            //GASENJE APLIKACIJE
                            System.out.println("Dovidjenja !");
                            System.out.println("_________________________ \n_________________________\n");
                            return;
                        case 4:
                            //BRISANJE SADRZAJA DATOTEKE
                            fileManager.obrisi();
                            kontakti.clear();
                            System.out.println("_________________________ \n_________________________\n");
                            break;
                        case 5:
                            System.out.println("Spisak svih poslovnih kontakata : ");
                            kontakti = fileManager.ispis();
                            for (Kontakt k : kontakti) {
                                if (k.JePoslovni()) {
                                    System.out.println(k);
                                }
                            }
                            System.out.println("_________________________ \n_________________________\n");
                            break;
                        case 6:
                            System.out.println("Spisak svih privatnih kontakata :");
                            kontakti = fileManager.ispis();
                            for (Kontakt k : kontakti) {
                                if (k.JePrivatni()) {
                                    System.out.println(k);
                                }
                            }
                            System.out.println("_________________________ \n_________________________\n");
                            break;
                    }
                } else {
                    System.out.println("Morate uneti neku od vazecih opcija (0,1,2,3,4,5,6) !");
                }
            } catch (NumberFormatException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}