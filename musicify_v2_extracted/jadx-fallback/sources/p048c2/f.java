package p048c2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f extends p048c2.n {

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public boolean f36473A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public V1.d f36474B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public int f36475C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public int f36476D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public int f36477E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public int f36478F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public p048c2.c[] f36479G0;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public p048c2.c[] f36480H0;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public int f36481I0;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public boolean f36482J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public boolean f36483K0;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public java.lang.ref.WeakReference<p048c2.d> f36484L0;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    public java.lang.ref.WeakReference<p048c2.d> f36485M0;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    public java.lang.ref.WeakReference<p048c2.d> f36486N0;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public java.lang.ref.WeakReference<p048c2.d> f36487O0;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    public java.util.HashSet<p048c2.e> f36488P0;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    public d2.b.a f36489Q0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public p070d2.b f36490w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public p070d2.e f36491x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public int f36492y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public p070d2.b.InterfaceC0658b f36493z0;

    public f() {
            r4 = this;
            r4.<init>()
            d2.b r0 = new d2.b
            r0.<init>(r4)
            r4.f36490w0 = r0
            d2.e r0 = new d2.e
            r0.<init>(r4)
            r4.f36491x0 = r0
            r0 = 0
            r4.f36493z0 = r0
            r1 = 0
            r4.f36473A0 = r1
            V1.d r2 = new V1.d
            r2.<init>()
            r4.f36474B0 = r2
            r4.f36477E0 = r1
            r4.f36478F0 = r1
            r2 = 4
            c2.c[] r3 = new p048c2.c[r2]
            r4.f36479G0 = r3
            c2.c[] r2 = new p048c2.c[r2]
            r4.f36480H0 = r2
            r2 = 257(0x101, float:3.6E-43)
            r4.f36481I0 = r2
            r4.f36482J0 = r1
            r4.f36483K0 = r1
            r4.f36484L0 = r0
            r4.f36485M0 = r0
            r4.f36486N0 = r0
            r4.f36487O0 = r0
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r4.f36488P0 = r0
            d2.b$a r0 = new d2.b$a
            r0.<init>()
            r4.f36489Q0 = r0
            return
    }

    public static void e0(p048c2.e r8, p070d2.b.InterfaceC0658b r9, d2.b.a r10) {
            if (r9 != 0) goto L3
            return
        L3:
            int r0 = r8.f36446j0
            r1 = 8
            r2 = 0
            if (r0 == r1) goto L11f
            boolean r0 = r8 instanceof p048c2.h
            if (r0 != 0) goto L11f
            boolean r0 = r8 instanceof p048c2.a
            if (r0 == 0) goto L14
            goto L11f
        L14:
            c2.e$b[] r0 = r8.f36422V
            r1 = r0[r2]
            r10.f56515a = r1
            r1 = 1
            r0 = r0[r1]
            r10.f56516b = r0
            int r0 = r8.v()
            r10.f56517c = r0
            int r0 = r8.p()
            r10.f56518d = r0
            r10.f56523i = r2
            r10.f56524j = r2
            c2.e$b r0 = r10.f56515a
            c2.e$b r3 = c2.e.b.MATCH_CONSTRAINT
            if (r0 != r3) goto L37
            r0 = r1
            goto L38
        L37:
            r0 = r2
        L38:
            c2.e$b r4 = r10.f56516b
            if (r4 != r3) goto L3e
            r3 = r1
            goto L3f
        L3e:
            r3 = r2
        L3f:
            r4 = 0
            if (r0 == 0) goto L4a
            float r5 = r8.f36426Z
            int r5 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            if (r5 <= 0) goto L4a
            r5 = r1
            goto L4b
        L4a:
            r5 = r2
        L4b:
            if (r3 == 0) goto L55
            float r6 = r8.f36426Z
            int r4 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r4 <= 0) goto L55
            r4 = r1
            goto L56
        L55:
            r4 = r2
        L56:
            if (r0 == 0) goto L73
            boolean r6 = r8.y(r2)
            if (r6 == 0) goto L73
            int r6 = r8.f36462s
            if (r6 != 0) goto L73
            if (r5 != 0) goto L73
            c2.e$b r0 = c2.e.b.WRAP_CONTENT
            r10.f56515a = r0
            if (r3 == 0) goto L72
            int r0 = r8.f36464t
            if (r0 != 0) goto L72
            c2.e$b r0 = c2.e.b.FIXED
            r10.f56515a = r0
        L72:
            r0 = r2
        L73:
            if (r3 == 0) goto L90
            boolean r6 = r8.y(r1)
            if (r6 == 0) goto L90
            int r6 = r8.f36464t
            if (r6 != 0) goto L90
            if (r4 != 0) goto L90
            c2.e$b r3 = c2.e.b.WRAP_CONTENT
            r10.f56516b = r3
            if (r0 == 0) goto L8f
            int r3 = r8.f36462s
            if (r3 != 0) goto L8f
            c2.e$b r3 = c2.e.b.FIXED
            r10.f56516b = r3
        L8f:
            r3 = r2
        L90:
            boolean r6 = r8.F()
            if (r6 == 0) goto L9b
            c2.e$b r0 = c2.e.b.FIXED
            r10.f56515a = r0
            r0 = r2
        L9b:
            boolean r6 = r8.G()
            if (r6 == 0) goto La6
            c2.e$b r3 = c2.e.b.FIXED
            r10.f56516b = r3
            r3 = r2
        La6:
            int[] r6 = r8.f36466u
            r7 = 4
            if (r5 == 0) goto Ld1
            r5 = r6[r2]
            if (r5 != r7) goto Lb4
            c2.e$b r3 = c2.e.b.FIXED
            r10.f56515a = r3
            goto Ld1
        Lb4:
            if (r3 != 0) goto Ld1
            c2.e$b r3 = r10.f56516b
            c2.e$b r5 = c2.e.b.FIXED
            if (r3 != r5) goto Lbf
            int r3 = r10.f56518d
            goto Lc8
        Lbf:
            c2.e$b r3 = c2.e.b.WRAP_CONTENT
            r10.f56515a = r3
            r9.b(r8, r10)
            int r3 = r10.f56520f
        Lc8:
            r10.f56515a = r5
            float r5 = r8.f36426Z
            float r3 = (float) r3
            float r5 = r5 * r3
            int r3 = (int) r5
            r10.f56517c = r3
        Ld1:
            if (r4 == 0) goto L106
            r1 = r6[r1]
            if (r1 != r7) goto Ldc
            c2.e$b r0 = c2.e.b.FIXED
            r10.f56516b = r0
            goto L106
        Ldc:
            if (r0 != 0) goto L106
            c2.e$b r0 = r10.f56515a
            c2.e$b r1 = c2.e.b.FIXED
            if (r0 != r1) goto Le7
            int r0 = r10.f56517c
            goto Lf0
        Le7:
            c2.e$b r0 = c2.e.b.WRAP_CONTENT
            r10.f56516b = r0
            r9.b(r8, r10)
            int r0 = r10.f56519e
        Lf0:
            r10.f56516b = r1
            int r1 = r8.f36428a0
            r3 = -1
            if (r1 != r3) goto Lff
            float r0 = (float) r0
            float r1 = r8.f36426Z
            float r0 = r0 / r1
            int r0 = (int) r0
            r10.f56518d = r0
            goto L106
        Lff:
            float r1 = r8.f36426Z
            float r0 = (float) r0
            float r1 = r1 * r0
            int r0 = (int) r1
            r10.f56518d = r0
        L106:
            r9.b(r8, r10)
            int r9 = r10.f56519e
            r8.W(r9)
            int r9 = r10.f56520f
            r8.R(r9)
            boolean r9 = r10.f56522h
            r8.f36406F = r9
            int r9 = r10.f56521g
            r8.N(r9)
            r10.f56524j = r2
            return
        L11f:
            r10.f56519e = r2
            r10.f56520f = r2
            return
    }

    @Override // p048c2.n, p048c2.e
    public final void H() {
            r1 = this;
            V1.d r0 = r1.f36474B0
            r0.t()
            r0 = 0
            r1.f36475C0 = r0
            r1.f36476D0 = r0
            super.H()
            return
    }

    @Override // p048c2.e
    public final void X(boolean r4, boolean r5) {
            r3 = this;
            super.X(r4, r5)
            java.util.ArrayList<c2.e> r0 = r3.f36557v0
            int r0 = r0.size()
            r1 = 0
        La:
            if (r1 >= r0) goto L1a
            java.util.ArrayList<c2.e> r2 = r3.f36557v0
            java.lang.Object r2 = r2.get(r1)
            c2.e r2 = (p048c2.e) r2
            r2.X(r4, r5)
            int r1 = r1 + 1
            goto La
        L1a:
            return
    }

    @Override // p048c2.n
    public final void Z() {
            r29 = this;
            r1 = r29
            r2 = 0
            r1.f36430b0 = r2
            r1.f36432c0 = r2
            r1.f36482J0 = r2
            r1.f36483K0 = r2
            java.util.ArrayList<c2.e> r0 = r1.f36557v0
            int r3 = r0.size()
            int r0 = r1.v()
            int r0 = java.lang.Math.max(r2, r0)
            int r4 = r1.p()
            int r4 = java.lang.Math.max(r2, r4)
            c2.e$b[] r5 = r1.f36422V
            r6 = 1
            r7 = r5[r6]
            r5 = r5[r2]
            int r8 = r1.f36492y0
            c2.d r9 = r1.f36412L
            c2.d r10 = r1.f36411K
            if (r8 != 0) goto L25a
            int r8 = r1.f36481I0
            boolean r8 = p048c2.k.b(r8, r6)
            if (r8 == 0) goto L25a
            d2.b$b r8 = r1.f36493z0
            c2.e$b[] r12 = r1.f36422V
            r13 = r12[r2]
            r12 = r12[r6]
            r1.J()
            java.util.ArrayList<c2.e> r14 = r1.f36557v0
            int r15 = r14.size()
            r11 = r2
        L4a:
            if (r11 >= r15) goto L58
            java.lang.Object r16 = r14.get(r11)
            c2.e r16 = (p048c2.e) r16
            r16.J()
            int r11 = r11 + 1
            goto L4a
        L58:
            boolean r11 = r1.f36473A0
            c2.e$b r6 = c2.e.b.FIXED
            if (r13 != r6) goto L66
            int r6 = r1.v()
            r1.P(r2, r6)
            goto L6b
        L66:
            r10.l(r2)
            r1.f36430b0 = r2
        L6b:
            r6 = r2
            r13 = r6
            r17 = r13
        L6f:
            r18 = 1056964608(0x3f000000, float:0.5)
            if (r13 >= r15) goto Ld7
            java.lang.Object r19 = r14.get(r13)
            r2 = r19
            c2.e r2 = (p048c2.e) r2
            r19 = r6
            boolean r6 = r2 instanceof p048c2.h
            if (r6 == 0) goto Lc1
            c2.h r2 = (p048c2.h) r2
            int r6 = r2.f36541z0
            r21 = r13
            r13 = 1
            if (r6 != r13) goto Lbe
            int r6 = r2.f36538w0
            r13 = -1
            if (r6 == r13) goto L93
            r2.Z(r6)
            goto Lbc
        L93:
            int r6 = r2.f36539x0
            if (r6 == r13) goto La8
            boolean r6 = r1.F()
            if (r6 == 0) goto La8
            int r6 = r1.v()
            int r13 = r2.f36539x0
            int r6 = r6 - r13
            r2.Z(r6)
            goto Lbc
        La8:
            boolean r6 = r1.F()
            if (r6 == 0) goto Lbc
            float r6 = r2.f36537v0
            int r13 = r1.v()
            float r13 = (float) r13
            float r6 = r6 * r13
            float r6 = r6 + r18
            int r6 = (int) r6
            r2.Z(r6)
        Lbc:
            r19 = 1
        Lbe:
            r6 = r19
            goto Ld3
        Lc1:
            r21 = r13
            boolean r6 = r2 instanceof p048c2.a
            if (r6 == 0) goto Lbe
            c2.a r2 = (p048c2.a) r2
            int r2 = r2.b0()
            if (r2 != 0) goto Lbe
            r6 = r19
            r17 = 1
        Ld3:
            int r13 = r21 + 1
            r2 = 0
            goto L6f
        Ld7:
            r19 = r6
            if (r19 == 0) goto Lff
            r2 = 0
        Ldc:
            if (r2 >= r15) goto Lff
            java.lang.Object r6 = r14.get(r2)
            c2.e r6 = (p048c2.e) r6
            boolean r13 = r6 instanceof p048c2.h
            if (r13 == 0) goto Lf8
            c2.h r6 = (p048c2.h) r6
            int r13 = r6.f36541z0
            r19 = r2
            r2 = 1
            if (r13 != r2) goto Lf6
            r2 = 0
            p070d2.h.b(r2, r6, r8, r11)
            goto Lfb
        Lf6:
            r2 = 0
            goto Lfb
        Lf8:
            r19 = r2
            goto Lf6
        Lfb:
            int r6 = r19 + 1
            r2 = r6
            goto Ldc
        Lff:
            r2 = 0
            p070d2.h.b(r2, r1, r8, r11)
            if (r17 == 0) goto L127
            r2 = 0
        L106:
            if (r2 >= r15) goto L127
            java.lang.Object r6 = r14.get(r2)
            c2.e r6 = (p048c2.e) r6
            boolean r13 = r6 instanceof p048c2.a
            if (r13 == 0) goto L124
            c2.a r6 = (p048c2.a) r6
            int r13 = r6.b0()
            if (r13 != 0) goto L124
            boolean r13 = r6.a0()
            if (r13 == 0) goto L124
            r13 = 1
            p070d2.h.b(r13, r6, r8, r11)
        L124:
            int r2 = r2 + 1
            goto L106
        L127:
            c2.e$b r2 = c2.e.b.FIXED
            if (r12 != r2) goto L134
            int r2 = r1.p()
            r6 = 0
            r1.Q(r6, r2)
            goto L13a
        L134:
            r6 = 0
            r9.l(r6)
            r1.f36432c0 = r6
        L13a:
            r2 = 0
            r6 = 0
            r12 = 0
        L13d:
            if (r2 >= r15) goto L196
            java.lang.Object r13 = r14.get(r2)
            c2.e r13 = (p048c2.e) r13
            r17 = r2
            boolean r2 = r13 instanceof p048c2.h
            if (r2 == 0) goto L185
            c2.h r13 = (p048c2.h) r13
            int r2 = r13.f36541z0
            if (r2 != 0) goto L193
            int r2 = r13.f36538w0
            r6 = -1
            if (r2 == r6) goto L15a
            r13.Z(r2)
            goto L183
        L15a:
            int r2 = r13.f36539x0
            if (r2 == r6) goto L16f
            boolean r2 = r1.G()
            if (r2 == 0) goto L16f
            int r2 = r1.p()
            int r6 = r13.f36539x0
            int r2 = r2 - r6
            r13.Z(r2)
            goto L183
        L16f:
            boolean r2 = r1.G()
            if (r2 == 0) goto L183
            float r2 = r13.f36537v0
            int r6 = r1.p()
            float r6 = (float) r6
            float r2 = r2 * r6
            float r2 = r2 + r18
            int r2 = (int) r2
            r13.Z(r2)
        L183:
            r6 = 1
            goto L193
        L185:
            boolean r2 = r13 instanceof p048c2.a
            if (r2 == 0) goto L193
            c2.a r13 = (p048c2.a) r13
            int r2 = r13.b0()
            r13 = 1
            if (r2 != r13) goto L193
            r12 = 1
        L193:
            int r2 = r17 + 1
            goto L13d
        L196:
            if (r6 == 0) goto L1b2
            r2 = 0
        L199:
            if (r2 >= r15) goto L1b2
            java.lang.Object r6 = r14.get(r2)
            c2.e r6 = (p048c2.e) r6
            boolean r13 = r6 instanceof p048c2.h
            if (r13 == 0) goto L1af
            c2.h r6 = (p048c2.h) r6
            int r13 = r6.f36541z0
            if (r13 != 0) goto L1af
            r13 = 1
            p070d2.h.g(r13, r6, r8)
        L1af:
            int r2 = r2 + 1
            goto L199
        L1b2:
            r2 = 0
            p070d2.h.g(r2, r1, r8)
            if (r12 == 0) goto L1da
            r2 = 0
        L1b9:
            if (r2 >= r15) goto L1da
            java.lang.Object r6 = r14.get(r2)
            c2.e r6 = (p048c2.e) r6
            boolean r12 = r6 instanceof p048c2.a
            if (r12 == 0) goto L1d7
            c2.a r6 = (p048c2.a) r6
            int r12 = r6.b0()
            r13 = 1
            if (r12 != r13) goto L1d7
            boolean r12 = r6.a0()
            if (r12 == 0) goto L1d7
            p070d2.h.g(r13, r6, r8)
        L1d7:
            int r2 = r2 + 1
            goto L1b9
        L1da:
            r2 = 0
        L1db:
            if (r2 >= r15) goto L213
            java.lang.Object r6 = r14.get(r2)
            c2.e r6 = (p048c2.e) r6
            boolean r12 = r6.E()
            if (r12 == 0) goto L210
            boolean r12 = p070d2.h.a(r6)
            if (r12 == 0) goto L210
            d2.b$a r12 = p070d2.h.f56546a
            e0(r6, r8, r12)
            boolean r12 = r6 instanceof p048c2.h
            if (r12 == 0) goto L209
            r12 = r6
            c2.h r12 = (p048c2.h) r12
            int r12 = r12.f36541z0
            if (r12 != 0) goto L204
            r12 = 0
            p070d2.h.g(r12, r6, r8)
            goto L210
        L204:
            r12 = 0
            p070d2.h.b(r12, r6, r8, r11)
            goto L210
        L209:
            r12 = 0
            p070d2.h.b(r12, r6, r8, r11)
            p070d2.h.g(r12, r6, r8)
        L210:
            int r2 = r2 + 1
            goto L1db
        L213:
            r2 = 0
        L214:
            if (r2 >= r3) goto L25a
            java.util.ArrayList<c2.e> r6 = r1.f36557v0
            java.lang.Object r6 = r6.get(r2)
            c2.e r6 = (p048c2.e) r6
            boolean r8 = r6.E()
            if (r8 == 0) goto L257
            boolean r8 = r6 instanceof p048c2.h
            if (r8 != 0) goto L257
            boolean r8 = r6 instanceof p048c2.a
            if (r8 != 0) goto L257
            boolean r8 = r6 instanceof p048c2.m
            if (r8 != 0) goto L257
            boolean r8 = r6.f36408H
            if (r8 != 0) goto L257
            r12 = 0
            c2.e$b r8 = r6.o(r12)
            r13 = 1
            c2.e$b r11 = r6.o(r13)
            c2.e$b r12 = c2.e.b.MATCH_CONSTRAINT
            if (r8 != r12) goto L24d
            int r8 = r6.f36462s
            if (r8 == r13) goto L24d
            if (r11 != r12) goto L24d
            int r8 = r6.f36464t
            if (r8 == r13) goto L24d
            goto L257
        L24d:
            d2.b$a r8 = new d2.b$a
            r8.<init>()
            d2.b$b r11 = r1.f36493z0
            e0(r6, r11, r8)
        L257:
            int r2 = r2 + 1
            goto L214
        L25a:
            V1.d r2 = r1.f36474B0
            r8 = 2
            if (r3 <= r8) goto L266
            c2.e$b r11 = c2.e.b.WRAP_CONTENT
            if (r5 == r11) goto L26a
            if (r7 != r11) goto L266
            goto L26a
        L266:
            r22 = r10
            goto L68c
        L26a:
            int r11 = r1.f36481I0
            r12 = 1024(0x400, float:1.435E-42)
            boolean r11 = p048c2.k.b(r11, r12)
            if (r11 == 0) goto L266
            d2.b$b r11 = r1.f36493z0
            java.util.ArrayList<c2.e> r12 = r1.f36557v0
            int r13 = r12.size()
            r14 = 0
        L27d:
            if (r14 >= r13) goto L2af
            java.lang.Object r15 = r12.get(r14)
            c2.e r15 = (p048c2.e) r15
            c2.e$b[] r8 = r1.f36422V
            r20 = 0
            r6 = r8[r20]
            r16 = 1
            r8 = r8[r16]
            r19 = r14
            c2.e$b[] r14 = r15.f36422V
            r21 = r14
            r14 = r21[r20]
            r22 = r10
            r10 = r21[r16]
            boolean r6 = p070d2.i.b(r6, r8, r14, r10)
            if (r6 != 0) goto L2a3
            goto L68c
        L2a3:
            boolean r6 = r15 instanceof p048c2.g
            if (r6 == 0) goto L2a9
            goto L68c
        L2a9:
            int r14 = r19 + 1
            r10 = r22
            r8 = 2
            goto L27d
        L2af:
            r22 = r10
            r6 = 0
            r8 = 0
            r10 = 0
            r14 = 0
            r15 = 0
            r19 = 0
            r21 = 0
        L2ba:
            if (r6 >= r13) goto L3d6
            java.lang.Object r23 = r12.get(r6)
            r24 = r6
            r6 = r23
            c2.e r6 = (p048c2.e) r6
            r23 = r8
            c2.e$b[] r8 = r1.f36422V
            r25 = r8
            r20 = 0
            r8 = r25[r20]
            r26 = r10
            r16 = 1
            r10 = r25[r16]
            r25 = r14
            c2.e$b[] r14 = r6.f36422V
            r27 = r14
            r14 = r27[r20]
            r28 = r15
            r15 = r27[r16]
            boolean r8 = p070d2.i.b(r8, r10, r14, r15)
            if (r8 != 0) goto L2ed
            d2.b$a r8 = r1.f36489Q0
            e0(r6, r11, r8)
        L2ed:
            boolean r8 = r6 instanceof p048c2.h
            if (r8 == 0) goto L31b
            r10 = r6
            c2.h r10 = (p048c2.h) r10
            int r14 = r10.f36541z0
            if (r14 != 0) goto L307
            if (r26 != 0) goto L300
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            goto L302
        L300:
            r14 = r26
        L302:
            r14.add(r10)
            r26 = r14
        L307:
            int r14 = r10.f36541z0
            r15 = 1
            if (r14 != r15) goto L31b
            if (r21 != 0) goto L314
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            goto L316
        L314:
            r14 = r21
        L316:
            r14.add(r10)
            r21 = r14
        L31b:
            r10 = r26
            boolean r14 = r6 instanceof p048c2.j
            if (r14 == 0) goto L380
            boolean r14 = r6 instanceof p048c2.a
            if (r14 == 0) goto L35d
            r14 = r6
            c2.a r14 = (p048c2.a) r14
            int r15 = r14.b0()
            if (r15 != 0) goto L33e
            if (r23 != 0) goto L336
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            goto L338
        L336:
            r15 = r23
        L338:
            r15.add(r14)
        L33b:
            r27 = r8
            goto L341
        L33e:
            r15 = r23
            goto L33b
        L341:
            int r8 = r14.b0()
            r26 = r10
            r10 = 1
            if (r8 != r10) goto L359
            if (r25 != 0) goto L352
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            goto L354
        L352:
            r8 = r25
        L354:
            r8.add(r14)
            r14 = r8
            goto L35b
        L359:
            r14 = r25
        L35b:
            r8 = r15
            goto L388
        L35d:
            r27 = r8
            r26 = r10
            r8 = r6
            c2.j r8 = (p048c2.j) r8
            if (r23 != 0) goto L36c
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            goto L36e
        L36c:
            r10 = r23
        L36e:
            r10.add(r8)
            if (r25 != 0) goto L379
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            goto L37b
        L379:
            r14 = r25
        L37b:
            r14.add(r8)
            r8 = r10
            goto L388
        L380:
            r27 = r8
            r26 = r10
            r8 = r23
            r14 = r25
        L388:
            c2.d r10 = r6.f36411K
            c2.d r10 = r10.f36397f
            if (r10 != 0) goto L3a8
            c2.d r10 = r6.f36413M
            c2.d r10 = r10.f36397f
            if (r10 != 0) goto L3a8
            if (r27 != 0) goto L3a8
            boolean r10 = r6 instanceof p048c2.a
            if (r10 != 0) goto L3a8
            if (r28 != 0) goto L3a2
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            goto L3a4
        L3a2:
            r15 = r28
        L3a4:
            r15.add(r6)
            goto L3aa
        L3a8:
            r15 = r28
        L3aa:
            c2.d r10 = r6.f36412L
            c2.d r10 = r10.f36397f
            if (r10 != 0) goto L3d0
            c2.d r10 = r6.f36414N
            c2.d r10 = r10.f36397f
            if (r10 != 0) goto L3d0
            c2.d r10 = r6.f36415O
            c2.d r10 = r10.f36397f
            if (r10 != 0) goto L3d0
            if (r27 != 0) goto L3d0
            boolean r10 = r6 instanceof p048c2.a
            if (r10 != 0) goto L3d0
            if (r19 != 0) goto L3c9
            java.util.ArrayList r19 = new java.util.ArrayList
            r19.<init>()
        L3c9:
            r10 = r19
            r10.add(r6)
            r19 = r10
        L3d0:
            int r6 = r24 + 1
            r10 = r26
            goto L2ba
        L3d6:
            r23 = r8
            r26 = r10
            r25 = r14
            r28 = r15
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            if (r21 == 0) goto L3fb
            java.util.Iterator r8 = r21.iterator()
        L3e9:
            boolean r10 = r8.hasNext()
            if (r10 == 0) goto L3fb
            java.lang.Object r10 = r8.next()
            c2.h r10 = (p048c2.h) r10
            r11 = 0
            r14 = 0
            p070d2.i.a(r10, r11, r6, r14)
            goto L3e9
        L3fb:
            r11 = 0
            r14 = 0
            if (r23 == 0) goto L41c
            java.util.Iterator r8 = r23.iterator()
        L403:
            boolean r10 = r8.hasNext()
            if (r10 == 0) goto L41c
            java.lang.Object r10 = r8.next()
            c2.j r10 = (p048c2.j) r10
            d2.o r15 = p070d2.i.a(r10, r11, r6, r14)
            r10.Z(r11, r15, r6)
            r15.a(r6)
            r11 = 0
            r14 = 0
            goto L403
        L41c:
            c2.d$a r8 = c2.d.a.LEFT
            c2.d r8 = r1.n(r8)
            java.util.HashSet<c2.d> r8 = r8.f36392a
            if (r8 == 0) goto L43e
            java.util.Iterator r8 = r8.iterator()
        L42a:
            boolean r10 = r8.hasNext()
            if (r10 == 0) goto L43e
            java.lang.Object r10 = r8.next()
            c2.d r10 = (p048c2.d) r10
            c2.e r10 = r10.f36395d
            r11 = 0
            r14 = 0
            p070d2.i.a(r10, r11, r6, r14)
            goto L42a
        L43e:
            c2.d$a r8 = c2.d.a.RIGHT
            c2.d r8 = r1.n(r8)
            java.util.HashSet<c2.d> r8 = r8.f36392a
            if (r8 == 0) goto L460
            java.util.Iterator r8 = r8.iterator()
        L44c:
            boolean r10 = r8.hasNext()
            if (r10 == 0) goto L460
            java.lang.Object r10 = r8.next()
            c2.d r10 = (p048c2.d) r10
            c2.e r10 = r10.f36395d
            r11 = 0
            r14 = 0
            p070d2.i.a(r10, r11, r6, r14)
            goto L44c
        L460:
            c2.d$a r8 = c2.d.a.CENTER
            c2.d r8 = r1.n(r8)
            java.util.HashSet<c2.d> r8 = r8.f36392a
            if (r8 == 0) goto L482
            java.util.Iterator r8 = r8.iterator()
        L46e:
            boolean r10 = r8.hasNext()
            if (r10 == 0) goto L482
            java.lang.Object r10 = r8.next()
            c2.d r10 = (p048c2.d) r10
            c2.e r10 = r10.f36395d
            r11 = 0
            r14 = 0
            p070d2.i.a(r10, r11, r6, r14)
            goto L46e
        L482:
            r11 = 0
            r14 = 0
            if (r28 == 0) goto L49a
            java.util.Iterator r8 = r28.iterator()
        L48a:
            boolean r10 = r8.hasNext()
            if (r10 == 0) goto L49a
            java.lang.Object r10 = r8.next()
            c2.e r10 = (p048c2.e) r10
            p070d2.i.a(r10, r11, r6, r14)
            goto L48a
        L49a:
            if (r26 == 0) goto L4b1
            java.util.Iterator r8 = r26.iterator()
        L4a0:
            boolean r10 = r8.hasNext()
            if (r10 == 0) goto L4b1
            java.lang.Object r10 = r8.next()
            c2.h r10 = (p048c2.h) r10
            r15 = 1
            p070d2.i.a(r10, r15, r6, r14)
            goto L4a0
        L4b1:
            r15 = 1
            if (r25 == 0) goto L4d1
            java.util.Iterator r8 = r25.iterator()
        L4b8:
            boolean r10 = r8.hasNext()
            if (r10 == 0) goto L4d1
            java.lang.Object r10 = r8.next()
            c2.j r10 = (p048c2.j) r10
            d2.o r11 = p070d2.i.a(r10, r15, r6, r14)
            r10.Z(r15, r11, r6)
            r11.a(r6)
            r14 = 0
            r15 = 1
            goto L4b8
        L4d1:
            c2.d$a r8 = c2.d.a.TOP
            c2.d r8 = r1.n(r8)
            java.util.HashSet<c2.d> r8 = r8.f36392a
            if (r8 == 0) goto L4f3
            java.util.Iterator r8 = r8.iterator()
        L4df:
            boolean r10 = r8.hasNext()
            if (r10 == 0) goto L4f3
            java.lang.Object r10 = r8.next()
            c2.d r10 = (p048c2.d) r10
            c2.e r10 = r10.f36395d
            r14 = 0
            r15 = 1
            p070d2.i.a(r10, r15, r6, r14)
            goto L4df
        L4f3:
            c2.d$a r8 = c2.d.a.BASELINE
            c2.d r8 = r1.n(r8)
            java.util.HashSet<c2.d> r8 = r8.f36392a
            if (r8 == 0) goto L515
            java.util.Iterator r8 = r8.iterator()
        L501:
            boolean r10 = r8.hasNext()
            if (r10 == 0) goto L515
            java.lang.Object r10 = r8.next()
            c2.d r10 = (p048c2.d) r10
            c2.e r10 = r10.f36395d
            r14 = 0
            r15 = 1
            p070d2.i.a(r10, r15, r6, r14)
            goto L501
        L515:
            c2.d$a r8 = c2.d.a.BOTTOM
            c2.d r8 = r1.n(r8)
            java.util.HashSet<c2.d> r8 = r8.f36392a
            if (r8 == 0) goto L537
            java.util.Iterator r8 = r8.iterator()
        L523:
            boolean r10 = r8.hasNext()
            if (r10 == 0) goto L537
            java.lang.Object r10 = r8.next()
            c2.d r10 = (p048c2.d) r10
            c2.e r10 = r10.f36395d
            r14 = 0
            r15 = 1
            p070d2.i.a(r10, r15, r6, r14)
            goto L523
        L537:
            c2.d$a r8 = c2.d.a.CENTER
            c2.d r8 = r1.n(r8)
            java.util.HashSet<c2.d> r8 = r8.f36392a
            if (r8 == 0) goto L559
            java.util.Iterator r8 = r8.iterator()
        L545:
            boolean r10 = r8.hasNext()
            if (r10 == 0) goto L559
            java.lang.Object r10 = r8.next()
            c2.d r10 = (p048c2.d) r10
            c2.e r10 = r10.f36395d
            r14 = 0
            r15 = 1
            p070d2.i.a(r10, r15, r6, r14)
            goto L545
        L559:
            r14 = 0
            r15 = 1
            if (r19 == 0) goto L571
            java.util.Iterator r8 = r19.iterator()
        L561:
            boolean r10 = r8.hasNext()
            if (r10 == 0) goto L571
            java.lang.Object r10 = r8.next()
            c2.e r10 = (p048c2.e) r10
            p070d2.i.a(r10, r15, r6, r14)
            goto L561
        L571:
            r8 = 0
        L572:
            if (r8 >= r13) goto L5e0
            java.lang.Object r10 = r12.get(r8)
            c2.e r10 = (p048c2.e) r10
            c2.e$b[] r11 = r10.f36422V
            r20 = 0
            r14 = r11[r20]
            c2.e$b r15 = c2.e.b.MATCH_CONSTRAINT
            if (r14 != r15) goto L5d7
            r16 = 1
            r11 = r11[r16]
            if (r11 != r15) goto L5d7
            int r11 = r10.f36465t0
            int r14 = r6.size()
            r15 = 0
        L591:
            if (r15 >= r14) goto L5ab
            java.lang.Object r19 = r6.get(r15)
            r21 = r8
            r8 = r19
            d2.o r8 = (p070d2.o) r8
            r19 = r12
            int r12 = r8.f56555b
            if (r11 != r12) goto L5a4
            goto L5b0
        L5a4:
            int r15 = r15 + 1
            r12 = r19
            r8 = r21
            goto L591
        L5ab:
            r21 = r8
            r19 = r12
            r8 = 0
        L5b0:
            int r10 = r10.f36467u0
            int r11 = r6.size()
            r12 = 0
        L5b7:
            if (r12 >= r11) goto L5c7
            java.lang.Object r14 = r6.get(r12)
            d2.o r14 = (p070d2.o) r14
            int r15 = r14.f56555b
            if (r10 != r15) goto L5c4
            goto L5c8
        L5c4:
            int r12 = r12 + 1
            goto L5b7
        L5c7:
            r14 = 0
        L5c8:
            if (r8 == 0) goto L5db
            if (r14 == 0) goto L5db
            r11 = 0
            r8.c(r11, r14)
            r10 = 2
            r14.f56556c = r10
            r6.remove(r8)
            goto L5db
        L5d7:
            r21 = r8
            r19 = r12
        L5db:
            int r8 = r21 + 1
            r12 = r19
            goto L572
        L5e0:
            int r8 = r6.size()
            r15 = 1
            if (r8 > r15) goto L5e9
            goto L68c
        L5e9:
            c2.e$b[] r8 = r1.f36422V
            r20 = 0
            r8 = r8[r20]
            c2.e$b r10 = c2.e.b.WRAP_CONTENT
            if (r8 != r10) goto L620
            java.util.Iterator r8 = r6.iterator()
            r10 = 0
            r11 = 0
        L5f9:
            boolean r12 = r8.hasNext()
            if (r12 == 0) goto L615
            java.lang.Object r12 = r8.next()
            d2.o r12 = (p070d2.o) r12
            int r13 = r12.f56556c
            r15 = 1
            if (r13 != r15) goto L60b
            goto L5f9
        L60b:
            r13 = 0
            int r14 = r12.b(r2, r13)
            if (r14 <= r11) goto L5f9
            r10 = r12
            r11 = r14
            goto L5f9
        L615:
            if (r10 == 0) goto L620
            c2.e$b r8 = c2.e.b.FIXED
            r1.S(r8)
            r1.W(r11)
            goto L621
        L620:
            r10 = 0
        L621:
            c2.e$b[] r8 = r1.f36422V
            r16 = 1
            r8 = r8[r16]
            c2.e$b r11 = c2.e.b.WRAP_CONTENT
            if (r8 != r11) goto L657
            java.util.Iterator r6 = r6.iterator()
            r8 = 0
            r11 = 0
        L631:
            boolean r12 = r6.hasNext()
            if (r12 == 0) goto L64c
            java.lang.Object r12 = r6.next()
            d2.o r12 = (p070d2.o) r12
            int r13 = r12.f56556c
            if (r13 != 0) goto L642
            goto L631
        L642:
            r15 = 1
            int r13 = r12.b(r2, r15)
            if (r13 <= r11) goto L631
            r8 = r12
            r11 = r13
            goto L631
        L64c:
            if (r8 == 0) goto L657
            c2.e$b r6 = c2.e.b.FIXED
            r1.U(r6)
            r1.R(r11)
            goto L658
        L657:
            r8 = 0
        L658:
            if (r10 != 0) goto L65c
            if (r8 == 0) goto L68c
        L65c:
            c2.e$b r6 = c2.e.b.WRAP_CONTENT
            if (r5 != r6) goto L673
            int r8 = r1.v()
            if (r0 >= r8) goto L66f
            if (r0 <= 0) goto L66f
            r1.W(r0)
            r15 = 1
            r1.f36482J0 = r15
            goto L673
        L66f:
            int r0 = r1.v()
        L673:
            if (r7 != r6) goto L688
            int r6 = r1.p()
            if (r4 >= r6) goto L684
            if (r4 <= 0) goto L684
            r1.R(r4)
            r15 = 1
            r1.f36483K0 = r15
            goto L688
        L684:
            int r4 = r1.p()
        L688:
            r6 = r4
            r4 = r0
            r0 = 1
            goto L68f
        L68c:
            r6 = r4
            r4 = r0
            r0 = 0
        L68f:
            r8 = 64
            boolean r10 = r1.f0(r8)
            if (r10 != 0) goto L6a2
            r10 = 128(0x80, float:1.8E-43)
            boolean r10 = r1.f0(r10)
            if (r10 == 0) goto L6a0
            goto L6a2
        L6a0:
            r10 = 0
            goto L6a3
        L6a2:
            r10 = 1
        L6a3:
            r2.getClass()
            r11 = 0
            r2.f23341h = r11
            int r12 = r1.f36481I0
            if (r12 == 0) goto L6b3
            if (r10 == 0) goto L6b3
            r15 = 1
            r2.f23341h = r15
            goto L6b4
        L6b3:
            r15 = 1
        L6b4:
            java.util.ArrayList<c2.e> r10 = r1.f36557v0
            c2.e$b[] r12 = r1.f36422V
            r13 = r12[r11]
            c2.e$b r14 = c2.e.b.WRAP_CONTENT
            if (r13 == r14) goto L6c5
            r12 = r12[r15]
            if (r12 != r14) goto L6c3
            goto L6c5
        L6c3:
            r13 = r11
            goto L6c6
        L6c5:
            r13 = 1
        L6c6:
            r1.f36477E0 = r11
            r1.f36478F0 = r11
            r11 = 0
        L6cb:
            if (r11 >= r3) goto L6e1
            java.util.ArrayList<c2.e> r12 = r1.f36557v0
            java.lang.Object r12 = r12.get(r11)
            c2.e r12 = (p048c2.e) r12
            boolean r14 = r12 instanceof p048c2.n
            if (r14 == 0) goto L6de
            c2.n r12 = (p048c2.n) r12
            r12.Z()
        L6de:
            int r11 = r11 + 1
            goto L6cb
        L6e1:
            boolean r11 = r1.f0(r8)
            r12 = r0
            r0 = 0
            r14 = 1
        L6e8:
            if (r14 == 0) goto L94a
            r16 = 1
            int r15 = r0 + 1
            r2.t()     // Catch: java.lang.Exception -> L70a
            r8 = 0
            r1.f36477E0 = r8     // Catch: java.lang.Exception -> L70a
            r1.f36478F0 = r8     // Catch: java.lang.Exception -> L70a
            r1.l(r2)     // Catch: java.lang.Exception -> L70a
            r0 = 0
        L6fa:
            if (r0 >= r3) goto L712
            java.util.ArrayList<c2.e> r8 = r1.f36557v0     // Catch: java.lang.Exception -> L70a
            java.lang.Object r8 = r8.get(r0)     // Catch: java.lang.Exception -> L70a
            c2.e r8 = (p048c2.e) r8     // Catch: java.lang.Exception -> L70a
            r8.l(r2)     // Catch: java.lang.Exception -> L70a
            int r0 = r0 + 1
            goto L6fa
        L70a:
            r0 = move-exception
            r23 = r9
            r24 = r12
            r8 = 0
            goto L7d3
        L712:
            r1.b0(r2)     // Catch: java.lang.Exception -> L70a
            java.lang.ref.WeakReference<c2.d> r0 = r1.f36484L0     // Catch: java.lang.Exception -> L743
            if (r0 == 0) goto L749
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Exception -> L743
            if (r0 == 0) goto L749
            java.lang.ref.WeakReference<c2.d> r0 = r1.f36484L0     // Catch: java.lang.Exception -> L743
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Exception -> L743
            c2.d r0 = (p048c2.d) r0     // Catch: java.lang.Exception -> L743
            V1.g r14 = r2.k(r9)     // Catch: java.lang.Exception -> L743
            V1.d r8 = r1.f36474B0     // Catch: java.lang.Exception -> L743
            V1.g r0 = r8.k(r0)     // Catch: java.lang.Exception -> L743
            r23 = r9
            r24 = r12
            r9 = 0
            r12 = 5
            r8.f(r0, r14, r9, r12)     // Catch: java.lang.Exception -> L73e
            r14 = 0
            r1.f36484L0 = r14     // Catch: java.lang.Exception -> L73e
            goto L74d
        L73e:
            r0 = move-exception
        L73f:
            r8 = 0
        L740:
            r14 = 1
            goto L7d3
        L743:
            r0 = move-exception
            r23 = r9
            r24 = r12
            goto L73f
        L749:
            r23 = r9
            r24 = r12
        L74d:
            java.lang.ref.WeakReference<c2.d> r0 = r1.f36486N0     // Catch: java.lang.Exception -> L73e
            if (r0 == 0) goto L773
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Exception -> L73e
            if (r0 == 0) goto L773
            java.lang.ref.WeakReference<c2.d> r0 = r1.f36486N0     // Catch: java.lang.Exception -> L73e
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Exception -> L73e
            c2.d r0 = (p048c2.d) r0     // Catch: java.lang.Exception -> L73e
            c2.d r8 = r1.f36414N     // Catch: java.lang.Exception -> L73e
            V1.g r8 = r2.k(r8)     // Catch: java.lang.Exception -> L73e
            V1.d r9 = r1.f36474B0     // Catch: java.lang.Exception -> L73e
            V1.g r0 = r9.k(r0)     // Catch: java.lang.Exception -> L73e
            r12 = 0
            r14 = 5
            r9.f(r8, r0, r12, r14)     // Catch: java.lang.Exception -> L73e
            r14 = 0
            r1.f36486N0 = r14     // Catch: java.lang.Exception -> L73e
        L773:
            java.lang.ref.WeakReference<c2.d> r0 = r1.f36485M0     // Catch: java.lang.Exception -> L73e
            if (r0 == 0) goto L7a0
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Exception -> L73e
            if (r0 == 0) goto L7a0
            java.lang.ref.WeakReference<c2.d> r0 = r1.f36485M0     // Catch: java.lang.Exception -> L73e
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Exception -> L73e
            c2.d r0 = (p048c2.d) r0     // Catch: java.lang.Exception -> L73e
            r8 = r22
            V1.g r9 = r2.k(r8)     // Catch: java.lang.Exception -> L79c
            V1.d r12 = r1.f36474B0     // Catch: java.lang.Exception -> L79c
            V1.g r0 = r12.k(r0)     // Catch: java.lang.Exception -> L79c
            r22 = r8
            r8 = 5
            r14 = 0
            r12.f(r0, r9, r14, r8)     // Catch: java.lang.Exception -> L73e
            r14 = 0
            r1.f36485M0 = r14     // Catch: java.lang.Exception -> L73e
            goto L7a0
        L79c:
            r0 = move-exception
            r22 = r8
            goto L73f
        L7a0:
            java.lang.ref.WeakReference<c2.d> r0 = r1.f36487O0     // Catch: java.lang.Exception -> L73e
            if (r0 == 0) goto L7cd
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Exception -> L73e
            if (r0 == 0) goto L7cd
            java.lang.ref.WeakReference<c2.d> r0 = r1.f36487O0     // Catch: java.lang.Exception -> L73e
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Exception -> L73e
            c2.d r0 = (p048c2.d) r0     // Catch: java.lang.Exception -> L73e
            c2.d r8 = r1.f36413M     // Catch: java.lang.Exception -> L73e
            V1.g r8 = r2.k(r8)     // Catch: java.lang.Exception -> L73e
            V1.d r9 = r1.f36474B0     // Catch: java.lang.Exception -> L7ca
            V1.g r0 = r9.k(r0)     // Catch: java.lang.Exception -> L7ca
            r12 = 0
            r14 = 5
            r9.f(r8, r0, r12, r14)     // Catch: java.lang.Exception -> L7ca
            r8 = 0
            r1.f36487O0 = r8     // Catch: java.lang.Exception -> L7c7
            goto L7ce
        L7c7:
            r0 = move-exception
            goto L740
        L7ca:
            r0 = move-exception
            goto L73f
        L7cd:
            r8 = 0
        L7ce:
            r2.p()     // Catch: java.lang.Exception -> L7c7
            r14 = 1
            goto L7e9
        L7d3:
            r0.printStackTrace()
            java.io.PrintStream r9 = java.lang.System.out
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r8 = "EXCEPTION : "
            r12.<init>(r8)
            r12.append(r0)
            java.lang.String r0 = r12.toString()
            r9.println(r0)
        L7e9:
            boolean[] r0 = p048c2.k.f36545a
            if (r14 == 0) goto L82c
            r17 = 2
            r20 = 0
            r0[r17] = r20
            r8 = 64
            boolean r9 = r1.f0(r8)
            r1.Y(r2, r9)
            java.util.ArrayList<c2.e> r12 = r1.f36557v0
            int r12 = r12.size()
            r8 = 0
            r14 = 0
        L804:
            if (r8 >= r12) goto L828
            r21 = r0
            java.util.ArrayList<c2.e> r0 = r1.f36557v0
            java.lang.Object r0 = r0.get(r8)
            c2.e r0 = (p048c2.e) r0
            r0.Y(r2, r9)
            r25 = r8
            int r8 = r0.f36441h
            r26 = r9
            r9 = -1
            if (r8 != r9) goto L820
            int r0 = r0.f36443i
            if (r0 == r9) goto L821
        L820:
            r14 = 1
        L821:
            int r8 = r25 + 1
            r0 = r21
            r9 = r26
            goto L804
        L828:
            r21 = r0
            r9 = -1
            goto L844
        L82c:
            r21 = r0
            r9 = -1
            r1.Y(r2, r11)
            r0 = 0
        L833:
            if (r0 >= r3) goto L843
            java.util.ArrayList<c2.e> r8 = r1.f36557v0
            java.lang.Object r8 = r8.get(r0)
            c2.e r8 = (p048c2.e) r8
            r8.Y(r2, r11)
            int r0 = r0 + 1
            goto L833
        L843:
            r14 = 0
        L844:
            r0 = 8
            if (r13 == 0) goto L8b9
            if (r15 >= r0) goto L8b9
            r17 = 2
            boolean r8 = r21[r17]
            if (r8 == 0) goto L8b6
            r8 = 0
            r9 = 0
            r12 = 0
        L853:
            if (r8 >= r3) goto L87d
            java.util.ArrayList<c2.e> r0 = r1.f36557v0
            java.lang.Object r0 = r0.get(r8)
            c2.e r0 = (p048c2.e) r0
            r25 = r3
            int r3 = r0.f36430b0
            int r26 = r0.v()
            int r3 = r26 + r3
            int r12 = java.lang.Math.max(r12, r3)
            int r3 = r0.f36432c0
            int r0 = r0.p()
            int r0 = r0 + r3
            int r9 = java.lang.Math.max(r9, r0)
            int r8 = r8 + 1
            r3 = r25
            r0 = 8
            goto L853
        L87d:
            r25 = r3
            int r0 = r1.f36436e0
            int r0 = java.lang.Math.max(r0, r12)
            int r3 = r1.f36438f0
            int r3 = java.lang.Math.max(r3, r9)
            c2.e$b r8 = c2.e.b.WRAP_CONTENT
            if (r5 != r8) goto L8a1
            int r9 = r1.v()
            if (r9 >= r0) goto L8a1
            r1.W(r0)
            c2.e$b[] r0 = r1.f36422V
            r20 = 0
            r0[r20] = r8
            r14 = 1
            r24 = 1
        L8a1:
            if (r7 != r8) goto L8bd
            int r0 = r1.p()
            if (r0 >= r3) goto L8bd
            r1.R(r3)
            c2.e$b[] r0 = r1.f36422V
            r16 = 1
            r0[r16] = r8
            r14 = 1
            r24 = 1
            goto L8bd
        L8b6:
            r25 = r3
            goto L8bd
        L8b9:
            r25 = r3
            r17 = 2
        L8bd:
            int r0 = r1.f36436e0
            int r3 = r1.v()
            int r0 = java.lang.Math.max(r0, r3)
            int r3 = r1.v()
            if (r0 <= r3) goto L8db
            r1.W(r0)
            c2.e$b[] r0 = r1.f36422V
            c2.e$b r3 = c2.e.b.FIXED
            r20 = 0
            r0[r20] = r3
            r14 = 1
            r24 = 1
        L8db:
            int r0 = r1.f36438f0
            int r3 = r1.p()
            int r0 = java.lang.Math.max(r0, r3)
            int r3 = r1.p()
            if (r0 <= r3) goto L8f9
            r1.R(r0)
            c2.e$b[] r0 = r1.f36422V
            c2.e$b r3 = c2.e.b.FIXED
            r8 = 1
            r0[r8] = r3
            r14 = r8
            r24 = r14
            goto L8fa
        L8f9:
            r8 = 1
        L8fa:
            if (r24 != 0) goto L93a
            c2.e$b[] r0 = r1.f36422V
            r20 = 0
            r0 = r0[r20]
            c2.e$b r3 = c2.e.b.WRAP_CONTENT
            if (r0 != r3) goto L91c
            if (r4 <= 0) goto L91c
            int r0 = r1.v()
            if (r0 <= r4) goto L91c
            r1.f36482J0 = r8
            c2.e$b[] r0 = r1.f36422V
            c2.e$b r9 = c2.e.b.FIXED
            r0[r20] = r9
            r1.W(r4)
            r14 = r8
            r24 = r14
        L91c:
            c2.e$b[] r0 = r1.f36422V
            r0 = r0[r8]
            if (r0 != r3) goto L93a
            if (r6 <= 0) goto L93a
            int r0 = r1.p()
            if (r0 <= r6) goto L93a
            r1.f36483K0 = r8
            c2.e$b[] r0 = r1.f36422V
            c2.e$b r3 = c2.e.b.FIXED
            r0[r8] = r3
            r1.R(r6)
            r0 = 8
            r12 = 1
            r14 = 1
            goto L93e
        L93a:
            r12 = r24
            r0 = 8
        L93e:
            if (r15 <= r0) goto L941
            r14 = 0
        L941:
            r0 = r15
            r9 = r23
            r3 = r25
            r8 = 64
            goto L6e8
        L94a:
            r24 = r12
            r1.f36557v0 = r10
            if (r24 == 0) goto L95a
            c2.e$b[] r0 = r1.f36422V
            r20 = 0
            r0[r20] = r5
            r16 = 1
            r0[r16] = r7
        L95a:
            V1.c r0 = r2.f23345m
            r1.K(r0)
            return
    }

    public final void a0(p048c2.e r6, int r7) {
            r5 = this;
            r0 = 1
            if (r7 != 0) goto L28
            int r7 = r5.f36477E0
            int r7 = r7 + r0
            c2.c[] r1 = r5.f36480H0
            int r2 = r1.length
            if (r7 < r2) goto L16
            int r7 = r1.length
            int r7 = r7 * 2
            java.lang.Object[] r7 = java.util.Arrays.copyOf(r1, r7)
            c2.c[] r7 = (p048c2.c[]) r7
            r5.f36480H0 = r7
        L16:
            c2.c[] r7 = r5.f36480H0
            int r1 = r5.f36477E0
            c2.c r2 = new c2.c
            boolean r3 = r5.f36473A0
            r4 = 0
            r2.<init>(r6, r4, r3)
            r7[r1] = r2
            int r1 = r1 + r0
            r5.f36477E0 = r1
            return
        L28:
            if (r7 != r0) goto L4d
            int r7 = r5.f36478F0
            int r7 = r7 + r0
            c2.c[] r1 = r5.f36479G0
            int r2 = r1.length
            if (r7 < r2) goto L3d
            int r7 = r1.length
            int r7 = r7 * 2
            java.lang.Object[] r7 = java.util.Arrays.copyOf(r1, r7)
            c2.c[] r7 = (p048c2.c[]) r7
            r5.f36479G0 = r7
        L3d:
            c2.c[] r7 = r5.f36479G0
            int r1 = r5.f36478F0
            c2.c r2 = new c2.c
            boolean r3 = r5.f36473A0
            r2.<init>(r6, r0, r3)
            r7[r1] = r2
            int r1 = r1 + r0
            r5.f36478F0 = r1
        L4d:
            return
    }

    public final void b0(V1.d r13) {
            r12 = this;
            r0 = 64
            boolean r0 = r12.f0(r0)
            r12.f(r13, r0)
            java.util.ArrayList<c2.e> r1 = r12.f36557v0
            int r1 = r1.size()
            r2 = 0
            r3 = r2
            r4 = r3
        L12:
            r5 = 1
            if (r3 >= r1) goto L2b
            java.util.ArrayList<c2.e> r6 = r12.f36557v0
            java.lang.Object r6 = r6.get(r3)
            c2.e r6 = (p048c2.e) r6
            boolean[] r7 = r6.f36421U
            r7[r2] = r2
            r7[r5] = r2
            boolean r6 = r6 instanceof p048c2.a
            if (r6 == 0) goto L28
            r4 = r5
        L28:
            int r3 = r3 + 1
            goto L12
        L2b:
            if (r4 == 0) goto L6e
            r3 = r2
        L2e:
            if (r3 >= r1) goto L6e
            java.util.ArrayList<c2.e> r4 = r12.f36557v0
            java.lang.Object r4 = r4.get(r3)
            c2.e r4 = (p048c2.e) r4
            boolean r6 = r4 instanceof p048c2.a
            if (r6 == 0) goto L6b
            c2.a r4 = (p048c2.a) r4
            r6 = r2
        L3f:
            int r7 = r4.f36544w0
            if (r6 >= r7) goto L6b
            c2.e[] r7 = r4.f36543v0
            r7 = r7[r6]
            boolean r8 = r4.f36374y0
            if (r8 != 0) goto L52
            boolean r8 = r7.g()
            if (r8 != 0) goto L52
            goto L68
        L52:
            int r8 = r4.f36373x0
            if (r8 == 0) goto L64
            if (r8 != r5) goto L59
            goto L64
        L59:
            r9 = 2
            if (r8 == r9) goto L5f
            r9 = 3
            if (r8 != r9) goto L68
        L5f:
            boolean[] r7 = r7.f36421U
            r7[r5] = r5
            goto L68
        L64:
            boolean[] r7 = r7.f36421U
            r7[r2] = r5
        L68:
            int r6 = r6 + 1
            goto L3f
        L6b:
            int r3 = r3 + 1
            goto L2e
        L6e:
            java.util.HashSet<c2.e> r3 = r12.f36488P0
            r3.clear()
            r4 = r2
        L74:
            if (r4 >= r1) goto L95
            java.util.ArrayList<c2.e> r6 = r12.f36557v0
            java.lang.Object r6 = r6.get(r4)
            c2.e r6 = (p048c2.e) r6
            r6.getClass()
            boolean r7 = r6 instanceof p048c2.m
            if (r7 != 0) goto L89
            boolean r8 = r6 instanceof p048c2.h
            if (r8 == 0) goto L92
        L89:
            if (r7 == 0) goto L8f
            r3.add(r6)
            goto L92
        L8f:
            r6.f(r13, r0)
        L92:
            int r4 = r4 + 1
            goto L74
        L95:
            int r4 = r3.size()
            if (r4 <= 0) goto Le8
            int r4 = r3.size()
            java.util.Iterator r6 = r3.iterator()
        La3:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto Lca
            java.lang.Object r7 = r6.next()
            c2.e r7 = (p048c2.e) r7
            c2.m r7 = (p048c2.m) r7
            r8 = r2
        Lb2:
            int r9 = r7.f36544w0
            if (r8 >= r9) goto La3
            c2.e[] r9 = r7.f36543v0
            r9 = r9[r8]
            boolean r9 = r3.contains(r9)
            if (r9 == 0) goto Lc7
            r7.f(r13, r0)
            r3.remove(r7)
            goto Lca
        Lc7:
            int r8 = r8 + 1
            goto Lb2
        Lca:
            int r6 = r3.size()
            if (r4 != r6) goto L95
            java.util.Iterator r4 = r3.iterator()
        Ld4:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto Le4
            java.lang.Object r6 = r4.next()
            c2.e r6 = (p048c2.e) r6
            r6.f(r13, r0)
            goto Ld4
        Le4:
            r3.clear()
            goto L95
        Le8:
            boolean r3 = V1.d.f23333q
            if (r3 == 0) goto L137
            java.util.HashSet r9 = new java.util.HashSet
            r9.<init>()
            r3 = r2
        Lf2:
            if (r3 >= r1) goto L10e
            java.util.ArrayList<c2.e> r4 = r12.f36557v0
            java.lang.Object r4 = r4.get(r3)
            c2.e r4 = (p048c2.e) r4
            r4.getClass()
            boolean r6 = r4 instanceof p048c2.m
            if (r6 != 0) goto L10b
            boolean r6 = r4 instanceof p048c2.h
            if (r6 == 0) goto L108
            goto L10b
        L108:
            r9.add(r4)
        L10b:
            int r3 = r3 + 1
            goto Lf2
        L10e:
            c2.e$b[] r1 = r12.f36422V
            r1 = r1[r2]
            c2.e$b r3 = c2.e.b.WRAP_CONTENT
            if (r1 != r3) goto L118
            r10 = r2
            goto L119
        L118:
            r10 = r5
        L119:
            r11 = 0
            r7 = r12
            r6 = r12
            r8 = r13
            r6.e(r7, r8, r9, r10, r11)
            java.util.Iterator r12 = r9.iterator()
        L124:
            boolean r13 = r12.hasNext()
            if (r13 == 0) goto L17e
            java.lang.Object r13 = r12.next()
            c2.e r13 = (p048c2.e) r13
            p048c2.k.a(r6, r8, r13)
            r13.f(r8, r0)
            goto L124
        L137:
            r6 = r12
            r8 = r13
            r12 = r2
        L13a:
            if (r12 >= r1) goto L17e
            java.util.ArrayList<c2.e> r13 = r6.f36557v0
            java.lang.Object r13 = r13.get(r12)
            c2.e r13 = (p048c2.e) r13
            boolean r3 = r13 instanceof p048c2.f
            if (r3 == 0) goto L16c
            c2.e$b[] r3 = r13.f36422V
            r4 = r3[r2]
            r3 = r3[r5]
            c2.e$b r7 = c2.e.b.WRAP_CONTENT
            if (r4 != r7) goto L157
            c2.e$b r9 = c2.e.b.FIXED
            r13.S(r9)
        L157:
            if (r3 != r7) goto L15e
            c2.e$b r9 = c2.e.b.FIXED
            r13.U(r9)
        L15e:
            r13.f(r8, r0)
            if (r4 != r7) goto L166
            r13.S(r4)
        L166:
            if (r3 != r7) goto L17b
            r13.U(r3)
            goto L17b
        L16c:
            p048c2.k.a(r6, r8, r13)
            boolean r3 = r13 instanceof p048c2.m
            if (r3 != 0) goto L17b
            boolean r3 = r13 instanceof p048c2.h
            if (r3 == 0) goto L178
            goto L17b
        L178:
            r13.f(r8, r0)
        L17b:
            int r12 = r12 + 1
            goto L13a
        L17e:
            int r12 = r6.f36477E0
            r13 = 0
            if (r12 <= 0) goto L186
            p048c2.b.a(r6, r8, r13, r2)
        L186:
            int r12 = r6.f36478F0
            if (r12 <= 0) goto L18d
            p048c2.b.a(r6, r8, r13, r5)
        L18d:
            return
    }

    public final boolean c0(int r12, boolean r13) {
            r11 = this;
            d2.e r11 = r11.f36491x0
            c2.f r0 = r11.f56526a
            r1 = 0
            c2.e$b r2 = r0.o(r1)
            r3 = 1
            c2.e$b r4 = r0.o(r3)
            int r5 = r0.w()
            int r6 = r0.x()
            java.util.ArrayList<d2.p> r7 = r11.f56530e
            if (r13 == 0) goto L78
            c2.e$b r8 = c2.e.b.WRAP_CONTENT
            if (r2 == r8) goto L20
            if (r4 != r8) goto L78
        L20:
            java.util.Iterator r8 = r7.iterator()
        L24:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L3b
            java.lang.Object r9 = r8.next()
            d2.p r9 = (p070d2.p) r9
            int r10 = r9.f56564f
            if (r10 != r12) goto L24
            boolean r9 = r9.k()
            if (r9 != 0) goto L24
            r13 = r1
        L3b:
            if (r12 != 0) goto L5b
            if (r13 == 0) goto L78
            c2.e$b r13 = c2.e.b.WRAP_CONTENT
            if (r2 != r13) goto L78
            c2.e$b r13 = c2.e.b.FIXED
            r0.S(r13)
            int r13 = r11.d(r0, r1)
            r0.W(r13)
            d2.l r13 = r0.f36433d
            d2.g r13 = r13.f56563e
            int r8 = r0.v()
            r13.d(r8)
            goto L78
        L5b:
            if (r13 == 0) goto L78
            c2.e$b r13 = c2.e.b.WRAP_CONTENT
            if (r4 != r13) goto L78
            c2.e$b r13 = c2.e.b.FIXED
            r0.U(r13)
            int r13 = r11.d(r0, r3)
            r0.R(r13)
            d2.n r13 = r0.f36435e
            d2.g r13 = r13.f56563e
            int r8 = r0.p()
            r13.d(r8)
        L78:
            if (r12 != 0) goto L9c
            c2.e$b[] r13 = r0.f36422V
            r13 = r13[r1]
            c2.e$b r6 = c2.e.b.FIXED
            if (r13 == r6) goto L86
            c2.e$b r6 = c2.e.b.MATCH_PARENT
            if (r13 != r6) goto La9
        L86:
            int r13 = r0.v()
            int r13 = r13 + r5
            d2.l r6 = r0.f36433d
            d2.f r6 = r6.f56567i
            r6.d(r13)
            d2.l r6 = r0.f36433d
            d2.g r6 = r6.f56563e
            int r13 = r13 - r5
            r6.d(r13)
        L9a:
            r13 = r3
            goto Lc0
        L9c:
            c2.e$b[] r13 = r0.f36422V
            r13 = r13[r3]
            c2.e$b r5 = c2.e.b.FIXED
            if (r13 == r5) goto Lab
            c2.e$b r5 = c2.e.b.MATCH_PARENT
            if (r13 != r5) goto La9
            goto Lab
        La9:
            r13 = r1
            goto Lc0
        Lab:
            int r13 = r0.p()
            int r13 = r13 + r6
            d2.n r5 = r0.f36435e
            d2.f r5 = r5.f56567i
            r5.d(r13)
            d2.n r5 = r0.f36435e
            d2.g r5 = r5.f56563e
            int r13 = r13 - r6
            r5.d(r13)
            goto L9a
        Lc0:
            r11.g()
            java.util.Iterator r11 = r7.iterator()
        Lc7:
            boolean r5 = r11.hasNext()
            if (r5 == 0) goto Le5
            java.lang.Object r5 = r11.next()
            d2.p r5 = (p070d2.p) r5
            int r6 = r5.f56564f
            if (r6 == r12) goto Ld8
            goto Lc7
        Ld8:
            c2.e r6 = r5.f56560b
            if (r6 != r0) goto Le1
            boolean r6 = r5.f56565g
            if (r6 != 0) goto Le1
            goto Lc7
        Le1:
            r5.e()
            goto Lc7
        Le5:
            java.util.Iterator r11 = r7.iterator()
        Le9:
            boolean r5 = r11.hasNext()
            if (r5 == 0) goto L11a
            java.lang.Object r5 = r11.next()
            d2.p r5 = (p070d2.p) r5
            int r6 = r5.f56564f
            if (r6 == r12) goto Lfa
            goto Le9
        Lfa:
            if (r13 != 0) goto L101
            c2.e r6 = r5.f56560b
            if (r6 != r0) goto L101
            goto Le9
        L101:
            d2.f r6 = r5.f56566h
            boolean r6 = r6.f56543j
            if (r6 != 0) goto L108
            goto L11b
        L108:
            d2.f r6 = r5.f56567i
            boolean r6 = r6.f56543j
            if (r6 != 0) goto L10f
            goto L11b
        L10f:
            boolean r6 = r5 instanceof p070d2.c
            if (r6 != 0) goto Le9
            d2.g r5 = r5.f56563e
            boolean r5 = r5.f56543j
            if (r5 != 0) goto Le9
            goto L11b
        L11a:
            r1 = r3
        L11b:
            r0.S(r2)
            r0.U(r4)
            return r1
    }

    public final void d0(int r22, int r23, int r24, int r25, int r26, int r27, int r28) {
            r21 = this;
            r0 = r21
            r1 = r22
            r2 = r23
            r3 = r25
            r4 = r27
            r0.f36475C0 = r4
            r4 = r28
            r0.f36476D0 = r4
            d2.b r4 = r0.f36490w0
            r4.getClass()
            d2.b$b r5 = r0.f36493z0
            java.util.ArrayList<c2.e> r6 = r0.f36557v0
            int r6 = r6.size()
            int r7 = r0.v()
            int r8 = r0.p()
            r9 = 128(0x80, float:1.8E-43)
            boolean r9 = p048c2.k.b(r1, r9)
            r10 = 0
            r11 = 1
            r12 = 64
            if (r9 != 0) goto L3a
            boolean r1 = p048c2.k.b(r1, r12)
            if (r1 == 0) goto L38
            goto L3a
        L38:
            r1 = r10
            goto L3b
        L3a:
            r1 = r11
        L3b:
            if (r1 == 0) goto L9b
            r14 = r10
        L3e:
            if (r14 >= r6) goto L9b
            java.util.ArrayList<c2.e> r15 = r0.f36557v0
            java.lang.Object r15 = r15.get(r14)
            c2.e r15 = (p048c2.e) r15
            r22 = 0
            c2.e$b[] r13 = r15.f36422V
            r12 = r13[r10]
            r28 = r10
            c2.e$b r10 = c2.e.b.MATCH_CONSTRAINT
            if (r12 != r10) goto L56
            r12 = r11
            goto L58
        L56:
            r12 = r28
        L58:
            r13 = r13[r11]
            if (r13 != r10) goto L5e
            r10 = r11
            goto L60
        L5e:
            r10 = r28
        L60:
            if (r12 == 0) goto L6c
            if (r10 == 0) goto L6c
            float r10 = r15.f36426Z
            int r10 = (r10 > r22 ? 1 : (r10 == r22 ? 0 : -1))
            if (r10 <= 0) goto L6c
            r10 = r11
            goto L6e
        L6c:
            r10 = r28
        L6e:
            boolean r12 = r15.C()
            if (r12 == 0) goto L79
            if (r10 == 0) goto L79
        L76:
            r1 = r28
            goto L9f
        L79:
            boolean r12 = r15.D()
            if (r12 == 0) goto L82
            if (r10 == 0) goto L82
            goto L76
        L82:
            boolean r10 = r15 instanceof p048c2.m
            if (r10 == 0) goto L87
            goto L76
        L87:
            boolean r10 = r15.C()
            if (r10 != 0) goto L76
            boolean r10 = r15.D()
            if (r10 == 0) goto L94
            goto L76
        L94:
            int r14 = r14 + 1
            r10 = r28
            r12 = 64
            goto L3e
        L9b:
            r28 = r10
            r22 = 0
        L9f:
            r10 = 1073741824(0x40000000, float:2.0)
            if (r2 != r10) goto La5
            if (r3 == r10) goto La7
        La5:
            if (r9 == 0) goto La9
        La7:
            r12 = r11
            goto Lab
        La9:
            r12 = r28
        Lab:
            r1 = r1 & r12
            if (r1 == 0) goto L314
            int[] r13 = r0.f36404D
            r13 = r13[r28]
            r14 = r24
            int r13 = java.lang.Math.min(r13, r14)
            int[] r14 = r0.f36404D
            r14 = r14[r11]
            r15 = r26
            int r14 = java.lang.Math.min(r14, r15)
            if (r2 != r10) goto Ld1
            int r15 = r0.v()
            if (r15 == r13) goto Ld1
            r0.W(r13)
            d2.e r13 = r0.f36491x0
            r13.f56527b = r11
        Ld1:
            if (r3 != r10) goto Le0
            int r13 = r0.p()
            if (r13 == r14) goto Le0
            r0.R(r14)
            d2.e r13 = r0.f36491x0
            r13.f56527b = r11
        Le0:
            d2.e r13 = r0.f36491x0
            if (r2 != r10) goto L27a
            if (r3 != r10) goto L27a
            boolean r14 = r13.f56527b
            c2.f r15 = r13.f56526a
            if (r14 != 0) goto Lf4
            boolean r14 = r13.f56528c
            if (r14 == 0) goto Lf1
            goto Lf4
        Lf1:
            r10 = r28
            goto L130
        Lf4:
            java.util.ArrayList<c2.e> r14 = r15.f36557v0
            java.util.Iterator r14 = r14.iterator()
        Lfa:
            boolean r16 = r14.hasNext()
            if (r16 == 0) goto L11d
            java.lang.Object r16 = r14.next()
            r12 = r16
            c2.e r12 = (p048c2.e) r12
            r12.m()
            r10 = r28
            r12.f36427a = r10
            d2.l r11 = r12.f36433d
            r11.n()
            d2.n r11 = r12.f36435e
            r11.m()
            r10 = 1073741824(0x40000000, float:2.0)
            r11 = 1
            goto Lfa
        L11d:
            r10 = r28
            r15.m()
            r15.f36427a = r10
            d2.l r11 = r15.f36433d
            r11.n()
            d2.n r11 = r15.f36435e
            r11.m()
            r13.f56528c = r10
        L130:
            c2.f r11 = r13.f56529d
            r13.b(r11)
            r15.f36430b0 = r10
            r15.f36432c0 = r10
            c2.e$b r11 = r15.o(r10)
            r10 = 1
            c2.e$b r12 = r15.o(r10)
            boolean r10 = r13.f56527b
            if (r10 == 0) goto L149
            r13.c()
        L149:
            int r10 = r15.w()
            int r14 = r15.x()
            r18 = r1
            d2.l r1 = r15.f36433d
            d2.f r1 = r1.f56566h
            r1.d(r10)
            d2.n r1 = r15.f36435e
            d2.f r1 = r1.f56566h
            r1.d(r14)
            r13.g()
            c2.e$b r1 = c2.e.b.WRAP_CONTENT
            r19 = r6
            java.util.ArrayList<d2.p> r6 = r13.f56530e
            if (r11 == r1) goto L172
            if (r12 != r1) goto L16f
            goto L172
        L16f:
            r20 = r6
            goto L1cc
        L172:
            if (r9 == 0) goto L18b
            java.util.Iterator r1 = r6.iterator()
        L178:
            boolean r20 = r1.hasNext()
            if (r20 == 0) goto L18b
            java.lang.Object r20 = r1.next()
            d2.p r20 = (p070d2.p) r20
            boolean r20 = r20.k()
            if (r20 != 0) goto L178
            r9 = 0
        L18b:
            if (r9 == 0) goto L1ac
            c2.e$b r1 = c2.e.b.WRAP_CONTENT
            if (r11 != r1) goto L1ac
            c2.e$b r1 = c2.e.b.FIXED
            r15.S(r1)
            r20 = r6
            r1 = 0
            int r6 = r13.d(r15, r1)
            r15.W(r6)
            d2.l r1 = r15.f36433d
            d2.g r1 = r1.f56563e
            int r6 = r15.v()
            r1.d(r6)
            goto L1ae
        L1ac:
            r20 = r6
        L1ae:
            if (r9 == 0) goto L1cc
            c2.e$b r1 = c2.e.b.WRAP_CONTENT
            if (r12 != r1) goto L1cc
            c2.e$b r1 = c2.e.b.FIXED
            r15.U(r1)
            r1 = 1
            int r6 = r13.d(r15, r1)
            r15.R(r6)
            d2.n r1 = r15.f36435e
            d2.g r1 = r1.f56563e
            int r6 = r15.p()
            r1.d(r6)
        L1cc:
            c2.e$b[] r1 = r15.f36422V
            r6 = 0
            r1 = r1[r6]
            c2.e$b r6 = c2.e.b.FIXED
            if (r1 == r6) goto L1dc
            c2.e$b r9 = c2.e.b.MATCH_PARENT
            if (r1 != r9) goto L1da
            goto L1dc
        L1da:
            r1 = 0
            goto L217
        L1dc:
            int r1 = r15.v()
            int r1 = r1 + r10
            d2.l r9 = r15.f36433d
            d2.f r9 = r9.f56567i
            r9.d(r1)
            d2.l r9 = r15.f36433d
            d2.g r9 = r9.f56563e
            int r1 = r1 - r10
            r9.d(r1)
            r13.g()
            c2.e$b[] r1 = r15.f36422V
            r17 = 1
            r1 = r1[r17]
            if (r1 == r6) goto L1ff
            c2.e$b r6 = c2.e.b.MATCH_PARENT
            if (r1 != r6) goto L213
        L1ff:
            int r1 = r15.p()
            int r1 = r1 + r14
            d2.n r6 = r15.f36435e
            d2.f r6 = r6.f56567i
            r6.d(r1)
            d2.n r6 = r15.f36435e
            d2.g r6 = r6.f56563e
            int r1 = r1 - r14
            r6.d(r1)
        L213:
            r13.g()
            r1 = 1
        L217:
            java.util.Iterator r6 = r20.iterator()
        L21b:
            boolean r9 = r6.hasNext()
            if (r9 == 0) goto L234
            java.lang.Object r9 = r6.next()
            d2.p r9 = (p070d2.p) r9
            c2.e r10 = r9.f56560b
            if (r10 != r15) goto L230
            boolean r10 = r9.f56565g
            if (r10 != 0) goto L230
            goto L21b
        L230:
            r9.e()
            goto L21b
        L234:
            java.util.Iterator r6 = r20.iterator()
        L238:
            boolean r9 = r6.hasNext()
            if (r9 == 0) goto L26d
            java.lang.Object r9 = r6.next()
            d2.p r9 = (p070d2.p) r9
            if (r1 != 0) goto L24b
            c2.e r10 = r9.f56560b
            if (r10 != r15) goto L24b
            goto L238
        L24b:
            d2.f r10 = r9.f56566h
            boolean r10 = r10.f56543j
            if (r10 != 0) goto L253
        L251:
            r1 = 0
            goto L26e
        L253:
            d2.f r10 = r9.f56567i
            boolean r10 = r10.f56543j
            if (r10 != 0) goto L25e
            boolean r10 = r9 instanceof p070d2.j
            if (r10 != 0) goto L25e
            goto L251
        L25e:
            d2.g r10 = r9.f56563e
            boolean r10 = r10.f56543j
            if (r10 != 0) goto L238
            boolean r10 = r9 instanceof p070d2.c
            if (r10 != 0) goto L238
            boolean r9 = r9 instanceof p070d2.j
            if (r9 != 0) goto L238
            goto L251
        L26d:
            r1 = 1
        L26e:
            r15.S(r11)
            r15.U(r12)
            r9 = r1
            r1 = 1073741824(0x40000000, float:2.0)
            r6 = 2
            goto L304
        L27a:
            r18 = r1
            r19 = r6
            boolean r1 = r13.f56527b
            c2.f r6 = r13.f56526a
            if (r1 == 0) goto L2d3
            java.util.ArrayList<c2.e> r1 = r6.f36557v0
            java.util.Iterator r1 = r1.iterator()
        L28a:
            boolean r10 = r1.hasNext()
            if (r10 == 0) goto L2b3
            java.lang.Object r10 = r1.next()
            c2.e r10 = (p048c2.e) r10
            r10.m()
            r11 = 0
            r10.f36427a = r11
            d2.l r12 = r10.f36433d
            d2.g r14 = r12.f56563e
            r14.f56543j = r11
            r12.f56565g = r11
            r12.n()
            d2.n r10 = r10.f36435e
            d2.g r12 = r10.f56563e
            r12.f56543j = r11
            r10.f56565g = r11
            r10.m()
            goto L28a
        L2b3:
            r11 = 0
            r6.m()
            r6.f36427a = r11
            d2.l r1 = r6.f36433d
            d2.g r10 = r1.f56563e
            r10.f56543j = r11
            r1.f56565g = r11
            r1.n()
            d2.n r1 = r6.f36435e
            d2.g r10 = r1.f56563e
            r10.f56543j = r11
            r1.f56565g = r11
            r1.m()
            r13.c()
            goto L2d4
        L2d3:
            r11 = 0
        L2d4:
            c2.f r1 = r13.f56529d
            r13.b(r1)
            r6.f36430b0 = r11
            r6.f36432c0 = r11
            d2.l r1 = r6.f36433d
            d2.f r1 = r1.f56566h
            r1.d(r11)
            d2.n r1 = r6.f36435e
            d2.f r1 = r1.f56566h
            r1.d(r11)
            r1 = 1073741824(0x40000000, float:2.0)
            if (r2 != r1) goto L2f6
            boolean r6 = r0.c0(r11, r9)
            r10 = r6
            r6 = 1
            goto L2f8
        L2f6:
            r6 = 0
            r10 = 1
        L2f8:
            if (r3 != r1) goto L303
            r11 = 1
            boolean r9 = r0.c0(r11, r9)
            r9 = r9 & r10
            int r6 = r6 + 1
            goto L304
        L303:
            r9 = r10
        L304:
            if (r9 == 0) goto L31a
            if (r2 != r1) goto L30a
            r2 = 1
            goto L30b
        L30a:
            r2 = 0
        L30b:
            if (r3 != r1) goto L30f
            r1 = 1
            goto L310
        L30f:
            r1 = 0
        L310:
            r0.X(r2, r1)
            goto L31a
        L314:
            r18 = r1
            r19 = r6
            r6 = 0
            r9 = 0
        L31a:
            if (r9 == 0) goto L31f
            r1 = 2
            if (r6 == r1) goto L577
        L31f:
            int r1 = r0.f36481I0
            if (r19 <= 0) goto L3c3
            java.util.ArrayList<c2.e> r2 = r0.f36557v0
            int r2 = r2.size()
            r3 = 64
            boolean r3 = r0.f0(r3)
            d2.b$b r6 = r0.f36493z0
            r10 = 0
        L332:
            if (r10 >= r2) goto L3c0
            java.util.ArrayList<c2.e> r9 = r0.f36557v0
            java.lang.Object r9 = r9.get(r10)
            c2.e r9 = (p048c2.e) r9
            boolean r11 = r9 instanceof p048c2.h
            if (r11 == 0) goto L342
            goto L3bc
        L342:
            boolean r11 = r9 instanceof p048c2.a
            if (r11 == 0) goto L348
            goto L3bc
        L348:
            boolean r11 = r9.f36408H
            if (r11 == 0) goto L34e
            goto L3bc
        L34e:
            if (r3 == 0) goto L365
            d2.l r11 = r9.f36433d
            if (r11 == 0) goto L365
            d2.n r12 = r9.f36435e
            if (r12 == 0) goto L365
            d2.g r11 = r11.f56563e
            boolean r11 = r11.f56543j
            if (r11 == 0) goto L365
            d2.g r11 = r12.f56563e
            boolean r11 = r11.f56543j
            if (r11 == 0) goto L365
            goto L3bc
        L365:
            r11 = 0
            c2.e$b r12 = r9.o(r11)
            r11 = 1
            c2.e$b r13 = r9.o(r11)
            c2.e$b r14 = c2.e.b.MATCH_CONSTRAINT
            if (r12 != r14) goto L37f
            int r15 = r9.f36462s
            if (r15 == r11) goto L37f
            if (r13 != r14) goto L37f
            int r15 = r9.f36464t
            if (r15 == r11) goto L37f
            r15 = r11
            goto L380
        L37f:
            r15 = 0
        L380:
            if (r15 != 0) goto L3b5
            boolean r16 = r0.f0(r11)
            if (r16 == 0) goto L3b5
            boolean r11 = r9 instanceof p048c2.m
            if (r11 != 0) goto L3b5
            if (r12 != r14) goto L39b
            int r11 = r9.f36462s
            if (r11 != 0) goto L39b
            if (r13 == r14) goto L39b
            boolean r11 = r9.C()
            if (r11 != 0) goto L39b
            r15 = 1
        L39b:
            if (r13 != r14) goto L3aa
            int r11 = r9.f36464t
            if (r11 != 0) goto L3aa
            if (r12 == r14) goto L3aa
            boolean r11 = r9.C()
            if (r11 != 0) goto L3aa
            r15 = 1
        L3aa:
            if (r12 == r14) goto L3ae
            if (r13 != r14) goto L3b5
        L3ae:
            float r11 = r9.f36426Z
            int r11 = (r11 > r22 ? 1 : (r11 == r22 ? 0 : -1))
            if (r11 <= 0) goto L3b5
            r15 = 1
        L3b5:
            if (r15 == 0) goto L3b8
            goto L3bc
        L3b8:
            r11 = 0
            r4.a(r11, r9, r6)
        L3bc:
            int r10 = r10 + 1
            goto L332
        L3c0:
            r6.a()
        L3c3:
            r4.c(r0)
            java.util.ArrayList<c2.e> r2 = r4.f56512a
            int r3 = r2.size()
            r11 = 0
            if (r19 <= 0) goto L3d2
            r4.b(r0, r11, r7, r8)
        L3d2:
            if (r3 <= 0) goto L56d
            c2.e$b[] r6 = r0.f36422V
            r9 = r6[r11]
            c2.e$b r10 = c2.e.b.WRAP_CONTENT
            if (r9 != r10) goto L3e0
            r9 = 1
        L3dd:
            r17 = 1
            goto L3e2
        L3e0:
            r9 = r11
            goto L3dd
        L3e2:
            r6 = r6[r17]
            if (r6 != r10) goto L3e8
            r10 = 1
            goto L3e9
        L3e8:
            r10 = r11
        L3e9:
            int r6 = r0.v()
            c2.f r12 = r4.f56514c
            int r13 = r12.f36436e0
            int r6 = java.lang.Math.max(r6, r13)
            int r13 = r0.p()
            int r12 = r12.f36438f0
            int r12 = java.lang.Math.max(r13, r12)
            r13 = r11
            r14 = r12
            r12 = r13
        L402:
            if (r12 >= r3) goto L493
            java.lang.Object r15 = r2.get(r12)
            c2.e r15 = (p048c2.e) r15
            boolean r11 = r15 instanceof p048c2.m
            if (r11 != 0) goto L414
            r22 = r9
            r23 = r10
            goto L48a
        L414:
            int r11 = r15.v()
            r22 = r9
            int r9 = r15.p()
            r23 = r10
            r10 = 1
            boolean r16 = r4.a(r10, r15, r5)
            r10 = r13 | r16
            int r13 = r15.v()
            r24 = r10
            int r10 = r15.p()
            if (r13 == r11) goto L459
            r15.W(r13)
            if (r22 == 0) goto L457
            int r11 = r15.w()
            int r13 = r15.f36424X
            int r11 = r11 + r13
            if (r11 <= r6) goto L457
            int r11 = r15.w()
            int r13 = r15.f36424X
            int r11 = r11 + r13
            c2.d$a r13 = c2.d.a.RIGHT
            c2.d r13 = r15.n(r13)
            int r13 = r13.e()
            int r13 = r13 + r11
            int r6 = java.lang.Math.max(r6, r13)
        L457:
            r11 = 1
            goto L45b
        L459:
            r11 = r24
        L45b:
            if (r10 == r9) goto L483
            r15.R(r10)
            if (r23 == 0) goto L481
            int r9 = r15.x()
            int r10 = r15.f36425Y
            int r9 = r9 + r10
            if (r9 <= r14) goto L481
            int r9 = r15.x()
            int r10 = r15.f36425Y
            int r9 = r9 + r10
            c2.d$a r10 = c2.d.a.BOTTOM
            c2.d r10 = r15.n(r10)
            int r10 = r10.e()
            int r10 = r10 + r9
            int r14 = java.lang.Math.max(r14, r10)
        L481:
            r10 = 1
            goto L484
        L483:
            r10 = r11
        L484:
            c2.m r15 = (p048c2.m) r15
            boolean r9 = r15.f36549D0
            r9 = r9 | r10
            r13 = r9
        L48a:
            int r12 = r12 + 1
            r9 = r22
            r10 = r23
            r11 = 0
            goto L402
        L493:
            r22 = r9
            r23 = r10
            r9 = 0
        L498:
            r10 = 2
            if (r9 >= r10) goto L56d
            r11 = 0
        L49c:
            if (r11 >= r3) goto L55b
            java.lang.Object r12 = r2.get(r11)
            c2.e r12 = (p048c2.e) r12
            boolean r15 = r12 instanceof p048c2.i
            if (r15 == 0) goto L4ac
            boolean r15 = r12 instanceof p048c2.m
            if (r15 == 0) goto L4cf
        L4ac:
            boolean r15 = r12 instanceof p048c2.h
            if (r15 == 0) goto L4b1
            goto L4cf
        L4b1:
            int r15 = r12.f36446j0
            r10 = 8
            if (r15 != r10) goto L4b8
            goto L4cf
        L4b8:
            if (r18 == 0) goto L4cb
            d2.l r10 = r12.f36433d
            d2.g r10 = r10.f56563e
            boolean r10 = r10.f56543j
            if (r10 == 0) goto L4cb
            d2.n r10 = r12.f36435e
            d2.g r10 = r10.f56563e
            boolean r10 = r10.f56543j
            if (r10 == 0) goto L4cb
            goto L4cf
        L4cb:
            boolean r10 = r12 instanceof p048c2.m
            if (r10 == 0) goto L4d5
        L4cf:
            r16 = r2
            r24 = r3
            goto L552
        L4d5:
            int r10 = r12.v()
            int r15 = r12.p()
            r16 = r2
            int r2 = r12.f36434d0
            r24 = r3
            r3 = 1
            if (r9 != r3) goto L4e7
            r3 = 2
        L4e7:
            boolean r3 = r4.a(r3, r12, r5)
            r3 = r3 | r13
            int r13 = r12.v()
            r25 = r3
            int r3 = r12.p()
            if (r13 == r10) goto L51e
            r12.W(r13)
            if (r22 == 0) goto L51c
            int r10 = r12.w()
            int r13 = r12.f36424X
            int r10 = r10 + r13
            if (r10 <= r6) goto L51c
            int r10 = r12.w()
            int r13 = r12.f36424X
            int r10 = r10 + r13
            c2.d$a r13 = c2.d.a.RIGHT
            c2.d r13 = r12.n(r13)
            int r13 = r13.e()
            int r13 = r13 + r10
            int r6 = java.lang.Math.max(r6, r13)
        L51c:
            r10 = 1
            goto L520
        L51e:
            r10 = r25
        L520:
            if (r3 == r15) goto L547
            r12.R(r3)
            if (r23 == 0) goto L546
            int r3 = r12.x()
            int r10 = r12.f36425Y
            int r3 = r3 + r10
            if (r3 <= r14) goto L546
            int r3 = r12.x()
            int r10 = r12.f36425Y
            int r3 = r3 + r10
            c2.d$a r10 = c2.d.a.BOTTOM
            c2.d r10 = r12.n(r10)
            int r10 = r10.e()
            int r10 = r10 + r3
            int r14 = java.lang.Math.max(r14, r10)
        L546:
            r10 = 1
        L547:
            boolean r3 = r12.f36406F
            if (r3 == 0) goto L551
            int r3 = r12.f36434d0
            if (r2 == r3) goto L551
            r13 = 1
            goto L552
        L551:
            r13 = r10
        L552:
            int r11 = r11 + 1
            r3 = r24
            r2 = r16
            r10 = 2
            goto L49c
        L55b:
            r16 = r2
            r24 = r3
            if (r13 == 0) goto L56d
            int r9 = r9 + 1
            r4.b(r0, r9, r7, r8)
            r3 = r24
            r2 = r16
            r13 = 0
            goto L498
        L56d:
            r0.f36481I0 = r1
            r1 = 512(0x200, float:7.17E-43)
            boolean r0 = r0.f0(r1)
            V1.d.f23333q = r0
        L577:
            return
    }

    public final boolean f0(int r1) {
            r0 = this;
            int r0 = r0.f36481I0
            r0 = r0 & r1
            if (r0 != r1) goto L7
            r0 = 1
            return r0
        L7:
            r0 = 0
            return r0
    }

    @Override // p048c2.e
    public final void s(java.lang.StringBuilder r4) {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r3.f36447k
            r0.append(r1)
            java.lang.String r1 = ":{\n"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r4.append(r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "  actualWidth:"
            r0.<init>(r1)
            int r1 = r3.f36424X
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r4.append(r0)
            java.lang.String r0 = "\n"
            r4.append(r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "  actualHeight:"
            r1.<init>(r2)
            int r2 = r3.f36425Y
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r4.append(r1)
            r4.append(r0)
            java.util.ArrayList<c2.e> r3 = r3.f36557v0
            java.util.Iterator r3 = r3.iterator()
        L4a:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L5f
            java.lang.Object r0 = r3.next()
            c2.e r0 = (p048c2.e) r0
            r0.s(r4)
            java.lang.String r0 = ",\n"
            r4.append(r0)
            goto L4a
        L5f:
            java.lang.String r3 = "}"
            r4.append(r3)
            return
    }
}
