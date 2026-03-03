package patterns;

import enumeration.LangType;
import model.Language;
import model.LanguageAbstract;

public class LanguageBuilder {
    private String name;
    private Integer tones;
    private String writing;
    private String region;
    private Long spokenCount;

    public static LanguageBuilder builder() {
        return new LanguageBuilder();
    }

    public LanguageBuilder name(String name) {
        this.name = name;
        return this;
    }

    public LanguageBuilder tones(Integer tones) {
        this.tones = tones;
        return this;
    }

    public LanguageBuilder writing(String writing) {
        this.writing = writing;
        return this;
    }

    public LanguageBuilder region(String region) {
        this.region = region;
        return this;
    }

    public LanguageBuilder spokenCount(Long spokenCount) {
        this.spokenCount = spokenCount;
        return this;
    }

    public Language build(LangType langType) {
        Language language = LanguageFactory.create(langType);
        if (!(language instanceof LanguageAbstract languageAbstract)) throw new RuntimeException("Gotta be LanguageAbstract type");
        languageAbstract.setName(name);
        languageAbstract.setTones(tones);
        languageAbstract.setWriting(writing);
        languageAbstract.setRegion(region);
        languageAbstract.setSpokenCount(spokenCount);
        return languageAbstract;
    }
}
