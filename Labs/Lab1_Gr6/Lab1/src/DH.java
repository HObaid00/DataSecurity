import java.math.BigInteger;


// Implementation of Diffie-Hellman Key Exchange Algorithm using BigInteger from Example in the Slides
public class DH{

    private BigInteger prime, generator, secret, sharedSecret;

    public DH(String prime, String generator, String secret){
        this.prime = new BigInteger(prime);
        this.generator = new BigInteger(generator);
        this.secret = new BigInteger(secret);
    }

    public BigInteger secretPart(){
        return generator.modPow(secret, prime);
    }

    public void send(BigInteger sp){
        this.sharedSecret = sp.modPow(secret, prime);
    }

    public BigInteger getSharedSecret(){
        return sharedSecret;
    }
}