package util;

/**
 * Contains utility methods used throughout the project.
 */
public class Util {

    /**
     * Converts every word in a string to title case
     * @param str the string to convert
     * @return the string in title case
     */
    public static String toTitleCase(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }

        String[] words = str.split(" ");
        String result = "";

        for (int i = 0; i < words.length; i++) {
            if (!words[i].isEmpty()) {
                result += words[i].substring(0, 1).toUpperCase()
                        + words[i].substring(1).toLowerCase();

                if (i < words.length - 1) {
                    result += " ";
                }
            }
        }

        return result;
    }
}