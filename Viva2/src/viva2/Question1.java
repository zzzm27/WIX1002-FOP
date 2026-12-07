package viva2;
import java.util.Scanner;

public class Question1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. 读取操作模式（ENCRYPT 或 DECRYPT）
        System.out.print("Mode: ");
        String mode = sc.nextLine().trim();

        // 2. 读取密钥（必须安全读取整数，防止输入非数字导致崩溃）
        System.out.print("Key: ");
        int key = 0;
        boolean keyParsed = false;
        if (sc.hasNextInt()) {
            key = sc.nextInt();
            keyParsed = true;
        }
        sc.nextLine(); // 吸收 nextInt() 留下的换行符

        // 3. 读取明文或密文消息
        System.out.print("Message: ");
        String message = sc.nextLine();

        // 【严格按顺序校验 1】检查模式是否合法（不区分大小写）
        if (!mode.equalsIgnoreCase("ENCRYPT") && !mode.equalsIgnoreCase("DECRYPT")) {
            System.out.println("Invalid mode.");
            sc.close();
            return;
        }

        // 【严格按顺序校验 2】检查密钥是否在 1 到 25 之间
        if (!keyParsed || !isValidKey(key)) {
            System.out.println("Invalid key.");
            sc.close();
            return;
        }

        // 【严格按顺序校验 3】检查消息是否为空或全为空格
        if (message == null || message.trim().isEmpty()) {
            System.out.println("Invalid message.");
            sc.close();
            return;
        }

        // 校验全部通过，执行加密或解密并输出结果
        if (mode.equalsIgnoreCase("ENCRYPT")) {
            System.out.println("Encrypted: " + encrypt(message, key));
        } else {
            System.out.println("Decrypted: " + decrypt(message, key));
        }

        sc.close();
    }

    // 判断密钥是否在 1~25 的合法范围内
    public static boolean isValidKey(int key) {
        return key >= 1 && key <= 25;
    }

    // 对单个字符进行向前（加密）或向后（解密）移位
    public static char shiftChar(char c, int key, boolean forward) {
        if (c >= 'A' && c <= 'Z') {
            // 大写字母：在 26 个字母内循环移位
            int shift = forward ? key : -key;
            // +26 再 %26 是为了防止解密向后移位时出现负数导致下标越界
            int offset = ((c - 'A' + shift) % 26 + 26) % 26;
            return (char) ('A' + offset);
        } else if (c >= 'a' && c <= 'z') {
            // 小写字母：在 26 个字母内循环移位
            int shift = forward ? key : -key;
            int offset = ((c - 'a' + shift) % 26 + 26) % 26;
            return (char) ('a' + offset);
        } else if (c >= '0' && c <= '9') {
            // 数字：只按 key 的最后一位（key % 10）在 0~9 内循环移位
            int digitShift = key % 10;
            int shift = forward ? digitShift : -digitShift;
            int offset = ((c - '0' + shift) % 10 + 10) % 10;
            return (char) ('0' + offset);
        }
        // 空格、标点符号等其他字符保持原样不变
        return c;
    }

    // 第一阶段（加密）：把整句话的每个字符向前移位
    public static String caesarShift(String str, int key) {
        char[] chars = str.toCharArray();
        for (int i = 0; i < chars.length; i++) {
            chars[i] = shiftChar(chars[i], key, true);
        }
        return new String(chars);
    }

    // 第一阶段逆向（解密）：把整句话的每个字符向后回退移位
    public static String caesarUnshift(String str, int key) {
        char[] chars = str.toCharArray();
        for (int i = 0; i < chars.length; i++) {
            chars[i] = shiftChar(chars[i], key, false);
        }
        return new String(chars);
    }

    // 第二阶段：按空格拆分并逐个翻转单词，保留原有空格位置（不使用 StringBuilder.reverse）
    public static String reverseWords(String str) {
        char[] chars = str.toCharArray();
        int n = chars.length;
        int i = 0;

        while (i < n) {
            // 遇到空格直接跳过，保证空格原封不动
            if (chars[i] == ' ') {
                i++;
                continue;
            }
            // 记录当前单词的起始下标 start
            int start = i;
            while (i < n && chars[i] != ' ') {
                i++;
            }
            // 记录当前单词的结束下标 end
            int end = i - 1;

            // 使用双指针首尾交换字符，手动翻转当前单词
            while (start < end) {
                char temp = chars[start];
                chars[start] = chars[end];
                chars[end] = temp;
                start++;
                end--;
            }
        }
        return new String(chars);
    }

    // 加密主流程：先移位（caesarShift），再逐词翻转（reverseWords）
    public static String encrypt(String message, int key) {
        String shifted = caesarShift(message, key);
        return reverseWords(shifted);
    }

    // 解密主流程（顺序相反）：先逐词翻转还原（reverseWords），再向后退回移位（caesarUnshift）
    public static String decrypt(String cipher, int key) {
        String unflipped = reverseWords(cipher);
        return caesarUnshift(unflipped, key);
    }
}