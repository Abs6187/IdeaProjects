public class Reverse{
    public static void main(String[] args) {
        String str = " I am an Educator ";
        String ans = "";
        System.out.println(str);

        StringBuilder sb = new StringBuilder("");
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch != ' ') {
                sb.append(ch);
            } else {
                sb.reverse();
                ans += sb;
                ans += " ";
                sb.delete(0, sb.length());

            }
        }
        System.out.println(sb);
        System.out.println(ans);
    }
}
