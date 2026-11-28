package p370s;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a<K, V> extends p370s.b<K, V> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.HashMap<K, s.b.c<K, V>> f75152e;

    public a() {
            r1 = this;
            r1.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f75152e = r0
            return
    }

    @Override // p370s.b
    public final s.b.c<K, V> d(K r1) {
            r0 = this;
            java.util.HashMap<K, s.b$c<K, V>> r0 = r0.f75152e
            java.lang.Object r0 = r0.get(r1)
            s.b$c r0 = (s.b.c) r0
            return r0
    }

    @Override // p370s.b
    public final V e(K r3, V r4) {
            r2 = this;
            s.b$c r0 = r2.d(r3)
            if (r0 == 0) goto L9
            V r2 = r0.f75158b
            return r2
        L9:
            java.util.HashMap<K, s.b$c<K, V>> r0 = r2.f75152e
            s.b$c r1 = new s.b$c
            r1.<init>(r3, r4)
            int r4 = r2.f75156d
            int r4 = r4 + 1
            r2.f75156d = r4
            s.b$c<K, V> r4 = r2.f75154b
            if (r4 != 0) goto L1f
            r2.f75153a = r1
            r2.f75154b = r1
            goto L25
        L1f:
            r4.f75159c = r1
            r1.f75160d = r4
            r2.f75154b = r1
        L25:
            r0.put(r3, r1)
            r2 = 0
            return r2
    }

    @Override // p370s.b
    public final V f(K r2) {
            r1 = this;
            java.lang.Object r0 = super.f(r2)
            java.util.HashMap<K, s.b$c<K, V>> r1 = r1.f75152e
            r1.remove(r2)
            return r0
    }
}
