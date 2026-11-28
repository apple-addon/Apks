package F;

/* JADX INFO: renamed from: F.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1115x<K, V> implements java.util.Map.Entry<K, V>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K f3685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final V f3686b;

    public C1115x(K r1, V r2) {
            r0 = this;
            r0.<init>()
            r0.f3685a = r1
            r0.f3686b = r2
            return
    }

    @Override // java.util.Map.Entry
    public final K getKey() {
            r0 = this;
            K r0 = r0.f3685a
            return r0
    }

    @Override // java.util.Map.Entry
    public final V getValue() {
            r0 = this;
            V r0 = r0.f3686b
            return r0
    }

    @Override // java.util.Map.Entry
    public final V setValue(V r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }
}
