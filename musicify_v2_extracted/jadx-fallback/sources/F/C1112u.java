package F;

/* JADX INFO: renamed from: F.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C1112u<E> implements java.lang.Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ boolean f3674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ long[] f3675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ java.lang.Object[] f3676c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ int f3677d;

    public C1112u() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    public C1112u(int r3) {
            r2 = this;
            r2.<init>()
            if (r3 != 0) goto Le
            long[] r3 = G.a.f4526b
            r2.f3675b = r3
            java.lang.Object[] r3 = G.a.f4527c
            r2.f3676c = r3
            return
        Le:
            int r3 = r3 * 8
            r0 = 4
        L11:
            r1 = 32
            if (r0 >= r1) goto L20
            r1 = 1
            int r1 = r1 << r0
            int r1 = r1 + (-12)
            if (r3 > r1) goto L1d
            r3 = r1
            goto L20
        L1d:
            int r0 = r0 + 1
            goto L11
        L20:
            int r3 = r3 / 8
            long[] r0 = new long[r3]
            r2.f3675b = r0
            java.lang.Object[] r3 = new java.lang.Object[r3]
            r2.f3676c = r3
            return
    }

    public /* synthetic */ C1112u(java.lang.Object r1) {
            r0 = this;
            r1 = 10
            r0.<init>(r1)
            return
    }

    public final void a() {
            r5 = this;
            int r0 = r5.f3677d
            java.lang.Object[] r1 = r5.f3676c
            r2 = 0
            r3 = r2
        L6:
            if (r3 >= r0) goto Le
            r4 = 0
            r1[r3] = r4
            int r3 = r3 + 1
            goto L6
        Le:
            r5.f3677d = r2
            r5.f3674a = r2
            return
    }

    public final E b(long r3) {
            r2 = this;
            long[] r0 = r2.f3675b
            int r1 = r2.f3677d
            int r3 = G.a.b(r0, r1, r3)
            if (r3 < 0) goto L14
            java.lang.Object[] r2 = r2.f3676c
            r2 = r2[r3]
            java.lang.Object r3 = F.C1113v.f3678a
            if (r2 != r3) goto L13
            goto L14
        L13:
            return r2
        L14:
            r2 = 0
            return r2
    }

    public final int c(long r10) {
            r9 = this;
            boolean r0 = r9.f3674a
            if (r0 == 0) goto L29
            int r0 = r9.f3677d
            long[] r1 = r9.f3675b
            java.lang.Object[] r2 = r9.f3676c
            r3 = 0
            r4 = r3
            r5 = r4
        Ld:
            if (r4 >= r0) goto L25
            r6 = r2[r4]
            java.lang.Object r7 = F.C1113v.f3678a
            if (r6 == r7) goto L22
            if (r4 == r5) goto L20
            r7 = r1[r4]
            r1[r5] = r7
            r2[r5] = r6
            r6 = 0
            r2[r4] = r6
        L20:
            int r5 = r5 + 1
        L22:
            int r4 = r4 + 1
            goto Ld
        L25:
            r9.f3674a = r3
            r9.f3677d = r5
        L29:
            long[] r0 = r9.f3675b
            int r9 = r9.f3677d
            int r9 = G.a.b(r0, r9, r10)
            return r9
    }

    public final java.lang.Object clone() {
            r2 = this;
            java.lang.Object r0 = super.clone()
            java.lang.String r1 = "null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>"
            kotlin.jvm.internal.l.e(r0, r1)
            F.u r0 = (F.C1112u) r0
            long[] r1 = r2.f3675b
            java.lang.Object r1 = r1.clone()
            long[] r1 = (long[]) r1
            r0.f3675b = r1
            java.lang.Object[] r2 = r2.f3676c
            java.lang.Object r2 = r2.clone()
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            r0.f3676c = r2
            return r0
    }

    public final boolean f() {
            r0 = this;
            int r0 = r0.k()
            if (r0 != 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    public final long h(int r11) {
            r10 = this;
            r0 = 0
            if (r11 < 0) goto L9
            int r1 = r10.f3677d
            if (r11 >= r1) goto L9
            r1 = 1
            goto La
        L9:
            r1 = r0
        La:
            r2 = 0
            if (r1 == 0) goto L39
            boolean r1 = r10.f3674a
            if (r1 == 0) goto L34
            int r1 = r10.f3677d
            long[] r3 = r10.f3675b
            java.lang.Object[] r4 = r10.f3676c
            r5 = r0
            r6 = r5
        L19:
            if (r5 >= r1) goto L30
            r7 = r4[r5]
            java.lang.Object r8 = F.C1113v.f3678a
            if (r7 == r8) goto L2d
            if (r5 == r6) goto L2b
            r8 = r3[r5]
            r3[r6] = r8
            r4[r6] = r7
            r4[r5] = r2
        L2b:
            int r6 = r6 + 1
        L2d:
            int r5 = r5 + 1
            goto L19
        L30:
            r10.f3674a = r0
            r10.f3677d = r6
        L34:
            long[] r10 = r10.f3675b
            r10 = r10[r11]
            return r10
        L39:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r0 = "Expected index to be within 0..size()-1, but was "
            r10.<init>(r0)
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            E.a.l(r10)
            throw r2
    }

    public final void i(long r11, E r13) {
            r10 = this;
            long[] r0 = r10.f3675b
            int r1 = r10.f3677d
            int r0 = G.a.b(r0, r1, r11)
            if (r0 < 0) goto Lf
            java.lang.Object[] r10 = r10.f3676c
            r10[r0] = r13
            return
        Lf:
            int r0 = ~r0
            int r1 = r10.f3677d
            java.lang.Object r2 = F.C1113v.f3678a
            if (r0 >= r1) goto L23
            java.lang.Object[] r3 = r10.f3676c
            r4 = r3[r0]
            if (r4 != r2) goto L23
            long[] r10 = r10.f3675b
            r10[r0] = r11
            r3[r0] = r13
            return
        L23:
            boolean r3 = r10.f3674a
            if (r3 == 0) goto L52
            long[] r3 = r10.f3675b
            int r4 = r3.length
            if (r1 < r4) goto L52
            java.lang.Object[] r0 = r10.f3676c
            r4 = 0
            r5 = r4
            r6 = r5
        L31:
            if (r5 >= r1) goto L47
            r7 = r0[r5]
            if (r7 == r2) goto L44
            if (r5 == r6) goto L42
            r8 = r3[r5]
            r3[r6] = r8
            r0[r6] = r7
            r7 = 0
            r0[r5] = r7
        L42:
            int r6 = r6 + 1
        L44:
            int r5 = r5 + 1
            goto L31
        L47:
            r10.f3674a = r4
            r10.f3677d = r6
            long[] r0 = r10.f3675b
            int r0 = G.a.b(r0, r6, r11)
            int r0 = ~r0
        L52:
            int r1 = r10.f3677d
            long[] r2 = r10.f3675b
            int r2 = r2.length
            r3 = 1
            if (r1 < r2) goto L87
            int r1 = r1 + r3
            int r1 = r1 * 8
            r2 = 4
        L5e:
            r4 = 32
            if (r2 >= r4) goto L6d
            int r4 = r3 << r2
            int r4 = r4 + (-12)
            if (r1 > r4) goto L6a
            r1 = r4
            goto L6d
        L6a:
            int r2 = r2 + 1
            goto L5e
        L6d:
            int r1 = r1 / 8
            long[] r2 = r10.f3675b
            long[] r2 = java.util.Arrays.copyOf(r2, r1)
            java.lang.String r4 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r2, r4)
            r10.f3675b = r2
            java.lang.Object[] r2 = r10.f3676c
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r2, r1)
            kotlin.jvm.internal.l.f(r1, r4)
            r10.f3676c = r1
        L87:
            int r1 = r10.f3677d
            int r2 = r1 - r0
            if (r2 == 0) goto L9b
            long[] r2 = r10.f3675b
            int r4 = r0 + 1
            p242la.C5335f0.j(r2, r2, r4, r0, r1)
            java.lang.Object[] r1 = r10.f3676c
            int r2 = r10.f3677d
            p242la.C5335f0.g(r4, r0, r2, r1, r1)
        L9b:
            long[] r1 = r10.f3675b
            r1[r0] = r11
            java.lang.Object[] r11 = r10.f3676c
            r11[r0] = r13
            int r11 = r10.f3677d
            int r11 = r11 + r3
            r10.f3677d = r11
            return
    }

    public final void j(long r3) {
            r2 = this;
            long[] r0 = r2.f3675b
            int r1 = r2.f3677d
            int r3 = G.a.b(r0, r1, r3)
            if (r3 < 0) goto L17
            java.lang.Object[] r4 = r2.f3676c
            r0 = r4[r3]
            java.lang.Object r1 = F.C1113v.f3678a
            if (r0 == r1) goto L17
            r4[r3] = r1
            r3 = 1
            r2.f3674a = r3
        L17:
            return
    }

    public final int k() {
            r9 = this;
            boolean r0 = r9.f3674a
            if (r0 == 0) goto L29
            int r0 = r9.f3677d
            long[] r1 = r9.f3675b
            java.lang.Object[] r2 = r9.f3676c
            r3 = 0
            r4 = r3
            r5 = r4
        Ld:
            if (r4 >= r0) goto L25
            r6 = r2[r4]
            java.lang.Object r7 = F.C1113v.f3678a
            if (r6 == r7) goto L22
            if (r4 == r5) goto L20
            r7 = r1[r4]
            r1[r5] = r7
            r2[r5] = r6
            r6 = 0
            r2[r4] = r6
        L20:
            int r5 = r5 + 1
        L22:
            int r4 = r4 + 1
            goto Ld
        L25:
            r9.f3674a = r3
            r9.f3677d = r5
        L29:
            int r9 = r9.f3677d
            return r9
    }

    public final E l(int r11) {
            r10 = this;
            r0 = 0
            if (r11 < 0) goto L9
            int r1 = r10.f3677d
            if (r11 >= r1) goto L9
            r1 = 1
            goto La
        L9:
            r1 = r0
        La:
            r2 = 0
            if (r1 == 0) goto L39
            boolean r1 = r10.f3674a
            if (r1 == 0) goto L34
            int r1 = r10.f3677d
            long[] r3 = r10.f3675b
            java.lang.Object[] r4 = r10.f3676c
            r5 = r0
            r6 = r5
        L19:
            if (r5 >= r1) goto L30
            r7 = r4[r5]
            java.lang.Object r8 = F.C1113v.f3678a
            if (r7 == r8) goto L2d
            if (r5 == r6) goto L2b
            r8 = r3[r5]
            r3[r6] = r8
            r4[r6] = r7
            r4[r5] = r2
        L2b:
            int r6 = r6 + 1
        L2d:
            int r5 = r5 + 1
            goto L19
        L30:
            r10.f3674a = r0
            r10.f3677d = r6
        L34:
            java.lang.Object[] r10 = r10.f3676c
            r10 = r10[r11]
            return r10
        L39:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r0 = "Expected index to be within 0..size()-1, but was "
            r10.<init>(r0)
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            E.a.l(r10)
            throw r2
    }

    public final java.lang.String toString() {
            r5 = this;
            int r0 = r5.k()
            if (r0 > 0) goto L9
            java.lang.String r5 = "{}"
            return r5
        L9:
            int r0 = r5.f3677d
            int r0 = r0 * 28
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r0)
            r0 = 123(0x7b, float:1.72E-43)
            r1.append(r0)
            int r0 = r5.f3677d
            r2 = 0
        L1a:
            if (r2 >= r0) goto L41
            if (r2 <= 0) goto L23
            java.lang.String r3 = ", "
            r1.append(r3)
        L23:
            long r3 = r5.h(r2)
            r1.append(r3)
            r3 = 61
            r1.append(r3)
            java.lang.Object r3 = r5.l(r2)
            if (r3 == r1) goto L39
            r1.append(r3)
            goto L3e
        L39:
            java.lang.String r3 = "(this Map)"
            r1.append(r3)
        L3e:
            int r2 = r2 + 1
            goto L1a
        L41:
            r5 = 125(0x7d, float:1.75E-43)
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.l.f(r5, r0)
            return r5
    }
}
