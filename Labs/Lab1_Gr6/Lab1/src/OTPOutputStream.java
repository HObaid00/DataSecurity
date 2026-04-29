import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class OTPOutputStream extends OutputStream {
    private final OutputStream outputStream;
    private final InputStream keyStream;

    public OTPOutputStream(OutputStream outputStream, InputStream keyStream) {
        this.outputStream = outputStream;
        this.keyStream = keyStream;
    }

    @Override
    public void write(int b) throws IOException {
        int keyByte = keyStream.read();
        if (keyByte == -1) {
            throw new IOException("No more keys, Key Stream Exhausted");
        }
        int encryptedByte = b ^ keyByte;

        outputStream.write(encryptedByte);
    }

    @Override
    public void close() throws IOException {
        outputStream.close();
    }
}

