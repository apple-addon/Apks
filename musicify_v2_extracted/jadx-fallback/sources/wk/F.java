package wk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F extends wk.C6719i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient byte[][] f82390e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient int[] f82391f;

    public F(byte[][] r2, int[] r3) {
            r1 = this;
            wk.i r0 = wk.C6719i.f82416d
            byte[] r0 = r0.f82417a
            r1.<init>(r0)
            r1.f82390e = r2
            r1.f82391f = r3
            return
    }

    private final java.lang.Object writeReplace() {
            r0 = this;
            wk.i r0 = r0.D()
            return r0
    }

    @Override // wk.C6719i
    public final void B(wk.C6716f r10, int r11) {
            r9 = this;
            java.lang.String r0 = "buffer"
            kotlin.jvm.internal.l.g(r10, r0)
            r0 = 0
            int r1 = Fd.d.n(r9, r0)
            r2 = r0
        Lb:
            if (r2 >= r11) goto L4a
            int[] r3 = r9.f82391f
            if (r1 != 0) goto L13
            r4 = r0
            goto L17
        L13:
            int r4 = r1 + (-1)
            r4 = r3[r4]
        L17:
            r5 = r3[r1]
            int r5 = r5 - r4
            byte[][] r6 = r9.f82390e
            int r7 = r6.length
            int r7 = r7 + r1
            r3 = r3[r7]
            int r5 = r5 + r4
            int r5 = java.lang.Math.min(r11, r5)
            int r5 = r5 - r2
            int r4 = r2 - r4
            int r4 = r4 + r3
            r3 = r6[r1]
            wk.D r6 = new wk.D
            int r7 = r4 + r5
            r8 = 1
            r6.<init>(r3, r4, r7, r8)
            wk.D r3 = r10.f82413a
            if (r3 != 0) goto L3e
            r6.f82386g = r6
            r6.f82385f = r6
            r10.f82413a = r6
            goto L46
        L3e:
            wk.D r3 = r3.f82386g
            kotlin.jvm.internal.l.d(r3)
            r3.b(r6)
        L46:
            int r2 = r2 + r5
            int r1 = r1 + 1
            goto Lb
        L4a:
            long r0 = r10.f82414b
            long r2 = (long) r11
            long r0 = r0 + r2
            r10.f82414b = r0
            return
    }

    public final byte[] C() {
            r10 = this;
            int r0 = r10.n()
            byte[] r0 = new byte[r0]
            byte[][] r1 = r10.f82390e
            int r2 = r1.length
            r3 = 0
            r4 = r3
            r5 = r4
        Lc:
            if (r3 >= r2) goto L24
            int r6 = r2 + r3
            int[] r7 = r10.f82391f
            r6 = r7[r6]
            r7 = r7[r3]
            r8 = r1[r3]
            int r4 = r7 - r4
            int r9 = r6 + r4
            p242la.C5335f0.h(r5, r8, r6, r0, r9)
            int r5 = r5 + r4
            int r3 = r3 + 1
            r4 = r7
            goto Lc
        L24:
            return r0
    }

    public final wk.C6719i D() {
            r1 = this;
            wk.i r0 = new wk.i
            byte[] r1 = r1.C()
            r0.<init>(r1)
            return r0
    }

    @Override // wk.C6719i
    public final java.lang.String a() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // wk.C6719i
    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            if (r4 != r3) goto L3
            goto L1e
        L3:
            boolean r0 = r4 instanceof wk.C6719i
            r1 = 0
            if (r0 == 0) goto L20
            wk.i r4 = (wk.C6719i) r4
            int r0 = r4.n()
            int r2 = r3.n()
            if (r0 != r2) goto L20
            int r0 = r3.n()
            boolean r3 = r3.w(r1, r4, r0)
            if (r3 == 0) goto L20
        L1e:
            r3 = 1
            return r3
        L20:
            return r1
    }

    @Override // wk.C6719i
    public final wk.C6719i g(java.lang.String r8) {
            r7 = this;
            java.security.MessageDigest r8 = java.security.MessageDigest.getInstance(r8)
            byte[][] r0 = r7.f82390e
            int r1 = r0.length
            r2 = 0
            r3 = r2
        L9:
            if (r2 >= r1) goto L1e
            int r4 = r1 + r2
            int[] r5 = r7.f82391f
            r4 = r5[r4]
            r5 = r5[r2]
            r6 = r0[r2]
            int r3 = r5 - r3
            r8.update(r6, r4, r3)
            int r2 = r2 + 1
            r3 = r5
            goto L9
        L1e:
            byte[] r7 = r8.digest()
            wk.i r8 = new wk.i
            kotlin.jvm.internal.l.d(r7)
            r8.<init>(r7)
            return r8
    }

    @Override // wk.C6719i
    public final int hashCode() {
            r9 = this;
            int r0 = r9.f82418b
            if (r0 == 0) goto L5
            return r0
        L5:
            byte[][] r0 = r9.f82390e
            int r1 = r0.length
            r2 = 0
            r3 = 1
            r4 = r3
            r3 = r2
        Lc:
            if (r2 >= r1) goto L29
            int r5 = r1 + r2
            int[] r6 = r9.f82391f
            r5 = r6[r5]
            r6 = r6[r2]
            r7 = r0[r2]
            int r3 = r6 - r3
            int r3 = r3 + r5
        L1b:
            if (r5 >= r3) goto L25
            int r4 = r4 * 31
            r8 = r7[r5]
            int r4 = r4 + r8
            int r5 = r5 + 1
            goto L1b
        L25:
            int r2 = r2 + 1
            r3 = r6
            goto Lc
        L29:
            r9.f82418b = r4
            return r4
    }

    @Override // wk.C6719i
    public final int n() {
            r1 = this;
            byte[][] r0 = r1.f82390e
            int r0 = r0.length
            int r0 = r0 + (-1)
            int[] r1 = r1.f82391f
            r1 = r1[r0]
            return r1
    }

    @Override // wk.C6719i
    public final java.lang.String o() {
            r0 = this;
            wk.i r0 = r0.D()
            java.lang.String r0 = r0.o()
            return r0
    }

    @Override // wk.C6719i
    public final int p(int r2, byte[] r3) {
            r1 = this;
            java.lang.String r0 = "other"
            kotlin.jvm.internal.l.g(r3, r0)
            wk.i r1 = r1.D()
            int r1 = r1.p(r2, r3)
            return r1
    }

    @Override // wk.C6719i
    public final byte[] r() {
            r0 = this;
            byte[] r0 = r0.C()
            return r0
    }

    @Override // wk.C6719i
    public final byte s(int r10) {
            r9 = this;
            byte[][] r0 = r9.f82390e
            int r1 = r0.length
            int r1 = r1 + (-1)
            int[] r2 = r9.f82391f
            r1 = r2[r1]
            long r3 = (long) r1
            long r5 = (long) r10
            r7 = 1
            E0.x.l(r3, r5, r7)
            int r9 = Fd.d.n(r9, r10)
            if (r9 != 0) goto L18
            r1 = 0
            goto L1c
        L18:
            int r1 = r9 + (-1)
            r1 = r2[r1]
        L1c:
            int r3 = r0.length
            int r3 = r3 + r9
            r2 = r2[r3]
            r9 = r0[r9]
            int r10 = r10 - r1
            int r10 = r10 + r2
            r9 = r9[r10]
            return r9
    }

    @Override // wk.C6719i
    public final int t(byte[] r2) {
            r1 = this;
            java.lang.String r0 = "other"
            kotlin.jvm.internal.l.g(r2, r0)
            wk.i r1 = r1.D()
            int r1 = r1.t(r2)
            return r1
    }

    @Override // wk.C6719i
    public final java.lang.String toString() {
            r0 = this;
            wk.i r0 = r0.D()
            java.lang.String r0 = r0.toString()
            return r0
    }

    @Override // wk.C6719i
    public final boolean v(int r8, int r9, int r10, byte[] r11) {
            r7 = this;
            java.lang.String r0 = "other"
            kotlin.jvm.internal.l.g(r11, r0)
            r0 = 0
            if (r8 < 0) goto L49
            int r1 = r7.n()
            int r1 = r1 - r10
            if (r8 > r1) goto L49
            if (r9 < 0) goto L49
            int r1 = r11.length
            int r1 = r1 - r10
            if (r9 <= r1) goto L16
            goto L49
        L16:
            int r10 = r10 + r8
            int r1 = Fd.d.n(r7, r8)
        L1b:
            if (r8 >= r10) goto L47
            int[] r2 = r7.f82391f
            if (r1 != 0) goto L23
            r3 = r0
            goto L27
        L23:
            int r3 = r1 + (-1)
            r3 = r2[r3]
        L27:
            r4 = r2[r1]
            int r4 = r4 - r3
            byte[][] r5 = r7.f82390e
            int r6 = r5.length
            int r6 = r6 + r1
            r2 = r2[r6]
            int r4 = r4 + r3
            int r4 = java.lang.Math.min(r10, r4)
            int r4 = r4 - r8
            int r3 = r8 - r3
            int r3 = r3 + r2
            r2 = r5[r1]
            boolean r2 = E0.x.k(r3, r2, r9, r11, r4)
            if (r2 != 0) goto L42
            return r0
        L42:
            int r9 = r9 + r4
            int r8 = r8 + r4
            int r1 = r1 + 1
            goto L1b
        L47:
            r7 = 1
            return r7
        L49:
            return r0
    }

    @Override // wk.C6719i
    public final boolean w(int r9, wk.C6719i r10, int r11) {
            r8 = this;
            java.lang.String r0 = "other"
            kotlin.jvm.internal.l.g(r10, r0)
            r0 = 0
            if (r9 < 0) goto L44
            int r1 = r8.n()
            int r1 = r1 - r11
            if (r9 <= r1) goto L10
            goto L44
        L10:
            int r11 = r11 + r9
            int r1 = Fd.d.n(r8, r9)
            r2 = r0
        L16:
            if (r9 >= r11) goto L42
            int[] r3 = r8.f82391f
            if (r1 != 0) goto L1e
            r4 = r0
            goto L22
        L1e:
            int r4 = r1 + (-1)
            r4 = r3[r4]
        L22:
            r5 = r3[r1]
            int r5 = r5 - r4
            byte[][] r6 = r8.f82390e
            int r7 = r6.length
            int r7 = r7 + r1
            r3 = r3[r7]
            int r5 = r5 + r4
            int r5 = java.lang.Math.min(r11, r5)
            int r5 = r5 - r9
            int r4 = r9 - r4
            int r4 = r4 + r3
            r3 = r6[r1]
            boolean r3 = r10.v(r2, r4, r5, r3)
            if (r3 != 0) goto L3d
            goto L44
        L3d:
            int r2 = r2 + r5
            int r9 = r9 + r5
            int r1 = r1 + 1
            goto L16
        L42:
            r8 = 1
            return r8
        L44:
            return r0
    }

    @Override // wk.C6719i
    public final wk.C6719i x(int r11, int r12) {
            r10 = this;
            r0 = -1234567890(0xffffffffb669fd2e, float:-3.4867076E-6)
            if (r12 != r0) goto L9
            int r12 = r10.n()
        L9:
            if (r11 < 0) goto La2
            int r0 = r10.n()
            java.lang.String r1 = "endIndex="
            if (r12 > r0) goto L82
            int r0 = r12 - r11
            if (r0 < 0) goto L72
            if (r11 != 0) goto L20
            int r1 = r10.n()
            if (r12 != r1) goto L20
            return r10
        L20:
            if (r11 != r12) goto L25
            wk.i r10 = wk.C6719i.f82416d
            return r10
        L25:
            int r1 = Fd.d.n(r10, r11)
            int r12 = r12 + (-1)
            int r12 = Fd.d.n(r10, r12)
            int r2 = r12 + 1
            byte[][] r3 = r10.f82390e
            java.lang.Object[] r2 = p242la.C5335f0.n(r3, r1, r2)
            byte[][] r2 = (byte[][]) r2
            int r4 = r2.length
            int r4 = r4 * 2
            int[] r4 = new int[r4]
            r5 = 0
            int[] r10 = r10.f82391f
            if (r1 > r12) goto L5e
            r7 = r1
            r6 = r5
        L45:
            r8 = r10[r7]
            int r8 = r8 - r11
            int r8 = java.lang.Math.min(r8, r0)
            r4[r6] = r8
            int r8 = r6 + 1
            int r9 = r2.length
            int r6 = r6 + r9
            int r9 = r3.length
            int r9 = r9 + r7
            r9 = r10[r9]
            r4[r6] = r9
            if (r7 == r12) goto L5e
            int r7 = r7 + 1
            r6 = r8
            goto L45
        L5e:
            if (r1 != 0) goto L61
            goto L65
        L61:
            int r1 = r1 + (-1)
            r5 = r10[r1]
        L65:
            int r10 = r2.length
            r12 = r4[r10]
            int r11 = r11 - r5
            int r11 = r11 + r12
            r4[r10] = r11
            wk.F r10 = new wk.F
            r10.<init>(r2, r4)
            return r10
        L72:
            java.lang.String r10 = " < beginIndex="
            java.lang.String r10 = J3.r.d(r12, r11, r1, r10)
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.String r10 = r10.toString()
            r11.<init>(r10)
            throw r11
        L82:
            java.lang.String r11 = " > length("
            java.lang.StringBuilder r11 = J3.C1334e.c(r12, r1, r11)
            int r10 = r10.n()
            r11.append(r10)
            r10 = 41
            r11.append(r10)
            java.lang.String r10 = r11.toString()
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.String r10 = r10.toString()
            r11.<init>(r10)
            throw r11
        La2:
            java.lang.String r10 = "beginIndex="
            java.lang.String r12 = " < 0"
            java.lang.String r10 = J3.C1358q.d(r11, r10, r12)
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.String r10 = r10.toString()
            r11.<init>(r10)
            throw r11
    }

    @Override // wk.C6719i
    public final wk.C6719i z() {
            r0 = this;
            wk.i r0 = r0.D()
            wk.i r0 = r0.z()
            return r0
    }
}
