import java.util.*;
public class Hospital
{
    Scanner inputScanner = new Scanner(System.in);
    
    String hospitalID = "";
    String hospitalName = "";
    String hospitalAddress = "";
    String hospitalPhoneNumber = "";
    
    public void hospitalIDInput()
    {
        System.out.println("Please enter the hospital ID");
        hospitalID = inputScanner.nextLine();
    }
    
    public void hospitalNameInput()
    {
        System.out.println("Please enter the hospital name");
        hospitalName = inputScanner.nextLine();
    }
    
    public void hospitalAddressInput()
    {
        System.out.println("Please enter the address of the hospital");
        hospitalAddress = inputScanner.nextLine();
    }
    
    public void hospitalPhoneNumberInput()
    {
        System.out.println("Please enter the hospital's phone number");
        hospitalPhoneNumber = inputScanner.nextLine();
    }
    
    public String toString()
    {
        String allHospitalData = hospitalID + "," + hospitalName + "," + hospitalAddress + "," + hospitalPhoneNumber;
        return allHospitalData;
    }
    
    public  void addHospital ()
    {
        hospitalIDInput();
        hospitalNameInput();
        hospitalAddressInput();
        hospitalPhoneNumberInput();
        
    }
}