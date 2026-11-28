package Uf;

import java.io.Serializable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D<K, V> extends AbstractC2483i<K, V> implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K f22668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final V f22669b;

    public D(K k10, V v9) {
        this.f22668a = k10;
        this.f22669b = v9;
    }

    @Override // java.util.Map.Entry
    public final K getKey() {
        return this.f22668a;
    }

    @Override // java.util.Map.Entry
    public final V getValue() {
        return this.f22669b;
    }

    @Override // Uf.AbstractC2483i, java.util.Map.Entry
    public final V setValue(V v9) {
        throw new UnsupportedOperationException();
    }
}
