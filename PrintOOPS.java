import java.util.HashMap;
import java.util.Map;

public class PrintOOPS {

    public static void main(String[] args) {

        Map<Character, String[]> patternMap = initializePatterns();

        String word = "OOPS";

        renderBanner(word, patternMap);
    }

    private static Map<Character, String[]> initializePatterns() {

        Map<Character, String[]> map = new HashMap<>();

        map.put('O', new String[]{
                "  OOO  ",
                " O   O ",
                " O   O ",
                " O   O ",
                " O   O ",
                " O   O ",
                "  OOO  "
        });

        map.put('P', new String[]{
                " PPPP  ",
                " P   P ",
                " P   P ",
                " PPPP  ",
                " P     ",
                " P     ",
                " P     "
        });

        map.put('S', new String[]{
                "  SSSS ",
                " S     ",
                " S     ",
                "  SSS  ",
                "     S ",
                "     S ",
                " SSSS  "
        });

        return map;
    }

    private static void renderBanner(String word, Map<Character, String[]> patternMap) {

        int height = 7;

        for (int row = 0; row < height; row++) {

            StringBuilder line = new StringBuilder();

            for (char ch : word.toCharArray()) {

                String[] pattern = patternMap.get(ch);

                if (pattern != null) {
                    line.append(pattern[row]).append("  ");
                }
            }

            System.out.println(line);
        }
    }
}