package Classes;

import org.junit.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

import static org.junit.Assert.assertEquals;

public class UserTest {
    @Test
    public void gettersAndSetters_preserveUserDetails() {
        User user = new User();
        user.setFirstName("Ada");
        user.setLastName("Lovelace");
        user.setPhone("5550100");
        user.setPassword("test-password");

        assertEquals("Ada", user.getFirstName());
        assertEquals("Lovelace", user.getLastName());
        assertEquals("5550100", user.getPhone());
        assertEquals("test-password", user.getPassword());
    }

    @Test
    public void user_canBeSerializedAndRestored() throws Exception {
        User original = new User();
        original.setFirstName("Ada");
        original.setLastName("Lovelace");
        original.setPhone("5550100");
        original.setPassword("test-password");

        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (ObjectOutputStream output = new ObjectOutputStream(bytes)) {
            output.writeObject(original);
        }

        User restored;
        try (ObjectInputStream input =
                     new ObjectInputStream(new ByteArrayInputStream(bytes.toByteArray()))) {
            restored = (User) input.readObject();
        }

        assertEquals(original.getFirstName(), restored.getFirstName());
        assertEquals(original.getLastName(), restored.getLastName());
        assertEquals(original.getPhone(), restored.getPhone());
        assertEquals(original.getPassword(), restored.getPassword());
    }
}