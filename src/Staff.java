import java.util.*;
public class Staff
{
    Scanner inputScanner = new Scanner(System.in);
    
    String staffID = "";
    String staffForename = "";
    String staffSurname = "";
    String staffDOB = "";
    String staffEmail = "";
    String staffAddress = "";
    String staffRole = "";
    String staffTitle = "";
    String staffPhoneNumber = "";
    String staffPassword = "";
    String staffAdmin = "";
    
    /**
     *takes input for staffID 
     */
    public void staffIDInput()
    {
        System.out.println("Please enter the staffID of the staff member");
        String staffID = inputScanner.nextLine();
    }
    
    /**
     *takes input for Forename 
     */
    public void staffForenameInput()
    {
        System.out.println("Please enter the forename of the staff member");
        String staffForename = inputScanner.nextLine();
    }
    
    /**
     *takes input for Surname 
     */
    public void staffSurnameInput()
    {
        System.out.println("Please enter the surname of the staff member");
        String staffSurname = inputScanner.nextLine();
    }
    
    /**
     *takes input for date of birth 
     */
    public void staffDOBInput()
    {
        System.out.println("Please enter the date of birth of the staff member");
        String staffDOB = inputScanner.nextLine();
    }
    
    /**
     *takes input for Email 
     */
    public void staffEmailInput()
    {
        System.out.println("Please enter the email address of the staff member");
        String staffEmail = inputScanner.nextLine();
    }
    
    /**
     *takes input for Password 
     */
    public void staffPasswordInput()
    {
        System.out.println("Please enter the staffPassword of the staff member");
        String staffPassword = inputScanner.nextLine();
    }
    
    /**
     *takes input for Address 
     */
    public void staffAddressInput()
    {
        System.out.println("Please enter the home address of the staff member");
        String staffAddress = inputScanner.nextLine();
    }
    
    /**
     *takes input for Role 
     */
    public void staffRoleInput()
    {
        System.out.println("Please enter the role of the staff member");
        String staffRole = inputScanner.nextLine();
    }
    
    /**
     *takes input for Title 
     */
    public void staffTitleInput()
    {
        System.out.println("Please enter the staff member's title");
        String staffTitle = inputScanner.nextLine();
    }
    
    /**
     *takes input for Phone number 
     */
    public void staffPhoneNumberInput()
    {
        System.out.println("Please enter the phone number of the staff member's phone number");
        String staffPhoneNumber = inputScanner.nextLine();
    }
    
    public void staffAdmin()
    {
        System.out.println("is this staff member an admin?");
    }
    
    /**
     *Converts variables to single csv string
     */
    public String toString()
    {
        String allStaffData = staffID +"," + staffForename +","+ staffSurname +","+ staffDOB +","+ staffEmail +","+ staffAddress +","+ staffRole +","+ staffTitle +","+ staffPhoneNumber + ","+staffAdmin +","+ staffPassword;
        return allStaffData;
    }
    
    /**
     *calls all methods to run
     */
    public void addStaff()
    {
        staffIDInput();
        staffForenameInput();
        staffSurnameInput();
        staffDOBInput();
        staffEmailInput();
        staffAddressInput();
        staffRoleInput();
        staffTitleInput();
        staffPhoneNumberInput();
        staffPasswordInput();
        staffAdmin();
    }
    
    public static void main (String [] args)
    {
        Staff s = new Staff();
        s.addStaff();
    }
}