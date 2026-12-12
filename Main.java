public class Main {
    public static void main(String[] args) {
        SeparateChainingMap<String, Integer> map =
            new SeparateChainingMap<>(11);

        System.out.println("put(Aa, 10): " + map.put("Aa", 10));
        System.out.println("put(BB, 20): " + map.put("BB", 20));
        System.out.println("put(AaAa, 30): " + map.put("AaAa", 30));

        System.out.println("get(Aa): " + map.get("Aa"));
        System.out.println("get(BB): " + map.get("BB"));
        System.out.println("get(AaAa): " + map.get("AaAa"));

        System.out.println("put(Aa, 15): " + map.put("Aa", 15));
        System.out.println("get(Aa): " + map.get("Aa"));

        System.out.println("remove(BB): " + map.remove("BB"));
        System.out.println("Size: " + map.size());
    }
}

