package p378s7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class u {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f75439a = null;

        static {
                com.apple.android.music.collection.mediaapi.viewmodel.a[] r0 = com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.collection.mediaapi.viewmodel.a r1 = com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a.ADD     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.music.collection.mediaapi.viewmodel.a r1 = com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a.DOWNLOAD     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.collection.mediaapi.viewmodel.a r1 = com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a.DOWNLOADED     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.android.music.collection.mediaapi.viewmodel.a r1 = com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a.DOWNLOADING     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                com.apple.android.music.collection.mediaapi.viewmodel.a r1 = com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a.LOADING     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                s7.u.a.f75439a = r0
                return
        }
    }

    public static final void a(O0.i r23, O0.i r24, p268mh.C5525w r25, com.apple.android.music.collection.mediaapi.viewmodel.C3348b r26, p378s7.C6283b r27, p308oi.a r28, p506z0.InterfaceC6988n r29, int r30) {
            r2 = r24
            r3 = r25
            r4 = r26
            r5 = r27
            r10 = r28
            r0 = r30
            java.lang.String r1 = "actionButtonState"
            kotlin.jvm.internal.l.g(r4, r1)
            java.lang.String r1 = "colors"
            kotlin.jvm.internal.l.g(r5, r1)
            java.lang.String r1 = "onClick"
            kotlin.jvm.internal.l.g(r10, r1)
            r1 = 4694022(0x47a006, float:6.577726E-39)
            r6 = r29
            z0.q r1 = r6.i(r1)
            r6 = r0 | 6
            r7 = r0 & 48
            if (r7 != 0) goto L36
            boolean r7 = r1.O(r2)
            if (r7 == 0) goto L33
            r7 = 32
            goto L35
        L33:
            r7 = 16
        L35:
            r6 = r6 | r7
        L36:
            r7 = r0 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L46
            boolean r7 = r1.O(r3)
            if (r7 == 0) goto L43
            r7 = 256(0x100, float:3.59E-43)
            goto L45
        L43:
            r7 = 128(0x80, float:1.8E-43)
        L45:
            r6 = r6 | r7
        L46:
            r7 = r0 & 3072(0xc00, float:4.305E-42)
            if (r7 != 0) goto L56
            boolean r7 = r1.O(r4)
            if (r7 == 0) goto L53
            r7 = 2048(0x800, float:2.87E-42)
            goto L55
        L53:
            r7 = 1024(0x400, float:1.435E-42)
        L55:
            r6 = r6 | r7
        L56:
            r7 = r0 & 24576(0x6000, float:3.4438E-41)
            if (r7 != 0) goto L66
            boolean r7 = r1.O(r5)
            if (r7 == 0) goto L63
            r7 = 16384(0x4000, float:2.2959E-41)
            goto L65
        L63:
            r7 = 8192(0x2000, float:1.148E-41)
        L65:
            r6 = r6 | r7
        L66:
            r7 = 196608(0x30000, float:2.75506E-40)
            r7 = r7 & r0
            if (r7 != 0) goto L77
            boolean r7 = r1.C(r10)
            if (r7 == 0) goto L74
            r7 = 131072(0x20000, float:1.83671E-40)
            goto L76
        L74:
            r7 = 65536(0x10000, float:9.1835E-41)
        L76:
            r6 = r6 | r7
        L77:
            r7 = 74899(0x12493, float:1.04956E-40)
            r7 = r7 & r6
            r8 = 74898(0x12492, float:1.04954E-40)
            if (r7 != r8) goto L90
            boolean r7 = r1.j()
            if (r7 != 0) goto L87
            goto L90
        L87:
            r1.I()
            r19 = r1
            r1 = r23
            goto Lfe
        L90:
            O0.i$a r7 = O0.i.a.f14365a
            int[] r8 = s7.u.a.f75439a
            com.apple.android.music.collection.mediaapi.viewmodel.a r9 = r4.f39611a
            int r9 = r9.ordinal()
            r8 = r8[r9]
            r9 = 3
            r11 = 1
            if (r8 == r11) goto Lbf
            r12 = 2
            if (r8 == r12) goto Lbb
            if (r8 == r9) goto Lb7
            r12 = 4
            if (r8 == r12) goto Lb2
            r12 = 5
            if (r8 != r12) goto Lac
            goto Lb2
        Lac:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        Lb2:
            r8 = 2131231935(0x7f0804bf, float:1.8079965E38)
        Lb5:
            r12 = r6
            goto Lc3
        Lb7:
            r8 = 2131232234(0x7f0805ea, float:1.8080571E38)
            goto Lb5
        Lbb:
            r8 = 2131232233(0x7f0805e9, float:1.808057E38)
            goto Lb5
        Lbf:
            r8 = 2131232232(0x7f0805e8, float:1.8080567E38)
            goto Lb5
        Lc3:
            O0.i r6 = e(r7, r5, r3)
            float r13 = p378s7.v.f75440a
            s7.r r14 = new s7.r
            r14.<init>(r4, r2, r5, r8)
            r8 = -368278893(0xffffffffea0c8293, float:-4.246656E25)
            H0.h r18 = H0.i.c(r8, r11, r14, r1)
            r8 = 57344(0xe000, float:8.0356E-41)
            int r9 = r12 >> 3
            r8 = r8 & r9
            r8 = r8 | 384(0x180, float:5.38E-43)
            float r15 = p378s7.C6283b.f75346g
            int r9 = r5.f75351d
            r17 = 0
            r11 = r7
            r7 = 0
            r16 = r9
            boolean r9 = r4.f39613c
            r14 = r11
            long r11 = r5.f75348a
            r20 = r8
            r8 = r13
            r19 = r14
            long r13 = r5.f75350c
            r21 = 514(0x202, float:7.2E-43)
            r22 = r19
            r19 = r1
            r1 = r22
            Sb.C2181e0.a(r6, r7, r8, r9, r10, r11, r13, r15, r16, r17, r18, r19, r20, r21)
        Lfe:
            z0.S0 r8 = r19.a0()
            if (r8 == 0) goto L10f
            s7.p r0 = new s7.p
            r6 = r28
            r7 = r30
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.f85921d = r0
        L10f:
            return
    }

    public static final void b(O0.i r23, long r24, p507z1.X r26, float r27, float r28, float r29, java.lang.String r30, long r31, java.lang.String r33, p308oi.a r34, p506z0.InterfaceC6988n r35, int r36, int r37) {
            r6 = r33
            r12 = r34
            r13 = r36
            java.lang.String r0 = "text"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "onClick"
            kotlin.jvm.internal.l.g(r12, r0)
            r0 = -1394546956(0xfffffffface0e6f4, float:-6.392104E-12)
            r1 = r35
            z0.q r8 = r1.i(r0)
            r0 = r13 & 6
            r1 = 2
            r2 = 4
            r9 = r23
            if (r0 != 0) goto L2c
            boolean r0 = r8.O(r9)
            if (r0 == 0) goto L29
            r0 = r2
            goto L2a
        L29:
            r0 = r1
        L2a:
            r0 = r0 | r13
            goto L2d
        L2c:
            r0 = r13
        L2d:
            r3 = r0 | 48
            r4 = r13 & 384(0x180, float:5.38E-43)
            if (r4 != 0) goto L35
            r3 = r0 | 176(0xb0, float:2.47E-43)
        L35:
            r0 = 224256(0x36c00, float:3.1425E-40)
            r0 = r0 | r3
            r3 = 1572864(0x180000, float:2.204052E-39)
            r3 = r3 & r13
            if (r3 != 0) goto L4d
            r3 = r30
            boolean r4 = r8.O(r3)
            if (r4 == 0) goto L49
            r4 = 1048576(0x100000, float:1.469368E-39)
            goto L4b
        L49:
            r4 = 524288(0x80000, float:7.34684E-40)
        L4b:
            r0 = r0 | r4
            goto L4f
        L4d:
            r3 = r30
        L4f:
            r4 = 12582912(0xc00000, float:1.7632415E-38)
            r4 = r4 & r13
            r10 = r31
            if (r4 != 0) goto L62
            boolean r4 = r8.f(r10)
            if (r4 == 0) goto L5f
            r4 = 8388608(0x800000, float:1.1754944E-38)
            goto L61
        L5f:
            r4 = 4194304(0x400000, float:5.877472E-39)
        L61:
            r0 = r0 | r4
        L62:
            r4 = 100663296(0x6000000, float:2.4074124E-35)
            r4 = r4 & r13
            if (r4 != 0) goto L76
            r4 = 2131231668(0x7f0803b4, float:1.8079424E38)
            boolean r4 = r8.e(r4)
            if (r4 == 0) goto L73
            r4 = 67108864(0x4000000, float:1.5046328E-36)
            goto L75
        L73:
            r4 = 33554432(0x2000000, float:9.403955E-38)
        L75:
            r0 = r0 | r4
        L76:
            r4 = 805306368(0x30000000, float:4.656613E-10)
            r4 = r4 & r13
            if (r4 != 0) goto L87
            boolean r4 = r8.O(r6)
            if (r4 == 0) goto L84
            r4 = 536870912(0x20000000, float:1.0842022E-19)
            goto L86
        L84:
            r4 = 268435456(0x10000000, float:2.524355E-29)
        L86:
            r0 = r0 | r4
        L87:
            r4 = r37 & 6
            if (r4 != 0) goto L97
            boolean r4 = r8.C(r12)
            if (r4 == 0) goto L92
            goto L93
        L92:
            r2 = r1
        L93:
            r2 = r37 | r2
            r14 = r2
            goto L99
        L97:
            r14 = r37
        L99:
            r2 = 306783379(0x12492493, float:6.34695E-28)
            r2 = r2 & r0
            r4 = 306783378(0x12492492, float:6.3469493E-28)
            if (r2 != r4) goto Lbd
            r2 = r14 & 3
            if (r2 != r1) goto Lbd
            boolean r1 = r8.j()
            if (r1 != 0) goto Lad
            goto Lbd
        Lad:
            r8.I()
            r2 = r24
            r4 = r26
            r5 = r27
            r6 = r28
            r7 = r29
            r0 = r8
            goto L13c
        Lbd:
            r8.z0()
            r1 = r13 & 1
            if (r1 == 0) goto Ldd
            boolean r1 = r8.g0()
            if (r1 == 0) goto Lcb
            goto Ldd
        Lcb:
            r8.I()
            r0 = r0 & (-897(0xfffffffffffffc7f, float:NaN))
            r1 = r24
            r7 = r26
            r5 = r27
            r15 = r29
            r16 = r0
            r0 = r28
            goto Lf9
        Ldd:
            long r1 = V0.C2558y.f23304b
            z0.E1 r4 = Rb.n.f17010e
            java.lang.Object r4 = r8.y(r4)
            bc.g r4 = (p036bc.g) r4
            g8.a r4 = r4.f35714r
            z1.X r4 = r4.d(r8)
            r0 = r0 & (-897(0xfffffffffffffc7f, float:NaN))
            float r5 = p378s7.v.f75442c
            float r7 = p378s7.v.f75443d
            float r15 = p378s7.v.f75441b
            r16 = r0
            r0 = r7
            r7 = r4
        Lf9:
            r8.Z()
            a0.g r17 = p003a0.h.a(r15)
            r3 = r1
            r1 = r5
            r5 = r0
            s7.s r0 = new s7.s
            r2 = r30
            r0.<init>(r1, r2, r3, r5, r6, r7)
            r21 = r1
            r18 = r3
            r22 = r5
            r20 = r7
            r1 = 1116703385(0x428f8a99, float:71.7707)
            r2 = 1
            H0.h r5 = H0.i.c(r1, r2, r0, r8)
            r0 = r16 & 14
            r0 = r0 | 24576(0x6000, float:3.4438E-41)
            int r1 = r16 >> 18
            r1 = r1 & 112(0x70, float:1.57E-43)
            r0 = r0 | r1
            int r1 = r14 << 9
            r1 = r1 & 7168(0x1c00, float:1.0045E-41)
            r7 = r0 | r1
            r6 = r8
            r0 = r9
            r1 = r10
            r4 = r12
            r3 = r17
            Ub.u.a(r0, r1, r3, r4, r5, r6, r7)
            r0 = r6
            r7 = r15
            r2 = r18
            r4 = r20
            r5 = r21
            r6 = r22
        L13c:
            z0.S0 r15 = r0.a0()
            if (r15 == 0) goto L155
            s7.q r0 = new s7.q
            r1 = r23
            r8 = r30
            r9 = r31
            r11 = r33
            r12 = r34
            r14 = r37
            r0.<init>(r1, r2, r4, r5, r6, r7, r8, r9, r11, r12, r13, r14)
            r15.f85921d = r0
        L155:
            return
    }

    public static final void c(int r20, long r21, O0.i r23, p308oi.a r24, p506z0.InterfaceC6988n r25) {
            r1 = r20
            r4 = r23
            r5 = r24
            java.lang.String r0 = "onClick"
            kotlin.jvm.internal.l.g(r5, r0)
            r0 = 2032745371(0x79293b9b, float:5.4919194E34)
            r2 = r25
            z0.q r0 = r2.i(r0)
            r2 = r1 & 6
            if (r2 != 0) goto L23
            boolean r2 = r0.O(r4)
            if (r2 == 0) goto L20
            r2 = 4
            goto L21
        L20:
            r2 = 2
        L21:
            r2 = r2 | r1
            goto L24
        L23:
            r2 = r1
        L24:
            r3 = r1 & 48
            r13 = r21
            if (r3 != 0) goto L36
            boolean r3 = r0.f(r13)
            if (r3 == 0) goto L33
            r3 = 32
            goto L35
        L33:
            r3 = 16
        L35:
            r2 = r2 | r3
        L36:
            r3 = r1 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L46
            boolean r3 = r0.C(r5)
            if (r3 == 0) goto L43
            r3 = 256(0x100, float:3.59E-43)
            goto L45
        L43:
            r3 = 128(0x80, float:1.8E-43)
        L45:
            r2 = r2 | r3
        L46:
            r3 = r2 & 147(0x93, float:2.06E-43)
            r6 = 146(0x92, float:2.05E-43)
            if (r3 != r6) goto L59
            boolean r3 = r0.j()
            if (r3 != 0) goto L53
            goto L59
        L53:
            r0.I()
            r17 = r0
            goto L87
        L59:
            float r3 = p378s7.v.f75444e
            float r6 = p378s7.v.f75440a
            O0.i r3 = S.C2062f1.p(r4, r3, r6)
            r6 = 2132019153(0x7f1407d1, float:1.9676633E38)
            java.lang.String r15 = O1.q.s(r0, r6)
            java.lang.String r12 = O1.q.s(r0, r6)
            int r6 = r2 << 18
            r7 = 29360128(0x1c00000, float:7.052966E-38)
            r6 = r6 & r7
            r7 = 100663296(0x6000000, float:2.4074124E-35)
            r18 = r6 | r7
            int r2 = r2 >> 6
            r19 = r2 & 14
            r10 = 0
            r11 = 0
            r6 = 0
            r8 = 0
            r9 = 0
            r17 = r0
            r16 = r5
            r5 = r3
            b(r5, r6, r8, r9, r10, r11, r12, r13, r15, r16, r17, r18, r19)
        L87:
            z0.S0 r6 = r17.a0()
            if (r6 == 0) goto L98
            s7.o r0 = new s7.o
            r2 = r21
            r5 = r24
            r0.<init>(r1, r2, r4, r5)
            r6.f85921d = r0
        L98:
            return
    }

    public static final void d(O0.i r20, p268mh.C5525w r21, p378s7.C6283b r22, p308oi.a r23, p506z0.InterfaceC6988n r24, int r25) {
            r1 = r20
            r2 = r21
            r3 = r22
            r4 = r23
            r0 = r25
            java.lang.String r5 = "colors"
            kotlin.jvm.internal.l.g(r3, r5)
            java.lang.String r5 = "onClick"
            kotlin.jvm.internal.l.g(r4, r5)
            r5 = 124974779(0x772f6bb, float:1.8278564E-34)
            r6 = r24
            z0.q r5 = r6.i(r5)
            r6 = r0 & 6
            if (r6 != 0) goto L2c
            boolean r6 = r5.O(r1)
            if (r6 == 0) goto L29
            r6 = 4
            goto L2a
        L29:
            r6 = 2
        L2a:
            r6 = r6 | r0
            goto L2d
        L2c:
            r6 = r0
        L2d:
            r7 = r0 & 48
            if (r7 != 0) goto L3d
            boolean r7 = r5.O(r2)
            if (r7 == 0) goto L3a
            r7 = 32
            goto L3c
        L3a:
            r7 = 16
        L3c:
            r6 = r6 | r7
        L3d:
            r7 = r0 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L4d
            boolean r7 = r5.O(r3)
            if (r7 == 0) goto L4a
            r7 = 256(0x100, float:3.59E-43)
            goto L4c
        L4a:
            r7 = 128(0x80, float:1.8E-43)
        L4c:
            r6 = r6 | r7
        L4d:
            r7 = r0 & 3072(0xc00, float:4.305E-42)
            if (r7 != 0) goto L5d
            boolean r7 = r5.C(r4)
            if (r7 == 0) goto L5a
            r7 = 2048(0x800, float:2.87E-42)
            goto L5c
        L5a:
            r7 = 1024(0x400, float:1.435E-42)
        L5c:
            r6 = r6 | r7
        L5d:
            r7 = r6 & 1171(0x493, float:1.641E-42)
            r8 = 1170(0x492, float:1.64E-42)
            if (r7 != r8) goto L70
            boolean r7 = r5.j()
            if (r7 != 0) goto L6a
            goto L70
        L6a:
            r5.I()
            r17 = r5
            goto La2
        L70:
            O0.i r4 = e(r1, r3, r2)
            r7 = r6
            float r6 = p378s7.v.f75440a
            s7.t r8 = new s7.t
            r8.<init>(r3)
            r9 = 192114568(0xb736f88, float:4.6884004E-32)
            r10 = 1
            H0.h r16 = H0.i.c(r9, r10, r8, r5)
            int r7 = r7 << 3
            r8 = 57344(0xe000, float:8.0356E-41)
            r7 = r7 & r8
            r7 = r7 | 384(0x180, float:5.38E-43)
            float r13 = p378s7.C6283b.f75346g
            int r14 = r3.f75351d
            r15 = 0
            r17 = r5
            r5 = 0
            r18 = r7
            r7 = 0
            long r9 = r3.f75348a
            long r11 = r3.f75350c
            r19 = 522(0x20a, float:7.31E-43)
            r8 = r23
            Sb.C2181e0.a(r4, r5, r6, r7, r8, r9, r11, r13, r14, r15, r16, r17, r18, r19)
        La2:
            z0.S0 r7 = r17.a0()
            if (r7 == 0) goto Lb4
            Sb.d1 r0 = new Sb.d1
            r6 = 1
            r4 = r23
            r5 = r25
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        Lb4:
            return
    }

    public static final O0.i e(O0.i r8, p378s7.C6283b r9, p268mh.C5525w r10) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r1 = "colors"
            kotlin.jvm.internal.l.g(r9, r1)
            a0.g r1 = p003a0.h.f28635a
            O0.i r8 = Kf.f.f(r8, r1)
            mh.x r1 = new mh.x
            mh.z r4 = new mh.z
            r2 = 0
            r5 = r2
            long r2 = r9.f75349b
            int r9 = r9.f75351d
            r4.<init>(r2, r9, r5)
            float r5 = p378s7.C6283b.f75347h
            r6 = 0
            r7 = 16
            r1.<init>(r2, r4, r5, r6, r7)
            kotlin.jvm.internal.l.g(r8, r0)
            K.p r9 = new K.p
            r0 = 4
            r9.<init>(r0)
            O0.i r8 = p268mh.C5511h.a(r8, r10, r1, r9)
            return r8
    }
}
