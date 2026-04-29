import java.security.KeyPairGenerator;
import java.security.KeyPair;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import java.math.BigInteger;

public class task5Test extends task5 {

    public task5Test(String p, String q, String e) {
        super(p, q, e);
    }

    public static void main(String[] args) throws Exception {
        // Original RSA example
        task5 rsa = new task5("61", "53", "17");
        BigInteger c = rsa.encrypt(new BigInteger("65"));
        System.out.println("enc(65) = " + c);
        System.out.println("dec(c) = " + rsa.decrypt(c));
        
        // Generate a full-length RSA key pair
        KeyPairGenerator keyGen = KeyPairGenerator.getInstance("RSA");
        keyGen.initialize(2048, new SecureRandom());
        KeyPair pair = keyGen.generateKeyPair();
        PublicKey pubKey = pair.getPublic();
        PrivateKey privKey = pair.getPrivate();
        
        // Encrypt using Java API
        Cipher encryptCipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        encryptCipher.init(Cipher.ENCRYPT_MODE, pubKey);
        byte[] encryptedBytes = encryptCipher.doFinal(new BigInteger("65").toByteArray());
        BigInteger encryptedBigInteger = new BigInteger(1, encryptedBytes); // Ensure positive BigInteger
        
        // Decrypt using own decryption method
        BigInteger decryptedBigInteger = rsa.decrypt(encryptedBigInteger);
        System.out.println("dec(encryptedBigInteger) = " + decryptedBigInteger);
        
    }
}
