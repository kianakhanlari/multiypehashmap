package org.example;

import java.util.HashMap;
import java.util.Map;

class MultiTypeHashMap<K, object> extends HashMap<K, object> {

    public <T> T get(K key, Class<T> valueType) {
        object value =  super.get(key);
        if (valueType.isInstance(value)) {
            return valueType.cast(value);
        }
        return null;
    }
}
