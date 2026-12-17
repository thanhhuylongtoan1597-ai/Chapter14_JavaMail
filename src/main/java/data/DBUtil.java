package data;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.HashMap;
import java.util.Map;

public class DBUtil {

    private static final EntityManagerFactory emf = createFactory();

    private static EntityManagerFactory createFactory() {

        Map<String, String> properties = new HashMap<>();

        String host = System.getenv("DB_HOST");
        String database = System.getenv("DB_NAME");
        String username = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");

        String url = "jdbc:postgresql://" + host + ":5432/" + database;

        properties.put("jakarta.persistence.jdbc.url", url);
        properties.put("jakarta.persistence.jdbc.user", username);
        properties.put("jakarta.persistence.jdbc.password", password);

        return Persistence.createEntityManagerFactory(
                "EmailListPU", properties
        );
    }

    public static EntityManagerFactory getEmFactory() {
        return emf;
    }
}
