package D0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m<E> extends D0.a<E> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2488c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.Object[] f2489d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2490e;

    public m(java.lang.Object[] r3, int r4, int r5, int r6) {
            r2 = this;
            r2.<init>(r4, r5)
            r2.f2488c = r6
            java.lang.Object[] r6 = new java.lang.Object[r6]
            r2.f2489d = r6
            r0 = 0
            r1 = 1
            if (r4 != r5) goto Lf
            r5 = r1
            goto L10
        Lf:
            r5 = r0
        L10:
            r2.f2490e = r5
            r6[r0] = r3
            int r4 = r4 - r5
            r2.b(r4, r1)
            return
    }

    public final E a() {
            r2 = this;
            int r0 = r2.f2459a
            r0 = r0 & 31
            java.lang.Object[] r1 = r2.f2489d
            int r2 = r2.f2488c
            int r2 = r2 + (-1)
            r2 = r1[r2]
            java.lang.String r1 = "null cannot be cast to non-null type kotlin.Array<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.TrieIterator>"
            kotlin.jvm.internal.l.e(r2, r1)
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            r2 = r2[r0]
            return r2
    }

    public final void b(int r5, int r6) {
            r4 = this;
            int r0 = r4.f2488c
            int r0 = r0 - r6
            int r0 = r0 * 5
        L5:
            int r1 = r4.f2488c
            if (r6 >= r1) goto L23
            java.lang.Object[] r1 = r4.f2489d
            int r2 = r6 + (-1)
            r2 = r1[r2]
            java.lang.String r3 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            kotlin.jvm.internal.l.e(r2, r3)
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            int r3 = D0.n.h(r5, r0)
            r2 = r2[r3]
            r1[r6] = r2
            int r0 = r0 + (-5)
            int r6 = r6 + 1
            goto L5
        L23:
            return
    }

    public final void c(int r3) {
            r2 = this;
            r0 = 0
        L1:
            int r1 = r2.f2459a
            int r1 = D0.n.h(r1, r0)
            if (r1 != r3) goto Lc
            int r0 = r0 + 5
            goto L1
        Lc:
            if (r0 <= 0) goto L1c
            int r3 = r2.f2488c
            int r3 = r3 + (-1)
            int r0 = r0 / 5
            int r3 = r3 - r0
            int r0 = r2.f2459a
            int r3 = r3 + 1
            r2.b(r0, r3)
        L1c:
            return
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final E next() {
            r4 = this;
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L1c
            java.lang.Object r0 = r4.a()
            int r1 = r4.f2459a
            r2 = 1
            int r1 = r1 + r2
            r4.f2459a = r1
            int r3 = r4.f2460b
            if (r1 != r3) goto L17
            r4.f2490e = r2
            return r0
        L17:
            r1 = 0
            r4.c(r1)
            return r0
        L1c:
            java.util.NoSuchElementException r4 = new java.util.NoSuchElementException
            r4.<init>()
            throw r4
    }

    @Override // java.util.ListIterator
    public final E previous() {
            r1 = this;
            boolean r0 = r1.hasPrevious()
            if (r0 == 0) goto L22
            int r0 = r1.f2459a
            int r0 = r0 + (-1)
            r1.f2459a = r0
            boolean r0 = r1.f2490e
            if (r0 == 0) goto L18
            r0 = 0
            r1.f2490e = r0
            java.lang.Object r1 = r1.a()
            return r1
        L18:
            r0 = 31
            r1.c(r0)
            java.lang.Object r1 = r1.a()
            return r1
        L22:
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
            r1.<init>()
            throw r1
    }
}
