package model.impl;

import model.LanguageAbstract;

public class Chinese extends LanguageAbstract {
    @Override
    public String greet() {
        return "Ni hao";
    }
}
