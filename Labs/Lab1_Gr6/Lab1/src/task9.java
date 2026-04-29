import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class task9 {

    /**
     * From
     * https://stackoverflow.com/questions/140131/convert-a-string-representation-of-a-hex-dump-to-a-byte-array-using-java
     * Posted by user Dave L.
     * 
     * @param hex string to be converted to byte array
     * @return byte array of the hex representation
     */
    public static byte[] hexToByteArray(String hex) {
        int len = hex.length();
        byte[] data = new byte[len / 2];
        for (int i = 0; i < len; i += 2) {
            data[i / 2] = (byte) ((Character.digit(hex.charAt(i), 16) << 4)
                + Character.digit(hex.charAt(i+1), 16));
        }
        return data;
    }

    /**
     * Function set to decrypt aes cipher using PKCS5Padding Algorithm
     * @param encryptedData data to be decrypted
     * @param hexKey our key in String hex format 
     * @param hexIV our IV in String hex format
     * @return String of our decrypted data
     * @throws Exception incase instance does not exist or Padding Error,
     * will print error message
     */
    public static String aesDecryptor(String encryptedData, String hexKey, String hexIV) throws Exception{
        byte[] key = hexKey.getBytes();
        byte[] iv = hexIV.getBytes();
        byte[] ciphertext = hexToByteArray(encryptedData);

        SecretKeySpec keySpec = new SecretKeySpec(key, "AES");
        IvParameterSpec ivP = new IvParameterSpec(iv);
        
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(Cipher.DECRYPT_MODE, keySpec, ivP);
        ciphertext = cipher.doFinal(ciphertext);

        return new String(ciphertext);
    }

    public static void main(String[] args) throws Exception {
        String hexKey = "0123456789abcdef"; // key
        String hexIV = "0000000000000000"; // IV
        
        // Output from aes-enc
        String encryptedData = "1ff4ec7cef0e00d81b2d55a4bfdad4ba"; 
        
        System.out.println("Testing encrypted with 0's in IV: " + aesDecryptor(encryptedData, hexKey, hexIV));
        
        hexKey = "0011223344556677"; // key
        hexIV = "0123456789abcdef"; // IV
        
        // Output from aes-enc
        encryptedData = "9e4816cc13810b8424d788fbcd4b006b31bf45f5f9191072820ae0a545500c966cf22afda1002466a78b7e4ddf02587f"; 
        
        System.out.println("Testing encrypted without 0 array in IV: " + aesDecryptor(encryptedData, hexKey, hexIV));

    }
}
