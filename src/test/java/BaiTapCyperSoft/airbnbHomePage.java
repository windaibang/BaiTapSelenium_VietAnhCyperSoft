package BaiTapCyperSoft;
import org.openqa.selenium.By;
public class airbnbHomePage {
    public static void main(String[] args) {

        // Bài tập cypersoft cấp độ 2*
        // giải

        // Locator 1
        By btnLogoAirBnB = By.xpath("//a[.//span[normalize-space()='CyberSoft']]");

        // Locator 2
        By btnHome = By.xpath("//a[text()='Home']");

        // locator 3
        By btnAbout = By.xpath("//a[text()='About']");

        // Locator 4
        By avataIcon = By.xpath("//img[contains(@class,'h-10')]");

        // Locator 5
        By Locationandquestion = By.xpath("//div[contains(@class,'flex-1 px-6 py-3 flex flex-col justify-center items-center cursor-pointer')]");

        // Locator 6
        By Time = By.xpath("//div[contains(@class,'col-span-4') and contains(@class,'cursor-pointer')]");

        // locator 7
        By addCustomer = By.xpath("//div[contains(@class,'col-span-3 flex-1 p-3 flex justify-center items-center cursor-pointer relative gap-3')]");

        // Locator 8
        By btnAddition = By.xpath("//div[normalize-space()='+']");

        // Locator 9
        By btnSubtraction = By.xpath("//div[normalize-space()='-']");

        // Locator 10
        By cardHCM = By.xpath("//a[.//h2[normalize-space()='Hồ Chí Minh']]");

        // Locator 11
        By textCanTho = By.xpath("//h2[contains(text(),'Cần Thơ')]");

        // Locator 12
        By LoainoiO = By.xpath("//button[contains(text(),'Loại nơi ở')]");

        // Locator 13
        By Price = By.xpath("//button[contains(text(),'Giá')]");

        // Locator 14
        By TimeNhaTrang = By.xpath("//p[normalize-space()='6.5 giờ lái xe']");



    }
}
