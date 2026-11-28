package p421uc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class G {
    public static final void a(android.graphics.Bitmap r21, int r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, p005a3.m r27, boolean r28, Y2.e r29, p506z0.InterfaceC6988n r30, int r31, int r32) {
            r10 = r31
            float r0 = p302oc.b.f67331a
            r0 = -1585347348(0xffffffffa18184ec, float:-8.776564E-19)
            r1 = r30
            z0.q r5 = r1.i(r0)
            r13 = r21
            boolean r0 = r5.C(r13)
            if (r0 == 0) goto L17
            r0 = 4
            goto L18
        L17:
            r0 = 2
        L18:
            r0 = r0 | r10
            r1 = r10 & 384(0x180, float:5.38E-43)
            r14 = r22
            if (r1 != 0) goto L2b
            boolean r1 = r5.e(r14)
            if (r1 == 0) goto L28
            r1 = 256(0x100, float:3.59E-43)
            goto L2a
        L28:
            r1 = 128(0x80, float:1.8E-43)
        L2a:
            r0 = r0 | r1
        L2b:
            r3 = r23
            boolean r1 = r5.O(r3)
            if (r1 == 0) goto L36
            r1 = 2048(0x800, float:2.87E-42)
            goto L38
        L36:
            r1 = 1024(0x400, float:1.435E-42)
        L38:
            r0 = r0 | r1
            r4 = r24
            boolean r1 = r5.O(r4)
            if (r1 == 0) goto L44
            r1 = 16384(0x4000, float:2.2959E-41)
            goto L46
        L44:
            r1 = 8192(0x2000, float:1.148E-41)
        L46:
            r0 = r0 | r1
            r1 = r32 & 32
            if (r1 == 0) goto L53
            r2 = 196608(0x30000, float:2.75506E-40)
            r0 = r0 | r2
            r2 = r25
        L50:
            r6 = r26
            goto L62
        L53:
            r2 = r25
            boolean r6 = r5.O(r2)
            if (r6 == 0) goto L5e
            r6 = 131072(0x20000, float:1.83671E-40)
            goto L60
        L5e:
            r6 = 65536(0x10000, float:9.1835E-41)
        L60:
            r0 = r0 | r6
            goto L50
        L62:
            boolean r7 = r5.O(r6)
            if (r7 == 0) goto L6b
            r7 = 1048576(0x100000, float:1.469368E-39)
            goto L6d
        L6b:
            r7 = 524288(0x80000, float:7.34684E-40)
        L6d:
            r0 = r0 | r7
            r7 = r27
            boolean r8 = r5.C(r7)
            if (r8 == 0) goto L79
            r8 = 8388608(0x800000, float:1.1754944E-38)
            goto L7b
        L79:
            r8 = 4194304(0x400000, float:5.877472E-39)
        L7b:
            r0 = r0 | r8
            r8 = 100663296(0x6000000, float:2.4074124E-35)
            r8 = r8 & r10
            if (r8 != 0) goto L92
            r8 = r28
            boolean r9 = r5.c(r8)
            if (r9 == 0) goto L8c
            r9 = 67108864(0x4000000, float:1.5046328E-36)
            goto L8e
        L8c:
            r9 = 33554432(0x2000000, float:9.403955E-38)
        L8e:
            r0 = r0 | r9
        L8f:
            r9 = r29
            goto L95
        L92:
            r8 = r28
            goto L8f
        L95:
            boolean r11 = r5.C(r9)
            if (r11 == 0) goto L9e
            r11 = 536870912(0x20000000, float:1.0842022E-19)
            goto La0
        L9e:
            r11 = 268435456(0x10000000, float:2.524355E-29)
        La0:
            r0 = r0 | r11
            r11 = 306783363(0x12492483, float:6.346942E-28)
            r0 = r0 & r11
            r11 = 306783362(0x12492482, float:6.3469416E-28)
            if (r0 != r11) goto Lb7
            boolean r0 = r5.j()
            if (r0 != 0) goto Lb1
            goto Lb7
        Lb1:
            r5.I()
            r16 = r2
            goto Le9
        Lb7:
            if (r1 == 0) goto Lbd
            r0 = 0
            r16 = r0
            goto Lbf
        Lbd:
            r16 = r2
        Lbf:
            X2.s$a r0 = X2.s.a.f25535a
            X2.s r0 = p135g3.B.a(r0)
            float r1 = p302oc.b.f67332a0
            X2.s r1 = p135g3.B.f(r0, r1)
            uc.p r11 = new uc.p
            r17 = r3
            r18 = r4
            r15 = r6
            r12 = r7
            r19 = r8
            r20 = r9
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20)
            r0 = -775551434(0xffffffffd1c60636, float:-1.06313466E11)
            r2 = 1
            H0.h r4 = H0.i.c(r0, r2, r11, r5)
            r3 = 1
            r6 = 3072(0xc00, float:4.305E-42)
            r7 = 0
            p135g3.j.a(r1, r2, r3, r4, r5, r6, r7)
        Le9:
            z0.S0 r12 = r5.a0()
            if (r12 == 0) goto L10a
            uc.m r0 = new uc.m
            r1 = r21
            r2 = r22
            r3 = r23
            r4 = r24
            r6 = r26
            r7 = r27
            r8 = r28
            r9 = r29
            r11 = r32
            r5 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r12.f85921d = r0
        L10a:
            return
    }

    public static final void b(boolean r11, X2.s.a r12, Y2.e r13, p506z0.InterfaceC6988n r14, int r15) {
            r0 = -959823585(0xffffffffc6ca411f, float:-25888.56)
            z0.q r4 = r14.i(r0)
            boolean r14 = r4.c(r11)
            r0 = 2
            if (r14 == 0) goto L10
            r14 = 4
            goto L11
        L10:
            r14 = r0
        L11:
            r14 = r14 | r15
            r14 = r14 | 48
            boolean r1 = r4.C(r13)
            if (r1 == 0) goto L1d
            r1 = 256(0x100, float:3.59E-43)
            goto L1f
        L1d:
            r1 = 128(0x80, float:1.8E-43)
        L1f:
            r14 = r14 | r1
            r14 = r14 & 147(0x93, float:2.06E-43)
            r1 = 146(0x92, float:2.05E-43)
            if (r14 != r1) goto L32
            boolean r14 = r4.j()
            if (r14 != 0) goto L2d
            goto L32
        L2d:
            r4.I()
            goto La5
        L32:
            X2.s$a r12 = X2.s.a.f25535a
            z0.E1 r14 = X2.j.f25517b
            java.lang.Object r14 = r4.y(r14)
            android.content.Context r14 = (android.content.Context) r14
            if (r11 == 0) goto L42
            r1 = 2131231581(0x7f08035d, float:1.8079247E38)
            goto L45
        L42:
            r1 = 2131231582(0x7f08035e, float:1.807925E38)
        L45:
            if (r11 == 0) goto L4f
            r2 = 2132019127(0x7f1407b7, float:1.967658E38)
        L4a:
            java.lang.String r14 = r14.getString(r2)
            goto L53
        L4f:
            r2 = 2132019153(0x7f1407d1, float:1.9676633E38)
            goto L4a
        L53:
            kotlin.jvm.internal.l.d(r14)
            z0.E1 r2 = X2.j.f25520e
            java.lang.Object r2 = r4.y(r2)
            f3.a r2 = (p114f3.a) r2
            m3.a r2 = r2.f57849e
            X2.s r3 = p135g3.B.h(r12)
            X2.a r5 = new X2.a
            r6 = 2131231580(0x7f08035c, float:1.8079245E38)
            r5.<init>(r6)
            X2.f r6 = new X2.f
            X2.F r7 = new X2.F
            r7.<init>(r2)
            r6.<init>(r7)
            X2.s r0 = X2.C2701c.a(r3, r5, r6, r0)
            float r3 = p302oc.b.f67321Q
            X2.s r5 = Z2.H.a(r0, r3)
            float r6 = p302oc.b.f67319O
            float r8 = p302oc.b.f67320P
            r7 = 0
            r9 = 0
            r10 = 10
            X2.s r0 = p135g3.t.d(r5, r6, r7, r8, r9, r10)
            X2.s r0 = G4.L.b(r0, r13)
            uc.r r3 = new uc.r
            r3.<init>(r1, r14, r2)
            r14 = -342037759(0xffffffffeb9ceb01, float:-3.794044E26)
            r1 = 1
            H0.h r3 = H0.i.c(r14, r1, r3, r4)
            r6 = 2
            r2 = 0
            r5 = 384(0x180, float:5.38E-43)
            r1 = r0
            p135g3.f.a(r1, r2, r3, r4, r5, r6)
        La5:
            z0.S0 r14 = r4.a0()
            if (r14 == 0) goto Lb2
            uc.g r0 = new uc.g
            r0.<init>(r11, r12, r13, r15)
            r14.f85921d = r0
        Lb2:
            return
    }

    public static final void c(java.util.ArrayList r13, boolean r14, boolean r15, p506z0.InterfaceC6988n r16, int r17) {
            r9 = r17
            r0 = 668230442(0x27d4632a, float:5.8949334E-15)
            r1 = r16
            z0.q r10 = r1.i(r0)
            boolean r0 = r10.C(r13)
            if (r0 == 0) goto L13
            r0 = 4
            goto L14
        L13:
            r0 = 2
        L14:
            r0 = r0 | r9
            boolean r1 = r10.c(r14)
            if (r1 == 0) goto L1e
            r1 = 32
            goto L20
        L1e:
            r1 = 16
        L20:
            r0 = r0 | r1
            boolean r1 = r10.c(r15)
            if (r1 == 0) goto L2a
            r1 = 256(0x100, float:3.59E-43)
            goto L2c
        L2a:
            r1 = 128(0x80, float:1.8E-43)
        L2c:
            r0 = r0 | r1
            r0 = r0 & 147(0x93, float:2.06E-43)
            r1 = 146(0x92, float:2.05E-43)
            if (r0 != r1) goto L40
            boolean r0 = r10.j()
            if (r0 != 0) goto L3a
            goto L40
        L3a:
            r10.I()
            r5 = r10
            goto Lb9
        L40:
            z0.E1 r0 = X2.j.f25517b
            java.lang.Object r0 = r10.y(r0)
            r2 = r0
            android.content.Context r2 = (android.content.Context) r2
            mc.O r0 = p263mc.O.f65263a
            r0.getClass()
            Qj.l0 r0 = p263mc.O.f65274m
            z0.t0 r6 = C4.f.c(r0, r10)
            Qj.l0 r0 = p263mc.O.f65273k
            z0.t0 r7 = C4.f.c(r0, r10)
            r0 = 0
            if (r13 == 0) goto L65
            java.lang.Object r1 = p042bi.v.d0(r13)
            mc.H r1 = (p263mc.H) r1
            r3 = r1
            goto L66
        L65:
            r3 = r0
        L66:
            float r1 = p302oc.b.f67325U
            java.lang.Object r11 = r6.getValue()
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto L7d
            java.lang.Object r0 = r7.getValue()
            mc.O$d r0 = (mc.O.d) r0
            java.lang.String r0 = r0.f65288e
            goto L81
        L7d:
            if (r3 == 0) goto L81
            java.lang.String r0 = r3.f65233c
        L81:
            java.lang.Object r11 = r6.getValue()
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 != 0) goto L95
            if (r3 != 0) goto L90
            goto L95
        L90:
            int r11 = p322pc.I.d(r3)
            goto L98
        L95:
            r11 = 2131232650(0x7f08078a, float:1.8081415E38)
        L98:
            r12 = 384(0x180, float:5.38E-43)
            android.graphics.Bitmap r1 = k(r0, r11, r1, r10, r12)
            uc.t r0 = new uc.t
            r8 = r13
            r4 = r14
            r5 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r1 = r0
            r2 = -606174138(0xffffffffdbde8446, float:-1.2526576E17)
            r3 = 1
            H0.h r4 = H0.i.c(r2, r3, r1, r10)
            r2 = 0
            r3 = 0
            r1 = 0
            r6 = 3072(0xc00, float:4.305E-42)
            r7 = 7
            r5 = r10
            p135g3.y.a(r1, r2, r3, r4, r5, r6, r7)
        Lb9:
            z0.S0 r1 = r5.a0()
            if (r1 == 0) goto Lc6
            uc.i r2 = new uc.i
            r2.<init>(r13, r14, r15, r9)
            r1.f85921d = r2
        Lc6:
            return
    }

    public static final void d(android.graphics.Bitmap r23, float r24, int r25, java.lang.String r26, java.lang.String r27, java.lang.String r28, java.lang.String r29, p005a3.m r30, boolean r31, Y2.e r32, p506z0.InterfaceC6988n r33, int r34, int r35) {
            r8 = r30
            r11 = r34
            r0 = -1118825205(0xffffffffbd50150b, float:-0.05080132)
            r1 = r33
            z0.q r5 = r1.i(r0)
            r14 = r23
            boolean r0 = r5.C(r14)
            if (r0 == 0) goto L17
            r0 = 4
            goto L18
        L17:
            r0 = 2
        L18:
            r0 = r0 | r11
            r13 = r24
            boolean r1 = r5.d(r13)
            if (r1 == 0) goto L24
            r1 = 32
            goto L26
        L24:
            r1 = 16
        L26:
            r0 = r0 | r1
            r1 = r11 & 384(0x180, float:5.38E-43)
            r3 = r25
            if (r1 != 0) goto L39
            boolean r1 = r5.e(r3)
            if (r1 == 0) goto L36
            r1 = 256(0x100, float:3.59E-43)
            goto L38
        L36:
            r1 = 128(0x80, float:1.8E-43)
        L38:
            r0 = r0 | r1
        L39:
            r4 = r26
            boolean r1 = r5.O(r4)
            if (r1 == 0) goto L44
            r1 = 2048(0x800, float:2.87E-42)
            goto L46
        L44:
            r1 = 1024(0x400, float:1.435E-42)
        L46:
            r0 = r0 | r1
            r1 = r27
            boolean r2 = r5.O(r1)
            if (r2 == 0) goto L52
            r2 = 16384(0x4000, float:2.2959E-41)
            goto L54
        L52:
            r2 = 8192(0x2000, float:1.148E-41)
        L54:
            r0 = r0 | r2
            r2 = r35 & 32
            if (r2 == 0) goto L61
            r6 = 196608(0x30000, float:2.75506E-40)
            r0 = r0 | r6
            r6 = r28
        L5e:
            r7 = r29
            goto L70
        L61:
            r6 = r28
            boolean r7 = r5.O(r6)
            if (r7 == 0) goto L6c
            r7 = 131072(0x20000, float:1.83671E-40)
            goto L6e
        L6c:
            r7 = 65536(0x10000, float:9.1835E-41)
        L6e:
            r0 = r0 | r7
            goto L5e
        L70:
            boolean r9 = r5.O(r7)
            if (r9 == 0) goto L79
            r9 = 1048576(0x100000, float:1.469368E-39)
            goto L7b
        L79:
            r9 = 524288(0x80000, float:7.34684E-40)
        L7b:
            r0 = r0 | r9
            boolean r9 = r5.C(r8)
            if (r9 == 0) goto L85
            r9 = 8388608(0x800000, float:1.1754944E-38)
            goto L87
        L85:
            r9 = 4194304(0x400000, float:5.877472E-39)
        L87:
            r0 = r0 | r9
            r9 = 100663296(0x6000000, float:2.4074124E-35)
            r9 = r9 & r11
            if (r9 != 0) goto L9e
            r9 = r31
            boolean r10 = r5.c(r9)
            if (r10 == 0) goto L98
            r10 = 67108864(0x4000000, float:1.5046328E-36)
            goto L9a
        L98:
            r10 = 33554432(0x2000000, float:9.403955E-38)
        L9a:
            r0 = r0 | r10
        L9b:
            r10 = r32
            goto La1
        L9e:
            r9 = r31
            goto L9b
        La1:
            boolean r12 = r5.C(r10)
            if (r12 == 0) goto Laa
            r12 = 536870912(0x20000000, float:1.0842022E-19)
            goto Lac
        Laa:
            r12 = 268435456(0x10000000, float:2.524355E-29)
        Lac:
            r0 = r0 | r12
            r12 = 306783379(0x12492493, float:6.34695E-28)
            r0 = r0 & r12
            r12 = 306783378(0x12492492, float:6.3469493E-28)
            if (r0 != r12) goto Lc1
            boolean r0 = r5.j()
            if (r0 != 0) goto Lbd
            goto Lc1
        Lbd:
            r5.I()
            goto L110
        Lc1:
            if (r2 == 0) goto Lc7
            r0 = 0
            r19 = r0
            goto Lc9
        Lc7:
            r19 = r6
        Lc9:
            z0.E1 r0 = X2.j.f25517b
            java.lang.Object r0 = r5.y(r0)
            android.content.Context r0 = (android.content.Context) r0
            android.content.res.Resources r0 = r0.getResources()
            android.content.res.Configuration r0 = r0.getConfiguration()
            float r0 = r0.fontScale
            X2.s$a r2 = X2.s.a.f25535a
            X2.s r2 = p135g3.B.c(r2)
            float r6 = p302oc.b.f67341j
            X2.s r2 = p135g3.t.b(r2, r6)
            X2.s r2 = G4.L.b(r2, r8)
            uc.x r12 = new uc.x
            r20 = r0
            r21 = r1
            r15 = r3
            r22 = r4
            r16 = r7
            r17 = r9
            r18 = r10
            r12.<init>(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            r0 = 903119143(0x35d48127, float:1.5832819E-6)
            r1 = 1
            H0.h r4 = H0.i.c(r0, r1, r12, r5)
            r1 = r2
            r2 = 0
            r3 = 2
            r6 = 3072(0xc00, float:4.305E-42)
            r7 = 2
            p135g3.y.a(r1, r2, r3, r4, r5, r6, r7)
            r6 = r19
        L110:
            z0.S0 r13 = r5.a0()
            if (r13 == 0) goto L12f
            uc.l r0 = new uc.l
            r1 = r23
            r2 = r24
            r3 = r25
            r4 = r26
            r5 = r27
            r7 = r29
            r9 = r31
            r10 = r32
            r12 = r35
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r13.f85921d = r0
        L12f:
            return
    }

    public static final void e(java.util.ArrayList r16, java.lang.String r17, p506z0.InterfaceC6988n r18, int r19, int r20) {
            r0 = r16
            r1 = r19
            r2 = r20
            r3 = 1937680445(0x737ea83d, float:2.017602E31)
            r4 = r18
            z0.q r11 = r4.i(r3)
            boolean r3 = r11.C(r0)
            if (r3 == 0) goto L18
            r3 = 32
            goto L1a
        L18:
            r3 = 16
        L1a:
            r3 = r3 | r1
            r4 = r2 & 4
            if (r4 == 0) goto L24
            r3 = r3 | 384(0x180, float:5.38E-43)
            r5 = r17
            goto L32
        L24:
            r5 = r17
            boolean r6 = r11.O(r5)
            if (r6 == 0) goto L2f
            r6 = 256(0x100, float:3.59E-43)
            goto L31
        L2f:
            r6 = 128(0x80, float:1.8E-43)
        L31:
            r3 = r3 | r6
        L32:
            r6 = r3 & 147(0x93, float:2.06E-43)
            r7 = 146(0x92, float:2.05E-43)
            if (r6 != r7) goto L45
            boolean r6 = r11.j()
            if (r6 != 0) goto L3f
            goto L45
        L3f:
            r11.I()
            r14 = r5
            goto L144
        L45:
            r6 = 0
            if (r4 == 0) goto L4a
            r14 = r6
            goto L4b
        L4a:
            r14 = r5
        L4b:
            uc.H$a r4 = p421uc.H.Companion
            r4.getClass()
            r4 = 896791545(0x3573f3f9, float:9.087958E-7)
            r11.P(r4)
            z0.E1 r4 = X2.j.f25516a
            java.lang.Object r5 = r11.y(r4)
            O1.h r5 = (O1.h) r5
            long r7 = r5.f14399a
            float r5 = O1.h.c(r7)
            float r9 = p421uc.H.n()
            int r5 = O1.f.a(r5, r9)
            if (r5 < 0) goto L8d
            float r5 = O1.h.b(r7)
            float r9 = p421uc.H.e()
            int r5 = O1.f.a(r5, r9)
            if (r5 < 0) goto L8d
            float r5 = O1.h.b(r7)
            float r9 = p421uc.H.a()
            int r5 = O1.f.a(r5, r9)
            if (r5 > 0) goto L8d
            uc.H r5 = p421uc.H.HORIZONTAL
            goto Lae
        L8d:
            float r5 = O1.h.c(r7)
            float r9 = p421uc.H.o()
            int r5 = O1.f.a(r5, r9)
            if (r5 < 0) goto Lac
            float r5 = O1.h.b(r7)
            float r7 = p421uc.H.g()
            int r5 = O1.f.a(r5, r7)
            if (r5 < 0) goto Lac
            uc.H r5 = p421uc.H.VERTICAL
            goto Lae
        Lac:
            uc.H r5 = p421uc.H.VERTICAL
        Lae:
            r15 = 0
            r11.Y(r15)
            mc.O r7 = p263mc.O.f65263a
            r7.getClass()
            Qj.l0 r7 = p263mc.O.f65274m
            z0.t0 r7 = C4.f.c(r7, r11)
            r8 = -100155340(0xfffffffffa07c034, float:-1.762146E35)
            r11.P(r8)
            uc.H r8 = p421uc.H.VERTICAL
            r9 = 1
            if (r5 != r8) goto Lec
            if (r14 == 0) goto Ld6
            java.lang.Object r8 = r7.getValue()
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto Lec
        Ld6:
            java.lang.Object r4 = r11.y(r4)
            O1.h r4 = (O1.h) r4
            long r12 = r4.f14399a
            float r4 = O1.h.b(r12)
            float r8 = p302oc.b.f67327W
            int r4 = O1.f.a(r4, r8)
            if (r4 > 0) goto Lec
            r4 = r9
            goto Led
        Lec:
            r4 = r15
        Led:
            r11.Y(r15)
            if (r4 == 0) goto L113
            r4 = 1190371951(0x46f3a26f, float:31185.217)
            r11.P(r4)
            java.lang.Object r4 = r7.getValue()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L105
            goto L106
        L105:
            r6 = r14
        L106:
            int r3 = r3 >> 3
            r3 = r3 & 14
            r3 = r3 | 48
            f(r0, r6, r11, r3)
            r11.Y(r15)
            goto L144
        L113:
            r3 = 1190612604(0x46f74e7c, float:31655.242)
            r11.P(r3)
            java.lang.Object r3 = r7.getValue()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L126
            goto L127
        L126:
            r6 = r14
        L127:
            uc.y r3 = new uc.y
            r3.<init>(r14, r5, r0, r7)
            r4 = 564138718(0x21a012de, float:1.0847016E-18)
            H0.h r10 = H0.i.c(r4, r9, r3, r11)
            r7 = 0
            r8 = 0
            r4 = 1
            r5 = 0
            r9 = r6
            r6 = 0
            r12 = 1573254(0x180186, float:2.204598E-39)
            r13 = 26
            p322pc.C5708l.a(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r11.Y(r15)
        L144:
            z0.S0 r3 = r11.a0()
            if (r3 == 0) goto L151
            la.r r4 = new la.r
            r4.<init>(r0, r14, r1, r2)
            r3.f85921d = r4
        L151:
            return
    }

    public static final void f(java.util.ArrayList r11, java.lang.String r12, p506z0.InterfaceC6988n r13, int r14) {
            r0 = -1374174654(0xffffffffae17c242, float:-3.450596E-11)
            z0.q r8 = r13.i(r0)
            r13 = r14 & 6
            if (r13 != 0) goto L16
            boolean r13 = r8.C(r11)
            if (r13 == 0) goto L13
            r13 = 4
            goto L14
        L13:
            r13 = 2
        L14:
            r13 = r13 | r14
            goto L17
        L16:
            r13 = r14
        L17:
            r0 = r14 & 48
            r1 = 1
            if (r0 != 0) goto L28
            boolean r0 = r8.c(r1)
            if (r0 == 0) goto L25
            r0 = 32
            goto L27
        L25:
            r0 = 16
        L27:
            r13 = r13 | r0
        L28:
            r0 = r14 & 384(0x180, float:5.38E-43)
            if (r0 != 0) goto L38
            boolean r0 = r8.O(r12)
            if (r0 == 0) goto L35
            r0 = 256(0x100, float:3.59E-43)
            goto L37
        L35:
            r0 = 128(0x80, float:1.8E-43)
        L37:
            r13 = r13 | r0
        L38:
            r0 = r13 & 147(0x93, float:2.06E-43)
            r2 = 146(0x92, float:2.05E-43)
            if (r0 != r2) goto L4a
            boolean r0 = r8.j()
            if (r0 != 0) goto L45
            goto L4a
        L45:
            r8.I()
            r6 = r12
            goto L8f
        L4a:
            z0.E1 r0 = X2.j.f25517b
            java.lang.Object r0 = r8.y(r0)
            android.content.Context r0 = (android.content.Context) r0
            mc.O r2 = p263mc.O.f65263a
            r2.getClass()
            Qj.l0 r2 = p263mc.O.f65274m
            z0.t0 r2 = C4.f.c(r2, r8)
            Qj.l0 r3 = p263mc.O.f65273k
            z0.t0 r3 = C4.f.c(r3, r8)
            r4 = 2132017659(0x7f1401fb, float:1.9673603E38)
            java.lang.String r4 = r0.getString(r4)
            uc.z r5 = new uc.z
            r5.<init>(r0, r11, r2, r3)
            r0 = 983099079(0x3a98e6c7, float:0.0011665457)
            r2 = 1
            H0.h r7 = H0.i.c(r0, r2, r5, r8)
            int r0 = r13 >> 3
            r0 = r0 & 14
            r2 = 1572864(0x180000, float:2.204052E-39)
            r0 = r0 | r2
            int r13 = r13 << 9
            r2 = 458752(0x70000, float:6.42848E-40)
            r13 = r13 & r2
            r9 = r0 | r13
            r2 = r4
            r4 = 0
            r5 = 0
            r3 = 0
            r10 = 28
            r6 = r12
            p322pc.C5708l.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
        L8f:
            z0.S0 r12 = r8.a0()
            if (r12 == 0) goto L9c
            uc.j r13 = new uc.j
            r13.<init>(r14, r6, r11)
            r12.f85921d = r13
        L9c:
            return
    }

    public static final void g(android.graphics.Bitmap r24, int r25, java.lang.String r26, java.lang.String r27, java.lang.String r28, p005a3.m r29, boolean r30, Y2.e r31, boolean r32, p506z0.InterfaceC6988n r33, int r34) {
            r6 = r29
            r9 = r32
            r10 = r34
            float r0 = p302oc.b.f67331a
            r0 = -1216120570(0xffffffffb7837906, float:-1.5672773E-5)
            r1 = r33
            z0.q r15 = r1.i(r0)
            r1 = r24
            boolean r0 = r15.C(r1)
            if (r0 == 0) goto L1b
            r0 = 4
            goto L1c
        L1b:
            r0 = 2
        L1c:
            r0 = r0 | r10
            r2 = r10 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L32
            r2 = r25
            boolean r3 = r15.e(r2)
            if (r3 == 0) goto L2c
            r3 = 256(0x100, float:3.59E-43)
            goto L2e
        L2c:
            r3 = 128(0x80, float:1.8E-43)
        L2e:
            r0 = r0 | r3
        L2f:
            r3 = r26
            goto L35
        L32:
            r2 = r25
            goto L2f
        L35:
            boolean r4 = r15.O(r3)
            if (r4 == 0) goto L3e
            r4 = 2048(0x800, float:2.87E-42)
            goto L40
        L3e:
            r4 = 1024(0x400, float:1.435E-42)
        L40:
            r0 = r0 | r4
            r4 = r27
            boolean r5 = r15.O(r4)
            if (r5 == 0) goto L4c
            r5 = 16384(0x4000, float:2.2959E-41)
            goto L4e
        L4c:
            r5 = 8192(0x2000, float:1.148E-41)
        L4e:
            r0 = r0 | r5
            r5 = r28
            boolean r7 = r15.O(r5)
            if (r7 == 0) goto L5a
            r7 = 131072(0x20000, float:1.83671E-40)
            goto L5c
        L5a:
            r7 = 65536(0x10000, float:9.1835E-41)
        L5c:
            r0 = r0 | r7
            boolean r7 = r15.C(r6)
            if (r7 == 0) goto L66
            r7 = 1048576(0x100000, float:1.469368E-39)
            goto L68
        L66:
            r7 = 524288(0x80000, float:7.34684E-40)
        L68:
            r0 = r0 | r7
            r7 = 12582912(0xc00000, float:1.7632415E-38)
            r7 = r7 & r10
            if (r7 != 0) goto L7f
            r7 = r30
            boolean r8 = r15.c(r7)
            if (r8 == 0) goto L79
            r8 = 8388608(0x800000, float:1.1754944E-38)
            goto L7b
        L79:
            r8 = 4194304(0x400000, float:5.877472E-39)
        L7b:
            r0 = r0 | r8
        L7c:
            r8 = r31
            goto L82
        L7f:
            r7 = r30
            goto L7c
        L82:
            boolean r11 = r15.C(r8)
            if (r11 == 0) goto L8b
            r11 = 67108864(0x4000000, float:1.5046328E-36)
            goto L8d
        L8b:
            r11 = 33554432(0x2000000, float:9.403955E-38)
        L8d:
            r0 = r0 | r11
            boolean r11 = r15.c(r9)
            if (r11 == 0) goto L97
            r11 = 536870912(0x20000000, float:1.0842022E-19)
            goto L99
        L97:
            r11 = 268435456(0x10000000, float:2.524355E-29)
        L99:
            r0 = r0 | r11
            r11 = 306783379(0x12492493, float:6.34695E-28)
            r0 = r0 & r11
            r11 = 306783378(0x12492492, float:6.3469493E-28)
            if (r0 != r11) goto Lae
            boolean r0 = r15.j()
            if (r0 != 0) goto Laa
            goto Lae
        Laa:
            r15.I()
            goto Leb
        Lae:
            if (r9 == 0) goto Lb3
            float r0 = p302oc.b.f67351u
            goto Lb5
        Lb3:
            float r0 = p302oc.b.f67341j
        Lb5:
            X2.s$a r11 = X2.s.a.f25535a
            X2.s r11 = p135g3.B.c(r11)
            float r12 = p302oc.b.f67341j
            X2.s r0 = p135g3.t.c(r11, r12, r12, r12, r0)
            X2.s r11 = G4.L.b(r0, r6)
            uc.C r16 = new uc.C
            r17 = r1
            r18 = r2
            r20 = r3
            r21 = r4
            r19 = r5
            r22 = r7
            r23 = r8
            r16.<init>(r17, r18, r19, r20, r21, r22, r23)
            r0 = r16
            r1 = -406324656(0xffffffffe7c7fa50, float:-1.8887368E24)
            r2 = 1
            H0.h r14 = H0.i.c(r1, r2, r0, r15)
            r12 = 2
            r13 = 0
            r16 = 3072(0xc00, float:4.305E-42)
            r17 = 4
            p135g3.j.a(r11, r12, r13, r14, r15, r16, r17)
        Leb:
            z0.S0 r11 = r15.a0()
            if (r11 == 0) goto L106
            uc.k r0 = new uc.k
            r1 = r24
            r2 = r25
            r3 = r26
            r4 = r27
            r5 = r28
            r7 = r30
            r8 = r31
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r11.f85921d = r0
        L106:
            return
    }

    public static final void h(java.util.ArrayList r17, boolean r18, boolean r19, p506z0.InterfaceC6988n r20, int r21) {
            r10 = r17
            r6 = r18
            r7 = r19
            r11 = r21
            r0 = -426602372(0xffffffffe692907c, float:-3.460654E23)
            r1 = r20
            z0.q r12 = r1.i(r0)
            boolean r0 = r12.C(r10)
            r1 = 2
            if (r0 == 0) goto L1a
            r0 = 4
            goto L1b
        L1a:
            r0 = r1
        L1b:
            r0 = r0 | r11
            boolean r2 = r12.c(r6)
            if (r2 == 0) goto L25
            r2 = 32
            goto L27
        L25:
            r2 = 16
        L27:
            r0 = r0 | r2
            boolean r2 = r12.c(r7)
            if (r2 == 0) goto L31
            r2 = 256(0x100, float:3.59E-43)
            goto L33
        L31:
            r2 = 128(0x80, float:1.8E-43)
        L33:
            r0 = r0 | r2
            r0 = r0 & 147(0x93, float:2.06E-43)
            r2 = 146(0x92, float:2.05E-43)
            if (r0 != r2) goto L49
            boolean r0 = r12.j()
            if (r0 != 0) goto L41
            goto L49
        L41:
            r12.I()
            r0 = r6
            r8 = r7
            r5 = r12
            goto L123
        L49:
            z0.E1 r0 = X2.j.f25517b
            java.lang.Object r2 = r12.y(r0)
            r3 = r2
            android.content.Context r3 = (android.content.Context) r3
            mc.O r2 = p263mc.O.f65263a
            r2.getClass()
            Qj.l0 r2 = p263mc.O.f65274m
            z0.t0 r8 = C4.f.c(r2, r12)
            Qj.l0 r2 = p263mc.O.f65273k
            z0.t0 r9 = C4.f.c(r2, r12)
            java.lang.Object r0 = r12.y(r0)
            android.content.Context r0 = (android.content.Context) r0
            android.content.res.Resources r0 = r0.getResources()
            android.content.res.Configuration r0 = r0.getConfiguration()
            float r0 = r0.fontScale
            z0.E1 r2 = X2.j.f25516a
            java.lang.Object r4 = r12.y(r2)
            O1.h r4 = (O1.h) r4
            long r4 = r4.f14399a
            float r4 = O1.h.b(r4)
            float r5 = p302oc.b.f67341j
            float r1 = (float) r1
            float r5 = r5 * r1
            float r4 = r4 - r5
            java.lang.Object r1 = r8.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            r5 = 0
            if (r1 == 0) goto L9c
            java.lang.Object r1 = r9.getValue()
            mc.O$d r1 = (mc.O.d) r1
            java.lang.String r1 = r1.f65288e
            goto Laa
        L9c:
            if (r10 == 0) goto La9
            java.lang.Object r1 = p042bi.v.d0(r10)
            mc.H r1 = (p263mc.H) r1
            if (r1 == 0) goto La9
            java.lang.String r1 = r1.f65233c
            goto Laa
        La9:
            r1 = r5
        Laa:
            double r13 = (double) r0
            r15 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r0 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r0 <= 0) goto Lb4
            float r0 = p302oc.b.f67324T
            goto Lb6
        Lb4:
            float r0 = p302oc.b.f67323S
        Lb6:
            int r13 = O1.f.a(r4, r0)
            if (r13 >= 0) goto Lbd
            goto Lbe
        Lbd:
            r4 = r0
        Lbe:
            if (r10 == 0) goto Lc7
            java.lang.Object r0 = p042bi.v.d0(r10)
            r5 = r0
            mc.H r5 = (p263mc.H) r5
        Lc7:
            java.lang.Object r0 = r8.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto Ldb
            if (r5 != 0) goto Ld6
            goto Ldb
        Ld6:
            int r0 = p322pc.I.d(r5)
            goto Lde
        Ldb:
            r0 = 2131232650(0x7f08078a, float:1.8081415E38)
        Lde:
            r13 = 0
            android.graphics.Bitmap r1 = k(r1, r0, r4, r12, r13)
            r0 = 1119282361(0x42b6e4b9, float:91.446724)
            r12.P(r0)
            if (r6 != 0) goto L103
            java.lang.Object r0 = r12.y(r2)
            O1.h r0 = (O1.h) r0
            long r14 = r0.f14399a
            float r0 = O1.h.b(r14)
            float r2 = p302oc.b.f67327W
            int r0 = O1.f.a(r0, r2)
            if (r0 <= 0) goto L103
            r2 = r4
            r4 = r5
            r5 = 1
            goto L106
        L103:
            r2 = r4
            r4 = r5
            r5 = r13
        L106:
            r12.Y(r13)
            uc.E r0 = new uc.E
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r1 = r0
            r0 = r6
            r8 = r7
            r2 = 542745542(0x2059a3c6, float:1.8434803E-19)
            r3 = 1
            H0.h r4 = H0.i.c(r2, r3, r1, r12)
            r2 = 0
            r3 = 0
            r1 = 0
            r6 = 3072(0xc00, float:4.305E-42)
            r7 = 7
            r5 = r12
            p135g3.j.a(r1, r2, r3, r4, r5, r6, r7)
        L123:
            z0.S0 r1 = r5.a0()
            if (r1 == 0) goto L130
            uc.h r2 = new uc.h
            r2.<init>(r10, r0, r8, r11)
            r1.f85921d = r2
        L130:
            return
    }

    public static final java.lang.String i(p263mc.H r1) {
            boolean r0 = r1.f65235e
            java.lang.String r1 = r1.f65232b
            if (r0 == 0) goto L19
            mc.O r0 = p263mc.O.f65263a
            r0.getClass()
            android.text.SpannableString r0 = p263mc.O.b(r1)
            if (r0 == 0) goto L19
            java.lang.String r0 = r0.toString()
            if (r0 != 0) goto L18
            goto L19
        L18:
            return r0
        L19:
            return r1
    }

    public static final java.util.List j(java.util.ArrayList r1, boolean r2, java.lang.String r3) {
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L7
            goto L20
        L7:
            r0 = 1
            if (r2 == 0) goto L21
            java.lang.Object r2 = p042bi.v.d0(r1)
            mc.H r2 = (p263mc.H) r2
            if (r2 == 0) goto L15
            java.lang.String r2 = r2.f65231a
            goto L16
        L15:
            r2 = 0
        L16:
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 == 0) goto L20
            java.util.List r1 = p042bi.v.V(r1, r0)
        L20:
            return r1
        L21:
            java.util.List r1 = p042bi.v.V(r1, r0)
            return r1
    }

    public static final android.graphics.Bitmap k(java.lang.String r11, int r12, float r13, p506z0.InterfaceC6988n r14, int r15) {
            r0 = -922616489(0xffffffffc901fd57, float:-532437.44)
            r14.P(r0)
            z0.E1 r0 = X2.j.f25517b
            java.lang.Object r0 = r14.y(r0)
            r3 = r0
            android.content.Context r3 = (android.content.Context) r3
            float r5 = p302oc.b.a(r13)
            r0 = 483929401(0x1cd82d39, float:1.4305371E-21)
            r14.P(r0)
            java.lang.Object r0 = r14.A()
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r1) goto L29
            r0 = 0
            z0.C0 r0 = C4.f.h(r0)
            r14.t(r0)
        L29:
            r7 = r0
            z0.t0 r7 = (p506z0.InterfaceC7000t0) r7
            r14.J()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r12)
            O1.f r9 = new O1.f
            r9.<init>(r13)
            r2 = 483932802(0x1cd83a82, float:1.4308805E-21)
            r14.P(r2)
            boolean r2 = r14.O(r11)
            r4 = 0
            r6 = 1
            boolean r8 = r14.C(r3)
            r2 = r2 | r8
            r8 = r15 & 896(0x380, float:1.256E-42)
            r8 = r8 ^ 384(0x180, float:5.38E-43)
            r10 = 256(0x100, float:3.59E-43)
            if (r8 <= r10) goto L57
            boolean r8 = r14.d(r13)
            if (r8 != 0) goto L5b
        L57:
            r15 = r15 & 384(0x180, float:5.38E-43)
            if (r15 != r10) goto L5c
        L5b:
            r4 = r6
        L5c:
            r15 = r2 | r4
            boolean r2 = r14.d(r5)
            r15 = r15 | r2
            boolean r2 = r14.e(r12)
            r15 = r15 | r2
            java.lang.Object r2 = r14.A()
            if (r15 != 0) goto L74
            if (r2 != r1) goto L71
            goto L74
        L71:
            r1 = r2
            r2 = r11
            goto L80
        L74:
            uc.F r1 = new uc.F
            r8 = 0
            r2 = r11
            r6 = r12
            r4 = r13
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            r14.t(r1)
        L80:
            oi.p r1 = (p308oi.p) r1
            r14.J()
            p506z0.V.e(r2, r0, r9, r1, r14)
            java.lang.Object r11 = r7.getValue()
            android.graphics.Bitmap r11 = (android.graphics.Bitmap) r11
            r14.J()
            return r11
    }
}
