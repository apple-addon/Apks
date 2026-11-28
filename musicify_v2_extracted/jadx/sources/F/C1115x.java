package F;

import java.util.Map;

/* JADX INFO: renamed from: F.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1115x<K, V> implements Map.Entry<K, V>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K f3685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final V f3686b;

    public C1115x(K k10, V v9) {
        this.f3685a = k10;
        this.f3686b = v9;
    }

    @Override // java.util.Map.Entry
    public final K getKey() {
        return this.f3685a;
    }

    @Override // java.util.Map.Entry
    public final V getValue() {
        return this.f3686b;
    }

    @Override // java.util.Map.Entry
    public final V setValue(V v9) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
