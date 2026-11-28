package p378s7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class G {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f75342a = null;

        static {
                Ub.a[] r0 = Ub.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                Ub.a r1 = Ub.a.SHIMMER     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                Ub.a r1 = Ub.a.REVEAL     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                Ub.a r1 = Ub.a.STATIC     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                s7.G.a.f75342a = r0
                return
        }
    }

    public static final void a(O0.i r23, java.lang.String r24, int r25, int r26, Ub.a r27, boolean r28, java.util.Map r29, p308oi.a r30, p506z0.InterfaceC6988n r31, int r32, int r33) {
            r2 = r24
            r5 = r27
            r9 = r32
            r10 = r33
            r1 = 256(0x100, float:3.59E-43)
            r3 = 32
            java.lang.String r4 = "rationale"
            kotlin.jvm.internal.l.g(r2, r4)
            java.lang.String r4 = "animationType"
            kotlin.jvm.internal.l.g(r5, r4)
            r4 = -130326330(0xfffffffff83b60c6, float:-1.5201911E34)
            r6 = r31
            z0.q r4 = r6.i(r4)
            r6 = 1
            r7 = r10 & 1
            if (r7 == 0) goto L2a
            r11 = r9 | 6
            r12 = r11
            r11 = r23
            goto L3e
        L2a:
            r11 = r9 & 6
            if (r11 != 0) goto L3b
            r11 = r23
            boolean r12 = r4.O(r11)
            if (r12 == 0) goto L38
            r12 = 4
            goto L39
        L38:
            r12 = 2
        L39:
            r12 = r12 | r9
            goto L3e
        L3b:
            r11 = r23
            r12 = r9
        L3e:
            r13 = r9 & 48
            if (r13 != 0) goto L4d
            boolean r13 = r4.O(r2)
            if (r13 == 0) goto L4a
            r13 = r3
            goto L4c
        L4a:
            r13 = 16
        L4c:
            r12 = r12 | r13
        L4d:
            r13 = r9 & 384(0x180, float:5.38E-43)
            if (r13 != 0) goto L5f
            r13 = r25
            boolean r14 = r4.e(r13)
            if (r14 == 0) goto L5b
            r14 = r1
            goto L5d
        L5b:
            r14 = 128(0x80, float:1.8E-43)
        L5d:
            r12 = r12 | r14
            goto L61
        L5f:
            r13 = r25
        L61:
            r14 = r9 & 3072(0xc00, float:4.305E-42)
            if (r14 != 0) goto L74
            r14 = r26
            boolean r15 = r4.e(r14)
            if (r15 == 0) goto L70
            r15 = 2048(0x800, float:2.87E-42)
            goto L72
        L70:
            r15 = 1024(0x400, float:1.435E-42)
        L72:
            r12 = r12 | r15
            goto L76
        L74:
            r14 = r26
        L76:
            r15 = r9 & 24576(0x6000, float:3.4438E-41)
            if (r15 != 0) goto L86
            boolean r15 = r4.O(r5)
            if (r15 == 0) goto L83
            r15 = 16384(0x4000, float:2.2959E-41)
            goto L85
        L83:
            r15 = 8192(0x2000, float:1.148E-41)
        L85:
            r12 = r12 | r15
        L86:
            r15 = r10 & 32
            r16 = 196608(0x30000, float:2.75506E-40)
            if (r15 == 0) goto L91
            r12 = r12 | r16
            r0 = r28
            goto La4
        L91:
            r16 = r9 & r16
            r0 = r28
            if (r16 != 0) goto La4
            boolean r17 = r4.c(r0)
            if (r17 == 0) goto La0
            r17 = 131072(0x20000, float:1.83671E-40)
            goto La2
        La0:
            r17 = 65536(0x10000, float:9.1835E-41)
        La2:
            r12 = r12 | r17
        La4:
            r17 = r10 & 64
            r18 = 1572864(0x180000, float:2.204052E-39)
            if (r17 == 0) goto Laf
            r12 = r12 | r18
            r8 = r29
            goto Lc2
        Laf:
            r18 = r9 & r18
            r8 = r29
            if (r18 != 0) goto Lc2
            boolean r18 = r4.C(r8)
            if (r18 == 0) goto Lbe
            r18 = 1048576(0x100000, float:1.469368E-39)
            goto Lc0
        Lbe:
            r18 = 524288(0x80000, float:7.34684E-40)
        Lc0:
            r12 = r12 | r18
        Lc2:
            r18 = 12582912(0xc00000, float:1.7632415E-38)
            r18 = r12 | r18
            r1 = r1 & r10
            if (r1 == 0) goto Ld2
            r18 = 113246208(0x6c00000, float:7.2222373E-35)
            r18 = r12 | r18
        Lcd:
            r12 = r30
        Lcf:
            r6 = r18
            goto Le7
        Ld2:
            r12 = 100663296(0x6000000, float:2.4074124E-35)
            r12 = r12 & r9
            if (r12 != 0) goto Lcd
            r12 = r30
            boolean r19 = r4.C(r12)
            if (r19 == 0) goto Le2
            r19 = 67108864(0x4000000, float:1.5046328E-36)
            goto Le4
        Le2:
            r19 = 33554432(0x2000000, float:9.403955E-38)
        Le4:
            r18 = r18 | r19
            goto Lcf
        Le7:
            r18 = 38347923(0x2492493, float:1.4777644E-37)
            r3 = r6 & r18
            r0 = 38347922(0x2492492, float:1.4777643E-37)
            if (r3 != r0) goto L103
            boolean r0 = r4.j()
            if (r0 != 0) goto Lf8
            goto L103
        Lf8:
            r4.I()
            r6 = r28
            r0 = r4
            r7 = r8
            r8 = r12
        L100:
            r1 = r11
            goto L277
        L103:
            if (r7 == 0) goto L108
            O0.i$a r0 = O0.i.a.f14365a
            r11 = r0
        L108:
            if (r15 == 0) goto L10c
            r0 = 1
            goto L10e
        L10c:
            r0 = r28
        L10e:
            if (r17 == 0) goto L115
            bi.y r3 = p042bi.y.f36259a
            r17 = r3
            goto L117
        L115:
            r17 = r8
        L117:
            if (r1 == 0) goto L11b
            r1 = 0
            goto L11c
        L11b:
            r1 = r12
        L11c:
            r3 = 1898888964(0x712ebf04, float:8.6530105E29)
            r4.P(r3)
            r3 = r6 & 112(0x70, float:1.57E-43)
            r8 = 32
            if (r3 != r8) goto L12a
            r8 = 1
            goto L12b
        L12a:
            r8 = 0
        L12b:
            java.lang.Object r12 = r4.A()
            z0.n$a$a r15 = p506z0.InterfaceC6988n.a.f86081a
            java.lang.String r7 = " "
            if (r8 != 0) goto L13b
            if (r12 != r15) goto L138
            goto L13b
        L138:
            r28 = r0
            goto L17c
        L13b:
            z1.c$b r8 = new z1.c$b
            r8.<init>()
            int r12 = r2.length()
            if (r12 <= 0) goto L173
            java.util.Set r12 = r17.entrySet()
            java.util.Iterator r12 = r12.iterator()
        L14e:
            boolean r18 = r12.hasNext()
            if (r18 == 0) goto L16d
            java.lang.Object r18 = r12.next()
            java.util.Map$Entry r18 = (java.util.Map.Entry) r18
            java.lang.Object r18 = r18.getKey()
            r28 = r0
            r0 = r18
            java.lang.String r0 = (java.lang.String) r0
            p024b0.M0.a(r8, r0)
            r8.c(r7)
            r0 = r28
            goto L14e
        L16d:
            r28 = r0
            r8.c(r2)
            goto L175
        L173:
            r28 = r0
        L175:
            z1.c r12 = r8.i()
            r4.t(r12)
        L17c:
            z1.c r12 = (p507z1.C7015c) r12
            r0 = 0
            r4.Y(r0)
            r0 = 1898901899(0x712ef18b, float:8.662784E29)
            r4.P(r0)
            r8 = 32
            if (r3 != r8) goto L18e
            r0 = 1
            goto L18f
        L18e:
            r0 = 0
        L18f:
            java.lang.Object r3 = r4.A()
            if (r0 != 0) goto L197
            if (r3 != r15) goto L1cd
        L197:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            int r3 = r2.length()
            if (r3 <= 0) goto L1c3
            java.util.Set r3 = r17.entrySet()
            java.util.Iterator r3 = r3.iterator()
        L1aa:
            boolean r8 = r3.hasNext()
            if (r8 == 0) goto L1c3
            java.lang.Object r8 = r3.next()
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8
            java.lang.Object r8 = r8.getKey()
            java.lang.String r8 = (java.lang.String) r8
            r0.append(r8)
            r0.append(r7)
            goto L1aa
        L1c3:
            r0.append(r2)
            java.lang.String r3 = r0.toString()
            r4.t(r3)
        L1cd:
            java.lang.String r3 = (java.lang.String) r3
            r0 = 0
            r4.Y(r0)
            kotlin.jvm.internal.l.d(r3)
            int[] r0 = s7.G.a.f75342a
            int r7 = r5.ordinal()
            r0 = r0[r7]
            r7 = 1
            if (r0 == r7) goto L249
            r7 = 2
            if (r0 == r7) goto L227
            r7 = 3
            if (r0 != r7) goto L21d
            r0 = -1262278886(0xffffffffb4c3271a, float:-3.635003E-7)
            r4.P(r0)
            r0 = r6 & 910(0x38e, float:1.275E-42)
            r3 = 458752(0x70000, float:6.42848E-40)
            int r8 = r6 << 6
            r3 = r3 & r8
            r0 = r0 | r3
            r3 = 29360128(0x1c00000, float:7.052966E-38)
            int r6 = r6 << r7
            r3 = r3 & r6
            r21 = r0 | r3
            r15 = 0
            r18 = 0
            r14 = 0
            r22 = 88
            r20 = r4
            r19 = r17
            r17 = r26
            Ub.p.e(r11, r12, r13, r14, r15, r17, r18, r19, r20, r21, r22)
            r17 = r19
            r0 = r20
            if (r1 == 0) goto L216
            r1.invoke()
            kotlin.Unit r3 = kotlin.Unit.f62964a
        L216:
            r4 = 0
            r0.Y(r4)
            r15 = r28
            goto L271
        L21d:
            r0 = r4
            r4 = 0
            r1 = 1898916175(0x712f294f, float:8.6735705E29)
            ai.n r0 = J3.A.a(r1, r0, r4)
            throw r0
        L227:
            r0 = r4
            r4 = 0
            r7 = -1262751140(0xffffffffb4bbf25c, float:-3.5007804E-7)
            r0.P(r7)
            r7 = 268377998(0xfff1f8e, float:2.5157096E-29)
            r20 = r6 & r7
            r15 = 0
            r13 = r25
            r14 = r26
            r16 = r28
            r19 = r0
            r18 = r1
            r12 = r3
            Ub.p.b(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            r15 = r16
            r0.Y(r4)
            goto L271
        L249:
            r15 = r28
            r0 = r4
            r3 = -1263108136(0xffffffffb4b67fd8, float:-3.399316E-7)
            r0.P(r3)
            r3 = r6 & 8078(0x1f8e, float:1.132E-41)
            r16 = 3
            int r4 = r6 >> 3
            r7 = 57344(0xe000, float:8.0356E-41)
            r4 = r4 & r7
            r3 = r3 | r4
            r4 = 3670016(0x380000, float:5.142788E-39)
            r4 = r4 & r6
            r19 = r3 | r4
            r16 = 0
            r13 = r25
            r14 = r26
            r18 = r0
            Ub.p.c(r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r4 = 0
            r0.Y(r4)
        L271:
            r8 = r1
            r6 = r15
            r7 = r17
            goto L100
        L277:
            z0.S0 r11 = r0.a0()
            if (r11 == 0) goto L288
            s7.F r0 = new s7.F
            r3 = r25
            r4 = r26
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r11.f85921d = r0
        L288:
            return
    }

    public static final p024b0.L0 b(p506z0.InterfaceC6988n r11) {
            r0 = -1950161901(0xffffffff8bc2e413, float:-7.506925E-32)
            r11.P(r0)
            z0.E1 r0 = Rb.n.f17010e
            java.lang.Object r0 = r11.y(r0)
            bc.g r0 = (p036bc.g) r0
            g8.a r0 = r0.l
            z1.X r0 = r0.d(r11)
            O0.i$a r1 = O0.i.a.f14365a
            float r2 = p378s7.I.f75345a
            O0.i r1 = S.C2062f1.f(r1, r2)
            r2 = 0
            r3 = 1065353216(0x3f800000, float:1.0)
            O0.i r1 = S.J0.a(r1, r3, r2)
            java.lang.String r2 = "modifier"
            kotlin.jvm.internal.l.g(r1, r2)
            r2 = -1637745653(0xffffffff9e61fc0b, float:-1.1963522E-20)
            r11.P(r2)
            long r2 = V0.C2558y.f23307e
            b0.L0 r4 = new b0.L0
            z1.A r5 = new z1.A
            z1.L r0 = r0.f86331a
            long r7 = r0.f86282b
            r6 = 4
            r9 = r7
            r5.<init>(r6, r7, r9)
            s7.H r0 = new s7.H
            r0.<init>(r2, r1)
            r1 = -1324223330(0xffffffffb111f49e, float:-2.1239326E-9)
            r2 = 1
            H0.h r0 = H0.i.c(r1, r2, r0, r11)
            r4.<init>(r5, r0)
            r11.J()
            r11.J()
            return r4
    }
}
