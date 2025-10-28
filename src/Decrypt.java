import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Decrypt {

    public static void main(String[] args) {
        try {
            findKey("C:\\Users\\10121\\OneDrive\\Desktop\\Sowlutions\\message.txt");
        } catch (FileNotFoundException e) {
            System.err.println("Error: encrypted_data.txt not found.");
        }
    }

    public static void findKey(String filename) throws FileNotFoundException {
        List<Integer> encryptedData = readEncryptedFile(filename);
        System.out.println("Beginning brute-force search...");

        for (char c1 = 'a'; c1 <= 'z'; c1++) {
            for (char c2 = 'a'; c2 <= 'z'; c2++) {
                for (char c3 = 'a'; c3 <= 'z'; c3++) {
                    String key = "" + c1 + c2 + c3;
                    String decryptedText = decryptWithKey(encryptedData, key);

                    if (isPlausible(decryptedText)) {
                        System.out.println("--------------------------------------");
                        System.out.println("Possible Key: " + key);
                        System.out.println("Decrypted Text: " + decryptedText);
                        System.out.println("--------------------------------------");
                        return;
                    }
                }
            }
        }
        System.out.println("Search complete. No plausible key found.");
    }

    private static List<Integer> readEncryptedFile(String filename) throws FileNotFoundException {
        List<Integer> encryptedBytes = new ArrayList<>();
        Scanner scanner = new Scanner(new File(filename));
        scanner.useDelimiter(",");
        while (scanner.hasNextInt()) {
            encryptedBytes.add(scanner.nextInt());
        }
        scanner.close();
        return encryptedBytes;
    }

    private static String decryptWithKey(List<Integer> encryptedData, String key) {
        StringBuilder decrypted = new StringBuilder();
        int keyIndex = 0;
        for (int encryptedByte : encryptedData) {
            char keyChar = key.charAt(keyIndex % key.length());
            char originalChar = (char) (encryptedByte ^ keyChar);
            decrypted.append(originalChar);
            keyIndex++;
        }
        return decrypted.toString();
    }

    private static boolean isPlausible(String text) {
        int printableCount = 0;
        int spaceCount = 0;

        for (char c : text.toCharArray()) {
            if ((c >= 32 && c <= 126)) {
                printableCount++;
                if (c == ' ') {
                    spaceCount++;
                }
            }
        }

        double printableRatio = (double) printableCount / text.length();
        double spaceRatio = (double) spaceCount / text.length();

        return printableRatio > 0.9 && spaceRatio > 0.05;
    }
}