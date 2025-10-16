package edu.upc.eetac.dsa;

import java.text.MessageFormat;
import java.util.Locale;
import java.util.ResourceBundle;

public class main {
    public static void main(String[] args) {
        //Crear un usuario
        User user = new User("1", "Toni");

        //Guardar en singleton
        Singleton singleton1 = Singleton.getInstance();
        singleton1.setUser(user);


        //I18N
        Locale locale = new Locale("es", "ES");
        ResourceBundle bundle = ResourceBundle.getBundle("messages", locale);

        //Juntar y escribr en la pantalla
        String welcomeMessage = bundle.getString("l1");
        String formatted = MessageFormat.format(welcomeMessage, Singleton.getInstance().getUserName());

        System.out.println(formatted);
    }
}
