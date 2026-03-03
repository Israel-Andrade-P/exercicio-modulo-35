package model;

public abstract class LanguageAbstract implements Language {
    private String name;
    private Integer tones;
    private String writing;
    private String region;
    private Long spokenCount;

    public LanguageAbstract(String name, Integer tones, String writing, String region, Long spokenCount) {
        this.name = name;
        this.tones = tones;
        this.writing = writing;
        this.region = region;
        this.spokenCount = spokenCount;
    }

    public LanguageAbstract() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getTones() {
        return tones;
    }

    public void setTones(Integer tones) {
        this.tones = tones;
    }

    public String getWriting() {
        return writing;
    }

    public void setWriting(String writing) {
        this.writing = writing;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public Long getSpokenCount() {
        return spokenCount;
    }

    public void setSpokenCount(Long spokenCount) {
        this.spokenCount = spokenCount;
    }
}
