package p048c2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends p048c2.j {

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public boolean f36372A0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public int f36373x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public boolean f36374y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int f36375z0;

    public a() {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.f36373x0 = r0
            r1 = 1
            r2.f36374y0 = r1
            r2.f36375z0 = r0
            r2.f36372A0 = r0
            return
    }

    @Override // p048c2.e
    public final boolean F() {
            r0 = this;
            boolean r0 = r0.f36372A0
            return r0
    }

    @Override // p048c2.e
    public final boolean G() {
            r0 = this;
            boolean r0 = r0.f36372A0
            return r0
    }

    public final boolean a0() {
            r8 = this;
            r0 = 1
            r1 = 0
            r3 = r0
            r2 = r1
        L4:
            int r4 = r8.f36544w0
            r5 = 3
            r6 = 2
            if (r2 >= r4) goto L37
            c2.e[] r4 = r8.f36543v0
            r4 = r4[r2]
            boolean r7 = r8.f36374y0
            if (r7 != 0) goto L19
            boolean r7 = r4.g()
            if (r7 != 0) goto L19
            goto L34
        L19:
            int r7 = r8.f36373x0
            if (r7 == 0) goto L1f
            if (r7 != r0) goto L27
        L1f:
            boolean r7 = r4.F()
            if (r7 != 0) goto L27
        L25:
            r3 = r1
            goto L34
        L27:
            int r7 = r8.f36373x0
            if (r7 == r6) goto L2d
            if (r7 != r5) goto L34
        L2d:
            boolean r4 = r4.G()
            if (r4 != 0) goto L34
            goto L25
        L34:
            int r2 = r2 + 1
            goto L4
        L37:
            if (r3 == 0) goto Le6
            if (r4 <= 0) goto Le6
            r2 = r1
            r3 = r2
        L3d:
            int r4 = r8.f36544w0
            if (r1 >= r4) goto Ld2
            c2.e[] r4 = r8.f36543v0
            r4 = r4[r1]
            boolean r7 = r8.f36374y0
            if (r7 != 0) goto L51
            boolean r7 = r4.g()
            if (r7 != 0) goto L51
            goto Lce
        L51:
            if (r3 != 0) goto L89
            int r3 = r8.f36373x0
            if (r3 != 0) goto L62
            c2.d$a r2 = c2.d.a.LEFT
            c2.d r2 = r4.n(r2)
            int r2 = r2.d()
            goto L88
        L62:
            if (r3 != r0) goto L6f
            c2.d$a r2 = c2.d.a.RIGHT
            c2.d r2 = r4.n(r2)
            int r2 = r2.d()
            goto L88
        L6f:
            if (r3 != r6) goto L7c
            c2.d$a r2 = c2.d.a.TOP
            c2.d r2 = r4.n(r2)
            int r2 = r2.d()
            goto L88
        L7c:
            if (r3 != r5) goto L88
            c2.d$a r2 = c2.d.a.BOTTOM
            c2.d r2 = r4.n(r2)
            int r2 = r2.d()
        L88:
            r3 = r0
        L89:
            int r7 = r8.f36373x0
            if (r7 != 0) goto L9c
            c2.d$a r7 = c2.d.a.LEFT
            c2.d r4 = r4.n(r7)
            int r4 = r4.d()
            int r2 = java.lang.Math.min(r2, r4)
            goto Lce
        L9c:
            if (r7 != r0) goto Lad
            c2.d$a r7 = c2.d.a.RIGHT
            c2.d r4 = r4.n(r7)
            int r4 = r4.d()
            int r2 = java.lang.Math.max(r2, r4)
            goto Lce
        Lad:
            if (r7 != r6) goto Lbe
            c2.d$a r7 = c2.d.a.TOP
            c2.d r4 = r4.n(r7)
            int r4 = r4.d()
            int r2 = java.lang.Math.min(r2, r4)
            goto Lce
        Lbe:
            if (r7 != r5) goto Lce
            c2.d$a r7 = c2.d.a.BOTTOM
            c2.d r4 = r4.n(r7)
            int r4 = r4.d()
            int r2 = java.lang.Math.max(r2, r4)
        Lce:
            int r1 = r1 + 1
            goto L3d
        Ld2:
            int r1 = r8.f36375z0
            int r2 = r2 + r1
            int r1 = r8.f36373x0
            if (r1 == 0) goto Le0
            if (r1 != r0) goto Ldc
            goto Le0
        Ldc:
            r8.Q(r2, r2)
            goto Le3
        Le0:
            r8.P(r2, r2)
        Le3:
            r8.f36372A0 = r0
            return r0
        Le6:
            return r1
    }

    public final int b0() {
            r2 = this;
            int r2 = r2.f36373x0
            if (r2 == 0) goto L10
            r0 = 1
            if (r2 == r0) goto L10
            r1 = 2
            if (r2 == r1) goto Lf
            r1 = 3
            if (r2 == r1) goto Lf
            r2 = -1
            return r2
        Lf:
            return r0
        L10:
            r2 = 0
            return r2
    }

    @Override // p048c2.e
    public final void f(V1.d r17, boolean r18) {
            r16 = this;
            r0 = r16
            r1 = r17
            c2.d[] r2 = r0.f36419S
            c2.d r3 = r0.f36411K
            r4 = 0
            r2[r4] = r3
            c2.d r5 = r0.f36412L
            r6 = 2
            r2[r6] = r5
            c2.d r7 = r0.f36413M
            r8 = 1
            r2[r8] = r7
            c2.d r9 = r0.f36414N
            r10 = 3
            r2[r10] = r9
            r11 = r4
        L1b:
            int r12 = r2.length
            if (r11 >= r12) goto L29
            r12 = r2[r11]
            V1.g r13 = r1.k(r12)
            r12.f36400i = r13
            int r11 = r11 + 1
            goto L1b
        L29:
            int r11 = r0.f36373x0
            if (r11 < 0) goto L1e7
            r12 = 4
            if (r11 >= r12) goto L1e7
            r2 = r2[r11]
            boolean r11 = r0.f36372A0
            if (r11 != 0) goto L39
            r0.a0()
        L39:
            boolean r11 = r0.f36372A0
            if (r11 == 0) goto L68
            r0.f36372A0 = r4
            int r2 = r0.f36373x0
            if (r2 == 0) goto L59
            if (r2 != r8) goto L46
            goto L59
        L46:
            if (r2 == r6) goto L4a
            if (r2 != r10) goto L1e7
        L4a:
            V1.g r2 = r5.f36400i
            int r3 = r0.f36432c0
            r1.d(r2, r3)
            V1.g r2 = r9.f36400i
            int r0 = r0.f36432c0
            r1.d(r2, r0)
            return
        L59:
            V1.g r2 = r3.f36400i
            int r3 = r0.f36430b0
            r1.d(r2, r3)
            V1.g r2 = r7.f36400i
            int r0 = r0.f36430b0
            r1.d(r2, r0)
            return
        L68:
            r11 = r4
        L69:
            int r13 = r0.f36544w0
            if (r11 >= r13) goto Lb5
            c2.e[] r13 = r0.f36543v0
            r13 = r13[r11]
            boolean r14 = r0.f36374y0
            if (r14 != 0) goto L7c
            boolean r14 = r13.g()
            if (r14 != 0) goto L7c
            goto Lb1
        L7c:
            int r14 = r0.f36373x0
            if (r14 == 0) goto L82
            if (r14 != r8) goto L98
        L82:
            c2.e$b[] r15 = r13.f36422V
            r15 = r15[r4]
            c2.e$b r12 = c2.e.b.MATCH_CONSTRAINT
            if (r15 != r12) goto L98
            c2.d r12 = r13.f36411K
            c2.d r12 = r12.f36397f
            if (r12 == 0) goto L98
            c2.d r12 = r13.f36413M
            c2.d r12 = r12.f36397f
            if (r12 == 0) goto L98
        L96:
            r11 = r8
            goto Lb6
        L98:
            if (r14 == r6) goto L9c
            if (r14 != r10) goto Lb1
        L9c:
            c2.e$b[] r12 = r13.f36422V
            r12 = r12[r8]
            c2.e$b r14 = c2.e.b.MATCH_CONSTRAINT
            if (r12 != r14) goto Lb1
            c2.d r12 = r13.f36412L
            c2.d r12 = r12.f36397f
            if (r12 == 0) goto Lb1
            c2.d r12 = r13.f36414N
            c2.d r12 = r12.f36397f
            if (r12 == 0) goto Lb1
            goto L96
        Lb1:
            int r11 = r11 + 1
            r12 = 4
            goto L69
        Lb5:
            r11 = r4
        Lb6:
            boolean r12 = r3.g()
            if (r12 != 0) goto Lc5
            boolean r12 = r7.g()
            if (r12 == 0) goto Lc3
            goto Lc5
        Lc3:
            r12 = r4
            goto Lc6
        Lc5:
            r12 = r8
        Lc6:
            boolean r13 = r5.g()
            if (r13 != 0) goto Ld5
            boolean r13 = r9.g()
            if (r13 == 0) goto Ld3
            goto Ld5
        Ld3:
            r13 = r4
            goto Ld6
        Ld5:
            r13 = r8
        Ld6:
            if (r11 != 0) goto Lec
            int r11 = r0.f36373x0
            if (r11 != 0) goto Lde
            if (r12 != 0) goto Lea
        Lde:
            if (r11 != r6) goto Le2
            if (r13 != 0) goto Lea
        Le2:
            if (r11 != r8) goto Le6
            if (r12 != 0) goto Lea
        Le6:
            if (r11 != r10) goto Lec
            if (r13 == 0) goto Lec
        Lea:
            r11 = 5
            goto Led
        Lec:
            r11 = 4
        Led:
            r12 = r4
        Lee:
            int r13 = r0.f36544w0
            if (r12 >= r13) goto L15d
            c2.e[] r13 = r0.f36543v0
            r13 = r13[r12]
            boolean r14 = r0.f36374y0
            if (r14 != 0) goto L101
            boolean r14 = r13.g()
            if (r14 != 0) goto L101
            goto L157
        L101:
            c2.d[] r14 = r13.f36419S
            int r15 = r0.f36373x0
            r14 = r14[r15]
            V1.g r14 = r1.k(r14)
            int r15 = r0.f36373x0
            c2.d[] r13 = r13.f36419S
            r13 = r13[r15]
            r13.f36400i = r14
            c2.d r10 = r13.f36397f
            if (r10 == 0) goto L11e
            c2.e r10 = r10.f36395d
            if (r10 != r0) goto L11e
            int r10 = r13.f36398g
            goto L11f
        L11e:
            r10 = r4
        L11f:
            if (r15 == 0) goto L13a
            if (r15 != r6) goto L124
            goto L13a
        L124:
            V1.g r13 = r2.f36400i
            int r15 = r0.f36375z0
            int r15 = r15 + r10
            V1.b r6 = r1.l()
            V1.g r8 = r1.m()
            r8.f23360d = r4
            r6.c(r13, r14, r8, r15)
            r1.c(r6)
            goto L14f
        L13a:
            V1.g r6 = r2.f36400i
            int r8 = r0.f36375z0
            int r8 = r8 - r10
            V1.b r13 = r1.l()
            V1.g r15 = r1.m()
            r15.f23360d = r4
            r13.d(r6, r14, r15, r8)
            r1.c(r13)
        L14f:
            V1.g r6 = r2.f36400i
            int r8 = r0.f36375z0
            int r8 = r8 + r10
            r1.e(r6, r14, r8, r11)
        L157:
            int r12 = r12 + 1
            r6 = 2
            r8 = 1
            r10 = 3
            goto Lee
        L15d:
            int r2 = r0.f36373x0
            r6 = 8
            if (r2 != 0) goto L182
            V1.g r2 = r7.f36400i
            V1.g r5 = r3.f36400i
            r1.e(r2, r5, r4, r6)
            V1.g r2 = r3.f36400i
            c2.e r5 = r0.f36423W
            c2.d r5 = r5.f36413M
            V1.g r5 = r5.f36400i
            r6 = 4
            r1.e(r2, r5, r4, r6)
            V1.g r2 = r3.f36400i
            c2.e r0 = r0.f36423W
            c2.d r0 = r0.f36411K
            V1.g r0 = r0.f36400i
            r1.e(r2, r0, r4, r4)
            return
        L182:
            r8 = 1
            if (r2 != r8) goto L1a4
            V1.g r2 = r3.f36400i
            V1.g r5 = r7.f36400i
            r1.e(r2, r5, r4, r6)
            V1.g r2 = r3.f36400i
            c2.e r5 = r0.f36423W
            c2.d r5 = r5.f36411K
            V1.g r5 = r5.f36400i
            r6 = 4
            r1.e(r2, r5, r4, r6)
            V1.g r2 = r3.f36400i
            c2.e r0 = r0.f36423W
            c2.d r0 = r0.f36413M
            V1.g r0 = r0.f36400i
            r1.e(r2, r0, r4, r4)
            return
        L1a4:
            r3 = 2
            if (r2 != r3) goto L1c6
            V1.g r2 = r9.f36400i
            V1.g r3 = r5.f36400i
            r1.e(r2, r3, r4, r6)
            V1.g r2 = r5.f36400i
            c2.e r3 = r0.f36423W
            c2.d r3 = r3.f36414N
            V1.g r3 = r3.f36400i
            r6 = 4
            r1.e(r2, r3, r4, r6)
            V1.g r2 = r5.f36400i
            c2.e r0 = r0.f36423W
            c2.d r0 = r0.f36412L
            V1.g r0 = r0.f36400i
            r1.e(r2, r0, r4, r4)
            return
        L1c6:
            r3 = 3
            if (r2 != r3) goto L1e7
            V1.g r2 = r5.f36400i
            V1.g r3 = r9.f36400i
            r1.e(r2, r3, r4, r6)
            V1.g r2 = r5.f36400i
            c2.e r3 = r0.f36423W
            c2.d r3 = r3.f36412L
            V1.g r3 = r3.f36400i
            r6 = 4
            r1.e(r2, r3, r4, r6)
            V1.g r2 = r5.f36400i
            c2.e r0 = r0.f36423W
            c2.d r0 = r0.f36414N
            V1.g r0 = r0.f36400i
            r1.e(r2, r0, r4, r4)
        L1e7:
            return
    }

    @Override // p048c2.e
    public final boolean g() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // p048c2.j, p048c2.e
    public final void k(p048c2.e r1, java.util.HashMap<p048c2.e, p048c2.e> r2) {
            r0 = this;
            super.k(r1, r2)
            c2.a r1 = (p048c2.a) r1
            int r2 = r1.f36373x0
            r0.f36373x0 = r2
            boolean r2 = r1.f36374y0
            r0.f36374y0 = r2
            int r1 = r1.f36375z0
            r0.f36375z0 = r1
            return
    }

    @Override // p048c2.e
    public final java.lang.String toString() {
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[Barrier] "
            r0.<init>(r1)
            java.lang.String r1 = r4.f36449l0
            java.lang.String r2 = " {"
            java.lang.String r0 = J3.B.a(r0, r1, r2)
            r1 = 0
        L10:
            int r2 = r4.f36544w0
            if (r1 >= r2) goto L30
            c2.e[] r2 = r4.f36543v0
            r2 = r2[r1]
            if (r1 <= 0) goto L20
            java.lang.String r3 = ", "
            java.lang.String r0 = A.c.d(r0, r3)
        L20:
            java.lang.StringBuilder r0 = G3.f.c(r0)
            java.lang.String r2 = r2.f36449l0
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            int r1 = r1 + 1
            goto L10
        L30:
            java.lang.String r4 = "}"
            java.lang.String r4 = A.c.d(r0, r4)
            return r4
    }
}
