package util.bean;

import com.opencsv.bean.CsvBindByName;

public class userLoginBean {

    @CsvBindByName(column = "username")
    private String username;

    @CsvBindByName(column = "password")
    private String password;

    @Override
    public String toString() {
        return "userPOJO{" +
                "username='" + username + '\'' +
                ", password='" + password + '\'' +
                '}';
    }
    public userLoginBean() {

    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
