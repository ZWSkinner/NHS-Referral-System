import java.util.*;
public class Patient
{
    Scanner inputScanner = new Scanner(System.in);

    String nhsID = "";
    String patientForename = "";
    String patientSurname = "";
    String patientDOB = "";
    String patientTitle = "";
    String patientHospitalReferredFrom = "";
    String patientTest = "";

    public void nhsidInput()
    {
        System.out.println("Please enter the NHS ID of the patient");
        nhsID = inputScanner.nextLine();
    }

    public void patientForenameInput()
    {
        System.out.println("Please enter the forename of the patient");
        patientForename = inputScanner.nextLine();
    }

    public void patientSurnameInput()
    {
        System.out.println("Please enter the surname of the patient");
        patientSurname = inputScanner.nextLine();
    }

    public void patientDOBInput()
    {
        System.out.println("Please enter the date of birth of the patient");
        patientDOB = inputScanner.nextLine();
    }

    public void patientTitleInput()
    {
        System.out.println("Please enter the title of the patient");
        patientTitle = inputScanner.nextLine();
    }

    public void patientHospitalReferredFromInput()
    {
        System.out.println("Please enter the name of the hospital the patient was referred from");
        patientHospitalReferredFrom = inputScanner.nextLine();
    }

    public void patientTestInput()
    {
        System.out.println("Please enter the test being performed");
        patientTest = inputScanner.nextLine();
    }

    public String toString()
    {
        String allPatientData = nhsID + "," + patientForename + "," + patientSurname + "," + patientDOB + "," + patientTitle + "," + patientHospitalReferredFrom + "," + patientTest;
        return allPatientData;
    }

    public void addPatient()
    {
        nhsidInput();
        patientForenameInput();
        patientSurnameInput();
        patientDOBInput();
        patientTitleInput();
        patientHospitalReferredFromInput();
        patientTestInput();
    }
    
    public static void main (String [] args)
    {
        Patient p = new Patient();
        p.addPatient();
    }
}