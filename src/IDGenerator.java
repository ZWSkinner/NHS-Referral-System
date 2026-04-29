import java.util.*;
public class IDGenerator
{
    Random r = new Random();

    /**
     * generates referral ID
     */
    public String referralIDGenerator()
    {
        String referralID = "R";
        int tempID;
        for (int i=0; i<5; i++)
        {
            tempID = r.nextInt(1,10);
            referralID = referralID + tempID;
        }
        return referralID;
    }

    /**
     * Generates referrer ID
     */
    public String referrerIDGenerator()
    {
        String referrerID = "N";
        int tempID;
        for (int i=0; i<3; i++)
        {
            tempID = r.nextInt(1,10);
            referrerID = referrerID + tempID;
        }
        return referrerID;
    }
    
    /**
     * Generates hospital ID
     */
    public String hospitalIDGenerator()
    {
        String hospitalID = "H";
        int tempID;
        for (int i=0; i<2; i++)
        {
            tempID = r.nextInt(1,10);
            while (tempID > 40)
            {
                tempID = r.nextInt(1,10);
            }
            hospitalID = hospitalID + tempID;
        }
        return hospitalID;
    }
    
    /**
     * Generates staff ID
     */
    public String staffIDGenerator()
    {
        String staffID = "S";
        int tempID;
        for (int i=0; i<2; i++)
        {
            tempID = r.nextInt(1,10);
            staffID = staffID + tempID;
        }
        return staffID;
    }
    
    /**
     * Generates referrer ID
     */
    public String testIDGenerator()
    {
        String testID = "T";
        int tempID;
        for (int i=0; i<2; i++)
        {
            tempID = r.nextInt(1,10);
            testID = testID + tempID;
        }
        return testID;
    }
    
}