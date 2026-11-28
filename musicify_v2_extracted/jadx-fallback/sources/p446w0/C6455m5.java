package p446w0;

/* JADX INFO: renamed from: w0.m5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6455m5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p506z0.T f79408a = null;

    /* JADX INFO: renamed from: w0.m5$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ O0.i f79409a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ V0.f0 f79410b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f79411c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ float f79412d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ K.M f79413e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ float f79414f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> f79415g;

        public a(O0.i r1, V0.f0 r2, long r3, float r5, K.M r6, float r7, p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r8) {
                r0 = this;
                r0.<init>()
                r0.f79409a = r1
                r0.f79410b = r2
                r0.f79411c = r3
                r0.f79412d = r5
                r0.f79413e = r6
                r0.f79414f = r7
                r0.f79415g = r8
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r11, java.lang.Integer r12) {
                r10 = this;
                z0.n r11 = (p506z0.InterfaceC6988n) r11
                java.lang.Number r12 = (java.lang.Number) r12
                int r12 = r12.intValue()
                r0 = r12 & 3
                r1 = 2
                r2 = 1
                r3 = 0
                if (r0 == r1) goto L11
                r0 = r2
                goto L12
            L11:
                r0 = r3
            L12:
                r12 = r12 & r2
                boolean r12 = r11.s(r12, r0)
                if (r12 == 0) goto Lcd
                long r0 = r10.f79411c
                float r12 = r10.f79412d
                long r6 = p446w0.C6455m5.e(r0, r12, r11)
                z0.E1 r12 = p312p1.C5675o0.f67966h
                java.lang.Object r12 = r11.y(r12)
                float r0 = r10.f79414f
                O1.c r12 = (O1.c) r12
                float r9 = r12.A1(r0)
                K.M r8 = r10.f79413e
                O0.i r4 = r10.f79409a
                V0.f0 r5 = r10.f79410b
                O0.i r12 = p446w0.C6455m5.d(r4, r5, r6, r8, r9)
                java.lang.Object r0 = r11.A()
                z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
                if (r0 != r1) goto L4b
                K.D r0 = new K.D
                r4 = 8
                r0.<init>(r4)
                r11.t(r0)
            L4b:
                oi.l r0 = (p308oi.l) r0
                O0.i r12 = p447w1.v.b(r12, r3, r0)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                java.lang.Object r4 = r11.A()
                if (r4 != r1) goto L5e
                w0.l5 r4 = p446w0.C6448l5.f79354a
                r11.t(r4)
            L5e:
                androidx.compose.ui.input.pointer.PointerInputEventHandler r4 = (androidx.compose.ui.input.pointer.PointerInputEventHandler) r4
                O0.i r12 = p173i1.M.b(r12, r0, r4)
                O0.e r0 = O0.c.a.f14339a
                m1.a0 r0 = S.C2076l.d(r0, r2)
                int r1 = r11.K()
                z0.J0 r2 = r11.q()
                O0.i r12 = O0.h.c(r12, r11)
                o1.g$a r4 = p291o1.InterfaceC5563g.f66765I
                r4.getClass()
                o1.E$a r4 = p291o1.InterfaceC5563g.a.f66767b
                z0.c r5 = r11.k()
                if (r5 == 0) goto Lc8
                r11.G()
                boolean r5 = r11.g()
                if (r5 == 0) goto L90
                r11.H(r4)
                goto L93
            L90:
                r11.r()
            L93:
                o1.g$a$c r4 = p291o1.InterfaceC5563g.a.f66771f
                p506z0.H1.c(r0, r4, r11)
                o1.g$a$e r0 = p291o1.InterfaceC5563g.a.f66770e
                p506z0.H1.c(r2, r0, r11)
                o1.g$a$b r0 = p291o1.InterfaceC5563g.a.f66772g
                boolean r2 = r11.g()
                if (r2 != 0) goto Lb3
                java.lang.Object r2 = r11.A()
                java.lang.Integer r4 = java.lang.Integer.valueOf(r1)
                boolean r2 = kotlin.jvm.internal.l.c(r2, r4)
                if (r2 != 0) goto Lb6
            Lb3:
                F9.f.d(r1, r11, r1, r0)
            Lb6:
                o1.g$a$d r0 = p291o1.InterfaceC5563g.a.f66769d
                p506z0.H1.c(r12, r0, r11)
                java.lang.Integer r12 = java.lang.Integer.valueOf(r3)
                oi.p<z0.n, java.lang.Integer, kotlin.Unit> r10 = r10.f79415g
                r10.invoke(r11, r12)
                r11.u()
                goto Ld0
            Lc8:
                Nj.K.g()
                r10 = 0
                throw r10
            Lcd:
                r11.I()
            Ld0:
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
        }
    }

    static {
            cb.F r0 = new cb.F
            r1 = 2
            r0.<init>(r1)
            z0.T r1 = new z0.T
            r1.<init>(r0)
            p446w0.C6455m5.f79408a = r1
            return
    }

    public static final void a(O0.i r1, V0.f0 r2, long r3, long r5, float r7, float r8, K.M r9, p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r10, p506z0.InterfaceC6988n r11, int r12, int r13) {
            r12 = r13 & 1
            if (r12 == 0) goto L6
            O0.i$a r1 = O0.i.a.f14365a
        L6:
            r12 = r13 & 2
            if (r12 == 0) goto Lc
            V0.a0$a r2 = V0.a0.f23213a
        Lc:
            r12 = r13 & 4
            if (r12 == 0) goto L1a
            z0.E1 r3 = p446w0.C6478q0.f79637a
            java.lang.Object r3 = r11.y(r3)
            w0.o0 r3 = (p446w0.C6464o0) r3
            long r3 = r3.f79537p
        L1a:
            r12 = r13 & 8
            if (r12 == 0) goto L22
            long r5 = p446w0.C6478q0.b(r3, r11)
        L22:
            r12 = r13 & 16
            r0 = 0
            if (r12 == 0) goto L28
            float r7 = (float) r0
        L28:
            r12 = r13 & 32
            if (r12 == 0) goto L2d
            float r8 = (float) r0
        L2d:
            r12 = r13 & 64
            if (r12 == 0) goto L32
            r9 = 0
        L32:
            z0.T r12 = p446w0.C6455m5.f79408a
            java.lang.Object r13 = r11.y(r12)
            O1.f r13 = (O1.f) r13
            float r13 = r13.f14397a
            float r7 = r7 + r13
            z0.T r13 = p446w0.C6519w0.f79895a
            V0.y r0 = new V0.y
            r0.<init>(r5)
            z0.P0 r5 = r13.b(r0)
            O1.f r6 = new O1.f
            r6.<init>(r7)
            z0.P0 r6 = r12.b(r6)
            z0.P0[] r12 = new p506z0.P0[]{r5, r6}
            r5 = r3
            r4 = r2
            w0.m5$a r2 = new w0.m5$a
            r3 = r9
            r9 = r8
            r8 = r3
            r3 = r1
            r2.<init>(r3, r4, r5, r7, r8, r9, r10)
            r1 = 421772006(0x1923bae6, float:8.464646E-24)
            r3 = 1
            H0.h r1 = H0.i.c(r1, r3, r2, r11)
            r2 = 56
            p506z0.F.b(r12, r1, r11, r2)
            return
    }

    public static final void b(boolean r15, p308oi.a r16, O0.i r17, boolean r18, V0.f0 r19, long r20, float r22, K.M r23, Q.k r24, H0.h r25, p506z0.InterfaceC6988n r26, int r27, int r28) {
            r0 = r26
            r1 = r28
            r4 = r20
            long r2 = p446w0.C6478q0.b(r4, r0)
            r6 = 0
            float r7 = (float) r6
            r8 = r1 & 256(0x100, float:3.59E-43)
            if (r8 == 0) goto L13
            float r6 = (float) r6
            r12 = r6
            goto L15
        L13:
            r12 = r22
        L15:
            r1 = r1 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L1b
            r1 = 0
            goto L1d
        L1b:
            r1 = r24
        L1d:
            if (r1 != 0) goto L38
            r1 = 1528143336(0x5b159de8, float:4.211339E16)
            r0.P(r1)
            java.lang.Object r1 = r0.A()
            z0.n$a$a r6 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r6) goto L31
            Q.l r1 = H4.b.b(r0)
        L31:
            Q.k r1 = (Q.k) r1
        L33:
            r0.J()
            r9 = r1
            goto L3f
        L38:
            r6 = -227800369(0xfffffffff26c0acf, float:-4.675298E30)
            r0.P(r6)
            goto L33
        L3f:
            z0.T r1 = p446w0.C6455m5.f79408a
            java.lang.Object r6 = r0.y(r1)
            O1.f r6 = (O1.f) r6
            float r6 = r6.f14397a
            float r6 = r6 + r7
            z0.T r7 = p446w0.C6519w0.f79895a
            V0.y r8 = new V0.y
            r8.<init>(r2)
            z0.P0 r2 = r7.b(r8)
            O1.f r3 = new O1.f
            r3.<init>(r6)
            z0.P0 r1 = r1.b(r3)
            z0.P0[] r14 = new p506z0.P0[]{r2, r1}
            w0.o5 r1 = new w0.o5
            r8 = r15
            r11 = r16
            r2 = r17
            r10 = r18
            r3 = r19
            r7 = r23
            r13 = r25
            r1.<init>(r2, r3, r4, r6, r7, r8, r9, r10, r11, r12, r13)
            r15 = 1508735219(0x59ed78f3, float:8.3553193E15)
            r2 = 1
            H0.h r15 = H0.i.c(r15, r2, r1, r0)
            r1 = 56
            p506z0.F.b(r14, r15, r0, r1)
            return
    }

    public static final void c(p308oi.a r15, O0.i r16, boolean r17, V0.f0 r18, long r19, long r21, float r23, K.M r24, Q.k r25, H0.h r26, p506z0.InterfaceC6988n r27, int r28, int r29) {
            r0 = r27
            r1 = 0
            float r2 = (float) r1
            r3 = r29
            r3 = r3 & 128(0x80, float:1.8E-43)
            if (r3 == 0) goto Ld
            float r1 = (float) r1
            r13 = r1
            goto Lf
        Ld:
            r13 = r23
        Lf:
            if (r25 != 0) goto L2a
            r1 = -1701037204(0xffffffff9a9c3b6c, float:-6.461609E-23)
            r0.P(r1)
            java.lang.Object r1 = r0.A()
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r3) goto L23
            Q.l r1 = H4.b.b(r0)
        L23:
            Q.k r1 = (Q.k) r1
            r0.J()
            r10 = r1
            goto L35
        L2a:
            r1 = 2023337163(0x7899accb, float:2.493519E34)
            r0.P(r1)
            r0.J()
            r10 = r25
        L35:
            z0.T r1 = p446w0.C6455m5.f79408a
            java.lang.Object r3 = r0.y(r1)
            O1.f r3 = (O1.f) r3
            float r3 = r3.f14397a
            float r8 = r3 + r2
            z0.T r2 = p446w0.C6519w0.f79895a
            V0.y r3 = new V0.y
            r4 = r21
            r3.<init>(r4)
            z0.P0 r2 = r2.b(r3)
            O1.f r3 = new O1.f
            r3.<init>(r8)
            z0.P0 r1 = r1.b(r3)
            z0.P0[] r1 = new p506z0.P0[]{r2, r1}
            w0.n5 r3 = new w0.n5
            r12 = r15
            r4 = r16
            r11 = r17
            r5 = r18
            r6 = r19
            r9 = r24
            r14 = r26
            r3.<init>(r4, r5, r6, r8, r9, r10, r11, r12, r13, r14)
            r15 = 849208527(0x329de4cf, float:1.8381256E-8)
            r2 = 1
            H0.h r15 = H0.i.c(r15, r2, r3, r0)
            r2 = 56
            p506z0.F.b(r1, r15, r0, r2)
            return
    }

    public static final O0.i d(O0.i r8, V0.f0 r9, long r10, K.M r12, float r13) {
            r0 = 0
            int r0 = (r13 > r0 ? 1 : (r13 == r0 ? 0 : -1))
            O0.i$a r1 = O0.i.a.f14365a
            if (r0 <= 0) goto L14
            r4 = 0
            r7 = 124895(0x1e7df, float:1.75015E-40)
            r2 = 0
            r3 = 0
            r6 = r9
            r5 = r13
            O0.i r9 = V0.L.b(r1, r2, r3, r4, r5, r6, r7)
            goto L16
        L14:
            r6 = r9
            r9 = r1
        L16:
            O0.i r8 = r8.d1(r9)
            if (r12 == 0) goto L25
            V0.i0 r9 = r12.f9485b
            K.L r1 = new K.L
            float r12 = r12.f9484a
            r1.<init>(r12, r9, r6)
        L25:
            O0.i r8 = r8.d1(r1)
            O0.i r8 = K.C1565w.b(r8, r10, r6)
            O0.i r8 = Kf.f.f(r8, r6)
            return r8
    }

    public static final long e(long r3, float r5, p506z0.InterfaceC6988n r6) {
            z0.E1 r0 = p446w0.C6478q0.f79637a
            java.lang.Object r0 = r6.y(r0)
            w0.o0 r0 = (p446w0.C6464o0) r0
            z0.E1 r1 = p446w0.C6478q0.f79638b
            java.lang.Object r6 = r6.y(r1)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            long r1 = r0.f79537p
            boolean r1 = V0.C2558y.c(r3, r1)
            if (r1 == 0) goto L45
            if (r6 == 0) goto L45
            r3 = 0
            float r3 = (float) r3
            boolean r3 = O1.f.e(r5, r3)
            long r1 = r0.f79537p
            if (r3 == 0) goto L29
            return r1
        L29:
            r3 = 1
            float r3 = (float) r3
            float r5 = r5 + r3
            double r3 = (double) r5
            double r3 = java.lang.Math.log(r3)
            float r3 = (float) r3
            r4 = 1083179008(0x40900000, float:4.5)
            float r3 = r3 * r4
            r4 = 1073741824(0x40000000, float:2.0)
            float r3 = r3 + r4
            r4 = 1120403456(0x42c80000, float:100.0)
            float r3 = r3 / r4
            long r4 = r0.f79541t
            long r3 = V0.C2558y.b(r4, r3)
            long r3 = F3.m.A(r3, r1)
        L45:
            return r3
    }
}
