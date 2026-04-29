import java.io.IOException;
import java.io.InputStream;

public class OTPInputStream extends InputStream {
    private final InputStream inputStream;
    private final InputStream keyStream;

    public OTPInputStream(InputStream inputStream, InputStream keyStream) {
        this.inputStream = inputStream;
        this.keyStream = keyStream;
    }

    @Override
    public int read() throws IOException {
        int dataByte = inputStream.read();
        int keyByte = keyStream.read();
        if (dataByte == -1 || keyByte == -1) {
            return -1; // End of stream
        }
        return dataByte ^ keyByte;
    }

    @Override
    public void close() throws IOException {
        inputStream.close();
        keyStream.close();
    }
}
