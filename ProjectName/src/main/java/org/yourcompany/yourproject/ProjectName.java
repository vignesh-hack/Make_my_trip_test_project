/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package org.yourcompany.yourproject;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

/**
 *
 * @author mamir
 */
public class ProjectName {
public static WebElement element;
public static List<WebElement> elements;

    public static void main(String[] args) throws InterruptedException {
        
        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

         JavascriptExecutor js = (JavascriptExecutor) driver;

        String fromCity = "Bengaluru";
        String toCity = "Chennai";
        int adultCount = 2;
        int childCount = 1;
        int infantCount = 1;
            driver.get("https://www.makemytrip.com/flights/");
            // wait.until(webDriver -> ((JavascriptExecutor) webDriver)
            //     .executeScript("return document.readyState")
            //     .toString()
            //     .equals("complete"));

            System.out.println("Page title: " + driver.getTitle());
            Actions actions = new Actions(driver); 
            
                WebElement modalClose = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//span[@data-cy='closeModal']")));
                modalClose.click();
                System.out.println("Closed modal popup.");           
                Thread.sleep(3000);
                try{
                WebElement toolTipInfo = driver.findElement(By.xpath("//div[@class='tooltipInfo']"));
                if(toolTipInfo.isDisplayed())
                {
                 WebElement fullPageElment= driver.findElement(By.xpath("//span[@class='coachmark']"));
                 
                actions.moveToElement(fullPageElment).click().perform();
                }}
                catch(Exception e){
                    System.out.println("Tooltip not found");
                }
                element = driver.findElement(By.xpath("//label[@for='fromCity']"));
                 element.click();
                 Thread.sleep(2000);
                  WebElement cityElement = driver.findElement(By.xpath("//input[@placeholder='From' and @type='text']"));
                 cityElement.sendKeys(fromCity);
                    Thread.sleep(2000);


                                   
                elements= driver.findElements(By.xpath("//ul[@role='listbox']//li"));
                for(WebElement e:elements){
                    
                    if(e.getText().toLowerCase().contains(fromCity.toLowerCase())) {
                        e.click();
                        break;
                    }}


                    element = driver.findElement(By.xpath("//label[@for='toCity']"));
                 element.click();
                 Thread.sleep(2000);
                   cityElement = driver.findElement(By.xpath("//input[@placeholder='To' and @type='text']"));
                 cityElement.sendKeys(toCity);
                    Thread.sleep(2000);


                                   
                elements= driver.findElements(By.xpath("//ul[@role='listbox']//li"));
                for(WebElement e:elements){
                    
                    if(e.getText().toLowerCase().contains(toCity.toLowerCase())) {
                        e.click();
                        break;
                    }}

                     LocalDate today = LocalDate.now();
                     DateTimeFormatter customFormat = DateTimeFormatter.ofPattern("dd-MM-yyyy");
                     String dateToSend = today.format(customFormat);
                     System.out.println("Date to send: " + dateToSend);

                     element = driver.findElement(By.xpath("//label[@for='departure']"));
                     js.executeScript("arguments[0].click();", element);

                      int flag = 0;
                    String dateToSelect = "10th December 2026";
                    String[] dateToSelectArr = dateToSelect.split(" ");

                     while(flag == 0)
                     {
                        elements = driver.findElements(By.xpath("//div[@class='DayPicker-Month']//div[@class='DayPicker-Caption']"));
                        for(WebElement e:elements){
                            System.out.println("Month text: " + e.getText());
                            if(e.getText().contains(dateToSelectArr[1]+" "+dateToSelectArr[2])){
                                flag = 1;
                                break;
                            }
                        }
                        if(flag == 0){
                            driver.findElement(By.xpath("//span[@aria-label='Next Month']")).click();
                            Thread.sleep(1000);
                        }
                        }
                       String date=dateToSelectArr[1].substring(0, 3)+" "+dateToSelectArr[0].replaceAll("[^0-9]", "")+" "+dateToSelectArr[2];
                       element = driver.findElement(By.xpath("//div[contains(@aria-label, '"+ date +"')]"));
                       js.executeScript("arguments[0].click();", element);
                       Thread.sleep(1000);
                        

                        driver.findElement(By.xpath("//label[@for='travellers']")).click();
                        Thread.sleep(1000);


                         driver.findElement(By.xpath("//li[@data-cy='adults-" + adultCount + "']")).click();
                          Thread.sleep(1000);
                         driver.findElement(By.xpath("//li[@data-cy='children-" + childCount + "']")).click(); 
                          Thread.sleep(1000);
                         driver.findElement(By.xpath("//li[@data-cy='infants-" + infantCount + "']")).click();
                          Thread.sleep(1000);
                         driver.findElement(By.xpath("//button[@data-cy='travellerApplyBtn']")).click();
                          Thread.sleep(3000);

                        WebElement submitButton = driver.findElement(By.xpath("//p[@data-cy='submit']//a"));
                        submitButton.click();
                        driver.close();

    }
}
                    //   elements = driver.findElements(By.xpath("//div[@class='DayPicker-Month']//div[@class='DayPicker-Caption']"));

                    //   for(WebElement e:elements){
                    
                    //     System.out.println("Month text: " + e.getText());
                    // }
                    //  driver.findElement(By.xpath("//div[contains(@aria-label, 'Aug 31 2026')]")).click();
   