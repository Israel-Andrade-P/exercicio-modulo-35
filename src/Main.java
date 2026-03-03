import enumeration.LangType;
import model.Language;
import patterns.LanguageBuilder;

void main() {
    Language language = LanguageBuilder.builder()
            .tones(5)
            .spokenCount(199L)
            .build(LangType.CHINESE);

    IO.println(language.greet());
}