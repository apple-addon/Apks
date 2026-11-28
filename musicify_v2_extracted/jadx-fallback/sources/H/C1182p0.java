package H;

/* JADX INFO: renamed from: H.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1182p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final I.T0 f5846a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final I.C1250l0<java.lang.Float> f5847b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final I.C1250l0<O1.j> f5848c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final I.C1250l0<O1.l> f5849d = null;

    /* JADX INFO: renamed from: H.p0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<V0.l0, I.C1257p> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final H.C1182p0.a f5850a = null;

        static {
                H.p0$a r0 = new H.p0$a
                r1 = 1
                r0.<init>(r1)
                H.C1182p0.a.f5850a = r0
                return
        }

        @Override // p308oi.l
        public final I.C1257p invoke(V0.l0 r3) {
                r2 = this;
                V0.l0 r3 = (V0.l0) r3
                long r2 = r3.f23290a
                I.p r0 = new I.p
                float r1 = V0.l0.b(r2)
                float r2 = V0.l0.c(r2)
                r0.<init>(r1, r2)
                return r0
        }
    }

    /* JADX INFO: renamed from: H.p0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.l<I.C1257p, V0.l0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final H.C1182p0.b f5851a = null;

        static {
                H.p0$b r0 = new H.p0$b
                r1 = 1
                r0.<init>(r1)
                H.C1182p0.b.f5851a = r0
                return
        }

        @Override // p308oi.l
        public final V0.l0 invoke(I.C1257p r2) {
                r1 = this;
                I.p r2 = (I.C1257p) r2
                float r1 = r2.f6814a
                float r2 = r2.f6815b
                long r1 = V0.C2551q.a(r1, r2)
                V0.l0 r0 = new V0.l0
                r0.<init>(r1)
                return r0
        }
    }

    static {
            I.T0 r0 = new I.T0
            H.p0$a r1 = H.C1182p0.a.f5850a
            H.p0$b r2 = H.C1182p0.b.f5851a
            r0.<init>(r1, r2)
            H.C1182p0.f5846a = r0
            r0 = 0
            r1 = 1137180672(0x43c80000, float:400.0)
            r2 = 0
            r3 = 5
            I.l0 r2 = I.C1251m.e(r0, r1, r2, r3)
            H.C1182p0.f5847b = r2
            r2 = 1
            long r3 = (long) r2
            r5 = 32
            long r5 = r3 << r5
            r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r7
            long r3 = r3 | r5
            O1.j r5 = new O1.j
            r5.<init>(r3)
            I.l0 r5 = I.C1251m.e(r0, r1, r5, r2)
            H.C1182p0.f5848c = r5
            O1.l r5 = new O1.l
            r5.<init>(r3)
            I.l0 r0 = I.C1251m.e(r0, r1, r5, r2)
            H.C1182p0.f5849d = r0
            return
    }

    public static final O0.i a(I.C0 r21, H.M0 r22, H.O0 r23, java.lang.String r24, p506z0.InterfaceC6988n r25, int r26) {
            r0 = r21
            r1 = r22
            r2 = r23
            r6 = r24
            r3 = r25
            r7 = r26
            z0.n$a$a r8 = p506z0.InterfaceC6988n.a.f86081a
            java.lang.Object r4 = r3.A()
            if (r4 != r8) goto L19
            H.x0 r4 = H.C1197x0.f5904a
            r3.t(r4)
        L19:
            r9 = r4
            oi.a r9 = (p308oi.a) r9
            r10 = r7 & 14
            r4 = r10 ^ 6
            r11 = 4
            if (r4 <= r11) goto L29
            boolean r4 = r3.O(r0)
            if (r4 != 0) goto L2d
        L29:
            r4 = r7 & 6
            if (r4 != r11) goto L2f
        L2d:
            r4 = 1
            goto L30
        L2f:
            r4 = 0
        L30:
            java.lang.Object r5 = r3.A()
            if (r4 != 0) goto L38
            if (r5 != r8) goto L3f
        L38:
            z0.C0 r5 = C4.f.h(r1)
            r3.t(r5)
        L3f:
            z0.t0 r5 = (p506z0.InterfaceC7000t0) r5
            I.b0 r4 = r0.f6558a
            z0.C0 r4 = r4.f6712b
            java.lang.Object r4 = r4.getValue()
            z0.C0 r14 = r0.f6561d
            java.lang.Object r15 = r14.getValue()
            I.b0 r12 = r0.f6558a
            if (r4 != r15) goto L6d
            z0.C0 r4 = r12.f6712b
            java.lang.Object r4 = r4.getValue()
            H.m0 r15 = H.EnumC1176m0.Visible
            if (r4 != r15) goto L6d
            boolean r4 = r0.f()
            if (r4 == 0) goto L67
            r5.setValue(r1)
            goto L82
        L67:
            H.N0 r1 = H.M0.f5674a
            r5.setValue(r1)
            goto L82
        L6d:
            java.lang.Object r4 = r14.getValue()
            H.m0 r15 = H.EnumC1176m0.Visible
            if (r4 != r15) goto L82
            java.lang.Object r4 = r5.getValue()
            H.M0 r4 = (H.M0) r4
            H.N0 r1 = r4.b(r1)
            r5.setValue(r1)
        L82:
            java.lang.Object r1 = r5.getValue()
            r15 = r1
            H.M0 r15 = (H.M0) r15
            int r1 = r7 >> 3
            r4 = r1 & 112(0x70, float:1.57E-43)
            r4 = r4 | r10
            r5 = r4 & 14
            r5 = r5 ^ 6
            if (r5 <= r11) goto L9a
            boolean r5 = r3.O(r0)
            if (r5 != 0) goto L9e
        L9a:
            r4 = r4 & 6
            if (r4 != r11) goto La0
        L9e:
            r4 = 1
            goto La1
        La0:
            r4 = 0
        La1:
            java.lang.Object r5 = r3.A()
            if (r4 != 0) goto La9
            if (r5 != r8) goto Lb0
        La9:
            z0.C0 r5 = C4.f.h(r2)
            r3.t(r5)
        Lb0:
            z0.t0 r5 = (p506z0.InterfaceC7000t0) r5
            z0.C0 r4 = r12.f6712b
            java.lang.Object r4 = r4.getValue()
            r16 = 1
            java.lang.Object r13 = r14.getValue()
            if (r4 != r13) goto Lda
            z0.C0 r4 = r12.f6712b
            java.lang.Object r4 = r4.getValue()
            H.m0 r12 = H.EnumC1176m0.Visible
            if (r4 != r12) goto Lda
            boolean r4 = r0.f()
            if (r4 == 0) goto Ld4
            r5.setValue(r2)
            goto Lef
        Ld4:
            H.P0 r2 = H.O0.f5679a
            r5.setValue(r2)
            goto Lef
        Lda:
            java.lang.Object r4 = r14.getValue()
            H.m0 r12 = H.EnumC1176m0.Visible
            if (r4 == r12) goto Lef
            java.lang.Object r4 = r5.getValue()
            H.O0 r4 = (H.O0) r4
            H.P0 r2 = r4.b(r2)
            r5.setValue(r2)
        Lef:
            java.lang.Object r2 = r5.getValue()
            r12 = r2
            H.O0 r12 = (H.O0) r12
            H.f1 r2 = r15.a()
            r2.getClass()
            H.f1 r2 = r12.a()
            r2.getClass()
            H.f1 r2 = r15.a()
            H.c1 r2 = r2.f5793b
            if (r2 != 0) goto L117
            H.f1 r2 = r12.a()
            H.c1 r2 = r2.f5793b
            if (r2 == 0) goto L115
            goto L117
        L115:
            r2 = 0
            goto L119
        L117:
            r2 = r16
        L119:
            H.f1 r4 = r15.a()
            H.X r4 = r4.f5794c
            if (r4 != 0) goto L12d
            H.f1 r4 = r12.a()
            H.X r4 = r4.f5794c
            if (r4 == 0) goto L12a
            goto L12d
        L12a:
            r13 = 0
        L12b:
            r4 = r1
            goto L130
        L12d:
            r13 = r16
            goto L12b
        L130:
            I.T0 r1 = I.i1.f6774g
            if (r2 == 0) goto L15f
            r2 = 133792645(0x7f98385, float:3.7542656E-34)
            r3.P(r2)
            java.lang.Object r2 = r3.A()
            if (r2 != r8) goto L149
            java.lang.String r2 = " slide"
            java.lang.String r2 = r6.concat(r2)
            r3.t(r2)
        L149:
            java.lang.String r2 = (java.lang.String) r2
            r5 = r4
            r4 = r10 | 384(0x180, float:5.38E-43)
            r17 = r5
            r5 = 0
            r14 = r17
            I.C0$a r2 = I.P0.b(r0, r1, r2, r3, r4, r5)
            r17 = r1
            r3.J()
            r18 = r2
            goto L16d
        L15f:
            r17 = r1
            r14 = r4
            r0 = 133898448(0x7fb20d0, float:3.7785568E-34)
            r3.P(r0)
            r3.J()
            r18 = 0
        L16d:
            if (r13 == 0) goto L198
            r0 = 133990239(0x7fc875f, float:3.799631E-34)
            r3.P(r0)
            I.T0 r1 = I.i1.f6775h
            java.lang.Object r0 = r3.A()
            if (r0 != r8) goto L186
            java.lang.String r0 = " shrink/expand"
            java.lang.String r0 = r6.concat(r0)
            r3.t(r0)
        L186:
            r2 = r0
            java.lang.String r2 = (java.lang.String) r2
            r4 = r10 | 384(0x180, float:5.38E-43)
            r5 = 0
            r0 = r21
            I.C0$a r1 = I.P0.b(r0, r1, r2, r3, r4, r5)
            r3.J()
            r19 = r1
            goto L1a3
        L198:
            r0 = 134101063(0x7fe3847, float:3.825075E-34)
            r3.P(r0)
            r3.J()
            r19 = 0
        L1a3:
            if (r13 == 0) goto L1ce
            r0 = 134174689(0x7ff57e1, float:3.8419786E-34)
            r3.P(r0)
            java.lang.Object r0 = r3.A()
            if (r0 != r8) goto L1ba
            java.lang.String r0 = " InterruptionHandlingOffset"
            java.lang.String r0 = r6.concat(r0)
            r3.t(r0)
        L1ba:
            r2 = r0
            java.lang.String r2 = (java.lang.String) r2
            r4 = r10 | 384(0x180, float:5.38E-43)
            r5 = 0
            r0 = r21
            r1 = r17
            I.C0$a r1 = I.P0.b(r0, r1, r2, r3, r4, r5)
            r3.J()
            r17 = r1
            goto L1d9
        L1ce:
            r0 = 134345095(0x801f187, float:3.910344E-34)
            r3.P(r0)
            r3.J()
            r17 = 0
        L1d9:
            H.f1 r0 = r15.a()
            H.X r0 = r0.f5794c
            H.f1 r0 = r12.a()
            H.X r0 = r0.f5794c
            r13 = r13 ^ 1
            H.f1 r0 = r15.a()
            r0.getClass()
            H.f1 r0 = r15.a()
            r0.getClass()
            H.f1 r0 = r12.a()
            r0.getClass()
            H.f1 r0 = r12.a()
            r0.getClass()
            float[] r0 = W0.e.f24662a
            r0 = 135150476(0x80e3b8c, float:4.2801568E-34)
            r3.P(r0)
            r3.J()
            O0.i$a r0 = O0.i.a.f14365a
            H.f1 r1 = r15.a()
            r1.getClass()
            H.f1 r1 = r12.a()
            r1.getClass()
            r1 = r14 & 7168(0x1c00, float:1.0045E-41)
            r10 = r10 | r1
            H.f1 r1 = r15.a()
            H.Q0 r1 = r1.f5792a
            if (r1 != 0) goto L234
            H.f1 r1 = r12.a()
            H.Q0 r1 = r1.f5792a
            if (r1 == 0) goto L232
            goto L234
        L232:
            r1 = 0
            goto L236
        L234:
            r1 = r16
        L236:
            H.f1 r2 = r15.a()
            H.V0 r2 = r2.f5795d
            if (r2 != 0) goto L24a
            H.f1 r2 = r12.a()
            H.V0 r2 = r2.f5795d
            if (r2 == 0) goto L247
            goto L24a
        L247:
            r14 = 0
        L248:
            r2 = r1
            goto L24d
        L24a:
            r14 = r16
            goto L248
        L24d:
            I.T0 r1 = I.i1.f6768a
            if (r2 == 0) goto L279
            r2 = -703879421(0xffffffffd60ba703, float:-3.8387357E13)
            r3.P(r2)
            java.lang.Object r2 = r3.A()
            if (r2 != r8) goto L266
            java.lang.String r2 = " alpha"
            java.lang.String r2 = r6.concat(r2)
            r3.t(r2)
        L266:
            java.lang.String r2 = (java.lang.String) r2
            r4 = r10 & 14
            r4 = r4 | 384(0x180, float:5.38E-43)
            r5 = 0
            r20 = r0
            r0 = r21
            I.C0$a r2 = I.P0.b(r0, r1, r2, r3, r4, r5)
            r3.J()
            goto L285
        L279:
            r20 = r0
            r0 = -703709976(0xffffffffd60e3ce8, float:-3.909806E13)
            r3.P(r0)
            r3.J()
            r2 = 0
        L285:
            if (r14 == 0) goto L2b0
            r0 = -703642333(0xffffffffd60f4523, float:-3.9381776E13)
            r3.P(r0)
            java.lang.Object r0 = r3.A()
            if (r0 != r8) goto L29c
            java.lang.String r0 = " scale"
            java.lang.String r0 = r6.concat(r0)
            r3.t(r0)
        L29c:
            java.lang.String r0 = (java.lang.String) r0
            r4 = r10 & 14
            r4 = r4 | 384(0x180, float:5.38E-43)
            r5 = 0
            r6 = r2
            r2 = r0
            r0 = r21
            I.C0$a r1 = I.P0.b(r0, r1, r2, r3, r4, r5)
            r3.J()
            r2 = r1
            goto L2bb
        L2b0:
            r6 = r2
            r0 = -703472888(0xffffffffd611db08, float:-4.009248E13)
            r3.P(r0)
            r3.J()
            r2 = 0
        L2bb:
            if (r14 == 0) goto L2d9
            r0 = -703395232(0xffffffffd6130a60, float:-4.0418192E13)
            r3.P(r0)
            I.T0 r1 = H.C1182p0.f5846a
            r0 = r10 & 14
            r4 = r0 | 384(0x180, float:5.38E-43)
            r5 = 0
            r0 = r2
            java.lang.String r2 = "TransformOriginInterruptionHandling"
            r14 = r0
            r0 = r21
            I.C0$a r1 = I.P0.b(r0, r1, r2, r3, r4, r5)
            r2 = r3
            r2.J()
            goto L2e7
        L2d9:
            r0 = r21
            r14 = r2
            r2 = r3
            r1 = -703222904(0xffffffffd615ab88, float:-4.114099E13)
            r2.P(r1)
            r2.J()
            r1 = 0
        L2e7:
            boolean r3 = r2.C(r6)
            boolean r4 = r2.O(r15)
            r3 = r3 | r4
            boolean r4 = r2.O(r12)
            r3 = r3 | r4
            boolean r4 = r2.C(r14)
            r3 = r3 | r4
            r4 = r10 & 14
            r4 = r4 ^ 6
            if (r4 <= r11) goto L306
            boolean r4 = r2.O(r0)
            if (r4 != 0) goto L30a
        L306:
            r4 = r10 & 6
            if (r4 != r11) goto L30d
        L30a:
            r4 = r16
            goto L30e
        L30d:
            r4 = 0
        L30e:
            r3 = r3 | r4
            boolean r4 = r2.C(r1)
            r3 = r3 | r4
            java.lang.Object r4 = r2.A()
            if (r3 != 0) goto L322
            if (r4 != r8) goto L31d
            goto L322
        L31d:
            r10 = r2
            r0 = r4
            r5 = r12
            r4 = r15
            goto L333
        L322:
            H.o0 r0 = new H.o0
            r3 = r6
            r6 = r1
            r1 = r3
            r3 = r21
            r10 = r2
            r5 = r12
            r2 = r14
            r4 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r10.t(r0)
        L333:
            H.T0 r0 = (H.T0) r0
            boolean r1 = r10.c(r13)
            r2 = r7 & 7168(0x1c00, float:1.0045E-41)
            r2 = r2 ^ 3072(0xc00, float:4.305E-42)
            r3 = 2048(0x800, float:2.87E-42)
            if (r2 <= r3) goto L347
            boolean r2 = r10.O(r9)
            if (r2 != 0) goto L34b
        L347:
            r2 = r7 & 3072(0xc00, float:4.305E-42)
            if (r2 != r3) goto L34e
        L34b:
            r12 = r16
            goto L34f
        L34e:
            r12 = 0
        L34f:
            r1 = r1 | r12
            java.lang.Object r2 = r10.A()
            if (r1 != 0) goto L358
            if (r2 != r8) goto L360
        L358:
            H.y0 r2 = new H.y0
            r2.<init>(r9, r13)
            r10.t(r2)
        L360:
            oi.l r2 = (p308oi.l) r2
            r10 = r20
            O0.i r11 = V0.L.a(r10, r2)
            r8 = r0
            H.n0 r0 = new H.n0
            r1 = r21
            r6 = r5
            r7 = r9
            r3 = r17
            r2 = r19
            r5 = r4
            r4 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            O0.i r0 = r11.d1(r0)
            O0.i r0 = r0.d1(r10)
            return r0
    }

    public static H.N0 b(I.E r6, O0.e.a r7, int r8) {
            r0 = r8 & 1
            if (r0 == 0) goto L1d
            r6 = 1
            long r0 = (long) r6
            r2 = 32
            long r2 = r0 << r2
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r4
            long r0 = r0 | r2
            O1.l r2 = new O1.l
            r2.<init>(r0)
            r0 = 0
            r1 = 1137180672(0x43c80000, float:400.0)
            I.l0 r6 = I.C1251m.e(r0, r1, r2, r6)
        L1d:
            r8 = r8 & 2
            O0.e$a r0 = O0.c.a.f14352o
            if (r8 == 0) goto L24
            r7 = r0
        L24:
            O0.e$a r8 = O0.c.a.f14350m
            boolean r8 = kotlin.jvm.internal.l.c(r7, r8)
            if (r8 == 0) goto L2f
            O0.e r7 = O0.c.a.f14342d
            goto L3a
        L2f:
            boolean r7 = kotlin.jvm.internal.l.c(r7, r0)
            if (r7 == 0) goto L38
            O0.e r7 = O0.c.a.f14344f
            goto L3a
        L38:
            O0.e r7 = O0.c.a.f14343e
        L3a:
            H.A0 r8 = new H.A0
            H.z0 r0 = H.C1201z0.f5911a
            r8.<init>(r0)
            H.N0 r6 = c(r6, r7, r8)
            return r6
    }

    public static final H.N0 c(I.E r8, O0.c r9, p308oi.l r10) {
            H.N0 r0 = new H.N0
            H.f1 r1 = new H.f1
            H.X r4 = new H.X
            r4.<init>(r8, r9, r10)
            r5 = 0
            r6 = 0
            r2 = 0
            r3 = 0
            r7 = 123(0x7b, float:1.72E-43)
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r0.<init>(r1)
            return r0
    }

    public static H.N0 d(int r8) {
            O0.e r0 = O0.c.a.f14343e
            r1 = 1
            long r2 = (long) r1
            r4 = 32
            long r4 = r2 << r4
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r6
            long r2 = r2 | r4
            O1.l r4 = new O1.l
            r4.<init>(r2)
            r2 = 0
            r3 = 1137180672(0x43c80000, float:400.0)
            I.l0 r1 = I.C1251m.e(r2, r3, r4, r1)
            r8 = r8 & 2
            if (r8 == 0) goto L21
            O0.e r0 = O0.c.a.f14347i
        L21:
            H.B0 r8 = H.B0.f5588a
            H.N0 r8 = c(r1, r0, r8)
            return r8
    }

    public static H.N0 e(I.E r7, int r8) {
            r8 = r8 & 1
            if (r8 == 0) goto Ld
            r7 = 5
            r8 = 0
            r0 = 0
            r1 = 1137180672(0x43c80000, float:400.0)
            I.l0 r7 = I.C1251m.e(r0, r1, r8, r7)
        Ld:
            H.N0 r8 = new H.N0
            H.f1 r0 = new H.f1
            H.Q0 r1 = new H.Q0
            r1.<init>(r7)
            r4 = 0
            r6 = 126(0x7e, float:1.77E-43)
            r2 = 0
            r3 = 0
            r5 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r8.<init>(r0)
            return r8
    }

    public static H.P0 f(I.E r7, int r8) {
            r8 = r8 & 1
            if (r8 == 0) goto Ld
            r7 = 5
            r8 = 0
            r0 = 0
            r1 = 1137180672(0x43c80000, float:400.0)
            I.l0 r7 = I.C1251m.e(r0, r1, r8, r7)
        Ld:
            H.P0 r8 = new H.P0
            H.f1 r0 = new H.f1
            H.Q0 r1 = new H.Q0
            r1.<init>(r7)
            r4 = 0
            r6 = 126(0x7e, float:1.77E-43)
            r2 = 0
            r3 = 0
            r5 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r8.<init>(r0)
            return r8
    }

    public static H.N0 g(I.E r10, float r11) {
            long r0 = V0.l0.f23288b
            H.N0 r2 = new H.N0
            H.f1 r3 = new H.f1
            H.V0 r7 = new H.V0
            r7.<init>(r11, r0, r10)
            r6 = 0
            r9 = 119(0x77, float:1.67E-43)
            r4 = 0
            r5 = 0
            r8 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r2.<init>(r3)
            return r2
    }

    public static H.P0 h(I.E r10) {
            long r0 = V0.l0.f23288b
            H.P0 r2 = new H.P0
            H.f1 r3 = new H.f1
            H.V0 r7 = new H.V0
            r4 = 1063675494(0x3f666666, float:0.9)
            r7.<init>(r4, r0, r10)
            r6 = 0
            r9 = 119(0x77, float:1.67E-43)
            r4 = 0
            r5 = 0
            r8 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r2.<init>(r3)
            return r2
    }

    public static H.P0 i(I.E r6, O0.e.a r7, int r8) {
            r0 = r8 & 1
            if (r0 == 0) goto L1d
            r6 = 1
            long r0 = (long) r6
            r2 = 32
            long r2 = r0 << r2
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r4
            long r0 = r0 | r2
            O1.l r2 = new O1.l
            r2.<init>(r0)
            r0 = 0
            r1 = 1137180672(0x43c80000, float:400.0)
            I.l0 r6 = I.C1251m.e(r0, r1, r2, r6)
        L1d:
            r8 = r8 & 2
            O0.e$a r0 = O0.c.a.f14352o
            if (r8 == 0) goto L24
            r7 = r0
        L24:
            O0.e$a r8 = O0.c.a.f14350m
            boolean r8 = kotlin.jvm.internal.l.c(r7, r8)
            if (r8 == 0) goto L2f
            O0.e r7 = O0.c.a.f14342d
            goto L3a
        L2f:
            boolean r7 = kotlin.jvm.internal.l.c(r7, r0)
            if (r7 == 0) goto L38
            O0.e r7 = O0.c.a.f14344f
            goto L3a
        L38:
            O0.e r7 = O0.c.a.f14343e
        L3a:
            H.D0 r8 = new H.D0
            H.C0 r0 = H.C0.f5597a
            r8.<init>(r0)
            H.P0 r6 = j(r6, r7, r8)
            return r6
    }

    public static final H.P0 j(I.E r8, O0.c r9, p308oi.l r10) {
            H.P0 r0 = new H.P0
            H.f1 r1 = new H.f1
            H.X r4 = new H.X
            r4.<init>(r8, r9, r10)
            r5 = 0
            r6 = 0
            r2 = 0
            r3 = 0
            r7 = 123(0x7b, float:1.72E-43)
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r0.<init>(r1)
            return r0
    }

    public static H.N0 k(p308oi.l r8, int r9) {
            r0 = 1
            long r1 = (long) r0
            r3 = 32
            long r3 = r1 << r3
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r5
            long r1 = r1 | r3
            O1.j r3 = new O1.j
            r3.<init>(r1)
            r1 = 0
            r2 = 1137180672(0x43c80000, float:400.0)
            I.l0 r0 = I.C1251m.e(r1, r2, r3, r0)
            r9 = r9 & 2
            if (r9 == 0) goto L1f
            H.G0 r8 = H.G0.f5617a
        L1f:
            H.H0 r9 = new H.H0
            r9.<init>(r8)
            H.N0 r8 = new H.N0
            H.f1 r1 = new H.f1
            H.c1 r3 = new H.c1
            r3.<init>(r9, r0)
            r5 = 0
            r6 = 0
            r2 = 0
            r4 = 0
            r7 = 125(0x7d, float:1.75E-43)
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r8.<init>(r1)
            return r8
    }

    public static H.P0 l(p308oi.l r8, int r9) {
            r0 = 1
            long r1 = (long) r0
            r3 = 32
            long r3 = r1 << r3
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r5
            long r1 = r1 | r3
            O1.j r3 = new O1.j
            r3.<init>(r1)
            r1 = 0
            r2 = 1137180672(0x43c80000, float:400.0)
            I.l0 r0 = I.C1251m.e(r1, r2, r3, r0)
            r9 = r9 & 2
            if (r9 == 0) goto L1f
            H.J0 r8 = H.J0.f5628a
        L1f:
            H.K0 r9 = new H.K0
            r9.<init>(r8)
            H.P0 r8 = new H.P0
            H.f1 r1 = new H.f1
            H.c1 r3 = new H.c1
            r3.<init>(r9, r0)
            r5 = 0
            r6 = 0
            r2 = 0
            r4 = 0
            r7 = 125(0x7d, float:1.75E-43)
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r8.<init>(r1)
            return r8
    }
}
