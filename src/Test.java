import java.util.*;
public class Test
{
    Scanner inputScanner = new Scanner(System.in);
    
    String testID = "";
    String testName = "";
    String testRoom = "";
    String typeOfTest = "";
    public void testIDInput()
    {
        System.out.println("Please input the testID");
        testID = inputScanner.nextLine();
    }
    
    public void testNameInput()
    {
        System.out.println("Please input the test name");
        testName = inputScanner.nextLine();
    }
    
    public void testRoomInput()
    {
        System.out.println("Please input the room number");
        testRoom = inputScanner.nextLine();
    }
    
    public void typeOfTestInput()
    {
        System.out.println("Please input the type of test");
        typeOfTest = inputScanner.nextLine();
    }
    
    public String toString()
    {
        String allTestData = testID + "," + testName + "," + testRoom + "," + typeOfTest;
        return allTestData;
    }
    
    public void addTest()
    {
        testIDInput();
        testRoomInput();
        typeOfTestInput();
    }
    
    public static void main (String [] args)
    {
        Test t = new Test();
        t.addTest();
    }
}
