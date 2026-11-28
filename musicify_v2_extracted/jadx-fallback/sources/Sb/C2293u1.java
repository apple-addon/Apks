package Sb;

/* JADX INFO: renamed from: Sb.u1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2293u1 {

    /* JADX INFO: renamed from: Sb.u1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<S.InterfaceC2050b1, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Integer f20492a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ long f20493b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p140g8.a f20494c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f20495d;

        public a(java.lang.Integer r1, long r2, p140g8.a r4, java.lang.String r5) {
                r0 = this;
                r0.<init>()
                r0.f20492a = r1
                r0.f20493b = r2
                r0.f20494c = r4
                r0.f20495d = r5
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(S.InterfaceC2050b1 r28, p506z0.InterfaceC6988n r29, java.lang.Integer r30) {
                r27 = this;
                r0 = r27
                r1 = r28
                S.b1 r1 = (S.InterfaceC2050b1) r1
                r7 = r29
                z0.n r7 = (p506z0.InterfaceC6988n) r7
                r2 = r30
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                java.lang.String r3 = "$this$Button"
                kotlin.jvm.internal.l.g(r1, r3)
                r1 = r2 & 17
                r2 = 16
                if (r1 != r2) goto L28
                boolean r1 = r7.j()
                if (r1 != 0) goto L24
                goto L28
            L24:
                r7.I()
                goto L85
            L28:
                r1 = 775478015(0x2e38daff, float:4.2031264E-11)
                r7.P(r1)
                java.lang.Integer r1 = r0.f20492a
                if (r1 == 0) goto L45
                int r1 = r1.intValue()
                r2 = 6
                b1.d r2 = p411u1.f.b(r1, r7, r2)
                r8 = 48
                r9 = 4
                r3 = 0
                r4 = 0
                long r5 = r0.f20493b
                p446w0.R1.c(r2, r3, r4, r5, r7, r8, r9)
            L45:
                r7.J()
                O0.i$a r1 = O0.i.a.f14365a
                float r2 = Sb.C2300v1.f20510b
                r3 = 0
                r6 = 14
                r4 = 0
                r5 = 0
                O0.i r3 = S.O0.j(r1, r2, r3, r4, r5, r6)
                g8.a r1 = r0.f20494c
                z1.X r22 = r1.d(r7)
                K1.h r14 = new K1.h
                r1 = 3
                r14.<init>(r1)
                r25 = 0
                r26 = 130044(0x1fbfc, float:1.8223E-40)
                java.lang.String r2 = r0.f20495d
                r4 = 0
                r23 = r7
                r6 = 0
                r8 = 0
                r9 = 0
                r10 = 0
                r11 = 0
                r13 = 0
                r15 = 0
                r17 = 0
                r18 = 0
                r19 = 0
                r20 = 0
                r21 = 0
                r24 = 48
                p446w0.S5.b(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            L85:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public static final void a(java.lang.String r27, p308oi.a<kotlin.Unit> r28, O0.i r29, java.lang.Integer r30, long r31, long r33, p140g8.a r35, boolean r36, p506z0.InterfaceC6988n r37, int r38, int r39) {
            r1 = r27
            r0 = r28
            r13 = r29
            r14 = r38
            r15 = r39
            java.lang.String r2 = "text"
            kotlin.jvm.internal.l.g(r1, r2)
            java.lang.String r2 = "onClick"
            kotlin.jvm.internal.l.g(r0, r2)
            r2 = 1584878226(0x5e775292, float:4.4553668E18)
            r3 = r37
            z0.q r10 = r3.i(r2)
            r2 = r14 & 6
            if (r2 != 0) goto L2c
            boolean r2 = r10.O(r1)
            if (r2 == 0) goto L29
            r2 = 4
            goto L2a
        L29:
            r2 = 2
        L2a:
            r2 = r2 | r14
            goto L2d
        L2c:
            r2 = r14
        L2d:
            r4 = r14 & 48
            if (r4 != 0) goto L3d
            boolean r4 = r10.C(r0)
            if (r4 == 0) goto L3a
            r4 = 32
            goto L3c
        L3a:
            r4 = 16
        L3c:
            r2 = r2 | r4
        L3d:
            r4 = r14 & 384(0x180, float:5.38E-43)
            if (r4 != 0) goto L4d
            boolean r4 = r10.O(r13)
            if (r4 == 0) goto L4a
            r4 = 256(0x100, float:3.59E-43)
            goto L4c
        L4a:
            r4 = 128(0x80, float:1.8E-43)
        L4c:
            r2 = r2 | r4
        L4d:
            r4 = r15 & 8
            if (r4 == 0) goto L56
            r2 = r2 | 3072(0xc00, float:4.305E-42)
        L53:
            r5 = r30
            goto L68
        L56:
            r5 = r14 & 3072(0xc00, float:4.305E-42)
            if (r5 != 0) goto L53
            r5 = r30
            boolean r6 = r10.O(r5)
            if (r6 == 0) goto L65
            r6 = 2048(0x800, float:2.87E-42)
            goto L67
        L65:
            r6 = 1024(0x400, float:1.435E-42)
        L67:
            r2 = r2 | r6
        L68:
            r6 = r14 & 24576(0x6000, float:3.4438E-41)
            if (r6 != 0) goto L81
            r6 = r15 & 16
            if (r6 != 0) goto L7b
            r6 = r31
            boolean r8 = r10.f(r6)
            if (r8 == 0) goto L7d
            r8 = 16384(0x4000, float:2.2959E-41)
            goto L7f
        L7b:
            r6 = r31
        L7d:
            r8 = 8192(0x2000, float:1.148E-41)
        L7f:
            r2 = r2 | r8
            goto L83
        L81:
            r6 = r31
        L83:
            r8 = 196608(0x30000, float:2.75506E-40)
            r8 = r8 & r14
            if (r8 != 0) goto L9d
            r8 = r15 & 32
            if (r8 != 0) goto L97
            r8 = r33
            boolean r11 = r10.f(r8)
            if (r11 == 0) goto L99
            r11 = 131072(0x20000, float:1.83671E-40)
            goto L9b
        L97:
            r8 = r33
        L99:
            r11 = 65536(0x10000, float:9.1835E-41)
        L9b:
            r2 = r2 | r11
            goto L9f
        L9d:
            r8 = r33
        L9f:
            r11 = 1572864(0x180000, float:2.204052E-39)
            r11 = r11 & r14
            if (r11 != 0) goto Lb9
            r11 = r15 & 64
            if (r11 != 0) goto Lb3
            r11 = r35
            boolean r12 = r10.C(r11)
            if (r12 == 0) goto Lb5
            r12 = 1048576(0x100000, float:1.469368E-39)
            goto Lb7
        Lb3:
            r11 = r35
        Lb5:
            r12 = 524288(0x80000, float:7.34684E-40)
        Lb7:
            r2 = r2 | r12
            goto Lbb
        Lb9:
            r11 = r35
        Lbb:
            r12 = r15 & 128(0x80, float:1.8E-43)
            r16 = 12582912(0xc00000, float:1.7632415E-38)
            if (r12 == 0) goto Lc6
            r2 = r2 | r16
            r3 = r36
            goto Ld9
        Lc6:
            r16 = r14 & r16
            r3 = r36
            if (r16 != 0) goto Ld9
            boolean r16 = r10.c(r3)
            if (r16 == 0) goto Ld5
            r16 = 8388608(0x800000, float:1.1754944E-38)
            goto Ld7
        Ld5:
            r16 = 4194304(0x400000, float:5.877472E-39)
        Ld7:
            r2 = r2 | r16
        Ld9:
            r16 = 4793491(0x492493, float:6.717112E-39)
            r0 = r2 & r16
            r1 = 4793490(0x492492, float:6.71711E-39)
            if (r0 != r1) goto Lf5
            boolean r0 = r10.j()
            if (r0 != 0) goto Lea
            goto Lf5
        Lea:
            r10.I()
            r4 = r5
            r5 = r6
            r7 = r8
            r9 = r11
            r11 = r10
            r10 = r3
            goto L206
        Lf5:
            r10.z0()
            r0 = r14 & 1
            r16 = -3670017(0xffffffffffc7ffff, float:NaN)
            r17 = -458753(0xfffffffffff8ffff, float:NaN)
            r18 = -57345(0xffffffffffff1fff, float:NaN)
            r19 = 0
            if (r0 == 0) goto L12c
            boolean r0 = r10.g0()
            if (r0 == 0) goto L10e
            goto L12c
        L10e:
            r10.I()
            r0 = r15 & 16
            if (r0 == 0) goto L117
            r2 = r2 & r18
        L117:
            r0 = r15 & 32
            if (r0 == 0) goto L11d
            r2 = r2 & r17
        L11d:
            r0 = r15 & 64
            if (r0 == 0) goto L123
            r2 = r2 & r16
        L123:
            r17 = r2
            r16 = r3
            r0 = r5
            r5 = r6
            r3 = r8
            r2 = r11
            goto L16b
        L12c:
            if (r4 == 0) goto L130
            r5 = r19
        L130:
            r0 = r15 & 16
            if (r0 == 0) goto L140
            z0.E1 r0 = Rb.n.f17009d
            java.lang.Object r0 = r10.y(r0)
            bc.a r0 = (p036bc.a) r0
            long r6 = r0.f35667z
            r2 = r2 & r18
        L140:
            r0 = r15 & 32
            if (r0 == 0) goto L150
            z0.E1 r0 = Rb.n.f17009d
            java.lang.Object r0 = r10.y(r0)
            bc.a r0 = (p036bc.a) r0
            long r8 = r0.f35665x
            r2 = r2 & r17
        L150:
            r0 = r15 & 64
            if (r0 == 0) goto L161
            z0.E1 r0 = Rb.n.f17010e
            java.lang.Object r0 = r10.y(r0)
            bc.g r0 = (p036bc.g) r0
            g8.a r0 = r0.f35717u
            r2 = r2 & r16
            r11 = r0
        L161:
            if (r12 == 0) goto L123
            r17 = r2
            r0 = r5
            r5 = r6
            r3 = r8
            r2 = r11
            r16 = 1
        L16b:
            r10.Z()
            float r7 = Sb.C2300v1.f20509a
            r8 = 0
            r9 = 2
            O0.i r18 = S.C2062f1.h(r13, r7, r8, r9)
            r7 = -666942618(0xffffffffd83f4366, float:-8.411848E14)
            r10.P(r7)
            if (r16 == 0) goto L193
            r7 = 2131166736(0x7f070610, float:1.7947726E38)
            float r7 = E1.M.f(r10, r7)
            z0.E1 r8 = Rb.n.f17009d
            java.lang.Object r8 = r10.y(r8)
            bc.a r8 = (p036bc.a) r8
            long r11 = r8.f35629P
            K.M r19 = Bd.c.b(r11, r7)
        L193:
            r7 = 0
            r10.Y(r7)
            z0.E1 r7 = Rb.n.f17011f
            java.lang.Object r7 = r10.y(r7)
            bc.f r7 = (p036bc.f) r7
            a0.g r7 = r7.f35686k
            r11 = r7
            r7 = 0
            r12 = r9
            r20 = r11
            r11 = r10
            r9 = 0
            r21 = r12
            r12 = 12
            r1 = r21
            w0.B r7 = p446w0.C.a(r3, r5, r7, r9, r11, r12)
            r21 = r3
            r3 = 2131166635(0x7f0705ab, float:1.794752E38)
            float r3 = E1.M.f(r11, r3)
            S.T0 r1 = S.O0.a(r3, r1)
            Sb.u1$a r3 = new Sb.u1$a
            r35 = r27
            r31 = r0
            r34 = r2
            r30 = r3
            r32 = r5
            r30.<init>(r31, r32, r34, r35)
            r0 = r30
            r25 = r31
            r23 = r32
            r26 = r34
            r2 = -1239145310(0xffffffffb62424a2, float:-2.4459227E-6)
            r3 = 1
            H0.h r9 = H0.i.c(r2, r3, r0, r11)
            int r0 = r17 >> 3
            r0 = r0 & 14
            r2 = 805306368(0x30000000, float:4.656613E-10)
            r0 = r0 | r2
            r5 = 0
            r8 = 0
            r2 = 0
            r12 = 292(0x124, float:4.09E-43)
            r4 = r7
            r10 = r11
            r6 = r19
            r3 = r20
            r11 = r0
            r7 = r1
            r1 = r18
            r0 = r28
            p446w0.L.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r11 = r10
            r10 = r16
            r7 = r21
            r5 = r23
            r4 = r25
            r9 = r26
        L206:
            z0.S0 r0 = r11.a0()
            if (r0 == 0) goto L21c
            r1 = r0
            Sb.t1 r0 = new Sb.t1
            r2 = r28
            r3 = r13
            r11 = r14
            r12 = r15
            r13 = r1
            r1 = r27
            r0.<init>(r1, r2, r3, r4, r5, r7, r9, r10, r11, r12)
            r13.f85921d = r0
        L21c:
            return
    }
}
