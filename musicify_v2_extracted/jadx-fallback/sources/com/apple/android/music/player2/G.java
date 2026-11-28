package com.apple.android.music.player2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class G {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f47258a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f47259b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player2.H.a f47260c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f47261d;

        public a(int r1, boolean r2, com.apple.android.music.player2.H.a r3, java.lang.String r4) {
                r0 = this;
                r0.<init>()
                r0.f47258a = r1
                r0.f47259b = r2
                r0.f47260c = r3
                r0.f47261d = r4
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
                goto L3c
            L19:
                int r9 = r8.f47258a
                r10 = 6
                b1.d r0 = p411u1.f.b(r9, r5, r10)
                com.apple.android.music.player2.H$a r9 = r8.f47260c
                boolean r10 = r8.f47259b
                if (r10 == 0) goto L2a
                long r1 = r9.f47265c
            L28:
                r3 = r1
                goto L2d
            L2a:
                long r1 = r9.f47266d
                goto L28
            L2d:
                O0.i$a r10 = O0.i.a.f14365a
                float r9 = r9.f47264b
                O0.i r2 = S.C2062f1.n(r10, r9)
                java.lang.String r1 = r8.f47261d
                r6 = 0
                r7 = 0
                p446w0.R1.c(r0, r1, r2, r3, r5, r6, r7)
            L3c:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    public static final void a(O0.i r12, int r13, com.apple.android.music.player2.H.a r14, p308oi.a<kotlin.Unit> r15, boolean r16, java.lang.String r17, p506z0.InterfaceC6988n r18, int r19, int r20) {
            r7 = r17
            r8 = r19
            java.lang.String r0 = "contentDescription"
            kotlin.jvm.internal.l.g(r7, r0)
            r0 = -2034664030(0xffffffff86b97da2, float:-6.9773866E-35)
            r2 = r18
            z0.q r5 = r2.i(r0)
            r0 = r20 & 1
            if (r0 == 0) goto L19
            r2 = r8 | 6
            goto L29
        L19:
            r2 = r8 & 6
            if (r2 != 0) goto L28
            boolean r2 = r5.O(r12)
            if (r2 == 0) goto L25
            r2 = 4
            goto L26
        L25:
            r2 = 2
        L26:
            r2 = r2 | r8
            goto L29
        L28:
            r2 = r8
        L29:
            r3 = r8 & 48
            if (r3 != 0) goto L39
            boolean r3 = r5.e(r13)
            if (r3 == 0) goto L36
            r3 = 32
            goto L38
        L36:
            r3 = 16
        L38:
            r2 = r2 | r3
        L39:
            r3 = r8 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L49
            boolean r3 = r5.O(r14)
            if (r3 == 0) goto L46
            r3 = 256(0x100, float:3.59E-43)
            goto L48
        L46:
            r3 = 128(0x80, float:1.8E-43)
        L48:
            r2 = r2 | r3
        L49:
            r3 = r20 & 8
            if (r3 == 0) goto L50
            r2 = r2 | 3072(0xc00, float:4.305E-42)
            goto L60
        L50:
            r4 = r8 & 3072(0xc00, float:4.305E-42)
            if (r4 != 0) goto L60
            boolean r6 = r5.C(r15)
            if (r6 == 0) goto L5d
            r6 = 2048(0x800, float:2.87E-42)
            goto L5f
        L5d:
            r6 = 1024(0x400, float:1.435E-42)
        L5f:
            r2 = r2 | r6
        L60:
            r6 = r20 & 16
            if (r6 == 0) goto L69
            r2 = r2 | 24576(0x6000, float:3.4438E-41)
        L66:
            r9 = r16
            goto L7b
        L69:
            r9 = r8 & 24576(0x6000, float:3.4438E-41)
            if (r9 != 0) goto L66
            r9 = r16
            boolean r10 = r5.c(r9)
            if (r10 == 0) goto L78
            r10 = 16384(0x4000, float:2.2959E-41)
            goto L7a
        L78:
            r10 = 8192(0x2000, float:1.148E-41)
        L7a:
            r2 = r2 | r10
        L7b:
            r10 = 196608(0x30000, float:2.75506E-40)
            r10 = r10 & r8
            if (r10 != 0) goto L8c
            boolean r10 = r5.O(r7)
            if (r10 == 0) goto L89
            r10 = 131072(0x20000, float:1.83671E-40)
            goto L8b
        L89:
            r10 = 65536(0x10000, float:9.1835E-41)
        L8b:
            r2 = r2 | r10
        L8c:
            r10 = 74899(0x12493, float:1.04956E-40)
            r10 = r10 & r2
            r11 = 74898(0x12492, float:1.04954E-40)
            if (r10 != r11) goto La4
            boolean r10 = r5.j()
            if (r10 != 0) goto L9c
            goto La4
        L9c:
            r5.I()
            r1 = r12
            r4 = r15
            r12 = r5
            r5 = r9
            goto Ld8
        La4:
            if (r0 == 0) goto La8
            O0.i$a r12 = O0.i.a.f14365a
        La8:
            r0 = r12
            if (r3 == 0) goto Lad
            r12 = 0
            goto Lae
        Lad:
            r12 = r15
        Lae:
            r3 = 1
            if (r6 == 0) goto Lb2
            r9 = r3
        Lb2:
            com.apple.android.music.player2.G$a r4 = new com.apple.android.music.player2.G$a
            r4.<init>(r13, r9, r14, r7)
            r6 = -100368026(0xfffffffffa048166, float:-1.7200192E35)
            H0.h r4 = H0.i.c(r6, r3, r4, r5)
            r3 = r2 & 14
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            int r2 = r2 >> 3
            r6 = r2 & 112(0x70, float:1.57E-43)
            r3 = r3 | r6
            r6 = r2 & 896(0x380, float:1.256E-42)
            r3 = r3 | r6
            r2 = r2 & 7168(0x1c00, float:1.0045E-41)
            r6 = r3 | r2
            r2 = r12
            r1 = r14
            r3 = r9
            c(r0, r1, r2, r3, r4, r5, r6)
            r1 = r0
            r4 = r2
            r12 = r5
            r5 = r3
        Ld8:
            z0.S0 r12 = r12.a0()
            if (r12 == 0) goto Leb
            com.apple.android.music.player2.D r0 = new com.apple.android.music.player2.D
            r2 = r13
            r3 = r14
            r6 = r7
            r7 = r8
            r8 = r20
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r12.f85921d = r0
        Leb:
            return
    }

    public static final void b(O0.i r8, com.apple.android.music.player2.H.a r9, p308oi.a r10, boolean r11, H0.h r12, p506z0.InterfaceC6988n r13, int r14) {
            java.lang.String r0 = "onClick"
            kotlin.jvm.internal.l.g(r10, r0)
            r0 = -1669757371(0xffffffff9c798645, float:-8.256073E-22)
            z0.q r6 = r13.i(r0)
            r13 = r14 & 6
            if (r13 != 0) goto L1b
            boolean r13 = r6.O(r8)
            if (r13 == 0) goto L18
            r13 = 4
            goto L19
        L18:
            r13 = 2
        L19:
            r13 = r13 | r14
            goto L1c
        L1b:
            r13 = r14
        L1c:
            r0 = r14 & 48
            if (r0 != 0) goto L2c
            boolean r0 = r6.O(r9)
            if (r0 == 0) goto L29
            r0 = 32
            goto L2b
        L29:
            r0 = 16
        L2b:
            r13 = r13 | r0
        L2c:
            r0 = r14 & 384(0x180, float:5.38E-43)
            if (r0 != 0) goto L3c
            boolean r0 = r6.C(r10)
            if (r0 == 0) goto L39
            r0 = 256(0x100, float:3.59E-43)
            goto L3b
        L39:
            r0 = 128(0x80, float:1.8E-43)
        L3b:
            r13 = r13 | r0
        L3c:
            r0 = r14 & 3072(0xc00, float:4.305E-42)
            if (r0 != 0) goto L4c
            boolean r0 = r6.c(r11)
            if (r0 == 0) goto L49
            r0 = 2048(0x800, float:2.87E-42)
            goto L4b
        L49:
            r0 = 1024(0x400, float:1.435E-42)
        L4b:
            r13 = r13 | r0
        L4c:
            r0 = r14 & 24576(0x6000, float:3.4438E-41)
            if (r0 != 0) goto L5c
            boolean r0 = r6.C(r12)
            if (r0 == 0) goto L59
            r0 = 16384(0x4000, float:2.2959E-41)
            goto L5b
        L59:
            r0 = 8192(0x2000, float:1.148E-41)
        L5b:
            r13 = r13 | r0
        L5c:
            r0 = r13 & 9363(0x2493, float:1.312E-41)
            r1 = 9362(0x2492, float:1.3119E-41)
            if (r0 != r1) goto L71
            boolean r0 = r6.j()
            if (r0 != 0) goto L69
            goto L71
        L69:
            r6.I()
            r4 = r11
            r11 = r10
            r10 = r9
            r9 = r8
            goto L96
        L71:
            com.apple.android.music.player2.F r0 = new com.apple.android.music.player2.F
            r0.<init>(r12)
            r1 = -1843626239(0xffffffff921c7f01, float:-4.9381465E-28)
            r2 = 1
            H0.h r5 = H0.i.c(r1, r2, r0, r6)
            r0 = r13 & 14
            r0 = r0 | 24576(0x6000, float:3.4438E-41)
            r1 = r13 & 112(0x70, float:1.57E-43)
            r0 = r0 | r1
            r1 = r13 & 896(0x380, float:1.256E-42)
            r0 = r0 | r1
            r13 = r13 & 7168(0x1c00, float:1.0045E-41)
            r7 = r0 | r13
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            c(r1, r2, r3, r4, r5, r6, r7)
            r9 = r1
            r10 = r2
            r11 = r3
        L96:
            z0.S0 r0 = r6.a0()
            if (r0 == 0) goto La5
            com.apple.android.music.player2.C r8 = new com.apple.android.music.player2.C
            r13 = r12
            r12 = r4
            r8.<init>(r9, r10, r11, r12, r13, r14)
            r0.f85921d = r8
        La5:
            return
    }

    public static final void c(O0.i r16, com.apple.android.music.player2.H.a r17, p308oi.a r18, boolean r19, H0.h r20, p506z0.InterfaceC6988n r21, int r22) {
            r1 = r16
            r2 = r17
            r3 = r18
            r4 = r19
            r0 = r20
            r10 = r22
            r5 = -1120047582(0xffffffffbd3d6e22, float:-0.04624761)
            r6 = r21
            z0.q r11 = r6.i(r5)
            r5 = r10 & 6
            r6 = 2
            if (r5 != 0) goto L25
            boolean r5 = r11.O(r1)
            if (r5 == 0) goto L22
            r5 = 4
            goto L23
        L22:
            r5 = r6
        L23:
            r5 = r5 | r10
            goto L26
        L25:
            r5 = r10
        L26:
            r7 = r10 & 48
            if (r7 != 0) goto L36
            boolean r7 = r11.O(r2)
            if (r7 == 0) goto L33
            r7 = 32
            goto L35
        L33:
            r7 = 16
        L35:
            r5 = r5 | r7
        L36:
            r7 = r10 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L46
            boolean r7 = r11.C(r3)
            if (r7 == 0) goto L43
            r7 = 256(0x100, float:3.59E-43)
            goto L45
        L43:
            r7 = 128(0x80, float:1.8E-43)
        L45:
            r5 = r5 | r7
        L46:
            r7 = r10 & 3072(0xc00, float:4.305E-42)
            if (r7 != 0) goto L56
            boolean r7 = r11.c(r4)
            if (r7 == 0) goto L53
            r7 = 2048(0x800, float:2.87E-42)
            goto L55
        L53:
            r7 = 1024(0x400, float:1.435E-42)
        L55:
            r5 = r5 | r7
        L56:
            r7 = r10 & 24576(0x6000, float:3.4438E-41)
            if (r7 != 0) goto L66
            boolean r7 = r11.C(r0)
            if (r7 == 0) goto L63
            r7 = 16384(0x4000, float:2.2959E-41)
            goto L65
        L63:
            r7 = 8192(0x2000, float:1.148E-41)
        L65:
            r5 = r5 | r7
        L66:
            r12 = r5
            r5 = r12 & 9363(0x2493, float:1.312E-41)
            r7 = 9362(0x2492, float:1.3119E-41)
            if (r5 != r7) goto L79
            boolean r5 = r11.j()
            if (r5 != 0) goto L74
            goto L79
        L74:
            r11.I()
            goto L10f
        L79:
            O0.e r13 = O0.c.a.f14343e
            a0.g r14 = p003a0.h.f28635a
            O0.i r3 = Kf.f.f(r1, r14)
            r15 = 0
            if (r18 == 0) goto Lae
            r5 = 0
            long r7 = r2.f47265c
            w0.D3 r5 = p446w0.C3.a(r5, r6, r7, r15)
            r6 = 860263455(0x3346941f, float:4.6235183E-8)
            r11.P(r6)
            java.lang.Object r6 = r11.A()
            z0.n$a$a r7 = p506z0.InterfaceC6988n.a.f86081a
            if (r6 != r7) goto L9d
            Q.l r6 = J3.C1344j.c(r11)
        L9d:
            Q.k r6 = (Q.k) r6
            r11.Y(r15)
            r9 = 24
            r7 = 0
            r8 = r6
            r6 = r4
            r4 = r8
            r8 = r18
            O0.i r3 = K.U.b(r3, r4, r5, r6, r7, r8, r9)
        Lae:
            V0.y r4 = r2.f47267e
            V0.y r5 = r2.f47268f
            if (r19 == 0) goto Lb7
            long r4 = r4.f23313a
            goto Lb9
        Lb7:
            long r4 = r5.f23313a
        Lb9:
            O0.i r3 = K.C1565w.b(r3, r4, r14)
            float r4 = r2.f47263a
            O0.i r3 = S.C2062f1.n(r3, r4)
            m1.a0 r4 = S.C2076l.d(r13, r15)
            long r5 = r11.f86140T
            int r5 = java.lang.Long.hashCode(r5)
            z0.J0 r6 = r11.T()
            O0.i r3 = O0.h.c(r3, r11)
            o1.g$a r7 = p291o1.InterfaceC5563g.f66765I
            r7.getClass()
            o1.E$a r7 = p291o1.InterfaceC5563g.a.f66767b
            r11.G()
            boolean r8 = r11.f86139S
            if (r8 == 0) goto Le7
            r11.H(r7)
            goto Lea
        Le7:
            r11.r()
        Lea:
            o1.g$a$c r7 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r4, r7, r11)
            o1.g$a$e r4 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r6, r4, r11)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r5)
            o1.g$a$b r5 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r11, r4, r5)
            o1.g$a$a r4 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r11, r4)
            o1.g$a$d r4 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r3, r4, r11)
            int r3 = r12 >> 12
            r3 = r3 & 14
            r4 = 1
            I.B0.g(r3, r0, r11, r4)
        L10f:
            z0.S0 r7 = r11.a0()
            if (r7 == 0) goto L123
            com.apple.android.music.player2.E r0 = new com.apple.android.music.player2.E
            r3 = r18
            r4 = r19
            r5 = r20
            r6 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        L123:
            return
    }
}
