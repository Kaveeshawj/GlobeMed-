package security;

import javax.swing.JOptionPane;
import java.nio.charset.StandardCharsets;
import model.PatientRecord;

public class DataEncryptionDecorator {

    // Helper method to encrypt/decrypt a string
    private static String encryptDecrypt(String data) {
        String key = "securekey"; 
        byte[] dataBytes = data.getBytes(StandardCharsets.UTF_8);
        byte[] keyBytes = key.getBytes(StandardCharsets.UTF_8);
        byte[] result = new byte[dataBytes.length];

        for (int i = 0; i < dataBytes.length; i++) {
            result[i] = (byte) (dataBytes[i] ^ keyBytes[i % keyBytes.length]);
        }
        return new String(result, StandardCharsets.UTF_8);
    }
    
     public static String encryptString(String plainData) {
        if (plainData == null) {
            return null;
        }
        return encryptDecrypt(plainData);
    }

    // Public static method to decrypt any string
    public static String decryptString(String encryptedData) {
        if (encryptedData == null) {
            return null;
        }
        return encryptDecrypt(encryptedData);
    }

}