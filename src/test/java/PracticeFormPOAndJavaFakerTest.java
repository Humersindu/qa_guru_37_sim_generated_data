import org.junit.jupiter.api.Test;
import pages.PracticeFormPage;
import utils.TestData;

import static utils.Constant.*;

public class PracticeFormPOAndJavaFakerTest extends BaseTest{

    PracticeFormPage practiceFormPage = new PracticeFormPage();
    TestData data = new TestData();

    /**
     * Тест проверки заполнения всех полей и отправки формы
     */
    @Test
    void allFieldsFillingPositiveTest () {
        practiceFormPage.openPage()
                .deleteBanner()
                //Заполнение форм
                .setFirstName(data.getFirstName())
                .setLastName(data.getLastname())
                .setUserEmail(data.getEmail())
                .setGender(data.getGender())
                .setUserNumber(data.getNumber())
                .setDateOfBirth(data.getDay(), data.getMonth(), data.getYear())
                .setSubjects(SUBJECTS)
                .setHobbies()
                .uploadFile(PICTURE_PATH)
                .setAddress(data.getAddress())
                .setState(data.getState())
                .setCity(data.getCity())

                .submitClick()

                //Проверки
                .successSubmitCheck(TABLE_RESULT_BANNER)
                .checkResult(TABLE_RESULT_NAME, data.getFullName())
                .checkResult(TABLE_RESULT_EMAIL, data.getEmail())
                .checkResult(TABLE_RESULT_GENDER, data.getGender())
                .checkResult(TABLE_RESULT_MOBILE, data.getNumber())
                .checkResult(TABLE_RESULT_ADDRESS, data.getAddress());

        System.out.println("Позитивный тест на проверку отправки формы по всем полям пройден");
    }

    /**
     *  Тест проверки заполнения обязательных полей и отправки формы
     */
    @Test
    void requiredFieldsFillingPositiveTest () {
        practiceFormPage.openPage()
                .deleteBanner()
                //Заполнение форм
                .setFirstName(data.getFirstName())
                .setLastName(data.getLastname())
                .setGender(data.getGender())
                .setUserNumber(data.getNumber())
                .setDateOfBirth(data.getDay(), data.getMonth(), data.getYear())

                .submitClick()

                //Проверки
                .successSubmitCheck(TABLE_RESULT_BANNER)
                .checkResult(TABLE_RESULT_NAME, data.getFullName())
                .checkResult(TABLE_RESULT_GENDER, data.getGender())
                .checkResult(TABLE_RESULT_MOBILE, data.getNumber());

        System.out.println("Позитивный тест на проверку отправки формы по обязательным полям пройден");
    }

    /**
     * Тест проверки отправки пустой формы и работы валидации
     */
    @Test
    void fillFieldsNegativeTest () {
        practiceFormPage.openPage()

                //Отправка формы без заполнения полей
                .submitClick()

                //Проверка активации валидации на форме
                .emptyFieldsSubmitCheck();

        System.out.println("негативный тест на проверку отправки формы с пустыми полями пройден");
    }
}
