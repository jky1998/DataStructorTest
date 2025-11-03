package bOfString;

/**
 * 子串查询
 * 朴素匹配法
 */
public class SubstringSearch {
    public static void main(String[] args) {
        int position = search("goodgoogle", "google");
        System.out.println(position);
        int position2 = search("goodgoogle", "google");
        System.out.println(position2);
    }

    /**
     * 子串查询（朴素匹配法）
     * @param mainStr 主串
     * @param subStr 子串
     * @return 匹配的第一个位置
     */
    public static int search(String mainStr, String subStr) {
        if (mainStr == null || subStr == null || mainStr.length() < subStr.length()) {
            return -1;
        }
        for (int i = 0; i <= mainStr.length() - subStr.length(); i++) {
            for (int j = 0; j < subStr.length(); j++) {
                if (mainStr.charAt(i + j) != subStr.charAt(j)) {
                    break;
                }
                if (j == subStr.length() - 1) {
                    return i;
                }
            }
        }
        return -1;
    }

    /**
     * 朴素匹配法 教科书版
     * @param text 主串
     * @param pattern 子串
     * @return 第一次匹配到的起始下标；未匹配到则返回 -1
     */
    public static int naiveSearch(String text, String pattern) {
        int n = text.length();
        int m = pattern.length();
        if (n < m) {
            return -1;
        }

        for (int i = 0; i < n - m; i++) {
            int j = 0;
            while (j < m && text.charAt(i + j) == pattern.charAt(j)) {
                j++;
            }
            // 这边要注意while里面是j++，所以j == m
            if (j == m) {
                return i;
            }
        }
        return -1;
    }
}
