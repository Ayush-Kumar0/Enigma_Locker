package com.application.config;

import java.sql.ResultSet;
import java.sql.SQLException;
import org.mindrot.jbcrypt.BCrypt;

public class LockscreenHandler
{
    private static String appPasswordHash;
    static {
        appPasswordHash=loadAppPasswordHash();
    }

    public static boolean isPasswordSet() {
        return appPasswordHash != null && !appPasswordHash.isBlank();
    }
    public static boolean verifyPassword(String pass) {
        return appPasswordHash != null && BCrypt.checkpw(pass, appPasswordHash);
    }
    public static void reloadAppPassword() {
        appPasswordHash=loadAppPasswordHash();
    }
    private static String loadAppPasswordHash() {
        String query="SELECT * FROM credentials WHERE c_key='password'";
        ResultSet resultSet=DatabaseHandler.executeQuery(query);
        try {
            if(resultSet==null)
                return null;
            if(resultSet.next()) {
                String val = resultSet.getString("c_value");
                resultSet.close();
                if(val.isBlank())
                    return null;
                else
                    return val;
            } else {
                resultSet.close();
                return null;
            }
        } catch (SQLException e) {
            return null;
        }
    }
}
