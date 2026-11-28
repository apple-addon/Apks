package com.google.protobuf;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.google.protobuf.Y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17973Y<K, V> extends LinkedHashMap<K, V> {

    /* JADX INFO: renamed from: b */
    public static final C17973Y<?, ?> f57321b;

    /* JADX INFO: renamed from: a */
    public boolean f57322a = true;

    static {
        C17973Y<?, ?> c17973y = new C17973Y<>();
        f57321b = c17973y;
        c17973y.f57322a = false;
    }

    /* JADX INFO: renamed from: a */
    public static <K, V> int m23416a(Map<K, V> map) {
        int iM23417b = 0;
        for (Map.Entry<K, V> entry : map.entrySet()) {
            iM23417b += m23417b(entry.getValue()) ^ m23417b(entry.getKey());
        }
        return iM23417b;
    }

    /* JADX INFO: renamed from: b */
    public static int m23417b(Object obj) {
        if (!(obj instanceof byte[])) {
            if (obj instanceof C17949K.c) {
                throw new UnsupportedOperationException();
            }
            return obj.hashCode();
        }
        byte[] bArr = (byte[]) obj;
        Charset charset = C17949K.f57250a;
        int length = bArr.length;
        for (byte b10 : bArr) {
            length = (length * 31) + b10;
        }
        if (length == 0) {
            return 1;
        }
        return length;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public static LinkedHashMap m23418c(Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<K, V> entry : map.entrySet()) {
            K key = entry.getKey();
            V value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                value = (V) Arrays.copyOf(bArr, bArr.length);
            }
            linkedHashMap.put(key, value);
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: h */
    public static <K, V> boolean m23419h(Map<K, V> map, Map<K, V> map2) {
        if (map == map2) {
            return true;
        }
        if (map.size() != map2.size()) {
            return false;
        }
        for (Map.Entry<K, V> entry : map.entrySet()) {
            if (!map2.containsKey(entry.getKey())) {
                return false;
            }
            V value = entry.getValue();
            V v9 = map2.get(entry.getKey());
            if (!(((value instanceof byte[]) && (v9 instanceof byte[])) ? Arrays.equals((byte[]) value, (byte[]) v9) : value.equals(v9))) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
        m23420f();
        super.clear();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        return isEmpty() ? Collections.EMPTY_SET : super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        return (obj instanceof Map) && m23419h(this, (Map) obj);
    }

    /* JADX INFO: renamed from: f */
    public final void m23420f() {
        if (!this.f57322a) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return m23416a(this);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final V put(K k10, V v9) {
        m23420f();
        Charset charset = C17949K.f57250a;
        k10.getClass();
        v9.getClass();
        return (V) super.put(k10, v9);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void putAll(Map<? extends K, ? extends V> map) {
        m23420f();
        for (K k10 : map.keySet()) {
            Charset charset = C17949K.f57250a;
            k10.getClass();
            map.get(k10).getClass();
        }
        super.putAll(map);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        m23420f();
        return (V) super.remove(obj);
    }
}
