package Kj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v<K, V> extends E0.u {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Kj.h<K, V> f11306e;

    public v(Kj.h<K, V> r2) {
            r1 = this;
            java.lang.String r0 = "parentIterator"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 1
            r1.<init>(r0)
            r1.f11306e = r2
            return
    }

    @Override // java.util.Iterator
    public final java.lang.Object next() {
            r4 = this;
            int r0 = r4.f3046d
            int r1 = r0 + 2
            r4.f3046d = r1
            Kj.c r1 = new Kj.c
            java.lang.Object[] r2 = r4.f3044b
            r3 = r2[r0]
            int r0 = r0 + 1
            r0 = r2[r0]
            Kj.h<K, V> r4 = r4.f11306e
            r1.<init>(r4, r3, r0)
            return r1
    }
}
