import java.io.*;
import java.util.*;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
public class TestList
{
    Scanner inputScanner = new Scanner(System.in);
    Encryption e = new Encryption();
    Test[] allTest = new Test[1000];
    int totalTest = 0;
    int totalTestInFile = 0;
    
    /**
     * adds test record to the allTest array
     */
    public void addTestToList(Test tempTest)
    {
        allTest[totalTest] = tempTest;
        totalTest++;
    }
    
    /**
     * read data from the file and puts into the allTest array
     */
    public void readTestDataFromFile()
    {
        allTest = new Test[1000];
        totalTest = 0;
        try
        {
            
            BufferedReader br = new BufferedReader(new FileReader("TestData.txt"));
            String tempString = br.readLine();
            System.out.println("Read test start: " + System.nanoTime());
            while(tempString != null)
            {
                String DecryptedData = e.decryption(tempString);
                String[] splitData = DecryptedData.split(",");
                Test tempTestObj = new Test();
                tempTestObj.testID = splitData[0];
                tempTestObj.testName = splitData[1];
                tempTestObj.testRoom = splitData[2];
                tempTestObj.typeOfTest = splitData[3];
                addTestToList(tempTestObj);
                tempString = br.readLine();
            }
            
            System.out.println("Read test end: " + System.nanoTime());
            br.close();
        }
        catch (Exception e)
        {
            System.out.println("An error occured while trying to read the test data file.");
            System.out.println(e);
        }
    }
    
    /**
     * writes test details to file
     */
    public void writeTestDataToFile()
    {
        try 
        {
            FileWriter fw = new FileWriter("TestData.txt",true);
            
            String unencryptedData = allTest[totalTest - 1].toString();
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
     * deletes test details from file
     */
    public void deleteTestDataFromFile(int deleteItem)
    {
        try
        {
            
            if (deleteItem == -1)
            {
                return;
            }
            
            if (deleteItem < 0 || deleteItem >= totalTest)
            {
                JOptionPane.showMessageDialog(null,"Invalid Integer");
            }
            
            //shifts the items after the deleted item
            for (int i=deleteItem; i < totalTest;i++)
            {
                allTest[i] = allTest[i+1];
            }
            
            //clears the end item
            allTest[totalTest - 1] = null;
            totalTest--;
            
            try 
            {
                FileWriter fw = new FileWriter("TestData.txt");
                for (int i=0; i<totalTest; i++)
                {
                    String unencrypted = allTest[i].toString();
                    String encrypted = e.encryption(unencrypted);
                    fw.write(encrypted);
                    fw.write("\r\n");
                }
                
                fw.close();
            }
            catch (Exception e)
            {
                System.out.println("An error occured");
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
    public void updateTestDataToFile(int updateRow)
    {
        
        try
        {
            
            if (updateRow == -1)
            {
                return;
            }
            
            if (updateRow < 0 || updateRow >= totalTest)
            {
                JOptionPane.showMessageDialog(null, "Invalid integer");
                return;
            }
            
            
            // rewrites text file with updated item
            try
            {
                FileWriter fw = new FileWriter("TestData.txt");
                for (int i=0; i<totalTest;i++)
                {
                    String unencryptedData = allTest[i].toString();
                    String encryptedData = e.encryption(unencryptedData);
                    fw.write(encryptedData);
                    fw.write("\r\n");
                }
                
                fw.close();
            }
            catch (Exception e)
            {
                JOptionPane.showMessageDialog(null,"an error occurred in updating the Test file");
                System.out.println(e);
            }
        }
        catch (Exception e)
        {
            JOptionPane.showMessageDialog(null,"updating the test file unsuccessful");
            System.out.println(e);
        }
    }
    
    /**
     * compares the generated test ID and if there is a match then it generates another one
     */
    public void compareTestID(String testIDTemp)
    {
        
        try
        {
            BufferedReader br = new BufferedReader(new FileReader("TestData.txt"));
            String tempString = br.readLine();
            while(tempString != null)
            {
                String DecryptedData = e.decryption(tempString);
                String[] splitData = DecryptedData.split(",");
                while(testIDTemp.equals(splitData[0]))
                {
                    IDGenerator idg = new IDGenerator();
                    testIDTemp = idg.testIDGenerator();
                }
                tempString = br.readLine();
            }
        }
        catch (Exception e)
        {
            System.out.println("An error occured while trying to read the test data file during the ID check process.");
            System.out.println(e);
        }
    }
    
    /**
     * Sorts test by surname in descending order.
     */
    public void sortByTestNameAscending()
    {
        for (int i=0; i<totalTest;i++)
        {
            boolean swapMade = false;
            for (int k=0; k<totalTest-1;k++)
            {
                Test tempTest1 = new Test(); // creates temporary staff object
                tempTest1 = allTest[k]; // assigns staff record at current index to tempStaff1
                Test tempTest2 = new Test(); // creates second temporary staff object
                tempTest2 = allTest[k+1]; // assign staff record at current index to tempStaff"
                if (tempTest1.testName.compareTo(tempTest2.testName)<0)
                {
                    Test tempTest3 = new Test(); // creates third temporary object
                    tempTest3= allTest[k]; // assigns the item at the current index of allStaff in the third staff object 
                    allTest[k] = allTest[k+1]; //assigns the next index of allStaff to the current index
                    allTest[k+1] = tempTest3; // assigns the value of temp staff object 3 to the next index
                    swapMade = true; // sets swapMade to true 
                }
            }
            if (swapMade == false)
            {
                break;
            }
        }
        for (int j=0; j<totalTest;j++)
        {
            System.out.println(allTest[j]); // outputs the result
        }
    }
    
    /**
     * Sorts tests by surname in Ascending order.
     */
    public void sortByTestNameDescending()
    {
        for (int i=0; i<totalTest;i++)
        {
            boolean swapMade = false;
            for (int k=0; k<totalTest-1;k++)
            {
                Test tempTest1 = new Test(); // creates temporary staff object
                tempTest1 = allTest[k]; // assigns staff record at current index to tempStaff1
                Test tempTest2 = new Test(); // creates second temporary staff object
                tempTest2 = allTest[k+1]; // assign staff record at current index to tempStaff"
                if (tempTest1.testName.compareTo(tempTest2.testName)>0)
                {
                    Test tempTest3 = new Test(); // creates third temporary object
                    tempTest3= allTest[k]; // assigns the item at the current index of allStaff in the third staff object 
                    allTest[k] = allTest[k+1]; //assigns the next index of allStaff to the current index
                    allTest[k+1] = tempTest3; // assigns the value of temp staff object 3 to the next index
                    swapMade = true; // sets swapMade to true 
                }
            }
            if (swapMade == false)
            {
                break;
            }
        }
        for (int j=0; j<totalTest;j++)
        {
            System.out.println(allTest[j]); // outputs the result
        }
    }
    
    /**
     * functionality behind searching for a test record
     */
    public int searchByTestID(String searchTest)
    {
        int foundAtArrayLocation=-1;
        
        
        for (int i=0; i<totalTest;i++)
        {
            Test currentItemBeingComparedFromTestList = new Test();
            currentItemBeingComparedFromTestList = allTest[i]; // assigns patientID in index point [i] to currentItemBeingComparedFromPatientList
            if (currentItemBeingComparedFromTestList.testID.equals(searchTest)) // compares referrerID of currentItem with searchPatient
            {
                foundAtArrayLocation = i; // assigns index point of match to foundAtArrayLocation
            }
        }

        return foundAtArrayLocation;
    }
    
}
