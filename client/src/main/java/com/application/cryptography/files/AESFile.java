package com.application.cryptography.files;

import com.application.cryptography.tools.ReverseFileReader;

import javax.crypto.*;
import javax.crypto.spec.SecretKeySpec;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;





public class AESFile {
    private static final String FOOTER_DELIMITER="-----";
    private static final int MAX_FILE_ID_LENGTH=500;
    private static final String ALGORITHM = "AES";
    private static final int secretKeySize=256;
    private static final String encryptionExtension=".ng";
    private SecretKey secretKey;
    private final String inputFilePath;
    private String outputFilePath;
    private String outputExtension;

    public AESFile(String inputFilePath) {
        this.inputFilePath=inputFilePath;
    }




    // Encrypt the file, Return Encryption Key
    public SecretKey encrypt(boolean toBeDeleted, String fileId) throws IOException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        try{
            this.secretKey=generateAESKey(secretKeySize);
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return null;
        }

        String encryptedFilePath = modifyFilePath(inputFilePath, true, this.encryptionExtension);
        this.outputFilePath=encryptedFilePath;
        this.outputExtension=this.outputExtension;

        try (
            // Output file stream
            CipherOutputStream cipherOutputStream = createCipherOutputStream(Cipher.ENCRYPT_MODE, new File(encryptedFilePath));
            // Input file stream
            FileInputStream inputStream = new FileInputStream(new File(inputFilePath));
        ) {
            // encrypt it
            processFile(inputStream, cipherOutputStream);
            cipherOutputStream.close();
            // Write file_id to the encrypted file
            writeFooter(encryptedFilePath, fileId);

            // Delete only after encryption is complete
            if (toBeDeleted) {
                // delete original
                deleteFile(inputFilePath);
            }
        }

        return this.secretKey;
    }



    // Return fileId
    public String decrypt(boolean toBeDeleted,SecretKey secretKey,String extension) throws IOException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        this.secretKey=secretKey;
        String filePath=this.inputFilePath;
        String decryptedFilePath = modifyFilePath(filePath, false, extension);
        this.outputFilePath=decryptedFilePath;
        this.outputExtension=extension;

        String fileId=null;
        try (CipherInputStream cipherInputStream = createCipherInputStream(Cipher.DECRYPT_MODE, new File(filePath));
             FileOutputStream outputStream = new FileOutputStream(new File(decryptedFilePath))) {

            // remove file footer
            fileId = readAndRemoveFooter(filePath);
            // decrypt file
            processFile(cipherInputStream, outputStream);
            if (toBeDeleted) {
                deleteFile(filePath);
            } else {
                writeFooter(filePath,fileId);
            }
        }

        return fileId;
    }




    // Generate SECRET for encryption
    private static SecretKey generateAESKey(int keySize) throws NoSuchAlgorithmException {
        KeyGenerator keyGenerator = KeyGenerator.getInstance(ALGORITHM);
        keyGenerator.init(keySize);
        return keyGenerator.generateKey();
    }




    // Change file name to name_encrypted or name_decrypted
    private String modifyFilePath(String filePath, boolean isEncrypt, String extension) {
        File file = new File(filePath);
        String parentPath = file.getParent();
        String fileName=file.getName();
        if(fileName.lastIndexOf('.')!=-1) {
            fileName=fileName.substring(0,fileName.lastIndexOf('.'));
        }
        fileName = isEncrypt ? fileName + "_encrypted" : fileName + "_decrypted";
        String modifiedPath = parentPath + File.separator + fileName + extension;
        return modifiedPath;
    }




    // Write file_id as footer
    private boolean writeFooter(String filePath, String fileId) {
        try {
            try (FileOutputStream fileOutputStream = new FileOutputStream(new File(filePath), true))
            {
                String header = "-----" + fileId + "-----";
                fileOutputStream.write(header.getBytes());
                fileOutputStream.close();
                return true;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }





    // Read and remove the file_id footer from encrypted file
    private static String readAndRemoveFooter(String filePath) {
        int SIZE=MAX_FILE_ID_LENGTH+FOOTER_DELIMITER.length();

        try {
            ReverseFileReader reverseFileReader = new ReverseFileReader(filePath);
            ByteArrayOutputStream buffer = new ByteArrayOutputStream();
            String content;

            // Read the file in reverse until the delimiter is found
            if ((content = reverseFileReader.readReverseChunk(SIZE)) != null) {
                buffer.writeBytes(content.getBytes(StandardCharsets.UTF_8));

                // Check for the delimiter in the buffer
                int delimiterIndex = buffer.toString(StandardCharsets.UTF_8).indexOf(FOOTER_DELIMITER);
                if (delimiterIndex != -1) {
                    // If found, adjust the buffer position to include only the file_id
                    String fileId=buffer.toString(StandardCharsets.UTF_8).substring(delimiterIndex).replace("-","");
                    try (RandomAccessFile file = new RandomAccessFile(filePath, "rw")) {
                        file.setLength(file.length()-(fileId.length()+2*FOOTER_DELIMITER.length()));
                        file.close();
                    }
                    return fileId;
                }
            }

        } catch (IOException | ClassCastException e) {
            e.printStackTrace();
        }
        return "";
    }





    private void deleteFile(String filePath) {
        File file = new File(filePath);
        if (file.exists()) {
            file.delete();
        }
    }




    // Create input stream using key
    private CipherInputStream createCipherInputStream(int mode, File file) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, FileNotFoundException {
        Cipher cipher = Cipher.getInstance(ALGORITHM);
        cipher.init(mode, secretKey);
        return new CipherInputStream(new FileInputStream(file), cipher);
    }

    // Create output stream using key
    private CipherOutputStream createCipherOutputStream(int mode, File file) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, FileNotFoundException {
        Cipher cipher = Cipher.getInstance(ALGORITHM);
        cipher.init(mode, secretKey);
        return new CipherOutputStream(new FileOutputStream(file), cipher);
    }

    // Write from InputStream to OutputStream
    private void processFile(InputStream input, OutputStream output) throws IOException {
        byte[] buffer = new byte[8192];
        int bytesRead;
        while ((bytesRead = input.read(buffer)) != -1) {
            output.write(buffer, 0, bytesRead);
        }
    }









    // Useful functions
    public String getOutputFileName() {
        return (new File(this.outputFilePath)).getName();
    }
    public String getOutputFilePath() {
        return (new File(this.outputFilePath)).getPath();
    }
    public String getExtension() {
        return this.outputExtension;
    }
}

