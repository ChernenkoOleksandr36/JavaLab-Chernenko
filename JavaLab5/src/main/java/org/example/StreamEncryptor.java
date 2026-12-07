package org.example;

import java.io.*;
import java.nio.charset.StandardCharsets;

public class StreamEncryptor {

    static class EncryptingWriter extends FilterWriter {
        private final char key;

        public EncryptingWriter(Writer out, char key) {
            super(out);
            this.key = key;
        }

        @Override
        public void write(int c) throws IOException {
            super.write(c + key);
        }

        @Override
        public void write(char[] cbuf, int off, int len) throws IOException {
            for (int i = off; i < off + len; i++) {
                write(cbuf[i]);
            }
        }

        @Override
        public void write(String str, int off, int len) throws IOException {
            for (int i = off; i < off + len; i++) {
                write(str.charAt(i));
            }
        }
    }

    static class DecryptingReader extends FilterReader {
        private final char key;

        public DecryptingReader(Reader in, char key) {
            super(in);
            this.key = key;
        }

        @Override
        public int read() throws IOException {
            int c = super.read();
            return (c == -1) ? -1 : (c - key);
        }

        @Override
        public int read(char[] cbuf, int off, int len) throws IOException {
            int count = super.read(cbuf, off, len);
            if (count == -1) {
                return -1;
            }
            for (int i = off; i < off + count; i++) {
                cbuf[i] = (char) (cbuf[i] - key);
            }
            return count;
        }
    }

    // a. Метод, який реалізує шифрування
    public static void encrypt(String text, String fileName, char key) throws IOException {
        try (Writer writer = new EncryptingWriter(
                new FileWriter(fileName, StandardCharsets.UTF_8), key)) {
            writer.write(text);
        }
    }

    // b. Метод, який реалізує дешифрування
    public static String decrypt(String fileName, char key) throws IOException {
        StringBuilder result = new StringBuilder();
        try (Reader reader = new DecryptingReader(
                new FileReader(fileName, StandardCharsets.UTF_8), key)) {
            int data;
            while ((data = reader.read()) != -1) {
                result.append((char) data);
            }
        }
        return result.toString();
    }

    public static void main(String[] args) {
        String fileName = "encrypted.txt";
        char keyChar = 'K'; // Ключовий символ (код 75)
        String originalText = "This is a secret message. Це секретне повідомлення.";

        try {
            encrypt(originalText, fileName, keyChar);
            System.out.println("Текст успішно зашифровано ключем '" + keyChar + "' та збережено у файл " + fileName);

            String decryptedText = decrypt(fileName, keyChar);
            System.out.println("Дешифрований текст: " + decryptedText);
        } catch (IOException e) {
            System.out.println("Помилка роботи з файлом: " + e.getMessage());
        }
    }
}
