import java.util.*;
class CharacterPattern {
    private char character;
    private String[] pattern;
    public CharacterPattern(char character, String[] pattern) {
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

public class Main {

    public static void main(String[] args) {
        Map<Character, CharacterPattern> patternMap = new HashMap<>();

        patternMap.put('O', new CharacterPattern('O', new String[]{
                " ***** ",
                "*     *",
                "*     *",
                "*     *",
                "*     *",
                "*     *",
                " ***** "
        }));

        patternMap.put('P', new CharacterPattern('P', new String[]{
                "****** ",
                "*     *",
                "*     *",
                "****** ",
                "*      ",
                "*      ",
                "*      "
        }));

        patternMap.put('S', new CharacterPattern('S', new String[]{
                " ***** ",
                "*      ",
                "*      ",
                " ***** ",
                "      *",
                "      *",
                " ***** "
        }));
        String word = "OOPS";
        for (int row = 0; row < 7; row++) {
            for (char c : word.toCharArray()) {
                CharacterPattern cp = patternMap.get(c);
                if (cp != null) {
                    System.out.print(cp.getPattern()[row] + "   ");
                }
            }
            System.out.println();
        }
    }
}

    

