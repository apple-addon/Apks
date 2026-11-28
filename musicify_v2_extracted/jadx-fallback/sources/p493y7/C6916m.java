package p493y7;

/* JADX INFO: renamed from: y7.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6916m {

    /* JADX INFO: renamed from: y7.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p493y7.v f85009a;

        public a(p493y7.v r1) {
                r0 = this;
                r0.<init>()
                r0.f85009a = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
                r8 = this;
                r5 = r9
                z0.n r5 = (p506z0.InterfaceC6988n) r5
                java.lang.Number r10 = (java.lang.Number) r10
                int r9 = r10.intValue()
                r9 = r9 & 3
                r10 = 2
                if (r9 != r10) goto L19
                boolean r9 = r5.j()
                if (r9 != 0) goto L15
                goto L19
            L15:
                r5.I()
                goto L2d
            L19:
                y7.v r8 = r8.f85009a
                r9 = 0
                int r10 = r8.f85072b
                Z0.c r0 = p411u1.c.a(r10, r5, r9)
                long r3 = r8.f85073c
                r6 = 8
                java.lang.String r1 = r8.f85074d
                r2 = 0
                r7 = 4
                p446w0.R1.b(r0, r1, r2, r3, r5, r6, r7)
            L2d:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    public static final void a(O0.i r31, D7.h r32, D7.u r33, Sb.A5 r34, Wb.s r35, Sb.C2332z5 r36, Sb.B5 r37, int r38, boolean r39, D7.q r40, D7.r r41, p308oi.l r42, p308oi.p r43, p308oi.p r44, p506z0.InterfaceC6988n r45, int r46) {
            r2 = r32
            r3 = r33
            r4 = r34
            r11 = r35
            r6 = r36
            r7 = r37
            r12 = r39
            r13 = r40
            r14 = r41
            r10 = r42
            r0 = r43
            r1 = r44
            r5 = r46
            r9 = 6
            r22 = 1
            java.lang.String r8 = "item"
            kotlin.jvm.internal.l.g(r2, r8)
            java.lang.String r8 = "state"
            kotlin.jvm.internal.l.g(r3, r8)
            java.lang.String r8 = "divider"
            kotlin.jvm.internal.l.g(r4, r8)
            java.lang.String r8 = "swipeCoordinator"
            kotlin.jvm.internal.l.g(r11, r8)
            java.lang.String r8 = "colors"
            kotlin.jvm.internal.l.g(r6, r8)
            java.lang.String r8 = "layoutSpec"
            kotlin.jvm.internal.l.g(r7, r8)
            java.lang.String r8 = "onEvent"
            kotlin.jvm.internal.l.g(r10, r8)
            java.lang.String r8 = "onLibraryAction"
            kotlin.jvm.internal.l.g(r0, r8)
            java.lang.String r8 = "onQueueAction"
            kotlin.jvm.internal.l.g(r1, r8)
            r8 = -826364087(0xffffffffcebeaf49, float:-1.5995793E9)
            r15 = r45
            z0.q r8 = r15.i(r8)
            r15 = r5 & 6
            r17 = 4
            if (r15 != 0) goto L69
            r15 = r31
            boolean r18 = r8.O(r15)
            if (r18 == 0) goto L64
            r18 = r17
            goto L66
        L64:
            r18 = 2
        L66:
            r18 = r5 | r18
            goto L6d
        L69:
            r15 = r31
            r18 = r5
        L6d:
            r19 = r5 & 48
            r20 = 16
            r23 = 32
            if (r19 != 0) goto L82
            boolean r19 = r8.O(r2)
            if (r19 == 0) goto L7e
            r19 = r23
            goto L80
        L7e:
            r19 = r20
        L80:
            r18 = r18 | r19
        L82:
            r9 = r5 & 384(0x180, float:5.38E-43)
            r19 = 128(0x80, float:1.8E-43)
            r25 = 256(0x100, float:3.59E-43)
            if (r9 != 0) goto L97
            boolean r9 = r8.O(r3)
            if (r9 == 0) goto L93
            r9 = r25
            goto L95
        L93:
            r9 = r19
        L95:
            r18 = r18 | r9
        L97:
            r9 = r5 & 3072(0xc00, float:4.305E-42)
            r26 = 1024(0x400, float:1.435E-42)
            r27 = 2048(0x800, float:2.87E-42)
            if (r9 != 0) goto Lac
            boolean r9 = r8.O(r4)
            if (r9 == 0) goto La8
            r9 = r27
            goto Laa
        La8:
            r9 = r26
        Laa:
            r18 = r18 | r9
        Lac:
            r9 = r5 & 24576(0x6000, float:3.4438E-41)
            if (r9 != 0) goto Lbd
            boolean r9 = r8.O(r11)
            if (r9 == 0) goto Lb9
            r9 = 16384(0x4000, float:2.2959E-41)
            goto Lbb
        Lb9:
            r9 = 8192(0x2000, float:1.148E-41)
        Lbb:
            r18 = r18 | r9
        Lbd:
            r9 = 196608(0x30000, float:2.75506E-40)
            r9 = r9 & r5
            if (r9 != 0) goto Lcf
            boolean r9 = r8.O(r6)
            if (r9 == 0) goto Lcb
            r9 = 131072(0x20000, float:1.83671E-40)
            goto Lcd
        Lcb:
            r9 = 65536(0x10000, float:9.1835E-41)
        Lcd:
            r18 = r18 | r9
        Lcf:
            r9 = 1572864(0x180000, float:2.204052E-39)
            r9 = r9 & r5
            if (r9 != 0) goto Le1
            boolean r9 = r8.O(r7)
            if (r9 == 0) goto Ldd
            r9 = 1048576(0x100000, float:1.469368E-39)
            goto Ldf
        Ldd:
            r9 = 524288(0x80000, float:7.34684E-40)
        Ldf:
            r18 = r18 | r9
        Le1:
            r28 = 12582912(0xc00000, float:1.7632415E-38)
            r9 = r5 & r28
            if (r9 != 0) goto Lf7
            r9 = r38
            boolean r29 = r8.e(r9)
            if (r29 == 0) goto Lf2
            r29 = 8388608(0x800000, float:1.1754944E-38)
            goto Lf4
        Lf2:
            r29 = 4194304(0x400000, float:5.877472E-39)
        Lf4:
            r18 = r18 | r29
            goto Lf9
        Lf7:
            r9 = r38
        Lf9:
            r29 = 100663296(0x6000000, float:2.4074124E-35)
            r29 = r5 & r29
            if (r29 != 0) goto L10c
            boolean r29 = r8.c(r12)
            if (r29 == 0) goto L108
            r29 = 67108864(0x4000000, float:1.5046328E-36)
            goto L10a
        L108:
            r29 = 33554432(0x2000000, float:9.403955E-38)
        L10a:
            r18 = r18 | r29
        L10c:
            r29 = 805306368(0x30000000, float:4.656613E-10)
            r29 = r5 & r29
            if (r29 != 0) goto L11f
            boolean r29 = r8.O(r13)
            if (r29 == 0) goto L11b
            r29 = 536870912(0x20000000, float:1.0842022E-19)
            goto L11d
        L11b:
            r29 = 268435456(0x10000000, float:2.524355E-29)
        L11d:
            r18 = r18 | r29
        L11f:
            r29 = r18
            boolean r18 = r8.O(r14)
            if (r18 == 0) goto L128
            goto L12a
        L128:
            r17 = 2
        L12a:
            boolean r18 = r8.C(r10)
            if (r18 == 0) goto L132
            r20 = r23
        L132:
            r17 = r17 | r20
            boolean r18 = r8.C(r0)
            if (r18 == 0) goto L13c
            r19 = r25
        L13c:
            r17 = r17 | r19
            boolean r18 = r8.C(r1)
            if (r18 == 0) goto L146
            r26 = r27
        L146:
            r0 = r17 | r26
            r17 = 306783379(0x12492493, float:6.34695E-28)
            r1 = r29 & r17
            r4 = 306783378(0x12492492, float:6.3469493E-28)
            if (r1 != r4) goto L166
            r1 = r0 & 1171(0x493, float:1.641E-42)
            r4 = 1170(0x492, float:1.64E-42)
            if (r1 != r4) goto L166
            boolean r1 = r8.j()
            if (r1 != 0) goto L15f
            goto L166
        L15f:
            r8.I()
        L162:
            r19 = r8
            goto L429
        L166:
            D7.n r1 = r2.f2693c
            java.lang.String r4 = r1.f2711a
            r5 = -1378435243(0xffffffffadd6bf55, float:-2.4413952E-11)
            r8.P(r5)
            boolean r4 = r8.O(r4)
            java.lang.Object r5 = r8.A()
            r45 = r4
            z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
            if (r45 != 0) goto L183
            if (r5 != r4) goto L181
            goto L183
        L181:
            r6 = 6
            goto L190
        L183:
            Ck.z0 r5 = new Ck.z0
            r6 = 6
            r5.<init>(r14, r6, r1)
            z0.M r5 = C4.f.f(r5)
            r8.t(r5)
        L190:
            z0.D1 r5 = (p506z0.D1) r5
            r6 = -1378430576(0xffffffffadd6d190, float:-2.4422048E-11)
            r45 = r5
            r5 = 0
            java.lang.Object r6 = J3.C.d(r6, r8, r5)
            if (r6 != r4) goto L1ac
            I.q0 r6 = new I.q0
            r5 = 15
            r6.<init>(r14, r5)
            z0.M r6 = C4.f.f(r6)
            r8.t(r6)
        L1ac:
            z0.D1 r6 = (p506z0.D1) r6
            r5 = 0
            r8.Y(r5)
            java.lang.Object r5 = r6.getValue()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L1ce
            y7.F$a r5 = new y7.F$a
            java.lang.Object r6 = r45.getValue()
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            r5.<init>(r6)
            goto L1d0
        L1ce:
            y7.F$c r5 = y7.F.c.f84906a
        L1d0:
            r6 = -1378422160(0xffffffffadd6f270, float:-2.4436647E-11)
            r8.P(r6)
            D7.s r6 = r2.f2691a
            boolean r6 = r8.O(r6)
            r45 = r6
            java.lang.Object r6 = r8.A()
            if (r45 != 0) goto L1e6
            if (r6 != r4) goto L1f3
        L1e6:
            androidx.work.impl.utils.b r6 = new androidx.work.impl.utils.b
            r7 = 5
            r6.<init>(r13, r7, r2)
            z0.M r6 = C4.f.f(r6)
            r8.t(r6)
        L1f3:
            z0.D1 r6 = (p506z0.D1) r6
            r7 = 0
            r8.Y(r7)
            boolean r7 = r1.f2718h
            if (r7 == 0) goto L204
            if (r12 != 0) goto L204
            r7 = r22
        L201:
            r17 = r1
            goto L206
        L204:
            r7 = 0
            goto L201
        L206:
            boolean r1 = r2.f2692b
            if (r1 == 0) goto L20d
            Sb.J5 r1 = Sb.J5.Highlighted
            goto L227
        L20d:
            boolean r1 = r5 instanceof y7.F.a
            if (r1 == 0) goto L21b
            r1 = r5
            y7.F$a r1 = (y7.F.a) r1
            boolean r1 = r1.f84904a
            if (r1 == 0) goto L21b
            Sb.J5 r1 = Sb.J5.Selected
            goto L227
        L21b:
            boolean r1 = r5 instanceof y7.F.b
            if (r1 == 0) goto L225
            r1 = r5
            y7.F$b r1 = (y7.F.b) r1
            r1.getClass()
        L225:
            Sb.J5 r1 = Sb.J5.Regular
        L227:
            y7.Q r2 = new y7.Q
            java.lang.Object r6 = r6.getValue()
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            r2.<init>(r5, r6, r1)
            boolean r1 = r3 instanceof D7.u.a
            if (r1 != 0) goto L243
            y7.P r5 = new y7.P
            r6 = 0
            r5.<init>(r7, r6, r6)
            r23 = r1
            goto L272
        L243:
            r6 = r3
            D7.u$a r6 = (D7.u.a) r6
            r23 = r1
            boolean r1 = r6.f2750e
            if (r1 == 0) goto L255
            boolean r6 = r6.f2751f
            if (r6 != 0) goto L255
            if (r7 == 0) goto L253
            goto L255
        L253:
            r6 = 0
            goto L257
        L255:
            r6 = r22
        L257:
            y7.P r7 = new y7.P
            boolean r5 = r5 instanceof y7.F.c
            if (r5 == 0) goto L264
            if (r6 != 0) goto L264
            r18 = r1
            r1 = r22
            goto L267
        L264:
            r18 = r1
            r1 = 0
        L267:
            if (r5 == 0) goto L26c
            r5 = r22
            goto L26e
        L26c:
            r5 = r18
        L26e:
            r7.<init>(r6, r1, r5)
            r5 = r7
        L272:
            r1 = -1378395232(0xffffffffadd75ba0, float:-2.448336E-11)
            r8.P(r1)
            bi.x r1 = p042bi.x.f36258a
            boolean r6 = r5.f84939b
            if (r6 == 0) goto L2d1
            int r7 = r0 >> 3
            r7 = r7 & 896(0x380, float:1.256E-42)
            r45 = r1
            r1 = -119303898(0xfffffffff8e39126, float:-3.6924855E34)
            r8.P(r1)
            z0.t0 r1 = r13.f2739b
            java.lang.Object r1 = r1.getValue()
            D7.f r1 = (D7.f) r1
            r25 = r2
            java.lang.String r2 = "queue"
            kotlin.jvm.internal.l.g(r1, r2)
            ci.b r2 = Bd.c.i()
            r26 = r5
            boolean r5 = r1.f2688b
            if (r5 == 0) goto L2a8
            D7.g$a r5 = D7.g.a.f2689a
            r2.add(r5)
        L2a8:
            boolean r1 = r1.f2687a
            if (r1 == 0) goto L2b1
            D7.g$b r1 = D7.g.b.f2690a
            r2.add(r1)
        L2b1:
            ci.b r1 = Bd.c.d(r2)
            r15 = r17
            y7.l r17 = p493y7.C6915l.f85008a
            int r2 = r7 << 3
            r2 = r2 & 7168(0x1c00, float:1.0045E-41)
            r18 = r44
            r16 = r1
            r20 = r2
            r19 = r8
            r1 = 2
            java.util.List r2 = b(r15, r16, r17, r18, r19, r20)
            r5 = 0
            r8.Y(r5)
            r27 = r2
            goto L2dd
        L2d1:
            r45 = r1
            r25 = r2
            r26 = r5
            r15 = r17
            r1 = 2
            r5 = 0
            r27 = r45
        L2dd:
            r8.Y(r5)
            r2 = -1378389402(0xffffffffadd77266, float:-2.4493473E-11)
            r8.P(r2)
            if (r6 == 0) goto L3e2
            int r2 = r29 >> 3
            r2 = r2 & 112(0x70, float:1.57E-43)
            r0 = r0 & 896(0x380, float:1.256E-42)
            r0 = r0 | r2
            r2 = 1105100606(0x41de7f3e, float:27.81213)
            r8.P(r2)
            if (r23 == 0) goto L309
            r2 = r3
            D7.u$a r2 = (D7.u.a) r2
            java.lang.Float r5 = r2.f2747b
            if (r5 == 0) goto L306
            D7.o$b r2 = D7.o.f2721a
            r2.getClass()
            D7.o$a r2 = D7.o.b.f2726d
            goto L313
        L306:
            D7.o r2 = r2.f2746a
            goto L313
        L309:
            D7.u$b r2 = D7.u.b.f2752a
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L3dc
            D7.o$c r2 = D7.o.c.f2730b
        L313:
            java.lang.String r5 = "membership"
            kotlin.jvm.internal.l.g(r2, r5)
            D7.o$c r5 = D7.o.c.f2730b
            boolean r5 = r2.equals(r5)
            if (r5 == 0) goto L329
            D7.d$a r1 = D7.d.a.f2681a
            java.util.List r1 = Bd.c.l(r1)
        L326:
            r16 = r1
            goto L383
        L329:
            boolean r5 = r2 instanceof D7.o.a
            if (r5 == 0) goto L3d6
            r5 = r2
            D7.o$a r5 = (D7.o.a) r5
            D7.i$c r6 = D7.i.c.f2699a
            D7.i r5 = r5.f2722b
            boolean r6 = kotlin.jvm.internal.l.c(r5, r6)
            if (r6 == 0) goto L34b
            D7.d[] r1 = new D7.d[r1]
            D7.d$d r5 = D7.d.C0028d.f2684a
            r21 = 0
            r1[r21] = r5
            D7.d$b r5 = D7.d.b.f2682a
            r1[r22] = r5
            java.util.List r1 = p042bi.o.t(r1)
            goto L326
        L34b:
            D7.i$a r1 = D7.i.a.f2697a
            boolean r1 = kotlin.jvm.internal.l.c(r5, r1)
            if (r1 == 0) goto L35a
            D7.d$d r1 = D7.d.C0028d.f2684a
            java.util.List r1 = Bd.c.l(r1)
            goto L326
        L35a:
            D7.i$f r1 = D7.i.f.f2702a
            boolean r1 = kotlin.jvm.internal.l.c(r5, r1)
            if (r1 != 0) goto L381
            D7.i$b r1 = D7.i.b.f2698a
            boolean r1 = kotlin.jvm.internal.l.c(r5, r1)
            if (r1 != 0) goto L381
            D7.i$e r1 = D7.i.e.f2701a
            boolean r1 = kotlin.jvm.internal.l.c(r5, r1)
            if (r1 != 0) goto L381
            D7.i$d r1 = D7.i.d.f2700a
            boolean r1 = kotlin.jvm.internal.l.c(r5, r1)
            if (r1 == 0) goto L37b
            goto L381
        L37b:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L381:
            r16 = r45
        L383:
            r1 = -691468988(0xffffffffd6c90544, float:-1.1051223E14)
            r8.P(r1)
            boolean r1 = r16.isEmpty()
            if (r1 == 0) goto L3b7
            r1 = -691467754(0xffffffffd6c90a16, float:-1.1052258E14)
            r8.P(r1)
            boolean r1 = r8.O(r2)
            java.lang.Object r5 = r8.A()
            if (r1 != 0) goto L3a1
            if (r5 != r4) goto L3ab
        L3a1:
            N5.T r5 = new N5.T
            r1 = 12
            r5.<init>(r2, r1)
            r8.t(r5)
        L3ab:
            oi.a r5 = (p308oi.a) r5
            r6 = 0
            r8.Y(r6)
            java.lang.String r1 = "message"
            kotlin.jvm.internal.l.g(r5, r1)
            goto L3b8
        L3b7:
            r6 = 0
        L3b8:
            r8.Y(r6)
            y7.k r17 = p493y7.C6914k.f85007a
            int r0 = r0 << 3
            r0 = r0 & 7168(0x1c00, float:1.0045E-41)
            r18 = r43
            r20 = r0
            r19 = r8
            java.util.List r1 = b(r15, r16, r17, r18, r19, r20)
            r17 = r15
            r15 = r19
            r15.Y(r6)
            r16 = r1
        L3d4:
            r5 = 0
            goto L3e8
        L3d6:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L3dc:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L3e2:
            r17 = r15
            r15 = r8
            r16 = r45
            goto L3d4
        L3e8:
            r15.Y(r5)
            y7.j r0 = new y7.j
            r2 = r31
            r6 = r32
            r9 = r34
            r7 = r36
            r8 = r37
            r1 = r17
            r11 = r22
            r4 = r25
            r5 = r26
            r24 = 6
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r1 = -1711819755(0xffffffff99f7b415, float:-2.5611936E-23)
            H0.h r7 = H0.i.c(r1, r11, r0, r15)
            int r0 = r29 >> 18
            r0 = r0 & 112(0x70, float:1.57E-43)
            r0 = r0 | r28
            int r1 = r29 >> 6
            r1 = r1 & 896(0x380, float:1.256E-42)
            r9 = r0 | r1
            boolean r5 = r5.f84939b
            r6 = 0
            r0 = 0
            r2 = r35
            r1 = r38
            r8 = r15
            r4 = r16
            r3 = r27
            Wb.r.b(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            goto L162
        L429:
            z0.S0 r0 = r19.a0()
            if (r0 == 0) goto L456
            r1 = r0
            y7.i r0 = new y7.i
            r2 = r32
            r3 = r33
            r4 = r34
            r5 = r35
            r6 = r36
            r7 = r37
            r8 = r38
            r15 = r46
            r30 = r1
            r9 = r12
            r10 = r13
            r11 = r14
            r1 = r31
            r12 = r42
            r13 = r43
            r14 = r44
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r1 = r30
            r1.f85921d = r0
        L456:
            return
    }

    public static final <K> java.util.List<Wb.C2667a> b(D7.n r9, java.util.List<? extends K> r10, p308oi.q<? super K, ? super p506z0.InterfaceC6988n, ? super java.lang.Integer, p493y7.v> r11, p308oi.p<? super D7.n, ? super K, kotlin.Unit> r12, p506z0.InterfaceC6988n r13, int r14) {
            r0 = 1878900587(0x6ffdbf6b, float:1.57062235E29)
            r13.P(r0)
            boolean r0 = r10.isEmpty()
            if (r0 == 0) goto L12
            bi.x r9 = p042bi.x.f36258a
            r13.J()
            return r9
        L12:
            r0 = -1194314207(0xffffffffb8d03621, float:-9.928295E-5)
            r13.P(r0)
            r0 = r10
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r3 = p042bi.p.A(r0, r2)
            r1.<init>(r3)
            java.util.Iterator r3 = r0.iterator()
        L2a:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L46
            java.lang.Object r4 = r3.next()
            int r5 = r14 >> 3
            r5 = r5 & 112(0x70, float:1.57E-43)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Object r4 = r11.invoke(r4, r13, r5)
            y7.v r4 = (p493y7.v) r4
            r1.add(r4)
            goto L2a
        L46:
            r13.J()
            z0.t0 r11 = C4.f.j(r12, r13)
            r12 = -1194310495(0xffffffffb8d044a1, float:-9.930996E-5)
            r13.P(r12)
            r12 = r14 & 14
            r12 = r12 ^ 6
            r3 = 1
            r4 = 0
            r5 = 4
            if (r12 <= r5) goto L62
            boolean r12 = r13.O(r9)
            if (r12 != 0) goto L66
        L62:
            r12 = r14 & 6
            if (r12 != r5) goto L68
        L66:
            r12 = r3
            goto L69
        L68:
            r12 = r4
        L69:
            boolean r10 = r13.O(r10)
            r10 = r10 | r12
            boolean r12 = r13.O(r1)
            r10 = r10 | r12
            java.lang.Object r12 = r13.A()
            if (r10 != 0) goto L7d
            z0.n$a$a r10 = p506z0.InterfaceC6988n.a.f86081a
            if (r12 != r10) goto Lc5
        L7d:
            java.util.ArrayList r12 = new java.util.ArrayList
            int r10 = p042bi.p.A(r0, r2)
            r12.<init>(r10)
            java.util.Iterator r10 = r0.iterator()
        L8a:
            boolean r14 = r10.hasNext()
            if (r14 == 0) goto Lc2
            java.lang.Object r14 = r10.next()
            int r0 = r4 + 1
            if (r4 < 0) goto Lbd
            java.lang.Object r2 = r1.get(r4)
            y7.v r2 = (p493y7.v) r2
            Wb.a r4 = new Wb.a
            long r5 = r2.f85071a
            y7.m$a r7 = new y7.m$a
            r7.<init>(r2)
            H0.h r2 = new H0.h
            r8 = -483055670(0xffffffffe33527ca, float:-3.3417278E21)
            r2.<init>(r8, r7, r3)
            com.apple.android.music.player.j r7 = new com.apple.android.music.player.j
            r8 = 1
            r7.<init>(r9, r14, r11, r8)
            r4.<init>(r5, r2, r7)
            r12.add(r4)
            r4 = r0
            goto L8a
        Lbd:
            p042bi.o.z()
            r9 = 0
            throw r9
        Lc2:
            r13.t(r12)
        Lc5:
            java.util.List r12 = (java.util.List) r12
            r13.J()
            r13.J()
            return r12
    }
}
