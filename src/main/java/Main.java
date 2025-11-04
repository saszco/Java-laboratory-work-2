import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class Main {
    public static void main(String[] args) {

        Person original = new Person("Корольчук", "Олександр", 19);

        Gson gson = new GsonBuilder()
                .serializeNulls()
                .setPrettyPrinting()
                .create();
        String json = gson.toJson(original);

        Person restored = gson.fromJson(json, Person.class);

        boolean equals = original.equals(restored);

        System.out.println("Оригінал:  " + original);
        System.out.println("JSON:\n" + json);
        System.out.println("Відновлено: " + restored);
        System.out.println("original.equals(restored) = " + equals);
    }
}
