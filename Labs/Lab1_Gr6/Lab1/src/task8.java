import javax.security.auth.kerberos.EncryptionKey;
import java.lang.Math;
public class task8 {

    private static final int ModValue = 20201227;

    public static int loopSize(double InitialSubject, int publicKey){
        double Matching = 1;
        int loopsize= 0;
        while(Matching != publicKey){
            loopsize++;
            Matching *= InitialSubject;
            Matching %= ModValue;
        }
        return loopsize;
    }

    public static long PublicKeyGenerator(long subjectNumber, int loopsize){
        long value = 1;
        for(int i = 0; i < loopsize; i++) {
            value *= subjectNumber;
            value %= ModValue;
        }
        return value;
    }

    public static long PrivateKeyGenerator(long publicKey, int loopsize){
        long value = 1;
        for(int i = 0; i < loopsize; i++) {
            value *= publicKey;
            value %= ModValue;
        }
        return value;
    }

    public static void main(String[] args) {
        int loopsize1 = loopSize(7,15113849);
        int loopsize2 = loopSize(7,4206373);

        long pub1 = PublicKeyGenerator(7,loopsize1);

        long pub2 = PublicKeyGenerator(7,loopsize2);


        long priv1 = PrivateKeyGenerator(pub1,loopsize2);
        long priv2 = PrivateKeyGenerator(pub2,loopsize1);

        System.out.println("private key 1: "+priv1);
        System.out.println("private key 2: "+priv2);

    }
}
