package com.wipro.capstone.pages;

import org.openqa.selenium.By;

public class CheckoutPage extends BasePage {

    private final By firstName = By.id("first-name");
    private final By lastName = By.id("last-name");
    private final By postalCode = By.id("postal-code");
    private final By continueButton = By.id("continue");
    private final By finishButton = By.id("finish");
    private final By completeHeader = By.className("complete-header");

    public void enterDetails(String first, String last, String zip) {
        type(firstName, first);
        type(lastName, last);
        type(postalCode, zip);
        click(continueButton);
    }

    public void finishOrder() {
        click(finishButton);
    }

    public String getConfirmationMessage() {
        return getText(completeHeader);
    }
}
