import java.io.*;
import java.util.*;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class PatientList
{
    Scanner inputScanner = new Scanner(System.in);
    Patient[] allPatient = new Patient[1000];
    Encryption e = new Encryption();
    DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    
    int totalPatient = 0;
    int totalPatientsInFile = 0;
    
    
    /**
     *Adds patient record to allPatient array
     */
    public void addPatientToList(Patient tempPatient)
    {
        allPatient[totalPatient] = tempPatient;
        totalPatient++;
    }
    
    /**
     * reads data from the relevant file and populates the allPatient array with that data
     */
    public void readPatientDataFromFile()
    {
        allPatient = new Patient[1000];
        totalPatient = 0;
        try
        {
            System.out.println("Read patient start: " + System.nanoTime());
            BufferedReader br = new BufferedReader(new FileReader("PatientData.txt"));
            String tempString = br.readLine();
            //iterates through the file and splitd each line by comma and adds to a temporary patient object
            while(tempString != null)
            {
                String DecryptedData = e.decryption(tempString);
                String[] splitData = DecryptedData.split(",");
                Patient tempPatientObj = new Patient();
                tempPatientObj.nhsID = splitData[0];
                tempPatientObj.patientForename = splitData[1];
                tempPatientObj.patientSurname = splitData[2];
                tempPatientObj.patientDOB = splitData[3];
                tempPatientObj.patientTitle = splitData[4];
                tempPatientObj.patientHospitalReferredFrom = splitData[5];
                tempPatientObj.patientTest = splitData[6];
                addPatientToList(tempPatientObj);
                tempString = br.readLine();
            }
            System.out.println("Read patient end: " + System.nanoTime());
            br.close();
        }
        catch (Exception e)
        {
            System.out.println("An error occured while trying to read the patient data file.");
            System.out.println(e);
        }
        
    }
    
    /**
     * writes data from the allPatient array to the file
     */
    public void writePatientDataToFile()
    {
        try 
        {
            FileWriter fw = new FileWriter("PatientData.txt",true);
            
            String unencryptedData = allPatient[totalPatient - 1].toString();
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
    public void deletePatientDataFromFile(int deleteItem)
    {
        try
        {
            
            if (deleteItem == -1)
            {
                return;
            }
            
            if (deleteItem < 0 || deleteItem >= totalPatient)
            {
                JOptionPane.showMessageDialog(null,"Invalid Integer");
                return;
            }
            
            //shifts all items after item intended for deletion
            for (int i = deleteItem; i < totalPatient-1; i++)
            {
                allPatient[i] = allPatient[i+1];
            }
            
            //clears the end item
            allPatient[totalPatient - 1] = null;
            totalPatient--;
            
            try
            {
                FileWriter fw = new FileWriter("PatientData.txt");
                for (int i=0; i<totalPatient;i++)
                {
                    String unencrypted = allPatient[i].toString();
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
        catch(Exception e)
        {
            JOptionPane.showMessageDialog(null,"an error occurred in deleting the file");
            System.out.println(e);
        }
    }
    
    
    public void getUpateRecordValues(int updateRow)
    {
        Patient tempPatient = allPatient[updateRow];
        
    }
    
    /**
     * takes the selected row and passes it as an argument and rewrites the whole file with the updated array 
     */
    public void updatePatientDataToFile(int updateRow)
    {
        try
        {
            
            if (updateRow == -1)
            {
                return;
            }
            
            if (updateRow < 0 || updateRow >= totalPatient)
            {
                JOptionPane.showMessageDialog(null, "Invalid integer");
                return;
            }
            
            
            // rewrites text file with updated item
            try
            {
                FileWriter fw = new FileWriter("PatientData.txt");
                for (int i=0; i<totalPatient;i++)
                {
                    String unencryptedData = allPatient[i].toString();
                    String encryptedData = e.encryption(unencryptedData);
                    fw.write(encryptedData);
                    fw.write("\r\n");
                }
                
                fw.close();
            }
            catch (Exception e)
            {
                JOptionPane.showMessageDialog(null,"an error occurred in updating the Patient file");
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
     * Sorts patient by surname in descending order.
     */
    public void sortBySurnameDescending()
    {
        for (int i=0; i<totalPatient;i++)
        {
            boolean swapMade = false;
            for (int k=0; k<totalPatient-1;k++)
            {
                Patient tempPatient1 = new Patient(); // creates temporary staff object
                tempPatient1 = allPatient[k]; // assigns staff record at current index to tempStaff1
                Patient tempPatient2 = new Patient(); // creates second temporary staff object
                tempPatient2 = allPatient[k+1]; // assign staff record at current index to tempStaff"
                if (tempPatient1.patientSurname.compareTo(tempPatient2.patientSurname)>0)
                {
                    Patient tempPatient3 = new Patient(); // creates third temporary object
                    tempPatient3 = allPatient[k]; // assigns the item at the current index of allStaff in the third staff object 
                    allPatient[k] = allPatient[k+1]; //assigns the next index of allStaff to the current index
                    allPatient[k+1] = tempPatient3; // assigns the value of temp staff object 3 to the next index
                    swapMade = true; // sets swapMade to true 
                }
            }
            if (swapMade == false)
            {
                break;
            }
        }
        String[][] tempSortPatients = new String[totalPatient][7];
        for (int j=0; j<totalPatient;j++)
        {
            tempSortPatients[j][0] = allPatient[j].nhsID;
            tempSortPatients[j][1] = allPatient[j].patientForename;
            tempSortPatients[j][2] = allPatient[j].patientSurname;
            tempSortPatients[j][3] = allPatient[j].patientDOB;
            tempSortPatients[j][4] = allPatient[j].patientTitle;
            tempSortPatients[j][5] = allPatient[j].patientHospitalReferredFrom;
            tempSortPatients[j][6] = allPatient[j].patientTest;
        }
    }
    
    /**
     * Sorts patient by surname in ascending order.
     */
    public void sortBySurnameAscending()
    {
        for (int i=0; i<totalPatient;i++)
        {
            boolean swapMade = false;
            for (int k=0; k<totalPatient-1;k++)
            {
                Patient tempPatient1 = new Patient(); // creates temporary staff object
                tempPatient1 = allPatient[k]; // assigns staff record at current index to tempStaff1
                Patient tempPatient2 = new Patient(); // creates second temporary staff object
                tempPatient2 = allPatient[k+1]; // assign staff record at current index to tempStaff"
                if (tempPatient1.patientSurname.compareTo(tempPatient2.patientSurname)<0)
                {
                    Patient tempPatient3 = new Patient(); // creates third temporary object
                    tempPatient3 = allPatient[k]; // assigns the item at the current index of allStaff in the third staff object 
                    allPatient[k] = allPatient[k+1]; //assigns the next index of allStaff to the current index
                    allPatient[k+1] = tempPatient3; // assigns the value of temp staff object 3 to the next index
                    swapMade = true; // sets swapMade to true 
                }
            }
            if (swapMade == false)
            {
                break;
            }
        }
        String[][] tempSortPatients = new String[totalPatient][7];
        for (int j=0; j<totalPatient;j++)
        {
            tempSortPatients[j][0] = allPatient[j].nhsID;
            tempSortPatients[j][1] = allPatient[j].patientForename;
            tempSortPatients[j][2] = allPatient[j].patientSurname;
            tempSortPatients[j][3] = allPatient[j].patientDOB;
            tempSortPatients[j][4] = allPatient[j].patientTitle;
            tempSortPatients[j][5] = allPatient[j].patientHospitalReferredFrom;
            tempSortPatients[j][6] = allPatient[j].patientTest;
        }
    }
    
    /**
     * sorts the records in ascending date order
     */
    public void sortByPatientDOBAscending()
    {
        for (int i=0; i<totalPatient;i++)
        {
            boolean swapMade = false;
            for (int k=0; k<totalPatient-1;k++)
            {
                Patient tempPatient1 = new Patient(); // creates temporary staff object
                tempPatient1 = allPatient[k]; // assigns staff record at current index to tempStaff1
                Patient tempPatient2 = new Patient(); // creates second temporary staff object
                tempPatient2 = allPatient[k+1]; // assign staff record at current index to tempStaff"
                LocalDate LDPatientDOB1 = LocalDate.parse(tempPatient1.patientDOB, dateFormatter);
                LocalDate LDPatientDOB2 = LocalDate.parse(tempPatient2.patientDOB, dateFormatter);
                if (LDPatientDOB1.compareTo(LDPatientDOB2)>0)
                {
                    Patient tempPatient3 = new Patient(); // creates third temporary object
                    tempPatient3 = allPatient[k]; // assigns the item at the current index of allStaff in the third staff object 
                    allPatient[k] = allPatient[k+1]; //assigns the next index of allStaff to the current index
                    allPatient[k+1] = tempPatient3; // assigns the value of temp staff object 3 to the next index
                    swapMade = true; // sets swapMade to true 
                }
            }
            if (swapMade == false)
            {
                break;
            }
        }
        String[][] tempSortPatients = new String[totalPatient][7];
        for (int j=0; j<totalPatient;j++)
        {
            tempSortPatients[j][0] = allPatient[j].nhsID;
            tempSortPatients[j][1] = allPatient[j].patientForename;
            tempSortPatients[j][2] = allPatient[j].patientSurname;
            tempSortPatients[j][3] = allPatient[j].patientDOB;
            tempSortPatients[j][4] = allPatient[j].patientTitle;
            tempSortPatients[j][5] = allPatient[j].patientHospitalReferredFrom;
            tempSortPatients[j][6] = allPatient[j].patientTest;
        }
    }
    
    /**
     * sorts the records in descending date order
     */
    public void sortByPatientDOBDescending()
    {
        for (int i=0; i<totalPatient;i++)
        {
            boolean swapMade = false;
            for (int k=0; k<totalPatient-1;k++)
            {
                Patient tempPatient1 = new Patient(); // creates temporary staff object
                tempPatient1 = allPatient[k]; // assigns staff record at current index to tempStaff1
                Patient tempPatient2 = new Patient(); // creates second temporary staff object
                tempPatient2 = allPatient[k+1]; // assign staff record at current index to tempStaff"
                LocalDate LDPatientDOB1 = LocalDate.parse(tempPatient1.patientDOB, dateFormatter);
                LocalDate LDPatientDOB2 = LocalDate.parse(tempPatient2.patientDOB, dateFormatter);
                if (LDPatientDOB1.compareTo(LDPatientDOB2)<0)
                {
                    Patient tempPatient3 = new Patient(); // creates third temporary object
                    tempPatient3 = allPatient[k]; // assigns the item at the current index of allStaff in the third staff object 
                    allPatient[k] = allPatient[k+1]; //assigns the next index of allStaff to the current index
                    allPatient[k+1] = tempPatient3; // assigns the value of temp staff object 3 to the next index
                    swapMade = true; // sets swapMade to true 
                }
            }
            if (swapMade == false)
            {
                break;
            }
        }
        String[][] tempSortPatients = new String[totalPatient][7];
        for (int j=0; j<totalPatient;j++)
        {
            tempSortPatients[j][0] = allPatient[j].nhsID;
            tempSortPatients[j][1] = allPatient[j].patientForename;
            tempSortPatients[j][2] = allPatient[j].patientSurname;
            tempSortPatients[j][3] = allPatient[j].patientDOB;
            tempSortPatients[j][4] = allPatient[j].patientTitle;
            tempSortPatients[j][5] = allPatient[j].patientHospitalReferredFrom;
            tempSortPatients[j][6] = allPatient[j].patientTest;
        }
    }
    
    /**
     * takes the patientID passed into the method and compares it to each ID in the file
     * and if there is a match then it returns the index location
     */
    public int searchByPatientID(String searchPatient)
    {
        int foundAtArrayLocation=-1;
        
        
        for (int i=0; i<totalPatient;i++)
        {
            Patient currentItemBeingComparedFromPatientList = new Patient();
            currentItemBeingComparedFromPatientList = allPatient[i]; // assigns patientID in index point [i] to currentItemBeingComparedFromPatientList
            if (currentItemBeingComparedFromPatientList.nhsID.equals(searchPatient)) // compares referrerID of currentItem with searchPatient
            {
                foundAtArrayLocation = i; // assigns index point of match to foundAtArrayLocation
            }
        }

        return foundAtArrayLocation;
    }
}
