package p290o0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.String f66339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p507z1.X f66340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public D1.f.a f66341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f66342d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f66343e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f66344f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f66345g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f66346h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public p252m1.InterfaceC5474v f66347i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p507z1.C7014b f66348j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f66349k;
    public long l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public p290o0.c f66350m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public p507z1.InterfaceC7034w f66351n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public O1.n f66352o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f66353p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f66354q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f66355r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f66356s;

    public f(java.lang.String r1, p507z1.X r2, D1.f.a r3, int r4, boolean r5, int r6, int r7) {
            r0 = this;
            r0.<init>()
            r0.f66339a = r1
            r0.f66340b = r2
            r0.f66341c = r3
            r0.f66342d = r4
            r0.f66343e = r5
            r0.f66344f = r6
            r0.f66345g = r7
            long r1 = p290o0.a.f66311a
            r0.f66346h = r1
            r1 = 0
            long r2 = (long) r1
            r4 = 32
            long r4 = r2 << r4
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r6
            long r2 = r2 | r4
            r0.l = r2
            long r1 = O1.b.h(r1, r1, r1, r1)
            r0.f66353p = r1
            r1 = -1
            r0.f66354q = r1
            r0.f66355r = r1
            return
    }

    public static long f(p290o0.f r4, long r5, O1.n r7) {
            z1.X r0 = r4.f66340b
            o0.c r1 = r4.f66350m
            m1.v r2 = r4.f66347i
            kotlin.jvm.internal.l.d(r2)
            D1.f$a r3 = r4.f66341c
            o0.c r7 = o0.c.a.a(r1, r7, r0, r2, r3)
            r4.f66350m = r7
            int r4 = r4.f66345g
            long r4 = r7.a(r4, r5)
            return r4
    }

    public final int a(int r13, O1.n r14) {
            r12 = this;
            int r0 = r12.f66354q
            int r1 = r12.f66355r
            if (r13 != r0) goto La
            r2 = -1
            if (r0 == r2) goto La
            return r1
        La:
            r0 = 2147483647(0x7fffffff, float:NaN)
            r1 = 0
            long r0 = O1.b.a(r1, r13, r1, r0)
            int r2 = r12.f66345g
            r3 = 1
            if (r2 <= r3) goto L1b
            long r0 = f(r12, r0, r14)
        L1b:
            z1.w r14 = r12.e(r14)
            boolean r2 = r12.f66343e
            int r4 = r12.f66342d
            float r5 = r14.b()
            long r10 = p290o0.b.a(r5, r4, r0, r2)
            boolean r2 = r12.f66343e
            int r9 = r12.f66342d
            int r4 = r12.f66344f
            if (r2 != 0) goto L40
            r2 = 2
            if (r9 != r2) goto L37
            goto L3e
        L37:
            r2 = 4
            if (r9 != r2) goto L3b
            goto L3e
        L3b:
            r2 = 5
            if (r9 != r2) goto L40
        L3e:
            r8 = r3
            goto L44
        L40:
            if (r4 >= r3) goto L43
            goto L3e
        L43:
            r8 = r4
        L44:
            z1.b r6 = new z1.b
            r7 = r14
            H1.d r7 = (H1.d) r7
            r6.<init>(r7, r8, r9, r10)
            float r14 = r6.d()
            int r14 = p024b0.C3021l1.a(r14)
            int r0 = O1.a.i(r0)
            if (r14 >= r0) goto L5b
            r14 = r0
        L5b:
            r12.f66354q = r13
            r12.f66355r = r14
            return r14
    }

    public final boolean b(long r21, O1.n r23) {
            r20 = this;
            r0 = r20
            r1 = r23
            long r2 = r0.f66356s
            r4 = 2
            long r2 = r2 << r4
            r5 = 3
            long r2 = r2 | r5
            r0.f66356s = r2
            int r2 = r0.f66345g
            r3 = 1
            if (r2 <= r3) goto L17
            long r5 = f(r20, r21, r23)
            goto L19
        L17:
            r5 = r21
        L19:
            z1.b r2 = r0.f66348j
            r7 = 3
            r8 = 0
            r9 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r11 = 32
            if (r2 != 0) goto L28
            goto Lcb
        L28:
            z1.w r12 = r0.f66351n
            if (r12 != 0) goto L2e
            goto Lcb
        L2e:
            boolean r12 = r12.a()
            if (r12 == 0) goto L36
            goto Lcb
        L36:
            O1.n r12 = r0.f66352o
            if (r1 == r12) goto L3c
            goto Lcb
        L3c:
            long r12 = r0.f66353p
            boolean r12 = O1.a.b(r5, r12)
            if (r12 == 0) goto L45
            goto L74
        L45:
            int r12 = O1.a.h(r5)
            long r13 = r0.f66353p
            int r13 = O1.a.h(r13)
            if (r12 == r13) goto L53
            goto Lcb
        L53:
            int r12 = O1.a.j(r5)
            long r13 = r0.f66353p
            int r13 = O1.a.j(r13)
            if (r12 == r13) goto L60
            goto Lcb
        L60:
            int r12 = O1.a.g(r5)
            float r12 = (float) r12
            float r13 = r2.d()
            int r12 = (r12 > r13 ? 1 : (r12 == r13 ? 0 : -1))
            if (r12 < 0) goto Lcb
            A1.D r2 = r2.f86340d
            boolean r2 = r2.f122d
            if (r2 == 0) goto L74
            goto Lcb
        L74:
            long r1 = r0.f66353p
            boolean r1 = O1.a.b(r5, r1)
            if (r1 != 0) goto Lca
            z1.b r1 = r0.f66348j
            kotlin.jvm.internal.l.d(r1)
            H1.d r2 = r1.f86337a
            A1.q r2 = r2.f5983i
            float r2 = r2.c()
            float r4 = r1.i()
            float r2 = java.lang.Math.min(r2, r4)
            int r2 = p024b0.C3021l1.a(r2)
            float r4 = r1.d()
            int r4 = p024b0.C3021l1.a(r4)
            long r12 = (long) r2
            long r12 = r12 << r11
            long r14 = (long) r4
            long r14 = r14 & r9
            long r12 = r12 | r14
            long r12 = O1.b.d(r5, r12)
            r0.l = r12
            int r2 = r0.f66342d
            if (r2 != r7) goto Lad
            goto Lc5
        Lad:
            long r14 = r12 >> r11
            int r2 = (int) r14
            float r2 = (float) r2
            float r4 = r1.i()
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 < 0) goto Lc6
            long r9 = r9 & r12
            int r2 = (int) r9
            float r2 = (float) r2
            float r1 = r1.d()
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r1 >= 0) goto Lc5
            goto Lc6
        Lc5:
            r3 = r8
        Lc6:
            r0.f66349k = r3
            r0.f66353p = r5
        Lca:
            return r8
        Lcb:
            z1.w r1 = r0.e(r1)
            boolean r2 = r0.f66343e
            int r12 = r0.f66342d
            float r13 = r1.b()
            long r18 = p290o0.b.a(r13, r12, r5, r2)
            boolean r2 = r0.f66343e
            int r12 = r0.f66342d
            int r13 = r0.f66344f
            if (r2 != 0) goto Lf0
            if (r12 != r4) goto Le6
            goto Led
        Le6:
            r2 = 4
            if (r12 != r2) goto Lea
            goto Led
        Lea:
            r2 = 5
            if (r12 != r2) goto Lf0
        Led:
            r16 = r3
            goto Lf5
        Lf0:
            if (r13 >= r3) goto Lf3
            goto Led
        Lf3:
            r16 = r13
        Lf5:
            z1.b r14 = new z1.b
            r15 = r1
            H1.d r15 = (H1.d) r15
            r17 = r12
            r14.<init>(r15, r16, r17, r18)
            r0.f66353p = r5
            float r1 = r14.i()
            int r1 = p024b0.C3021l1.a(r1)
            float r2 = r14.d()
            int r2 = p024b0.C3021l1.a(r2)
            long r12 = (long) r1
            long r12 = r12 << r11
            long r1 = (long) r2
            long r1 = r1 & r9
            long r1 = r1 | r12
            long r1 = O1.b.d(r5, r1)
            r0.l = r1
            int r4 = r0.f66342d
            if (r4 != r7) goto L121
            goto L139
        L121:
            long r4 = r1 >> r11
            int r4 = (int) r4
            float r4 = (float) r4
            float r5 = r14.i()
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 < 0) goto L138
            long r1 = r1 & r9
            int r1 = (int) r1
            float r1 = (float) r1
            float r2 = r14.d()
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 >= 0) goto L139
        L138:
            r8 = r3
        L139:
            r0.f66349k = r8
            r0.f66348j = r14
            return r3
    }

    public final void c() {
            r7 = this;
            r0 = 0
            r7.f66348j = r0
            r7.f66351n = r0
            r7.f66352o = r0
            r0 = -1
            r7.f66354q = r0
            r7.f66355r = r0
            r0 = 0
            long r1 = O1.b.h(r0, r0, r0, r0)
            r7.f66353p = r1
            long r1 = (long) r0
            r3 = 32
            long r3 = r1 << r3
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r5
            long r1 = r1 | r3
            r7.l = r1
            r7.f66349k = r0
            return
    }

    public final void d(p252m1.InterfaceC5474v r6) {
            r5 = this;
            m1.v r0 = r5.f66347i
            if (r6 == 0) goto L13
            int r1 = p290o0.a.f66312b
            float r1 = r6.getDensity()
            float r2 = r6.y1()
            long r1 = p290o0.a.a(r1, r2)
            goto L15
        L13:
            long r1 = p290o0.a.f66311a
        L15:
            if (r0 != 0) goto L1c
            r5.f66347i = r6
            r5.f66346h = r1
            return
        L1c:
            if (r6 == 0) goto L25
            long r3 = r5.f66346h
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L25
            return
        L25:
            r5.f66347i = r6
            r5.f66346h = r1
            long r0 = r5.f66356s
            r6 = 2
            long r0 = r0 << r6
            r2 = 1
            long r0 = r0 | r2
            r5.f66356s = r0
            r5.c()
            return
    }

    public final p507z1.InterfaceC7034w e(O1.n r10) {
            r9 = this;
            z1.w r0 = r9.f66351n
            if (r0 == 0) goto Le
            O1.n r1 = r9.f66352o
            if (r10 != r1) goto Le
            boolean r1 = r0.a()
            if (r1 == 0) goto L28
        Le:
            r9.f66352o = r10
            java.lang.String r3 = r9.f66339a
            z1.X r0 = r9.f66340b
            z1.X r4 = p507z1.Y.a(r0, r10)
            bi.x r5 = p042bi.x.f36258a
            m1.v r8 = r9.f66347i
            kotlin.jvm.internal.l.d(r8)
            D1.f$a r7 = r9.f66341c
            H1.d r2 = new H1.d
            r6 = r5
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r0 = r2
        L28:
            r9.f66351n = r0
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ParagraphLayoutCache(paragraph="
            r0.<init>(r1)
            z1.b r1 = r3.f66348j
            if (r1 == 0) goto Le
            java.lang.String r1 = "<paragraph>"
            goto L10
        Le:
            java.lang.String r1 = "null"
        L10:
            r0.append(r1)
            java.lang.String r1 = ", lastDensity="
            r0.append(r1)
            long r1 = r3.f66346h
            java.lang.String r1 = p290o0.a.b(r1)
            r0.append(r1)
            java.lang.String r1 = ", history="
            r0.append(r1)
            long r1 = r3.f66356s
            java.lang.String r3 = ", constraints=$)"
            java.lang.String r3 = F9.k.b(r1, r3, r0)
            return r3
    }
}
