package p070d2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l extends p070d2.p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f56547k = null;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f56548a = null;

        static {
                d2.p$b[] r0 = d2.p.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                d2.l.a.f56548a = r0
                d2.p$b r1 = d2.p.b.START     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = d2.l.a.f56548a     // Catch: java.lang.NoSuchFieldError -> L1d
                d2.p$b r1 = d2.p.b.END     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = d2.l.a.f56548a     // Catch: java.lang.NoSuchFieldError -> L28
                d2.p$b r1 = d2.p.b.CENTER     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                return
        }
    }

    static {
            r0 = 2
            int[] r0 = new int[r0]
            p070d2.l.f56547k = r0
            return
    }

    public static void m(int[] r2, int r3, int r4, int r5, int r6, float r7, int r8) {
            int r4 = r4 - r3
            int r6 = r6 - r5
            r3 = -1
            r5 = 0
            r0 = 1056964608(0x3f000000, float:0.5)
            r1 = 1
            if (r8 == r3) goto L20
            if (r8 == 0) goto L17
            if (r8 == r1) goto Le
            goto L35
        Le:
            float r3 = (float) r4
            float r3 = r3 * r7
            float r3 = r3 + r0
            int r3 = (int) r3
            r2[r5] = r4
            r2[r1] = r3
            return
        L17:
            float r3 = (float) r6
            float r3 = r3 * r7
            float r3 = r3 + r0
            int r3 = (int) r3
            r2[r5] = r3
            r2[r1] = r6
            return
        L20:
            float r3 = (float) r6
            float r3 = r3 * r7
            float r3 = r3 + r0
            int r3 = (int) r3
            float r8 = (float) r4
            float r8 = r8 / r7
            float r8 = r8 + r0
            int r7 = (int) r8
            if (r3 > r4) goto L2f
            r2[r5] = r3
            r2[r1] = r6
            return
        L2f:
            if (r7 > r6) goto L35
            r2[r5] = r4
            r2[r1] = r7
        L35:
            return
    }

    @Override // p070d2.p, p070d2.d
    public final void a(p070d2.d r23) {
            r22 = this;
            r0 = r22
            int[] r1 = d2.l.a.f56548a
            d2.p$b r2 = r0.f56568j
            int r2 = r2.ordinal()
            r1 = r1[r2]
            r2 = 0
            r3 = 3
            if (r1 == r3) goto L37e
            d2.g r1 = r0.f56563e
            boolean r4 = r1.f56543j
            d2.f r5 = r0.f56566h
            d2.f r6 = r0.f56567i
            r7 = 1056964608(0x3f000000, float:0.5)
            r8 = 1
            if (r4 != 0) goto L299
            c2.e$b r4 = r0.f56562d
            c2.e$b r9 = c2.e.b.MATCH_CONSTRAINT
            if (r4 != r9) goto L299
            c2.e r4 = r0.f56560b
            int r9 = r4.f36462s
            r10 = 2
            if (r9 == r10) goto L282
            if (r9 == r3) goto L2e
            goto L299
        L2e:
            int r9 = r4.f36464t
            r10 = -1
            if (r9 == 0) goto L67
            if (r9 != r3) goto L36
            goto L67
        L36:
            int r3 = r4.f36428a0
            if (r3 == r10) goto L58
            if (r3 == 0) goto L4d
            if (r3 == r8) goto L40
            r3 = r2
            goto L62
        L40:
            d2.n r3 = r4.f36435e
            d2.g r3 = r3.f56563e
            int r3 = r3.f56540g
            float r3 = (float) r3
            float r4 = r4.f36426Z
        L49:
            float r3 = r3 * r4
        L4a:
            float r3 = r3 + r7
            int r3 = (int) r3
            goto L62
        L4d:
            d2.n r3 = r4.f36435e
            d2.g r3 = r3.f56563e
            int r3 = r3.f56540g
            float r3 = (float) r3
            float r4 = r4.f36426Z
            float r3 = r3 / r4
            goto L4a
        L58:
            d2.n r3 = r4.f36435e
            d2.g r3 = r3.f56563e
            int r3 = r3.f56540g
            float r3 = (float) r3
            float r4 = r4.f36426Z
            goto L49
        L62:
            r1.d(r3)
            goto L299
        L67:
            d2.n r3 = r4.f36435e
            d2.f r9 = r3.f56566h
            d2.f r3 = r3.f56567i
            c2.d r11 = r4.f36411K
            c2.d r11 = r11.f36397f
            if (r11 == 0) goto L75
            r11 = r8
            goto L76
        L75:
            r11 = r2
        L76:
            c2.d r12 = r4.f36412L
            c2.d r12 = r12.f36397f
            if (r12 == 0) goto L7e
            r12 = r8
            goto L7f
        L7e:
            r12 = r2
        L7f:
            c2.d r13 = r4.f36413M
            c2.d r13 = r13.f36397f
            if (r13 == 0) goto L87
            r13 = r8
            goto L88
        L87:
            r13 = r2
        L88:
            c2.d r14 = r4.f36414N
            c2.d r14 = r14.f36397f
            if (r14 == 0) goto L90
            r14 = r8
            goto L91
        L90:
            r14 = r2
        L91:
            int r15 = r4.f36428a0
            if (r11 == 0) goto L19d
            if (r12 == 0) goto L19d
            if (r13 == 0) goto L19d
            if (r14 == 0) goto L19d
            float r4 = r4.f36426Z
            boolean r10 = r9.f56543j
            r21 = r15
            int[] r15 = p070d2.l.f56547k
            if (r10 == 0) goto Lf1
            boolean r10 = r3.f56543j
            if (r10 == 0) goto Lf1
            boolean r7 = r5.f56536c
            if (r7 == 0) goto L37d
            boolean r7 = r6.f56536c
            if (r7 != 0) goto Lb3
            goto L37d
        Lb3:
            java.util.ArrayList r7 = r5.l
            java.lang.Object r7 = r7.get(r2)
            d2.f r7 = (p070d2.f) r7
            int r7 = r7.f56540g
            int r5 = r5.f56539f
            int r16 = r7 + r5
            java.util.ArrayList r5 = r6.l
            java.lang.Object r5 = r5.get(r2)
            d2.f r5 = (p070d2.f) r5
            int r5 = r5.f56540g
            int r6 = r6.f56539f
            int r17 = r5 - r6
            int r5 = r9.f56540g
            int r6 = r9.f56539f
            int r18 = r5 + r6
            int r5 = r3.f56540g
            int r3 = r3.f56539f
            int r19 = r5 - r3
            r20 = r4
            m(r15, r16, r17, r18, r19, r20, r21)
            r2 = r15[r2]
            r1.d(r2)
            c2.e r0 = r0.f56560b
            d2.n r0 = r0.f36435e
            d2.g r0 = r0.f56563e
            r1 = r15[r8]
            r0.d(r1)
            return
        Lf1:
            r20 = r4
            boolean r4 = r5.f56543j
            java.util.ArrayList r10 = r9.l
            if (r4 == 0) goto L140
            boolean r4 = r6.f56543j
            if (r4 == 0) goto L140
            boolean r4 = r9.f56536c
            if (r4 == 0) goto L37d
            boolean r4 = r3.f56536c
            if (r4 != 0) goto L107
            goto L37d
        L107:
            int r4 = r5.f56540g
            int r11 = r5.f56539f
            int r16 = r4 + r11
            int r4 = r6.f56540g
            int r11 = r6.f56539f
            int r17 = r4 - r11
            java.lang.Object r4 = r10.get(r2)
            d2.f r4 = (p070d2.f) r4
            int r4 = r4.f56540g
            int r11 = r9.f56539f
            int r18 = r4 + r11
            java.util.ArrayList r4 = r3.l
            java.lang.Object r4 = r4.get(r2)
            d2.f r4 = (p070d2.f) r4
            int r4 = r4.f56540g
            int r11 = r3.f56539f
            int r19 = r4 - r11
            m(r15, r16, r17, r18, r19, r20, r21)
            r4 = r15[r2]
            r1.d(r4)
            c2.e r4 = r0.f56560b
            d2.n r4 = r4.f36435e
            d2.g r4 = r4.f56563e
            r11 = r15[r8]
            r4.d(r11)
        L140:
            boolean r4 = r5.f56536c
            if (r4 == 0) goto L37d
            boolean r4 = r6.f56536c
            if (r4 == 0) goto L37d
            boolean r4 = r9.f56536c
            if (r4 == 0) goto L37d
            boolean r4 = r3.f56536c
            if (r4 != 0) goto L152
            goto L37d
        L152:
            java.util.ArrayList r4 = r5.l
            java.lang.Object r4 = r4.get(r2)
            d2.f r4 = (p070d2.f) r4
            int r4 = r4.f56540g
            int r11 = r5.f56539f
            int r16 = r4 + r11
            java.util.ArrayList r4 = r6.l
            java.lang.Object r4 = r4.get(r2)
            d2.f r4 = (p070d2.f) r4
            int r4 = r4.f56540g
            int r11 = r6.f56539f
            int r17 = r4 - r11
            java.lang.Object r4 = r10.get(r2)
            d2.f r4 = (p070d2.f) r4
            int r4 = r4.f56540g
            int r9 = r9.f56539f
            int r18 = r4 + r9
            java.util.ArrayList r4 = r3.l
            java.lang.Object r4 = r4.get(r2)
            d2.f r4 = (p070d2.f) r4
            int r4 = r4.f56540g
            int r3 = r3.f56539f
            int r19 = r4 - r3
            m(r15, r16, r17, r18, r19, r20, r21)
            r3 = r15[r2]
            r1.d(r3)
            c2.e r3 = r0.f56560b
            d2.n r3 = r3.f36435e
            d2.g r3 = r3.f56563e
            r4 = r15[r8]
            r3.d(r4)
            goto L299
        L19d:
            if (r11 == 0) goto L211
            if (r13 == 0) goto L211
            boolean r3 = r5.f56536c
            if (r3 == 0) goto L37d
            boolean r3 = r6.f56536c
            if (r3 != 0) goto L1ab
            goto L37d
        L1ab:
            float r3 = r4.f36426Z
            java.util.ArrayList r4 = r5.l
            java.lang.Object r4 = r4.get(r2)
            d2.f r4 = (p070d2.f) r4
            int r4 = r4.f56540g
            int r9 = r5.f56539f
            int r4 = r4 + r9
            java.util.ArrayList r9 = r6.l
            java.lang.Object r9 = r9.get(r2)
            d2.f r9 = (p070d2.f) r9
            int r9 = r9.f56540g
            int r11 = r6.f56539f
            int r9 = r9 - r11
            if (r15 == r10) goto L1f0
            if (r15 == 0) goto L1f0
            if (r15 == r8) goto L1cf
            goto L299
        L1cf:
            int r9 = r9 - r4
            int r4 = r0.g(r9, r2)
            float r9 = (float) r4
            float r9 = r9 / r3
            float r9 = r9 + r7
            int r9 = (int) r9
            int r10 = r0.g(r9, r8)
            if (r9 == r10) goto L1e2
            float r4 = (float) r10
            float r4 = r4 * r3
            float r4 = r4 + r7
            int r4 = (int) r4
        L1e2:
            r1.d(r4)
            c2.e r3 = r0.f56560b
            d2.n r3 = r3.f36435e
            d2.g r3 = r3.f56563e
            r3.d(r10)
            goto L299
        L1f0:
            int r9 = r9 - r4
            int r4 = r0.g(r9, r2)
            float r9 = (float) r4
            float r9 = r9 * r3
            float r9 = r9 + r7
            int r9 = (int) r9
            int r10 = r0.g(r9, r8)
            if (r9 == r10) goto L203
            float r4 = (float) r10
            float r4 = r4 / r3
            float r4 = r4 + r7
            int r4 = (int) r4
        L203:
            r1.d(r4)
            c2.e r3 = r0.f56560b
            d2.n r3 = r3.f36435e
            d2.g r3 = r3.f56563e
            r3.d(r10)
            goto L299
        L211:
            if (r12 == 0) goto L299
            if (r14 == 0) goto L299
            boolean r11 = r9.f56536c
            if (r11 == 0) goto L37d
            boolean r11 = r3.f56536c
            if (r11 != 0) goto L21f
            goto L37d
        L21f:
            float r4 = r4.f36426Z
            java.util.ArrayList r11 = r9.l
            java.lang.Object r11 = r11.get(r2)
            d2.f r11 = (p070d2.f) r11
            int r11 = r11.f56540g
            int r9 = r9.f56539f
            int r11 = r11 + r9
            java.util.ArrayList r9 = r3.l
            java.lang.Object r9 = r9.get(r2)
            d2.f r9 = (p070d2.f) r9
            int r9 = r9.f56540g
            int r3 = r3.f56539f
            int r9 = r9 - r3
            if (r15 == r10) goto L262
            if (r15 == 0) goto L242
            if (r15 == r8) goto L262
            goto L299
        L242:
            int r9 = r9 - r11
            int r3 = r0.g(r9, r8)
            float r9 = (float) r3
            float r9 = r9 * r4
            float r9 = r9 + r7
            int r9 = (int) r9
            int r10 = r0.g(r9, r2)
            if (r9 == r10) goto L255
            float r3 = (float) r10
            float r3 = r3 / r4
            float r3 = r3 + r7
            int r3 = (int) r3
        L255:
            r1.d(r10)
            c2.e r4 = r0.f56560b
            d2.n r4 = r4.f36435e
            d2.g r4 = r4.f56563e
            r4.d(r3)
            goto L299
        L262:
            int r9 = r9 - r11
            int r3 = r0.g(r9, r8)
            float r9 = (float) r3
            float r9 = r9 / r4
            float r9 = r9 + r7
            int r9 = (int) r9
            int r10 = r0.g(r9, r2)
            if (r9 == r10) goto L275
            float r3 = (float) r10
            float r3 = r3 * r4
            float r3 = r3 + r7
            int r3 = (int) r3
        L275:
            r1.d(r10)
            c2.e r4 = r0.f56560b
            d2.n r4 = r4.f36435e
            d2.g r4 = r4.f56563e
            r4.d(r3)
            goto L299
        L282:
            c2.e r3 = r4.f36423W
            if (r3 == 0) goto L299
            d2.l r3 = r3.f36433d
            d2.g r3 = r3.f56563e
            boolean r9 = r3.f56543j
            if (r9 == 0) goto L299
            float r4 = r4.f36469x
            int r3 = r3.f56540g
            float r3 = (float) r3
            float r3 = r3 * r4
            float r3 = r3 + r7
            int r3 = (int) r3
            r1.d(r3)
        L299:
            boolean r3 = r5.f56536c
            if (r3 == 0) goto L37d
            boolean r3 = r6.f56536c
            if (r3 != 0) goto L2a3
            goto L37d
        L2a3:
            boolean r3 = r5.f56543j
            if (r3 == 0) goto L2b1
            boolean r3 = r6.f56543j
            if (r3 == 0) goto L2b1
            boolean r3 = r1.f56543j
            if (r3 == 0) goto L2b1
            goto L37d
        L2b1:
            boolean r3 = r1.f56543j
            if (r3 != 0) goto L2ed
            c2.e$b r3 = r0.f56562d
            c2.e$b r4 = c2.e.b.MATCH_CONSTRAINT
            if (r3 != r4) goto L2ed
            c2.e r3 = r0.f56560b
            int r4 = r3.f36462s
            if (r4 != 0) goto L2ed
            boolean r3 = r3.C()
            if (r3 != 0) goto L2ed
            java.util.ArrayList r0 = r5.l
            java.lang.Object r0 = r0.get(r2)
            d2.f r0 = (p070d2.f) r0
            java.util.ArrayList r3 = r6.l
            java.lang.Object r2 = r3.get(r2)
            d2.f r2 = (p070d2.f) r2
            int r0 = r0.f56540g
            int r3 = r5.f56539f
            int r0 = r0 + r3
            int r2 = r2.f56540g
            int r3 = r6.f56539f
            int r2 = r2 + r3
            int r3 = r2 - r0
            r5.d(r0)
            r6.d(r2)
            r1.d(r3)
            return
        L2ed:
            boolean r3 = r1.f56543j
            if (r3 != 0) goto L33f
            c2.e$b r3 = r0.f56562d
            c2.e$b r4 = c2.e.b.MATCH_CONSTRAINT
            if (r3 != r4) goto L33f
            int r3 = r0.f56559a
            if (r3 != r8) goto L33f
            java.util.ArrayList r3 = r5.l
            int r3 = r3.size()
            if (r3 <= 0) goto L33f
            java.util.ArrayList r3 = r6.l
            int r3 = r3.size()
            if (r3 <= 0) goto L33f
            java.util.ArrayList r3 = r5.l
            java.lang.Object r3 = r3.get(r2)
            d2.f r3 = (p070d2.f) r3
            java.util.ArrayList r4 = r6.l
            java.lang.Object r4 = r4.get(r2)
            d2.f r4 = (p070d2.f) r4
            int r3 = r3.f56540g
            int r8 = r5.f56539f
            int r3 = r3 + r8
            int r4 = r4.f56540g
            int r8 = r6.f56539f
            int r4 = r4 + r8
            int r4 = r4 - r3
            int r3 = r1.f56545m
            int r3 = java.lang.Math.min(r4, r3)
            c2.e r4 = r0.f56560b
            int r8 = r4.w
            int r4 = r4.f36468v
            int r3 = java.lang.Math.max(r4, r3)
            if (r8 <= 0) goto L33c
            int r3 = java.lang.Math.min(r8, r3)
        L33c:
            r1.d(r3)
        L33f:
            boolean r3 = r1.f56543j
            if (r3 != 0) goto L344
            goto L37d
        L344:
            java.util.ArrayList r3 = r5.l
            java.lang.Object r3 = r3.get(r2)
            d2.f r3 = (p070d2.f) r3
            java.util.ArrayList r4 = r6.l
            java.lang.Object r2 = r4.get(r2)
            d2.f r2 = (p070d2.f) r2
            int r4 = r3.f56540g
            int r8 = r5.f56539f
            int r8 = r8 + r4
            int r9 = r2.f56540g
            int r10 = r6.f56539f
            int r10 = r10 + r9
            c2.e r0 = r0.f56560b
            float r0 = r0.f36440g0
            if (r3 != r2) goto L366
            r0 = r7
            goto L368
        L366:
            r4 = r8
            r9 = r10
        L368:
            int r9 = r9 - r4
            int r2 = r1.f56540g
            int r9 = r9 - r2
            float r2 = (float) r4
            float r2 = r2 + r7
            float r3 = (float) r9
            float r3 = r3 * r0
            float r3 = r3 + r2
            int r0 = (int) r3
            r5.d(r0)
            int r0 = r5.f56540g
            int r1 = r1.f56540g
            int r0 = r0 + r1
            r6.d(r0)
        L37d:
            return
        L37e:
            c2.e r1 = r0.f56560b
            c2.d r3 = r1.f36411K
            c2.d r1 = r1.f36413M
            r0.l(r3, r1, r2)
            return
    }

    @Override // p070d2.p
    public final void d() {
            r10 = this;
            c2.e r0 = r10.f56560b
            boolean r1 = r0.f36427a
            d2.g r2 = r10.f56563e
            if (r1 == 0) goto Lf
            int r0 = r0.v()
            r2.d(r0)
        Lf:
            boolean r0 = r2.f56543j
            d2.f r1 = r10.f56567i
            d2.f r3 = r10.f56566h
            r4 = 0
            if (r0 != 0) goto L7b
            c2.e r0 = r10.f56560b
            c2.e$b[] r5 = r0.f36422V
            r5 = r5[r4]
            r10.f56562d = r5
            c2.e$b r6 = c2.e.b.MATCH_CONSTRAINT
            if (r5 == r6) goto Laf
            c2.e$b r6 = c2.e.b.MATCH_PARENT
            if (r5 != r6) goto L6f
            c2.e r7 = r0.f36423W
            if (r7 == 0) goto L6f
            c2.e$b[] r8 = r7.f36422V
            r8 = r8[r4]
            c2.e$b r9 = c2.e.b.FIXED
            if (r8 == r9) goto L36
            if (r8 != r6) goto L6f
        L36:
            int r0 = r7.v()
            c2.e r4 = r10.f56560b
            c2.d r4 = r4.f36411K
            int r4 = r4.e()
            int r0 = r0 - r4
            c2.e r4 = r10.f56560b
            c2.d r4 = r4.f36413M
            int r4 = r4.e()
            int r0 = r0 - r4
            d2.l r4 = r7.f36433d
            d2.f r4 = r4.f56566h
            c2.e r5 = r10.f56560b
            c2.d r5 = r5.f36411K
            int r5 = r5.e()
            p070d2.p.b(r3, r4, r5)
            d2.l r3 = r7.f36433d
            d2.f r3 = r3.f56567i
            c2.e r10 = r10.f56560b
            c2.d r10 = r10.f36413M
            int r10 = r10.e()
            int r10 = -r10
            p070d2.p.b(r1, r3, r10)
            r2.d(r0)
            return
        L6f:
            c2.e$b r6 = c2.e.b.FIXED
            if (r5 != r6) goto Laf
            int r0 = r0.v()
            r2.d(r0)
            goto Laf
        L7b:
            c2.e$b r0 = r10.f56562d
            c2.e$b r5 = c2.e.b.MATCH_PARENT
            if (r0 != r5) goto Laf
            c2.e r0 = r10.f56560b
            c2.e r6 = r0.f36423W
            if (r6 == 0) goto Laf
            c2.e$b[] r7 = r6.f36422V
            r7 = r7[r4]
            c2.e$b r8 = c2.e.b.FIXED
            if (r7 == r8) goto L91
            if (r7 != r5) goto Laf
        L91:
            d2.l r2 = r6.f36433d
            d2.f r2 = r2.f56566h
            c2.d r0 = r0.f36411K
            int r0 = r0.e()
            p070d2.p.b(r3, r2, r0)
            d2.l r0 = r6.f36433d
            d2.f r0 = r0.f56567i
            c2.e r10 = r10.f56560b
            c2.d r10 = r10.f36413M
            int r10 = r10.e()
            int r10 = -r10
            p070d2.p.b(r1, r0, r10)
            return
        Laf:
            boolean r0 = r2.f56543j
            r5 = 1
            if (r0 == 0) goto L183
            c2.e r0 = r10.f56560b
            boolean r6 = r0.f36427a
            if (r6 == 0) goto L183
            c2.d[] r6 = r0.f36419S
            r7 = r6[r4]
            c2.d r8 = r7.f36397f
            if (r8 == 0) goto L120
            r9 = r6[r5]
            c2.d r9 = r9.f36397f
            if (r9 == 0) goto L120
            boolean r0 = r0.C()
            if (r0 == 0) goto Le8
            c2.e r0 = r10.f56560b
            c2.d[] r0 = r0.f36419S
            r0 = r0[r4]
            int r0 = r0.e()
            r3.f56539f = r0
            c2.e r10 = r10.f56560b
            c2.d[] r10 = r10.f36419S
            r10 = r10[r5]
            int r10 = r10.e()
            int r10 = -r10
            r1.f56539f = r10
            return
        Le8:
            c2.e r0 = r10.f56560b
            c2.d[] r0 = r0.f36419S
            r0 = r0[r4]
            d2.f r0 = p070d2.p.h(r0)
            if (r0 == 0) goto L101
            c2.e r2 = r10.f56560b
            c2.d[] r2 = r2.f36419S
            r2 = r2[r4]
            int r2 = r2.e()
            p070d2.p.b(r3, r0, r2)
        L101:
            c2.e r0 = r10.f56560b
            c2.d[] r0 = r0.f36419S
            r0 = r0[r5]
            d2.f r0 = p070d2.p.h(r0)
            if (r0 == 0) goto L11b
            c2.e r10 = r10.f56560b
            c2.d[] r10 = r10.f36419S
            r10 = r10[r5]
            int r10 = r10.e()
            int r10 = -r10
            p070d2.p.b(r1, r0, r10)
        L11b:
            r3.f56535b = r5
            r1.f56535b = r5
            return
        L120:
            if (r8 == 0) goto L13b
            d2.f r0 = p070d2.p.h(r7)
            if (r0 == 0) goto L31d
            c2.e r10 = r10.f56560b
            c2.d[] r10 = r10.f36419S
            r10 = r10[r4]
            int r10 = r10.e()
            p070d2.p.b(r3, r0, r10)
            int r10 = r2.f56540g
            p070d2.p.b(r1, r3, r10)
            return
        L13b:
            r4 = r6[r5]
            c2.d r6 = r4.f36397f
            if (r6 == 0) goto L15c
            d2.f r0 = p070d2.p.h(r4)
            if (r0 == 0) goto L31d
            c2.e r10 = r10.f56560b
            c2.d[] r10 = r10.f36419S
            r10 = r10[r5]
            int r10 = r10.e()
            int r10 = -r10
            p070d2.p.b(r1, r0, r10)
            int r10 = r2.f56540g
            int r10 = -r10
            p070d2.p.b(r3, r1, r10)
            return
        L15c:
            boolean r4 = r0 instanceof p048c2.i
            if (r4 != 0) goto L31d
            c2.e r4 = r0.f36423W
            if (r4 == 0) goto L31d
            c2.d$a r4 = c2.d.a.CENTER
            c2.d r0 = r0.n(r4)
            c2.d r0 = r0.f36397f
            if (r0 != 0) goto L31d
            c2.e r10 = r10.f56560b
            c2.e r0 = r10.f36423W
            d2.l r0 = r0.f36433d
            d2.f r0 = r0.f56566h
            int r10 = r10.w()
            p070d2.p.b(r3, r0, r10)
            int r10 = r2.f56540g
            p070d2.p.b(r1, r3, r10)
            return
        L183:
            c2.e$b r0 = r10.f56562d
            c2.e$b r6 = c2.e.b.MATCH_CONSTRAINT
            if (r0 != r6) goto L27c
            c2.e r0 = r10.f56560b
            int r6 = r0.f36462s
            r7 = 2
            if (r6 == r7) goto L25d
            r7 = 3
            if (r6 == r7) goto L195
            goto L27c
        L195:
            int r6 = r0.f36464t
            if (r6 != r7) goto L222
            r3.f56534a = r10
            r1.f56534a = r10
            d2.n r6 = r0.f36435e
            d2.f r7 = r6.f56566h
            r7.f56534a = r10
            d2.f r6 = r6.f56567i
            r6.f56534a = r10
            r2.f56534a = r10
            boolean r0 = r0.D()
            if (r0 == 0) goto L1f7
            java.util.ArrayList r0 = r2.l
            c2.e r6 = r10.f56560b
            d2.n r6 = r6.f36435e
            d2.g r6 = r6.f56563e
            r0.add(r6)
            c2.e r0 = r10.f56560b
            d2.n r0 = r0.f36435e
            d2.g r0 = r0.f56563e
            java.util.ArrayList r0 = r0.f56544k
            r0.add(r2)
            c2.e r0 = r10.f56560b
            d2.n r0 = r0.f36435e
            d2.g r6 = r0.f56563e
            r6.f56534a = r10
            java.util.ArrayList r6 = r2.l
            d2.f r0 = r0.f56566h
            r6.add(r0)
            java.util.ArrayList r0 = r2.l
            c2.e r6 = r10.f56560b
            d2.n r6 = r6.f36435e
            d2.f r6 = r6.f56567i
            r0.add(r6)
            c2.e r0 = r10.f56560b
            d2.n r0 = r0.f36435e
            d2.f r0 = r0.f56566h
            java.util.ArrayList r0 = r0.f56544k
            r0.add(r2)
            c2.e r0 = r10.f56560b
            d2.n r0 = r0.f36435e
            d2.f r0 = r0.f56567i
            java.util.ArrayList r0 = r0.f56544k
            r0.add(r2)
            goto L27c
        L1f7:
            c2.e r0 = r10.f56560b
            boolean r0 = r0.C()
            if (r0 == 0) goto L216
            c2.e r0 = r10.f56560b
            d2.n r0 = r0.f36435e
            d2.g r0 = r0.f56563e
            java.util.ArrayList r0 = r0.l
            r0.add(r2)
            java.util.ArrayList r0 = r2.f56544k
            c2.e r6 = r10.f56560b
            d2.n r6 = r6.f36435e
            d2.g r6 = r6.f56563e
            r0.add(r6)
            goto L27c
        L216:
            c2.e r0 = r10.f56560b
            d2.n r0 = r0.f36435e
            d2.g r0 = r0.f56563e
            java.util.ArrayList r0 = r0.l
            r0.add(r2)
            goto L27c
        L222:
            d2.n r0 = r0.f36435e
            d2.g r0 = r0.f56563e
            java.util.ArrayList r6 = r2.l
            r6.add(r0)
            java.util.ArrayList r0 = r0.f56544k
            r0.add(r2)
            c2.e r0 = r10.f56560b
            d2.n r0 = r0.f36435e
            d2.f r0 = r0.f56566h
            java.util.ArrayList r0 = r0.f56544k
            r0.add(r2)
            c2.e r0 = r10.f56560b
            d2.n r0 = r0.f36435e
            d2.f r0 = r0.f56567i
            java.util.ArrayList r0 = r0.f56544k
            r0.add(r2)
            r2.f56535b = r5
            java.util.ArrayList r0 = r2.f56544k
            r0.add(r3)
            java.util.ArrayList r0 = r2.f56544k
            r0.add(r1)
            java.util.ArrayList r0 = r3.l
            r0.add(r2)
            java.util.ArrayList r0 = r1.l
            r0.add(r2)
            goto L27c
        L25d:
            c2.e r0 = r0.f36423W
            if (r0 != 0) goto L262
            goto L27c
        L262:
            d2.n r0 = r0.f36435e
            d2.g r0 = r0.f56563e
            java.util.ArrayList r6 = r2.l
            r6.add(r0)
            java.util.ArrayList r0 = r0.f56544k
            r0.add(r2)
            r2.f56535b = r5
            java.util.ArrayList r0 = r2.f56544k
            r0.add(r3)
            java.util.ArrayList r0 = r2.f56544k
            r0.add(r1)
        L27c:
            c2.e r0 = r10.f56560b
            c2.d[] r6 = r0.f36419S
            r7 = r6[r4]
            c2.d r8 = r7.f36397f
            if (r8 == 0) goto L2cf
            r9 = r6[r5]
            c2.d r9 = r9.f36397f
            if (r9 == 0) goto L2cf
            boolean r0 = r0.C()
            if (r0 == 0) goto L2ac
            c2.e r0 = r10.f56560b
            c2.d[] r0 = r0.f36419S
            r0 = r0[r4]
            int r0 = r0.e()
            r3.f56539f = r0
            c2.e r10 = r10.f56560b
            c2.d[] r10 = r10.f36419S
            r10 = r10[r5]
            int r10 = r10.e()
            int r10 = -r10
            r1.f56539f = r10
            return
        L2ac:
            c2.e r0 = r10.f56560b
            c2.d[] r0 = r0.f36419S
            r0 = r0[r4]
            d2.f r0 = p070d2.p.h(r0)
            c2.e r1 = r10.f56560b
            c2.d[] r1 = r1.f36419S
            r1 = r1[r5]
            d2.f r1 = p070d2.p.h(r1)
            if (r0 == 0) goto L2c5
            r0.b(r10)
        L2c5:
            if (r1 == 0) goto L2ca
            r1.b(r10)
        L2ca:
            d2.p$b r0 = d2.p.b.CENTER
            r10.f56568j = r0
            return
        L2cf:
            if (r8 == 0) goto L2e8
            d2.f r0 = p070d2.p.h(r7)
            if (r0 == 0) goto L31d
            c2.e r6 = r10.f56560b
            c2.d[] r6 = r6.f36419S
            r4 = r6[r4]
            int r4 = r4.e()
            p070d2.p.b(r3, r0, r4)
            r10.c(r1, r3, r5, r2)
            return
        L2e8:
            r4 = r6[r5]
            c2.d r6 = r4.f36397f
            if (r6 == 0) goto L307
            d2.f r0 = p070d2.p.h(r4)
            if (r0 == 0) goto L31d
            c2.e r4 = r10.f56560b
            c2.d[] r4 = r4.f36419S
            r4 = r4[r5]
            int r4 = r4.e()
            int r4 = -r4
            p070d2.p.b(r1, r0, r4)
            r0 = -1
            r10.c(r3, r1, r0, r2)
            return
        L307:
            boolean r4 = r0 instanceof p048c2.i
            if (r4 != 0) goto L31d
            c2.e r4 = r0.f36423W
            if (r4 == 0) goto L31d
            d2.l r4 = r4.f36433d
            d2.f r4 = r4.f56566h
            int r0 = r0.w()
            p070d2.p.b(r3, r4, r0)
            r10.c(r1, r3, r5, r2)
        L31d:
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
            r2.f36430b0 = r0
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
            int r3 = r3.f36462s
            if (r3 != 0) goto Le
            return r2
        Le:
            r3 = 0
            return r3
        L10:
            return r2
    }

    public final void n() {
            r2 = this;
            r0 = 0
            r2.f56565g = r0
            d2.f r1 = r2.f56566h
            r1.c()
            r1.f56543j = r0
            d2.f r1 = r2.f56567i
            r1.c()
            r1.f56543j = r0
            d2.g r2 = r2.f56563e
            r2.f56543j = r0
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "HorizontalRun "
            r0.<init>(r1)
            c2.e r2 = r2.f56560b
            java.lang.String r2 = r2.f36449l0
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
