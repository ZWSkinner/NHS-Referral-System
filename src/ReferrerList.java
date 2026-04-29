import java.io.*;
import java.util.*;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
public class ReferrerList
{
    Scanner inputScanner = new Scanner(System.in);
    Encryption e  = new Encryption();
    Referrer[] allReferrer = new Referrer[1000];
    int totalReferrer = 0;
    int totalReferrersInFile = 0;

    /**
     * adds the object tempReferrer to the allReferrer array
     */
    public void addReferrerToList(Referrer tempReferrer)
    {
        allReferrer[totalReferrer] = tempReferrer;
        totalReferrer++;
    }

    /**
     * iterates through the file and adds each record to a temporary object and adds to the array
     */
    public void readReferrerDataFromFile()
    {
        allReferrer = new Referrer[1000];
        totalReferrer = 0;
        try
        {
            System.out.println("Read referrer start: " + System.nanoTime());
            BufferedReader br = new BufferedReader(new FileReader("ReferrerData.txt"));
            String tempString = br.readLine();
            // iteration and temp object assigning 
            while(tempString != null)
            {
                String DecryptedData = e.decryption(tempString);
                String[] splitData = DecryptedData.split(",");
                Referrer tempReferrerObj = new Referrer();
                tempReferrerObj.referrerID = splitData[0];
                tempReferrerObj.referrerForename = splitData[1];
                tempReferrerObj.referrerSurname = splitData[2];
                tempReferrerObj.referrerRole = splitData[3];
                tempReferrerObj.referrerTitle = splitData[4];
                tempReferrerObj.referrerHospital = splitData[5];
                tempReferrerObj.referrerDepartment = splitData[6];
                addReferrerToList(tempReferrerObj);
                tempString = br.readLine();
            }
            System.out.println("Read referrer end: " + System.nanoTime());
            br.close();
        }
        catch (Exception e)
        {
            System.out.println("An error occured while trying to read the referrer data file.");
            System.out.println(e);
        }
    }

    /**
     * writes the array to the file and encrypts the data
     */
    public void writeReferrerDataToFile()
    {
        try 
        {
            FileWriter fw = new FileWriter("ReferrerData.txt",true);

            String unencryptedData = allReferrer[totalReferrer - 1].toString();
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
     * takes the selected record number as an argument and and deletes that record
     */
    public void deleteReferrerDataFromFile(int deleteItem)
    {
        try 
        {

            if (deleteItem == -1)
            {
                return;
            }
            if (deleteItem < 0 || deleteItem >= totalReferrer)
            {
                JOptionPane.showMessageDialog(null,"Invalid Integer");
            }

            //shifts all items after item intended for deletion
            for (int i = deleteItem; i < totalReferrer-1; i++)
            {
                allReferrer[i] = allReferrer[i+1];
            }

            //clears the end item
            allReferrer[totalReferrer - 1] = null;
            totalReferrer--;

            try
            {
                FileWriter fw = new FileWriter("ReferrerData.txt");
                for (int i=0; i<totalReferrer;i++)
                {
                    String unencrypted = allReferrer[i].toString();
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
            System.out.println("An error occured in writing to the referrerData.txt file");
            System.out.println(e);
        }
    }

    /**
     * takes the number of the selected row and writes the updated record to that index / record number in the file.
     */
    public void updateReferrerDataToFile(int updateRow)
    {

        try
        {

            if (updateRow == -1)
            {
                return;
            }
            if (updateRow < 0 || updateRow >= totalReferrer)
            {
                JOptionPane.showMessageDialog(null, "Invalid integer");
                return;
            }

            try
            {
                FileWriter fw = new FileWriter("ReferrerData.txt");
                for (int i=0; i < totalReferrer; i++)
                {
                    String unencryptedData = allReferrer[i].toString();
                    String encryptedData = e.encryption(unencryptedData);
                    fw.write(encryptedData);
                    fw.write("\r\n");
                }

                fw.close();
            }
            catch (Exception e)
            {
                JOptionPane.showMessageDialog(null,"an error occurred in updating the Referrer file");
                System.out.println(e);
            }
        }
        catch (Exception e)
        {
            System.out.println(e);
        }
    }

    /**
     * Compares the ID of each ID in the file and if there is a match then a new ID is generated
     */
    public String compareReferrerID(String referrerIDTemp)
    {

        try
        {
            BufferedReader br = new BufferedReader(new FileReader("ReferrerData.txt"));
            String tempString = br.readLine();
            while(tempString != null)
            {
                String DecryptedData = e.decryption(tempString);
                String[] splitData = DecryptedData.split(",");
                while(referrerIDTemp.equals(splitData[0]))
                {
                    IDGenerator idg = new IDGenerator();
                    referrerIDTemp = idg.referrerIDGenerator();
                }
                tempString = br.readLine();
            }
        }
        catch (Exception e)
        {
            System.out.println("An error occured while trying to read the referrer data file during the ID check process.");
            System.out.println(e);
        }
        return referrerIDTemp;
    }

    /**
     * compares the surname of an item in a certain index and the next and sorts into descending order
     */
    public void sortBySurnameDescending()
    {
        for (int i=0; i<totalReferrer;i++)
        {
            boolean swapMade = false;
            for (int k=0; k<totalReferrer-1;k++)
            {
                Referrer tempReferrer1 = new Referrer(); // creates temporary staff object
                tempReferrer1 = allReferrer[k]; // assigns staff record at current index to tempStaff1
                Referrer tempReferrer2 = new Referrer(); // creates second temporary staff object
                tempReferrer2 = allReferrer[k+1]; // assign staff record at current index to tempStaff"
                if (tempReferrer1.referrerSurname.compareTo(tempReferrer2.referrerSurname)>0)
                {
                    Referrer tempReferrer3 = new Referrer(); // creates third temporary object
                    tempReferrer3 = allReferrer[k]; // assigns the item at the current index of allStaff in the third staff object 
                    allReferrer[k] = allReferrer[k+1]; //assigns the next index of allStaff to the current index
                    allReferrer[k+1] = tempReferrer3; // assigns the value of temp staff object 3 to the next index
                    swapMade = true; // sets swapMade to true 
                }
            }
            if (swapMade == false)
            {
                break;
            }
        }
        String[][] tempSortReferrers = new String[totalReferrer][7];
        for (int j=0; j<totalReferrer;j++)
        {
            tempSortReferrers[j][0] = allReferrer[j].referrerID;
            tempSortReferrers[j][0] = allReferrer[j].referrerForename;
            tempSortReferrers[j][0] = allReferrer[j].referrerSurname;
            tempSortReferrers[j][0] = allReferrer[j].referrerRole;
            tempSortReferrers[j][0] = allReferrer[j].referrerTitle;
            tempSortReferrers[j][0] = allReferrer[j].referrerHospital;
            tempSortReferrers[j][0] = allReferrer[j].referrerDepartment;
        }
    }

    /**
     * compares the surname of an item in a certain index and the next and sorts into ascending order
     */
    public void sortBySurnameAscending()
    {
        for (int i=0; i<totalReferrer;i++)
        {
            boolean swapMade = false;
            for (int k=0; k<totalReferrer-1;k++)
            {
                Referrer tempReferrer1 = new Referrer(); // creates temporary staff object
                tempReferrer1 = allReferrer[k]; // assigns staff record at current index to tempStaff1
                Referrer tempReferrer2 = new Referrer(); // creates second temporary staff object
                tempReferrer2 = allReferrer[k+1]; // assign staff record at current index to tempStaff"
                if (tempReferrer1.referrerSurname.compareTo(tempReferrer2.referrerSurname)<0)
                {
                    Referrer tempReferrer3 = new Referrer(); // creates third temporary object
                    tempReferrer3 = allReferrer[k]; // assigns the item at the current index of allStaff in the third staff object 
                    allReferrer[k] = allReferrer[k+1]; //assigns the next index of allStaff to the current index
                    allReferrer[k+1] = tempReferrer3; // assigns the value of temp staff object 3 to the next index
                    swapMade = true; // sets swapMade to true 
                }
            }
            if (swapMade == false)
            {
                break;
            }
        }
        String[][] tempSortReferrers = new String[totalReferrer][7];
        for (int j=0; j<totalReferrer;j++)
        {
            tempSortReferrers[j][0] = allReferrer[j].referrerID;
            tempSortReferrers[j][0] = allReferrer[j].referrerForename;
            tempSortReferrers[j][0] = allReferrer[j].referrerSurname;
            tempSortReferrers[j][0] = allReferrer[j].referrerRole;
            tempSortReferrers[j][0] = allReferrer[j].referrerTitle;
            tempSortReferrers[j][0] = allReferrer[j].referrerHospital;
            tempSortReferrers[j][0] = allReferrer[j].referrerDepartment;
        }
    }

    /**
     * takes the input of the search term from the GUI class and iterates through the referrer array comparing to each ID and returns the index location
     */
    public int searchByReferrerID(String searchReferrer)
    {
        int foundAtArrayLocation=-1;

        for (int i=0; i<totalReferrer;i++)
        {
            Referrer currentItemBeingComparedFromReferrerList = new Referrer();
            currentItemBeingComparedFromReferrerList = allReferrer[i]; // assigns referrerID in index point [i] to currentItemBeingComparedFromReferrerList
            if (currentItemBeingComparedFromReferrerList.referrerID.equals(searchReferrer)) // compares referrerID of currentItem with searchReferrer
            {
                foundAtArrayLocation = i; // assigns index point of match to foundAtArrayLocation
            }
        }

        return foundAtArrayLocation;
    }
}
