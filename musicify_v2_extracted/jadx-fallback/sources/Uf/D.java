package Uf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D<K, V> extends Uf.AbstractC2483i<K, V> implements java.io.Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K f22668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final V f22669b;

    public D(K r1, V r2) {
            r0 = this;
            r0.<init>()
            r0.f22668a = r1
            r0.f22669b = r2
            return
    }

    @Override // java.util.Map.Entry
    public final K getKey() {
            r0 = this;
            K r0 = r0.f22668a
            return r0
    }

    @Override // java.util.Map.Entry
    public final V getValue() {
            r0 = this;
            V r0 = r0.f22669b
            return r0
    }

    @Override // Uf.AbstractC2483i, java.util.Map.Entry
    public final V setValue(V r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }
}
