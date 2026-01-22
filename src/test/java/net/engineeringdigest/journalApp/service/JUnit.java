package net.engineeringdigest.journalApp.service;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class JUnit {
    @Test
    public void test(){
        assertEquals(2,1+1);
    }

}
