import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.*;

import java.math.BigInteger;
import java.security.*;
import javax.crypto.*;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.spec.*;

public class task6Test {

    private DH Alice, Bob;
    private byte[] aSharedSecret, bSharedSecret;

    @Before
    public void setUp() throws Exception {
        System.out.println("Starting Task 6");

        // Generate Keys for parties
        KeyPairGenerator aliceGen = KeyPairGenerator.getInstance("DH");
        KeyPairGenerator bobGen = KeyPairGenerator.getInstance("DH");

        aliceGen.initialize(2048);
        bobGen.initialize(2048);

        KeyPair alicePair = aliceGen.generateKeyPair();
        KeyPair bobPair = bobGen.generateKeyPair();

        // Key Agreement / Key Exchange
        KeyAgreement aliceKeyAgreement = KeyAgreement.getInstance("DH");
        KeyAgreement bobKeyAgreement = KeyAgreement.getInstance("DH");

        aliceKeyAgreement.init(alicePair.getPrivate());
        bobKeyAgreement.init(bobPair.getPrivate());

        aliceKeyAgreement.doPhase(bobPair.getPublic(), true);
        bobKeyAgreement.doPhase(alicePair.getPublic(), true);

        // Generate Shared Secret
        aSharedSecret = aliceKeyAgreement.generateSecret();
        bSharedSecret = bobKeyAgreement.generateSecret();

        // Extract Keys for later tests
        PrivateKey alicePrivateKey = alicePair.getPrivate();

        PrivateKey bobPrivateKey = bobPair.getPrivate();

        DHPrivateKey dhAlicePrivateKey = (DHPrivateKey) alicePrivateKey;
        DHParameterSpec aliceParams = dhAlicePrivateKey.getParams();

        DHPrivateKey dhBobPrivateKey = (DHPrivateKey) bobPrivateKey;
        DHParameterSpec bobParams = dhBobPrivateKey.getParams();


        // Method from the Slides
        Alice = new DH(aliceParams.getP().toString(10), aliceParams.getG().toString(10), dhAlicePrivateKey.getX().toString(10));
        Bob = new DH(bobParams.getP().toString(10), bobParams.getG().toString(10), dhBobPrivateKey.getX().toString(10));

        Alice.send(Bob.secretPart());
        Bob.send(Alice.secretPart());

    }

    @Test
    public void testJavaDH() throws Exception {
        assertEquals(new BigInteger(aSharedSecret), new BigInteger(bSharedSecret));
    }

    @Test
    public void testLocalDH() throws Exception {
        assertEquals(Alice.getSharedSecret(), Bob.getSharedSecret());
    }

    @Test
    public void testAgainstEachother() throws Exception {
        assertEquals(new BigInteger(aSharedSecret), Alice.getSharedSecret());
        assertEquals(new BigInteger(bSharedSecret), Bob.getSharedSecret());

    }
}