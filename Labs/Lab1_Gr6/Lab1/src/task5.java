import java.math.BigInteger;

public class task5 {
    private BigInteger n, e, d;

    public task5(String p, String q, String e) {
        n = new BigInteger(p).multiply(new BigInteger(q));
        BigInteger phi = new BigInteger(p).subtract(BigInteger.ONE).
        		multiply(new BigInteger(q).subtract(BigInteger.ONE)); 
        //phi = (p-1)(q-1)
        
        this.e = new BigInteger(e);
        d = this.e.modInverse(phi); // d = (this.e^(-1) mod phi)
    }

    public BigInteger encrypt(BigInteger m) {
        return m.modPow(e, n);
    }

    public BigInteger decrypt(BigInteger c) {
        return c.modPow(d, n);
    }
}
