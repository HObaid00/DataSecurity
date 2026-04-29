

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class PINTest {
    private PIN pin;

    @Before
    public void setPin() {
        this.pin = new PIN(345);
    }


    @Test
    //state1
   public void maxCheck(){
       pin.checkPin(346);
       pin.checkPin(347);
       pin.checkPin(348);
       pin.checkPin(345);
       assertFalse(pin.isVerified());

   }

   @Test
   //state2
   public void failOnFirstTry(){
        pin.checkPin(343);
        assertFalse(pin.isVerified());
   }

   @Test
    //state3
    public void reTryTest(){
       pin.checkPin(346);
       pin.checkPin(346);
       pin.checkPin(345);
       assertTrue(pin.isVerified());
   }

   @Test
    //state5
    public void FirstTry(){
        pin.checkPin(345);
        pin.checkPin(346);
        pin.checkPin(347);
        pin.checkPin(348);
        assertTrue(pin.isVerified());
   }



}