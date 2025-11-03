package bOfString;

import java.util.Arrays;
import java.util.Objects;

public class SubStringSearchKMP {
    public static void main(String[] args) {
        System.out.println(Arrays.toString(getNext("abababca")));
        System.out.println(kmpSearch("abcabcabx", "abcabx"));
        System.out.println(kmpSearch("aaaaa", "aaa"));
        System.out.println(kmpSearch("ababababca", "abababca"));
        System.out.println(kmpSearch("abcdef", "gh"));
        System.out.println(kmpSearch("abcdabcabcdabcdabde", "abcdabd"));
        System.out.println(kmpSearch("", "a"));
        System.out.println(kmpSearch("a", ""));
    }

    /**
     * KMP匹配算法 chatgpt指摘修正版
     * @param text 主串
     * @param pattern 子串
     * @return 匹配结果：-1 未匹配到；>=0 匹配位置
     */
    public static int kmpSearch(String text, String pattern) {
        int tLen = text.length();
        int pLen = pattern.length();
        if (tLen < pLen) {
            return -1;
        }
        if (pLen == 0) {
            return 0;
        }
        int[] next = getNext(pattern);
        int i = 0;
        int j = 0;
        while (i < tLen) {
            if (text.charAt(i) == pattern.charAt(j)) {
                i++;
                j++;
            } else {
                if (j == 0) {
                    i++;
                } else {
                    j = next[j - 1];
                }
            }
            if (j == pLen) {
                return i - j;
            }
        }
        return -1;
    }

    /**
     * 部分匹配表（next数组） KMP标准版
     * @param pattern 子串
     * @return next数组
     */
    public static int[] getNext(String pattern) {
        int len = pattern.length();
        int[] next = new int[len];
        next[0] = 0;

        int j = 0;
        for (int i = 1; i < len; i++) {
            while (j > 0 && pattern.charAt(i) != pattern.charAt(j)) {
                j = next[j - 1];
            }
            if (pattern.charAt(i) == pattern.charAt(j)) {
                j++;
            }
            next[i] = j;
        }
        return next;
    }

    /**
     * KMP匹配算法 jky
     * from gpt指摘：
     * 1. pos 没必要
     *   在 KMP 中，i 本身就表示主串当前对齐位置，
     *   pos 是暴力法中“起点回退”的概念。
     *   而 KMP 是 不回退主串 的，因此 pos 可以完全去掉。
     * 2. if ((i - 1 + pLen) > tLen) 的判断逻辑可以省略
     *    因为 while 条件 i < text.length() 已经限制住了。
     *
     * @param text 主串
     * @param pattern 子串
     * @return 匹配结果：-1 未匹配到；>=0 匹配位置
     */
    public static int kmpSearchJky(String text, String pattern) {
        int tLen = text.length();
        int pLen = pattern.length();
        if (tLen < pLen) {
            return -1;
        }
        if (pLen == 0) {
            return 0;
        }
        int[] next = getNext(pattern);
        // 返回结果
        int pos = 0;
        // 主串指针
        int i = 0;
        // 子串指针
        int j = 0;
        while (i < text.length()) {
            if (text.charAt(i) != pattern.charAt(j)) {
                if (j == 0) {
                    pos += 1;
                } else if (j < pLen) {
                    pos += i - next[j - 1];
                }
                i = pos;
                if ((i - 1 + pLen) > tLen) {
                    return -1;
                }
                j = 0;
            } else {
                if (j == pLen - 1) {
                    return pos;
                }
                i++;
                j++;
            }
        }
        return -1;
    }

    /**
     * 部分匹配表（next数组） jky暴力版
     * @param pattern 子串
     * @return next数组
     */
    public static int[] getNextArray(String pattern) {
        int len = pattern.length();
        int[] next = new int[len];
        next[0] = 0;

        for (int i = 1; i < len; i++) {
            int j = 1;
            while (j <= i) {
                if (Objects.equals(pattern.substring(0, j), pattern.substring(i - j + 1, i + 1))) {
                    next[i] = j;
                }
                j++;
            }
        }
        return next;
    }
}
