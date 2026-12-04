package org.example;

import org.example.repository.FileParser;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class FileParserTest {

    @Test
    void readsFileAndReturnsListOfString (){
        FileParser reader = new FileParser("discount_day");
        List<String> expected = List.of("2021-02-09T16:00:22|Industrial|8800", "2021-02-09T08:42:59|Power Engineer|17480");
        List<String> result = reader.read();
        assertEquals(expected,result);
    }

    @Test
    void readTrowExceptionFile(){
        FileParser reader = new FileParser("missing_file.txt");
        RuntimeException e = assertThrows(RuntimeException.class, reader::read);
        assertEquals("Не удалось найти файл missing_file.txt", e.getMessage());
    }
}
