package BaiTapCyperSoft;
import org.openqa.selenium.By;
public class amazonSearchResultPage {
    public static void main(String[] args) {

        // Bài tập cypersoft cấp độ 3*
        // giải

        // Locator 1 ( !!!! Do giao diện và sản phẩm của trang đã bị thay đổi nên em xin phép bắt 1 cái locator của sản phẩm nhìn giống với sản phầm trong đề bài ạ)
        By productImage = By.xpath("//a[contains(@href,'adidas-Unisex-Samba')]//img");

        // Locator 2 ( !!! Do giao diện và sản phẩm của trang đã bị thay đổi nên em xin phép bắt 1 cái locator của sản phẩm nhìn giống với sản phầm trong đề bài ạ)
        By Listprice = By.xpath("(//span[normalize-space()='$70.00'])[1]");

        // Locator 3 (!!! Do giao diện và sản phẩm của trang đã bị thay đổi liên tục nên em xin phép bắt 1 cái locator của sản phẩm nhìn giống với sản phầm trong đề bài ạ)
        By PriceOriginal = By.xpath("(//span[@class='a-offscreen' and normalize-space()='$65.00'])[1]");

        // Locator 4
        By Search = By.xpath("//input[@id='twotabsearchtextbox']");

        // Locator 5
        By btnCart = By.xpath("//a[@id='nav-cart']");

        // Locator 6 (!!! Do giao diện và sản phẩm của trang đã bị thay đổi nên em xin phép bắt 1 cái locator của sản phẩm nhìn giống với sản phầm trong đề bài ạ)
        By imgCard = By.xpath("//img[@alt='Adidas Mens Adi Advantage Golf Shorts']");

        // Locator 7
        By btnSizeshoe = By.xpath("(//button[@aria-label='6'])[1]");

        // Locator 8 ( giao diện bị thay đổi liên tục nên em bắt tạm tên 1 sản phẩm khác ạ )
        By CardLabel = By.xpath("//h2[@aria-label='Samba OG Big Kid Sneakers']");

        // Locator 9 ( Giao diện thay đổi nên em lấy ngày giao hàng của sản phẩm đầu tiên để bắt ạ )
        By deliveryDate = By.xpath("/(//div[contains(text(),'delivery')])[1]");

        // Locator 10 ( Sản phẩm giống trong bài tập đã bị mất nên em lấy sản phẩm đầu tiên để bắt tượng trưng ạ )
        By titleCard = By.xpath("(//span[contains(@class,'a-size-base-plus') and normalize-space()='adidas'])[1]");


        // Locator 11 ( Shop top adidas collection không có nên em thay bằng result )
        By ProductTitle = By.xpath("//h2[@class='a-size-medium-plus a-spacing-none a-color-base a-text-bold']");

        // Locator 12
        By CheckboxMen = By.xpath("//a[@aria-label='Apply Men filter to narrow results']//i[@class='a-icon a-icon-checkbox']");

        // Locator 13
        By TextTop = By.xpath("//span[normalize-space()='1-48 of over 10,000 results for']");

        // Locator 14 ( Layout ko có giống như trong đề bài nên em viết tượng trưng )
        By tiletlPD = By.xpath("//span[normalize-space()='Bags & Backpacks']");


    }
}
