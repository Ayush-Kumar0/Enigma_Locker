package com.application.cryptography.tools;

import java.io.*;
import java.nio.charset.StandardCharsets;

public class ReverseFileReader {
    private RandomAccessFile file;
    private long currentPosition;

    public ReverseFileReader(String filePath) throws IOException {
        this.file = new RandomAccessFile(filePath, "r");
        this.currentPosition = file.length();
    }

    public String readReverseChunk(int chunkSize) throws IOException {
        if (currentPosition <= 0) {
            return null;
        }

        long start = Math.max(0, currentPosition - chunkSize);
        int length = (int) (currentPosition - start);

        byte[] buffer = new byte[length];
        file.seek(start);
        file.readFully(buffer);

        currentPosition = start;

        return new String(buffer, StandardCharsets.UTF_8);
    }

    public void close() throws IOException {
        file.close();
    }
}