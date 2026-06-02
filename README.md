Generic practice:
# MultiTypeHashMap

A custom HashMap implementation that supports type-safe retrieval of values.

## Features

- Extends Java HashMap
- Generic `get(key, Class<T>)` method
- Runtime type validation
- Prevents invalid casts by returning null
- Groups map entries by value type using Java Streams
- Uses a custom EntryInfo model for key-value representation

## Concepts Practiced

- Object-Oriented Programming (Inheritance)
- Java Generics
- Runtime Type Checking
- Stream API
- Collectors.groupingBy
- Type Safety

## Example

```java
map.put("userId", "id");
Integer userId = map.get("userId", Integer.class);
// returns null

map.put("username", "admin");
String username = map.get("username", String.class);
// returns "admin"
