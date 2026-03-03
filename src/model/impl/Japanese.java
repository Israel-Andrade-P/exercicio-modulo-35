package model.impl;

import model.LanguageAbstract;

public class Japanese extends LanguageAbstract {
    @Override
    public String greet() {
        return "Konnichiwa";
    }
}
