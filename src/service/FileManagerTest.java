package service;

import model.Kontakt;
import model.PoslovniKontakt;
import model.PrivatniKontakt;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FileManagerTest {

    private Path tempFile;
    private FileManager fileManager;

    @BeforeEach
    public void setUp() throws IOException {
        tempFile = Files.createTempFile("imenik_test", ".txt");
        fileManager = new FileManager(tempFile.toString());
    }

    @AfterEach
    public void tearDown() throws IOException {
        Files.deleteIfExists(tempFile);
    }



    @Test
    void upisi() throws IOException {
        List<String> linije = List.of("Dušan|Petrović|123456|dusan@example.com");
        fileManager.upisi(linije);

        List<String> sadrzaj = Files.readAllLines(tempFile);
        assertEquals(1, sadrzaj.size());
        assertEquals("Dušan|Petrović|123456|dusan@example.com", sadrzaj.get(0));
    }

    @Test
    void ispis() throws IOException{
        Files.write(tempFile, List.of(
                "Dusan|Petrovic|123456|dusan@example.com",
                "Marko|Jovanovic|7891011|Mare"
        ));

        List<Kontakt> kontakti = fileManager.ispis();
        assertEquals(2, kontakti.size());
        assertTrue(kontakti.get(0) instanceof PoslovniKontakt);
        assertTrue(kontakti.get(1) instanceof PrivatniKontakt);

    }

    @Test
    void obrisi() throws IOException {
        Files.write(tempFile, List.of("Neki tekst"));
        fileManager.obrisi();

        String sadrzaj = Files.readString(tempFile);
        assertEquals("", sadrzaj);

    }
}