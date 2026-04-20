package hust.soict.dsai.garbage;

public class ConcatenationInLoops {
    public static void main(String[] args) {

        int n = 50000;

        // 1. Dùng String (+)
        long start1 = System.currentTimeMillis();
        String s = "";
        for (int i = 0; i < n; i++) {
            s += "a";
        }
        long end1 = System.currentTimeMillis();
        System.out.println("String (+): " + (end1 - start1) + " ms");

        // 2. Dùng StringBuilder
        long start2 = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            sb.append("a");
        }
        long end2 = System.currentTimeMillis();
        System.out.println("StringBuilder: " + (end2 - start2) + " ms");

        // 3. Dùng StringBuffer
        long start3 = System.currentTimeMillis();
        StringBuffer sbf = new StringBuffer();
        for (int i = 0; i < n; i++) {
            sbf.append("a");
        }
        long end3 = System.currentTimeMillis();
        System.out.println("StringBuffer: " + (end3 - start3) + " ms");
    }
}