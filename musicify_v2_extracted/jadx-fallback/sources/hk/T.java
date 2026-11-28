package hk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class T extends hk.AbstractC5019a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Hi.K f59302e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final char[] f59303f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f59304g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final hk.C5024f f59305h;

    public T(Hi.K r1, char[] r2) {
            r0 = this;
            r0.<init>()
            r0.f59302e = r1
            r0.f59303f = r2
            r1 = 128(0x80, float:1.8E-43)
            r0.f59304g = r1
            hk.f r1 = new hk.f
            r1.<init>(r2)
            r0.f59305h = r1
            r1 = 0
            r0.E(r1)
            return
    }

    @Override // hk.AbstractC5019a
    public final java.lang.String A(int r2, int r3) {
            r1 = this;
            hk.f r1 = r1.f59305h
            int r0 = r1.f59349b
            int r3 = java.lang.Math.min(r3, r0)
            char[] r1 = r1.f59348a
            java.lang.String r1 = Gj.w.u(r1, r2, r3)
            return r1
    }

    public final void E(int r7) {
            r6 = this;
            hk.f r0 = r6.f59305h
            char[] r1 = r0.f59348a
            r2 = 0
            if (r7 == 0) goto Le
            int r3 = r6.f59330a
            int r4 = r3 + r7
            p242la.C5335f0.i(r1, r1, r2, r3, r4)
        Le:
            int r3 = r0.f59349b
        L10:
            if (r7 == r3) goto L2f
            int r4 = r3 - r7
            Hi.K r5 = r6.f59302e
            java.lang.Object r5 = r5.f6400b
            hk.n r5 = (hk.C5032n) r5
            int r4 = r5.a(r1, r7, r4)
            r5 = -1
            if (r4 != r5) goto L2d
            char[] r1 = r0.f59348a
            int r1 = r1.length
            int r7 = java.lang.Math.min(r1, r7)
            r0.f59349b = r7
            r6.f59304g = r5
            goto L2f
        L2d:
            int r7 = r7 + r4
            goto L10
        L2f:
            r6.f59330a = r2
            return
    }

    public final void F() {
            r3 = this;
            hk.l r0 = hk.C5030l.f59357c
            r0.getClass()
            java.lang.String r1 = "array"
            char[] r3 = r3.f59303f
            kotlin.jvm.internal.l.g(r3, r1)
            int r1 = r3.length
            r2 = 16384(0x4000, float:2.2959E-41)
            if (r1 != r2) goto L15
            r0.a(r3)
            return
        L15:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Inconsistent internal invariant: unexpected array size "
            r0.<init>(r1)
            int r3 = r3.length
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
    }

    @Override // hk.AbstractC5019a
    public final void b(int r2, int r3) {
            r1 = this;
            hk.f r0 = r1.f59305h
            char[] r0 = r0.f59348a
            int r3 = r3 - r2
            java.lang.StringBuilder r1 = r1.f59333d
            r1.append(r0, r2, r3)
            return
    }

    @Override // hk.AbstractC5019a
    public boolean c() {
            r3 = this;
            r3.o()
            int r0 = r3.f59330a
        L5:
            int r0 = r3.y(r0)
            r1 = -1
            if (r0 == r1) goto L2d
            hk.f r1 = r3.f59305h
            char[] r1 = r1.f59348a
            char r1 = r1[r0]
            r2 = 32
            if (r1 == r2) goto L2a
            r2 = 10
            if (r1 == r2) goto L2a
            r2 = 13
            if (r1 == r2) goto L2a
            r2 = 9
            if (r1 != r2) goto L23
            goto L2a
        L23:
            r3.f59330a = r0
            boolean r3 = hk.AbstractC5019a.u(r1)
            return r3
        L2a:
            int r0 = r0 + 1
            goto L5
        L2d:
            r3.f59330a = r0
            r3 = 0
            return r3
    }

    @Override // hk.AbstractC5019a
    public final java.lang.String e() {
            r8 = this;
            r0 = 34
            r8.h(r0)
            int r1 = r8.f59330a
            hk.f r2 = r8.f59305h
            int r3 = r2.f59349b
            r4 = r1
        Lc:
            char[] r5 = r2.f59348a
            r6 = -1
            if (r4 >= r3) goto L19
            char r7 = r5[r4]
            if (r7 != r0) goto L16
            goto L1a
        L16:
            int r4 = r4 + 1
            goto Lc
        L19:
            r4 = r6
        L1a:
            if (r4 != r6) goto L4d
            int r0 = r8.y(r1)
            if (r0 != r6) goto L46
            int r0 = r8.f59330a
            int r1 = r0 + (-1)
            int r3 = r2.f59349b
            if (r0 == r3) goto L36
            if (r1 >= 0) goto L2d
            goto L36
        L2d:
            char[] r0 = r2.f59348a
            char r0 = r0[r1]
            java.lang.String r0 = java.lang.String.valueOf(r0)
            goto L38
        L36:
            java.lang.String r0 = "EOF"
        L38:
            java.lang.String r2 = "Expected quotation mark '\"', but had '"
            java.lang.String r3 = "' instead"
            java.lang.String r0 = F9.j.c(r2, r0, r3)
            r2 = 4
            r3 = 0
            hk.AbstractC5019a.r(r8, r0, r1, r3, r2)
            throw r3
        L46:
            int r1 = r8.f59330a
            java.lang.String r8 = r8.k(r1, r0, r2)
            return r8
        L4d:
            r0 = r1
        L4e:
            if (r0 >= r4) goto L60
            char r3 = r5[r0]
            r6 = 92
            if (r3 != r6) goto L5d
            int r1 = r8.f59330a
            java.lang.String r8 = r8.k(r1, r0, r2)
            return r8
        L5d:
            int r0 = r0 + 1
            goto L4e
        L60:
            int r0 = r4 + 1
            r8.f59330a = r0
            int r8 = r2.f59349b
            int r8 = java.lang.Math.min(r4, r8)
            java.lang.String r8 = Gj.w.u(r5, r1, r8)
            return r8
    }

    @Override // hk.AbstractC5019a
    public byte f() {
            r3 = this;
            r3.o()
            int r0 = r3.f59330a
        L5:
            int r0 = r3.y(r0)
            r1 = -1
            if (r0 == r1) goto L20
            int r1 = r0 + 1
            hk.f r2 = r3.f59305h
            char[] r2 = r2.f59348a
            char r0 = r2[r0]
            byte r0 = Re.C1906e.c(r0)
            r2 = 3
            if (r0 == r2) goto L1e
            r3.f59330a = r1
            return r0
        L1e:
            r0 = r1
            goto L5
        L20:
            r3.f59330a = r0
            r3 = 10
            return r3
    }

    @Override // hk.AbstractC5019a
    public void h(char r5) {
            r4 = this;
            r4.o()
            int r0 = r4.f59330a
        L5:
            int r0 = r4.y(r0)
            r1 = -1
            r2 = 0
            if (r0 == r1) goto L31
            int r1 = r0 + 1
            hk.f r3 = r4.f59305h
            char[] r3 = r3.f59348a
            char r0 = r3[r0]
            r3 = 32
            if (r0 == r3) goto L2f
            r3 = 10
            if (r0 == r3) goto L2f
            r3 = 13
            if (r0 == r3) goto L2f
            r3 = 9
            if (r0 != r3) goto L26
            goto L2f
        L26:
            r4.f59330a = r1
            if (r0 != r5) goto L2b
            return
        L2b:
            r4.D(r5)
            throw r2
        L2f:
            r0 = r1
            goto L5
        L31:
            r4.f59330a = r0
            r4.D(r5)
            throw r2
    }

    @Override // hk.AbstractC5019a
    public final void o() {
            r2 = this;
            int r0 = r2.f59330a
            hk.f r1 = r2.f59305h
            int r1 = r1.f59349b
            int r1 = r1 - r0
            int r0 = r2.f59304g
            if (r1 <= r0) goto Lc
            return
        Lc:
            r2.E(r1)
            return
    }

    @Override // hk.AbstractC5019a
    public final java.lang.CharSequence t() {
            r0 = this;
            hk.f r0 = r0.f59305h
            return r0
    }

    @Override // hk.AbstractC5019a
    public final java.lang.String v(java.lang.String r1, boolean r2) {
            r0 = this;
            java.lang.String r0 = "keyToMatch"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = 0
            return r0
    }

    @Override // hk.AbstractC5019a
    public final int y(int r3) {
            r2 = this;
            hk.f r0 = r2.f59305h
            int r1 = r0.f59349b
            if (r3 >= r1) goto L7
            return r3
        L7:
            r2.f59330a = r3
            r2.o()
            int r2 = r2.f59330a
            if (r2 != 0) goto L19
            int r2 = r0.length()
            if (r2 != 0) goto L17
            goto L19
        L17:
            r2 = 0
            return r2
        L19:
            r2 = -1
            return r2
    }

    @Override // hk.AbstractC5019a
    public int z() {
            r3 = this;
            int r0 = r3.f59330a
        L2:
            int r0 = r3.y(r0)
            r1 = -1
            if (r0 == r1) goto L22
            hk.f r1 = r3.f59305h
            char[] r1 = r1.f59348a
            char r1 = r1[r0]
            r2 = 32
            if (r1 == r2) goto L1f
            r2 = 10
            if (r1 == r2) goto L1f
            r2 = 13
            if (r1 == r2) goto L1f
            r2 = 9
            if (r1 != r2) goto L22
        L1f:
            int r0 = r0 + 1
            goto L2
        L22:
            r3.f59330a = r0
            return r0
    }
}
