package utils;

import com.github.javafaker.Faker;

import java.util.Locale;

import static utils.Constant.*;

public class DataGenerator {

    Faker faker = new Faker(new Locale("en-US"));;

    public String setFirstName () {
        return faker.name().firstName();
    }

    public String setLastName () {
        return faker.name().lastName();
    }

    public String setUserEmail () {
        return faker.internet().emailAddress();
    }

    public String setAddress () {
        return faker.address().fullAddress();
    }

    public String setNumber () {

        return faker.phoneNumber().subscriberNumber(10);
    }

    public String setGender () {
        return faker.options().option(GENDERS);
    }

    public String dayNumber () {
        return  String.valueOf(faker.number().numberBetween(1,27));
    }

    public String month () {
        return MONTHS.get(faker.number().numberBetween(0,11));
    }

    public String year (int minYear, int maxYear) {
        return String.valueOf(faker.number().numberBetween(minYear, maxYear));
    }

    public int stateNumber () {
        return faker.number().numberBetween(0,DISTRICT_NUMBERS.size()-1);
    }

    public int cityNumber () {
        return faker.number().numberBetween(0,CITY_NUMBERS.size()-1);
    }

}
