import java.io.*;
import java.security.SecureRandom;


public class task3 {

    /**
     * 
     * @param bytes
     * @return
     */
    public static byte[] generateKey(int bytes){
        // SecureRandom for secure cryptographic number generator 
        SecureRandom srand = new SecureRandom();
        byte[] key = new byte[bytes];
        srand.nextBytes(key);
        return key;   
    }
    
    public static void main(String[] args) {
        try {
            // Genereate Message in Byte Array form
            InputStream messageStream = new FileInputStream("message.txt");
            byte[] messageBytes = messageStream.readAllBytes();            
            byte[] key = generateKey(messageBytes.length);

            // Set up Output Stream using message and key
            InputStream keyStream = new ByteArrayInputStream(key); 
            OutputStream outStream = new FileOutputStream("encrypted_msg.txt");
            OTPOutputStream otpOut = new OTPOutputStream(outStream, keyStream);
            otpOut.write(messageBytes);
            
            // This Keystream has been used can't use it again.
            keyStream.close();
            messageStream.close();
            otpOut.close();
            outStream.close();

            // Setting up InStream with new keyStream = decryptKeyStream
            InputStream decryptKeyStream = new ByteArrayInputStream(key);
            InputStream inStream = new FileInputStream("encrypted_msg.txt");
            OTPInputStream otpIn = new OTPInputStream(inStream, decryptKeyStream);

            int dataByte;
            String decryptedMsg = "";
            while((dataByte = otpIn.read()) != -1){
                decryptedMsg += (char) dataByte;
            }
            String keyString = "";       
            for(int i = 0; i < key.length; i++){
                keyString += (char) key[i];
            }

            System.out.println("Encrpyted message is in 'encrypted_msg.txt'");
            System.out.println("Our Private Key: " + keyString);
            System.out.println("Decrypted Message: " + decryptedMsg);
            
            otpIn.close();
            inStream.close();
            keyStream.close();

        } catch (IOException e) {
            e.printStackTrace();
        }


    }
}
