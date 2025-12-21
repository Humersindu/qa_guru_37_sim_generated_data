package pages.component;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;
import static utils.Constant.CITY_NUMBERS;
import static utils.Constant.DISTRICT_NUMBERS;

public class DropDownComponent {

    private final SelenideElement stateFieldButton = $("#state"),
                                  citySelector = $("#city");

    public void selectState (int stateNumber) {
        stateFieldButton.click();
        $(DISTRICT_NUMBERS.get(stateNumber)).click();
    }

    public void selectCity (int cityNumber) {
        citySelector.click();
        $(CITY_NUMBERS.get(cityNumber)).click();
    }
}
