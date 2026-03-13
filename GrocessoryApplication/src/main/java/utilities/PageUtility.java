package utilities;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class PageUtility {
	private static final JavascriptExecutor JavascriptExecutor = null;
	public void selectDragDropWithValue(WebElement element, String value) {
		Select object=new Select(element);
		object.selectByValue(value);
	}
	public void selectDragDropWithIndex(WebElement element, int  index) {
		Select object=new Select(element);
		object.selectByIndex(index);
	}
	public void selectDragDropWithVisibleText(WebElement element, String text) {
		Select object=new Select(element);
		object.selectByVisibleText(text);
	}
	public void verifyJavascript(WebElement element, String value) {
		 JavascriptExecutor js = (JavascriptExecutor);
			js.executeScript("arguments[0].click();"); 
	}
	public void toscrollWindow(WebElement element, String value) {
		 JavascriptExecutor js = (JavascriptExecutor);
		 js.executeScript("window.scrollBy(0,350)", "");
	}
	public void cleartext(WebElement element, String value) {
		 element.clear();
	}
	public void enterText(WebElement element,String textvalue) {
		element.sendKeys(textvalue);

	}
	public void clicksave(WebElement element, String value) {
		 element.click();
	}
}