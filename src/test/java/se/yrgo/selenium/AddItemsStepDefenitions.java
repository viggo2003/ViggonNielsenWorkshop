package se.yrgo.selenium;

import static org.junit.jupiter.api.Assertions.assertTrue;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AddItemsStepDefenitions {

    private TodoStartPage startPage;

    @When("the user adds a todo with text {string}")
    public void the_user_adds_a_todo_with_text(String input) {
        startPage = new TodoStartPage(GeneralStepDefinitions.driver);
        startPage.addTodo(input);
    }

    @Then("the todo item list should contain {string}")
    public void the_todo_item_list_should_contain(String itemText) {
        startPage = new TodoStartPage(GeneralStepDefinitions.driver);
        assertTrue(startPage.hasItem(itemText), "Unable to find item " + itemText);
    }
}