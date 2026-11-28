package E0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class e implements java.util.Iterator, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3017c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.Object[] f3018d;

    public e(E0.t r3, E0.u[] r4) {
            r2 = this;
            r0 = 0
            r2.f3015a = r0
            r2.<init>()
            r2.f3018d = r4
            r0 = 1
            r2.f3017c = r0
            r0 = 0
            r4 = r4[r0]
            java.lang.Object[] r1 = r3.f3040d
            int r3 = r3.f3037a
            int r3 = java.lang.Integer.bitCount(r3)
            int r3 = r3 * 2
            r4.a(r1, r3, r0)
            r2.f3016b = r0
            r2.a()
            return
    }

    public e(Kj.s r4, E0.u[] r5) {
            r3 = this;
            r0 = 1
            r3.f3015a = r0
            java.lang.String r0 = "node"
            kotlin.jvm.internal.l.g(r4, r0)
            r3.<init>()
            r3.f3018d = r5
            r0 = 1
            r3.f3017c = r0
            r0 = 0
            r5 = r5[r0]
            java.lang.Object[] r1 = r4.f11303d
            int r4 = r4.f11300a
            int r4 = java.lang.Integer.bitCount(r4)
            int r4 = r4 * 2
            r5.getClass()
            java.lang.String r2 = "buffer"
            kotlin.jvm.internal.l.g(r1, r2)
            r5.f3044b = r1
            r5.f3045c = r4
            r5.f3046d = r0
            r3.f3016b = r0
            r3.b()
            return
    }

    public void a() {
            r9 = this;
            int r0 = r9.f3016b
            java.lang.Object[] r1 = r9.f3018d
            E0.u[] r1 = (E0.u[]) r1
            r2 = r1[r0]
            int r3 = r2.f3046d
            int r2 = r2.f3045c
            if (r3 >= r2) goto Lf
            return
        Lf:
            r2 = -1
            r3 = 0
            if (r2 >= r0) goto L4b
            int r4 = r9.c(r0)
            if (r4 != r2) goto L2b
            r5 = r1[r0]
            int r6 = r5.f3046d
            java.lang.Object[] r7 = r5.f3044b
            int r8 = r7.length
            if (r6 >= r8) goto L2b
            int r4 = r7.length
            int r6 = r6 + 1
            r5.f3046d = r6
            int r4 = r9.c(r0)
        L2b:
            if (r4 == r2) goto L30
            r9.f3016b = r4
            return
        L30:
            if (r0 <= 0) goto L3f
            int r2 = r0 + (-1)
            r2 = r1[r2]
            int r4 = r2.f3046d
            java.lang.Object[] r5 = r2.f3044b
            int r5 = r5.length
            int r4 = r4 + 1
            r2.f3046d = r4
        L3f:
            r2 = r1[r0]
            E0.t r4 = E0.t.f3036e
            java.lang.Object[] r4 = r4.f3040d
            r2.a(r4, r3, r3)
            int r0 = r0 + (-1)
            goto Lf
        L4b:
            r9.f3017c = r3
            return
    }

    public void b() {
            r9 = this;
            int r0 = r9.f3016b
            java.lang.Object[] r1 = r9.f3018d
            E0.u[] r1 = (E0.u[]) r1
            r2 = r1[r0]
            int r3 = r2.f3046d
            int r2 = r2.f3045c
            if (r3 >= r2) goto Lf
            return
        Lf:
            r2 = -1
            r3 = 0
            if (r2 >= r0) goto L56
            int r4 = r9.d(r0)
            if (r4 != r2) goto L2b
            r5 = r1[r0]
            int r6 = r5.f3046d
            java.lang.Object[] r7 = r5.f3044b
            int r8 = r7.length
            if (r6 >= r8) goto L2b
            int r4 = r7.length
            int r6 = r6 + 1
            r5.f3046d = r6
            int r4 = r9.d(r0)
        L2b:
            if (r4 == r2) goto L30
            r9.f3016b = r4
            return
        L30:
            if (r0 <= 0) goto L3f
            int r2 = r0 + (-1)
            r2 = r1[r2]
            int r4 = r2.f3046d
            java.lang.Object[] r5 = r2.f3044b
            int r5 = r5.length
            int r4 = r4 + 1
            r2.f3046d = r4
        L3f:
            r2 = r1[r0]
            Kj.s r4 = Kj.s.f11299e
            java.lang.Object[] r4 = r4.f11303d
            r2.getClass()
            java.lang.String r5 = "buffer"
            kotlin.jvm.internal.l.g(r4, r5)
            r2.f3044b = r4
            r2.f3045c = r3
            r2.f3046d = r3
            int r0 = r0 + (-1)
            goto Lf
        L56:
            r9.f3017c = r3
            return
    }

    public int c(int r5) {
            r4 = this;
            java.lang.Object[] r0 = r4.f3018d
            E0.u[] r0 = (E0.u[]) r0
            r1 = r0[r5]
            int r2 = r1.f3046d
            int r3 = r1.f3045c
            if (r2 >= r3) goto Ld
            return r5
        Ld:
            java.lang.Object[] r1 = r1.f3044b
            int r3 = r1.length
            if (r2 >= r3) goto L43
            int r3 = r1.length
            r1 = r1[r2]
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator>"
            kotlin.jvm.internal.l.e(r1, r2)
            E0.t r1 = (E0.t) r1
            r2 = 6
            r3 = 0
            if (r5 != r2) goto L2b
            int r2 = r5 + 1
            r0 = r0[r2]
            java.lang.Object[] r1 = r1.f3040d
            int r2 = r1.length
            r0.a(r1, r2, r3)
            goto L3c
        L2b:
            int r2 = r5 + 1
            r0 = r0[r2]
            java.lang.Object[] r2 = r1.f3040d
            int r1 = r1.f3037a
            int r1 = java.lang.Integer.bitCount(r1)
            int r1 = r1 * 2
            r0.a(r2, r1, r3)
        L3c:
            int r5 = r5 + 1
            int r4 = r4.c(r5)
            return r4
        L43:
            r4 = -1
            return r4
    }

    public int d(int r6) {
            r5 = this;
            java.lang.Object[] r0 = r5.f3018d
            E0.u[] r0 = (E0.u[]) r0
            r1 = r0[r6]
            int r2 = r1.f3046d
            int r3 = r1.f3045c
            if (r2 >= r3) goto Ld
            return r6
        Ld:
            java.lang.Object[] r1 = r1.f3044b
            int r3 = r1.length
            if (r2 >= r3) goto L54
            int r3 = r1.length
            r1 = r1[r2]
            java.lang.String r2 = "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator, V of kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator>"
            kotlin.jvm.internal.l.e(r1, r2)
            Kj.s r1 = (Kj.s) r1
            r2 = 6
            r3 = 0
            if (r6 != r2) goto L31
            int r2 = r6 + 1
            r0 = r0[r2]
            java.lang.Object[] r1 = r1.f11303d
            int r2 = r1.length
            r0.getClass()
            r0.f3044b = r1
            r0.f3045c = r2
            r0.f3046d = r3
            goto L4d
        L31:
            int r2 = r6 + 1
            r0 = r0[r2]
            java.lang.Object[] r2 = r1.f11303d
            int r1 = r1.f11300a
            int r1 = java.lang.Integer.bitCount(r1)
            int r1 = r1 * 2
            r0.getClass()
            java.lang.String r4 = "buffer"
            kotlin.jvm.internal.l.g(r2, r4)
            r0.f3044b = r2
            r0.f3045c = r1
            r0.f3046d = r3
        L4d:
            int r6 = r6 + 1
            int r5 = r5.d(r6)
            return r5
        L54:
            r5 = -1
            return r5
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r1 = this;
            int r0 = r1.f3015a
            switch(r0) {
                case 0: goto L8;
                default: goto L5;
            }
        L5:
            boolean r1 = r1.f3017c
            return r1
        L8:
            boolean r1 = r1.f3017c
            return r1
    }

    @Override // java.util.Iterator
    public java.lang.Object next() {
            r2 = this;
            int r0 = r2.f3015a
            switch(r0) {
                case 0: goto L1f;
                default: goto L5;
            }
        L5:
            boolean r0 = r2.f3017c
            if (r0 == 0) goto L19
            java.lang.Object[] r0 = r2.f3018d
            E0.u[] r0 = (E0.u[]) r0
            int r1 = r2.f3016b
            r0 = r0[r1]
            java.lang.Object r0 = r0.next()
            r2.b()
            return r0
        L19:
            java.util.NoSuchElementException r2 = new java.util.NoSuchElementException
            r2.<init>()
            throw r2
        L1f:
            boolean r0 = r2.f3017c
            if (r0 == 0) goto L33
            java.lang.Object[] r0 = r2.f3018d
            E0.u[] r0 = (E0.u[]) r0
            int r1 = r2.f3016b
            r0 = r0[r1]
            java.lang.Object r0 = r0.next()
            r2.a()
            return r0
        L33:
            java.util.NoSuchElementException r2 = new java.util.NoSuchElementException
            r2.<init>()
            throw r2
    }

    @Override // java.util.Iterator
    public void remove() {
            r1 = this;
            int r1 = r1.f3015a
            switch(r1) {
                case 0: goto Ld;
                default: goto L5;
            }
        L5:
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r1.<init>(r0)
            throw r1
        Ld:
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r1.<init>(r0)
            throw r1
    }
}
