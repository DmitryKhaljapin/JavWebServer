import utils.Headers;

import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;

public class ResponseSender {
    private final OutputStream outputStream;

    public ResponseSender(OutputStream outputStream) {
        this.outputStream = outputStream;
    }


    public final void sendText(Headers headers, String body) throws IOException {
        String response = headers.toString() + body;

        OutputStreamWriter writer = new OutputStreamWriter(this.outputStream);
        writer.write(response);
        writer.flush();
        writer.close();
    }

    public final void sendBinary(Headers headers, byte[] body) throws IOException {
            OutputStreamWriter writer = new OutputStreamWriter(this.outputStream);
            writer.write(headers.toString());
            writer.flush();

            this.outputStream.write(body);
            writer.flush(); // think!!!;
            writer.close();
    }
}
