package Ub;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class p {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<S.InterfaceC2052c0, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.util.List<p507z1.C7015c> f22607a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f22608b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f22609c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.util.Map<java.lang.String, p024b0.L0> f22610d;

        public a(java.util.List<p507z1.C7015c> r1, int r2, int r3, java.util.Map<java.lang.String, p024b0.L0> r4) {
                r0 = this;
                r0.<init>()
                r0.f22607a = r1
                r0.f22608b = r2
                r0.f22609c = r3
                r0.f22610d = r4
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(S.InterfaceC2052c0 r9, p506z0.InterfaceC6988n r10, java.lang.Integer r11) {
                r8 = this;
                S.c0 r9 = (S.InterfaceC2052c0) r9
                r5 = r10
                z0.n r5 = (p506z0.InterfaceC6988n) r5
                java.lang.Number r11 = (java.lang.Number) r11
                int r10 = r11.intValue()
                java.lang.String r11 = "$this$FlowRow"
                kotlin.jvm.internal.l.g(r9, r11)
                r9 = r10 & 17
                r10 = 16
                if (r9 != r10) goto L21
                boolean r9 = r5.j()
                if (r9 != 0) goto L1d
                goto L21
            L1d:
                r5.I()
                goto L60
            L21:
                java.util.List<z1.c> r9 = r8.f22607a
                java.lang.Iterable r9 = (java.lang.Iterable) r9
                java.util.Iterator r9 = r9.iterator()
                r10 = 0
            L2a:
                boolean r11 = r9.hasNext()
                if (r11 == 0) goto L60
                java.lang.Object r11 = r9.next()
                int r7 = r10 + 1
                if (r10 < 0) goto L5b
                z1.c r11 = (p507z1.C7015c) r11
                int r0 = r8.f22608b
                if (r10 >= r0) goto L40
            L3e:
                r1 = r11
                goto L48
            L40:
                z1.c r11 = new z1.c
                java.lang.String r10 = ""
                r11.<init>(r10)
                goto L3e
            L48:
                O0.i$a r10 = O0.i.a.f14365a
                float r11 = p378s7.I.f75345a
                O0.i r0 = S.C2062f1.f(r10, r11)
                java.util.Map<java.lang.String, b0.L0> r3 = r8.f22610d
                r6 = 6
                int r2 = r8.f22609c
                r4 = 0
                Ub.p.a(r0, r1, r2, r3, r4, r5, r6)
                r10 = r7
                goto L2a
            L5b:
                p042bi.o.z()
                r8 = 0
                throw r8
            L60:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.q<S.InterfaceC2052c0, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.util.List<p507z1.C7015c> f22611a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f22612b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.util.Map<java.lang.String, p024b0.L0> f22613c;

        public b(java.util.List<p507z1.C7015c> r1, int r2, java.util.Map<java.lang.String, p024b0.L0> r3) {
                r0 = this;
                r0.<init>()
                r0.f22611a = r1
                r0.f22612b = r2
                r0.f22613c = r3
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(S.InterfaceC2052c0 r13, p506z0.InterfaceC6988n r14, java.lang.Integer r15) {
                r12 = this;
                S.c0 r13 = (S.InterfaceC2052c0) r13
                r9 = r14
                z0.n r9 = (p506z0.InterfaceC6988n) r9
                java.lang.Number r15 = (java.lang.Number) r15
                int r14 = r15.intValue()
                java.lang.String r15 = "$this$FlowRow"
                kotlin.jvm.internal.l.g(r13, r15)
                r13 = r14 & 17
                r14 = 16
                if (r13 != r14) goto L21
                boolean r13 = r9.j()
                if (r13 != 0) goto L1d
                goto L21
            L1d:
                r9.I()
                goto L4e
            L21:
                java.util.List<z1.c> r13 = r12.f22611a
                java.lang.Iterable r13 = (java.lang.Iterable) r13
                java.util.Iterator r13 = r13.iterator()
            L29:
                boolean r14 = r13.hasNext()
                if (r14 == 0) goto L4e
                java.lang.Object r14 = r13.next()
                r1 = r14
                z1.c r1 = (p507z1.C7015c) r1
                O0.i$a r14 = O0.i.a.f14365a
                float r15 = p378s7.I.f75345a
                O0.i r0 = S.C2062f1.f(r14, r15)
                r10 = 6
                r11 = 120(0x78, float:1.68E-43)
                int r2 = r12.f22612b
                r3 = 0
                r4 = 0
                r6 = 0
                r7 = 0
                java.util.Map<java.lang.String, b0.L0> r8 = r12.f22613c
                Ub.p.e(r0, r1, r2, r3, r4, r6, r7, r8, r9, r10, r11)
                goto L29
            L4e:
                kotlin.Unit r12 = kotlin.Unit.f62964a
                return r12
        }
    }

    public static final void a(O0.i r22, p507z1.C7015c r23, int r24, java.util.Map r25, H.C1154b0 r26, p506z0.InterfaceC6988n r27, int r28) {
            r0 = r23
            r10 = r24
            r11 = r25
            r1 = 1
            r2 = 2
            java.lang.String r3 = "text"
            kotlin.jvm.internal.l.g(r0, r3)
            r3 = -1062751156(0xffffffffc0a7b44c, float:-5.240759)
            r4 = r27
            z0.q r7 = r4.i(r3)
            boolean r3 = r7.O(r0)
            if (r3 == 0) goto L1f
            r3 = 32
            goto L21
        L1f:
            r3 = 16
        L21:
            r3 = r28 | r3
            boolean r4 = r7.e(r10)
            if (r4 == 0) goto L2c
            r4 = 256(0x100, float:3.59E-43)
            goto L2e
        L2c:
            r4 = 128(0x80, float:1.8E-43)
        L2e:
            r3 = r3 | r4
            boolean r4 = r7.C(r11)
            if (r4 == 0) goto L38
            r4 = 2048(0x800, float:2.87E-42)
            goto L3a
        L38:
            r4 = 1024(0x400, float:1.435E-42)
        L3a:
            r3 = r3 | r4
            r4 = 250(0xfa, float:3.5E-43)
            boolean r5 = r7.e(r4)
            if (r5 == 0) goto L46
            r5 = 16384(0x4000, float:2.2959E-41)
            goto L48
        L46:
            r5 = 8192(0x2000, float:1.148E-41)
        L48:
            r3 = r3 | r5
            r5 = 65536(0x10000, float:9.1835E-41)
            r3 = r3 | r5
            r5 = 74899(0x12493, float:1.04956E-40)
            r5 = r5 & r3
            r6 = 74898(0x12492, float:1.04954E-40)
            if (r5 != r6) goto L63
            boolean r5 = r7.j()
            if (r5 != 0) goto L5c
            goto L63
        L5c:
            r7.I()
            r5 = r26
            goto L133
        L63:
            r7.z0()
            r5 = r28 & 1
            z0.n$a$a r6 = p506z0.InterfaceC6988n.a.f86081a
            r8 = 0
            r9 = -458753(0xfffffffffff8ffff, float:NaN)
            if (r5 == 0) goto L7e
            boolean r5 = r7.g0()
            if (r5 == 0) goto L77
            goto L7e
        L77:
            r7.I()
            r3 = r3 & r9
            r12 = r26
            goto Le9
        L7e:
            I.C r5 = I.D.f6597d
            I.R0 r4 = I.C1251m.f(r4, r8, r5, r2)
            H.N0 r4 = H.C1182p0.e(r4, r2)
            r5 = 6
            r12 = 1061158912(0x3f400000, float:0.75)
            r13 = 0
            r14 = 0
            I.l0 r5 = I.C1251m.e(r12, r13, r14, r5)
            r13 = 1063675494(0x3f666666, float:0.9)
            H.N0 r5 = H.C1182p0.g(r5, r13)
            H.N0 r4 = r4.b(r5)
            r5 = 1112014848(0x42480000, float:50.0)
            r13 = 4
            I.l0 r5 = I.C1251m.e(r12, r5, r14, r13)
            r12 = 1211326915(0x483361c3, float:183687.05)
            r7.P(r12)
            java.lang.Object r12 = r7.A()
            if (r12 != r6) goto Lb7
            I.h1 r12 = new I.h1
            r12.<init>(r2)
            r7.t(r12)
        Lb7:
            oi.l r12 = (p308oi.l) r12
            r7.Y(r8)
            H.H0 r13 = new H.H0
            r13.<init>(r12)
            H.N0 r12 = new H.N0
            H.f1 r14 = new H.f1
            H.c1 r15 = new H.c1
            r15.<init>(r13, r5)
            r18 = 0
            r19 = 0
            r16 = r15
            r15 = 0
            r17 = 0
            r20 = 125(0x7d, float:1.75E-43)
            r14.<init>(r15, r16, r17, r18, r19, r20)
            r12.<init>(r14)
            H.N0 r4 = r4.b(r12)
            H.P0 r5 = H.O0.f5679a
            int r12 = H.C1155c.f5745b
            H.b0 r12 = new H.b0
            r12.<init>(r4, r5)
            r3 = r3 & r9
        Le9:
            r7.Z()
            r4 = r3
            O0.e r3 = O0.c.a.f14343e
            r5 = 1211332944(0x48337950, float:183781.25)
            r7.P(r5)
            boolean r5 = r7.C(r12)
            java.lang.Object r9 = r7.A()
            if (r5 != 0) goto L101
            if (r9 != r6) goto L109
        L101:
            Ba.W r9 = new Ba.W
            r9.<init>(r12, r2)
            r7.t(r9)
        L109:
            r2 = r9
            oi.l r2 = (p308oi.l) r2
            r7.Y(r8)
            Ub.k r5 = new Ub.k
            r6 = r22
            r5.<init>(r6, r10, r11)
            r8 = 1644902184(0x620b3728, float:6.4201796E20)
            H0.h r1 = H0.i.c(r8, r1, r5, r7)
            int r4 = r4 >> 3
            r4 = r4 & 14
            r5 = 1575984(0x180c30, float:2.208424E-39)
            r8 = r4 | r5
            r4 = 0
            r5 = 0
            r9 = 48
            r21 = r6
            r6 = r1
            r1 = r21
            H.C1155c.b(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r5 = r12
        L133:
            z0.S0 r7 = r7.a0()
            if (r7 == 0) goto L148
            Ub.h r0 = new Ub.h
            r1 = r22
            r2 = r23
            r6 = r28
            r3 = r10
            r4 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        L148:
            return
    }

    public static final void b(O0.i r21, java.lang.String r22, int r23, int r24, float r25, boolean r26, java.util.Map r27, p308oi.a r28, p506z0.InterfaceC6988n r29, int r30) {
            r1 = r21
            r2 = r22
            r7 = r27
            r9 = r30
            r0 = 1278128215(0x4c2eb057, float:4.5793628E7)
            r3 = r29
            z0.q r0 = r3.i(r0)
            r3 = r9 & 6
            if (r3 != 0) goto L20
            boolean r3 = r0.O(r1)
            if (r3 == 0) goto L1d
            r3 = 4
            goto L1e
        L1d:
            r3 = 2
        L1e:
            r3 = r3 | r9
            goto L21
        L20:
            r3 = r9
        L21:
            r4 = r9 & 48
            r5 = 32
            if (r4 != 0) goto L32
            boolean r4 = r0.O(r2)
            if (r4 == 0) goto L2f
            r4 = r5
            goto L31
        L2f:
            r4 = 16
        L31:
            r3 = r3 | r4
        L32:
            r4 = r9 & 384(0x180, float:5.38E-43)
            if (r4 != 0) goto L45
            r4 = r23
            boolean r8 = r0.e(r4)
            if (r8 == 0) goto L41
            r8 = 256(0x100, float:3.59E-43)
            goto L43
        L41:
            r8 = 128(0x80, float:1.8E-43)
        L43:
            r3 = r3 | r8
            goto L47
        L45:
            r4 = r23
        L47:
            r8 = r9 & 3072(0xc00, float:4.305E-42)
            if (r8 != 0) goto L5a
            r8 = r24
            boolean r11 = r0.e(r8)
            if (r11 == 0) goto L56
            r11 = 2048(0x800, float:2.87E-42)
            goto L58
        L56:
            r11 = 1024(0x400, float:1.435E-42)
        L58:
            r3 = r3 | r11
            goto L5c
        L5a:
            r8 = r24
        L5c:
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            r11 = 196608(0x30000, float:2.75506E-40)
            r11 = r11 & r9
            r14 = r26
            if (r11 != 0) goto L71
            boolean r11 = r0.c(r14)
            if (r11 == 0) goto L6e
            r11 = 131072(0x20000, float:1.83671E-40)
            goto L70
        L6e:
            r11 = 65536(0x10000, float:9.1835E-41)
        L70:
            r3 = r3 | r11
        L71:
            r11 = 1572864(0x180000, float:2.204052E-39)
            r11 = r11 & r9
            if (r11 != 0) goto L82
            boolean r11 = r0.C(r7)
            if (r11 == 0) goto L7f
            r11 = 1048576(0x100000, float:1.469368E-39)
            goto L81
        L7f:
            r11 = 524288(0x80000, float:7.34684E-40)
        L81:
            r3 = r3 | r11
        L82:
            r11 = 12582912(0xc00000, float:1.7632415E-38)
            r11 = r11 & r9
            if (r11 != 0) goto L94
            r11 = 0
            boolean r11 = r0.C(r11)
            if (r11 == 0) goto L91
            r11 = 8388608(0x800000, float:1.1754944E-38)
            goto L93
        L91:
            r11 = 4194304(0x400000, float:5.877472E-39)
        L93:
            r3 = r3 | r11
        L94:
            r11 = 100663296(0x6000000, float:2.4074124E-35)
            r11 = r11 & r9
            if (r11 != 0) goto La9
            r11 = r28
            boolean r16 = r0.C(r11)
            if (r16 == 0) goto La4
            r16 = 67108864(0x4000000, float:1.5046328E-36)
            goto La6
        La4:
            r16 = 33554432(0x2000000, float:9.403955E-38)
        La6:
            r3 = r3 | r16
            goto Lab
        La9:
            r11 = r28
        Lab:
            r16 = 38347923(0x2492493, float:1.4777644E-37)
            r13 = r3 & r16
            r10 = 38347922(0x2492492, float:1.4777643E-37)
            if (r13 != r10) goto Lc3
            boolean r10 = r0.j()
            if (r10 != 0) goto Lbc
            goto Lc3
        Lbc:
            r0.I()
            r5 = r25
            goto L26c
        Lc3:
            r10 = 1612125396(0x601714d4, float:4.3546237E19)
            r0.P(r10)
            r10 = r3 & 112(0x70, float:1.57E-43)
            r20 = 1
            if (r10 != r5) goto Ld2
            r16 = r20
            goto Ld4
        Ld2:
            r16 = 0
        Ld4:
            boolean r17 = r0.O(r7)
            r16 = r16 | r17
            java.lang.Object r6 = r0.A()
            z0.n$a$a r5 = p506z0.InterfaceC6988n.a.f86081a
            if (r16 != 0) goto Le4
            if (r6 != r5) goto L138
        Le4:
            java.lang.String r6 = " "
            java.lang.String[] r15 = new java.lang.String[]{r6}
            r12 = 6
            java.util.List r12 = Gj.A.a0(r2, r15, r12)
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.ArrayList r15 = new java.util.ArrayList
            r13 = 10
            int r13 = p042bi.p.A(r12, r13)
            r15.<init>(r13)
            java.util.Iterator r12 = r12.iterator()
        L100:
            boolean r13 = r12.hasNext()
            if (r13 == 0) goto L134
            java.lang.Object r13 = r12.next()
            java.lang.String r13 = (java.lang.String) r13
            z1.c$b r4 = new z1.c$b
            r4.<init>()
            java.util.Set r8 = r7.keySet()
            boolean r8 = r8.contains(r13)
            if (r8 == 0) goto L122
            p024b0.M0.a(r4, r13)
            r4.c(r6)
            goto L128
        L122:
            r4.c(r13)
            r4.c(r6)
        L128:
            z1.c r4 = r4.i()
            r15.add(r4)
            r4 = r23
            r8 = r24
            goto L100
        L134:
            r0.t(r15)
            r6 = r15
        L138:
            r15 = r6
            java.util.List r15 = (java.util.List) r15
            r4 = 0
            r0.Y(r4)
            java.lang.Object[] r4 = new java.lang.Object[]{r2}
            r6 = 1612132323(0x60172fe3, float:4.3576702E19)
            r0.P(r6)
            java.lang.Object r6 = r0.A()
            if (r6 != r5) goto L158
            Sa.l r6 = new Sa.l
            r8 = 2
            r6.<init>(r8)
            r0.t(r6)
        L158:
            oi.a r6 = (p308oi.a) r6
            r8 = 0
            r0.Y(r8)
            r12 = 48
            java.lang.Object r4 = L0.d.d(r4, r6, r0, r12)
            z0.r0 r4 = (p506z0.InterfaceC6996r0) r4
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r14)
            r12 = 1612135032(0x60173a78, float:4.3588617E19)
            r0.P(r12)
            r12 = 458752(0x70000, float:6.42848E-40)
            r12 = r12 & r3
            r13 = 131072(0x20000, float:1.83671E-40)
            if (r12 != r13) goto L17a
            r12 = r20
            goto L17b
        L17a:
            r12 = r8
        L17b:
            boolean r13 = r0.O(r4)
            r12 = r12 | r13
            boolean r13 = r0.C(r15)
            r12 = r12 | r13
            r13 = 57344(0xe000, float:8.0356E-41)
            r13 = r13 & r3
            r8 = 16384(0x4000, float:2.2959E-41)
            if (r13 != r8) goto L190
            r8 = r20
            goto L191
        L190:
            r8 = 0
        L191:
            r8 = r8 | r12
            r12 = 234881024(0xe000000, float:1.5777218E-30)
            r12 = r12 & r3
            r13 = 67108864(0x4000000, float:1.5046328E-36)
            if (r12 != r13) goto L19c
            r12 = r20
            goto L19d
        L19c:
            r12 = 0
        L19d:
            r8 = r8 | r12
            java.lang.Object r12 = r0.A()
            r18 = 1056964608(0x3f000000, float:0.5)
            if (r8 != 0) goto L1ae
            if (r12 != r5) goto L1a9
            goto L1ae
        L1a9:
            r8 = r4
            r4 = 8388608(0x800000, float:1.1754944E-38)
            r11 = 0
            goto L1c2
        L1ae:
            Ub.l r13 = new Ub.l
            r19 = 0
            r17 = r4
            r16 = r11
            r4 = 8388608(0x800000, float:1.1754944E-38)
            r11 = 0
            r13.<init>(r14, r15, r16, r17, r18, r19)
            r8 = r17
            r0.t(r13)
            r12 = r13
        L1c2:
            oi.p r12 = (p308oi.p) r12
            r0.Y(r11)
            p506z0.V.f(r2, r6, r12, r0)
            r6 = 1612161171(0x6017a093, float:4.3703577E19)
            r0.P(r6)
            r6 = 32
            if (r10 != r6) goto L1d7
            r13 = r20
            goto L1d8
        L1d7:
            r13 = r11
        L1d8:
            java.lang.Object r6 = r0.A()
            if (r13 != 0) goto L1e0
            if (r6 != r5) goto L1e8
        L1e0:
            z1.c r6 = new z1.c
            r6.<init>(r2)
            r0.t(r6)
        L1e8:
            z1.c r6 = (p507z1.C7015c) r6
            r0.Y(r11)
            r10 = 1065353216(0x3f800000, float:1.0)
            O0.i r10 = S.C2062f1.e(r1, r10)
            r12 = 1612168647(0x6017bdc7, float:4.3736457E19)
            r0.P(r12)
            boolean r12 = r0.O(r6)
            java.lang.Object r13 = r0.A()
            if (r12 != 0) goto L205
            if (r13 != r5) goto L20e
        L205:
            U5.V r13 = new U5.V
            r12 = 1
            r13.<init>(r6, r12)
            r0.t(r13)
        L20e:
            oi.l r13 = (p308oi.l) r13
            r0.Y(r11)
            O0.i r10 = p447w1.v.a(r10, r13)
            r6 = 1612172282(0x6017cbfa, float:4.3752444E19)
            r0.P(r6)
            boolean r6 = r0.C(r15)
            r12 = r3 & 896(0x380, float:1.256E-42)
            r13 = 256(0x100, float:3.59E-43)
            if (r12 != r13) goto L22a
            r13 = r20
            goto L22b
        L22a:
            r13 = r11
        L22b:
            r6 = r6 | r13
            r12 = r3 & 7168(0x1c00, float:1.0045E-41)
            r13 = 2048(0x800, float:2.87E-42)
            if (r12 != r13) goto L235
            r13 = r20
            goto L236
        L235:
            r13 = r11
        L236:
            r6 = r6 | r13
            boolean r12 = r0.C(r7)
            r6 = r6 | r12
            r12 = 29360128(0x1c00000, float:7.052966E-38)
            r3 = r3 & r12
            if (r3 != r4) goto L244
            r13 = r20
            goto L245
        L244:
            r13 = r11
        L245:
            r3 = r6 | r13
            boolean r4 = r0.O(r8)
            r3 = r3 | r4
            java.lang.Object r4 = r0.A()
            if (r3 != 0) goto L254
            if (r4 != r5) goto L262
        L254:
            Ub.i r3 = new Ub.i
            r5 = r23
            r6 = r24
            r4 = r15
            r3.<init>(r4, r5, r6, r7, r8)
            r0.t(r3)
            r4 = r3
        L262:
            oi.p r4 = (p308oi.p) r4
            r0.Y(r11)
            p252m1.K0.a(r10, r4, r0, r11, r11)
            r5 = r18
        L26c:
            z0.S0 r10 = r0.a0()
            if (r10 == 0) goto L283
            Ub.j r0 = new Ub.j
            r3 = r23
            r4 = r24
            r6 = r26
            r7 = r27
            r8 = r28
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r10.f85921d = r0
        L283:
            return
    }

    public static final void c(O0.i r25, p507z1.C7015c r26, int r27, int r28, boolean r29, I.M r30, java.util.Map r31, p506z0.InterfaceC6988n r32, int r33) {
            r1 = r25
            r2 = r26
            r0 = r27
            r3 = r29
            r8 = r33
            java.lang.String r4 = "text"
            kotlin.jvm.internal.l.g(r2, r4)
            r4 = 1498619153(0x59531d11, float:3.7139487E15)
            r5 = r32
            z0.q r9 = r5.i(r4)
            r4 = r8 & 6
            r5 = 2
            if (r4 != 0) goto L28
            boolean r4 = r9.O(r1)
            if (r4 == 0) goto L25
            r4 = 4
            goto L26
        L25:
            r4 = r5
        L26:
            r4 = r4 | r8
            goto L29
        L28:
            r4 = r8
        L29:
            r6 = r8 & 48
            r7 = 32
            if (r6 != 0) goto L3a
            boolean r6 = r9.O(r2)
            if (r6 == 0) goto L37
            r6 = r7
            goto L39
        L37:
            r6 = 16
        L39:
            r4 = r4 | r6
        L3a:
            r6 = r8 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L4a
            boolean r6 = r9.e(r0)
            if (r6 == 0) goto L47
            r6 = 256(0x100, float:3.59E-43)
            goto L49
        L47:
            r6 = 128(0x80, float:1.8E-43)
        L49:
            r4 = r4 | r6
        L4a:
            r6 = r8 & 3072(0xc00, float:4.305E-42)
            r15 = r28
            if (r6 != 0) goto L5c
            boolean r6 = r9.e(r15)
            if (r6 == 0) goto L59
            r6 = 2048(0x800, float:2.87E-42)
            goto L5b
        L59:
            r6 = 1024(0x400, float:1.435E-42)
        L5b:
            r4 = r4 | r6
        L5c:
            r6 = r8 & 24576(0x6000, float:3.4438E-41)
            if (r6 != 0) goto L6c
            boolean r6 = r9.c(r3)
            if (r6 == 0) goto L69
            r6 = 16384(0x4000, float:2.2959E-41)
            goto L6b
        L69:
            r6 = 8192(0x2000, float:1.148E-41)
        L6b:
            r4 = r4 | r6
        L6c:
            r6 = 196608(0x30000, float:2.75506E-40)
            r6 = r6 & r8
            if (r6 != 0) goto L74
            r6 = 65536(0x10000, float:9.1835E-41)
            r4 = r4 | r6
        L74:
            r6 = 1572864(0x180000, float:2.204052E-39)
            r6 = r6 & r8
            r11 = r31
            if (r6 != 0) goto L87
            boolean r6 = r9.C(r11)
            if (r6 == 0) goto L84
            r6 = 1048576(0x100000, float:1.469368E-39)
            goto L86
        L84:
            r6 = 524288(0x80000, float:7.34684E-40)
        L86:
            r4 = r4 | r6
        L87:
            r6 = 599187(0x92493, float:8.3964E-40)
            r6 = r6 & r4
            r12 = 599186(0x92492, float:8.39638E-40)
            if (r6 != r12) goto La0
            boolean r6 = r9.j()
            if (r6 != 0) goto L97
            goto La0
        L97:
            r9.I()
            r6 = r30
            r20 = r9
            goto L225
        La0:
            r9.z0()
            r6 = r8 & 1
            r12 = 0
            r13 = 0
            r14 = -458753(0xfffffffffff8ffff, float:NaN)
            if (r6 == 0) goto Lbb
            boolean r6 = r9.g0()
            if (r6 == 0) goto Lb3
            goto Lbb
        Lb3:
            r9.I()
            r4 = r4 & r14
            r6 = r30
        Lb9:
            r14 = r4
            goto Lce
        Lbb:
            I.C r6 = I.D.f6597d
            r32 = r14
            r14 = 1500(0x5dc, float:2.102E-42)
            I.R0 r5 = I.C1251m.f(r14, r13, r6, r5)
            r6 = 6
            I.M r5 = I.C1251m.a(r5, r12, r6)
            r4 = r4 & r32
            r6 = r5
            goto Lb9
        Lce:
            r9.Z()
            r4 = -859720457(0xffffffffccc1b4f7, float:-1.015582E8)
            r9.P(r4)
            java.lang.Object r4 = r9.A()
            z0.n$a$a r5 = p506z0.InterfaceC6988n.a.f86081a
            if (r4 != r5) goto Le6
            z0.C0 r4 = C4.f.h(r12)
            r9.t(r4)
        Le6:
            r12 = r4
            z0.t0 r12 = (p506z0.InterfaceC7000t0) r12
            r9.Y(r13)
            r4 = -859717948(0xffffffffccc1bec4, float:-1.0157827E8)
            r9.P(r4)
            r4 = r14 & 112(0x70, float:1.57E-43)
            r16 = 1
            if (r4 != r7) goto Lfb
            r17 = r16
            goto Lfd
        Lfb:
            r17 = r13
        Lfd:
            java.lang.Object r7 = r9.A()
            if (r17 != 0) goto L105
            if (r7 != r5) goto L10d
        L105:
            r7 = 0
            I.c r7 = I.C1235e.a(r7)
            r9.t(r7)
        L10d:
            I.c r7 = (I.C1231c) r7
            r9.Y(r13)
            java.lang.Boolean r13 = java.lang.Boolean.valueOf(r3)
            r10 = -859715287(0xffffffffccc1c929, float:-1.0159956E8)
            r9.P(r10)
            r30 = 57344(0xe000, float:8.0356E-41)
            r10 = r14 & r30
            r2 = 16384(0x4000, float:2.2959E-41)
            if (r10 != r2) goto L12a
            r32 = r16
        L127:
            r2 = 32
            goto L12d
        L12a:
            r32 = 0
            goto L127
        L12d:
            if (r4 != r2) goto L132
            r2 = r16
            goto L133
        L132:
            r2 = 0
        L133:
            r2 = r32 | r2
            boolean r4 = r9.C(r7)
            r2 = r2 | r4
            boolean r4 = r9.C(r6)
            r2 = r2 | r4
            java.lang.Object r4 = r9.A()
            if (r2 != 0) goto L150
            if (r4 != r5) goto L148
            goto L150
        L148:
            r2 = r4
            r8 = r5
            r24 = r6
            r5 = r7
            r4 = r26
            goto L160
        L150:
            Ub.o r2 = new Ub.o
            r4 = r5
            r5 = r7
            r7 = 0
            r8 = r4
            r4 = r26
            r2.<init>(r3, r4, r5, r6, r7)
            r24 = r6
            r9.t(r2)
        L160:
            oi.p r2 = (p308oi.p) r2
            r6 = 0
            r9.Y(r6)
            p506z0.V.f(r13, r4, r2, r9)
            O0.i$a r2 = O0.i.a.f14365a
            r6 = -859701240(0xffffffffccc20008, float:-1.0171194E8)
            r9.P(r6)
            java.lang.Object r6 = r9.A()
            if (r6 != r8) goto L180
            Sa.T r6 = new Sa.T
            r7 = 2
            r6.<init>(r7)
            r9.t(r6)
        L180:
            oi.l r6 = (p308oi.l) r6
            r7 = 0
            r9.Y(r7)
            O0.i r2 = V0.L.a(r2, r6)
            r6 = -859696105(0xffffffffccc21417, float:-1.01753016E8)
            r9.P(r6)
            r6 = 16384(0x4000, float:2.2959E-41)
            if (r10 != r6) goto L195
            goto L197
        L195:
            r16 = 0
        L197:
            boolean r6 = r9.C(r5)
            r6 = r16 | r6
            java.lang.Object r7 = r9.A()
            if (r6 != 0) goto L1a5
            if (r7 != r8) goto L1ad
        L1a5:
            Ub.c r7 = new Ub.c
            r7.<init>(r3, r5, r12)
            r9.t(r7)
        L1ad:
            oi.l r7 = (p308oi.l) r7
            r6 = 0
            r9.Y(r6)
            O0.i r2 = S0.l.b(r2, r7)
            z0.E1 r5 = Rb.n.f17009d
            java.lang.Object r5 = r9.y(r5)
            bc.a r5 = (p036bc.a) r5
            long r5 = r5.f35667z
            O0.i r2 = r1.d1(r2)
            z0.E1 r7 = Rb.n.f17010e
            java.lang.Object r7 = r9.y(r7)
            bc.g r7 = (p036bc.g) r7
            g8.a r7 = r7.l
            z1.X r19 = r7.d(r9)
            K1.h r10 = new K1.h
            r10.<init>(r0)
            r7 = -859584368(0xffffffffccc3c890, float:-1.0264691E8)
            r9.P(r7)
            java.lang.Object r7 = r9.A()
            if (r7 != r8) goto L1ed
            L0.g r7 = new L0.g
            r8 = 2
            r7.<init>(r12, r8)
            r9.t(r7)
        L1ed:
            r18 = r7
            oi.l r18 = (p308oi.l) r18
            r7 = 0
            r9.Y(r7)
            int r7 = r14 >> 3
            r21 = r7 & 14
            int r7 = r14 >> 6
            r7 = r7 & 14
            r8 = 12583296(0xc00180, float:1.7632953E-38)
            r7 = r7 | r8
            int r8 = r14 << 3
            r8 = r8 & r30
            r7 = r7 | r8
            r8 = 3670016(0x380000, float:5.142788E-39)
            r8 = r8 & r14
            r22 = r7 | r8
            r14 = 0
            r16 = 0
            r4 = r5
            r6 = 0
            r20 = r9
            r8 = 0
            r11 = 0
            r13 = 2
            r23 = 44024(0xabf8, float:6.1691E-41)
            r17 = r31
            r3 = r2
            r2 = r26
            p446w0.S5.c(r2, r3, r4, r6, r8, r10, r11, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            r6 = r24
        L225:
            z0.S0 r9 = r20.a0()
            if (r9 == 0) goto L23e
            Ub.d r0 = new Ub.d
            r2 = r26
            r3 = r27
            r4 = r28
            r5 = r29
            r7 = r31
            r8 = r33
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.f85921d = r0
        L23e:
            return
    }

    public static final void d(java.util.List<p507z1.C7015c> r16, int r17, int r18, int r19, java.util.Map<java.lang.String, p024b0.L0> r20, p506z0.InterfaceC6988n r21, int r22) {
            r1 = r16
            r2 = r17
            r3 = r18
            r5 = r20
            r0 = -642067850(0xffffffffd9bad276, float:-6.573219E15)
            r4 = r21
            z0.q r13 = r4.i(r0)
            boolean r0 = r13.C(r1)
            if (r0 == 0) goto L19
            r0 = 4
            goto L1a
        L19:
            r0 = 2
        L1a:
            r0 = r22 | r0
            boolean r4 = r13.e(r2)
            if (r4 == 0) goto L25
            r4 = 32
            goto L27
        L25:
            r4 = 16
        L27:
            r0 = r0 | r4
            boolean r4 = r13.e(r3)
            if (r4 == 0) goto L31
            r4 = 256(0x100, float:3.59E-43)
            goto L33
        L31:
            r4 = 128(0x80, float:1.8E-43)
        L33:
            r0 = r0 | r4
            r11 = r19
            boolean r4 = r13.e(r11)
            if (r4 == 0) goto L3f
            r4 = 2048(0x800, float:2.87E-42)
            goto L41
        L3f:
            r4 = 1024(0x400, float:1.435E-42)
        L41:
            r0 = r0 | r4
            boolean r4 = r13.C(r5)
            if (r4 == 0) goto L4b
            r4 = 16384(0x4000, float:2.2959E-41)
            goto L4d
        L4b:
            r4 = 8192(0x2000, float:1.148E-41)
        L4d:
            r0 = r0 | r4
            r4 = r0 & 9363(0x2493, float:1.312E-41)
            r6 = 9362(0x2492, float:1.3119E-41)
            if (r4 != r6) goto L5f
            boolean r4 = r13.j()
            if (r4 != 0) goto L5b
            goto L5f
        L5b:
            r13.I()
            goto L88
        L5f:
            O0.i$a r4 = O0.i.a.f14365a
            r6 = 1065353216(0x3f800000, float:1.0)
            O0.i r6 = S.C2062f1.e(r4, r6)
            S.e$l r8 = S.C2057e.f18733c
            Ub.p$a r4 = new Ub.p$a
            r4.<init>(r1, r2, r3, r5)
            r7 = -1950183205(0xffffffff8bc290db, float:-7.4944036E-32)
            r9 = 1
            H0.h r12 = H0.i.c(r7, r9, r4, r13)
            int r0 = r0 << 6
            r4 = 458752(0x70000, float:6.42848E-40)
            r0 = r0 & r4
            r4 = 1573254(0x180186, float:2.204598E-39)
            r14 = r0 | r4
            r9 = 0
            r10 = 0
            r7 = 0
            r15 = 26
            S.S.b(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
        L88:
            z0.S0 r7 = r13.a0()
            if (r7 == 0) goto L99
            Ub.b r0 = new Ub.b
            r4 = r19
            r6 = r22
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        L99:
            return
    }

    public static final void e(O0.i r24, p507z1.C7015c r25, int r26, p507z1.X r27, long r28, int r30, int r31, java.util.Map<java.lang.String, p024b0.L0> r32, p506z0.InterfaceC6988n r33, int r34, int r35) {
            r1 = r24
            r2 = r25
            r0 = r26
            r3 = r34
            java.lang.String r4 = "text"
            kotlin.jvm.internal.l.g(r2, r4)
            r4 = 1310611912(0x4e1e59c8, float:6.64171E8)
            r5 = r33
            z0.q r4 = r5.i(r4)
            r5 = r3 & 6
            r6 = 2
            if (r5 != 0) goto L26
            boolean r5 = r4.O(r1)
            if (r5 == 0) goto L23
            r5 = 4
            goto L24
        L23:
            r5 = r6
        L24:
            r5 = r5 | r3
            goto L27
        L26:
            r5 = r3
        L27:
            r7 = r3 & 48
            if (r7 != 0) goto L37
            boolean r7 = r4.O(r2)
            if (r7 == 0) goto L34
            r7 = 32
            goto L36
        L34:
            r7 = 16
        L36:
            r5 = r5 | r7
        L37:
            r7 = r3 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L47
            boolean r7 = r4.e(r0)
            if (r7 == 0) goto L44
            r7 = 256(0x100, float:3.59E-43)
            goto L46
        L44:
            r7 = 128(0x80, float:1.8E-43)
        L46:
            r5 = r5 | r7
        L47:
            r7 = r3 & 3072(0xc00, float:4.305E-42)
            if (r7 != 0) goto L4d
            r5 = r5 | 1024(0x400, float:1.435E-42)
        L4d:
            r7 = r3 & 24576(0x6000, float:3.4438E-41)
            if (r7 != 0) goto L53
            r5 = r5 | 8192(0x2000, float:1.148E-41)
        L53:
            r7 = r35 & 32
            r8 = 196608(0x30000, float:2.75506E-40)
            if (r7 == 0) goto L5d
            r5 = r5 | r8
        L5a:
            r8 = r30
            goto L6e
        L5d:
            r8 = r8 & r3
            if (r8 != 0) goto L5a
            r8 = r30
            boolean r9 = r4.e(r8)
            if (r9 == 0) goto L6b
            r9 = 131072(0x20000, float:1.83671E-40)
            goto L6d
        L6b:
            r9 = 65536(0x10000, float:9.1835E-41)
        L6d:
            r5 = r5 | r9
        L6e:
            r9 = 1572864(0x180000, float:2.204052E-39)
            r5 = r5 | r9
            r9 = 12582912(0xc00000, float:1.7632415E-38)
            r9 = r9 & r3
            if (r9 != 0) goto L85
            r9 = r32
            boolean r10 = r4.C(r9)
            if (r10 == 0) goto L81
            r10 = 8388608(0x800000, float:1.1754944E-38)
            goto L83
        L81:
            r10 = 4194304(0x400000, float:5.877472E-39)
        L83:
            r5 = r5 | r10
            goto L87
        L85:
            r9 = r32
        L87:
            r10 = 4793491(0x492493, float:6.717112E-39)
            r10 = r10 & r5
            r11 = 4793490(0x492492, float:6.71711E-39)
            if (r10 != r11) goto La4
            boolean r10 = r4.j()
            if (r10 != 0) goto L97
            goto La4
        L97:
            r4.I()
            r5 = r28
            r1 = r4
            r7 = r8
            r4 = r27
            r8 = r31
            goto L16d
        La4:
            r4.z0()
            r10 = r3 & 1
            r11 = -64513(0xffffffffffff03ff, float:NaN)
            if (r10 == 0) goto Lc1
            boolean r10 = r4.g0()
            if (r10 == 0) goto Lb5
            goto Lc1
        Lb5:
            r4.I()
            r5 = r5 & r11
            r19 = r27
            r12 = r28
            r6 = r31
            r15 = r8
            goto Le4
        Lc1:
            z0.E1 r10 = Rb.n.f17010e
            java.lang.Object r10 = r4.y(r10)
            bc.g r10 = (p036bc.g) r10
            g8.a r10 = r10.l
            z1.X r10 = r10.d(r4)
            z0.E1 r12 = Rb.n.f17009d
            java.lang.Object r12 = r4.y(r12)
            bc.a r12 = (p036bc.a) r12
            long r12 = r12.f35615B
            r5 = r5 & r11
            if (r7 == 0) goto Le0
            r7 = 2147483647(0x7fffffff, float:NaN)
            goto Le1
        Le0:
            r7 = r8
        Le1:
            r15 = r7
            r19 = r10
        Le4:
            r4.Z()
            O0.e r7 = O0.c.a.f14343e
            r8 = 0
            m1.a0 r7 = S.C2076l.d(r7, r8)
            long r10 = r4.f86140T
            int r8 = java.lang.Long.hashCode(r10)
            z0.J0 r10 = r4.T()
            O0.i r11 = O0.h.c(r1, r4)
            o1.g$a r14 = p291o1.InterfaceC5563g.f66765I
            r14.getClass()
            o1.E$a r14 = p291o1.InterfaceC5563g.a.f66767b
            r4.G()
            boolean r1 = r4.f86139S
            if (r1 == 0) goto L10e
            r4.H(r14)
            goto L111
        L10e:
            r4.r()
        L111:
            o1.g$a$c r1 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r7, r1, r4)
            o1.g$a$e r1 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r10, r1, r4)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r8)
            o1.g$a$b r7 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r4, r1, r7)
            o1.g$a$a r1 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r4, r1)
            o1.g$a$d r1 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r11, r1, r4)
            K1.h r10 = new K1.h
            r10.<init>(r0)
            int r1 = r5 >> 3
            r21 = r1 & 14
            int r7 = r5 >> 6
            r7 = r7 & 14
            int r5 = r5 >> 12
            r5 = r5 & 896(0x380, float:1.256E-42)
            r5 = r5 | r7
            r7 = 57344(0xe000, float:8.0356E-41)
            r7 = r7 & r1
            r5 = r5 | r7
            r7 = 3670016(0x380000, float:5.142788E-39)
            r1 = r1 & r7
            r22 = r5 | r1
            r16 = 0
            r18 = 0
            r3 = 0
            r20 = r4
            r4 = r12
            r13 = r6
            r6 = 0
            r8 = 0
            r11 = 0
            r14 = 0
            r23 = 175098(0x2abfa, float:2.45365E-40)
            r17 = r32
            p446w0.S5.c(r2, r3, r4, r6, r8, r10, r11, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            r1 = r20
            r2 = 1
            r1.Y(r2)
            r5 = r4
            r8 = r13
            r7 = r15
            r4 = r19
        L16d:
            z0.S0 r12 = r1.a0()
            if (r12 == 0) goto L186
            Ub.e r0 = new Ub.e
            r1 = r24
            r2 = r25
            r3 = r26
            r9 = r32
            r10 = r34
            r11 = r35
            r0.<init>(r1, r2, r3, r4, r5, r7, r8, r9, r10, r11)
            r12.f85921d = r0
        L186:
            return
    }

    public static final void f(java.util.List<p507z1.C7015c> r15, int r16, int r17, java.util.Map<java.lang.String, p024b0.L0> r18, p506z0.InterfaceC6988n r19, int r20) {
            r2 = r16
            r4 = r18
            r0 = 562843536(0x218c4f90, float:9.507829E-19)
            r1 = r19
            z0.q r12 = r1.i(r0)
            boolean r0 = r12.C(r15)
            if (r0 == 0) goto L15
            r0 = 4
            goto L16
        L15:
            r0 = 2
        L16:
            r0 = r20 | r0
            boolean r1 = r12.e(r2)
            if (r1 == 0) goto L21
            r1 = 32
            goto L23
        L21:
            r1 = 16
        L23:
            r0 = r0 | r1
            r10 = r17
            boolean r1 = r12.e(r10)
            if (r1 == 0) goto L2f
            r1 = 256(0x100, float:3.59E-43)
            goto L31
        L2f:
            r1 = 128(0x80, float:1.8E-43)
        L31:
            r0 = r0 | r1
            boolean r1 = r12.C(r4)
            if (r1 == 0) goto L3b
            r1 = 2048(0x800, float:2.87E-42)
            goto L3d
        L3b:
            r1 = 1024(0x400, float:1.435E-42)
        L3d:
            r0 = r0 | r1
            r1 = r0 & 1171(0x493, float:1.641E-42)
            r3 = 1170(0x492, float:1.64E-42)
            if (r1 != r3) goto L4f
            boolean r1 = r12.j()
            if (r1 != 0) goto L4b
            goto L4f
        L4b:
            r12.I()
            goto L78
        L4f:
            O0.i$a r1 = O0.i.a.f14365a
            r3 = 1065353216(0x3f800000, float:1.0)
            O0.i r5 = S.C2062f1.e(r1, r3)
            S.e$l r7 = S.C2057e.f18733c
            Ub.p$b r1 = new Ub.p$b
            r1.<init>(r15, r2, r4)
            r3 = 706021493(0x2a150875, float:1.3236793E-13)
            r6 = 1
            H0.h r11 = H0.i.c(r3, r6, r1, r12)
            int r0 = r0 << 9
            r1 = 458752(0x70000, float:6.42848E-40)
            r0 = r0 & r1
            r1 = 1573254(0x180186, float:2.204598E-39)
            r13 = r0 | r1
            r8 = 0
            r9 = 0
            r6 = 0
            r14 = 26
            S.S.b(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
        L78:
            z0.S0 r6 = r12.a0()
            if (r6 == 0) goto L8a
            Ub.g r0 = new Ub.g
            r1 = r15
            r3 = r17
            r5 = r20
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f85921d = r0
        L8a:
            return
    }
}
