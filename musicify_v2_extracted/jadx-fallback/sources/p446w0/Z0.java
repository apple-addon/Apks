package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f78826a = 0.0f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f78827a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f78828b;

        public a(java.lang.String r1, java.lang.String r2) {
                r0 = this;
                r0.<init>()
                r0.f78827a = r1
                r0.f78828b = r2
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r26, java.lang.Integer r27) {
                r25 = this;
                r0 = r25
                r1 = r26
                z0.n r1 = (p506z0.InterfaceC6988n) r1
                r2 = r27
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                r3 = r2 & 3
                r4 = 0
                r5 = 2
                r6 = 1
                if (r3 == r5) goto L17
                r3 = r6
                goto L18
            L17:
                r3 = r4
            L18:
                r2 = r2 & r6
                boolean r2 = r1.s(r2, r3)
                if (r2 == 0) goto L70
                O0.i$a r2 = O0.i.a.f14365a
                java.lang.String r3 = r0.f78827a
                boolean r5 = r1.O(r3)
                java.lang.String r6 = r0.f78828b
                boolean r7 = r1.O(r6)
                r5 = r5 | r7
                java.lang.Object r7 = r1.A()
                if (r5 != 0) goto L38
                z0.n$a$a r5 = p506z0.InterfaceC6988n.a.f86081a
                if (r7 != r5) goto L43
            L38:
                O.r r7 = new O.r
                java.lang.String r0 = r0.f78827a
                r5 = 4
                r7.<init>(r0, r5, r6)
                r1.t(r7)
            L43:
                oi.l r7 = (p308oi.l) r7
                O0.i r0 = p447w1.v.b(r2, r4, r7)
                r23 = 0
                r24 = 262140(0x3fffc, float:3.67336E-40)
                r21 = r1
                r1 = r0
                r0 = r3
                r2 = 0
                r4 = 0
                r6 = 0
                r7 = 0
                r8 = 0
                r9 = 0
                r11 = 0
                r12 = 0
                r13 = 0
                r15 = 0
                r16 = 0
                r17 = 0
                r18 = 0
                r19 = 0
                r20 = 0
                r22 = 0
                p446w0.S5.b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
                goto L75
            L70:
                r21 = r1
                r21.I()
            L75:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f78829a;

        public b(java.lang.String r1) {
                r0 = this;
                r0.<init>()
                r0.f78829a = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r26, java.lang.Integer r27) {
                r25 = this;
                r0 = r26
                z0.n r0 = (p506z0.InterfaceC6988n) r0
                r1 = r27
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                r2 = r1 & 3
                r3 = 2
                r4 = 1
                if (r2 == r3) goto L14
                r2 = r4
                goto L15
            L14:
                r2 = 0
            L15:
                r1 = r1 & r4
                boolean r1 = r0.s(r1, r2)
                if (r1 == 0) goto L5f
                O0.i$a r1 = O0.i.a.f14365a
                java.lang.Object r2 = r0.A()
                z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
                if (r2 != r3) goto L2f
                O.u r2 = new O.u
                r3 = 6
                r2.<init>(r3)
                r0.t(r2)
            L2f:
                oi.l r2 = (p308oi.l) r2
                O0.i r1 = p447w1.v.a(r1, r2)
                r2 = r25
                java.lang.String r2 = r2.f78829a
                r23 = 0
                r24 = 262140(0x3fffc, float:3.67336E-40)
                r21 = r0
                r0 = r2
                r2 = 0
                r4 = 0
                r6 = 0
                r7 = 0
                r8 = 0
                r9 = 0
                r11 = 0
                r12 = 0
                r13 = 0
                r15 = 0
                r16 = 0
                r17 = 0
                r18 = 0
                r19 = 0
                r20 = 0
                r22 = 0
                p446w0.S5.b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
                goto L64
            L5f:
                r21 = r0
                r21.I()
            L64:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f78830a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f78831b;

        public c(java.lang.String r1, java.lang.String r2) {
                r0 = this;
                r0.<init>()
                r0.f78830a = r1
                r0.f78831b = r2
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r26, java.lang.Integer r27) {
                r25 = this;
                r0 = r25
                r1 = r26
                z0.n r1 = (p506z0.InterfaceC6988n) r1
                r2 = r27
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                r3 = r2 & 3
                r4 = 0
                r5 = 2
                r6 = 1
                if (r3 == r5) goto L17
                r3 = r6
                goto L18
            L17:
                r3 = r4
            L18:
                r2 = r2 & r6
                boolean r2 = r1.s(r2, r3)
                if (r2 == 0) goto L70
                O0.i$a r2 = O0.i.a.f14365a
                java.lang.String r3 = r0.f78830a
                boolean r5 = r1.O(r3)
                java.lang.String r6 = r0.f78831b
                boolean r7 = r1.O(r6)
                r5 = r5 | r7
                java.lang.Object r7 = r1.A()
                if (r5 != 0) goto L38
                z0.n$a$a r5 = p506z0.InterfaceC6988n.a.f86081a
                if (r7 != r5) goto L43
            L38:
                W.t r7 = new W.t
                java.lang.String r0 = r0.f78830a
                r5 = 4
                r7.<init>(r0, r5, r6)
                r1.t(r7)
            L43:
                oi.l r7 = (p308oi.l) r7
                O0.i r0 = p447w1.v.b(r2, r4, r7)
                r23 = 0
                r24 = 262140(0x3fffc, float:3.67336E-40)
                r21 = r1
                r1 = r0
                r0 = r3
                r2 = 0
                r4 = 0
                r6 = 0
                r7 = 0
                r8 = 0
                r9 = 0
                r11 = 0
                r12 = 0
                r13 = 0
                r15 = 0
                r16 = 0
                r17 = 0
                r18 = 0
                r19 = 0
                r20 = 0
                r22 = 0
                p446w0.S5.b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
                goto L75
            L70:
                r21 = r1
                r21.I()
            L75:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f78832a;

        public d(java.lang.String r1) {
                r0 = this;
                r0.<init>()
                r0.f78832a = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r26, java.lang.Integer r27) {
                r25 = this;
                r0 = r26
                z0.n r0 = (p506z0.InterfaceC6988n) r0
                r1 = r27
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                r2 = r1 & 3
                r3 = 2
                r4 = 1
                if (r2 == r3) goto L14
                r2 = r4
                goto L15
            L14:
                r2 = 0
            L15:
                r1 = r1 & r4
                boolean r1 = r0.s(r1, r2)
                if (r1 == 0) goto L5f
                O0.i$a r1 = O0.i.a.f14365a
                java.lang.Object r2 = r0.A()
                z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
                if (r2 != r3) goto L2f
                Pb.c r2 = new Pb.c
                r3 = 7
                r2.<init>(r3)
                r0.t(r2)
            L2f:
                oi.l r2 = (p308oi.l) r2
                O0.i r1 = p447w1.v.a(r1, r2)
                r2 = r25
                java.lang.String r2 = r2.f78832a
                r23 = 0
                r24 = 262140(0x3fffc, float:3.67336E-40)
                r21 = r0
                r0 = r2
                r2 = 0
                r4 = 0
                r6 = 0
                r7 = 0
                r8 = 0
                r9 = 0
                r11 = 0
                r12 = 0
                r13 = 0
                r15 = 0
                r16 = 0
                r17 = 0
                r18 = 0
                r19 = 0
                r20 = 0
                r22 = 0
                p446w0.S5.b(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
                goto L64
            L5f:
                r21 = r0
                r21.I()
            L64:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    static {
            r0 = 8
            float r0 = (float) r0
            p446w0.Z0.f78826a = r0
            return
    }

    public static final void a(java.lang.Long r32, java.lang.Long r33, p308oi.p<? super java.lang.Long, ? super java.lang.Long, kotlin.Unit> r34, p466x0.M r35, p425ui.f r36, p446w0.H0 r37, p446w0.Z3 r38, p446w0.F0 r39, T0.A r40, p506z0.InterfaceC6988n r41, int r42) {
            r1 = r32
            r15 = r33
            r0 = r34
            r3 = r35
            r2 = 6
            r4 = 1
            r5 = 1372713366(0x51d1f196, float:1.1271266E11)
            r6 = r41
            z0.q r12 = r6.i(r5)
            boolean r5 = r12.O(r1)
            if (r5 == 0) goto L1b
            r5 = 4
            goto L1c
        L1b:
            r5 = 2
        L1c:
            r5 = r42 | r5
            boolean r7 = r12.O(r15)
            if (r7 == 0) goto L27
            r7 = 32
            goto L29
        L27:
            r7 = 16
        L29:
            r5 = r5 | r7
            boolean r7 = r12.C(r0)
            if (r7 == 0) goto L33
            r7 = 256(0x100, float:3.59E-43)
            goto L35
        L33:
            r7 = 128(0x80, float:1.8E-43)
        L35:
            r5 = r5 | r7
            boolean r7 = r12.C(r3)
            if (r7 == 0) goto L3f
            r7 = 2048(0x800, float:2.87E-42)
            goto L41
        L3f:
            r7 = 1024(0x400, float:1.435E-42)
        L41:
            r5 = r5 | r7
            r7 = r36
            boolean r10 = r12.C(r7)
            if (r10 == 0) goto L4d
            r10 = 16384(0x4000, float:2.2959E-41)
            goto L4f
        L4d:
            r10 = 8192(0x2000, float:1.148E-41)
        L4f:
            r5 = r5 | r10
            r10 = r37
            boolean r11 = r12.O(r10)
            r13 = 131072(0x20000, float:1.83671E-40)
            if (r11 == 0) goto L5c
            r11 = r13
            goto L5e
        L5c:
            r11 = 65536(0x10000, float:9.1835E-41)
        L5e:
            r5 = r5 | r11
            r11 = r38
            boolean r14 = r12.O(r11)
            if (r14 == 0) goto L6a
            r14 = 1048576(0x100000, float:1.469368E-39)
            goto L6c
        L6a:
            r14 = 524288(0x80000, float:7.34684E-40)
        L6c:
            r5 = r5 | r14
            r14 = r39
            boolean r16 = r12.O(r14)
            if (r16 == 0) goto L78
            r16 = 8388608(0x800000, float:1.1754944E-38)
            goto L7a
        L78:
            r16 = 4194304(0x400000, float:5.877472E-39)
        L7a:
            r5 = r5 | r16
            r6 = r40
            boolean r16 = r12.O(r6)
            if (r16 == 0) goto L87
            r16 = 67108864(0x4000000, float:1.5046328E-36)
            goto L89
        L87:
            r16 = 33554432(0x2000000, float:9.403955E-38)
        L89:
            r5 = r5 | r16
            r16 = 38347923(0x2492493, float:1.4777644E-37)
            r8 = r5 & r16
            r9 = 38347922(0x2492492, float:1.4777643E-37)
            r26 = 0
            if (r8 == r9) goto L99
            r8 = r4
            goto L9b
        L99:
            r8 = r26
        L9b:
            r9 = r5 & 1
            boolean r8 = r12.s(r9, r8)
            if (r8 == 0) goto L29e
            java.util.Locale r8 = r3.f82546a
            boolean r8 = r12.O(r8)
            java.lang.Object r9 = r12.A()
            z0.n$a$a r6 = p506z0.InterfaceC6988n.a.f86081a
            if (r8 != 0) goto Lb3
            if (r9 != r6) goto Lbc
        Lb3:
            java.util.Locale r8 = r3.f82546a
            x0.T r9 = r3.c(r8)
            r12.t(r9)
        Lbc:
            r8 = r9
            x0.T r8 = (p466x0.T) r8
            r9 = 2132018799(0x7f14066f, float:1.9675915E38)
            java.lang.String r21 = B3.h.l(r12, r9)
            r9 = 2132018801(0x7f140671, float:1.9675919E38)
            java.lang.String r22 = B3.h.l(r12, r9)
            r9 = 2132018800(0x7f140670, float:1.9675917E38)
            java.lang.String r23 = B3.h.l(r12, r9)
            r9 = 2132018820(0x7f140684, float:1.9675957E38)
            java.lang.String r24 = B3.h.l(r12, r9)
            boolean r9 = r12.O(r8)
            r16 = 458752(0x70000, float:6.42848E-40)
            r4 = r5 & r16
            if (r4 == r13) goto Le8
            r4 = r26
            goto Le9
        Le8:
            r4 = 1
        Le9:
            r4 = r4 | r9
            java.lang.Object r9 = r12.A()
            if (r4 != 0) goto Lf2
            if (r9 != r6) goto L104
        Lf2:
            w0.E0 r16 = new w0.E0
            r17 = r7
            r19 = r8
            r20 = r10
            r18 = r11
            r16.<init>(r17, r18, r19, r20, r21, r22, r23, r24)
            r9 = r16
            r12.t(r9)
        L104:
            r7 = r9
            w0.E0 r7 = (p446w0.E0) r7
            r7.f78094i = r1
            r7.f78095j = r15
            O0.i$a r4 = O0.i.a.f14365a
            S.T0 r9 = p446w0.D0.f78046a
            O0.i r4 = S.O0.e(r4, r9)
            S.e$k r9 = S.C2057e.f18731a
            float r9 = p446w0.Z0.f78826a
            S.e$j r9 = S.C2057e.g(r9)
            O0.e$b r10 = O0.c.a.f14348j
            S.a1 r9 = S.Y0.a(r9, r10, r12, r2)
            int r10 = r12.K()
            z0.J0 r11 = r12.T()
            O0.i r4 = O0.h.c(r4, r12)
            o1.g$a r13 = p291o1.InterfaceC5563g.f66765I
            r13.getClass()
            o1.E$a r13 = p291o1.InterfaceC5563g.a.f66767b
            r12.G()
            boolean r2 = r12.f86139S
            if (r2 == 0) goto L13f
            r12.H(r13)
            goto L142
        L13f:
            r12.r()
        L142:
            o1.g$a$c r2 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r9, r2, r12)
            o1.g$a$e r2 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r11, r2, r12)
            o1.g$a$b r2 = p291o1.InterfaceC5563g.a.f66772g
            boolean r9 = r12.f86139S
            if (r9 != 0) goto L160
            java.lang.Object r9 = r12.A()
            java.lang.Integer r11 = java.lang.Integer.valueOf(r10)
            boolean r9 = kotlin.jvm.internal.l.c(r9, r11)
            if (r9 != 0) goto L163
        L160:
            F9.b.b(r10, r12, r10, r2)
        L163:
            o1.g$a$d r2 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r4, r2, r12)
            java.lang.String r2 = r8.f82560a
            java.util.Locale r4 = java.util.Locale.ROOT
            java.lang.String r2 = r2.toUpperCase(r4)
            java.lang.String r4 = "toUpperCase(...)"
            kotlin.jvm.internal.l.f(r2, r4)
            r4 = 2132018826(0x7f14068a, float:1.967597E38)
            java.lang.String r4 = B3.h.l(r12, r4)
            r9 = 1056964608(0x3f000000, float:0.5)
            double r10 = (double) r9
            r17 = 0
            int r10 = (r10 > r17 ? 1 : (r10 == r17 ? 0 : -1))
            java.lang.String r19 = "invalid weight; must be greater than zero"
            if (r10 <= 0) goto L188
            goto L18b
        L188:
            T.a.a(r19)
        L18b:
            S.x0 r10 = new S.x0
            r20 = 2139095039(0x7f7fffff, float:3.4028235E38)
            int r11 = (r9 > r20 ? 1 : (r9 == r20 ? 0 : -1))
            if (r11 <= 0) goto L198
            r11 = r20
        L196:
            r13 = 1
            goto L19a
        L198:
            r11 = r9
            goto L196
        L19a:
            r10.<init>(r11, r13)
            r11 = r5 & 896(0x380, float:1.256E-42)
            r13 = 256(0x100, float:3.59E-43)
            if (r11 != r13) goto L1a6
            r21 = 1
            goto L1a8
        L1a6:
            r21 = r26
        L1a8:
            r1 = r5 & 112(0x70, float:1.57E-43)
            r9 = 32
            if (r1 != r9) goto L1b0
            r9 = 1
            goto L1b2
        L1b0:
            r9 = r26
        L1b2:
            r9 = r21 | r9
            java.lang.Object r13 = r12.A()
            if (r9 != 0) goto L1bc
            if (r13 != r6) goto L1c5
        L1bc:
            K.H r13 = new K.H
            r9 = 6
            r13.<init>(r0, r9, r15)
            r12.t(r13)
        L1c5:
            oi.l r13 = (p308oi.l) r13
            w0.Z0$a r9 = new w0.Z0$a
            r9.<init>(r4, r2)
            r4 = 1740538748(0x67be837c, float:1.7993502E24)
            r0 = 1
            H0.h r4 = H0.i.c(r4, r0, r9, r12)
            w0.Z0$b r9 = new w0.Z0$b
            r9.<init>(r2)
            r16 = r1
            r1 = 1229526589(0x4949163d, float:823651.8)
            H0.h r1 = H0.i.c(r1, r0, r9, r12)
            int r9 = r5 << 3
            r9 = r9 & 112(0x70, float:1.57E-43)
            r21 = 1794048(0x1b6000, float:2.513997E-39)
            r9 = r9 | r21
            r23 = r6
            r6 = r5 & 7168(0x1c00, float:1.0045E-41)
            r9 = r9 | r6
            int r24 = r5 >> 21
            r25 = r24 & 14
            r24 = r24 & 126(0x7e, float:1.77E-43)
            r27 = r6
            r6 = 1
            r28 = r2
            r2 = r13
            r13 = r9
            java.util.Locale r9 = r3.f82546a
            r0 = r10
            r31 = r11
            r10 = r14
            r22 = r16
            r29 = r23
            r14 = r24
            r23 = r27
            r30 = r28
            r15 = 1056964608(0x3f000000, float:0.5)
            r11 = r40
            r16 = r5
            r5 = r1
            r1 = r32
            p446w0.D0.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r0 = r1
            r1 = 2132018823(0x7f140687, float:1.9675964E38)
            java.lang.String r1 = B3.h.l(r12, r1)
            double r4 = (double) r15
            int r2 = (r4 > r17 ? 1 : (r4 == r17 ? 0 : -1))
            if (r2 <= 0) goto L227
            goto L22a
        L227:
            T.a.a(r19)
        L22a:
            S.x0 r2 = new S.x0
            int r4 = (r15 > r20 ? 1 : (r15 == r20 ? 0 : -1))
            if (r4 <= 0) goto L234
            r9 = r20
        L232:
            r13 = 1
            goto L236
        L234:
            r9 = r15
            goto L232
        L236:
            r2.<init>(r9, r13)
            r4 = r31
            r13 = 256(0x100, float:3.59E-43)
            if (r4 != r13) goto L241
            r4 = 1
            goto L243
        L241:
            r4 = r26
        L243:
            r5 = r16 & 14
            r6 = 4
            if (r5 != r6) goto L24a
            r26 = 1
        L24a:
            r4 = r4 | r26
            java.lang.Object r5 = r12.A()
            if (r4 != 0) goto L25a
            r4 = r29
            if (r5 != r4) goto L257
            goto L25a
        L257:
            r15 = r34
            goto L265
        L25a:
            K.I r5 = new K.I
            r4 = 5
            r15 = r34
            r5.<init>(r15, r4, r0)
            r12.t(r5)
        L265:
            oi.l r5 = (p308oi.l) r5
            w0.Z0$c r4 = new w0.Z0$c
            r6 = r30
            r4.<init>(r1, r6)
            r1 = -882370893(0xffffffffcb6816b3, float:-1.5210163E7)
            r9 = 1
            H0.h r4 = H0.i.c(r1, r9, r4, r12)
            w0.Z0$d r1 = new w0.Z0$d
            r1.<init>(r6)
            r6 = 1956183348(0x7498fd34, float:9.696835E31)
            H0.h r1 = H0.i.c(r6, r9, r1, r12)
            r6 = r22 | r21
            r13 = r6 | r23
            r14 = r25 | 48
            r27 = r9
            java.util.Locale r9 = r3.f82546a
            r11 = 0
            r6 = 2
            r10 = r39
            r0 = r2
            r2 = r5
            r15 = r27
            r5 = r1
            r1 = r33
            p446w0.D0.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r12.Y(r15)
            goto L2a1
        L29e:
            r12.I()
        L2a1:
            z0.S0 r11 = r12.a0()
            if (r11 == 0) goto L2c2
            w0.Y0 r0 = new w0.Y0
            r1 = r32
            r2 = r33
            r3 = r34
            r4 = r35
            r5 = r36
            r6 = r37
            r7 = r38
            r8 = r39
            r9 = r40
            r10 = r42
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r11.f85921d = r0
        L2c2:
            return
    }
}
