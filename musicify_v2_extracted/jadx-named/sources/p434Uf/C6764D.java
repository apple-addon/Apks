package p434Uf;

import java.io.Serializable;

/* JADX INFO: renamed from: Uf.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6764D<K, V> extends AbstractC6802i<K, V> implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a */
    public final K f22960a;

    /* JADX INFO: renamed from: b */
    public final V f22961b;

    public C6764D(K k10, V v9) {
        this.f22960a = k10;
        this.f22961b = v9;
    }

    @Override // java.util.Map.Entry
    public final K getKey() {
        return this.f22960a;
    }

    @Override // java.util.Map.Entry
    public final V getValue() {
        return this.f22961b;
    }

    @Override // p434Uf.AbstractC6802i, java.util.Map.Entry
    public final V setValue(V v9) {
        throw new UnsupportedOperationException();
    }
}
