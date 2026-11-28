package p232Kj;

import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: Kj.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C3383b<K, V> implements Map.Entry<K, V>, InterfaceC21665a {

    /* JADX INFO: renamed from: a */
    public final K f11393a;

    /* JADX INFO: renamed from: b */
    public final V f11394b;

    public C3383b(K k10, V v9) {
        this.f11393a = k10;
        this.f11394b = v9;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        Map.Entry entry = obj instanceof Map.Entry ? (Map.Entry) obj : null;
        return entry != null && C19981l.m26521c(entry.getKey(), this.f11393a) && C19981l.m26521c(entry.getValue(), getValue());
    }

    @Override // java.util.Map.Entry
    public final K getKey() {
        return this.f11393a;
    }

    @Override // java.util.Map.Entry
    public V getValue() {
        return this.f11394b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        K k10 = this.f11393a;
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
        sb2.append(this.f11393a);
        sb2.append('=');
        sb2.append(getValue());
        return sb2.toString();
    }
}
