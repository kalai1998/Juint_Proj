package com.omrbranchjunit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class BaseClass {

	public static WebDriver driver;
    Actions actions;

    public static void quitBrowser() {
       driver.quit();
	}
    public static void closeAllWindows() {
   driver.close();
	}
    
	public static void browserLaunch() {
       driver=new ChromeDriver();
	}
	
	public static void enterApplicationUrl(String url) {
	    driver.get(url);
}

	  public static void maximizeWindow() {
	    driver.manage().window().maximize();
	  }

	  public void sendKeysElement(WebElement element, String data) {
	    element.sendKeys(data);
	  }

	  public void clickElement(WebElement element) {
	    element.click();
	  }
//	  public void clickEnter(WebElement element) {
//       element.c
//	}
	  public void sendKeysElementEnter(WebElement element, String data) {
		    element.sendKeys(data);
		    
		  }

	  public String getApplicationTitle() {
	    String title = driver.getTitle();
	    return title;
	  }

	  public String getApplicationUrl() {
	    String currentUrl = driver.getCurrentUrl();
	    return currentUrl;
	  }

	  public WebElement findLocatorById(String attributeValue) {
	    WebElement element = driver.findElement(By.id(attributeValue));
	    return element;
	  }

	  public WebElement findLocatorByName(String attributeValue) {
	    WebElement element = driver.findElement(By.name(attributeValue));
	    return element;
	  }

	  public WebElement findLocatorByClassName(String attributeValue) {
	    WebElement element = driver.findElement(By.className(attributeValue));
	    return element;
	  }

	  public WebElement findLocatorByXpath(String exp) {
	    WebElement element = driver.findElement(By.xpath(exp));
	    return element;
	  }

	  public boolean isDisplayedElement(WebElement element) {
	    boolean displayed = element.isDisplayed();
	    return displayed;
	  }

	  public boolean isEnabledElement(WebElement element) {
	    boolean enabled = element.isEnabled();
	    return enabled;
	  }

	  public boolean isSelectedElement(WebElement element) {
	    boolean selected = element.isSelected();
	    return selected;
	  }

	  public void clearTextBox(WebElement element) {
	    element.clear();
	  }

	  public String getTextElement(WebElement element) {
	    String text = element.getText();
	    return text;
	  }

	  public String getDomPropertyElement(WebElement element, String attributeName) {
	    String domProperty = element.getDomProperty(attributeName);
	    return domProperty;
	  }
//Practicing any five methods()
	  //To verify get the text from WebPage
	  
//	  public String getTextElement(String attributeValue) {
//      String text = driver.findElement(By.id("home")).getText();
//      return text;
//	}
	  //Clear textbox
	  public void textBoxClick(WebElement element) {
		  element.click();
	}
	  //alert().accept 
	  public void alertAccept() {
       driver.switchTo().alert().accept();
	}
	  //alert().dismiss()
	  public void alertDismiss() {
		  driver.switchTo().alert().dismiss();
	  }
	  //dropdown selectvisibleText
              public void selectvisibleText(WebElement element,String text) {
            	  Select s=new Select(element);
            	  s.selectByVisibleText(text);
            	  }
     //FirstSelectedOption
              public String getFirstSelectedOption(WebElement element) {
               Select s=new Select(element);
               String text = s.getFirstSelectedOption().getText();
               return text;
			}
              //switchTo(id)
              public void switchToFrameById(String id) {
                  driver.switchTo().frame(id);
                  }
              //switchTo(index)
              public void switchToFrameBYIndex(int index) {
                 driver.switchTo().frame(1);
			}
              //switchToFrameByname()
              public void switchToFram(String name) {
               driver.switchTo().frame(name);
			}
              //Navigate
              public void toNavigate() {
                driver.navigate().to("https://www.google.com/");
			}
              //navigate to forward
              public void toForward() {
                driver.navigate().forward();
			}
              //navigate to backward
              public void toBackward() {
                driver.navigate().back();
			}
              //to refresh
              public void toRefresh() {
            	  driver.navigate().refresh();
			}
              //MouseoverActions to perform()
              public WebElement mouseoverAction(String attributeValue) {
              WebElement element = driver.findElement(By.id(attributeValue));
              actions.moveToElement(element).perform();
              return element;
              }
              //right click
              public WebElement rightClickAction(String attributValue) {
               WebElement element = driver.findElement(By.id(attributValue));
               actions.contextClick(element).perform();
               return element;
			}

              private void projJunit() {
				// TODO Auto-generated method stub

			}
              private void mergeToMaster() {
				// TODO Auto-generated method stub

			}
             private void geminiIsthere() {
				// TODO Auto-generated method stub

			}
            private void processUserData() {
				// TODO Auto-generated method stub

            }

             private void goodsoulGemini() {
				// TODO Auto-generated method stub

			}


}
