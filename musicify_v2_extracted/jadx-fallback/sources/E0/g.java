package E0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class g<K, V, T> extends E0.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final E0.f<K, V> f3025e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public K f3026f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f3027g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3028h;

    public g(E0.f<K, V> r2, E0.u[] r3) {
            r1 = this;
            E0.t<K, V> r0 = r2.f3021c
            r1.<init>(r0, r3)
            r1.f3025e = r2
            int r2 = r2.f3023e
            r1.f3028h = r2
            return
    }

    public final void f(int r6, E0.t<?, ?> r7, K r8, int r9) {
            r5 = this;
            int r0 = r9 * 5
            java.lang.Object[] r1 = r5.f3018d
            E0.u[] r1 = (E0.u[]) r1
            r2 = 30
            if (r0 <= r2) goto L2d
            r6 = r1[r9]
            java.lang.Object[] r7 = r7.f3040d
            int r0 = r7.length
            r2 = 0
            r6.a(r7, r0, r2)
        L13:
            r6 = r1[r9]
            java.lang.Object[] r7 = r6.f3044b
            int r6 = r6.f3046d
            r6 = r7[r6]
            boolean r6 = kotlin.jvm.internal.l.c(r6, r8)
            if (r6 != 0) goto L2a
            r6 = r1[r9]
            int r7 = r6.f3046d
            int r7 = r7 + 2
            r6.f3046d = r7
            goto L13
        L2a:
            r5.f3016b = r9
            return
        L2d:
            int r0 = E0.x.o(r6, r0)
            r2 = 1
            int r0 = r2 << r0
            boolean r3 = r7.h(r0)
            if (r3 == 0) goto L50
            int r6 = r7.f(r0)
            r8 = r1[r9]
            java.lang.Object[] r0 = r7.f3040d
            int r7 = r7.f3037a
            int r7 = java.lang.Integer.bitCount(r7)
            int r7 = r7 * 2
            r8.a(r0, r7, r6)
            r5.f3016b = r9
            return
        L50:
            int r0 = r7.t(r0)
            E0.t r3 = r7.s(r0)
            r1 = r1[r9]
            java.lang.Object[] r4 = r7.f3040d
            int r7 = r7.f3037a
            int r7 = java.lang.Integer.bitCount(r7)
            int r7 = r7 * 2
            r1.a(r4, r7, r0)
            int r9 = r9 + r2
            r5.f(r6, r3, r8, r9)
            return
    }

    @Override // E0.e, java.util.Iterator
    public final T next() {
            r2 = this;
            E0.f<K, V> r0 = r2.f3025e
            int r0 = r0.f3023e
            int r1 = r2.f3028h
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
            r2.f3026f = r0
            r0 = 1
            r2.f3027g = r0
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
            boolean r0 = r5.f3027g
            if (r0 == 0) goto L4b
            boolean r0 = r5.f3017c
            r1 = 0
            E0.f<K, V> r2 = r5.f3025e
            if (r0 == 0) goto L38
            if (r0 == 0) goto L32
            java.lang.Object[] r0 = r5.f3018d
            E0.u[] r0 = (E0.u[]) r0
            int r3 = r5.f3016b
            r0 = r0[r3]
            java.lang.Object[] r3 = r0.f3044b
            int r0 = r0.f3046d
            r0 = r3[r0]
            K r3 = r5.f3026f
            java.util.Map r4 = kotlin.jvm.internal.J.b(r2)
            r4.remove(r3)
            if (r0 == 0) goto L2b
            int r3 = r0.hashCode()
            goto L2c
        L2b:
            r3 = r1
        L2c:
            E0.t<K, V> r4 = r2.f3021c
            r5.f(r3, r4, r0, r1)
            goto L41
        L32:
            java.util.NoSuchElementException r5 = new java.util.NoSuchElementException
            r5.<init>()
            throw r5
        L38:
            K r0 = r5.f3026f
            java.util.Map r3 = kotlin.jvm.internal.J.b(r2)
            r3.remove(r0)
        L41:
            r0 = 0
            r5.f3026f = r0
            r5.f3027g = r1
            int r0 = r2.f3023e
            r5.f3028h = r0
            return
        L4b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            r5.<init>()
            throw r5
    }
}
