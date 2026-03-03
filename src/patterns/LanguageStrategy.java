package patterns;

import model.Language;

public class LanguageStrategy {
    public static String greets(Language language) {
        return language.greet();
    }
}
