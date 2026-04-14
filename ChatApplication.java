import java.util.Scanner;
import java.util.regex.Pattern;

public class ChatApplication {
 
    //This class is for the user of this app and their information.
    
    static class User {
        String username;
        String password;
        String cellNumber;
        User(String username, String password, String cellphoneNumber){
            this.username=username;
            this.password=password;
            }
    }
    
    //Checks if the username is suitable
    //Should have an underscore and not exceed 5 characters
    
public static boolean checkUsername(String username){
    return username.contains("_")&& username.length()<=5;
            
}

    //Checks if the password is suitable
    //Should have at least 8 characters, have a capital letter, a number and special character

public static boolean checkPassword(String password){
    boolean length=password.length()>=8;
    boolean capital=Pattern.compile("[A-Z]").matcher(password).find();
    boolean number=Pattern.compile("[0-9]").matcher(password).find();
    boolean special=Pattern.compile("[^a-zA-Z0-9]").matcher(password).find();
    
    return length && capital && number&& special;
    
}
            
    //Checks if the phone number is inputted correctly
    //It should start with the international country code and not exceed 10 digits 

public static boolean checkcellNumber(String cellNumber){
    return cellNumber.startsWith("27")&& cellNumber.length()<=12; //the code "27" represents South Africa
}

//Login

public static boolean loginUser(User user, String username, String password){
    return user.username.equals(username)&& user.password.equals(password);
}

public static void main(String[] args) {
    Scanner sc;
        sc = new Scanner(System.in);
    
    //Registration process
    
    System.out.println("===Registration===");
    System.out.print("Enter username");
    
    String username=sc.nextLine();
     
    if (checkUsername(username)){
        System.out.println("Username successfully captured.");
    } else{
        //If the info is incorrect you cannot proceed
        
        System.out.println("Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters long.");
        return;
    }
    
    System.out.print("Enter password:");
    String password=sc.nextLine();
    
    if (checkPassword(password)){
        System.out.println("Password successfully captured.");
    } else{
        System.out.println("Password is not correctly formated please ensure that your password contains at least 8 characters, a capital letter, a number, and a special character.");
        return;
    }
    
    System.out.println("Enter your cellphone number with the country code:");
    String cellNumber=sc.nextLine();
    
    if (checkcellNumber(cellNumber)){
        System.out.println("Cell phone number successfully added");
    }else{
        System.out.println("Cell phone number incorrectly formatted or does not contain international code.");
        return;
    }
    
    //After successful registration
    
    User registeredUser=new User(username,password,cellNumber);
    
    //Login process
    
    System.out.println("\n===Login===");
    System.out.print("Enter username:");
    String loginUsername=sc.nextLine();
    System.out.print("Enter password:");
    String loginPassword=sc.nextLine();
    
    if (loginUser(registeredUser,loginUsername,loginPassword)){
        System.out.println("Welcome" + registeredUser.username + ", it’s great to see you again.");
    }else{
        System.out.println("The entered username and password are invalid/incorrect, please try again.");
    }
    
    sc.close();
}

 //Oracle (n.d.) Class String (Java SE 8). Oracle Documentation. Available at: https://docs.oracle.com/javase/8/docs/api/java/lang/String.html * Cellphone Number Validation (String API methods)*

//Bloch, J. (2008) Effective Java. 2nd edn. Addison-Wesley. *Username Validation*

//Gosling J.Class Object (Java SE 8). Oracle Documentation. Available at: https://docs.oracle.com/javase/8/docs/api/java/lang/Object.html *Login Verification*

//Spenser H. lass Pattern (Java SE 8). Oracle Documentation. Available at: https://docs.oracle.com/javase/8/docs/api/java/util/regex/Pattern.html *Password Validation*

}
    
    
