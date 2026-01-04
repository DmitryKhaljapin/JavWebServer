import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;
import java.util.HashMap;

public class Request {
    private final Socket socket;
    private String[] request;

    public Request(Socket socket) throws IOException {
        this.socket = socket;
        this.readRequest();
    }

    private void readRequest() throws IOException {
        BufferedReader requestBuffer =  new BufferedReader(new InputStreamReader(this.socket.getInputStream()));

        this.request = new String[256]; // fix this
        int index = 0;

        while(true) {
            String requestLine = requestBuffer.readLine();

            if (requestLine == null) continue;
            if (requestLine.isEmpty()) break;

            this.request[index] = requestLine;

            ++index;
        }
    }

    public HashMap<String, String> getStartLine() {
        String startLineAsString = this.request[0];

        String[] parts = startLineAsString.split(" ");

        HashMap<String, String> startLineAsHash = new HashMap<String, String>();
        startLineAsHash.put("method", parts[0]);
        startLineAsHash.put("path", parts[1]);
        startLineAsHash.put("protocol", parts[2]);

        return startLineAsHash;
    }
}
