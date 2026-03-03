package patterns;

import enumeration.LangType;
import model.Language;
import model.impl.Chinese;
import model.impl.English;
import model.impl.Japanese;

import java.util.Map;
import java.util.function.Supplier;

import static enumeration.LangType.*;

public class LanguageFactory {
    private static Map<LangType, Supplier<Language>> languages = Map.of(
            ENGLISH, English::new,
            JAPANESE, Japanese::new,
            CHINESE, Chinese::new
    );

    public static Language create(LangType langType) {
        return languages.get(langType).get();
    }
}
