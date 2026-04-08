package BaiTapCyperSoft;
import org.openqa.selenium.By;
public class hrmAdminPage {
    public static void main(String[] args) {

        // Bài tập cypersoft cấp độ 1*
        // giải

        // Locator 1
        By menuAdmin = By.xpath("//a[@href='/web/index.php/admin/viewAdminModule']");

        // locator 2
        By menuPIM = By.xpath("//a[@href='/web/index.php/pim/viewPimModule']");

        // locator 3
        By menuLeave= By.xpath("//a[@href='/web/index.php/leave/viewLeaveModule']");

        // locator 4
        By inputUsernamne = By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]");

        // locator 5
        By userRole = By.xpath("(//div[text()='-- Select --'])[1]");

        // locator 6
        By selectedAdmin = By.xpath("//div[@class='oxd-select-text-input' and text()='Admin']");

        // locator 7
        By selectedESS = By.xpath("//div[@class='oxd-select-text-input' and text()='ESS']");

        // locator 8
        By employeename = By.xpath("//input[@placeholder='Type for hints...']");

        // locator 9
        By BtnReset = By.xpath("//button[normalize-space()='Reset']");

        // locator 10
        By BtnSearch = By.xpath("//button[@type='submit']");

        // locator 11
        By UserManagement = By.xpath("//span[normalize-space()='User Management']");

        // locator 12 ( Do bên data không hiển thị thằng bala22 nên em xin phép bắt thằng Jobinsam@6742 để thay thế ạ   )
        By nameData = By.xpath("//div[contains(text(),'Jobinsam@6742')]");

        // locator 13 ( Do data và giao diện không giống nên em xin phép bắt th ESS ở đầu tiên từ trên xuống ạ )
        By essCell = By.xpath("((//div[@role='row']//div[@role='cell']//div[text()='ESS'])[1]");

        // locator 14
        By btnDelete = By.xpath("(//button[.//i[contains(@class,'bi-trash')]])[1]");

        // locator 15
        By btnEdit = By.xpath("(//button[.//i[contains(@class,'bi-pencil-fill')]])[1]");

        // locator 16
        By userRoleHeader = By.xpath("//div[text()='User Role']");

        // locator 17
        By userEmployeename = By.xpath("//div[text()='Employee Name']");

        // locator 18
        By breadcrumb = By.xpath("//span[@class='oxd-topbar-header-breadcrumb']");

        // locator 19
        By btnCollapse = By.xpath("//button[@class='oxd-icon-button oxd-main-menu-button']");

        // locator 20
        By btn = By.xpath("//i[@class='oxd-icon bi-caret-up-fill']");
    }
}
