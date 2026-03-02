import java.util.*;
public class PrintOOPS {

    static class CharacterPatternMap {

        private char character;
        private String[] pattern;

        public CharacterPatternMap(char character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }

        public char getCharacter() {
            return character;
        }

        public String[] getPattern() {
            return pattern;
        }
    }

    public static void main(String[] args) {

        // Create pattern map storage
        Map<Character, CharacterPatternMap> patternLibrary = new HashMap<>();

        // Define patterns
        patternLibrary.put('O', new CharacterPatternMap('O', new String[]{
                "  OOO  ",
                " O   O ",
                " O   O ",
                " O   O ",
                " O   O ",
                " O   O ",
                "  OOO  "
        }));

        patternLibrary.put('P', new CharacterPatternMap('P', new String[]{
                " PPPP  ",
                " P   P ",
                " P   P ",
                " PPPP  ",
                " P     ",
                " P     ",
                " P     "
        }));

        patternLibrary.put('S', new CharacterPatternMap('S', new String[]{
                "  SSSS ",
                " S     ",
                " S     ",
                "  SSS  ",
                "     S ",
                "     S ",
                " SSSS  "
        }));

        String word = "OOPS";
        int height = 7;

        // Print banner horizontally
        for (int row = 0; row < height; row++) {

            StringBuilder line = new StringBuilder();

            for (char c : word.toCharArray()) {

                CharacterPatternMap pattern = patternLibrary.get(c);

                if (pattern != null) {
                    line.append(pattern.getPattern()[row]).append("  ");
                }
            }

            System.out.println(line);
        }
    }
}