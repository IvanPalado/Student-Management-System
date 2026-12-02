package model;

public class User {

    private String first_name;
    private String last_name;
    private String password;
    private String user_name;

    public User(String first_name, String last_name, String password, String user_name) {
        this.first_name = first_name;
        this.last_name = last_name;
        this.password = password;
        this.user_name = user_name;
    }

    // Getters
    public String getFirsName() {
        return first_name;
    }

    public String getLastName() {
        return last_name;
    }

    public String getPassword() {
        return password;
    }

    public String getUserName() {
        return user_name;
    }

    // Setters
    public void setFirstName(String first_name) {
        this.first_name = first_name;
    }

    public void setLastName(String last_name) {
        this.last_name = last_name;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setUserName(String user_name) {
        this.user_name = user_name;
    }
}
