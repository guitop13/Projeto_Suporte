package model;


import java.sql.Connection;
import java.sql.DriverManager;

public class Conexao {
    private static final String URL = "jdbc:mysql://metro.proxy.rlwy.net:24679/railway?useSSL=false&allowPublicKeyRetrieval=true";
    private static final String USER = "root";
    private static final String PASSWORD = "lCEWDurmpfRrpkodtGmCHRtQkjefClhy"; 
    
    public static Connection conectar() throws Exception{
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
