package p456wa;

/* JADX INFO: renamed from: wa.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6703v {
    public static final void a(int r27, O0.i.a r28, java.lang.String r29, p506z0.InterfaceC6988n r30) {
            r0 = r27
            r1 = r29
            r2 = 6
            r3 = 1952036543(0x7459b6bf, float:6.8996274E31)
            r4 = r30
            z0.q r3 = r4.i(r3)
            r4 = r0 | 6
            boolean r5 = r3.O(r1)
            if (r5 == 0) goto L19
            r5 = 32
            goto L1b
        L19:
            r5 = 16
        L1b:
            r4 = r4 | r5
            r4 = r4 & 19
            r5 = 18
            if (r4 != r5) goto L31
            boolean r4 = r3.j()
            if (r4 != 0) goto L29
            goto L31
        L29:
            r3.I()
            r2 = r28
            r22 = r3
            goto L8c
        L31:
            O0.i$a r5 = O0.i.a.f14365a
            float r6 = p456wa.C6704w.f82189c
            r10 = 8
            r9 = 0
            r7 = r6
            r8 = r6
            O0.i r4 = S.O0.j(r5, r6, r7, r8, r9, r10)
            r26 = r5
            int r5 = p507z1.C7015c.f86345e
            java.lang.String r5 = com.apple.android.music.replayinapp.q.c(r1, r3)
            r6 = 0
            z1.c r2 = p507z1.C7026n.a(r5, r6, r2)
            z0.E1 r5 = Rb.n.f17010e
            java.lang.Object r5 = r3.y(r5)
            bc.g r5 = (p036bc.g) r5
            g8.a r5 = r5.f35706i
            z1.X r21 = r5.d(r3)
            z0.E1 r5 = Rb.n.f17009d
            java.lang.Object r5 = r3.y(r5)
            bc.a r5 = (p036bc.a) r5
            long r5 = r5.f35667z
            r7 = 1060320051(0x3f333333, float:0.7)
            long r6 = V0.C2558y.b(r5, r7)
            r20 = 0
            r23 = 0
            r8 = 0
            r10 = 0
            r12 = 0
            r13 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r24 = 0
            r25 = 262136(0x3fff8, float:3.67331E-40)
            r22 = r3
            r5 = r4
            r4 = r2
            p446w0.S5.c(r4, r5, r6, r8, r10, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            r2 = r26
        L8c:
            z0.S0 r3 = r22.a0()
            if (r3 == 0) goto L9a
            Sb.a2 r4 = new Sb.a2
            r5 = 4
            r4.<init>(r0, r5, r2, r1)
            r3.f85921d = r4
        L9a:
            return
    }

    public static final void b(O0.i r29, com.apple.android.music.mediaapi.models.MusicSummaries r30, p308oi.l<? super com.apple.android.music.mediaapi.models.MediaEntity, kotlin.Unit> r31, p506z0.InterfaceC6988n r32, int r33) {
            r2 = r30
            r3 = r31
            r0 = 331684098(0x13c51902, float:4.975445E-27)
            r1 = r32
            z0.q r8 = r1.i(r0)
            r1 = r29
            boolean r0 = r8.O(r1)
            r4 = 2
            if (r0 == 0) goto L18
            r0 = 4
            goto L19
        L18:
            r0 = r4
        L19:
            r0 = r33 | r0
            boolean r5 = r8.C(r2)
            if (r5 == 0) goto L24
            r5 = 32
            goto L26
        L24:
            r5 = 16
        L26:
            r0 = r0 | r5
            boolean r5 = r8.C(r3)
            r6 = 256(0x100, float:3.59E-43)
            if (r5 == 0) goto L31
            r5 = r6
            goto L33
        L31:
            r5 = 128(0x80, float:1.8E-43)
        L33:
            r0 = r0 | r5
            r5 = r0 & 147(0x93, float:2.06E-43)
            r7 = 146(0x92, float:2.05E-43)
            if (r5 != r7) goto L46
            boolean r5 = r8.j()
            if (r5 != 0) goto L41
            goto L46
        L41:
            r8.I()
            goto L233
        L46:
            com.apple.android.music.mediaapi.models.internals.Attributes r5 = r2.getAttributes()
            r7 = 0
            if (r5 == 0) goto L54
            java.lang.Integer r5 = r5.getYear()
            r20 = r5
            goto L56
        L54:
            r20 = r7
        L56:
            java.lang.String r5 = r2.getType()
            com.apple.android.music.mediaapi.models.Type r9 = com.apple.android.music.mediaapi.models.Type.SONG_PERIOD_SUMMARIES
            java.lang.String r9 = r9.getType()
            boolean r5 = kotlin.jvm.internal.l.c(r5, r9)
            r15 = 0
            if (r5 == 0) goto L95
            r5 = -1558676449(0xffffffffa3187c1f, float:-8.26622E-18)
            r8.P(r5)
            com.apple.android.music.mediaapi.models.internals.Attributes r5 = r2.getAttributes()
            if (r5 == 0) goto L78
            java.lang.Integer r5 = r5.getPlayCount()
            goto L79
        L78:
            r5 = r7
        L79:
            if (r5 != 0) goto L7c
            goto L8f
        L7c:
            int r5 = r5.intValue()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r5)
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            r9 = 2131886111(0x7f12001f, float:1.9406792E38)
            java.lang.String r7 = O1.q.q(r9, r5, r7, r8)
        L8f:
            r8.Y(r15)
        L92:
            r21 = r7
            goto Lc1
        L95:
            r5 = -1558499470(0xffffffffa31b2f72, float:-8.412614E-18)
            r8.P(r5)
            com.apple.android.music.mediaapi.models.internals.Attributes r5 = r2.getAttributes()
            if (r5 == 0) goto La6
            java.lang.Integer r5 = r5.getListenTimeInMinutes()
            goto La7
        La6:
            r5 = r7
        La7:
            if (r5 != 0) goto Laa
            goto Lbd
        Laa:
            int r5 = r5.intValue()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r5)
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            r9 = 2131886099(0x7f120013, float:1.9406767E38)
            java.lang.String r7 = O1.q.q(r9, r5, r7, r8)
        Lbd:
            r8.Y(r15)
            goto L92
        Lc1:
            com.apple.android.music.mediaapi.models.MediaEntity r5 = r2.unwrapEntity()
            java.lang.String r22 = r5.getTitle()
            float r11 = p456wa.C6704w.f82190d
            r12 = 0
            r13 = 0
            r10 = 0
            r14 = 13
            r9 = r1
            O0.i r23 = S.O0.j(r9, r10, r11, r12, r13, r14)
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r2.unwrapEntity()
            java.lang.String r1 = r1.getId()
            r5 = 1
            if (r1 == 0) goto Le3
            r24 = r5
            goto Le5
        Le3:
            r24 = r15
        Le5:
            r1 = 503929213(0x1e09597d, float:7.271225E-21)
            r8.P(r1)
            r0 = r0 & 896(0x380, float:1.256E-42)
            if (r0 != r6) goto Lf1
            r0 = r5
            goto Lf2
        Lf1:
            r0 = r15
        Lf2:
            boolean r1 = r8.C(r2)
            r0 = r0 | r1
            java.lang.Object r1 = r8.A()
            if (r0 != 0) goto L101
            z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r0) goto L10a
        L101:
            Ba.u r1 = new Ba.u
            r0 = 4
            r1.<init>(r3, r0, r2)
            r8.t(r1)
        L10a:
            r27 = r1
            oi.a r27 = (p308oi.a) r27
            r8.Y(r15)
            r25 = 0
            r26 = 0
            r28 = 14
            O0.i r0 = K.U.c(r23, r24, r25, r26, r27, r28)
            O0.e$b r1 = O0.c.a.f14349k
            S.e$k r6 = S.C2057e.f18731a
            r7 = 48
            S.a1 r1 = S.Y0.a(r6, r1, r8, r7)
            long r6 = r8.f86140T
            int r6 = java.lang.Long.hashCode(r6)
            z0.J0 r7 = r8.T()
            O0.i r0 = O0.h.c(r0, r8)
            o1.g$a r9 = p291o1.InterfaceC5563g.f66765I
            r9.getClass()
            o1.E$a r9 = p291o1.InterfaceC5563g.a.f66767b
            r8.G()
            boolean r10 = r8.f86139S
            if (r10 == 0) goto L145
            r8.H(r9)
            goto L148
        L145:
            r8.r()
        L148:
            o1.g$a$c r9 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r1, r9, r8)
            o1.g$a$e r1 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r7, r1, r8)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r6)
            o1.g$a$b r6 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r8, r1, r6)
            o1.g$a$a r1 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r8, r1)
            o1.g$a$d r1 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r0, r1, r8)
            r0 = -154937750(0xfffffffff6c3d66a, float:-1.9860288E33)
            r8.P(r0)
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r2.unwrapEntity()
            java.lang.String r0 = r0.getType()
            com.apple.android.music.mediaapi.models.Type r1 = com.apple.android.music.mediaapi.models.Type.ARTISTS
            java.lang.String r1 = r1.getType()
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L182
            a0.g r0 = p003a0.h.f28635a
            goto L18c
        L182:
            z0.E1 r0 = Rb.n.f17011f
            java.lang.Object r0 = r8.y(r0)
            bc.f r0 = (p036bc.f) r0
            a0.g r0 = r0.f35681f
        L18c:
            r8.Y(r15)
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r2.unwrapEntity()
            java.lang.String r1 = r1.getArtworkBGColor()
            int r1 = com.apple.android.music.utils.F.o(r1)
            long r6 = F3.m.c(r1)
            O0.i$a r9 = O0.i.a.f14365a
            float r10 = p456wa.C6704w.f82189c
            r12 = 0
            r13 = 0
            r11 = 0
            r14 = 14
            O0.i r1 = S.O0.j(r9, r10, r11, r12, r13, r14)
            float r11 = p456wa.C6704w.f82191e
            O0.i r1 = S.C2062f1.k(r1, r11)
            com.apple.android.music.mediaapi.models.MediaEntity r11 = r2.unwrapEntity()
            java.lang.String r11 = r11.getImageUrl()
            j7.a r12 = p199j7.a.SPECIFIC_RECTANGLE
            java.lang.String r12 = r12.a()
            r13 = r5
            r5 = r11
            V0.y r11 = new V0.y
            r11.<init>(r6)
            r6 = r15
            r15 = 0
            r17 = 199686(0x30c06, float:2.7982E-40)
            r7 = r6
            r6 = 0
            r14 = r7
            r7 = 1065353216(0x3f800000, float:1.0)
            r16 = r9
            r9 = 0
            r18 = r10
            r10 = r12
            r12 = 0
            r19 = r13
            r13 = 0
            r23 = r14
            r14 = 0
            r24 = r18
            r18 = 0
            r25 = r19
            r19 = 3844(0xf04, float:5.387E-42)
            r2 = r8
            r8 = r0
            r0 = r4
            r4 = r1
            r1 = r16
            r16 = r2
            r2 = r24
            Sb.G1.a(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r8 = r16
            r4 = -154913553(0xfffffffff6c434ef, float:-1.989773E33)
            r8.P(r4)
            if (r20 == 0) goto L22b
            if (r22 == 0) goto L22b
            if (r21 == 0) goto L22b
            r4 = 0
            O0.i r0 = S.O0.h(r1, r2, r4, r0)
            r1 = 1065353216(0x3f800000, float:1.0)
            double r4 = (double) r1
            r6 = 0
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 <= 0) goto L210
            goto L215
        L210:
            java.lang.String r2 = "invalid weight; must be greater than zero"
            T.a.a(r2)
        L215:
            S.x0 r2 = new S.x0
            r13 = 1
            r2.<init>(r1, r13)
            O0.i r4 = r0.d1(r2)
            java.lang.String r5 = r20.toString()
            r9 = 0
            r7 = r21
            r6 = r22
            e(r4, r5, r6, r7, r8, r9)
        L22b:
            r14 = 0
            r8.Y(r14)
            r13 = 1
            r8.Y(r13)
        L233:
            z0.S0 r6 = r8.a0()
            if (r6 == 0) goto L247
            Ua.V r0 = new Ua.V
            r5 = 2
            r1 = r29
            r2 = r30
            r4 = r33
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f85921d = r0
        L247:
            return
    }

    public static final void c(java.lang.String r17, java.lang.String r18, com.apple.android.music.mediaapi.models.MusicSummaries r19, com.apple.android.music.mediaapi.models.MusicSummaries r20, int r21, java.util.List r22, java.util.List r23, p308oi.l r24, p308oi.a r25, p506z0.InterfaceC6988n r26, int r27) {
            r0 = 1209036186(0x48106d9a, float:147894.4)
            r1 = r26
            z0.q r5 = r1.i(r0)
            r9 = r17
            boolean r0 = r5.O(r9)
            if (r0 == 0) goto L13
            r0 = 4
            goto L14
        L13:
            r0 = 2
        L14:
            r0 = r27 | r0
            r8 = r18
            boolean r1 = r5.O(r8)
            if (r1 == 0) goto L21
            r1 = 32
            goto L23
        L21:
            r1 = 16
        L23:
            r0 = r0 | r1
            r10 = r19
            boolean r1 = r5.C(r10)
            if (r1 == 0) goto L2f
            r1 = 256(0x100, float:3.59E-43)
            goto L31
        L2f:
            r1 = 128(0x80, float:1.8E-43)
        L31:
            r0 = r0 | r1
            r13 = r20
            boolean r1 = r5.C(r13)
            if (r1 == 0) goto L3d
            r1 = 2048(0x800, float:2.87E-42)
            goto L3f
        L3d:
            r1 = 1024(0x400, float:1.435E-42)
        L3f:
            r0 = r0 | r1
            r11 = r21
            boolean r1 = r5.e(r11)
            if (r1 == 0) goto L4b
            r1 = 16384(0x4000, float:2.2959E-41)
            goto L4d
        L4b:
            r1 = 8192(0x2000, float:1.148E-41)
        L4d:
            r0 = r0 | r1
            r12 = r22
            boolean r1 = r5.C(r12)
            if (r1 == 0) goto L59
            r1 = 131072(0x20000, float:1.83671E-40)
            goto L5b
        L59:
            r1 = 65536(0x10000, float:9.1835E-41)
        L5b:
            r0 = r0 | r1
            r14 = r23
            boolean r1 = r5.C(r14)
            if (r1 == 0) goto L67
            r1 = 1048576(0x100000, float:1.469368E-39)
            goto L69
        L67:
            r1 = 524288(0x80000, float:7.34684E-40)
        L69:
            r0 = r0 | r1
            r15 = r24
            boolean r1 = r5.C(r15)
            if (r1 == 0) goto L75
            r1 = 8388608(0x800000, float:1.1754944E-38)
            goto L77
        L75:
            r1 = 4194304(0x400000, float:5.877472E-39)
        L77:
            r0 = r0 | r1
            r1 = r25
            boolean r2 = r5.C(r1)
            if (r2 == 0) goto L83
            r2 = 67108864(0x4000000, float:1.5046328E-36)
            goto L85
        L83:
            r2 = 33554432(0x2000000, float:9.403955E-38)
        L85:
            r0 = r0 | r2
            r2 = 38347923(0x2492493, float:1.4777644E-37)
            r0 = r0 & r2
            r2 = 38347922(0x2492492, float:1.4777643E-37)
            if (r0 != r2) goto L9b
            boolean r0 = r5.j()
            if (r0 != 0) goto L96
            goto L9b
        L96:
            r5.I()
            goto L10c
        L9b:
            O0.i$a r0 = O0.i.a.f14365a
            z0.E1 r2 = Rb.n.f17008c
            java.lang.Object r2 = r5.y(r2)
            bc.l r2 = (p036bc.l) r2
            float r2 = r2.f35826k
            r3 = 0
            O0.i r0 = S.J0.a(r0, r2, r3)
            r2 = 1514245411(0x5a418d23, float:1.3619963E16)
            r5.P(r2)
            java.lang.Object r2 = r5.A()
            z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r4) goto Lc4
            I.a1 r2 = new I.a1
            r4 = 8
            r2.<init>(r4)
            r5.t(r2)
        Lc4:
            oi.l r2 = (p308oi.l) r2
            r5.Y(r3)
            O0.i r0 = p447w1.v.b(r0, r3, r2)
            z0.E1 r2 = Rb.n.f17009d
            java.lang.Object r2 = r5.y(r2)
            bc.a r2 = (p036bc.a) r2
            long r2 = r2.f35666y
            r7 = 14
            r1 = r2
            r3 = 0
            r6 = 0
            w0.N r3 = p446w0.O.a(r1, r3, r5, r6, r7)
            z0.E1 r1 = Rb.n.f17011f
            java.lang.Object r1 = r5.y(r1)
            bc.f r1 = (p036bc.f) r1
            a0.g r2 = r1.f35684i
            wa.t r6 = new wa.t
            r7 = r14
            r14 = r8
            r8 = r12
            r12 = r7
            r7 = r11
            r11 = r15
            r15 = r25
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r1 = 574886632(0x224412e8, float:2.6572962E-18)
            r4 = 1
            H0.h r6 = H0.i.c(r1, r4, r6, r5)
            r4 = 0
            r7 = r5
            r5 = 0
            r8 = 196608(0x30000, float:2.75506E-40)
            r9 = 24
            r1 = r0
            p446w0.T.a(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r5 = r7
        L10c:
            z0.S0 r0 = r5.a0()
            if (r0 == 0) goto L12d
            wa.q r6 = new wa.q
            r7 = r17
            r8 = r18
            r9 = r19
            r10 = r20
            r11 = r21
            r12 = r22
            r13 = r23
            r14 = r24
            r15 = r25
            r16 = r27
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r0.f85921d = r6
        L12d:
            return
    }

    public static final void d(java.lang.String r19, java.util.List r20, java.util.List r21, int r22, java.util.List r23, java.util.List r24, p308oi.l r25, p308oi.l r26, p506z0.InterfaceC6988n r27, int r28) {
            r1 = r19
            r8 = r20
            r9 = r21
            r10 = r25
            r11 = r26
            java.lang.String r0 = "comparisonOrder"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "entities"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "onEntityClicked"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "onShareButtonClicked"
            kotlin.jvm.internal.l.g(r11, r0)
            r0 = 1331330112(0x4f5a7c40, float:3.665576E9)
            r2 = r27
            z0.q r5 = r2.i(r0)
            boolean r0 = r5.O(r1)
            if (r0 == 0) goto L2f
            r0 = 4
            goto L30
        L2f:
            r0 = 2
        L30:
            r0 = r28 | r0
            boolean r2 = r5.C(r8)
            if (r2 == 0) goto L3b
            r2 = 32
            goto L3d
        L3b:
            r2 = 16
        L3d:
            r0 = r0 | r2
            boolean r2 = r5.C(r9)
            if (r2 == 0) goto L47
            r2 = 256(0x100, float:3.59E-43)
            goto L49
        L47:
            r2 = 128(0x80, float:1.8E-43)
        L49:
            r0 = r0 | r2
            r13 = r22
            boolean r2 = r5.e(r13)
            if (r2 == 0) goto L55
            r2 = 2048(0x800, float:2.87E-42)
            goto L57
        L55:
            r2 = 1024(0x400, float:1.435E-42)
        L57:
            r0 = r0 | r2
            r14 = r23
            boolean r2 = r5.C(r14)
            if (r2 == 0) goto L63
            r2 = 16384(0x4000, float:2.2959E-41)
            goto L65
        L63:
            r2 = 8192(0x2000, float:1.148E-41)
        L65:
            r0 = r0 | r2
            r15 = r24
            boolean r2 = r5.C(r15)
            if (r2 == 0) goto L71
            r2 = 131072(0x20000, float:1.83671E-40)
            goto L73
        L71:
            r2 = 65536(0x10000, float:9.1835E-41)
        L73:
            r0 = r0 | r2
            boolean r2 = r5.C(r10)
            if (r2 == 0) goto L7d
            r2 = 1048576(0x100000, float:1.469368E-39)
            goto L7f
        L7d:
            r2 = 524288(0x80000, float:7.34684E-40)
        L7f:
            r0 = r0 | r2
            boolean r2 = r5.C(r11)
            if (r2 == 0) goto L89
            r2 = 8388608(0x800000, float:1.1754944E-38)
            goto L8b
        L89:
            r2 = 4194304(0x400000, float:5.877472E-39)
        L8b:
            r0 = r0 | r2
            r2 = 4793491(0x492493, float:6.717112E-39)
            r2 = r2 & r0
            r3 = 4793490(0x492492, float:6.71711E-39)
            if (r2 != r3) goto La1
            boolean r2 = r5.j()
            if (r2 != 0) goto L9c
            goto La1
        L9c:
            r5.I()
            goto L1dc
        La1:
            r2 = 936670240(0x37d47420, float:2.5326444E-5)
            r5.P(r2)
            boolean r2 = r5.C(r8)
            java.lang.Object r3 = r5.A()
            if (r2 != 0) goto Lb5
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != r2) goto Lbf
        Lb5:
            Aa.f r3 = new Aa.f
            r2 = 17
            r3.<init>(r8, r2)
            r5.t(r3)
        Lbf:
            oi.a r3 = (p308oi.a) r3
            r2 = 0
            r5.Y(r2)
            r4 = 6
            X.d r3 = X.X.b(r3, r2, r5, r4)
            W8.e r4 = W8.e.f24820a
            r6 = r2
            W8.c r2 = W8.c.f24810d
            r7 = r3
            W8.d r3 = W8.d.Swiping
            r4.getClass()
            r4 = 0
            r16 = r6
            r6 = 3126(0xc36, float:4.38E-42)
            r17 = r7
            r7 = 4
            r12 = r16
            r8 = r17
            float r3 = W8.e.b(r2, r3, r4, r5, r6, r7)
            wa.u r4 = new wa.u
            r4.<init>(r3)
            r3 = 54
            int r2 = W8.e.c(r2, r5, r3)
            if (r2 < 0) goto Lf3
            goto L109
        Lf3:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r6 = "pages should be greater than or equal to 0. You have used "
            r3.<init>(r6)
            r3.append(r2)
            r6 = 46
            r3.append(r6)
            java.lang.String r3 = r3.toString()
            R.d.a(r3)
        L109:
            X.O r3 = new X.O
            r3.<init>(r2)
            r2 = 28
            O.v1 r16 = Eg.b.c(r8, r3, r5, r12, r2)
            O0.i$a r2 = O0.i.a.f14365a
            S.e$l r3 = S.C2057e.f18733c
            O0.e$a r6 = O0.c.a.f14350m
            S.z r3 = S.C2099x.a(r3, r6, r5, r12)
            long r6 = r5.f86140T
            int r6 = java.lang.Long.hashCode(r6)
            z0.J0 r7 = r5.T()
            O0.i r12 = O0.h.c(r2, r5)
            o1.g$a r18 = p291o1.InterfaceC5563g.f66765I
            r18.getClass()
            r18 = r0
            o1.E$a r0 = p291o1.InterfaceC5563g.a.f66767b
            r5.G()
            boolean r1 = r5.f86139S
            if (r1 == 0) goto L140
            r5.H(r0)
            goto L143
        L140:
            r5.r()
        L143:
            o1.g$a$c r0 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r3, r0, r5)
            o1.g$a$e r0 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r7, r0, r5)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
            o1.g$a$b r1 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r5, r0, r1)
            o1.g$a$a r0 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r5, r0)
            o1.g$a$d r0 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r12, r0, r5)
            r0 = -30504694(0xfffffffffe2e890a, float:-5.7999305E37)
            r5.P(r0)
            if (r19 == 0) goto L18d
            z0.E1 r0 = Rb.n.f17008c
            java.lang.Object r0 = r5.y(r0)
            bc.l r0 = (p036bc.l) r0
            float r0 = r0.f35817b
            r1 = 0
            r3 = 2
            O0.i r0 = S.O0.h(r2, r0, r1, r3)
            int r1 = r18 << 3
            r1 = r1 & 112(0x70, float:1.57E-43)
            r6 = r1 | 24576(0x6000, float:3.4438E-41)
            r3 = 0
            r1 = r4
            r4 = 0
            r2 = 0
            r7 = 44
            r12 = r1
            r1 = r19
            Sb.Z3.a(r0, r1, r2, r3, r4, r5, r6, r7)
        L18a:
            r15 = r5
            r6 = 0
            goto L18f
        L18d:
            r12 = r4
            goto L18a
        L18f:
            r15.Y(r6)
            z0.E1 r0 = Rb.n.f17008c
            java.lang.Object r1 = r15.y(r0)
            bc.l r1 = (p036bc.l) r1
            float r1 = r1.f35820e
            java.lang.Object r0 = r15.y(r0)
            bc.l r0 = (p036bc.l) r0
            float r0 = r0.f35817b
            r3 = 2
            S.T0 r17 = S.O0.a(r0, r3)
            com.apple.android.music.replayinapp.c r0 = new com.apple.android.music.replayinapp.c
            r5 = r24
            r2 = r9
            r6 = r10
            r7 = r11
            r3 = r13
            r4 = r14
            r9 = r1
            r1 = r20
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r1 = -1389997079(0xffffffffad2653e9, float:-9.454639E-12)
            r2 = 1
            H0.h r14 = H0.i.c(r1, r2, r0, r15)
            r13 = 0
            r7 = r8
            r8 = r16
            r16 = 0
            r0 = r2
            r2 = 0
            r5 = 0
            r1 = r7
            r7 = 0
            r6 = r9
            r9 = 0
            r10 = 0
            r11 = 0
            r4 = r12
            r12 = 0
            r3 = r17
            r17 = 16210(0x3f52, float:2.2715E-41)
            X.A.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r5 = r15
            r5.Y(r0)
        L1dc:
            z0.S0 r10 = r5.a0()
            if (r10 == 0) goto L1fb
            la.A1 r0 = new la.A1
            r1 = r19
            r2 = r20
            r3 = r21
            r4 = r22
            r5 = r23
            r6 = r24
            r7 = r25
            r8 = r26
            r9 = r28
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r10.f85921d = r0
        L1fb:
            return
    }

    public static final void e(O0.i r30, java.lang.String r31, java.lang.String r32, java.lang.String r33, p506z0.InterfaceC6988n r34, int r35) {
            r1 = r30
            r0 = -1163462564(0xffffffffbaa6f85c, float:-0.0012738812)
            r2 = r34
            z0.q r0 = r2.i(r0)
            boolean r2 = r0.O(r1)
            r27 = 2
            if (r2 == 0) goto L15
            r2 = 4
            goto L17
        L15:
            r2 = r27
        L17:
            r2 = r35 | r2
            r3 = r31
            boolean r4 = r0.O(r3)
            if (r4 == 0) goto L24
            r4 = 32
            goto L26
        L24:
            r4 = 16
        L26:
            r2 = r2 | r4
            r4 = r32
            boolean r5 = r0.O(r4)
            if (r5 == 0) goto L32
            r5 = 256(0x100, float:3.59E-43)
            goto L34
        L32:
            r5 = 128(0x80, float:1.8E-43)
        L34:
            r2 = r2 | r5
            r5 = r33
            boolean r6 = r0.O(r5)
            if (r6 == 0) goto L40
            r6 = 2048(0x800, float:2.87E-42)
            goto L42
        L40:
            r6 = 1024(0x400, float:1.435E-42)
        L42:
            r2 = r2 | r6
            r6 = r2 & 1171(0x493, float:1.641E-42)
            r7 = 1170(0x492, float:1.64E-42)
            if (r6 != r7) goto L56
            boolean r6 = r0.j()
            if (r6 != 0) goto L50
            goto L56
        L50:
            r0.I()
            r2 = r0
            goto L19e
        L56:
            z0.E1 r6 = p312p1.C5675o0.f67966h
            java.lang.Object r6 = r0.y(r6)
            O1.c r6 = (O1.c) r6
            float r28 = r6.y1()
            S.e$l r6 = S.C2057e.f18733c
            O0.e$a r7 = O0.c.a.f14350m
            r8 = 0
            S.z r6 = S.C2099x.a(r6, r7, r0, r8)
            long r7 = r0.f86140T
            int r7 = java.lang.Long.hashCode(r7)
            z0.J0 r8 = r0.T()
            O0.i r9 = O0.h.c(r1, r0)
            o1.g$a r10 = p291o1.InterfaceC5563g.f66765I
            r10.getClass()
            o1.E$a r10 = p291o1.InterfaceC5563g.a.f66767b
            r0.G()
            boolean r11 = r0.f86139S
            if (r11 == 0) goto L8b
            r0.H(r10)
            goto L8e
        L8b:
            r0.r()
        L8e:
            o1.g$a$c r10 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r6, r10, r0)
            o1.g$a$e r6 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r8, r6, r0)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r7)
            o1.g$a$b r7 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r0, r6, r7)
            o1.g$a$a r6 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r0, r6)
            o1.g$a$d r6 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r9, r6, r0)
            z0.E1 r6 = Rb.n.f17010e
            java.lang.Object r7 = r0.y(r6)
            bc.g r7 = (p036bc.g) r7
            g8.a r7 = r7.f35690C
            z1.X r22 = r7.d(r0)
            z0.E1 r7 = Rb.n.f17009d
            java.lang.Object r8 = r0.y(r7)
            bc.a r8 = (p036bc.a) r8
            long r8 = r8.f35614A
            int r10 = r2 >> 3
            r24 = r10 & 14
            r20 = 0
            r21 = 0
            r3 = 0
            r10 = r6
            r11 = r7
            r6 = 0
            r4 = r8
            r8 = 0
            r9 = 0
            r12 = r10
            r10 = 0
            r14 = r11
            r13 = r12
            r11 = 0
            r15 = r13
            r13 = 0
            r16 = r14
            r14 = 0
            r17 = r15
            r18 = r16
            r15 = 0
            r19 = r17
            r17 = 2
            r23 = r18
            r18 = 0
            r25 = r19
            r19 = 1
            r26 = r25
            r25 = 24960(0x6180, float:3.4976E-41)
            r29 = r26
            r26 = 110586(0x1affa, float:1.54964E-40)
            r34 = r2
            r1 = r23
            r2 = r31
            r23 = r0
            r0 = r29
            p446w0.S5.b(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            r2 = r23
            float r3 = p456wa.C6704w.f82187a
            r3 = 1069547520(0x3fc00000, float:1.5)
            int r3 = (r28 > r3 ? 1 : (r28 == r3 ? 0 : -1))
            r4 = 1
            if (r3 <= 0) goto L114
            r19 = r4
            goto L116
        L114:
            r19 = r27
        L116:
            java.lang.Object r3 = r2.y(r0)
            bc.g r3 = (p036bc.g) r3
            g8.a r3 = r3.f35716t
            z1.X r22 = r3.d(r2)
            java.lang.Object r3 = r2.y(r1)
            bc.a r3 = (p036bc.a) r3
            long r5 = r3.f35667z
            int r3 = r34 >> 6
            r24 = r3 & 14
            r20 = 0
            r21 = 0
            r3 = 0
            r8 = r4
            r4 = r5
            r6 = 0
            r9 = r8
            r8 = 0
            r10 = r9
            r9 = 0
            r11 = r10
            r10 = 0
            r13 = r11
            r11 = 0
            r14 = r13
            r13 = 0
            r15 = r14
            r14 = 0
            r17 = r15
            r15 = 0
            r18 = r17
            r17 = 2
            r23 = r18
            r18 = 0
            r25 = 384(0x180, float:5.38E-43)
            r26 = 110586(0x1affa, float:1.54964E-40)
            r23 = r2
            r2 = r32
            p446w0.S5.b(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            r2 = r23
            java.lang.Object r0 = r2.y(r0)
            bc.g r0 = (p036bc.g) r0
            g8.a r0 = r0.w
            z1.X r22 = r0.d(r2)
            java.lang.Object r0 = r2.y(r1)
            bc.a r0 = (p036bc.a) r0
            long r4 = r0.f35614A
            int r0 = r34 >> 9
            r24 = r0 & 14
            r20 = 0
            r21 = 0
            r3 = 0
            r6 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r17 = 2
            r18 = 0
            r19 = 1
            r25 = 24960(0x6180, float:3.4976E-41)
            r26 = 110586(0x1affa, float:1.54964E-40)
            r23 = r2
            r2 = r33
            p446w0.S5.b(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            r2 = r23
            r10 = 1
            r2.Y(r10)
        L19e:
            z0.S0 r6 = r2.a0()
            if (r6 == 0) goto L1b5
            b9.v r0 = new b9.v
            r1 = r30
            r2 = r31
            r3 = r32
            r4 = r33
            r5 = r35
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f85921d = r0
        L1b5:
            return
    }

    public static final void f(com.apple.android.music.mediaapi.models.MusicSummaries r21, p308oi.l r22, p506z0.InterfaceC6988n r23, int r24) {
            r0 = r21
            r1 = r22
            r2 = r24
            O0.i$a r3 = O0.i.a.f14365a
            r4 = 2089959178(0x7c923f0a, float:6.0748314E36)
            r5 = r23
            z0.q r9 = r5.i(r4)
            boolean r4 = r9.C(r0)
            if (r4 == 0) goto L1a
            r4 = 32
            goto L1c
        L1a:
            r4 = 16
        L1c:
            r4 = r4 | r2
            boolean r5 = r9.C(r1)
            r6 = 256(0x100, float:3.59E-43)
            if (r5 == 0) goto L27
            r5 = r6
            goto L29
        L27:
            r5 = 128(0x80, float:1.8E-43)
        L29:
            r4 = r4 | r5
            r5 = r4 & 147(0x93, float:2.06E-43)
            r7 = 146(0x92, float:2.05E-43)
            if (r5 != r7) goto L3c
            boolean r5 = r9.j()
            if (r5 != 0) goto L37
            goto L3c
        L37:
            r9.I()
            goto L201
        L3c:
            com.apple.android.music.mediaapi.models.internals.Attributes r5 = r0.getAttributes()
            r7 = 0
            if (r5 == 0) goto L49
            java.lang.Integer r5 = r5.getYear()
            r10 = r5
            goto L4a
        L49:
            r10 = r7
        L4a:
            java.lang.String r5 = r0.getType()
            com.apple.android.music.mediaapi.models.Type r8 = com.apple.android.music.mediaapi.models.Type.SONG_PERIOD_SUMMARIES
            java.lang.String r8 = r8.getType()
            boolean r5 = kotlin.jvm.internal.l.c(r5, r8)
            r11 = 0
            if (r5 == 0) goto L88
            r5 = 1175752247(0x46148e37, float:9507.554)
            r9.P(r5)
            com.apple.android.music.mediaapi.models.internals.Attributes r5 = r0.getAttributes()
            if (r5 == 0) goto L6c
            java.lang.Integer r5 = r5.getPlayCount()
            goto L6d
        L6c:
            r5 = r7
        L6d:
            if (r5 != 0) goto L70
            goto L83
        L70:
            int r5 = r5.intValue()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r5)
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            r8 = 2131886111(0x7f12001f, float:1.9406792E38)
            java.lang.String r7 = O1.q.q(r8, r5, r7, r9)
        L83:
            r9.Y(r11)
        L86:
            r12 = r7
            goto Lb4
        L88:
            r5 = 1175929226(0x4617418a, float:9680.385)
            r9.P(r5)
            com.apple.android.music.mediaapi.models.internals.Attributes r5 = r0.getAttributes()
            if (r5 == 0) goto L99
            java.lang.Integer r5 = r5.getListenTimeInMinutes()
            goto L9a
        L99:
            r5 = r7
        L9a:
            if (r5 != 0) goto L9d
            goto Lb0
        L9d:
            int r5 = r5.intValue()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r5)
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            r8 = 2131886099(0x7f120013, float:1.9406767E38)
            java.lang.String r7 = O1.q.q(r8, r5, r7, r9)
        Lb0:
            r9.Y(r11)
            goto L86
        Lb4:
            com.apple.android.music.mediaapi.models.MediaEntity r5 = r0.unwrapEntity()
            java.lang.String r13 = r5.getTitle()
            com.apple.android.music.mediaapi.models.MediaEntity r5 = r0.unwrapEntity()
            java.lang.String r5 = r5.getId()
            r14 = 1
            if (r5 == 0) goto Lc9
            r5 = r14
            goto Lca
        Lc9:
            r5 = r11
        Lca:
            r7 = -793339003(0xffffffffd0b69b85, float:-2.4509164E10)
            r9.P(r7)
            r4 = r4 & 896(0x380, float:1.256E-42)
            if (r4 != r6) goto Ld6
            r4 = r14
            goto Ld7
        Ld6:
            r4 = r11
        Ld7:
            boolean r6 = r9.C(r0)
            r4 = r4 | r6
            java.lang.Object r6 = r9.A()
            if (r4 != 0) goto Le6
            z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
            if (r6 != r4) goto Lef
        Le6:
            V.t r6 = new V.t
            r4 = 5
            r6.<init>(r1, r4, r0)
            r9.t(r6)
        Lef:
            r7 = r6
            oi.a r7 = (p308oi.a) r7
            r9.Y(r11)
            r4 = r5
            r5 = 0
            r6 = 0
            r8 = 14
            O0.i r4 = K.U.c(r3, r4, r5, r6, r7, r8)
            O0.e$b r5 = O0.c.a.f14349k
            S.e$k r6 = S.C2057e.f18731a
            r7 = 48
            S.a1 r5 = S.Y0.a(r6, r5, r9, r7)
            long r6 = r9.f86140T
            int r6 = java.lang.Long.hashCode(r6)
            z0.J0 r7 = r9.T()
            O0.i r4 = O0.h.c(r4, r9)
            o1.g$a r8 = p291o1.InterfaceC5563g.f66765I
            r8.getClass()
            o1.E$a r8 = p291o1.InterfaceC5563g.a.f66767b
            r9.G()
            boolean r15 = r9.f86139S
            if (r15 == 0) goto L128
            r9.H(r8)
            goto L12b
        L128:
            r9.r()
        L12b:
            o1.g$a$c r8 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r5, r8, r9)
            o1.g$a$e r5 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r7, r5, r9)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r6)
            o1.g$a$b r6 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r9, r5, r6)
            o1.g$a$a r5 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r9, r5)
            o1.g$a$d r5 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r4, r5, r9)
            r4 = -2137109961(0xffffffff809e4a37, float:-1.4536632E-38)
            r9.P(r4)
            if (r10 == 0) goto L17e
            if (r13 == 0) goto L17e
            if (r12 == 0) goto L17e
            float r4 = p456wa.C6704w.f82189c
            r5 = 0
            r6 = 2
            O0.i r4 = S.O0.h(r3, r4, r5, r6)
            r5 = 1065353216(0x3f800000, float:1.0)
            double r6 = (double) r5
            r15 = 0
            int r6 = (r6 > r15 ? 1 : (r6 == r15 ? 0 : -1))
            if (r6 <= 0) goto L166
            goto L16b
        L166:
            java.lang.String r6 = "invalid weight; must be greater than zero"
            T.a.a(r6)
        L16b:
            S.x0 r6 = new S.x0
            r6.<init>(r5, r14)
            O0.i r5 = r4.d1(r6)
            java.lang.String r6 = r10.toString()
            r10 = 0
            r8 = r12
            r7 = r13
            e(r5, r6, r7, r8, r9, r10)
        L17e:
            r9.Y(r11)
            r4 = -2137097006(0xffffffff809e7cd2, float:-1.4554785E-38)
            r9.P(r4)
            com.apple.android.music.mediaapi.models.MediaEntity r4 = r0.unwrapEntity()
            java.lang.String r4 = r4.getType()
            com.apple.android.music.mediaapi.models.Type r5 = com.apple.android.music.mediaapi.models.Type.ARTISTS
            java.lang.String r5 = r5.getType()
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 == 0) goto L19f
            a0.g r4 = p003a0.h.f28635a
        L19d:
            r10 = r4
            goto L1aa
        L19f:
            z0.E1 r4 = Rb.n.f17011f
            java.lang.Object r4 = r9.y(r4)
            bc.f r4 = (p036bc.f) r4
            a0.g r4 = r4.f35681f
            goto L19d
        L1aa:
            r9.Y(r11)
            com.apple.android.music.mediaapi.models.MediaEntity r4 = r0.unwrapEntity()
            java.lang.String r4 = r4.getArtworkBGColor()
            int r4 = com.apple.android.music.utils.F.o(r4)
            long r11 = F3.m.c(r4)
            float r6 = p456wa.C6704w.f82189c
            r5 = 0
            r7 = 0
            r4 = 0
            r8 = 11
            O0.i r3 = S.O0.j(r3, r4, r5, r6, r7, r8)
            float r4 = p456wa.C6704w.f82191e
            O0.i r5 = S.C2062f1.n(r3, r4)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r0.unwrapEntity()
            java.lang.String r6 = r3.getImageUrl()
            j7.a r3 = p199j7.a.SPECIFIC_RECTANGLE
            java.lang.String r3 = r3.a()
            V0.y r4 = new V0.y
            r4.<init>(r11)
            r16 = 0
            r18 = 199686(0x30c06, float:2.7982E-40)
            r7 = 0
            r8 = 1065353216(0x3f800000, float:1.0)
            r17 = r9
            r9 = r10
            r10 = 0
            r13 = 0
            r11 = r14
            r14 = 0
            r15 = 0
            r19 = 0
            r20 = 3844(0xf04, float:5.387E-42)
            r12 = r11
            r11 = r3
            r3 = r12
            r12 = r4
            Sb.G1.a(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            r9 = r17
            r9.Y(r3)
        L201:
            z0.S0 r3 = r9.a0()
            if (r3 == 0) goto L20f
            cb.k1 r4 = new cb.k1
            r5 = 3
            r4.<init>(r2, r5, r0, r1)
            r3.f85921d = r4
        L20f:
            return
    }
}
