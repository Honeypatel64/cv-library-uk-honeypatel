package uk.co.library.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import uk.co.library.utility.Utility;

public class ResultPage extends Utility {


    @CacheLookup
    @FindBy(css = "//h1[contains(text(),'jobs')]")
    WebElement resultText;



    public void verifyTheResults(String expected){

        verifyText(getTextFromElement(resultText),expected,"message not found");
    }
}


