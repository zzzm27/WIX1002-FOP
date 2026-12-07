package viva2;
import java.util.Scanner;

public class Question2 {

    public static void main(String[] args) {
        // 1. 读取源进制（2 到 16）
        try (Scanner sc = new Scanner(System.in)) {
            // 1. 读取源进制（2 到 16）
            System.out.print("Enter base (2-16): ");
            int base = 0;
            boolean baseParsed = false;
            if (sc.hasNextInt()) {
                base = sc.nextInt();
                baseParsed = true;
            }
            sc.nextLine(); // 吸收换行符
            
            // 2. 读取待转换的数字字符串
            System.out.print("Enter number: ");
            String numStr = sc.nextLine().trim();
            
            // 【严格按顺序校验 1】检查进制是否在 2 到 16 之间
            if (!baseParsed || base < 2 || base > 16) {
                System.out.println("Invalid base.");
                sc.close();
                return;
            }
            
            // 【严格按顺序校验 2】检查数字是否非空，且每一位字符都小于当前进制 base
            if (!isValidNumber(numStr, base)) {
                System.out.println("Invalid number for base " + base + ".");
                sc.close();
                return;
            }
            
            // 【严格按顺序校验 3】检查数字长度是否超过 12 位上限
            if (numStr.length() > 12) {
                System.out.println("Number too long (maximum 12 digits).");
                sc.close();
                return;
            }
            
            // 先统一转换成十进制（使用 long 防止 12 位十六进制溢出）
            long decimalVal = toDecimal(numStr, base);
            // 再从十进制分别转换成二进制、八进制和十六进制
            String binaryVal = fromDecimal(decimalVal, 2);
            String octalVal = fromDecimal(decimalVal, 8);
            String hexVal = fromDecimal(decimalVal, 16);
            // 统计二进制表示中 '1' 的个数
            int oneBits = countChar(binaryVal, '1');
            
            // 按要求格式输出全部结果
            System.out.println("Decimal: " + decimalVal);
            System.out.println("Binary: " + binaryVal);
            System.out.println("Octal: " + octalVal);
            System.out.println("Hexadecimal: " + hexVal);
            System.out.println("Number of 1 bits: " + oneBits);
        }
    }

    // 将单个字符转换为对应的数值（0~15），非法字符返回 -1
    public static int digitValue(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        } else if (c >= 'A' && c <= 'F') {
            return 10 + (c - 'A');
        } else if (c >= 'a' && c <= 'f') {
            // 兼容小写字母 a-f
            return 10 + (c - 'a');
        }
        return -1;
    }

    // 检查字符串在指定进制下是否合法（非空，且每位数值都在 0 到 base-1 之间）
    public static boolean isValidNumber(String s, int base) {
        if (s == null || s.isEmpty()) {
            return false;
        }
        for (int i = 0; i < s.length(); i++) {
            int val = digitValue(s.charAt(i));
            // 如果不是十六进制字符（val < 0）或数值大于等于当前进制（如 8 进制里出现 '8'），则非法
            if (val < 0 || val >= base) {
                return false;
            }
        }
        return true;
    }

    // 任意进制转十进制：从左到右遍历，每次把当前结果乘以 base 再加上当前位数值（霍纳法则）
    public static long toDecimal(String s, int base) {
        long result = 0; // 必须用 long，否则 12 位十六进制 FFFFFFFFFFFF 会超出 int 上限
        for (int i = 0; i < s.length(); i++) {
            int val = digitValue(s.charAt(i));
            result = result * base + val;
        }
        return result;
    }

    // 十进制转任意进制：不断除以目标进制取余数，并把余数字符拼接到结果字符串最前面
    public static String fromDecimal(long n, int base) {
        // 特判：如果数值为 0，直接返回 "0"，否则下面 while 循环不会执行
        if (n == 0) {
            return "0";
        }
        String digits = "0123456789ABCDEF"; // 映射表，保证 10~15 输出为大写 A~F
        String result = "";
        long current = n;

        while (current > 0) {
            int remainder = (int) (current % base);
            // 将新算出的低位余数拼在前面，省去反转字符串的麻烦
            result = digits.charAt(remainder) + result;
            current /= base;
        }
        return result;
    }

    // 统计字符串 s 中目标字符 target 出现的次数
    public static int countChar(String s, char target) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == target) {
                count++;
            }
        }
        return count;
    }
}