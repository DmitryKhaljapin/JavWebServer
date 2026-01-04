package utils;

public class Headers {
    private final String server = "Server: PGWebServer v0.1";
    private final String headers;

    public Headers() {
        this.headers = """
                HTTP/1.1 404 Not Found\r
                Content-type: text/html\r
                Server: PGWebServer v0.1\r\
                Content-Length: 0\r
                \r
                """;
    }

    public Headers(int code, String contentType, String contentLength) {
        this.headers = "HTTP/1.1 " + code + " OK\n" +
                "Content-type: " + contentType + "\r\n" +
                this.server + "\r\n" +
                "Content-Length: " + contentLength + "\r\n" +
                "\r\n";
    }

    @Override
    public String toString() {
        return this.headers;
    }
}
