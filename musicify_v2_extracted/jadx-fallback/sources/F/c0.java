package F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c0<E> implements java.lang.Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ boolean f3595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ int[] f3596b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ java.lang.Object[] f3597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ int f3598d;

    public c0() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    public c0(int r4) {
            r3 = this;
            r3.<init>()
            r4 = 4
            r0 = r4
        L5:
            r1 = 32
            r2 = 40
            if (r0 >= r1) goto L16
            r1 = 1
            int r1 = r1 << r0
            int r1 = r1 + (-12)
            if (r2 > r1) goto L13
            r2 = r1
            goto L16
        L13:
            int r0 = r0 + 1
            goto L5
        L16:
            int r2 = r2 / r4
            int[] r4 = new int[r2]
            r3.f3596b = r4
            java.lang.Object[] r4 = new java.lang.Object[r2]
            r3.f3597c = r4
            return
    }

    public final void a(int r7, E r8) {
            r6 = this;
            int r0 = r6.f3598d
            if (r0 == 0) goto L10
            int[] r1 = r6.f3596b
            int r2 = r0 + (-1)
            r1 = r1[r2]
            if (r7 > r1) goto L10
            r6.g(r7, r8)
            return
        L10:
            boolean r1 = r6.f3595a
            if (r1 == 0) goto L1c
            int[] r1 = r6.f3596b
            int r1 = r1.length
            if (r0 < r1) goto L1c
            F.d0.a(r6)
        L1c:
            int r0 = r6.f3598d
            int[] r1 = r6.f3596b
            int r1 = r1.length
            r2 = 1
            if (r0 < r1) goto L51
            int r1 = r0 + 1
            r3 = 4
            int r1 = r1 * r3
            r4 = r3
        L29:
            r5 = 32
            if (r4 >= r5) goto L38
            int r5 = r2 << r4
            int r5 = r5 + (-12)
            if (r1 > r5) goto L35
            r1 = r5
            goto L38
        L35:
            int r4 = r4 + 1
            goto L29
        L38:
            int r1 = r1 / r3
            int[] r3 = r6.f3596b
            int[] r3 = java.util.Arrays.copyOf(r3, r1)
            java.lang.String r4 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            r6.f3596b = r3
            java.lang.Object[] r3 = r6.f3597c
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r3, r1)
            kotlin.jvm.internal.l.f(r1, r4)
            r6.f3597c = r1
        L51:
            int[] r1 = r6.f3596b
            r1[r0] = r7
            java.lang.Object[] r7 = r6.f3597c
            r7[r0] = r8
            int r0 = r0 + r2
            r6.f3598d = r0
            return
    }

    public final F.c0<E> b() {
            r2 = this;
            java.lang.Object r0 = super.clone()
            java.lang.String r1 = "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>"
            kotlin.jvm.internal.l.e(r0, r1)
            F.c0 r0 = (F.c0) r0
            int[] r1 = r2.f3596b
            java.lang.Object r1 = r1.clone()
            int[] r1 = (int[]) r1
            r0.f3596b = r1
            java.lang.Object[] r2 = r2.f3597c
            java.lang.Object r2 = r2.clone()
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            r0.f3597c = r2
            return r0
    }

    public final boolean c(int r2) {
            r1 = this;
            boolean r0 = r1.f3595a
            if (r0 == 0) goto L7
            F.d0.a(r1)
        L7:
            int[] r0 = r1.f3596b
            int r1 = r1.f3598d
            int r1 = G.a.a(r1, r2, r0)
            if (r1 < 0) goto L13
            r1 = 1
            return r1
        L13:
            r1 = 0
            return r1
    }

    public final /* bridge */ /* synthetic */ java.lang.Object clone() {
            r0 = this;
            F.c0 r0 = r0.b()
            return r0
    }

    public final E e(int r3) {
            r2 = this;
            int[] r0 = r2.f3596b
            int r1 = r2.f3598d
            int r3 = G.a.a(r1, r3, r0)
            if (r3 < 0) goto L14
            java.lang.Object[] r2 = r2.f3597c
            r2 = r2[r3]
            java.lang.Object r3 = F.d0.f3610a
            if (r2 != r3) goto L13
            goto L14
        L13:
            return r2
        L14:
            r2 = 0
            return r2
    }

    public final int f(int r2) {
            r1 = this;
            boolean r0 = r1.f3595a
            if (r0 == 0) goto L7
            F.d0.a(r1)
        L7:
            int[] r1 = r1.f3596b
            r1 = r1[r2]
            return r1
    }

    public final void g(int r7, E r8) {
            r6 = this;
            int[] r0 = r6.f3596b
            int r1 = r6.f3598d
            int r0 = G.a.a(r1, r7, r0)
            if (r0 < 0) goto Lf
            java.lang.Object[] r6 = r6.f3597c
            r6[r0] = r8
            return
        Lf:
            int r0 = ~r0
            int r1 = r6.f3598d
            if (r0 >= r1) goto L23
            java.lang.Object[] r2 = r6.f3597c
            r3 = r2[r0]
            java.lang.Object r4 = F.d0.f3610a
            if (r3 != r4) goto L23
            int[] r6 = r6.f3596b
            r6[r0] = r7
            r2[r0] = r8
            return
        L23:
            boolean r2 = r6.f3595a
            if (r2 == 0) goto L38
            int[] r2 = r6.f3596b
            int r2 = r2.length
            if (r1 < r2) goto L38
            F.d0.a(r6)
            int[] r0 = r6.f3596b
            int r1 = r6.f3598d
            int r0 = G.a.a(r1, r7, r0)
            int r0 = ~r0
        L38:
            int r1 = r6.f3598d
            int[] r2 = r6.f3596b
            int r2 = r2.length
            r3 = 1
            if (r1 < r2) goto L6c
            int r1 = r1 + r3
            r2 = 4
            int r1 = r1 * r2
            r4 = r2
        L44:
            r5 = 32
            if (r4 >= r5) goto L53
            int r5 = r3 << r4
            int r5 = r5 + (-12)
            if (r1 > r5) goto L50
            r1 = r5
            goto L53
        L50:
            int r4 = r4 + 1
            goto L44
        L53:
            int r1 = r1 / r2
            int[] r2 = r6.f3596b
            int[] r2 = java.util.Arrays.copyOf(r2, r1)
            java.lang.String r4 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r2, r4)
            r6.f3596b = r2
            java.lang.Object[] r2 = r6.f3597c
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r2, r1)
            kotlin.jvm.internal.l.f(r1, r4)
            r6.f3597c = r1
        L6c:
            int r1 = r6.f3598d
            int r2 = r1 - r0
            if (r2 == 0) goto L80
            int[] r2 = r6.f3596b
            int r4 = r0 + 1
            p242la.C5335f0.f(r4, r0, r1, r2, r2)
            java.lang.Object[] r1 = r6.f3597c
            int r2 = r6.f3598d
            p242la.C5335f0.g(r4, r0, r2, r1, r1)
        L80:
            int[] r1 = r6.f3596b
            r1[r0] = r7
            java.lang.Object[] r7 = r6.f3597c
            r7[r0] = r8
            int r7 = r6.f3598d
            int r7 = r7 + r3
            r6.f3598d = r7
            return
    }

    public final int h() {
            r1 = this;
            boolean r0 = r1.f3595a
            if (r0 == 0) goto L7
            F.d0.a(r1)
        L7:
            int r1 = r1.f3598d
            return r1
    }

    public final E i(int r2) {
            r1 = this;
            boolean r0 = r1.f3595a
            if (r0 == 0) goto L7
            F.d0.a(r1)
        L7:
            java.lang.Object[] r1 = r1.f3597c
            int r0 = r1.length
            if (r2 >= r0) goto Lf
            r1 = r1[r2]
            return r1
        Lf:
            java.lang.ArrayIndexOutOfBoundsException r1 = new java.lang.ArrayIndexOutOfBoundsException
            r1.<init>()
            throw r1
    }

    public final java.lang.String toString() {
            r4 = this;
            int r0 = r4.h()
            if (r0 > 0) goto L9
            java.lang.String r4 = "{}"
            return r4
        L9:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r1 = r4.f3598d
            int r1 = r1 * 28
            r0.<init>(r1)
            r1 = 123(0x7b, float:1.72E-43)
            r0.append(r1)
            int r1 = r4.f3598d
            r2 = 0
        L1a:
            if (r2 >= r1) goto L41
            if (r2 <= 0) goto L23
            java.lang.String r3 = ", "
            r0.append(r3)
        L23:
            int r3 = r4.f(r2)
            r0.append(r3)
            r3 = 61
            r0.append(r3)
            java.lang.Object r3 = r4.i(r2)
            if (r3 == r4) goto L39
            r0.append(r3)
            goto L3e
        L39:
            java.lang.String r3 = "(this Map)"
            r0.append(r3)
        L3e:
            int r2 = r2 + 1
            goto L1a
        L41:
            r4 = 125(0x7d, float:1.75E-43)
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.l.f(r4, r0)
            return r4
    }
}
