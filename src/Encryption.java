public class Encryption
{
    /**
     * Encrypts data using reverse alphabet atbash cypher
     */
    public String encryption (String unencryptedData)
    {
        String[] lowerAlphabet = {"a","b","c","d","e","f","g","h","i","j","k","l","m","n","o","p","q","r","s","t","u","v","w","x","y","z"};
        String[] upperAlphabet = {"A","B","C","D","E","F","G","H","I","J","K","L","M","N","O","P","Q","R","S","T","U","V","W","X","Y","Z"};
        String[] numbers = {"0","1","2","3","4","5","6","7","8","9"};
        String encryptedData = "";
        for (int i=0; i<unencryptedData.length();i++)
        {
            boolean character = false;
            for (int j=0; j<26;j++)
            {
                
                if ((lowerAlphabet[j].charAt(0)) == (unencryptedData.charAt(i)))
                {
                    encryptedData = encryptedData + lowerAlphabet[25-j];
                    character = true;
                    break;
                }
                
                if ((upperAlphabet[j].charAt(0)) == (unencryptedData.charAt(i)))
                {
                    encryptedData = encryptedData + upperAlphabet[25-j];
                    character = true;
                    break;
                }
                
            }
            
            
            if (character == false)
                {
                    encryptedData = encryptedData + unencryptedData.charAt(i);
                }
        }
        
        
        return encryptedData;
    }
    
    /**
     * Decrypts data using reverse alphabet atbash cypher
     */
    public String decryption (String encryptedData)
    {
        String[] lowerAlphabet = {"a","b","c","d","e","f","g","h","i","j","k","l","m","n","o","p","q","r","s","t","u","v","w","x","y","z"};
        String[] upperAlphabet = {"A","B","C","D","E","F","G","H","I","J","K","L","M","N","O","P","Q","R","S","T","U","V","W","X","Y","Z"};
        String[] numbers = {"0","1","2","3","4","5","6","7","8","9"};
        String decryptedData = "";
        for (int i=0; i<encryptedData.length();i++)
        {
            boolean character = false;
            for (int j=0; j<26;j++)
            {
                if ((lowerAlphabet[j].charAt(0)) == (encryptedData.charAt(i)))
                {
                    decryptedData = decryptedData + lowerAlphabet[25-j];
                    character  = true;
                    break;
                }
                
                 if ((upperAlphabet[j].charAt(0)) == (encryptedData.charAt(i)))
                {
                    decryptedData = decryptedData + upperAlphabet[25-j];
                    character = true;
                    break;
                }
            }
            
            if (character == false)
                {
                    decryptedData = decryptedData + encryptedData.charAt(i);
                }
        }
        return decryptedData;
    }
}
