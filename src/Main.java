import  java.net.*;
import java.io.*;

void main() throws IOException {
    ServerSocket serverSocket = new ServerSocket(4000);

    int connectionCount = 1;


    while(true) {
        Socket clientSocket = serverSocket.accept();

        Request request = new Request(clientSocket);
        HashMap<String, String> startLine = request.getStartLine();

        System.out.println(startLine);
        System.out.println(connectionCount);
        ++connectionCount;

        Response response = new Response(clientSocket);
        response.sendResponse(startLine.get("path"));

        clientSocket.close();
    }
}