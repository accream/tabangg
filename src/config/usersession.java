
package config;

public class usersession {
      public static int Id;
    public static String Firstname;
    public static String Lastname;
    public static String Username;
    public static String Role;
    public static String returnPage;
    public static boolean isLoggedIn;

    public static boolean isLoggedIn() {
        
        return Username != null && !Username.trim().isEmpty();
    }
    public static void clear() {
        Id = 0;
        Firstname = null;
        Lastname = null;
        Username = null;
        Role = null;
    }
    
  
}

  
