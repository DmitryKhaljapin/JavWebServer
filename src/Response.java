import java.io.*;
import java.net.Socket;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Scanner;

import utils.Headers;

public class Response {
    private final Socket socket;

    Response(Socket socket) {
        this.socket = socket;
    }

    private void resolvePath(String path) {
        String filePath;

        if (path.equals("/")) filePath = "src/index.html"; // fix this
        else filePath = "src/" + path;

        File file = new File(filePath);

        if (!file.exists()) {
            this.sendEmptyResponse();
            return;
        }

        String contentType;
        try {
            contentType = Files.probeContentType(Paths.get(filePath));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        if (contentType == null) {
            this.sendEmptyResponse();
            return;
        }

        if (
                contentType.equals("text/html")
                || contentType.equals("text/css")
                || contentType.equals("application/javascript")
        )  { // fix it
            this.sendTextResponse(file, contentType);
        }
        else {
            this.sendBinaryResponse(file, contentType);
        }

    }

    private void sendEmptyResponse() {
        try {
            ResponseSender responseSender = new ResponseSender(this.socket.getOutputStream());
            responseSender.sendText(new Headers(), "");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private final void sendTextResponse(File file, String contentType) {
        Scanner reader = null;

        try {
            reader = new Scanner(file);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

        StringBuilder body = new StringBuilder();

        while(reader.hasNextLine()) {
            String line = reader.nextLine();
            body.append(line);
        }

        long contentLength = body.length();

        Headers headers = new Headers(200, contentType, String.valueOf(contentLength));

        try {
            ResponseSender responseSender = new ResponseSender(this.socket.getOutputStream());
            responseSender.sendText(headers, body.toString());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    private void sendBinaryResponse(File file, String contentType) {
        byte[] body;

        try {
            body = Files.readAllBytes(file.toPath());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        Headers headers = new Headers(200, contentType, String.valueOf(body.length));

        try {
            ResponseSender responseSender = new ResponseSender(this.socket.getOutputStream());
            responseSender.sendBinary(headers, body);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    public void send(String uri) {
        this.resolvePath(uri);
    }

}
