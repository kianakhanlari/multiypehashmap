package org.example;

import java.util.AbstractMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        MultiTypeHashMap<String, Object> map = new MultiTypeHashMap<>();
        map.put("A", "SA");
        map.put("B", 20);
        map.put("C","FA");
        map.put("D", 40);
        Integer a= map.get("A", Integer.class);
        String b = map.get("C", String.class);

        System.out.println("A= " + a);
        System.out.println("C=" + b);

        Map<Class<?>,List<EntryInfo<String, Object>>> groupedMap=map.entrySet().stream()
                .map(e -> new AbstractMap.SimpleEntry<>(e.getValue().getClass(), new EntryInfo<>(e.getKey(), e.getValue())))
                .collect(Collectors.groupingBy(
                        Map.Entry::getKey,
                        Collectors.mapping(Map.Entry::getValue, Collectors.toList())
                ));
        groupedMap.forEach((type, entries) -> System.out.println(type.getSimpleName() + ": " + entries));


    }
}