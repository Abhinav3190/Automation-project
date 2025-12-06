package page;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class Hpage {
	ChromeDriver driver;
	@FindBy(xpath="/html/body/header/div/div/div[2]/div[1]/ul/li[1]/a")//login button homepage
	WebElement login;
	
	@FindBy(xpath="/html/body/main/div[1]/div/div/div/div/form/div/div[4]/div/button")//login button
	WebElement signinp;
	
	@FindBy(name="email")
	WebElement email;
	
	@FindBy(name="password")
	WebElement pass;
	
	@FindBy(xpath="//*[@id=\"sign-in-form\"]/div/div/div[2]/div[4]/button") //signin button
	WebElement signin;
	
	@FindBy(xpath="//*[@id=\"dropdownMenuButton1\"]")//hoverover find solution
	WebElement buld;
	
	@FindBy(xpath="//*[@id=\"flush-headingSix\"]/button")//gaming
			WebElement game;
	
	@FindBy(xpath="//*[@id=\"flush-collapseSix\"]/div/ul/li[3]/a")//gaming pc
	WebElement pc;
	
	@FindBy(xpath="/html/body/main/section[2]/div/div/div/div[2]/div[1]/a/img")// pc product
	WebElement item;
	
	@FindBy(xpath="/html/body/header/div/div/div[2]/div[2]/div[1]/a[2]/img")//cart button
	WebElement cart;
	
	@FindBy(id="button-cart")//
	WebElement cartb;
	
	@FindBy(xpath="/html/body/header/div/div/div[1]/div/a/img")//home img
	WebElement home;
	
	
	
	@FindBy(xpath="//*[@id=\"dropdownMenuButton2\"]")//buldpc
	WebElement build;
	
	@FindBy(xpath="/html/body/header/div/div/div[2]/div[2]/ul/li[3]/ul/li[2]/a")//custom pc
	WebElement cuspc;
	
	@FindBy(xpath="//*[@id=\"range\"]")
	WebElement slider;
	
	@FindBy(xpath="//*[@id=\"formBudget\"]/div[1]/div[2]/div[1]/div/div[2]/div[2]/div/div[1]/label/img")//game select
	WebElement games;
	
	@FindBy(xpath="//*[@id=\"formBudget\"]/div[1]/div[2]/div[1]/div/div[2]/div[2]/div/div[2]/label/img")
	WebElement game2;
	
		@FindBy(xpath="/html/body/section[2]/div/div/div/div[2]/div[1]/form/div[1]/div[2]/div[2]/div/div[1]/div/div[2]/div[2]/div/div[1]/label/img")
		WebElement processor;
	
	@FindBy(xpath="//*[@id=\"range\"]")//slider
	WebElement pro;
	
	@FindBy(xpath="//*[@id=\"idButtonBudget\"]") //save and procedd
	WebElement save;
	
	@FindBy(id="button-cart0")//preference cart button
	WebElement cart0;
	@FindBy(xpath="/html/body/header/div/div/div[2]/div[2]/div[1]/a[2]")
	WebElement ca;
	
	@FindBy(xpath="/html/body/header/div/div/div[1]/div/a/img")//logo
	WebElement logo;
	

	
	



@FindBy(id="btnSubmit")
WebElement button;
	
	
	
			
	public Hpage(ChromeDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	
	public void login() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		login.click();
		
		
	}
	
	public void values(String emaill , String passwrd) {
		email.sendKeys(emaill);
		pass.sendKeys(passwrd);
		signinp.click();
		
		
		}
	
	public void hover() {
		Actions ob=new Actions(driver);
		ob.moveToElement(buld).click().perform();
		ob.moveToElement(game).click().perform();
		pc.click();
	}
	public void pc() {
		JavascriptExecutor js=(JavascriptExecutor)driver;
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		js.executeScript("window.scrollBy(0,550)","");
		Actions ob=new Actions(driver);
		ob.moveToElement(item).click().perform();
	}
	public void addcart() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		item.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		cartb.click();
		cart.click();
	}
	
	public void home() {
		Actions ot=new Actions(driver);
		ot.moveToElement(home).click().perform();
	}
	public void buld() {
		
		Actions ob=new Actions(driver);
		ob.moveToElement(build).click().perform();
		cuspc.click();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		JavascriptExecutor js=(JavascriptExecutor)driver;
		//js.executeScript("window.scrollBy(0,1900)");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		//processor select
		js.executeScript("window.scrollBy(0,1800)");
	
		
		
		
		
		
	}
		//view specs
		public void slider() {
			
			
			Actions ob=new Actions(driver);
			JavascriptExecutor tf=(JavascriptExecutor)driver;
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
			//tf.executeScript("window.scrollBy(0,1000)");
			ob.dragAndDropBy(slider, 100, 0).perform();
			games.click();
			game2.click();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			pro.click();
			processor.click();			
			tf.executeScript("window.scrollBy(0,1000)");
		//	save.click();
		
			
		
			
			
		}
		
		public void  saves() {//coustom gamig oc bulding save
			JavascriptExecutor tf=(JavascriptExecutor)driver;
			//tf.executeScript("window.scrollBy(0,700)");
			tf.executeScript("window.scrollBy(0,700)");
			
//			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//			tf.executeScript("window.scrollBy(0,700)");
//			wait.until(ExpectedConditions.elementToBeClickable(save)).click();
//			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", save);
//			save.click();
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", ca);

//			save.click();
			
		}
//		public void cart1() { //adding to cart
//			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
//			wait.until(ExpectedConditions.elementToBeClickable(cart0)).click();
			
			
			
		
		
		public void cartdis() throws IOException  {
			JavascriptExecutor tf=(JavascriptExecutor)driver;
			//tf.executeScript("window.scrollBy(0,700)");
			tf.executeScript("window.scrollBy(1477,-1705)");
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", cart);
			WebDriverWait waits = new WebDriverWait(driver, Duration.ofSeconds(40));
			
//			File c=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
//			FileHandler.copy(c, new File("D:\\SOFTWARE TESTING\\project screenshot\\pro.png"));
			
		
		}
		
		public void screenshot() throws IOException {
			File c=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			FileHandler.copy(c, new File("./Screenshot/screenshooooot.png"));
			
			
		}
		public void title() {//title verification
			String exp="Gaming PCs, Workstations & Custom PC | themvp";
			String act=driver.getTitle();
			Assert.assertEquals(exp, act);
		}
		public void logog() {//logo verification
			
			
		
			Assert.assertTrue(logo.isDisplayed(), "Logo is NOT displayed!");
			System.out.println(" Logo is displayed!");

		}
//			boolean b=logo.isDisplayed();
//			if(logo.isDisplayed())
//			{
//				System.out.println("logo is present");
//				
//			}
//			else
//				System.out.println("logo is not present");
//			}
		}
		
		
		
		
		
		
		
		
		
		
		
	
		
		
		
		
	
	
	
	
	
	
	
	


