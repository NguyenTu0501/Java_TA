package B9.dao;

import B9.entity.Account;
import config.Database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AuthDAO {

    public static boolean register(Account account){
        String query = "INSERT INTO accounts (username, password, first_name, last_name) " +
                        "VALUES (?, ?, ?, ?)";
        Object[] params = {
                account.getUsername(),
                account.getPassword(),
                account.getFirstName(),
                account.getLastName()
        };

        try(Connection connection = Database.getConnection()){
            PreparedStatement statement = Database.createPreparedStateMent(
                    query,connection,params
            );
            int rowAffected = statement.executeUpdate();

            // Success = 1
            // Fail = 0

            return rowAffected != 0;

        }
        catch (SQLException ex){
            System.err.println("Database error: " + ex.getMessage());
            return false;
        }
    }

    public static Account login(String username, String password){
        String query = "SELECT * FROM accounts WHERE username = ? AND password = ?";
        Object[] params = {
                username,
                password
        };

        try(Connection connection = Database.getConnection()){
            PreparedStatement statement = Database.createPreparedStateMent(
                    query,connection,params
            );
            ResultSet resultSet = statement.executeQuery();

            if(resultSet.next()){
                return new Account(
                        resultSet.getInt(1),
                        resultSet.getString(2),
                        resultSet.getString(3),
                        resultSet.getString(4),
                        resultSet.getString(5)
                );
            }
            else{
                return null;
            }
        }
        catch (SQLException ex){
            System.err.println("Database error: " + ex.getMessage());
            return null;
        }
    }
}
