/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package women__saftey__system;

/**
 *
 * @author PMYLS
 */
import java.io.Serializable ;
public class Guardian implements Serializable {
    private static final long serialVersionUID = 1L; // For serialization
    private String name;
    private String phoneNumber;
    private String username;
    private String password;
    private String role; // "Parent" or "Child"
    private String linkedPhone; // Parent's phone for child, Child's phone for parent

    public Guardian(String name, String phoneNumber, String username, String password, String role, String linkedPhone) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.username = username;
        this.password = password;
        this.role = role;
        this.linkedPhone = linkedPhone;
    }

    // Getters
    public String getname() {
        return name;
    }

    public String getParentphoneNumber() {
        return phoneNumber;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getrole() {
        return role;
    }

  public String getLinkedPhone(){
      
      
        return linkedPhone;
  
  }

    public boolean login(String enteredUsername, String enteredPassword) {
        return this.username.equals(enteredUsername) && this.password.equals(enteredPassword);
    }
}





