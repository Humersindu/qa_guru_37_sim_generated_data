package pages.component;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;

public class CalendarComponent {

    private final SelenideElement monthSelector = $(".react-datepicker__month-select"),
                                  yearSelector = $(".react-datepicker__year-select");

    private final String outsideMonthFeature = ":not(.react-datepicker__day--outside-month)",
                         daySelector = ".react-datepicker__day--0";

    public void setDate(String day, String month, String year) {
        monthSelector.selectOption(month);
        yearSelector.selectOption(year);
        validatedDay(day).click();
    }

    private SelenideElement validatedDay (String day) {
        String converseDay = String.format("%02d", Integer.parseInt(day));
        return $(String.format(daySelector+ converseDay + outsideMonthFeature));
    }
}
