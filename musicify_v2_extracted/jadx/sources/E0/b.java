package E0;

import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class b<K, V> implements Map.Entry<K, V>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K f3008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final V f3009b;

    public b(K k10, V v9) {
        this.f3008a = k10;
        this.f3009b = v9;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        Map.Entry entry = obj instanceof Map.Entry ? (Map.Entry) obj : null;
        return entry != null && kotlin.jvm.internal.l.c(entry.getKey(), this.f3008a) && kotlin.jvm.internal.l.c(entry.getValue(), getValue());
    }

    @Override // java.util.Map.Entry
    public final K getKey() {
        return this.f3008a;
    }

    @Override // java.util.Map.Entry
    public V getValue() {
        return this.f3009b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        K k10 = this.f3008a;
        int iHashCode = k10 != null ? k10.hashCode() : 0;
        V value = getValue();
        return iHashCode ^ (value != null ? value.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public V setValue(V v9) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f3008a);
        sb2.append('=');
        sb2.append(getValue());
        return sb2.toString();
    }
}
