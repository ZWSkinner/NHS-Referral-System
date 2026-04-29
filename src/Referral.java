import java.util.*;
public class Referral
{
    Scanner inputScanner = new Scanner(System.in);
    Patient patient = new Patient();
    Referrer referrer = new Referrer();
    
    String referralID = "";
    String referralNhsID = "";
    String referralReferrerID = "";
    String referralDate = "";
    String referralRAG = "";
    String referralDone = "";
    
    
    public void referralIDInput()
    {
        System.out.println("What is the referral ID?");
        referralID  = inputScanner.nextLine();
    }
    
    public void referralNhsIDInput()
    {
        referralNhsID = patient.nhsID;
    }
    
    public void referralReferrerIDInput()
    {
        referralReferrerID = referrer.referrerID;
    }
    
    public void referralDateInput()
    {
        System.out.println("What is the date of the referral");
        referralDate = inputScanner.nextLine();
    }
    
    public void referralRAGInput()
    {
        System.out.println("What is the RAG rating?");
        referralRAG = inputScanner.nextLine();
    }
    
    public void referralDoneInput()
    {
        System.out.println("Is the referral Completed");
    }
    
    public String toString()
    {
        String allReferralData = referralID + "," + referralNhsID + "," + referralReferrerID + "," + referralDate + "," + referralRAG + "," + referralDone;
        return allReferralData;
    }
    
    public void addReferrals()
    {
        referralIDInput();
        referralNhsIDInput();
        referralReferrerIDInput();
        referralDateInput();
    }
    
    public static void main (String [] args)
    {
        Referral r = new Referral();
        r.addReferrals();
    }
}