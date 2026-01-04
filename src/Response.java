import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Scanner;

import utils.Headers;

public class Response {
    private final Socket socket;

    Response(Socket socket) {
        this.socket = socket;
    }

    private HashMap<String, String> getBody(String path) throws FileNotFoundException {
        String filePath;

        if (path.equals("/")) filePath = "src/index.html";
        else filePath = "src/" + path;

        File file = new File(filePath);

        if (!file.exists()) return null;

        String contentType;
        try {
            contentType = Files.probeContentType(Paths.get(filePath));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        if (contentType == null) return null;

        Scanner reader = new Scanner(file);
        StringBuilder body = new StringBuilder();

        while(reader.hasNextLine()) {
            String line = reader.nextLine();
            body.append(line);
        }

        long contentLength = body.length();

        HashMap<String, String> bodyData = new HashMap<String, String>();
        bodyData.put("contentType", contentType);
        bodyData.put("contentLength", String.valueOf(contentLength));
        bodyData.put("content", body.toString());

        return bodyData;
    }

    private String getResponse(String path) throws FileNotFoundException {
        StringBuilder response = new StringBuilder();

        HashMap<String, String> body = this.getBody(path);

        if (body == null) {
            String headers = new Headers().toString();
            response.append(headers);

            return response.toString();
        }

        String headers = new Headers(200, body.get("contentType"), body.get("contentLength")).toString();

        response.append(headers);
        response.append(body.get("content"));

        return response.toString();
    }

    public final void sendResponse(String path) throws IOException {
        OutputStreamWriter writer = new OutputStreamWriter(this.socket.getOutputStream());

        String response = this.getResponse(path);

        writer.write(response);
        writer.flush();
        writer.close();
    }
}
