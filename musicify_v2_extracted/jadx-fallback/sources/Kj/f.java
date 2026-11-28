package Kj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class f<K, V, T> extends E0.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Kj.e<K, V> f11288e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public K f11289f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f11290g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11291h;

    public f(Kj.e<K, V> r2, E0.u[] r3) {
            r1 = this;
            java.lang.String r0 = "builder"
            kotlin.jvm.internal.l.g(r2, r0)
            Kj.s<K, V> r0 = r2.f11280c
            r1.<init>(r0, r3)
            r1.f11288e = r2
            int r2 = r2.f11282e
            r1.f11291h = r2
            return
    }

    public final void f(int r7, Kj.s<?, ?> r8, K r9, int r10) {
            r6 = this;
            int r0 = r10 * 5
            java.lang.Object[] r1 = r6.f3018d
            E0.u[] r1 = (E0.u[]) r1
            r2 = 30
            if (r0 <= r2) goto L33
            r7 = r1[r10]
            java.lang.Object[] r8 = r8.f11303d
            int r0 = r8.length
            r7.getClass()
            r7.f3044b = r8
            r7.f3045c = r0
            r8 = 0
            r7.f3046d = r8
        L19:
            r7 = r1[r10]
            java.lang.Object[] r8 = r7.f3044b
            int r7 = r7.f3046d
            r7 = r8[r7]
            boolean r7 = kotlin.jvm.internal.l.c(r7, r9)
            if (r7 != 0) goto L30
            r7 = r1[r10]
            int r8 = r7.f3046d
            int r8 = r8 + 2
            r7.f3046d = r8
            goto L19
        L30:
            r6.f3016b = r10
            return
        L33:
            int r0 = com.apple.android.music.library3.Q0.A(r7, r0)
            r2 = 1
            int r0 = r2 << r0
            boolean r3 = r8.i(r0)
            java.lang.String r4 = "buffer"
            if (r3 == 0) goto L61
            int r7 = r8.f(r0)
            r9 = r1[r10]
            java.lang.Object[] r0 = r8.f11303d
            int r8 = r8.f11300a
            int r8 = java.lang.Integer.bitCount(r8)
            int r8 = r8 * 2
            r9.getClass()
            kotlin.jvm.internal.l.g(r0, r4)
            r9.f3044b = r0
            r9.f3045c = r8
            r9.f3046d = r7
            r6.f3016b = r10
            return
        L61:
            int r0 = r8.u(r0)
            Kj.s r3 = r8.t(r0)
            r1 = r1[r10]
            java.lang.Object[] r5 = r8.f11303d
            int r8 = r8.f11300a
            int r8 = java.lang.Integer.bitCount(r8)
            int r8 = r8 * 2
            r1.getClass()
            kotlin.jvm.internal.l.g(r5, r4)
            r1.f3044b = r5
            r1.f3045c = r8
            r1.f3046d = r0
            int r10 = r10 + r2
            r6.f(r7, r3, r9, r10)
            return
    }

    @Override // E0.e, java.util.Iterator
    public final T next() {
            r2 = this;
            Kj.e<K, V> r0 = r2.f11288e
            int r0 = r0.f11282e
            int r1 = r2.f11291h
            if (r0 != r1) goto L2a
            boolean r0 = r2.f3017c
            if (r0 == 0) goto L24
            java.lang.Object[] r0 = r2.f3018d
            E0.u[] r0 = (E0.u[]) r0
            int r1 = r2.f3016b
            r0 = r0[r1]
            java.lang.Object[] r1 = r0.f3044b
            int r0 = r0.f3046d
            r0 = r1[r0]
            r2.f11289f = r0
            r0 = 1
            r2.f11290g = r0
            java.lang.Object r2 = super.next()
            return r2
        L24:
            java.util.NoSuchElementException r2 = new java.util.NoSuchElementException
            r2.<init>()
            throw r2
        L2a:
            java.util.ConcurrentModificationException r2 = new java.util.ConcurrentModificationException
            r2.<init>()
            throw r2
    }

    @Override // E0.e, java.util.Iterator
    public final void remove() {
            r5 = this;
            boolean r0 = r5.f11290g
            if (r0 == 0) goto L4b
            boolean r0 = r5.f3017c
            r1 = 0
            Kj.e<K, V> r2 = r5.f11288e
            if (r0 == 0) goto L38
            if (r0 == 0) goto L32
            java.lang.Object[] r0 = r5.f3018d
            E0.u[] r0 = (E0.u[]) r0
            int r3 = r5.f3016b
            r0 = r0[r3]
            java.lang.Object[] r3 = r0.f3044b
            int r0 = r0.f3046d
            r0 = r3[r0]
            K r3 = r5.f11289f
            java.util.Map r4 = kotlin.jvm.internal.J.b(r2)
            r4.remove(r3)
            if (r0 == 0) goto L2b
            int r3 = r0.hashCode()
            goto L2c
        L2b:
            r3 = r1
        L2c:
            Kj.s<K, V> r4 = r2.f11280c
            r5.f(r3, r4, r0, r1)
            goto L41
        L32:
            java.util.NoSuchElementException r5 = new java.util.NoSuchElementException
            r5.<init>()
            throw r5
        L38:
            K r0 = r5.f11289f
            java.util.Map r3 = kotlin.jvm.internal.J.b(r2)
            r3.remove(r0)
        L41:
            r0 = 0
            r5.f11289f = r0
            r5.f11290g = r1
            int r0 = r2.f11282e
            r5.f11291h = r0
            return
        L4b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            r5.<init>()
            throw r5
    }
}
