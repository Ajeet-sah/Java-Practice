package utils;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;

/**
 * A fast and reusable input helper for competitive programming.
 * It is optimized for reading integers, strings, and lines efficiently.
 */
public class FastInput {
    private final InputStream inputStream;
    private final byte[] buffer = new byte[1 << 16];
    private int bufferPointer = 0;
    private int bytesRead = 0;

    public FastInput() {
        this(System.in);
    }

    public FastInput(InputStream inputStream) {
        this.inputStream = new BufferedInputStream(inputStream);
    }

    public int nextInt() {
        try {
            return Integer.parseInt(nextToken());
        } catch (IOException exception) {
            throw new RuntimeException(exception);
        }
    }

    public long nextLong() {
        try {
            return Long.parseLong(nextToken());
        } catch (IOException exception) {
            throw new RuntimeException(exception);
        }
    }

    public double nextDouble() {
        try {
            return Double.parseDouble(nextToken());
        } catch (IOException exception) {
            throw new RuntimeException(exception);
        }
    }

    public String nextString() {
        try {
            return nextToken();
        } catch (IOException exception) {
            throw new RuntimeException(exception);
        }
    }

    public String nextLine() {
        try {
            StringBuilder builder = new StringBuilder();
            int character;
            while ((character = read()) != -1) {
                if (character == '\n') {
                    break;
                }
                builder.append((char) character);
            }
            return builder.toString();
        } catch (IOException exception) {
            throw new RuntimeException(exception);
        }
    }

    private String nextToken() throws IOException {
        int character;
        while (isWhiteSpace(character = read())) {
            // skip whitespace
        }

        StringBuilder builder = new StringBuilder();
        do {
            builder.append((char) character);
            character = read();
        } while (!isWhiteSpace(character) && character != -1);

        return builder.toString();
    }

    private int read() throws IOException {
        if (bufferPointer >= bytesRead) {
            bytesRead = inputStream.read(buffer);
            bufferPointer = 0;
            if (bytesRead <= 0) {
                return -1;
            }
        }
        return buffer[bufferPointer++];
    }

    private boolean isWhiteSpace(int character) {
        return character == ' ' || character == '\n' || character == '\r' || character == '\t';
    }
}
