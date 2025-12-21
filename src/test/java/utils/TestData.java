package utils;

public class TestData {

    DataGenerator dataGenerator = new DataGenerator();

    private final String firstName = dataGenerator.setFirstName();
    private final String lastname = dataGenerator.setLastName();
    private final String email = dataGenerator.setUserEmail();
    private final String address = dataGenerator.setAddress();
    private final String number = dataGenerator.setNumber();
    private final String fullName = String.format("%s %s", firstName, lastname);
    private final String gender = dataGenerator.setGender();
    private final String day = dataGenerator.dayNumber();

    public String getFirstName() {
        return firstName;
    }

    public String getLastname() {
        return lastname;
    }

    public String getEmail() {
        return email;
    }

    public String getAddress() {
        return address;
    }

    public String getNumber() {
        return number;
    }

    public String getFullName() {
        return fullName;
    }

    public String getGender() {
        return gender;
    }

    public String getDay() {
        return day;
    }

    public String getMonth() {
        return month;
    }

    public String getYear() {
        return year;
    }

    public int getState() {
        return state;
    }

    public int getCity() {
        return city;
    }

    private final String month = dataGenerator.month();
    private final String year = dataGenerator.year(1950, 2000);
    private final int state = dataGenerator.stateNumber();
    private final int city = dataGenerator.cityNumber();


}
