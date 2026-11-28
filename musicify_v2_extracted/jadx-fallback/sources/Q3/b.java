package Q3;

import Q3.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b<T extends Q3.a<T>> implements V3.k.a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final V3.k.a<? extends T> f15656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.List<p509z3.I> f15657b;

    public b(V3.k.a<? extends T> r1, java.util.List<p509z3.I> r2) {
            r0 = this;
            r0.<init>()
            r0.f15656a = r1
            r0.f15657b = r2
            return
    }

    @Override // V3.k.a
    public final java.lang.Object a(android.net.Uri r2, F3.l r3) throws java.io.IOException {
            r1 = this;
            V3.k$a<? extends T extends Q3.a<T>> r0 = r1.f15656a
            java.lang.Object r2 = r0.a(r2, r3)
            Q3.a r2 = (Q3.a) r2
            java.util.List<z3.I> r1 = r1.f15657b
            if (r1 == 0) goto L1a
            boolean r3 = r1.isEmpty()
            if (r3 == 0) goto L13
            goto L1a
        L13:
            java.lang.Object r1 = r2.copy(r1)
            Q3.a r1 = (Q3.a) r1
            return r1
        L1a:
            return r2
    }
}
