package Classes;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class MessagesDataTest {
    @Test
    public void constructorValues_areReturnedByGetters() {
        MessagesData message = new MessagesData("Ada:", "Hello");

        assertEquals("Ada:", message.getHeading());
        assertEquals("Hello", message.getMessages());
    }

    @Test
    public void emptyValues_arePreserved() {
        MessagesData message = new MessagesData("", "");

        assertEquals("", message.getHeading());
        assertEquals("", message.getMessages());
    }
}