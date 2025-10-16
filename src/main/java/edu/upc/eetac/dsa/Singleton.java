package edu.upc.eetac.dsa;

public class Singleton {
    private static Singleton instance;
    private User user;

    private Singleton(){}

    public static Singleton getInstance(){
        if(instance==null){
            instance = new Singleton();
        }
        return instance;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getUserName() {
        return user.getName();
    }
}
