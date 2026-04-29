import java.io.*;
import java.util.*;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
public class StaffList
{
    Scanner inputScanner = new Scanner(System.in);
    Encryption e = new Encryption();
    Staff[] allStaff = new Staff[1000];
    DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    int totalStaff = 0;
    int totalStaffInFile = 0;
    /**
     *Adds staff record to allStaff array
     */
    public void addStaffToList(Staff tempStaff)
    {
        allStaff[totalStaff] = tempStaff;
        totalStaff++;
    }
    
    /**
     * Reads staffData from file
     */
    public void readStaffDataFromFile()
    {
        allStaff = new Staff[1000];
        totalStaff = 0;
        try
        {
            System.out.println("Read staff start: " + System.nanoTime());
            BufferedReader br = new BufferedReader(new FileReader("StaffData.txt"));
            String tempString = br.readLine();
            while(tempString != null)
            {
                String DecryptedData = e.decryption(tempString);
                String[] splitData = DecryptedData.split(",");
                Staff tempStaffObj = new Staff();
                tempStaffObj.staffID = splitData[0];
                tempStaffObj.staffForename = splitData[1];
                tempStaffObj.staffSurname = splitData[2];
                tempStaffObj.staffDOB = splitData[3];
                tempStaffObj.staffEmail = splitData[4];
                tempStaffObj.staffAddress = splitData[5];
                tempStaffObj.staffRole = splitData[6];
                tempStaffObj.staffTitle = splitData[7];
                tempStaffObj.staffPhoneNumber = splitData[8];
                tempStaffObj.staffAdmin = splitData[9];
                tempStaffObj.staffPassword = splitData[10];
                addStaffToList(tempStaffObj);
                // System.out.println(tempStaffObj.staffID + "!" + tempStaffObj.staffPassword);
                tempString = br.readLine();
            }
            System.out.println("Read staff end: " + System.nanoTime());
            
            br.close();
        }
        catch (Exception e)
        {
            System.out.println("An error has occured while trying to read the staffData1 file.");
            System.out.println(e);
        }
    }
    
    /**
     * compares the username/ID passed through as an argument with each ID in the file and returns the password to the corresponding ID
     */
    public String findLoginDetails(String usernameInput)
    {
        readStaffDataFromFile();
        String passwordToLogIn = "";
        for (int i=0; i<totalStaff;i++)
        {
            Staff currentItemBeingComparedFromStaffList = new Staff();
            currentItemBeingComparedFromStaffList = allStaff[i]; // assigns staffID in index point [i] to currentItemBeingComparedFromStaffList
            if (currentItemBeingComparedFromStaffList.staffID.equals(usernameInput)) // compares staffID of currentItem with searchStaff
            {
                passwordToLogIn = currentItemBeingComparedFromStaffList.staffPassword;
            }
        }
        return passwordToLogIn;
    }

    /**
     * determines if the entered username is an admin or not
     * It compares the passed in ID to every ID in the file and returns the admin status if there is a mtch
     */
    public String findAdminStatus(String usernameInput)
    {
        readStaffDataFromFile();
        String isAdmin = "";
        for (int i=0; i<totalStaff;i++)
        {
            Staff currentItemBeingComparedFromStaffList = new Staff();
            currentItemBeingComparedFromStaffList = allStaff[i]; // assigns staffID in index point [i] to currentItemBeingComparedFromStaffList
            if (currentItemBeingComparedFromStaffList.staffID.equals(usernameInput)) // compares staffID of currentItem with searchStaff
            {
                isAdmin = currentItemBeingComparedFromStaffList.staffAdmin;
            }
        }
        return isAdmin;
    }
    
    /**
     * writes staff details to file
     */
    public void writeStaffDataToFile()
    {
        try
        {
            FileWriter fw = new FileWriter("StaffData.txt",true); // Creates a filewriter for the StaffData.txt
            
            String unencryptedData = allStaff[totalStaff - 1].toString();
            String encryptedData = e.encryption(unencryptedData);
            fw.write(encryptedData);
            fw.write("\r\n"); // returns the carriage to the beginning
            System.out.println(encryptedData);
            fw.close(); // closes file writer
        }
        catch (Exception e)
        {
            System.out.println("An error occured");
            System.out.println(e);
        }
    }
    
    /**
     * writes staff details to file with updated password
     */
    public void updateFileToResetPassword()
    {
        
        
        try
        {
            FileWriter fw = new FileWriter("StaffData.txt");
            
            for (int i=0; i<totalStaff;i++)
            {
                String unencryptedData = allStaff[i].toString();
                String encryptedData = e.encryption(unencryptedData);
                fw.write(encryptedData);
                fw.write("\r\n");
            }
            
            fw.close();
        }
        catch (Exception e)
        {
            JOptionPane.showMessageDialog(null,"an error occurred in updating the file");
            System.out.println(e);
        }
    }
    
    /**
     * prompts the user to enter a new password if the forgot password button was pressed
     */
    public void postResetPasswordInput(String newPassword, String loggedInUser)
    {
        
        
        try
        {
            FileWriter fw = new FileWriter("StaffData.txt");
            
            
            for (int i=0; i<totalStaff;i++)
            {
                if (allStaff[i].staffID.equals(loggedInUser)) // compares staffID of currentItem with searchStaff
                {
                    System.out.println("Updating password for: " + allStaff[i].staffID);
                    allStaff[i].staffPassword = newPassword;
                    break;
                }
            }
            
            // iterates to the number of staff records and encrypts the current index line and writws the file
            for (int i=0; i<totalStaff;i++)
                {
                    String unencryptedData = allStaff[i].toString();
                    String encryptedData = e.encryption(unencryptedData);
                    fw.write(encryptedData);
                    fw.write("\r\n");
                }
            fw.close();
        }
        catch (Exception e)
        {
            System.out.println(e);
        }
    }
    
    /**
     * deletes staff details from file
     */
    public void deleteStaffDataFromFile(int deleteItem)
    {
        try
        {
            
            if (deleteItem == -1)
            {
                return;
            }
            
            if (deleteItem < 0 || deleteItem >= totalStaff)
            {
                JOptionPane.showMessageDialog(null,"Invalid Integer");
            }
            
            //shifts the items after the deleted item
            for (int i=deleteItem; i < totalStaff;i++)
            {
                allStaff[i] = allStaff[i+1];
            }
            
            //clears the end item
            allStaff[totalStaff - 1] = null;
            totalStaff--;
            
            try
            {
                FileWriter fw = new FileWriter("StaffData.txt");
                for (int i=0; i<totalStaff; i++)
                {
                    String unencrypted = allStaff[i].toString();
                    String encrypted = e.encryption(unencrypted);
                    fw.write(encrypted);
                    fw.write("\r\n");
                }
                fw.close();
            }
            catch (Exception e)
            {
                JOptionPane.showMessageDialog(null,"an error occurred in deleting the record");
                System.out.println(e);
            }
        }
        catch (Exception e)
        {
            System.out.println("An Error while writing to the StaffData file"); // informs user than an error has occured
            System.out.println(e); // outputs error 
        }
    }
    
    /**
     * takes the row number as a parameter, validates, and writes to the file
     * 
     */
    public void updateStaffDataToFile(int updateRow)
    {
        try
        {
            
            // validation
            if (updateRow == -1)
            {
                return;
            }
            if (updateRow < 0 || updateRow >= totalStaff)
            {
                JOptionPane.showMessageDialog(null, "Invalid integer");
                return;
            }
            

            
            // rewrites text file with updated item
            try
            {
                FileWriter fw = new FileWriter("StaffData.txt");
                for (int i=0; i<totalStaff;i++)
                {
                    String unencryptedData = allStaff[i].toString();
                    String encryptedData = e.encryption(unencryptedData);
                    fw.write(encryptedData);
                    fw.write("\r\n");
                }
                fw.close();
            }
            catch (Exception e)
            {
                JOptionPane.showMessageDialog(null,"an error occurred in updating the Staff file");
                System.out.println(e);
            }
        }
        catch (Exception e)
        {
            JOptionPane.showMessageDialog(null,"update unsuccessful");
            System.out.println(e);
        }
    
    }
    
    /**
     * compares the generated staff ID and if there is a match then it generates another one
     */
    public String compareStaffID(String staffIDTemp)
    {
        
        try
        {
            BufferedReader br = new BufferedReader(new FileReader("StaffData.txt"));
            String tempString = br.readLine();
            while(tempString != null)
            {
                String DecryptedData = e.decryption(tempString);
                String[] splitData = DecryptedData.split(",");
                while(staffIDTemp.equals(splitData[0]))
                {
                    IDGenerator idg = new IDGenerator();
                    staffIDTemp = idg.staffIDGenerator();
                }
                tempString = br.readLine();
            }
        }
        catch (Exception e)
        {
            System.out.println("An error occured while trying to read the staff data file during the ID check process.");
            System.out.println(e);
        }
        return staffIDTemp;
    }
    
    /**
     * Sorts staff by surname in descending order.
     */
    public void sortBySurnameDescending()
    {
        for (int i=0; i<totalStaff;i++)
        {
            boolean swapMade = false;
            for (int k=0; k<totalStaff-1;k++)
            {
                Staff tempStaff1 = new Staff(); // creates temporary staff object
                tempStaff1 = allStaff[k]; // assigns staff record at current index to tempStaff1
                Staff tempStaff2 = new Staff(); // creates second temporary staff object
                tempStaff2 = allStaff[k+1]; // assign staff record at current index to tempStaff"
                if (tempStaff1.staffSurname.compareTo(tempStaff2.staffSurname)>0)
                {
                    Staff tempStaff3 = new Staff(); // creates third temporary object
                    tempStaff3 = allStaff[k]; // assigns the item at the current index of allStaff in the third staff object 
                    allStaff[k] = allStaff[k+1]; //assigns the next index of allStaff to the current index
                    allStaff[k+1] = tempStaff3; // assigns the value of temp staff object 3 to the next index
                    swapMade = true; // sets swapMade to true 
                }
            }
            if (swapMade == false)
            {
                break;
            }
        }
        String[][] tempSortStaff = new String[totalStaff][10];
        for (int j=0; j<totalStaff;j++)
        {
            tempSortStaff[j][0] = allStaff[j].staffID;
            tempSortStaff[j][1] = allStaff[j].staffForename;
            tempSortStaff[j][2] = allStaff[j].staffSurname;
            tempSortStaff[j][3] = allStaff[j].staffDOB;
            tempSortStaff[j][4] = allStaff[j].staffEmail;
            tempSortStaff[j][5] = allStaff[j].staffAddress;
            tempSortStaff[j][6] = allStaff[j].staffRole;
            tempSortStaff[j][7] = allStaff[j].staffTitle;
            tempSortStaff[j][8] = allStaff[j].staffPhoneNumber;
            tempSortStaff[j][9] = allStaff[j].staffAdmin;
        }
    }
    
    /**
     * Sorts staff by surname in Ascending order.
     */
    public void sortBySurnameAscending()
    {
        for (int i=0; i<totalStaff;i++)
        {
            boolean swapMade = false;
            for (int k=0; k<totalStaff-1;k++)
            {
                Staff tempStaff1 = new Staff(); // creates temporary staff object
                tempStaff1 = allStaff[k]; // assigns staff record at current index to tempStaff1
                Staff tempStaff2 = new Staff(); // creates second temporary staff object
                tempStaff2 = allStaff[k+1]; // assign staff record at current index to tempStaff"
                if (tempStaff1.staffSurname.compareTo(tempStaff2.staffSurname)<0)
                {
                    Staff tempStaff3 = new Staff(); // creates third temporary object
                    tempStaff3 = allStaff[k]; // assigns the item at the current index of allStaff in the third staff object 
                    allStaff[k] = allStaff[k+1]; //assigns the next index of allStaff to the current index
                    allStaff[k+1] = tempStaff3; // assigns the value of temp staff object 3 to the next index
                    swapMade = true; // sets swapMade to true 
                }
            }
            if (swapMade == false)
            {
                break;
            }
        }
        String[][] tempSortStaff = new String[totalStaff][11];
        for (int j=0; j<totalStaff;j++)
        {
            tempSortStaff[j][0] = allStaff[j].staffID;
            tempSortStaff[j][1] = allStaff[j].staffForename;
            tempSortStaff[j][2] = allStaff[j].staffSurname;
            tempSortStaff[j][3] = allStaff[j].staffDOB;
            tempSortStaff[j][4] = allStaff[j].staffEmail;
            tempSortStaff[j][5] = allStaff[j].staffAddress;
            tempSortStaff[j][6] = allStaff[j].staffRole;
            tempSortStaff[j][7] = allStaff[j].staffTitle;
            tempSortStaff[j][8] = allStaff[j].staffPhoneNumber;
            tempSortStaff[j][9] = allStaff[j].staffAdmin;
        }
    }
    
    
    /**
     * Sorts staff by staffID in Ascending order.
     */
    public void sortByStaffIDAscending()
    {
        for (int i=0; i<totalStaff;i++)
        {
            boolean swapMade = false;
            for (int k=0; k<totalStaff-1;k++)
            {
                Staff tempStaff1 = new Staff(); // creates temporary staff object
                tempStaff1 = allStaff[k]; // assigns staff record at current index to tempStaff1
                Staff tempStaff2 = new Staff(); // creates second temporary staff object
                tempStaff2 = allStaff[k+1]; // assign staff record at current index to tempStaff"
                if (tempStaff1.staffID.compareTo(tempStaff2.staffID)<0)
                {
                    Staff tempStaff3 = new Staff(); // creates third temporary object
                    tempStaff3 = allStaff[k]; // assigns the item at the current index of allStaff in the third staff object 
                    allStaff[k] = allStaff[k+1]; //assigns the next index of allStaff to the current index
                    allStaff[k+1] = tempStaff3; // assigns the value of temp staff object 3 to the next index
                    swapMade = true; // sets swapMade to true 
                }
            }
            if (swapMade == false)
            {
                break;
            }
        }
        String[][] tempSortStaff = new String[totalStaff][11];
        for (int j=0; j<totalStaff;j++)
        {
            tempSortStaff[j][0] = allStaff[j].staffID;
            tempSortStaff[j][1] = allStaff[j].staffForename;
            tempSortStaff[j][2] = allStaff[j].staffSurname;
            tempSortStaff[j][3] = allStaff[j].staffDOB;
            tempSortStaff[j][4] = allStaff[j].staffEmail;
            tempSortStaff[j][5] = allStaff[j].staffAddress;
            tempSortStaff[j][6] = allStaff[j].staffRole;
            tempSortStaff[j][7] = allStaff[j].staffTitle;
            tempSortStaff[j][8] = allStaff[j].staffPhoneNumber;
            tempSortStaff[j][9] = allStaff[j].staffAdmin;
        }
    }
    
    /**
     * Sorts staff by ID in descending order.
     */
    public void sortByStaffIDDescending()
    {
        for (int i=0; i<totalStaff;i++)
        {
            boolean swapMade = false;
            for (int k=0; k<totalStaff-1;k++)
            {
                Staff tempStaff1 = new Staff(); // creates temporary staff object
                tempStaff1 = allStaff[k]; // assigns staff record at current index to tempStaff1
                Staff tempStaff2 = new Staff(); // creates second temporary staff object
                tempStaff2 = allStaff[k+1]; // assign staff record at current index to tempStaff"
                if (tempStaff1.staffID.compareTo(tempStaff2.staffID)>0)
                {
                    Staff tempStaff3 = new Staff(); // creates third temporary object
                    tempStaff3 = allStaff[k]; // assigns the item at the current index of allStaff in the third staff object 
                    allStaff[k] = allStaff[k+1]; //assigns the next index of allStaff to the current index
                    allStaff[k+1] = tempStaff3; // assigns the value of temp staff object 3 to the next index
                    swapMade = true; // sets swapMade to true 
                }
            }
            if (swapMade == false)
            {
                break;
            }
        }
        String[][] tempSortStaff = new String[totalStaff][11];
        for (int j=0; j<totalStaff;j++)
        {
            tempSortStaff[j][0] = allStaff[j].staffID;
            tempSortStaff[j][1] = allStaff[j].staffForename;
            tempSortStaff[j][2] = allStaff[j].staffSurname;
            tempSortStaff[j][3] = allStaff[j].staffDOB;
            tempSortStaff[j][4] = allStaff[j].staffEmail;
            tempSortStaff[j][5] = allStaff[j].staffAddress;
            tempSortStaff[j][6] = allStaff[j].staffRole;
            tempSortStaff[j][7] = allStaff[j].staffTitle;
            tempSortStaff[j][8] = allStaff[j].staffPhoneNumber;
            tempSortStaff[j][9] = allStaff[j].staffAdmin;
        }
    }
    
    /**
     * Sorts staff by date of birth in descending order.
     */
    public void sortByStaffDateDescending()
    {
        for (int i=0; i<totalStaff;i++)
        {
            boolean swapMade = false;
            for (int k=0; k<totalStaff-1;k++)
            {
                Staff tempStaff1 = new Staff(); // creates temporary staff object
                tempStaff1 = allStaff[k]; // assigns staff record at current index to tempStaff1
                Staff tempStaff2 = new Staff(); // creates second temporary staff object
                tempStaff2 = allStaff[k+1]; // assign staff record at current index to tempStaff"
                LocalDate staffDOB1 = LocalDate.parse(tempStaff1.staffDOB, dateFormatter);
                LocalDate staffDOB2 = LocalDate.parse(tempStaff2.staffDOB, dateFormatter);
                if (staffDOB1.compareTo(staffDOB2)>0)
                {
                    Staff tempStaff3 = new Staff(); // creates third temporary object
                    tempStaff3 = allStaff[k]; // assigns the item at the current index of allStaff in the third staff object 
                    allStaff[k] = allStaff[k+1]; //assigns the next index of allStaff to the current index
                    allStaff[k+1] = tempStaff3; // assigns the value of temp staff object 3 to the next index
                    swapMade = true; // sets swapMade to true 
                }
            }
            if (swapMade == false)
            {
                break;
            }
        }
        String[][] tempSortStaff = new String[totalStaff][11];
        for (int j=0; j<totalStaff;j++)
        {
            tempSortStaff[j][0] = allStaff[j].staffID;
            tempSortStaff[j][1] = allStaff[j].staffForename;
            tempSortStaff[j][2] = allStaff[j].staffSurname;
            tempSortStaff[j][3] = allStaff[j].staffDOB;
            tempSortStaff[j][4] = allStaff[j].staffEmail;
            tempSortStaff[j][5] = allStaff[j].staffAddress;
            tempSortStaff[j][6] = allStaff[j].staffRole;
            tempSortStaff[j][7] = allStaff[j].staffTitle;
            tempSortStaff[j][8] = allStaff[j].staffPhoneNumber;
            tempSortStaff[j][9] = allStaff[j].staffAdmin;
        }
    }
    
    /**
     * Sorts staff by date of birth in descending order.
     */
    public void sortByStaffDateAscending()
    {
        for (int i=0; i<totalStaff;i++)
        {
            boolean swapMade = false;
            for (int k=0; k<totalStaff-1;k++)
            {
                Staff tempStaff1 = new Staff(); // creates temporary staff object
                tempStaff1 = allStaff[k]; // assigns staff record at current index to tempStaff1
                Staff tempStaff2 = new Staff(); // creates second temporary staff object
                tempStaff2 = allStaff[k+1]; // assign staff record at current index to tempStaff"
                LocalDate staffDOB1 = LocalDate.parse(tempStaff1.staffDOB, dateFormatter);
                LocalDate staffDOB2 = LocalDate.parse(tempStaff2.staffDOB, dateFormatter);
                if (staffDOB1.compareTo(staffDOB2)<0)
                {
                    Staff tempStaff3 = new Staff(); // creates third temporary object
                    tempStaff3 = allStaff[k]; // assigns the item at the current index of allStaff in the third staff object 
                    allStaff[k] = allStaff[k+1]; //assigns the next index of allStaff to the current index
                    allStaff[k+1] = tempStaff3; // assigns the value of temp staff object 3 to the next index
                    swapMade = true; // sets swapMade to true 
                }
            }
            if (swapMade == false)
            {
                break;
            }
        }
        String[][] tempSortStaff = new String[totalStaff][11];
        for (int j=0; j<totalStaff;j++)
        {
            tempSortStaff[j][0] = allStaff[j].staffID;
            tempSortStaff[j][1] = allStaff[j].staffForename;
            tempSortStaff[j][2] = allStaff[j].staffSurname;
            tempSortStaff[j][3] = allStaff[j].staffDOB;
            tempSortStaff[j][4] = allStaff[j].staffEmail;
            tempSortStaff[j][5] = allStaff[j].staffAddress;
            tempSortStaff[j][6] = allStaff[j].staffRole;
            tempSortStaff[j][7] = allStaff[j].staffTitle;
            tempSortStaff[j][8] = allStaff[j].staffPhoneNumber;
            tempSortStaff[j][9] = allStaff[j].staffAdmin;
        }
    }
    
    /**
     * functionality behind searching for a staff record
     */
    public int searchByStaffID(String searchStaff)
    {
        int foundAtArrayLocation = -1;
        
        for (int i=0; i<totalStaff;i++)
        {
            Staff currentItemBeingComparedFromStaffList = new Staff();
            currentItemBeingComparedFromStaffList = allStaff[i]; // assigns staffID in index point [i] to currentItemBeingComparedFromStaffList
            if (currentItemBeingComparedFromStaffList.staffID.equals(searchStaff)) // compares staffID of currentItem with searchStaff
            {
                foundAtArrayLocation = i; // assigns index point of match to foundAtArrayLocation
            }
        }
        
        return foundAtArrayLocation;
    }
}