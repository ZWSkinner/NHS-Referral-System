import javax.swing.*;
import java.util.*;
import java.awt.*;
import java.awt.event.*;
import java.time.*;
import java.time.format.*;
public class Validation
{
    Scanner inputScanner = new Scanner(System.in);
    /**
     *  determines if nothing has been entered into a data entry area
     *  and returns a value if it fails this check.
     */
    public String PresenceCheckError(String text, String fieldName)
    {
        if(text == null|| text.isEmpty() == true )
        {
            return text = ("You haven't entered a " + fieldName + ".");
        }
        return null;
    }
    
    
    /**
     * ensures that data entries do not exceed a certain length.
     * returns null if it passes.
     */
    public String LengthCheckError(String inputData, String fieldName)
    {
        if (inputData.equals(""))
        {
            return inputData = ("You have not entered a value");
        }
        
        if (fieldName.equals("patientForename"))
        {
            if(inputData.length() > 13)
            {
                return inputData = ("The input forename is too long");
            }
            
        }
        
        if (fieldName.equals("patientSurname"))
        {
            if(inputData.length() > 13)
            {
                return inputData = ("The input surname is too long");
            }
            
        }
        
        if (fieldName.equals("SearchValue"))
        {
            if(inputData.length() >20)
            {
                return inputData = ("The search value is too long");
            }
            
        }
        
        if(fieldName.equals("hospitalPhoneNumber"))
        {
            if (inputData.length() > 11)
            {
                return inputData = ("invalid length");
            }
            
        }
        
        if(fieldName.equals("nhsID"))
        {
            if(inputData.length() != 10)
            {
                return inputData = ("Invalid NHS ID length");
            }
        }
        return null;
    }
    
    /**
     * turns any data that is passed as an argument into a string
     */
    public String stringTypeCheck(String inputData)
    {
        inputData = inputData + "";
        return inputData;
    }
    
    /**
     * ensures emails contain an '@' symbol.
     */
    public String emailFormatCheckError(String emailInput, String fieldname)
    {
        emailInput = emailInput.trim();
        System.out.println(emailInput);
        while (emailInput.contains("@")==false)
        {
            return emailInput = ("Your email needs to contain the '@' symbol.");
        }
        return null;
    }
    
    /**
     * ensures dates are entered in the correct length and format.
     */
    public String dateLengthCheckError(String dateInput, String fieldname)
    {
        System.out.println("date input length:" + dateInput.length());
        while(dateInput.length() != 10)
        {
            return dateInput = ("incorrect length, must be 10 characters");
        }
        while (dateInput.contains("/") == false)
        {
            return dateInput = ("incorrect format. dd/mm/yyyy");
        }
        return null;
    }
}