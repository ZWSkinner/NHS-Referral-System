import java.util.*;
public class Referrer
{
    Scanner inputScanner = new Scanner(System.in);
    
    String referrerID = "";
    String referrerForename = "";
    String referrerSurname = "";
    String referrerRole = "";
    String referrerTitle = "";
    String referrerHospital = "";
    String referrerDepartment = "";
    public void referrerIDInput()
    {
        System.out.println("Please input the ID for the referrer");
        referrerID = inputScanner.nextLine();
    }
    
    public void referrerForenameInput()
    {
        System.out.println("Please input the Forename for the referrer");
        referrerForename = inputScanner.nextLine();
    }
    
    public void referrerSurnameInput()
    {
        System.out.println("Please input the Surname for the referrer");
        referrerSurname = inputScanner.nextLine();
    }
    
    public void referrerRoleInput()
    {
        System.out.println("Please input the role of the referrer");
        referrerRole = inputScanner.nextLine();
    }
    
    public void referrerTitleInput()
    {
        System.out.println("Please input the title of the referrer");
        referrerTitle = inputScanner.nextLine();
    }
    
    public void referrerHospitalInput()
    {
        System.out.println("Please input the hospital of the referrer");
        referrerHospital = inputScanner.nextLine();
    }
    
    public void referrerDepartmentInput()
    {
        System.out.println("Please input the department of the referrer");
        referrerDepartment = inputScanner.nextLine();
    }
    
    public String toString()
    {
        String allReferrerData = referrerID + "," + referrerForename + "," + referrerSurname + "," + referrerRole + "," + referrerTitle + "," + referrerHospital + "," + referrerDepartment;
        return allReferrerData;
    }

    public void addReferrer()
    {
        referrerIDInput();
        referrerForenameInput();
        referrerSurnameInput();
        referrerRoleInput();
        referrerTitleInput();
        referrerHospitalInput();
        referrerDepartmentInput();
    }
    
    public static void main (String [] args)
    {
        Referrer r = new Referrer();
        r.addReferrer();
    }
}
