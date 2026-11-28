package p088E0;

import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: E0.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C0916b<K, V> implements Map.Entry<K, V>, InterfaceC21665a {

    /* JADX INFO: renamed from: a */
    public final K f3011a;

    /* JADX INFO: renamed from: b */
    public final V f3012b;

    public C0916b(K k10, V v9) {
        this.f3011a = k10;
        this.f3012b = v9;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        Map.Entry entry = obj instanceof Map.Entry ? (Map.Entry) obj : null;
        return entry != null && C19981l.m26521c(entry.getKey(), this.f3011a) && C19981l.m26521c(entry.getValue(), getValue());
    }

    @Override // java.util.Map.Entry
    public final K getKey() {
        return this.f3011a;
    }

    @Override // java.util.Map.Entry
    public V getValue() {
        return this.f3012b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        K k10 = this.f3011a;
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
        sb2.append(this.f3011a);
        sb2.append('=');
        sb2.append(getValue());
        return sb2.toString();
    }
}
