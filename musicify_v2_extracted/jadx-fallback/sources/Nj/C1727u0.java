package Nj;

/* JADX INFO: renamed from: Nj.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1727u0 implements Re.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13663a;

    public /* synthetic */ C1727u0(int r1) {
            r0 = this;
            r0.f13663a = r1
            r0.<init>()
            return
    }

    public static final O1.e b(android.content.Context r3) {
            android.content.res.Resources r0 = r3.getResources()
            android.content.res.Configuration r0 = r0.getConfiguration()
            float r0 = r0.fontScale
            O1.e r1 = new O1.e
            android.content.res.Resources r3 = r3.getResources()
            android.util.DisplayMetrics r3 = r3.getDisplayMetrics()
            float r3 = r3.density
            P1.a r2 = P1.b.a(r0)
            if (r2 != 0) goto L21
            O1.o r2 = new O1.o
            r2.<init>(r0)
        L21:
            r1.<init>(r3, r0, r2)
            return r1
    }

    public static Nj.C1725t0 c() {
            Nj.t0 r0 = new Nj.t0
            r1 = 0
            r0.<init>(r1)
            return r0
    }

    public static final long d(int r4, int r5) {
            if (r4 < 0) goto L5
            if (r5 < 0) goto L5
            goto L23
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "start and end cannot be negative. [start: "
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r1 = ", end: "
            r0.append(r1)
            r0.append(r5)
            r1 = 93
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            F1.a.a(r0)
        L23:
            long r0 = (long) r4
            r4 = 32
            long r0 = r0 << r4
            long r4 = (long) r5
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            long r4 = r4 | r0
            int r0 = p507z1.W.f86328c
            return r4
    }

    public static final void e(p108ei.e r1, java.util.concurrent.CancellationException r2) {
            Nj.r0$a r0 = Nj.InterfaceC1721r0.a.f13653a
            ei.e$a r1 = r1.get(r0)
            Nj.r0 r1 = (Nj.InterfaceC1721r0) r1
            if (r1 == 0) goto Ld
            r1.a(r2)
        Ld:
            return
    }

    public static void f(Nj.InterfaceC1721r0 r1, java.lang.String r2) {
            r0 = 0
            java.util.concurrent.CancellationException r2 = L0.a.c(r2, r0)
            r1.a(r2)
            return
    }

    public static final java.lang.Object g(Nj.InterfaceC1721r0 r1, p150gi.c r2) {
            r0 = 0
            r1.a(r0)
            java.lang.Object r1 = r1.L(r2)
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            if (r1 != r2) goto Ld
            return r1
        Ld:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    public static final long h(int r5, long r6) {
            int r0 = p507z1.W.f86328c
            r0 = 32
            long r0 = r6 >> r0
            int r0 = (int) r0
            r1 = 0
            if (r0 >= 0) goto Lc
            r2 = r1
            goto Ld
        Lc:
            r2 = r0
        Ld:
            if (r2 <= r5) goto L10
            r2 = r5
        L10:
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r6
            int r3 = (int) r3
            if (r3 >= 0) goto L1a
            goto L1b
        L1a:
            r1 = r3
        L1b:
            if (r1 <= r5) goto L1e
            goto L1f
        L1e:
            r5 = r1
        L1f:
            if (r2 != r0) goto L25
            if (r5 == r3) goto L24
            goto L25
        L24:
            return r6
        L25:
            long r5 = d(r2, r5)
            return r5
    }

    public static final void i(p108ei.e r1) {
            Nj.r0$a r0 = Nj.InterfaceC1721r0.a.f13653a
            ei.e$a r1 = r1.get(r0)
            Nj.r0 r1 = (Nj.InterfaceC1721r0) r1
            if (r1 == 0) goto L16
            boolean r0 = r1.isActive()
            if (r0 == 0) goto L11
            goto L16
        L11:
            java.util.concurrent.CancellationException r1 = r1.i()
            throw r1
        L16:
            return
    }

    public static java.lang.String j(java.util.ArrayList r4) {
            java.util.Iterator r4 = r4.iterator()
            r0 = 0
            r1 = 0
        L6:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L44
            java.lang.Object r2 = r4.next()
            t4.o r2 = (p394t4.o) r2
            t4.l r2 = r2.f76052a
            z3.r r2 = r2.f76026g
            java.lang.String r2 = r2.f86915o
            boolean r3 = p509z3.A.m(r2)
            if (r3 == 0) goto L21
            java.lang.String r4 = "video/mp4"
            return r4
        L21:
            boolean r3 = p509z3.A.i(r2)
            if (r3 == 0) goto L29
            r0 = 1
            goto L6
        L29:
            boolean r3 = p509z3.A.k(r2)
            if (r3 == 0) goto L6
            java.lang.String r3 = "image/heic"
            boolean r3 = java.util.Objects.equals(r2, r3)
            if (r3 == 0) goto L3a
            java.lang.String r1 = "image/heif"
            goto L6
        L3a:
            java.lang.String r3 = "image/avif"
            boolean r2 = java.util.Objects.equals(r2, r3)
            if (r2 == 0) goto L6
            r1 = r3
            goto L6
        L44:
            if (r0 == 0) goto L49
            java.lang.String r4 = "audio/mp4"
            return r4
        L49:
            if (r1 == 0) goto L4c
            return r1
        L4c:
            java.lang.String r4 = "application/mp4"
            return r4
    }

    public static final Nj.InterfaceC1721r0 k(p108ei.e r3) {
            Nj.r0$a r0 = Nj.InterfaceC1721r0.a.f13653a
            ei.e$a r0 = r3.get(r0)
            Nj.r0 r0 = (Nj.InterfaceC1721r0) r0
            if (r0 == 0) goto Lb
            return r0
        Lb:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Current context doesn't contain Job in it: "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
    }

    public static Nj.InterfaceC1688a0 l(Nj.InterfaceC1721r0 r9, Nj.AbstractC1731w0 r10) {
            boolean r0 = r9 instanceof Nj.C1733x0
            r1 = 1
            if (r0 == 0) goto Lc
            Nj.x0 r9 = (Nj.C1733x0) r9
            Nj.a0 r9 = r9.k0(r1, r10)
            return r9
        Lc:
            boolean r0 = r10.i()
            Nj.v0 r2 = new Nj.v0
            java.lang.Class<Nj.w0> r5 = Nj.AbstractC1731w0.class
            java.lang.String r6 = "invoke"
            r3 = 1
            java.lang.String r7 = "invoke(Ljava/lang/Throwable;)V"
            r8 = 0
            r4 = r10
            r2.<init>(r3, r4, r5, r6, r7, r8)
            Nj.a0 r9 = r9.S(r0, r1, r2)
            return r9
    }

    public static final boolean m(p108ei.e r1) {
            Nj.r0$a r0 = Nj.InterfaceC1721r0.a.f13653a
            ei.e$a r1 = r1.get(r0)
            Nj.r0 r1 = (Nj.InterfaceC1721r0) r1
            if (r1 == 0) goto Lf
            boolean r1 = r1.isActive()
            return r1
        Lf:
            r1 = 1
            return r1
    }

    public static final p252m1.InterfaceC5436b0 n(S.W0 r25, int r26, int r27, int r28, int r29, int r30, p252m1.InterfaceC5440d0 r31, java.util.List r32, p252m1.y0[] r33, int r34, int r35, int[] r36, int r37) {
            r0 = r25
            r1 = r28
            r2 = r29
            r3 = r30
            r4 = r32
            r10 = r35
            long r5 = (long) r3
            int r7 = r10 - r34
            int[] r8 = new int[r7]
            r12 = r34
            r9 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
        L1d:
            r19 = 0
            r20 = 1
            if (r12 >= r10) goto Laa
            java.lang.Object r21 = r4.get(r12)
            r11 = r21
            m1.Z r11 = (p252m1.Z) r11
            r22 = r5
            S.X0 r5 = com.apple.android.music.library3.X0.d(r11)
            float r6 = com.apple.android.music.library3.X0.e(r5)
            if (r14 != 0) goto L49
            if (r5 == 0) goto L3c
            S.F r5 = r5.f18703c
            goto L3e
        L3c:
            r5 = r19
        L3e:
            if (r5 == 0) goto L43
            boolean r5 = r5 instanceof S.F.a
            goto L44
        L43:
            r5 = 0
        L44:
            if (r5 == 0) goto L47
            goto L49
        L47:
            r14 = 0
            goto L4b
        L49:
            r14 = r20
        L4b:
            int r5 = (r6 > r18 ? 1 : (r6 == r18 ? 0 : -1))
            if (r5 <= 0) goto L56
            float r17 = r17 + r6
            int r13 = r13 + 1
            r21 = r12
            goto La4
        L56:
            int r5 = r1 - r15
            r6 = r33[r12]
            r16 = r5
            if (r6 != 0) goto L80
            r5 = 2147483647(0x7fffffff, float:NaN)
            if (r1 != r5) goto L6c
            r21 = r12
            r24 = r13
            r5 = 2147483647(0x7fffffff, float:NaN)
        L6a:
            r6 = 0
            goto L77
        L6c:
            r21 = r12
            r24 = r13
            if (r16 >= 0) goto L74
            r5 = 0
            goto L6a
        L74:
            r5 = r16
            goto L6a
        L77:
            long r12 = r0.c(r6, r5, r2, r6)
            m1.y0 r6 = r11.z(r12)
            goto L84
        L80:
            r21 = r12
            r24 = r13
        L84:
            int r5 = r0.d(r6)
            int r11 = r0.a(r6)
            int r12 = r21 - r34
            r8[r12] = r5
            int r12 = r16 - r5
            if (r12 >= 0) goto L95
            r12 = 0
        L95:
            int r16 = java.lang.Math.min(r3, r12)
            int r5 = r5 + r16
            int r15 = r15 + r5
            int r9 = java.lang.Math.max(r9, r11)
            r33[r21] = r6
            r13 = r24
        La4:
            int r12 = r21 + 1
            r5 = r22
            goto L1d
        Laa:
            r22 = r5
            r24 = r13
            if (r24 != 0) goto Lb5
            int r15 = r15 - r16
            r6 = 0
            goto L183
        Lb5:
            r5 = 2147483647(0x7fffffff, float:NaN)
            if (r1 == r5) goto Lbc
            r3 = r1
            goto Lbe
        Lbc:
            r3 = r26
        Lbe:
            int r13 = r24 + (-1)
            long r5 = (long) r13
            long r5 = r5 * r22
            int r3 = r3 - r15
            long r11 = (long) r3
            long r11 = r11 - r5
            r22 = 0
            int r3 = (r11 > r22 ? 1 : (r11 == r22 ? 0 : -1))
            if (r3 >= 0) goto Lce
            r11 = r22
        Lce:
            float r3 = (float) r11
            float r3 = r3 / r17
            r13 = r34
        Ld3:
            if (r13 >= r10) goto Lf4
            java.lang.Object r16 = r4.get(r13)
            m1.Z r16 = (p252m1.Z) r16
            S.X0 r16 = com.apple.android.music.library3.X0.d(r16)
            float r16 = com.apple.android.music.library3.X0.e(r16)
            float r16 = r16 * r3
            int r1 = java.lang.Math.round(r16)
            r16 = r5
            long r5 = (long) r1
            long r11 = r11 - r5
            int r13 = r13 + 1
            r1 = r28
            r5 = r16
            goto Ld3
        Lf4:
            r16 = r5
            r1 = r34
            r6 = 0
        Lf9:
            if (r1 >= r10) goto L177
            r5 = r33[r1]
            if (r5 != 0) goto L167
            java.lang.Object r5 = r4.get(r1)
            m1.Z r5 = (p252m1.Z) r5
            S.X0 r13 = com.apple.android.music.library3.X0.d(r5)
            float r21 = com.apple.android.music.library3.X0.e(r13)
            int r22 = (r21 > r18 ? 1 : (r21 == r18 ? 0 : -1))
            if (r22 <= 0) goto L114
            r22 = r20
            goto L116
        L114:
            r22 = 0
        L116:
            if (r22 != 0) goto L11d
            java.lang.String r22 = "All weights <= 0 should have placeables"
            T.a.b(r22)
        L11d:
            r22 = r1
            int r1 = java.lang.Long.signum(r11)
            r30 = r3
            long r3 = (long) r1
            long r11 = r11 - r3
            float r3 = r30 * r21
            int r3 = java.lang.Math.round(r3)
            int r3 = r3 + r1
            r1 = 0
            int r3 = java.lang.Math.max(r1, r3)
            if (r13 == 0) goto L138
            boolean r4 = r13.f18702b
            goto L13a
        L138:
            r4 = r20
        L13a:
            if (r4 == 0) goto L145
            r4 = 2147483647(0x7fffffff, float:NaN)
            if (r3 == r4) goto L148
            r13 = r3
        L142:
            r1 = r20
            goto L14a
        L145:
            r4 = 2147483647(0x7fffffff, float:NaN)
        L148:
            r13 = r1
            goto L142
        L14a:
            long r3 = r0.c(r13, r3, r2, r1)
            m1.y0 r3 = r5.z(r3)
            int r4 = r0.d(r3)
            int r5 = r0.a(r3)
            int r13 = r22 - r34
            r8[r13] = r4
            int r6 = r6 + r4
            int r4 = java.lang.Math.max(r9, r5)
            r33[r22] = r3
            r9 = r4
            goto L16d
        L167:
            r22 = r1
            r30 = r3
            r1 = r20
        L16d:
            int r3 = r22 + 1
            r4 = r32
            r20 = r1
            r1 = r3
            r3 = r30
            goto Lf9
        L177:
            long r1 = (long) r6
            long r1 = r1 + r16
            int r6 = (int) r1
            int r1 = r28 - r15
            if (r6 >= 0) goto L180
            r6 = 0
        L180:
            if (r6 <= r1) goto L183
            r6 = r1
        L183:
            if (r14 == 0) goto L1d3
            r3 = r34
            r1 = 0
            r2 = 0
        L189:
            if (r3 >= r10) goto L1d1
            r4 = r33[r3]
            kotlin.jvm.internal.l.d(r4)
            java.lang.Object r5 = r4.d()
            boolean r11 = r5 instanceof S.X0
            if (r11 == 0) goto L19b
            S.X0 r5 = (S.X0) r5
            goto L19d
        L19b:
            r5 = r19
        L19d:
            if (r5 == 0) goto L1a2
            S.F r5 = r5.f18703c
            goto L1a4
        L1a2:
            r5 = r19
        L1a4:
            if (r5 == 0) goto L1ab
            java.lang.Integer r5 = r5.b(r4)
            goto L1ad
        L1ab:
            r5 = r19
        L1ad:
            if (r5 == 0) goto L1ce
            int r11 = r5.intValue()
            int r4 = r0.a(r4)
            r12 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r11 == r12) goto L1c0
            int r5 = r5.intValue()
            goto L1c1
        L1c0:
            r5 = 0
        L1c1:
            int r1 = java.lang.Math.max(r1, r5)
            if (r11 == r12) goto L1c8
            goto L1c9
        L1c8:
            r11 = r4
        L1c9:
            int r4 = r4 - r11
            int r2 = java.lang.Math.max(r2, r4)
        L1ce:
            int r3 = r3 + 1
            goto L189
        L1d1:
            r3 = r1
            goto L1d5
        L1d3:
            r2 = 0
            r3 = 0
        L1d5:
            int r15 = r15 + r6
            if (r15 >= 0) goto L1dc
            r11 = 0
        L1d9:
            r1 = r26
            goto L1de
        L1dc:
            r11 = r15
            goto L1d9
        L1de:
            int r5 = java.lang.Math.max(r11, r1)
            int r2 = r2 + r3
            r1 = r27
            int r1 = java.lang.Math.max(r1, r2)
            int r6 = java.lang.Math.max(r9, r1)
            int[] r4 = new int[r7]
            r2 = r31
            r0.b(r5, r8, r4, r2)
            r1 = r33
            r9 = r34
            r7 = r36
            r8 = r37
            m1.b0 r0 = r0.e(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return r0
    }

    public static final java.lang.String o(long r1, java.lang.CharSequence r3) {
            int r0 = p507z1.W.g(r1)
            int r1 = p507z1.W.f(r1)
            java.lang.CharSequence r1 = r3.subSequence(r0, r1)
            java.lang.String r1 = r1.toString()
            return r1
    }

    public static final kotlin.Pair p(java.lang.Object r1, java.lang.Object r2) {
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r1, r2)
            return r0
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r2 = this;
            int r2 = r2.f13663a
            switch(r2) {
                case 3: goto L16;
                default: goto L5;
            }
        L5:
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            long r0 = r2.Y()
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            return r2
        L16:
            com.google.android.gms.internal.measurement.m5 r2 = com.google.android.gms.internal.measurement.C4649m5.f53824b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.q5 r2 = (com.google.android.gms.internal.measurement.InterfaceC4677q5) r2
            boolean r2 = r2.a()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
    }
}
