import java.io.*;
import java.util.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
public class HospitalList
{
    Scanner inputScanner = new Scanner(System.in);
    Encryption e = new Encryption();
    Hospital[] allHospital = new Hospital[1000];
    int totalHospital = 0;
    int totalHospitalInFile = 0;
    
    /**
     * adds hospital record to the allHospital array
     */
    public void addHospitalToList(Hospital tempHospital)
    {
        allHospital[totalHospital] = tempHospital;
        totalHospital++;
    }
    
    /**
     * read data from the file and puts into the allHospital array
     */
    public void readHospitalDataFromFile()
    {
        allHospital = new Hospital[1000];
        totalHospital = 0;
        try
        {
            System.out.println("Read hospital start: " + System.nanoTime());
            BufferedReader br = new BufferedReader(new FileReader("HospitalData.txt"));
            String tempString = br.readLine();
            while(tempString != null)
            {
                String DecryptedData = e.decryption(tempString);
                String[] splitData = DecryptedData.split(",");
                Hospital tempHospitalObj = new Hospital();
                tempHospitalObj.hospitalID = splitData[0];
                tempHospitalObj.hospitalName = splitData[1];
                tempHospitalObj.hospitalAddress = splitData[2];
                tempHospitalObj.hospitalPhoneNumber = splitData[3];
                addHospitalToList(tempHospitalObj);
                tempString = br.readLine();
            }
            System.out.println("Read hospital end: " + System.nanoTime());
            br.close();
        }
        catch (Exception e)
        {
            System.out.println("An error occured while trying to read the hospital data file.");
            System.out.println(e);
        }
    }
    
    /**
     * writes hospital details to file
     */
    public void writeHospitalDataToFile()
    {
        try 
        {
            FileWriter fw = new FileWriter("HospitalData.txt",true);
            
            String unencryptedData = allHospital[totalHospital - 1].toString();
            String encryptedData = e.encryption(unencryptedData);
            fw.write(encryptedData);
            fw.write("\r\n");
            
            fw.close();
        }
        catch (Exception e)
        {
            System.out.println("An error occured");
            System.out.println(e);
        }
    }
    
    /**
     * deletes hospital details from file
     */
    public void deleteHospitalDataFromFile(int deleteItem)
    {
        
        try 
        {
            
            if (deleteItem == -1)
            {
                return;
            }
            
            if (deleteItem < 0 || deleteItem >= totalHospital)
            {
                JOptionPane.showMessageDialog(null,"Invalid Integer");
            }
            
            //shifts all items after item inteded for deletion
            for (int i = deleteItem; i < totalHospital-1; i++)
            {
                allHospital[i] = allHospital[i+1];
            }
            
            //clears the end item
            allHospital[totalHospital - 1] = null;
            totalHospital--;
            
            try
            {
                FileWriter fw = new FileWriter("HospitalData.txt");
                for (int i=0; i<totalHospital;i++)
                {
                    String unencrypted = allHospital[i].toString();
                    String encrypted = e.encryption(unencrypted);
                    fw.write(encrypted);
                    fw.write("\r\n");
                }
                
                fw.close();
            }
            catch (Exception e)
            {
                JOptionPane.showMessageDialog(null,"an error occurred in deleting the file");
                System.out.println(e);
            }
        }
        catch (Exception e)
        {
            System.out.println("An error occured");
            System.out.println(e);
        }
    }

    /**
     * takes the row number as a parameter, validates, and writes to the file
     */
    public void updateHospitalDataToFile()
    {
        int updateItem = -1;

        try
        {
            String updateItemStr = JOptionPane.showInputDialog("What record (0-" + (totalHospital- 1) + ") do you want to update?");
            if (updateItemStr == null)
            {
                return;
            }
            updateItem = Integer.parseInt(updateItemStr);
            if (updateItem < 0 || updateItem >= totalHospital)
            {
                JOptionPane.showMessageDialog(null, "Invalid integer");
                return;
            }
            
            // takes input
            String hospitalID = JOptionPane.showInputDialog("What is the hospital's ID?");
            String hospitalName = JOptionPane.showInputDialog("What is the hospital's name?");
            String hospitalAddress = JOptionPane.showInputDialog("What is the hospital's address?");
            String hospitalPhoneNumber = JOptionPane.showInputDialog("What is the hospital's phone number?");
            
            //validates input
            Validation val = new Validation();
            hospitalID = val.PresenceCheckError(hospitalID, "hospitalID");
            hospitalName = val.PresenceCheckError(hospitalName, "hospitalName");
            hospitalAddress = val.PresenceCheckError(hospitalAddress,"hospitalAddress");
            hospitalPhoneNumber = val.PresenceCheckError(hospitalPhoneNumber, "hospitalPhoneNumber");
            
            // adds input value to Referral class
            Hospital updatedHospital = new Hospital();
            updatedHospital.hospitalID = hospitalID;
            updatedHospital.hospitalName = hospitalName;
            updatedHospital.hospitalAddress = hospitalAddress;
            updatedHospital.hospitalPhoneNumber = hospitalPhoneNumber;
            
            allHospital[updateItem] = updatedHospital;
            
            try
            {
                FileWriter fw = new FileWriter("HospitalData.txt");
                for (int i=0; i < totalHospital; i++)
                {
                    fw.write(allHospital[i].toString());
                        fw.write("\r\n");
                }
            }
            catch (Exception e)
            {
                JOptionPane.showMessageDialog(null,"an error occurred in updating the file");
                System.out.println(e);
            }
        }
        catch (Exception e)
        {
            System.out.println(e);
        }
        
    }

    /**
     * compares the generated hospital ID and if there is a match then it generates another one
     */
    public void compareHospitalID(String hospitalIDTemp)
    {
        try
        {
            BufferedReader br = new BufferedReader(new FileReader("HospitalData.txt"));
            String tempString = br.readLine();
            while(tempString != null)
            {
                String DecryptedData = e.decryption(tempString);
                String[] splitData = DecryptedData.split(",");
                while(hospitalIDTemp.equals(splitData[0]))
                {
                    IDGenerator idg = new IDGenerator();
                    hospitalIDTemp = idg.hospitalIDGenerator();
                }
                tempString = br.readLine();
            }
        }
        catch (Exception e)
        {
            System.out.println("An error occured while trying to read the hospital data file during the ID check process.");
            System.out.println(e);
        }
    }
    
    /**
     * Sorts hospital by Name in descending order.
     */
    public void sortByNameDescending()
    {
        for (int i=0; i<totalHospital;i++)
        {
            boolean swapMade = false;
            for (int k=0; k<totalHospital-1;k++)
            {
                Hospital tempHospital1 = new Hospital(); // creates temporary staff object
                tempHospital1 = allHospital[k]; // assigns staff record at current index to tempStaff1
                Hospital tempHospital2 = new Hospital(); // creates second temporary staff object
                tempHospital2 = allHospital[k+1]; // assign staff record at current index to tempStaff"
                if (tempHospital1.hospitalName.compareTo(tempHospital2.hospitalName)>0)
                {
                    Hospital tempHospital3 = new Hospital(); // creates third temporary object
                    tempHospital3 = allHospital[k]; // assigns the item at the current index of allStaff in the third staff object 
                    allHospital[k] = allHospital[k+1]; //assigns the next index of allStaff to the current index
                    allHospital[k+1] = tempHospital3; // assigns the value of temp staff object 3 to the next index
                    swapMade = true; // sets swapMade to true 
                }
            }
            if (swapMade == false)
            {
                break;
            }
        }
        String[][] tempSortHospitals = new String[totalHospital][4];
        for (int j=0; j<totalHospital;j++)
        {
            tempSortHospitals[j][0] = allHospital[j].hospitalID;
            tempSortHospitals[j][1] = allHospital[j].hospitalName;
            tempSortHospitals[j][2] = allHospital[j].hospitalAddress;
            tempSortHospitals[j][3] = allHospital[j].hospitalPhoneNumber;
        }
    }
    
    /**
     * Sorts hospital by Name in descending order.
     */
    public void sortByNameAscending()
    {
        for (int i=0; i<totalHospital;i++)
        {
            boolean swapMade = false;
            for (int k=0; k<totalHospital-1;k++)
            {
                Hospital tempHospital1 = new Hospital(); // creates temporary staff object
                tempHospital1 = allHospital[k]; // assigns staff record at current index to tempStaff1
                Hospital tempHospital2 = new Hospital(); // creates second temporary staff object
                tempHospital2 = allHospital[k+1]; // assign staff record at current index to tempStaff"
                if (tempHospital1.hospitalName.compareTo(tempHospital2.hospitalName)<0)
                {
                    Hospital tempHospital3 = new Hospital(); // creates third temporary object
                    tempHospital3 = allHospital[k]; // assigns the item at the current index of allStaff in the third staff object 
                    allHospital[k] = allHospital[k+1]; //assigns the next index of allStaff to the current index
                    allHospital[k+1] = tempHospital3; // assigns the value of temp staff object 3 to the next index
                    swapMade = true; // sets swapMade to true 
                }
            }
            if (swapMade == false)
            {
                break;
            }
        }
        String[][] tempSortHospitals = new String[totalHospital][4];
        for (int j=0; j<totalHospital;j++)
        {
            tempSortHospitals[j][0] = allHospital[j].hospitalID;
            tempSortHospitals[j][1] = allHospital[j].hospitalName;
            tempSortHospitals[j][2] = allHospital[j].hospitalAddress;
            tempSortHospitals[j][3] = allHospital[j].hospitalPhoneNumber;
        }
    }
    
    /**
     * functionality behind searching for a hospital record
     */
    public int searchByHospitalName(String hospitalName)
    {
        int foundAtArrayLocation = -1;
        
        Hospital currentItemBeingComparedFromHospitalList = new Hospital();
        for (int i=0; i<totalHospital;i++)
        {
            currentItemBeingComparedFromHospitalList =allHospital[i]; // assigns StaffID in index point [i] to currentItemBeingComparedFromReferrerList
            if (currentItemBeingComparedFromHospitalList.hospitalName.equals(hospitalName)) // compares referrerID of currentItem with searchReferrer
            {
                foundAtArrayLocation = i; // assigns index point of match to foundAtArrayLocation
            }
        }
        
        return foundAtArrayLocation;
    }
    
}