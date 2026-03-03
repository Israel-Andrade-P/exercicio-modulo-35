import enumeration.LangType;
import patterns.LanguageBuilder;
import patterns.LanguageStrategy;

void main() {
    String greeting = LanguageStrategy.greets(
            LanguageBuilder.builder()
            .tones(5)
            .spokenCount(199L)
            .build(LangType.CHINESE)
    );

    IO.println(greeting);
}