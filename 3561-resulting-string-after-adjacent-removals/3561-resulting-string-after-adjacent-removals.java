
class Solution {
    public String resultingString(String s) {

        StringBuilder sb = new StringBuilder();

        for (char ch : s.toCharArray()) {

            if (sb.length() > 0) {

                char last = sb.charAt(sb.length() - 1);

                if (Math.abs(ch - last) == 1 || Math.abs(ch - last) == 25) {
                    sb.deleteCharAt(sb.length() - 1);
                    continue;
                }
            }

            sb.append(ch);
        }

        return sb.toString();
    }
}
