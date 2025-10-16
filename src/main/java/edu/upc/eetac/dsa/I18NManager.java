package edu.upc.eetac.dsa;

import java.text.MessageFormat;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.ResourceBundle;

public class I18NManager {
    private static I18NManager instance;

    public static I18NManager getInstance() {
        if (instance == null) {
            instance = new I18NManager();
        }
        return instance;
    }

    public void clear() {
        I18NManager.instance  = null;
    }

    public String getText(String language, String line) {
        Locale locale = new Locale(language);
        ResourceBundle.Control control = ResourceBundle.Control.getNoFallbackControl(ResourceBundle.Control.FORMAT_DEFAULT);
        ResourceBundle bundle = ResourceBundle.getBundle("messages", locale, control);
        String welcomeMessage = bundle.getString(line);
        return welcomeMessage;
    }
}
