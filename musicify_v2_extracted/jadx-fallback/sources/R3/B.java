package R3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B extends R3.AbstractC1857g<java.lang.Integer> {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final p509z3.C7059w f16491s = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final R3.InterfaceC1871v[] f16492k;
    public final java.util.ArrayList l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final p509z3.M[] f16493m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final java.util.ArrayList<R3.InterfaceC1871v> f16494n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final com.apple.android.music.library3.W f16495o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f16496p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long[][] f16497q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public R3.B.a f16498r;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends java.io.IOException {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final R3.InterfaceC1871v.b f16499a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final R3.InterfaceC1870u f16500b;

        public b(R3.InterfaceC1871v.b r1, R3.InterfaceC1870u r2) {
                r0 = this;
                r0.<init>()
                r0.f16499a = r1
                r0.f16500b = r2
                return
        }
    }

    static {
            z3.w$c$a r0 = new z3.w$c$a
            r0.<init>()
            Uf.m0 r1 = Uf.m0.f22823g
            Uf.E$b r1 = Uf.E.f22670b
            Uf.l0 r1 = Uf.l0.f22820e
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            Uf.l0 r1 = Uf.l0.f22820e
            z3.w$f$a r1 = new z3.w$f$a
            r1.<init>()
            z3.w$h r8 = p509z3.C7059w.h.f87090d
            z3.w r2 = new z3.w
            z3.w$d r4 = new z3.w$d
            r4.<init>(r0)
            z3.w$f r6 = new z3.w$f
            r6.<init>(r1)
            z3.y r7 = p509z3.y.f87122L
            java.lang.String r3 = "MergingMediaSource"
            r5 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8)
            R3.B.f16491s = r2
            return
    }

    public B(R3.InterfaceC1871v... r5) {
            r4 = this;
            com.apple.android.music.library3.W r0 = new com.apple.android.music.library3.W
            r0.<init>()
            r4.<init>()
            r4.f16492k = r5
            r4.f16495o = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.List r1 = java.util.Arrays.asList(r5)
            r0.<init>(r1)
            r4.f16494n = r0
            r0 = -1
            r4.f16496p = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r5.length
            r0.<init>(r1)
            r4.l = r0
            r0 = 0
            r1 = r0
        L24:
            int r2 = r5.length
            if (r1 >= r2) goto L34
            java.util.ArrayList r2 = r4.l
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r2.add(r3)
            int r1 = r1 + 1
            goto L24
        L34:
            int r5 = r5.length
            z3.M[] r5 = new p509z3.M[r5]
            r4.f16493m = r5
            long[][] r5 = new long[r0][]
            r4.f16497q = r5
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            java.lang.String r4 = "expectedKeys"
            r5 = 8
            Fi.i.d(r5, r4)
            java.lang.String r4 = "expectedValuesPerKey"
            r0 = 2
            Fi.i.d(r0, r4)
            Uf.s r4 = Uf.C2492s.b(r5)
            Uf.a0 r5 = new Uf.a0
            r5.<init>()
            Uf.b0 r0 = new Uf.b0
            r0.<init>(r4)
            r0.f22741g = r5
            return
    }

    @Override // R3.InterfaceC1871v
    public final p509z3.C7059w b() {
            r1 = this;
            R3.v[] r1 = r1.f16492k
            int r0 = r1.length
            if (r0 <= 0) goto Ld
            r0 = 0
            r1 = r1[r0]
            z3.w r1 = r1.b()
            return r1
        Ld:
            z3.w r1 = R3.B.f16491s
            return r1
    }

    @Override // R3.InterfaceC1871v
    public final boolean g(p509z3.C7059w r3) {
            r2 = this;
            R3.v[] r2 = r2.f16492k
            int r0 = r2.length
            r1 = 0
            if (r0 <= 0) goto L10
            r2 = r2[r1]
            boolean r2 = r2.g(r3)
            if (r2 == 0) goto L10
            r2 = 1
            return r2
        L10:
            return r1
    }

    @Override // R3.InterfaceC1871v
    public final R3.InterfaceC1870u h(R3.InterfaceC1871v.b r11, V3.b r12, long r13) {
            r10 = this;
            R3.v[] r0 = r10.f16492k
            int r1 = r0.length
            R3.u[] r2 = new R3.InterfaceC1870u[r1]
            z3.M[] r3 = r10.f16493m
            r4 = 0
            r5 = r3[r4]
            java.lang.Object r6 = r11.f16825a
            int r5 = r5.b(r6)
        L10:
            if (r4 >= r1) goto L41
            r6 = r3[r4]
            java.lang.Object r6 = r6.l(r5)
            R3.v$b r6 = r11.a(r6)
            r7 = r0[r4]
            long[][] r8 = r10.f16497q
            r8 = r8[r5]
            r8 = r8[r4]
            long r8 = r13 - r8
            R3.u r7 = r7.h(r6, r12, r8)
            r2[r4] = r7
            java.util.ArrayList r7 = r10.l
            java.lang.Object r7 = r7.get(r4)
            java.util.List r7 = (java.util.List) r7
            R3.B$b r8 = new R3.B$b
            r9 = r2[r4]
            r8.<init>(r6, r9)
            r7.add(r8)
            int r4 = r4 + 1
            goto L10
        L41:
            R3.A r11 = new R3.A
            long[][] r12 = r10.f16497q
            r12 = r12[r5]
            com.apple.android.music.library3.W r10 = r10.f16495o
            r11.<init>(r10, r12, r2)
            return r11
    }

    @Override // R3.InterfaceC1871v
    public final void i(p509z3.C7059w r2) {
            r1 = this;
            R3.v[] r1 = r1.f16492k
            r0 = 0
            r1 = r1[r0]
            r1.i(r2)
            return
    }

    @Override // R3.InterfaceC1871v
    public final void j(R3.InterfaceC1870u r9) {
            r8 = this;
            R3.A r9 = (R3.A) r9
            r0 = 0
            r1 = r0
        L4:
            R3.v[] r2 = r8.f16492k
            int r3 = r2.length
            if (r1 >= r3) goto L55
            java.util.ArrayList r3 = r8.l
            java.lang.Object r3 = r3.get(r1)
            java.util.List r3 = (java.util.List) r3
            boolean[] r4 = r9.f16481b
            boolean r4 = r4[r1]
            R3.u[] r5 = r9.f16480a
            if (r4 == 0) goto L20
            r4 = r5[r1]
            R3.Q r4 = (R3.Q) r4
            R3.u r4 = r4.f16687a
            goto L22
        L20:
            r4 = r5[r1]
        L22:
            r6 = r0
        L23:
            int r7 = r3.size()
            if (r6 >= r7) goto L3e
            java.lang.Object r7 = r3.get(r6)
            R3.B$b r7 = (R3.B.b) r7
            R3.u r7 = r7.f16500b
            boolean r7 = r7.equals(r4)
            if (r7 == 0) goto L3b
            r3.remove(r6)
            goto L3e
        L3b:
            int r6 = r6 + 1
            goto L23
        L3e:
            r2 = r2[r1]
            boolean[] r3 = r9.f16481b
            boolean r3 = r3[r1]
            if (r3 == 0) goto L4d
            r3 = r5[r1]
            R3.Q r3 = (R3.Q) r3
            R3.u r3 = r3.f16687a
            goto L4f
        L4d:
            r3 = r5[r1]
        L4f:
            r2.j(r3)
            int r1 = r1 + 1
            goto L4
        L55:
            return
    }

    @Override // R3.AbstractC1857g, R3.InterfaceC1871v
    public final void maybeThrowSourceInfoRefreshError() throws java.io.IOException {
            r1 = this;
            R3.B$a r0 = r1.f16498r
            if (r0 != 0) goto L8
            super.maybeThrowSourceInfoRefreshError()
            return
        L8:
            throw r0
    }

    @Override // R3.AbstractC1851a
    public final void r(F3.C r3) {
            r2 = this;
            r2.f16748j = r3
            r3 = 0
            android.os.Handler r3 = C3.d0.p(r3)
            r2.f16747i = r3
            r3 = 0
        La:
            R3.v[] r0 = r2.f16492k
            int r1 = r0.length
            if (r3 >= r1) goto L1b
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            r0 = r0[r3]
            r2.y(r1, r0)
            int r3 = r3 + 1
            goto La
        L1b:
            return
    }

    @Override // R3.AbstractC1857g, R3.AbstractC1851a
    public final void t() {
            r2 = this;
            super.t()
            z3.M[] r0 = r2.f16493m
            r1 = 0
            java.util.Arrays.fill(r0, r1)
            r0 = -1
            r2.f16496p = r0
            r2.f16498r = r1
            java.util.ArrayList<R3.v> r0 = r2.f16494n
            r0.clear()
            R3.v[] r2 = r2.f16492k
            java.util.Collections.addAll(r0, r2)
            return
    }

    @Override // R3.AbstractC1857g
    public final R3.InterfaceC1871v.b u(java.lang.Integer r4, R3.InterfaceC1871v.b r5) {
            r3 = this;
            java.lang.Integer r4 = (java.lang.Integer) r4
            java.util.ArrayList r3 = r3.l
            int r4 = r4.intValue()
            java.lang.Object r4 = r3.get(r4)
            java.util.List r4 = (java.util.List) r4
            r0 = 0
            r1 = r0
        L10:
            int r2 = r4.size()
            if (r1 >= r2) goto L36
            java.lang.Object r2 = r4.get(r1)
            R3.B$b r2 = (R3.B.b) r2
            R3.v$b r2 = r2.f16499a
            boolean r2 = r2.equals(r5)
            if (r2 == 0) goto L33
            java.lang.Object r3 = r3.get(r0)
            java.util.List r3 = (java.util.List) r3
            java.lang.Object r3 = r3.get(r1)
            R3.B$b r3 = (R3.B.b) r3
            R3.v$b r3 = r3.f16499a
            return r3
        L33:
            int r1 = r1 + 1
            goto L10
        L36:
            r3 = 0
            return r3
    }

    @Override // R3.AbstractC1857g
    public final void x(java.lang.Object r7, R3.AbstractC1851a r8, p509z3.M r9) {
            r6 = this;
            java.lang.Integer r7 = (java.lang.Integer) r7
            R3.B$a r0 = r6.f16498r
            if (r0 == 0) goto L7
            goto L56
        L7:
            int r0 = r6.f16496p
            r1 = -1
            if (r0 != r1) goto L13
            int r0 = r9.h()
            r6.f16496p = r0
            goto L23
        L13:
            int r0 = r9.h()
            int r1 = r6.f16496p
            if (r0 == r1) goto L23
            R3.B$a r7 = new R3.B$a
            r7.<init>()
            r6.f16498r = r7
            return
        L23:
            long[][] r0 = r6.f16497q
            int r0 = r0.length
            r1 = 0
            z3.M[] r2 = r6.f16493m
            if (r0 != 0) goto L40
            int r0 = r6.f16496p
            int r3 = r2.length
            r4 = 2
            int[] r4 = new int[r4]
            r5 = 1
            r4[r5] = r3
            r4[r1] = r0
            java.lang.Class r0 = java.lang.Long.TYPE
            java.lang.Object r0 = java.lang.reflect.Array.newInstance(r0, r4)
            long[][] r0 = (long[][]) r0
            r6.f16497q = r0
        L40:
            java.util.ArrayList<R3.v> r0 = r6.f16494n
            r0.remove(r8)
            int r7 = r7.intValue()
            r2[r7] = r9
            boolean r7 = r0.isEmpty()
            if (r7 == 0) goto L56
            r7 = r2[r1]
            r6.s(r7)
        L56:
            return
    }
}
