package p070d2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n extends p070d2.p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p070d2.f f56551k;
    public p070d2.a l;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f56552a = null;

        static {
                d2.p$b[] r0 = d2.p.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                d2.n.a.f56552a = r0
                d2.p$b r1 = d2.p.b.START     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = d2.n.a.f56552a     // Catch: java.lang.NoSuchFieldError -> L1d
                d2.p$b r1 = d2.p.b.END     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = d2.n.a.f56552a     // Catch: java.lang.NoSuchFieldError -> L28
                d2.p$b r1 = d2.p.b.CENTER     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                return
        }
    }

    @Override // p070d2.p, p070d2.d
    public final void a(p070d2.d r10) {
            r9 = this;
            int[] r10 = d2.n.a.f56552a
            d2.p$b r0 = r9.f56568j
            int r0 = r0.ordinal()
            r10 = r10[r0]
            r0 = 1
            r1 = 3
            if (r10 == r1) goto L15a
            d2.g r10 = r9.f56563e
            boolean r2 = r10.f56536c
            r3 = 1056964608(0x3f000000, float:0.5)
            r4 = 0
            if (r2 == 0) goto L6f
            boolean r2 = r10.f56543j
            if (r2 != 0) goto L6f
            c2.e$b r2 = r9.f56562d
            c2.e$b r5 = c2.e.b.MATCH_CONSTRAINT
            if (r2 != r5) goto L6f
            c2.e r2 = r9.f56560b
            int r5 = r2.f36464t
            r6 = 2
            if (r5 == r6) goto L58
            if (r5 == r1) goto L2b
            goto L6f
        L2b:
            d2.l r1 = r2.f36433d
            d2.g r1 = r1.f56563e
            boolean r5 = r1.f56543j
            if (r5 == 0) goto L6f
            int r5 = r2.f36428a0
            r6 = -1
            if (r5 == r6) goto L4e
            if (r5 == 0) goto L47
            if (r5 == r0) goto L3e
            r1 = r4
            goto L54
        L3e:
            int r1 = r1.f56540g
            float r1 = (float) r1
            float r2 = r2.f36426Z
        L43:
            float r1 = r1 / r2
        L44:
            float r1 = r1 + r3
            int r1 = (int) r1
            goto L54
        L47:
            int r1 = r1.f56540g
            float r1 = (float) r1
            float r2 = r2.f36426Z
            float r1 = r1 * r2
            goto L44
        L4e:
            int r1 = r1.f56540g
            float r1 = (float) r1
            float r2 = r2.f36426Z
            goto L43
        L54:
            r10.d(r1)
            goto L6f
        L58:
            c2.e r1 = r2.f36423W
            if (r1 == 0) goto L6f
            d2.n r1 = r1.f36435e
            d2.g r1 = r1.f56563e
            boolean r5 = r1.f56543j
            if (r5 == 0) goto L6f
            float r2 = r2.f36401A
            int r1 = r1.f56540g
            float r1 = (float) r1
            float r1 = r1 * r2
            float r1 = r1 + r3
            int r1 = (int) r1
            r10.d(r1)
        L6f:
            d2.f r1 = r9.f56566h
            boolean r2 = r1.f56536c
            if (r2 == 0) goto L159
            d2.f r2 = r9.f56567i
            boolean r5 = r2.f56536c
            if (r5 != 0) goto L7d
            goto L159
        L7d:
            boolean r5 = r1.f56543j
            if (r5 == 0) goto L8b
            boolean r5 = r2.f56543j
            if (r5 == 0) goto L8b
            boolean r5 = r10.f56543j
            if (r5 == 0) goto L8b
            goto L159
        L8b:
            boolean r5 = r10.f56543j
            if (r5 != 0) goto Lc7
            c2.e$b r5 = r9.f56562d
            c2.e$b r6 = c2.e.b.MATCH_CONSTRAINT
            if (r5 != r6) goto Lc7
            c2.e r5 = r9.f56560b
            int r6 = r5.f36462s
            if (r6 != 0) goto Lc7
            boolean r5 = r5.D()
            if (r5 != 0) goto Lc7
            java.util.ArrayList r9 = r1.l
            java.lang.Object r9 = r9.get(r4)
            d2.f r9 = (p070d2.f) r9
            java.util.ArrayList r0 = r2.l
            java.lang.Object r0 = r0.get(r4)
            d2.f r0 = (p070d2.f) r0
            int r9 = r9.f56540g
            int r3 = r1.f56539f
            int r9 = r9 + r3
            int r0 = r0.f56540g
            int r3 = r2.f56539f
            int r0 = r0 + r3
            int r3 = r0 - r9
            r1.d(r9)
            r2.d(r0)
            r10.d(r3)
            return
        Lc7:
            boolean r5 = r10.f56543j
            if (r5 != 0) goto L10b
            c2.e$b r5 = r9.f56562d
            c2.e$b r6 = c2.e.b.MATCH_CONSTRAINT
            if (r5 != r6) goto L10b
            int r5 = r9.f56559a
            if (r5 != r0) goto L10b
            java.util.ArrayList r0 = r1.l
            int r0 = r0.size()
            if (r0 <= 0) goto L10b
            java.util.ArrayList r0 = r2.l
            int r0 = r0.size()
            if (r0 <= 0) goto L10b
            java.util.ArrayList r0 = r1.l
            java.lang.Object r0 = r0.get(r4)
            d2.f r0 = (p070d2.f) r0
            java.util.ArrayList r5 = r2.l
            java.lang.Object r5 = r5.get(r4)
            d2.f r5 = (p070d2.f) r5
            int r0 = r0.f56540g
            int r6 = r1.f56539f
            int r0 = r0 + r6
            int r5 = r5.f56540g
            int r6 = r2.f56539f
            int r5 = r5 + r6
            int r5 = r5 - r0
            int r0 = r10.f56545m
            if (r5 >= r0) goto L108
            r10.d(r5)
            goto L10b
        L108:
            r10.d(r0)
        L10b:
            boolean r0 = r10.f56543j
            if (r0 != 0) goto L110
            goto L159
        L110:
            java.util.ArrayList r0 = r1.l
            int r0 = r0.size()
            if (r0 <= 0) goto L159
            java.util.ArrayList r0 = r2.l
            int r0 = r0.size()
            if (r0 <= 0) goto L159
            java.util.ArrayList r0 = r1.l
            java.lang.Object r0 = r0.get(r4)
            d2.f r0 = (p070d2.f) r0
            java.util.ArrayList r5 = r2.l
            java.lang.Object r4 = r5.get(r4)
            d2.f r4 = (p070d2.f) r4
            int r5 = r0.f56540g
            int r6 = r1.f56539f
            int r6 = r6 + r5
            int r7 = r4.f56540g
            int r8 = r2.f56539f
            int r8 = r8 + r7
            c2.e r9 = r9.f56560b
            float r9 = r9.f36442h0
            if (r0 != r4) goto L142
            r9 = r3
            goto L144
        L142:
            r5 = r6
            r7 = r8
        L144:
            int r7 = r7 - r5
            int r0 = r10.f56540g
            int r7 = r7 - r0
            float r0 = (float) r5
            float r0 = r0 + r3
            float r3 = (float) r7
            float r3 = r3 * r9
            float r3 = r3 + r0
            int r9 = (int) r3
            r1.d(r9)
            int r9 = r1.f56540g
            int r10 = r10.f56540g
            int r9 = r9 + r10
            r2.d(r9)
        L159:
            return
        L15a:
            c2.e r10 = r9.f56560b
            c2.d r1 = r10.f36412L
            c2.d r10 = r10.f36414N
            r9.l(r1, r10, r0)
            return
    }

    @Override // p070d2.p
    public final void d() {
            r14 = this;
            c2.e r0 = r14.f56560b
            boolean r1 = r0.f36427a
            d2.g r2 = r14.f56563e
            if (r1 == 0) goto Lf
            int r0 = r0.p()
            r2.d(r0)
        Lf:
            boolean r0 = r2.f56543j
            d2.f r1 = r14.f56567i
            d2.f r3 = r14.f56566h
            r4 = 1
            if (r0 != 0) goto L8a
            c2.e r0 = r14.f56560b
            c2.e$b[] r5 = r0.f36422V
            r5 = r5[r4]
            r14.f56562d = r5
            boolean r0 = r0.f36406F
            if (r0 == 0) goto L2b
            d2.a r0 = new d2.a
            r0.<init>(r14)
            r14.l = r0
        L2b:
            c2.e$b r0 = r14.f56562d
            c2.e$b r5 = c2.e.b.MATCH_CONSTRAINT
            if (r0 == r5) goto Lbc
            c2.e$b r5 = c2.e.b.MATCH_PARENT
            if (r0 != r5) goto L7c
            c2.e r5 = r14.f56560b
            c2.e r5 = r5.f36423W
            if (r5 == 0) goto L7c
            c2.e$b[] r6 = r5.f36422V
            r6 = r6[r4]
            c2.e$b r7 = c2.e.b.FIXED
            if (r6 != r7) goto L7c
            int r0 = r5.p()
            c2.e r4 = r14.f56560b
            c2.d r4 = r4.f36412L
            int r4 = r4.e()
            int r0 = r0 - r4
            c2.e r4 = r14.f56560b
            c2.d r4 = r4.f36414N
            int r4 = r4.e()
            int r0 = r0 - r4
            d2.n r4 = r5.f36435e
            d2.f r4 = r4.f56566h
            c2.e r6 = r14.f56560b
            c2.d r6 = r6.f36412L
            int r6 = r6.e()
            p070d2.p.b(r3, r4, r6)
            d2.n r3 = r5.f36435e
            d2.f r3 = r3.f56567i
            c2.e r14 = r14.f56560b
            c2.d r14 = r14.f36414N
            int r14 = r14.e()
            int r14 = -r14
            p070d2.p.b(r1, r3, r14)
            r2.d(r0)
            return
        L7c:
            c2.e$b r5 = c2.e.b.FIXED
            if (r0 != r5) goto Lbc
            c2.e r0 = r14.f56560b
            int r0 = r0.p()
            r2.d(r0)
            goto Lbc
        L8a:
            c2.e$b r0 = r14.f56562d
            c2.e$b r5 = c2.e.b.MATCH_PARENT
            if (r0 != r5) goto Lbc
            c2.e r0 = r14.f56560b
            c2.e r5 = r0.f36423W
            if (r5 == 0) goto Lbc
            c2.e$b[] r6 = r5.f36422V
            r6 = r6[r4]
            c2.e$b r7 = c2.e.b.FIXED
            if (r6 != r7) goto Lbc
            d2.n r2 = r5.f36435e
            d2.f r2 = r2.f56566h
            c2.d r0 = r0.f36412L
            int r0 = r0.e()
            p070d2.p.b(r3, r2, r0)
            d2.n r0 = r5.f36435e
            d2.f r0 = r0.f56567i
            c2.e r14 = r14.f56560b
            c2.d r14 = r14.f36414N
            int r14 = r14.e()
            int r14 = -r14
            p070d2.p.b(r1, r0, r14)
            return
        Lbc:
            boolean r0 = r2.f56543j
            d2.f r5 = r14.f56551k
            r6 = 0
            r7 = 4
            r8 = 2
            r9 = 3
            if (r0 == 0) goto L1de
            c2.e r10 = r14.f56560b
            boolean r11 = r10.f36427a
            if (r11 == 0) goto L1de
            c2.d[] r0 = r10.f36419S
            r11 = r0[r8]
            c2.d r12 = r11.f36397f
            if (r12 == 0) goto L13d
            r13 = r0[r9]
            c2.d r13 = r13.f36397f
            if (r13 == 0) goto L13d
            boolean r0 = r10.D()
            if (r0 == 0) goto Lfa
            c2.e r0 = r14.f56560b
            c2.d[] r0 = r0.f36419S
            r0 = r0[r8]
            int r0 = r0.e()
            r3.f56539f = r0
            c2.e r0 = r14.f56560b
            c2.d[] r0 = r0.f36419S
            r0 = r0[r9]
            int r0 = r0.e()
            int r0 = -r0
            r1.f56539f = r0
            goto L131
        Lfa:
            c2.e r0 = r14.f56560b
            c2.d[] r0 = r0.f36419S
            r0 = r0[r8]
            d2.f r0 = p070d2.p.h(r0)
            if (r0 == 0) goto L113
            c2.e r2 = r14.f56560b
            c2.d[] r2 = r2.f36419S
            r2 = r2[r8]
            int r2 = r2.e()
            p070d2.p.b(r3, r0, r2)
        L113:
            c2.e r0 = r14.f56560b
            c2.d[] r0 = r0.f36419S
            r0 = r0[r9]
            d2.f r0 = p070d2.p.h(r0)
            if (r0 == 0) goto L12d
            c2.e r2 = r14.f56560b
            c2.d[] r2 = r2.f36419S
            r2 = r2[r9]
            int r2 = r2.e()
            int r2 = -r2
            p070d2.p.b(r1, r0, r2)
        L12d:
            r3.f56535b = r4
            r1.f56535b = r4
        L131:
            c2.e r14 = r14.f56560b
            boolean r0 = r14.f36406F
            if (r0 == 0) goto L37c
            int r14 = r14.f36434d0
            p070d2.p.b(r5, r3, r14)
            return
        L13d:
            if (r12 == 0) goto L163
            d2.f r0 = p070d2.p.h(r11)
            if (r0 == 0) goto L37c
            c2.e r4 = r14.f56560b
            c2.d[] r4 = r4.f36419S
            r4 = r4[r8]
            int r4 = r4.e()
            p070d2.p.b(r3, r0, r4)
            int r0 = r2.f56540g
            p070d2.p.b(r1, r3, r0)
            c2.e r14 = r14.f56560b
            boolean r0 = r14.f36406F
            if (r0 == 0) goto L37c
            int r14 = r14.f36434d0
            p070d2.p.b(r5, r3, r14)
            return
        L163:
            r4 = r0[r9]
            c2.d r8 = r4.f36397f
            if (r8 == 0) goto L18f
            d2.f r0 = p070d2.p.h(r4)
            if (r0 == 0) goto L183
            c2.e r4 = r14.f56560b
            c2.d[] r4 = r4.f36419S
            r4 = r4[r9]
            int r4 = r4.e()
            int r4 = -r4
            p070d2.p.b(r1, r0, r4)
            int r0 = r2.f56540g
            int r0 = -r0
            p070d2.p.b(r3, r1, r0)
        L183:
            c2.e r14 = r14.f56560b
            boolean r0 = r14.f36406F
            if (r0 == 0) goto L37c
            int r14 = r14.f36434d0
            p070d2.p.b(r5, r3, r14)
            return
        L18f:
            r0 = r0[r7]
            c2.d r4 = r0.f36397f
            if (r4 == 0) goto L1ac
            d2.f r0 = p070d2.p.h(r0)
            if (r0 == 0) goto L37c
            p070d2.p.b(r5, r0, r6)
            c2.e r14 = r14.f56560b
            int r14 = r14.f36434d0
            int r14 = -r14
            p070d2.p.b(r3, r5, r14)
            int r14 = r2.f56540g
            p070d2.p.b(r1, r3, r14)
            return
        L1ac:
            boolean r0 = r10 instanceof p048c2.i
            if (r0 != 0) goto L37c
            c2.e r0 = r10.f36423W
            if (r0 == 0) goto L37c
            c2.d$a r0 = c2.d.a.CENTER
            c2.d r0 = r10.n(r0)
            c2.d r0 = r0.f36397f
            if (r0 != 0) goto L37c
            c2.e r0 = r14.f56560b
            c2.e r4 = r0.f36423W
            d2.n r4 = r4.f36435e
            d2.f r4 = r4.f56566h
            int r0 = r0.x()
            p070d2.p.b(r3, r4, r0)
            int r0 = r2.f56540g
            p070d2.p.b(r1, r3, r0)
            c2.e r14 = r14.f56560b
            boolean r0 = r14.f36406F
            if (r0 == 0) goto L37c
            int r14 = r14.f36434d0
            p070d2.p.b(r5, r3, r14)
            return
        L1de:
            if (r0 != 0) goto L237
            c2.e$b r0 = r14.f56562d
            c2.e$b r10 = c2.e.b.MATCH_CONSTRAINT
            if (r0 != r10) goto L237
            c2.e r0 = r14.f56560b
            int r10 = r0.f36464t
            if (r10 == r8) goto L217
            if (r10 == r9) goto L1ef
            goto L23a
        L1ef:
            boolean r0 = r0.D()
            if (r0 != 0) goto L23a
            c2.e r0 = r14.f56560b
            int r10 = r0.f36462s
            if (r10 != r9) goto L1fc
            goto L23a
        L1fc:
            d2.l r0 = r0.f36433d
            d2.g r0 = r0.f56563e
            java.util.ArrayList r10 = r2.l
            r10.add(r0)
            java.util.ArrayList r0 = r0.f56544k
            r0.add(r2)
            r2.f56535b = r4
            java.util.ArrayList r0 = r2.f56544k
            r0.add(r3)
            java.util.ArrayList r0 = r2.f56544k
            r0.add(r1)
            goto L23a
        L217:
            c2.e r0 = r0.f36423W
            if (r0 != 0) goto L21c
            goto L23a
        L21c:
            d2.n r0 = r0.f36435e
            d2.g r0 = r0.f56563e
            java.util.ArrayList r10 = r2.l
            r10.add(r0)
            java.util.ArrayList r0 = r0.f56544k
            r0.add(r2)
            r2.f56535b = r4
            java.util.ArrayList r0 = r2.f56544k
            r0.add(r3)
            java.util.ArrayList r0 = r2.f56544k
            r0.add(r1)
            goto L23a
        L237:
            r2.b(r14)
        L23a:
            c2.e r0 = r14.f56560b
            c2.d[] r10 = r0.f36419S
            r11 = r10[r8]
            c2.d r12 = r11.f36397f
            if (r12 == 0) goto L299
            r13 = r10[r9]
            c2.d r13 = r13.f36397f
            if (r13 == 0) goto L299
            boolean r0 = r0.D()
            if (r0 == 0) goto L26a
            c2.e r0 = r14.f56560b
            c2.d[] r0 = r0.f36419S
            r0 = r0[r8]
            int r0 = r0.e()
            r3.f56539f = r0
            c2.e r0 = r14.f56560b
            c2.d[] r0 = r0.f36419S
            r0 = r0[r9]
            int r0 = r0.e()
            int r0 = -r0
            r1.f56539f = r0
            goto L28c
        L26a:
            c2.e r0 = r14.f56560b
            c2.d[] r0 = r0.f36419S
            r0 = r0[r8]
            d2.f r0 = p070d2.p.h(r0)
            c2.e r1 = r14.f56560b
            c2.d[] r1 = r1.f36419S
            r1 = r1[r9]
            d2.f r1 = p070d2.p.h(r1)
            if (r0 == 0) goto L283
            r0.b(r14)
        L283:
            if (r1 == 0) goto L288
            r1.b(r14)
        L288:
            d2.p$b r0 = d2.p.b.CENTER
            r14.f56568j = r0
        L28c:
            c2.e r0 = r14.f56560b
            boolean r0 = r0.f36406F
            if (r0 == 0) goto L372
            d2.a r0 = r14.l
            r14.c(r5, r3, r4, r0)
            goto L372
        L299:
            r13 = 0
            if (r12 == 0) goto L2e7
            d2.f r0 = p070d2.p.h(r11)
            if (r0 == 0) goto L372
            c2.e r6 = r14.f56560b
            c2.d[] r6 = r6.f36419S
            r6 = r6[r8]
            int r6 = r6.e()
            p070d2.p.b(r3, r0, r6)
            r14.c(r1, r3, r4, r2)
            c2.e r0 = r14.f56560b
            boolean r0 = r0.f36406F
            if (r0 == 0) goto L2bd
            d2.a r0 = r14.l
            r14.c(r5, r3, r4, r0)
        L2bd:
            c2.e$b r0 = r14.f56562d
            c2.e$b r1 = c2.e.b.MATCH_CONSTRAINT
            if (r0 != r1) goto L372
            c2.e r0 = r14.f56560b
            float r3 = r0.f36426Z
            int r3 = (r3 > r13 ? 1 : (r3 == r13 ? 0 : -1))
            if (r3 <= 0) goto L372
            d2.l r0 = r0.f36433d
            c2.e$b r3 = r0.f56562d
            if (r3 != r1) goto L372
            d2.g r0 = r0.f56563e
            java.util.ArrayList r0 = r0.f56544k
            r0.add(r2)
            java.util.ArrayList r0 = r2.l
            c2.e r1 = r14.f56560b
            d2.l r1 = r1.f36433d
            d2.g r1 = r1.f56563e
            r0.add(r1)
            r2.f56534a = r14
            goto L372
        L2e7:
            r8 = r10[r9]
            c2.d r11 = r8.f36397f
            r12 = -1
            if (r11 == 0) goto L311
            d2.f r0 = p070d2.p.h(r8)
            if (r0 == 0) goto L372
            c2.e r6 = r14.f56560b
            c2.d[] r6 = r6.f36419S
            r6 = r6[r9]
            int r6 = r6.e()
            int r6 = -r6
            p070d2.p.b(r1, r0, r6)
            r14.c(r3, r1, r12, r2)
            c2.e r0 = r14.f56560b
            boolean r0 = r0.f36406F
            if (r0 == 0) goto L372
            d2.a r0 = r14.l
            r14.c(r5, r3, r4, r0)
            goto L372
        L311:
            r7 = r10[r7]
            c2.d r8 = r7.f36397f
            if (r8 == 0) goto L329
            d2.f r0 = p070d2.p.h(r7)
            if (r0 == 0) goto L372
            p070d2.p.b(r5, r0, r6)
            d2.a r0 = r14.l
            r14.c(r3, r5, r12, r0)
            r14.c(r1, r3, r4, r2)
            goto L372
        L329:
            boolean r6 = r0 instanceof p048c2.i
            if (r6 != 0) goto L372
            c2.e r6 = r0.f36423W
            if (r6 == 0) goto L372
            d2.n r6 = r6.f36435e
            d2.f r6 = r6.f56566h
            int r0 = r0.x()
            p070d2.p.b(r3, r6, r0)
            r14.c(r1, r3, r4, r2)
            c2.e r0 = r14.f56560b
            boolean r0 = r0.f36406F
            if (r0 == 0) goto L34a
            d2.a r0 = r14.l
            r14.c(r5, r3, r4, r0)
        L34a:
            c2.e$b r0 = r14.f56562d
            c2.e$b r1 = c2.e.b.MATCH_CONSTRAINT
            if (r0 != r1) goto L372
            c2.e r0 = r14.f56560b
            float r3 = r0.f36426Z
            int r3 = (r3 > r13 ? 1 : (r3 == r13 ? 0 : -1))
            if (r3 <= 0) goto L372
            d2.l r0 = r0.f36433d
            c2.e$b r3 = r0.f56562d
            if (r3 != r1) goto L372
            d2.g r0 = r0.f56563e
            java.util.ArrayList r0 = r0.f56544k
            r0.add(r2)
            java.util.ArrayList r0 = r2.l
            c2.e r1 = r14.f56560b
            d2.l r1 = r1.f36433d
            d2.g r1 = r1.f56563e
            r0.add(r1)
            r2.f56534a = r14
        L372:
            java.util.ArrayList r14 = r2.l
            int r14 = r14.size()
            if (r14 != 0) goto L37c
            r2.f56536c = r4
        L37c:
            return
    }

    @Override // p070d2.p
    public final void e() {
            r2 = this;
            d2.f r0 = r2.f56566h
            boolean r1 = r0.f56543j
            if (r1 == 0) goto Lc
            c2.e r2 = r2.f56560b
            int r0 = r0.f56540g
            r2.f36432c0 = r0
        Lc:
            return
    }

    @Override // p070d2.p
    public final void f() {
            r1 = this;
            r0 = 0
            r1.f56561c = r0
            d2.f r0 = r1.f56566h
            r0.c()
            d2.f r0 = r1.f56567i
            r0.c()
            d2.f r0 = r1.f56551k
            r0.c()
            d2.g r0 = r1.f56563e
            r0.c()
            r0 = 0
            r1.f56565g = r0
            return
    }

    @Override // p070d2.p
    public final boolean k() {
            r3 = this;
            c2.e$b r0 = r3.f56562d
            c2.e$b r1 = c2.e.b.MATCH_CONSTRAINT
            r2 = 1
            if (r0 != r1) goto L10
            c2.e r3 = r3.f56560b
            int r3 = r3.f36464t
            if (r3 != 0) goto Le
            return r2
        Le:
            r3 = 0
            return r3
        L10:
            return r2
    }

    public final void m() {
            r2 = this;
            r0 = 0
            r2.f56565g = r0
            d2.f r1 = r2.f56566h
            r1.c()
            r1.f56543j = r0
            d2.f r1 = r2.f56567i
            r1.c()
            r1.f56543j = r0
            d2.f r1 = r2.f56551k
            r1.c()
            r1.f56543j = r0
            d2.g r2 = r2.f56563e
            r2.f56543j = r0
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "VerticalRun "
            r0.<init>(r1)
            c2.e r2 = r2.f56560b
            java.lang.String r2 = r2.f36449l0
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
