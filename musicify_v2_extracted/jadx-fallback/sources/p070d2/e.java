package p070d2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p048c2.f f56526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f56527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f56528c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p048c2.f f56529d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.ArrayList<p070d2.p> f56530e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p070d2.b.InterfaceC0658b f56531f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d2.b.a f56532g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.util.ArrayList<p070d2.m> f56533h;

    public e(p048c2.f r2) {
            r1 = this;
            r1.<init>()
            r0 = 1
            r1.f56527b = r0
            r1.f56528c = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f56530e = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r0 = 0
            r1.f56531f = r0
            d2.b$a r0 = new d2.b$a
            r0.<init>()
            r1.f56532g = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f56533h = r0
            r1.f56526a = r2
            r1.f56529d = r2
            return
    }

    public final void a(p070d2.f r7, int r8, java.util.ArrayList r9, p070d2.m r10) {
            r6 = this;
            d2.p r7 = r7.f56537d
            d2.m r0 = r7.f56561c
            if (r0 != 0) goto Ldf
            c2.f r0 = r6.f56526a
            d2.l r1 = r0.f36433d
            if (r7 == r1) goto Ldf
            d2.n r0 = r0.f36435e
            if (r7 != r0) goto L12
            goto Ldf
        L12:
            if (r10 != 0) goto L28
            d2.m r10 = new d2.m
            r10.<init>()
            r0 = 0
            r10.f56549a = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r10.f56550b = r0
            r10.f56549a = r7
            r9.add(r10)
        L28:
            r7.f56561c = r10
            java.util.ArrayList<d2.p> r0 = r10.f56550b
            r0.add(r7)
            d2.f r0 = r7.f56566h
            java.util.ArrayList r1 = r0.f56544k
            java.util.Iterator r1 = r1.iterator()
        L37:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L4d
            java.lang.Object r2 = r1.next()
            d2.d r2 = (p070d2.d) r2
            boolean r3 = r2 instanceof p070d2.f
            if (r3 == 0) goto L37
            d2.f r2 = (p070d2.f) r2
            r6.a(r2, r8, r9, r10)
            goto L37
        L4d:
            d2.f r1 = r7.f56567i
            java.util.ArrayList r2 = r1.f56544k
            java.util.Iterator r2 = r2.iterator()
        L55:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L6b
            java.lang.Object r3 = r2.next()
            d2.d r3 = (p070d2.d) r3
            boolean r4 = r3 instanceof p070d2.f
            if (r4 == 0) goto L55
            d2.f r3 = (p070d2.f) r3
            r6.a(r3, r8, r9, r10)
            goto L55
        L6b:
            r2 = 1
            if (r8 != r2) goto L93
            boolean r3 = r7 instanceof p070d2.n
            if (r3 == 0) goto L93
            r3 = r7
            d2.n r3 = (p070d2.n) r3
            d2.f r3 = r3.f56551k
            java.util.ArrayList r3 = r3.f56544k
            java.util.Iterator r3 = r3.iterator()
        L7d:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L93
            java.lang.Object r4 = r3.next()
            d2.d r4 = (p070d2.d) r4
            boolean r5 = r4 instanceof p070d2.f
            if (r5 == 0) goto L7d
            d2.f r4 = (p070d2.f) r4
            r6.a(r4, r8, r9, r10)
            goto L7d
        L93:
            java.util.ArrayList r0 = r0.l
            java.util.Iterator r0 = r0.iterator()
        L99:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto La9
            java.lang.Object r3 = r0.next()
            d2.f r3 = (p070d2.f) r3
            r6.a(r3, r8, r9, r10)
            goto L99
        La9:
            java.util.ArrayList r0 = r1.l
            java.util.Iterator r0 = r0.iterator()
        Laf:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Lbf
            java.lang.Object r1 = r0.next()
            d2.f r1 = (p070d2.f) r1
            r6.a(r1, r8, r9, r10)
            goto Laf
        Lbf:
            if (r8 != r2) goto Ldf
            boolean r0 = r7 instanceof p070d2.n
            if (r0 == 0) goto Ldf
            d2.n r7 = (p070d2.n) r7
            d2.f r7 = r7.f56551k
            java.util.ArrayList r7 = r7.l
            java.util.Iterator r7 = r7.iterator()
        Lcf:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto Ldf
            java.lang.Object r0 = r7.next()
            d2.f r0 = (p070d2.f) r0
            r6.a(r0, r8, r9, r10)
            goto Lcf
        Ldf:
            return
    }

    public final void b(p048c2.f r23) {
            r22 = this;
            r0 = r23
            java.util.ArrayList<c2.e> r1 = r0.f36557v0
            java.util.Iterator r1 = r1.iterator()
        L8:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L338
            java.lang.Object r2 = r1.next()
            r4 = r2
            c2.e r4 = (p048c2.e) r4
            c2.e$b[] r2 = r4.f36422V
            r3 = 0
            r5 = r2[r3]
            r9 = 1
            r2 = r2[r9]
            int r6 = r4.f36446j0
            r7 = 8
            if (r6 != r7) goto L26
            r4.f36427a = r9
            goto L8
        L26:
            float r6 = r4.f36469x
            r10 = 1065353216(0x3f800000, float:1.0)
            int r7 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            r8 = 2
            if (r7 >= 0) goto L35
            c2.e$b r7 = c2.e.b.MATCH_CONSTRAINT
            if (r5 != r7) goto L35
            r4.f36462s = r8
        L35:
            float r7 = r4.f36401A
            int r11 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r11 >= 0) goto L41
            c2.e$b r11 = c2.e.b.MATCH_CONSTRAINT
            if (r2 != r11) goto L41
            r4.f36464t = r8
        L41:
            float r11 = r4.f36426Z
            r12 = 0
            int r11 = (r11 > r12 ? 1 : (r11 == r12 ? 0 : -1))
            r12 = 3
            if (r11 <= 0) goto L75
            c2.e$b r11 = c2.e.b.MATCH_CONSTRAINT
            if (r5 != r11) goto L58
            c2.e$b r13 = c2.e.b.WRAP_CONTENT
            if (r2 == r13) goto L55
            c2.e$b r13 = c2.e.b.FIXED
            if (r2 != r13) goto L58
        L55:
            r4.f36462s = r12
            goto L75
        L58:
            if (r2 != r11) goto L65
            c2.e$b r13 = c2.e.b.WRAP_CONTENT
            if (r5 == r13) goto L62
            c2.e$b r13 = c2.e.b.FIXED
            if (r5 != r13) goto L65
        L62:
            r4.f36464t = r12
            goto L75
        L65:
            if (r5 != r11) goto L75
            if (r2 != r11) goto L75
            int r11 = r4.f36462s
            if (r11 != 0) goto L6f
            r4.f36462s = r12
        L6f:
            int r11 = r4.f36464t
            if (r11 != 0) goto L75
            r4.f36464t = r12
        L75:
            c2.e$b r11 = c2.e.b.MATCH_CONSTRAINT
            c2.d r13 = r4.f36413M
            c2.d r14 = r4.f36411K
            if (r5 != r11) goto L8b
            int r15 = r4.f36462s
            if (r15 != r9) goto L8b
            c2.d r15 = r14.f36397f
            if (r15 == 0) goto L89
            c2.d r15 = r13.f36397f
            if (r15 != 0) goto L8b
        L89:
            c2.e$b r5 = c2.e.b.WRAP_CONTENT
        L8b:
            c2.d r15 = r4.f36414N
            r16 = r3
            c2.d r3 = r4.f36412L
            r17 = r10
            if (r2 != r11) goto La3
            int r10 = r4.f36464t
            if (r10 != r9) goto La3
            c2.d r10 = r3.f36397f
            if (r10 == 0) goto La1
            c2.d r10 = r15.f36397f
            if (r10 != 0) goto La3
        La1:
            c2.e$b r2 = c2.e.b.WRAP_CONTENT
        La3:
            d2.l r10 = r4.f36433d
            r10.f56562d = r5
            int r8 = r4.f36462s
            r10.f56559a = r8
            d2.n r10 = r4.f36435e
            r10.f56562d = r2
            int r9 = r4.f36464t
            r10.f56559a = r9
            c2.e$b r10 = c2.e.b.MATCH_PARENT
            if (r5 == r10) goto Lbf
            c2.e$b r12 = c2.e.b.FIXED
            if (r5 == r12) goto Lbf
            c2.e$b r12 = c2.e.b.WRAP_CONTENT
            if (r5 != r12) goto Lcc
        Lbf:
            if (r2 == r10) goto Lc9
            c2.e$b r12 = c2.e.b.FIXED
            if (r2 == r12) goto Lc9
            c2.e$b r12 = c2.e.b.WRAP_CONTENT
            if (r2 != r12) goto Lcc
        Lc9:
            r7 = r5
            goto L2e9
        Lcc:
            c2.d[] r3 = r4.f36419S
            r12 = 1056964608(0x3f000000, float:0.5)
            r13 = r5
            if (r5 != r11) goto Ldd
            c2.e$b r5 = c2.e.b.WRAP_CONTENT
            if (r2 == r5) goto Ldb
            c2.e$b r14 = c2.e.b.FIXED
            if (r2 != r14) goto Ldd
        Ldb:
            r14 = 3
            goto Le1
        Ldd:
            r15 = r7
            r7 = r2
            goto L1a0
        Le1:
            if (r8 != r14) goto L11a
            if (r2 != r5) goto Led
            r6 = 0
            r8 = 0
            r7 = r5
            r3 = r22
            r3.f(r4, r5, r6, r7, r8)
        Led:
            int r8 = r4.p()
            float r2 = (float) r8
            float r3 = r4.f36426Z
            float r2 = r2 * r3
            float r2 = r2 + r12
            int r6 = (int) r2
            c2.e$b r5 = c2.e.b.FIXED
            r7 = r5
            r3 = r22
            r3.f(r4, r5, r6, r7, r8)
            d2.l r2 = r4.f36433d
            d2.g r2 = r2.f56563e
            int r3 = r4.v()
            r2.d(r3)
            d2.n r2 = r4.f36435e
            d2.g r2 = r2.f56563e
            int r3 = r4.p()
            r2.d(r3)
            r5 = 1
            r4.f36427a = r5
            goto L8
        L11a:
            r14 = r5
            r5 = 1
            if (r8 != r5) goto L133
            r6 = 0
            r8 = 0
            r3 = r22
            r7 = r2
            r5 = r14
            r3.f(r4, r5, r6, r7, r8)
            d2.l r2 = r4.f36433d
            d2.g r2 = r2.f56563e
            int r3 = r4.v()
            r2.f56545m = r3
            goto L8
        L133:
            r5 = r7
            r7 = r2
            r2 = 2
            if (r8 != r2) goto L16f
            c2.e$b[] r2 = r0.f36422V
            r2 = r2[r16]
            r15 = r5
            c2.e$b r5 = c2.e.b.FIXED
            if (r2 == r5) goto L143
            if (r2 != r10) goto L1a0
        L143:
            int r2 = r0.v()
            float r2 = (float) r2
            float r6 = r6 * r2
            float r6 = r6 + r12
            int r6 = (int) r6
            int r8 = r4.p()
            r3 = r22
            r3.f(r4, r5, r6, r7, r8)
            d2.l r2 = r4.f36433d
            d2.g r2 = r2.f56563e
            int r3 = r4.v()
            r2.d(r3)
            d2.n r2 = r4.f36435e
            d2.g r2 = r2.f56563e
            int r3 = r4.p()
            r2.d(r3)
            r5 = 1
            r4.f36427a = r5
            goto L8
        L16f:
            r15 = r5
            r5 = 1
            r2 = r3[r16]
            c2.d r2 = r2.f36397f
            if (r2 == 0) goto L17d
            r2 = r3[r5]
            c2.d r2 = r2.f36397f
            if (r2 != 0) goto L1a0
        L17d:
            r6 = 0
            r8 = 0
            r3 = r22
            r5 = r14
            r3.f(r4, r5, r6, r7, r8)
            d2.l r2 = r4.f36433d
            d2.g r2 = r2.f56563e
            int r3 = r4.v()
            r2.d(r3)
            d2.n r2 = r4.f36435e
            d2.g r2 = r2.f56563e
            int r3 = r4.p()
            r2.d(r3)
            r5 = 1
            r4.f36427a = r5
            goto L8
        L1a0:
            if (r7 != r11) goto L1ac
            c2.e$b r5 = c2.e.b.WRAP_CONTENT
            if (r13 == r5) goto L1aa
            c2.e$b r2 = c2.e.b.FIXED
            if (r13 != r2) goto L1ac
        L1aa:
            r14 = 3
            goto L1b1
        L1ac:
            r2 = r7
        L1ad:
            r7 = r13
        L1ae:
            r5 = 1
            goto L27b
        L1b1:
            if (r9 != r14) goto L1f1
            if (r13 != r5) goto L1bd
            r6 = 0
            r8 = 0
            r7 = r5
            r3 = r22
            r3.f(r4, r5, r6, r7, r8)
        L1bd:
            int r6 = r4.v()
            float r2 = r4.f36426Z
            int r3 = r4.f36428a0
            r5 = -1
            if (r3 != r5) goto L1ca
            float r2 = r17 / r2
        L1ca:
            float r3 = (float) r6
            float r3 = r3 * r2
            float r3 = r3 + r12
            int r8 = (int) r3
            c2.e$b r5 = c2.e.b.FIXED
            r7 = r5
            r3 = r22
            r3.f(r4, r5, r6, r7, r8)
            d2.l r2 = r4.f36433d
            d2.g r2 = r2.f56563e
            int r3 = r4.v()
            r2.d(r3)
            d2.n r2 = r4.f36435e
            d2.g r2 = r2.f56563e
            int r3 = r4.p()
            r2.d(r3)
            r5 = 1
            r4.f36427a = r5
            goto L8
        L1f1:
            r2 = r7
            r7 = r5
            r5 = 1
            if (r9 != r5) goto L20a
            r6 = 0
            r8 = 0
            r3 = r22
            r5 = r13
            r3.f(r4, r5, r6, r7, r8)
            d2.n r2 = r4.f36435e
            d2.g r2 = r2.f56563e
            int r3 = r4.p()
            r2.f56545m = r3
            goto L8
        L20a:
            r19 = r5
            r5 = r7
            r7 = 2
            if (r9 != r7) goto L247
            c2.e$b[] r3 = r0.f36422V
            r3 = r3[r19]
            c2.e$b r7 = c2.e.b.FIXED
            if (r3 == r7) goto L21a
            if (r3 != r10) goto L1ad
        L21a:
            int r6 = r4.v()
            int r2 = r0.p()
            float r2 = (float) r2
            float r2 = r2 * r15
            float r2 = r2 + r12
            int r8 = (int) r2
            r3 = r22
            r5 = r13
            r3.f(r4, r5, r6, r7, r8)
            d2.l r2 = r4.f36433d
            d2.g r2 = r2.f56563e
            int r3 = r4.v()
            r2.d(r3)
            d2.n r2 = r4.f36435e
            d2.g r2 = r2.f56563e
            int r3 = r4.p()
            r2.d(r3)
            r5 = 1
            r4.f36427a = r5
            goto L8
        L247:
            r18 = r7
            r7 = r13
            r10 = r3[r18]
            c2.d r10 = r10.f36397f
            if (r10 == 0) goto L258
            r20 = 3
            r3 = r3[r20]
            c2.d r3 = r3.f36397f
            if (r3 != 0) goto L1ae
        L258:
            r6 = 0
            r8 = 0
            r3 = r22
            r7 = r2
            r3.f(r4, r5, r6, r7, r8)
            d2.l r2 = r4.f36433d
            d2.g r2 = r2.f56563e
            int r3 = r4.v()
            r2.d(r3)
            d2.n r2 = r4.f36435e
            d2.g r2 = r2.f56563e
            int r3 = r4.p()
            r2.d(r3)
            r5 = 1
            r4.f36427a = r5
            goto L8
        L27b:
            if (r7 != r11) goto L8
            if (r2 != r11) goto L8
            if (r8 == r5) goto L2c9
            if (r9 != r5) goto L284
            goto L2c9
        L284:
            r2 = 2
            if (r9 != r2) goto L8
            if (r8 != r2) goto L8
            c2.e$b[] r2 = r0.f36422V
            r3 = r2[r16]
            r19 = r5
            c2.e$b r5 = c2.e.b.FIXED
            if (r3 != r5) goto L8
            r2 = r2[r19]
            if (r2 != r5) goto L8
            int r2 = r0.v()
            float r2 = (float) r2
            float r6 = r6 * r2
            float r6 = r6 + r12
            int r6 = (int) r6
            int r2 = r0.p()
            float r2 = (float) r2
            float r7 = r15 * r2
            float r7 = r7 + r12
            int r8 = (int) r7
            r7 = r5
            r3 = r22
            r3.f(r4, r5, r6, r7, r8)
            d2.l r2 = r4.f36433d
            d2.g r2 = r2.f56563e
            int r3 = r4.v()
            r2.d(r3)
            d2.n r2 = r4.f36435e
            d2.g r2 = r2.f56563e
            int r3 = r4.p()
            r2.d(r3)
            r5 = 1
            r4.f36427a = r5
            goto L8
        L2c9:
            c2.e$b r5 = c2.e.b.WRAP_CONTENT
            r6 = 0
            r8 = 0
            r7 = r5
            r3 = r22
            r3.f(r4, r5, r6, r7, r8)
            d2.l r2 = r4.f36433d
            d2.g r2 = r2.f56563e
            int r3 = r4.v()
            r2.f56545m = r3
            d2.n r2 = r4.f36435e
            d2.g r2 = r2.f56563e
            int r3 = r4.p()
            r2.f56545m = r3
            goto L8
        L2e9:
            int r5 = r4.v()
            if (r7 != r10) goto L301
            int r5 = r0.v()
            int r6 = r14.f36398g
            int r5 = r5 - r6
            int r6 = r13.f36398g
            int r5 = r5 - r6
            c2.e$b r6 = c2.e.b.FIXED
            r21 = r6
            r6 = r5
            r5 = r21
            goto L303
        L301:
            r6 = r5
            r5 = r7
        L303:
            int r7 = r4.p()
            if (r2 != r10) goto L316
            int r2 = r0.p()
            int r3 = r3.f36398g
            int r2 = r2 - r3
            int r3 = r15.f36398g
            int r7 = r2 - r3
            c2.e$b r2 = c2.e.b.FIXED
        L316:
            r3 = r22
            r8 = r7
            r7 = r2
            r3.f(r4, r5, r6, r7, r8)
            d2.l r2 = r4.f36433d
            d2.g r2 = r2.f56563e
            int r3 = r4.v()
            r2.d(r3)
            d2.n r2 = r4.f36435e
            d2.g r2 = r2.f56563e
            int r3 = r4.p()
            r2.d(r3)
            r5 = 1
            r4.f36427a = r5
            goto L8
        L338:
            return
    }

    public final void c() {
            r8 = this;
            java.util.ArrayList<d2.p> r0 = r8.f56530e
            r0.clear()
            c2.f r1 = r8.f56529d
            d2.l r2 = r1.f36433d
            r2.f()
            d2.n r2 = r1.f36435e
            r2.f()
            d2.l r2 = r1.f36433d
            r0.add(r2)
            d2.n r2 = r1.f36435e
            r0.add(r2)
            java.util.ArrayList<c2.e> r2 = r1.f36557v0
            java.util.Iterator r2 = r2.iterator()
            r3 = 0
        L22:
            boolean r4 = r2.hasNext()
            r5 = 1
            r6 = 0
            if (r4 == 0) goto La0
            java.lang.Object r4 = r2.next()
            c2.e r4 = (p048c2.e) r4
            boolean r7 = r4 instanceof p048c2.h
            if (r7 == 0) goto L4d
            d2.j r5 = new d2.j
            r5.<init>(r4)
            d2.l r6 = r4.f36433d
            r6.f()
            d2.n r6 = r4.f36435e
            r6.f()
            c2.h r4 = (p048c2.h) r4
            int r4 = r4.f36541z0
            r5.f56564f = r4
            r0.add(r5)
            goto L22
        L4d:
            boolean r7 = r4.C()
            if (r7 == 0) goto L6b
            d2.c r7 = r4.f36429b
            if (r7 != 0) goto L5e
            d2.c r7 = new d2.c
            r7.<init>(r4, r6)
            r4.f36429b = r7
        L5e:
            if (r3 != 0) goto L65
            java.util.HashSet r3 = new java.util.HashSet
            r3.<init>()
        L65:
            d2.c r6 = r4.f36429b
            r3.add(r6)
            goto L70
        L6b:
            d2.l r6 = r4.f36433d
            r0.add(r6)
        L70:
            boolean r6 = r4.D()
            if (r6 == 0) goto L8e
            d2.c r6 = r4.f36431c
            if (r6 != 0) goto L81
            d2.c r6 = new d2.c
            r6.<init>(r4, r5)
            r4.f36431c = r6
        L81:
            if (r3 != 0) goto L88
            java.util.HashSet r3 = new java.util.HashSet
            r3.<init>()
        L88:
            d2.c r5 = r4.f36431c
            r3.add(r5)
            goto L93
        L8e:
            d2.n r5 = r4.f36435e
            r0.add(r5)
        L93:
            boolean r5 = r4 instanceof p048c2.j
            if (r5 == 0) goto L22
            d2.k r5 = new d2.k
            r5.<init>(r4)
            r0.add(r5)
            goto L22
        La0:
            if (r3 == 0) goto La5
            r0.addAll(r3)
        La5:
            java.util.Iterator r2 = r0.iterator()
        La9:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto Lb9
            java.lang.Object r3 = r2.next()
            d2.p r3 = (p070d2.p) r3
            r3.f()
            goto La9
        Lb9:
            java.util.Iterator r0 = r0.iterator()
        Lbd:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto Ld2
            java.lang.Object r2 = r0.next()
            d2.p r2 = (p070d2.p) r2
            c2.e r3 = r2.f56560b
            if (r3 != r1) goto Lce
            goto Lbd
        Lce:
            r2.d()
            goto Lbd
        Ld2:
            java.util.ArrayList<d2.m> r0 = r8.f56533h
            r0.clear()
            c2.f r1 = r8.f56526a
            d2.l r2 = r1.f36433d
            r8.e(r2, r6, r0)
            d2.n r1 = r1.f36435e
            r8.e(r1, r5, r0)
            r8.f56527b = r6
            return
    }

    public final int d(p048c2.f r18, int r19) {
            r17 = this;
            r0 = r18
            r1 = r17
            r2 = r19
            java.util.ArrayList<d2.m> r1 = r1.f56533h
            int r3 = r1.size()
            r4 = 0
            r6 = 0
            r7 = r4
        L10:
            if (r6 >= r3) goto L108
            java.lang.Object r9 = r1.get(r6)
            d2.m r9 = (p070d2.m) r9
            d2.p r9 = r9.f56549a
            boolean r10 = r9 instanceof p070d2.c
            if (r10 == 0) goto L2c
            r10 = r9
            d2.c r10 = (p070d2.c) r10
            int r10 = r10.f56564f
            if (r10 == r2) goto L38
        L25:
            r17 = r1
            r0 = r4
            r16 = r6
            goto Lfa
        L2c:
            if (r2 != 0) goto L33
            boolean r10 = r9 instanceof p070d2.l
            if (r10 != 0) goto L38
            goto L25
        L33:
            boolean r10 = r9 instanceof p070d2.n
            if (r10 != 0) goto L38
            goto L25
        L38:
            if (r2 != 0) goto L3f
            d2.l r10 = r0.f36433d
        L3c:
            d2.f r10 = r10.f56566h
            goto L42
        L3f:
            d2.n r10 = r0.f36435e
            goto L3c
        L42:
            if (r2 != 0) goto L49
            d2.l r11 = r0.f36433d
        L46:
            d2.f r11 = r11.f56567i
            goto L4c
        L49:
            d2.n r11 = r0.f36435e
            goto L46
        L4c:
            d2.f r12 = r9.f56566h
            java.util.ArrayList r12 = r12.l
            boolean r10 = r12.contains(r10)
            d2.f r12 = r9.f56567i
            java.util.ArrayList r13 = r12.l
            boolean r11 = r13.contains(r11)
            long r13 = r9.j()
            d2.f r15 = r9.f56566h
            if (r10 == 0) goto Lc3
            if (r11 == 0) goto Lc3
            long r10 = p070d2.m.b(r15, r4)
            r17 = r1
            long r0 = p070d2.m.a(r12, r4)
            long r10 = r10 - r13
            int r4 = r12.f56539f
            int r5 = -r4
            r16 = r6
            long r5 = (long) r5
            int r5 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r5 < 0) goto L7d
            long r4 = (long) r4
            long r10 = r10 + r4
        L7d:
            long r0 = -r0
            long r0 = r0 - r13
            int r4 = r15.f56539f
            long r4 = (long) r4
            long r0 = r0 - r4
            int r6 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r6 < 0) goto L88
            long r0 = r0 - r4
        L88:
            c2.e r4 = r9.f56560b
            if (r2 != 0) goto L8f
            float r4 = r4.f36440g0
            goto L9a
        L8f:
            r5 = 1
            if (r2 != r5) goto L95
            float r4 = r4.f36442h0
            goto L9a
        L95:
            r4.getClass()
            r4 = -1082130432(0xffffffffbf800000, float:-1.0)
        L9a:
            r5 = 0
            int r5 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            r6 = 1065353216(0x3f800000, float:1.0)
            if (r5 <= 0) goto Laa
            float r0 = (float) r0
            float r0 = r0 / r4
            float r1 = (float) r10
            float r5 = r6 - r4
            float r1 = r1 / r5
            float r1 = r1 + r0
            long r0 = (long) r1
            goto Lac
        Laa:
            r0 = 0
        Lac:
            float r0 = (float) r0
            float r1 = r0 * r4
            r5 = 1056964608(0x3f000000, float:0.5)
            float r1 = r1 + r5
            long r9 = (long) r1
            float r0 = I6.P.a(r6, r4, r0, r5)
            long r0 = (long) r0
            long r9 = r9 + r13
            long r9 = r9 + r0
            int r0 = r15.f56539f
            long r0 = (long) r0
            long r0 = r0 + r9
            int r4 = r12.f56539f
            long r4 = (long) r4
            long r0 = r0 - r4
            goto Lfa
        Lc3:
            r17 = r1
            r16 = r6
            if (r10 == 0) goto Ld9
            int r0 = r15.f56539f
            long r0 = (long) r0
            long r0 = p070d2.m.b(r15, r0)
            int r4 = r15.f56539f
            long r4 = (long) r4
            long r4 = r4 + r13
            long r0 = java.lang.Math.max(r0, r4)
            goto Lfa
        Ld9:
            if (r11 == 0) goto Led
            int r0 = r12.f56539f
            long r0 = (long) r0
            long r0 = p070d2.m.a(r12, r0)
            int r4 = r12.f56539f
            int r4 = -r4
            long r4 = (long) r4
            long r4 = r4 + r13
            long r0 = -r0
            long r0 = java.lang.Math.max(r0, r4)
            goto Lfa
        Led:
            int r0 = r15.f56539f
            long r0 = (long) r0
            long r4 = r9.j()
            long r4 = r4 + r0
            int r0 = r12.f56539f
            long r0 = (long) r0
            long r0 = r4 - r0
        Lfa:
            long r7 = java.lang.Math.max(r7, r0)
            int r6 = r16 + 1
            r1 = r17
            r0 = r18
            r4 = 0
            goto L10
        L108:
            int r0 = (int) r7
            return r0
    }

    public final void e(p070d2.p r5, int r6, java.util.ArrayList<p070d2.m> r7) {
            r4 = this;
            d2.f r0 = r5.f56566h
            java.util.ArrayList r0 = r0.f56544k
            java.util.Iterator r0 = r0.iterator()
        L8:
            boolean r1 = r0.hasNext()
            d2.f r2 = r5.f56567i
            r3 = 0
            if (r1 == 0) goto L2d
            java.lang.Object r1 = r0.next()
            d2.d r1 = (p070d2.d) r1
            boolean r2 = r1 instanceof p070d2.f
            if (r2 == 0) goto L21
            d2.f r1 = (p070d2.f) r1
            r4.a(r1, r6, r7, r3)
            goto L8
        L21:
            boolean r2 = r1 instanceof p070d2.p
            if (r2 == 0) goto L8
            d2.p r1 = (p070d2.p) r1
            d2.f r1 = r1.f56566h
            r4.a(r1, r6, r7, r3)
            goto L8
        L2d:
            java.util.ArrayList r0 = r2.f56544k
            java.util.Iterator r0 = r0.iterator()
        L33:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L55
            java.lang.Object r1 = r0.next()
            d2.d r1 = (p070d2.d) r1
            boolean r2 = r1 instanceof p070d2.f
            if (r2 == 0) goto L49
            d2.f r1 = (p070d2.f) r1
            r4.a(r1, r6, r7, r3)
            goto L33
        L49:
            boolean r2 = r1 instanceof p070d2.p
            if (r2 == 0) goto L33
            d2.p r1 = (p070d2.p) r1
            d2.f r1 = r1.f56567i
            r4.a(r1, r6, r7, r3)
            goto L33
        L55:
            r0 = 1
            if (r6 != r0) goto L78
            d2.n r5 = (p070d2.n) r5
            d2.f r5 = r5.f56551k
            java.util.ArrayList r5 = r5.f56544k
            java.util.Iterator r5 = r5.iterator()
        L62:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L78
            java.lang.Object r0 = r5.next()
            d2.d r0 = (p070d2.d) r0
            boolean r1 = r0 instanceof p070d2.f
            if (r1 == 0) goto L62
            d2.f r0 = (p070d2.f) r0
            r4.a(r0, r6, r7, r3)
            goto L62
        L78:
            return
    }

    public final void f(p048c2.e r2, c2.e.b r3, int r4, c2.e.b r5, int r6) {
            r1 = this;
            d2.b$a r0 = r1.f56532g
            r0.f56515a = r3
            r0.f56516b = r5
            r0.f56517c = r4
            r0.f56518d = r6
            d2.b$b r1 = r1.f56531f
            r1.b(r2, r0)
            int r1 = r0.f56519e
            r2.W(r1)
            int r1 = r0.f56520f
            r2.R(r1)
            boolean r1 = r0.f56522h
            r2.f36406F = r1
            int r1 = r0.f56521g
            r2.N(r1)
            return
    }

    public final void g() {
            r12 = this;
            c2.f r0 = r12.f56526a
            java.util.ArrayList<c2.e> r0 = r0.f36557v0
            java.util.Iterator r0 = r0.iterator()
        L8:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Lc3
            java.lang.Object r1 = r0.next()
            r3 = r1
            c2.e r3 = (p048c2.e) r3
            boolean r1 = r3.f36427a
            if (r1 == 0) goto L1a
            goto L8
        L1a:
            c2.e$b[] r1 = r3.f36422V
            r2 = 0
            r8 = r1[r2]
            r9 = 1
            r1 = r1[r9]
            int r4 = r3.f36462s
            int r5 = r3.f36464t
            c2.e$b r6 = c2.e.b.WRAP_CONTENT
            if (r8 == r6) goto L33
            c2.e$b r7 = c2.e.b.MATCH_CONSTRAINT
            if (r8 != r7) goto L31
            if (r4 != r9) goto L31
            goto L33
        L31:
            r4 = r2
            goto L34
        L33:
            r4 = r9
        L34:
            if (r1 == r6) goto L3c
            c2.e$b r7 = c2.e.b.MATCH_CONSTRAINT
            if (r1 != r7) goto L3d
            if (r5 != r9) goto L3d
        L3c:
            r2 = r9
        L3d:
            d2.l r5 = r3.f36433d
            d2.g r5 = r5.f56563e
            boolean r7 = r5.f56543j
            d2.n r10 = r3.f36435e
            d2.g r10 = r10.f56563e
            boolean r11 = r10.f56543j
            if (r7 == 0) goto L5b
            if (r11 == 0) goto L5b
            c2.e$b r4 = c2.e.b.FIXED
            int r5 = r5.f56540g
            int r7 = r10.f56540g
            r6 = r4
            r2 = r12
            r2.f(r3, r4, r5, r6, r7)
            r3.f36427a = r9
            goto Lb1
        L5b:
            if (r7 == 0) goto L86
            if (r2 == 0) goto L86
            c2.e$b r4 = c2.e.b.FIXED
            int r5 = r5.f56540g
            int r7 = r10.f56540g
            r2 = r12
            r2.f(r3, r4, r5, r6, r7)
            c2.e$b r12 = c2.e.b.MATCH_CONSTRAINT
            if (r1 != r12) goto L78
            d2.n r12 = r3.f36435e
            d2.g r12 = r12.f56563e
            int r1 = r3.p()
            r12.f56545m = r1
            goto Lb1
        L78:
            d2.n r12 = r3.f36435e
            d2.g r12 = r12.f56563e
            int r1 = r3.p()
            r12.d(r1)
            r3.f36427a = r9
            goto Lb1
        L86:
            r2 = r12
            if (r11 == 0) goto Lb1
            if (r4 == 0) goto Lb1
            int r5 = r5.f56540g
            r4 = r6
            c2.e$b r6 = c2.e.b.FIXED
            int r7 = r10.f56540g
            r2.f(r3, r4, r5, r6, r7)
            c2.e$b r12 = c2.e.b.MATCH_CONSTRAINT
            if (r8 != r12) goto La4
            d2.l r12 = r3.f36433d
            d2.g r12 = r12.f56563e
            int r1 = r3.v()
            r12.f56545m = r1
            goto Lb1
        La4:
            d2.l r12 = r3.f36433d
            d2.g r12 = r12.f56563e
            int r1 = r3.v()
            r12.d(r1)
            r3.f36427a = r9
        Lb1:
            boolean r12 = r3.f36427a
            if (r12 == 0) goto Lc0
            d2.n r12 = r3.f36435e
            d2.a r12 = r12.l
            if (r12 == 0) goto Lc0
            int r1 = r3.f36434d0
            r12.d(r1)
        Lc0:
            r12 = r2
            goto L8
        Lc3:
            return
    }
}
