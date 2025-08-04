package com.saucedemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.util.HashMap;

public class ShoppingCartVerification {

    WebDriver driver;
    String BaseURL = "https://www.saucedemo.com/";

    @BeforeTest
    public void beforeTest() {

        // This code section was used to handle the "Chrome bowser created Save password Pop-Up"
        ChromeOptions options = new ChromeOptions();
        HashMap<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);

        options.setExperimentalOption("prefs", prefs);

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(BaseURL);
    }

    @Test(priority = 1)
    public void getTitle() {
        System.out.println("The title of the web page is: " + driver.getTitle());
    }

    @Test(priority = 2)
    public void userLogin() throws InterruptedException {

        Thread.sleep(2000);

        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.name("login-button")).click();

        Thread.sleep(3000);
    }

    @Test(priority = 3)
    public void menuButtonVerification() throws InterruptedException {

        //Verify the User is in the Products Page
        String currentUrl = driver.getCurrentUrl();
        if (currentUrl.equals("https://www.saucedemo.com/inventory.html")){
            System.out.println("This is the Products Page");
        }else {
            System.out.println("Login failed or incorrect page loaded");
        }
        Thread.sleep(5000);
        //Menu button verification
        WebElement menu_button = driver.findElement(By.id("react-burger-menu-btn"));
        if (menu_button.isDisplayed() && menu_button.isEnabled()) {
            System.out.println("The Menu button is displayed and enabled");
            menu_button.click();

            Thread.sleep(5000);
        }else {
            System.out.println("Menu button not found");
        }
        WebElement close_button = driver.findElement(By.id("react-burger-cross-btn")); // Close button click
        close_button.click();

    }

    @Test(priority = 4)
    public void itemOneVerification() throws InterruptedException{

        WebElement item1_name = driver.findElement(By.xpath("//*[@id=\"item_0_title_link\"]/div"));
        WebElement item1_image = driver.findElement(By.xpath("//*[@id=\"item_0_img_link\"]/img"));
        WebElement item1_description = driver.findElement(By.xpath("//*[@id=\"item_0_title_link\"]/div"));
        WebElement item1_price = driver.findElement(By.xpath("//*[@id=\"inventory_container\"]/div/div[2]/div[2]/div[2]/div"));
        WebElement item1_addToCart_button = driver.findElement(By.xpath("//*[@id=\"add-to-cart-sauce-labs-bike-light\"]"));

        //Verify the price start with the $ Symbol
        String price_text1 = item1_price.getText();
        if(price_text1.startsWith("$")){
            System.out.println("Price is displayed correctly with the '$' symbol: " + price_text1);
        }else{
            System.out.println("Price is missing '$' symbol");
        }

        // Verify is one of the element is missing from the UI for Item 1
        if (!item1_name.isDisplayed() || !item1_image.isDisplayed() || !item1_description.isDisplayed() || !item1_price.isDisplayed() || !item1_addToCart_button.isDisplayed()){
            System.out.println("One of the Item from 'Sauce Labs Bike Light' is NOT displayed");
        }else {
            System.out.println("All the attributes of the 'Sauce Labs Bike Light' is displayed as expected in the UI");
        }

        //Add to cart button click
        item1_addToCart_button.click();

        Thread.sleep(2000); //putting a wait until Button update to Remove in the UI

        //Locate the Updated Remove button after - button click
        WebElement item2_remove_button = driver.findElement(By.xpath("//*[@id=\"remove-sauce-labs-bike-light\"]"));
        String button_text1 = item2_remove_button.getText();

        if (button_text1.contains("Remove")){
            System.out.println("Add to Cart button UI changes to 'Remove' after clicking, Functionality VERIFIED !!!");
        }else{
            System.out.println("Add to Cart button UI did not changes to 'Remove' after clicking: " + button_text1);
        }

    }

    @Test(priority = 5)
    public void itemTwoVerification()  throws InterruptedException{

        WebElement item2_name = driver.findElement(By.xpath("//*[@id=\"item_1_title_link\"]/div"));
        WebElement item2_image = driver.findElement(By.xpath("//*[@id=\"item_1_img_link\"]/img"));
        WebElement item2_description= driver.findElement(By.xpath("//*[@id=\"inventory_container\"]/div/div[3]/div[2]/div[1]/div"));
        WebElement item2_price = driver.findElement(By.xpath("//*[@id=\"inventory_container\"]/div/div[3]/div[2]/div[2]/div"));
        WebElement item2_addToCart_button = driver.findElement(By.xpath("//*[@id=\"add-to-cart-sauce-labs-bolt-t-shirt\"]"));

        //Verify the price start with the $ Symbol
        String price_text2 = item2_price.getText();
        if(price_text2.startsWith("$")){
            System.out.println("Price is displayed correctly with the '$' symbol: " + price_text2);
        }else{
            System.out.println("Price is missing '$' symbol");
        }

        // Verify is one of the element is missing from the UI for Item 2
        if (!item2_name.isDisplayed() || !item2_image.isDisplayed() ||  !item2_price.isDisplayed() || !item2_description.isDisplayed() || !item2_addToCart_button.isDisplayed()){
            System.out.println("One of the Item from 'Sauce Labs Bolt T-Shirt' is NOT displayed");
        }else {
            System.out.println("All the attributes of the 'Sauce Labs Bolt T-Shirt' is displayed as expected in the UI");
        }

        //Add to cart button click
        item2_addToCart_button.click();

        Thread.sleep(2000); //putting a wait until Button update to Remove in the UI

        //Locate the Updated Remove button after - button click
        WebElement item2_remove_button = driver.findElement(By.xpath("//*[@id=\"remove-sauce-labs-bolt-t-shirt\"]"));
        String button_text1 = item2_remove_button.getText();

        if (button_text1.contains("Remove")){
            System.out.println("Add to Cart button UI changes to 'Remove' after clicking, Functionality VERIFIED !!!");
        }else{
            System.out.println("Add to Cart button UI did not changes to 'Remove' after clicking: " + button_text1);
        }

    }

    @Test(priority = 6)
    public void yourCartPage() throws InterruptedException{

        WebElement cart_icon = driver.findElement(By.className("shopping_cart_link"));
        cart_icon.click();

        //Verify that the User is in the Products Page
        String currentUrl_cart = driver.getCurrentUrl();
        if (currentUrl_cart.equals("https://www.saucedemo.com/cart.html")){
            System.out.println("This is the Your Cart Page");
        }else {
            System.out.println("User is not navigated to the Cart page");
        }

        WebElement item3_name = driver.findElement(By.xpath("//*[@id=\"item_0_title_link\"]/div"));
        WebElement item4_name = driver.findElement(By.xpath("//*[@id=\"item_1_title_link\"]/div"));

        if (item3_name.isDisplayed() && item4_name.isDisplayed()){
            System.out.println("The 'Sauce Labs Bike Light' and 'Sauce Labs Bolt T-Shirt' correctly added to the Cart ");
        }else {
            System.out.println("The Selected Items are not added to the Cart correctly");
        }

        WebElement checkout_Button = driver.findElement(By.id("checkout")); //Check out button verification and click
        checkout_Button.click();

        Thread.sleep(2000); // wait for Checkout: Your Information page loading
    }

    @Test(priority = 7)
    public void checkoutPageInvalidScenario() throws InterruptedException{

        //Verify that the User is in the Checkout Page
        String currentUrl_checkout = driver.getCurrentUrl();
        if (currentUrl_checkout.equals("https://www.saucedemo.com/checkout-step-one.html")){
            System.out.println("This is the Checkout Page");
        }else {
            System.out.println("User is not navigated to the Checkout page");
        }

        driver.findElement(By.id("first-name")).sendKeys("shiran");
        driver.findElement(By.id("last-name")).sendKeys("Karunasena");
        driver.findElement(By.name("continue")).click();

        Thread.sleep(2000);

        WebElement error_message_postalCode = driver.findElement(By.xpath("//*[@id=\"checkout_info_container\"]/div/form/div[1]/div[4]"));
        WebElement continue_button = driver.findElement(By.name("continue"));

        if (error_message_postalCode.isDisplayed() && error_message_postalCode.isEnabled()){
            System.out.println("User Cannot Proceed: " + error_message_postalCode.getText());
        }else {
            continue_button.click();
        }
    }

    @Test(priority = 8)
    public void checkoutPageValidScenario() throws InterruptedException{

        driver.navigate().refresh(); // Refresh the page after the error message related to Postal Code

        driver.findElement(By.id("first-name")).sendKeys("shiran");
        driver.findElement(By.id("last-name")).sendKeys("Karunasena");
        driver.findElement(By.name("postalCode")).sendKeys("10115");
        driver.findElement(By.name("continue")).click();

        Thread.sleep(2000);

    }

    @Test(dependsOnMethods = "checkoutPageValidScenario") // Use the depends on TestNG attribute
    public void overViewPage(){

        //Verify that the User is in the Overview Page
        String currentUrl_checkout = driver.getCurrentUrl();
        if (currentUrl_checkout.equals("https://www.saucedemo.com/checkout-step-two.html")){
            System.out.println("This is the Overview Page");
        }else {
            System.out.println("User is not navigated to the Overview page");
        }

        //Verify Payment & Shipping information
        WebElement payment_info = driver.findElement(By.xpath("//*[@id=\"checkout_summary_container\"]/div/div[2]/div[2]"));
        WebElement shipping_info = driver.findElement(By.xpath("//*[@id=\"checkout_summary_container\"]/div/div[2]/div[4]"));
        if(payment_info.isEnabled() && shipping_info.isEnabled()){
            System.out.println("The Payment information: " + payment_info.getText());
            System.out.println("The Shipping Information: " + shipping_info.getText());
        }else {
            System.out.println("Payment and Shipping information is Missing");
        }
        System.out.println("==============================================="); // Separate console logs for visibility

        //Total Price Calculation
        WebElement bikeLight_element = driver.findElement(By.xpath("//*[@id=\"checkout_summary_container\"]/div/div[1]/div[3]/div[2]/div[2]/div"));
        String bikeLight_text = bikeLight_element.getText().replace("$", ""); // removing the $ Symbol
        double bikeLight_price = Double.parseDouble(bikeLight_text);
        System.out.println("Bike Light Price = $" + bikeLight_price );

        WebElement boltTShirt_element = driver.findElement(By.xpath("//*[@id=\"checkout_summary_container\"]/div/div[1]/div[4]/div[2]/div[2]/div"));
        String boltTShirt_text = boltTShirt_element.getText().replace("$", ""); // removing the $ Symbol
        double boltTShirt_price = Double.parseDouble(boltTShirt_text);
        System.out.println("Bolt T-Shirt Price = $" + boltTShirt_price);

        //tax
        WebElement tax_element = driver.findElement(By.className("summary_tax_label"));
        String tax_text = tax_element.getText().replace("Tax: $", "").trim();  // Remove label and dollar sign
        double tax = Double.parseDouble(tax_text);
        System.out.println("Tax: $" + tax);

        double totalPrice = bikeLight_price + boltTShirt_price;
        double expected_totalPrice = totalPrice + tax;
        //Expected Total Price Calculation
        System.out.println(" Expected Total (items + tax): $" + String.format("%.2f", expected_totalPrice)); // creates a formatted string using a format - %.2f

        //
        WebElement finish_button = driver.findElement(By.name("finish"));
        finish_button.click();
    }

    @Test(dependsOnMethods = "overViewPage")
    public void checkoutCompletePage(){

        String currentUrl_complete = driver.getCurrentUrl();
        if (currentUrl_complete.equals("https://www.saucedemo.com/checkout-complete.html")){
            System.out.println("This is the Checkout: Complete Page");
        }else {
            System.out.println("User is not navigated to the  Checkout: Complete page");
       }

        WebElement final_message = driver.findElement(By.xpath("//*[@id=\"checkout_complete_container\"]/h2"));
        if(final_message.isDisplayed()){
            System.out.println("The Order Complete message displayed as: " + final_message.getText());
        }else{
            System.out.println("Order Process is NOT completed");
        }

        WebElement backHome_button = driver.findElement(By.name("back-to-products"));
        backHome_button.click();

    }

    @Test(dependsOnMethods ="checkoutCompletePage")
    public void logOut() throws InterruptedException{
        WebElement menu_button = driver.findElement(By.id("react-burger-menu-btn"));
        WebElement logOut_button = driver.findElement(By.id("logout_sidebar_link"));
        menu_button.click();
        Thread.sleep(3000);
        logOut_button.click();
    }

    @AfterTest
    public void tearDown(){
        if(driver != null){
          driver.quit(); // Closes all browser windows and safely ends the WebDriver session
            System.out.println("Browser closed successfully after tests");
        } else {
            System.out.println("NO browser session to close");
        }

    }


}
