import java.util.LinkedHashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class Huffman {

    static class Node {
        char symbol;
        int rate;
        Node left, right;

        Node(char symbol, int rate, Node left, Node right) {
            this.symbol = symbol;
            this.rate = rate;
            this.left = left;
            this.right = right;
        }
    }

    static Map<Character, Integer> countRates(String text) {
        Map<Character, Integer> rates = new LinkedHashMap<>();
        for (char c : text.toCharArray()) rates.put(c, rates.getOrDefault(c, 0) + 1);
        return rates;
    }

    static Node buildTree(Map<Character, Integer> rates) {
        PriorityQueue<Node> list = new PriorityQueue<>((a, b) -> a.rate - b.rate);
        for (char c : rates.keySet()) list.add(new Node(c, rates.get(c), null, null));
        while (list.size() > 1) {
            Node a = list.poll();
            Node b = list.poll();
            list.add(new Node('\0', a.rate + b.rate, a, b));
        }
        return list.poll();
    }

    static void buildCodes(Node node, String code, Map<Character, String> codes) {
        if (node.left == null) {
            codes.put(node.symbol, code.isEmpty() ? "0" : code);
            return;
        }
        buildCodes(node.left, code + "0", codes);
        buildCodes(node.right, code + "1", codes);
    }

    static String encode(String text, Map<Character, String> codes) {
        String result = "";
        for (char c : text.toCharArray()) result += codes.get(c);
        return result;
    }

    static String decode(String bits, Node root) {
        String result = "";
        Node node = root;
        for (char b : bits.toCharArray()) {
            if (root.left != null) node = b == '0' ? node.left : node.right;
            if (node.left == null) {
                result += node.symbol;
                node = root;
            }
        }
        return result;
    }

    static int uniformLength(String text, int symbols) {
        int bits = 1;
        while ((1 << bits) < symbols) bits++;
        return bits * text.length();
    }

    public static void main(String[] args) {
        String text = "абабагаламага";
        Map<Character, Integer> rates = countRates(text);
        Node root = buildTree(rates);
        Map<Character, String> codes = new LinkedHashMap<>();
        buildCodes(root, "", codes);
        String encoded = encode(text, codes);

        System.out.println("Фраза: " + text);
        for (char c : codes.keySet())
            System.out.println(c + " - частота " + rates.get(c) + ", код " + codes.get(c));
        System.out.println("Закодовано: " + encoded);
        System.out.println("Розкодовано: " + decode(encoded, root));
        System.out.println("Довжина за Хаффманом: " + encoded.length() + " біт");
        System.out.println("Довжина рівномірним кодом: " + uniformLength(text, rates.size()) + " біт");
    }
}