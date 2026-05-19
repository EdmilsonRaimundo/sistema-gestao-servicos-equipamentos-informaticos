package ao.com.sistema.dal;

import java.sql.*;

public class ModuloConexao {

//método responsável por estabelecer a conexão com banco
    public static Connection conector() {
        Connection conexao = null;
        //a linha abaixo "chama" o driver
        String driver = "com.mysql.cj.jdbc.Driver";
        //a armazenar informações referente ao banco
        String url = "jdbc:mysql://localhost:3306/sistema";
        String user = "root";
        String password = "";
        //estabelecendo a conexão com o banco de dados
        try {
            Class.forName(driver);
            conexao = DriverManager.getConnection(url, user, password);
            return conexao;
        } catch (Exception e) {
            return null;
        }
    }
}
