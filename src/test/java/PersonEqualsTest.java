import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PersonEqualsTest {
    @Test
    void equals_roundTripSerialization_works() {
        Person original = new Person("Корольчук", "Олександр", 19);
        Gson gson = new GsonBuilder().create();

        String json = gson.toJson(original);
        Person restored = gson.fromJson(json, Person.class);

        assertEquals(original, restored, "Після серіалізації/десеріалізації об'єкти мають бути рівні");
        assertEquals(original.hashCode(), restored.hashCode(), "Хеш-коди мають збігатися для рівних об'єктів");
    }

    @Test
    void equals_handlesNullsAndDifferentObjects() {
        Person p1 = new Person("Шевченко", "Тарас", 30);
        assertNotEquals(p1, null);
        assertNotEquals(p1, "інший тип");
        assertEquals(p1, p1);
    }
}
