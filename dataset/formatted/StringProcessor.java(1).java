public class StringProcessor {
  public static String reverse(String s) {
    StringBuilder sb = new StringBuilder();
    for (int i = s.length() - 1; i >= 0; i--) {
      sb.append(s.charAt(i));
    }
    return sb.toString();
  }

  public static int countVowels(String s) {
    int c = 0;
    for (int i = 0; i < s.length(); i++) {
      char ch = Character.toLowerCase(s.charAt(i));
      if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
        c++;
      }
    }
    return c;
  }

  public static boolean isPalindrome(String s) {
    String r = reverse(s);
    return r.equals(s);
  }
}
