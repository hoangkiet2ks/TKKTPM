class ConfigurationManager {
    private static ConfigurationManager instance;
    private String dbHost = "localhost:3306";

    private ConfigurationManager() {}

    public static ConfigurationManager getInstance() {
        if (instance == null) {
            instance = new ConfigurationManager();
        }
        return instance;
    }
    public String getDbHost() { return dbHost; }
}

interface DatabaseConnection { 
    void connect(); 
}

class MySQLConnection implements DatabaseConnection {
    public void connect() { 
        System.out.println("Dang ket noi toi MySQL tai " + ConfigurationManager.getInstance().getDbHost()); 
    }
}

class PostgreSQLConnection implements DatabaseConnection {
    public void connect() { 
        System.out.println("Dang ket noi toi PostgreSQL tai " + ConfigurationManager.getInstance().getDbHost()); 
    }
}

class DatabaseFactory {
    public static DatabaseConnection getConnection(String type) {
        if (type.equalsIgnoreCase("MYSQL")) return new MySQLConnection();
        if (type.equalsIgnoreCase("POSTGRES")) return new PostgreSQLConnection();
        throw new IllegalArgumentException("Loai DB khong duoc ho tro");
    }
}

public class DatabaseConnectionDemo {
    public static void main(String[] args) {
        System.out.println("=== TEST SINGLETON & FACTORY ===");
        DatabaseConnection mysql = DatabaseFactory.getConnection("MYSQL");
        mysql.connect();

        DatabaseConnection pgsql = DatabaseFactory.getConnection("POSTGRES");
        pgsql.connect();
    }
}