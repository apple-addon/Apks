package E0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class y<K, V> extends E0.u {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final E0.i<K, V> f3048e;

    public y(E0.i<K, V> r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.f3048e = r2
            return
    }

    @Override // java.util.Iterator
    public final java.lang.Object next() {
            r4 = this;
            int r0 = r4.f3046d
            int r1 = r0 + 2
            r4.f3046d = r1
            E0.c r1 = new E0.c
            java.lang.Object[] r2 = r4.f3044b
            r3 = r2[r0]
            int r0 = r0 + 1
            r0 = r2[r0]
            E0.i<K, V> r4 = r4.f3048e
            r1.<init>(r4, r3, r0)
            return r1
    }
}
