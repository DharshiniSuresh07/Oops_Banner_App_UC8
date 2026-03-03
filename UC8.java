

import java.util.HashMap;
public class OOPSBannerApp {
    public static HashMap<Character, String[]> createCharacterMap() {

        HashMap<Character, String[]> charMap = new HashMap<>();  
        charMap.put('0', new String[]{
                "  ***  ",
                " *   * ",
                "*     *",
                "*     *",
                "*     *",
                " *   * ",
                "  ***  "
        });
        charMap.put('P', new String[]{
                " ***** ",
                " *    *",
                " *    *",
                " ***** ",
                " *     ",
                " *     ",
                " *     "
        });
        charMap.put('S', new String[]{
                "  *****",
                " *     ",
                " *     ",
                "  *****",
                "      *",
                "      *",
                " ***** "
        });

        // Pattern for space
        charMap.put(' ', new String[]{
                "       ",
                "       ",
                "       ",
                "       ",
                "       ",
                "       ",
                "       "
        });

        return charMap;
    }
    public static void displayBanner(String message, HashMap<Character, String[]> charMap) {
        for (int line = 0; line < patternHeight; line++) {
            StringBuilder sb = new StringBuilder();
            for (char ch : message.toCharArray()) {
                String[] pattern = charMap.getOrDefault(ch, charMap.get(' '));
                sb.append(pattern[line]).append("  ");
            }
            System.out.println(sb.toString());
        }
    }   
    public static void main(String[] args) {
        HashMap<Character, String[]> charMap = createCharacterMap();
        String message = "00PS";
        displayBanner(message, charMap);
    }
}