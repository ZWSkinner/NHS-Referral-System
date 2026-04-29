import java.io.*;
import java.util.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class ReferralList
{
    Scanner inputScanner = new Scanner(System.in);
    Encryption e = new Encryption();
    DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    StringBuilder listOfUrgentReferrals = new StringBuilder();
    Referral[] allReferral = new Referral[5000];
    int totalReferral = 0;
    int totalReferralInFile = 0;
    
    Referral[] completedReferrals = new Referral[1000];
    /**
     * adds the referral object data passed into it to the allReferral array
     */
    public void addReferralToList(Referral tempReferral)
    {
        allReferral[totalReferral] = tempReferral;
        totalReferral++;
    }
    
    /**
     * Reads the file and adds each record's data split by commas into a temporary object and added to the allReferral array
     */
    public void readReferralDataFromFile()
    {
        System.out.println("read referral file");
        allReferral = new Referral[5000];
        totalReferral = 0;
        try
        {
            System.out.println("Read referral start: " + System.nanoTime());
            BufferedReader br = new BufferedReader(new FileReader("ReferralData.txt"));
            String tempString = br.readLine();
            while(tempString != null)
            {
                String DecryptedData = e.decryption(tempString);
                String[] splitData = DecryptedData.split(",");
                Referral tempReferralObj = new Referral();
                tempReferralObj.referralID = splitData[0];
                tempReferralObj.referralNhsID = splitData[1];
                tempReferralObj.referralReferrerID = splitData[2];
                tempReferralObj.referralDate = splitData[3];
                tempReferralObj.referralRAG = splitData[4];
                tempReferralObj.referralDone = splitData[5];
                addReferralToList(tempReferralObj);
                tempString = br.readLine();
            }
            System.out.println("Read referral end: " + System.nanoTime());
            br.close();
        }
        catch (Exception e)
        {
            System.out.println("An error occured while trying to read the referral data file. method: readReferralDataFromFile()");
            System.out.println(e);
        }
    }
    
    /**
     * writes the data from the array and passes it through an encryption function
     * and writing the encrypted data to the file
     */
    public void writeReferralDataToFile()
    {
        System.out.println("writes referral file");
        try 
        {
            FileWriter fw = new FileWriter("ReferralData.txt",true); // overwrite
            
            String unencryptedData = allReferral[totalReferral - 1].toString();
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
     * recieves the row number as a parameter and deletes that record from the file and the rewrites it.
     */

    public void deleteReferralDataFromFile(int deleteItem)
    {
        System.out.println("deleted referral");
        try 
        {
            
            if (deleteItem == -1)
            {
                return;
            }
            
            if (deleteItem < 0 || deleteItem >= totalReferral)
            {
                JOptionPane.showMessageDialog(null,"Invalid Integer");
            }
            
            //shifts all items after item inteded for deletion
            for (int i = deleteItem; i < totalReferral-1; i++)
            {
                allReferral[i] = allReferral[i+1];
            }
            
            //clears the end item
            allReferral[totalReferral - 1] = null;
            totalReferral--;
            
            try
            {
                FileWriter fw = new FileWriter("ReferralData.txt");
                for (int i=0; i<totalReferral;i++)
                {
                    String unencrypted = allReferral[i].toString();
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
     * takes the selected row and passes it as an argument and rewrites the whole file with the updated array.
     */
    public void updateReferralDataToFile(int updateRow)
    {
        try
        {
            
            if (updateRow == -1)
            {
                return;
            }
            
            if (updateRow < 0 || updateRow >= totalReferral)
            {
                JOptionPane.showMessageDialog(null, "Invalid integer");
                return;
            }
            
            // rewrites text file with updated item
            try
            {
                FileWriter fw = new FileWriter("ReferralData.txt");
                for (int i=0; i<totalReferral;i++)
                {
                    String unencryptedData = allReferral[i].toString();
                    String encryptedData = e.encryption(unencryptedData);
                    fw.write(encryptedData);
                    fw.write("\r\n");
                }
                
                fw.close();
            }
            catch (Exception e)
            {
                JOptionPane.showMessageDialog(null,"an error occurred in updating the Referral file");
                System.out.println(e);
            }
        }
        catch (Exception e)
        {
            JOptionPane.showMessageDialog(null,"update Referral unsuccessful");
            System.out.println(e);
        }
    }
    
    /**
     * compares the initially generated ID and generates another one
     */
    public String compareReferralID(String referralIDTemp)
    {
        
        try
        {
            BufferedReader br = new BufferedReader(new FileReader("ReferralData.txt"));
            String tempString = br.readLine();
            while(tempString != null)
            {
                String DecryptedData = e.decryption(tempString);
                String[] splitData = DecryptedData.split(",");
                while(referralIDTemp.equals(splitData[0]))
                {
                    IDGenerator idg = new IDGenerator();
                    referralIDTemp = idg.referralIDGenerator();
                }
                tempString = br.readLine();
            }
        }
        catch (Exception e)
        {
            System.out.println("An error occured while trying to read the referral data file during the ID check process.");
            System.out.println(e);
        }
        System.out.println(referralIDTemp);
        return referralIDTemp;
    }
    
    /**
     * Sorts referral by surname in Descending order.
     */
    public void sortByReferralNhsIDDescending()
    {
        for (int i=0; i<totalReferral;i++)
        {
            boolean swapMade = false;
            for (int k=0; k<totalReferral-1;k++)
            {
                Referral tempReferral1 = new Referral(); // creates temporary staff object
                tempReferral1 = allReferral[k]; // assigns staff record at current index to tempStaff1
                Referral tempReferral2 = new Referral(); // creates second temporary staff object
                tempReferral2 = allReferral[k+1]; // assign staff record at current index to tempStaff"
                if (tempReferral1.referralNhsID.compareTo(tempReferral2.referralNhsID)<0)
                {
                    Referral tempReferral3 = new Referral(); // creates third temporary object
                    tempReferral3= allReferral[k]; // assigns the item at the current index of allStaff in the third staff object 
                    allReferral[k] = allReferral[k+1]; //assigns the next index of allStaff to the current index
                    allReferral[k+1] = tempReferral3; // assigns the value of temp staff object 3 to the next index
                    swapMade = true; // sets swapMade to true 
                }
            }
            if (swapMade == false)
            {
                break;
            }
        }
        String[][] tempSortReferral = new String[totalReferral][6];
        for (int j=0; j<totalReferral;j++)
        {
            tempSortReferral[j][0] = allReferral[j].referralID;
            tempSortReferral[j][1] = allReferral[j].referralNhsID;
            tempSortReferral[j][2] = allReferral[j].referralReferrerID;
            tempSortReferral[j][3] = allReferral[j].referralDate;
            tempSortReferral[j][4] = allReferral[j].referralRAG;
            tempSortReferral[j][5] = allReferral[j].referralDone + "";
        }
    }
    
    /**
     * Sorts patient by surname in ascending order.
     */
    public void sortByReferralNhsIDAscending()
    {
        for (int i=0; i<totalReferral;i++)
        {
            boolean swapMade = false;
            for (int k=0; k<totalReferral-1;k++)
            {
                Referral tempReferral1 = new Referral(); // creates temporary referral object
                tempReferral1 = allReferral[k]; // assigns referral record at current index to tempReferral1
                Referral tempReferral2 = new Referral(); // creates second temporary referral object
                tempReferral2 = allReferral[k+1]; // assign staff record at current index to tempReferral2
                if (tempReferral1.referralNhsID.compareTo(tempReferral2.referralNhsID)>0)
                {
                    Referral tempReferral3 = new Referral(); // creates third temporary object
                    tempReferral3= allReferral[k]; // assigns the item at the current index of allReferral in the third referral object 
                    allReferral[k] = allReferral[k+1]; //assigns the next index of allReferral to the current index
                    allReferral[k+1] = tempReferral3; // assigns the value of temp referral object 3 to the next index
                    swapMade = true; // sets swapMade to true 
                }
            }
            if (swapMade == false)
            {
                break;
            }
        }
        String[][] tempSortReferral = new String[totalReferral][6];
        for (int j=0; j<totalReferral;j++)
        {
            tempSortReferral[j][0] = allReferral[j].referralID;
            tempSortReferral[j][1] = allReferral[j].referralNhsID;
            tempSortReferral[j][2] = allReferral[j].referralReferrerID;
            tempSortReferral[j][3] = allReferral[j].referralDate;
            tempSortReferral[j][4] = allReferral[j].referralRAG;
            tempSortReferral[j][5] = allReferral[j].referralDone;
        }
    }
    
    /**
     * sorts referrals by date in ascending order
     */
    public void sortByDateAscending()
    {
        for (int i=0; i<totalReferral;i++)
        {
            boolean swapMade = false;
            for (int k=0; k<totalReferral-1;k++)
            {
                Referral tempReferral1 = new Referral(); // creates temporary staff object
                tempReferral1 = allReferral[k]; // assigns staff record at current index to tempStaff1
                Referral tempReferral2 = new Referral(); // creates second temporary staff object
                tempReferral2 = allReferral[k+1]; // assign staff record at current index to tempStaff"
                LocalDate referralDate1 = LocalDate.parse(tempReferral1.referralDate, dateFormatter);
                LocalDate referralDate2 = LocalDate.parse(tempReferral2.referralDate, dateFormatter);
                if (referralDate1.compareTo(referralDate2)>0)
                {
                    Referral tempReferral3 = new Referral(); // creates third temporary object
                    tempReferral3= allReferral[k]; // assigns the item at the current index of allStaff in the third staff object 
                    allReferral[k] = allReferral[k+1]; //assigns the next index of allStaff to the current index
                    allReferral[k+1] = tempReferral3; // assigns the value of temp staff object 3 to the next index
                    swapMade = true; // sets swapMade to true 
                }
            }
            if (swapMade == false)
            {
                break;
            }
        }
        String[][] tempSortReferral = new String[totalReferral][6];
        for (int j=0; j<totalReferral;j++)
        {
            tempSortReferral[j][0] = allReferral[j].referralID;
            tempSortReferral[j][1] = allReferral[j].referralNhsID;
            tempSortReferral[j][2] = allReferral[j].referralReferrerID;
            tempSortReferral[j][3] = allReferral[j].referralDate;
            tempSortReferral[j][4] = allReferral[j].referralRAG;
            tempSortReferral[j][5] = allReferral[j].referralDone;
        }
    }
    
    /**
     * sorts referrals by date in descending order
     */
    public void sortByDateDescending()
    {
        for (int i=0; i<totalReferral;i++)
        {
            boolean swapMade = false;
            for (int k=0; k<totalReferral-1;k++)
            {
                Referral tempReferral1 = new Referral(); // creates temporary staff object
                tempReferral1 = allReferral[k]; // assigns staff record at current index to tempStaff1
                Referral tempReferral2 = new Referral(); // creates second temporary staff object
                tempReferral2 = allReferral[k+1]; // assign staff record at current index to tempStaff"
                LocalDate referralDate1 = LocalDate.parse(tempReferral1.referralDate, dateFormatter);
                LocalDate referralDate2 = LocalDate.parse(tempReferral2.referralDate, dateFormatter);
                if (referralDate1.compareTo(referralDate2)<0)
                {
                    Referral tempReferral3 = new Referral(); // creates third temporary object
                    tempReferral3= allReferral[k]; // assigns the item at the current index of allStaff in the third staff object 
                    allReferral[k] = allReferral[k+1]; //assigns the next index of allStaff to the current index
                    allReferral[k+1] = tempReferral3; // assigns the value of temp staff object 3 to the next index
                    swapMade = true; // sets swapMade to true 
                }
            }
            if (swapMade == false)
            {
                break;
            }
        }
        String[][] tempSortReferral = new String[totalReferral][6];
        for (int j=0; j<totalReferral;j++)
        {
            tempSortReferral[j][0] = allReferral[j].referralID;
            tempSortReferral[j][1] = allReferral[j].referralNhsID;
            tempSortReferral[j][2] = allReferral[j].referralReferrerID;
            tempSortReferral[j][3] = allReferral[j].referralDate;
            tempSortReferral[j][4] = allReferral[j].referralRAG;
            tempSortReferral[j][5] = allReferral[j].referralDone;
        }
    }
    
    public void sortByReferralUrgentDescending()
    {
        
        for (int i=0; i< totalReferral;i++)
        {
            boolean swapMade = false;
            for (int j=0; j<totalReferral-1;j++)
            {
                Referral tempReferral1 = new Referral(); // creates temporary staff object
                tempReferral1 = allReferral[j]; // assigns staff record at current index to tempStaff1
                Referral tempReferral2 = new Referral(); // creates second temporary staff object
                tempReferral2 = allReferral[j+1]; // assign staff record at current index to tempStaff"
                if(tempReferral1.referralDone.equals("Not Done"))
                {
                    Referral tempReferral3 = new Referral(); // creates third temporary object
                        tempReferral3= allReferral[j]; // assigns the item at the current index of allStaff in the third staff object 
                        allReferral[j] = allReferral[j+1]; //assigns the next index of allStaff to the current index
                        allReferral[j+1] = tempReferral3; // assigns the value of temp staff object 3 to the next index
                        swapMade = true; // sets swapMade to true     
                }
            }
            for (int k=0; k<totalReferral-1;k++)
            {
                Referral tempReferral1 = new Referral(); // creates temporary staff object
                tempReferral1 = allReferral[k]; // assigns staff record at current index to tempStaff1
                Referral tempReferral2 = new Referral(); // creates second temporary staff object
                tempReferral2 = allReferral[k+1]; // assign staff record at current index to tempStaff"
                if(tempReferral1.referralDone.equals("Completed"))
                {
                    Referral tempReferral3 = new Referral(); // creates third temporary object
                        tempReferral3= allReferral[k]; // assigns the item at the current index of allStaff in the third staff object 
                        allReferral[k] = allReferral[k+1]; //assigns the next index of allStaff to the current index
                        allReferral[k+1] = tempReferral3; // assigns the value of temp staff object 3 to the next index
                        swapMade = true; // sets swapMade to true     
                }
            }
            if (swapMade == false)
            {
                break;
            }
        }
        
    }
    
    public void sortByReferralUrgentAscending()
    {
        
        for (int i=0; i< totalReferral;i++)
        {
            boolean swapMade = false;
            for (int j=0; j<totalReferral-1;j++)
            {
                Referral tempReferral1 = new Referral(); // creates temporary staff object
                tempReferral1 = allReferral[j]; // assigns staff record at current index to tempStaff1
                Referral tempReferral2 = new Referral(); // creates second temporary staff object
                tempReferral2 = allReferral[j+1]; // assign staff record at current index to tempStaff"
                if(tempReferral1.referralDone.equals("Completed"))
                {
                    Referral tempReferral3 = new Referral(); // creates third temporary object
                        tempReferral3= allReferral[j]; // assigns the item at the current index of allStaff in the third staff object 
                        allReferral[j] = allReferral[j+1]; //assigns the next index of allStaff to the current index
                        allReferral[j+1] = tempReferral3; // assigns the value of temp staff object 3 to the next index
                        swapMade = true; // sets swapMade to true     
                }
            }
            for (int k=0; k<totalReferral-1;k++)
            {
                Referral tempReferral1 = new Referral(); // creates temporary staff object
                tempReferral1 = allReferral[k]; // assigns staff record at current index to tempStaff1
                Referral tempReferral2 = new Referral(); // creates second temporary staff object
                tempReferral2 = allReferral[k+1]; // assign staff record at current index to tempStaff"
                if(tempReferral1.referralDone.equals("Not Done"))
                {
                    Referral tempReferral3 = new Referral(); // creates third temporary object
                    tempReferral3= allReferral[k]; // assigns the item at the current index of allStaff in the third staff object 
                    allReferral[k] = allReferral[k+1]; //assigns the next index of allStaff to the current index
                    allReferral[k+1] = tempReferral3; // assigns the value of temp staff object 3 to the next index
                    swapMade = true; // sets swapMade to true     
                }
            }
            if (swapMade == false)
            {
                break;
            }
        }
        
    }
    
    /**
     * takes the patientID passed into the method and compares it to each ID in the file
     * and if there is a match then it returns the index location
     */
    public int searchByReferralID(String searchReferral)
    {
        int foundAtArrayLocation=-1;
        
        
        for (int i=0; i<totalReferral;i++)
        {
            Referral currentItemBeingComparedFromReferralList = new Referral();
            currentItemBeingComparedFromReferralList = allReferral[i]; // assigns referralID in index point [i] to currentItemBeingComparedFromReferralList
            if (currentItemBeingComparedFromReferralList.referralID.equals(searchReferral)) // compares referralID of currentItem with searchReferral
            {
                foundAtArrayLocation = i; // assigns index point of match to foundAtArrayLocation
            }
        }

        return foundAtArrayLocation;
    }
    
    /**
     * searches using the status of the referral completion state
     */
    public int searchByReferralDone()
    {
        int numOfIncompleteReferrals = 0;
        
        try{
            for (int i=0; i<totalReferral; i++)
            {
                Referral currentItemBeingComparedFromReferralList = new Referral();
                currentItemBeingComparedFromReferralList = allReferral[i];
                if(currentItemBeingComparedFromReferralList.referralDone.equals("Not Done"))
                {
                    numOfIncompleteReferrals++;
                }
            }
            
            
        }
        catch (Exception e)
        {
            System.out.println("An error occured when trying to read number of incomplete referrals");
        }
        return numOfIncompleteReferrals;
    }
    
    /**
     * determines the first 3 referrals in the file that are incomplete and returns the list of them
     */
    public String findFirst3ReferralUrgent()
    {
        listOfUrgentReferrals.append("0");
        int first3Urgent = 0;
        while (first3Urgent<2)
        {
            for(int i=0; i<totalReferral; i++)
            {
                Referral currentItemToDetermineUrgency = new Referral();
                currentItemToDetermineUrgency = allReferral[i];
                if(currentItemToDetermineUrgency.referralDone.equals("Not Done"))
                {
                    listOfUrgentReferrals.append("," +currentItemToDetermineUrgency.referralID);
                    first3Urgent++;
                }
                System.out.println(listOfUrgentReferrals);
            }
        }
        System.out.println(listOfUrgentReferrals + "");
        return listOfUrgentReferrals + "";
    }
    
    
}
