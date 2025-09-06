package com.gucci.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

//@AllArgsConstructor
@Getter
public enum Country {
    INDIA("India"),
    USA("United States"),
    CANADA("Canada"),
    AUSTRALIA("Australia"),
    ISRAEL("Israel"),
    NEW_ZEELAND("New Zealand"),
    SINGAPORE("Singapore");


    Country(String country) {
        this.country = country;
    }

    private final String country;

}
