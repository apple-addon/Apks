package androidx.datastore.preferences.protobuf;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8901K<K, V> extends LinkedHashMap<K, V> {

    /* JADX INFO: renamed from: b */
    public static final C8901K<?, ?> f31073b;

    /* JADX INFO: renamed from: a */
    public boolean f31074a = true;

    static {
        C8901K<?, ?> c8901k = new C8901K<>();
        f31073b = c8901k;
        c8901k.f31074a = false;
    }

    /* JADX INFO: renamed from: a */
    public static int m11738a(Object obj) {
        if (!(obj instanceof byte[])) {
            if (obj instanceof C8959y.a) {
                throw new UnsupportedOperationException();
            }
            return obj.hashCode();
        }
        byte[] bArr = (byte[]) obj;
        Charset charset = C8959y.f31224a;
        int length = bArr.length;
        for (byte b10 : bArr) {
            length = (length * 31) + b10;
        }
        if (length == 0) {
            return 1;
        }
        return length;
    }

    /* JADX INFO: renamed from: b */
    public final void m11739b() {
        if (!this.f31074a) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: c */
    public final C8901K<K, V> m11740c() {
        if (isEmpty()) {
            return new C8901K<>();
        }
        C8901K<K, V> c8901k = new C8901K<>(this);
        c8901k.f31074a = true;
        return c8901k;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
        m11739b();
        super.clear();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        return isEmpty() ? Collections.EMPTY_SET : super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        boolean z10;
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (this != map) {
                if (size() == map.size()) {
                    Iterator<Map.Entry<K, V>> it = entrySet().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Map.Entry<K, V> next = it.next();
                            if (map.containsKey(next.getKey())) {
                                V value = next.getValue();
                                Object obj2 = map.get(next.getKey());
                                if (!(((value instanceof byte[]) && (obj2 instanceof byte[])) ? Arrays.equals((byte[]) value, (byte[]) obj2) : value.equals(obj2))) {
                                }
                            }
                        } else {
                            z10 = true;
                        }
                    }
                }
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int iM11738a = 0;
        for (Map.Entry<K, V> entry : entrySet()) {
            iM11738a += m11738a(entry.getValue()) ^ m11738a(entry.getKey());
        }
        return iM11738a;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final V put(K k10, V v9) {
        m11739b();
        Charset charset = C8959y.f31224a;
        k10.getClass();
        v9.getClass();
        return (V) super.put(k10, v9);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void putAll(Map<? extends K, ? extends V> map) {
        m11739b();
        for (K k10 : map.keySet()) {
            Charset charset = C8959y.f31224a;
            k10.getClass();
            map.get(k10).getClass();
        }
        super.putAll(map);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        m11739b();
        return (V) super.remove(obj);
    }
}
