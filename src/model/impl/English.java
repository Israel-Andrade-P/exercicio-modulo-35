package model.impl;

import model.LanguageAbstract;

public class English extends LanguageAbstract {
    @Override
    public String greet() {
        return "Hello";
    }
}
