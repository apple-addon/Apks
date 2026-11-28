package S1;

/* JADX INFO: renamed from: S1.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2116k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p506z0.T f19054a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p506z0.T f19055b = null;

    /* JADX INFO: renamed from: S1.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<java.lang.Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final S1.C2116k.a f19056a = null;

        static {
                S1.k$a r0 = new S1.k$a
                r1 = 0
                r0.<init>(r1)
                S1.C2116k.a.f19056a = r0
                return
        }

        @Override // p308oi.a
        public final /* bridge */ /* synthetic */ java.lang.Boolean invoke() {
                r0 = this;
                java.lang.Boolean r0 = java.lang.Boolean.FALSE
                return r0
        }
    }

    /* JADX INFO: renamed from: S1.k$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<java.lang.String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final S1.C2116k.b f19057a = null;

        static {
                S1.k$b r0 = new S1.k$b
                r1 = 0
                r0.<init>(r1)
                S1.C2116k.b.f19057a = r0
                return
        }

        @Override // p308oi.a
        public final /* bridge */ /* synthetic */ java.lang.String invoke() {
                r0 = this;
                java.lang.String r0 = "DEFAULT_TEST_TAG"
                return r0
        }
    }

    static {
            z0.T r0 = new z0.T
            S1.k$b r1 = S1.C2116k.b.f19057a
            r0.<init>(r1)
            S1.C2116k.f19054a = r0
            z0.T r0 = new z0.T
            S1.k$a r1 = S1.C2116k.a.f19056a
            r0.<init>(r1)
            S1.C2116k.f19055b = r0
            return
    }

    public static final void a(S1.S r22, p308oi.a r23, S1.T r24, H0.h r25, p506z0.InterfaceC6988n r26, int r27, int r28) {
            r1 = r22
            r9 = r25
            r10 = r27
            r0 = -1772091631(0xffffffff96600711, float:-1.8096806E-25)
            r2 = r26
            z0.q r11 = r2.i(r0)
            r0 = r10 & 6
            if (r0 != 0) goto L1e
            boolean r0 = r11.O(r1)
            if (r0 == 0) goto L1b
            r0 = 4
            goto L1c
        L1b:
            r0 = 2
        L1c:
            r0 = r0 | r10
            goto L1f
        L1e:
            r0 = r10
        L1f:
            r2 = r28 & 2
            if (r2 == 0) goto L28
            r0 = r0 | 48
        L25:
            r3 = r23
            goto L3a
        L28:
            r3 = r10 & 48
            if (r3 != 0) goto L25
            r3 = r23
            boolean r4 = r11.C(r3)
            if (r4 == 0) goto L37
            r4 = 32
            goto L39
        L37:
            r4 = 16
        L39:
            r0 = r0 | r4
        L3a:
            r4 = r10 & 384(0x180, float:5.38E-43)
            if (r4 != 0) goto L4d
            r4 = r24
            boolean r5 = r11.O(r4)
            if (r5 == 0) goto L49
            r5 = 256(0x100, float:3.59E-43)
            goto L4b
        L49:
            r5 = 128(0x80, float:1.8E-43)
        L4b:
            r0 = r0 | r5
            goto L4f
        L4d:
            r4 = r24
        L4f:
            r5 = r10 & 3072(0xc00, float:4.305E-42)
            if (r5 != 0) goto L5f
            boolean r5 = r11.C(r9)
            if (r5 == 0) goto L5c
            r5 = 2048(0x800, float:2.87E-42)
            goto L5e
        L5c:
            r5 = 1024(0x400, float:1.435E-42)
        L5e:
            r0 = r0 | r5
        L5f:
            r15 = r0
            r0 = r15 & 1171(0x493, float:1.641E-42)
            r6 = 1170(0x492, float:1.64E-42)
            r7 = 0
            if (r0 == r6) goto L69
            r0 = 1
            goto L6a
        L69:
            r0 = r7
        L6a:
            r6 = r15 & 1
            boolean r0 = r11.s(r6, r0)
            if (r0 == 0) goto L251
            if (r2 == 0) goto L77
            r17 = 0
            goto L79
        L77:
            r17 = r3
        L79:
            z0.E1 r2 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29976f
            java.lang.Object r2 = r11.y(r2)
            android.view.View r2 = (android.view.View) r2
            z0.E1 r3 = p312p1.C5675o0.f67966h
            java.lang.Object r3 = r11.y(r3)
            O1.c r3 = (O1.c) r3
            z0.T r6 = S1.C2116k.f19054a
            java.lang.Object r6 = r11.y(r6)
            r19 = r6
            java.lang.String r19 = (java.lang.String) r19
            z0.E1 r6 = p312p1.C5675o0.f67971n
            java.lang.Object r6 = r11.y(r6)
            r20 = r6
            O1.n r20 = (O1.n) r20
            z0.q$b r6 = r11.L()
            z0.t0 r8 = C4.f.j(r9, r11)
            java.lang.Object[] r0 = new java.lang.Object[r7]
            java.lang.Object r5 = r11.A()
            z0.n$a$a r12 = p506z0.InterfaceC6988n.a.f86081a
            if (r5 != r12) goto Lb4
            S1.u r5 = S1.C2125u.f19087a
            r11.t(r5)
        Lb4:
            oi.a r5 = (p308oi.a) r5
            r7 = 48
            java.lang.Object r0 = L0.d.d(r0, r5, r11, r7)
            r7 = r0
            java.util.UUID r7 = (java.util.UUID) r7
            z0.T r0 = S1.C2116k.f19055b
            java.lang.Object r0 = r11.y(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            java.lang.Object r5 = r11.A()
            if (r5 != r12) goto Lfe
            r21 = r8
            r8 = r0
            S1.L r0 = new S1.L
            r5 = r4
            r4 = r2
            r2 = r5
            r5 = r3
            r13 = r6
            r3 = r19
            r14 = r21
            r21 = 0
            r6 = r1
            r1 = r17
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r1 = r6
            S1.y r2 = new S1.y
            r2.<init>(r0, r14)
            H0.h r4 = new H0.h
            r5 = -297523940(0xffffffffee44251c, float:-1.5175981E28)
            r6 = 1
            r4.<init>(r5, r2, r6)
            r0.k(r13, r4)
            r11.t(r0)
            r5 = r0
            goto L102
        Lfe:
            r3 = r19
            r21 = 0
        L102:
            S1.L r5 = (S1.L) r5
            boolean r0 = r11.C(r5)
            r2 = r15 & 112(0x70, float:1.57E-43)
            r4 = 32
            if (r2 != r4) goto L110
            r4 = 1
            goto L112
        L110:
            r4 = r21
        L112:
            r0 = r0 | r4
            r4 = r15 & 896(0x380, float:1.256E-42)
            r6 = 256(0x100, float:3.59E-43)
            if (r4 != r6) goto L11b
            r6 = 1
            goto L11d
        L11b:
            r6 = r21
        L11d:
            r0 = r0 | r6
            boolean r6 = r11.O(r3)
            r0 = r0 | r6
            int r6 = r20.ordinal()
            boolean r6 = r11.e(r6)
            r0 = r0 | r6
            java.lang.Object r6 = r11.A()
            if (r0 != 0) goto L134
            if (r6 != r12) goto L136
        L134:
            r0 = r15
            goto L138
        L136:
            r0 = r15
            goto L147
        L138:
            S1.m r15 = new S1.m
            r18 = r24
            r19 = r3
            r16 = r5
            r15.<init>(r16, r17, r18, r19, r20)
            r11.t(r15)
            r6 = r15
        L147:
            oi.l r6 = (p308oi.l) r6
            p506z0.V.c(r5, r6, r11)
            boolean r6 = r11.C(r5)
            r7 = 32
            if (r2 != r7) goto L156
            r2 = 1
            goto L158
        L156:
            r2 = r21
        L158:
            r2 = r2 | r6
            r6 = 256(0x100, float:3.59E-43)
            if (r4 != r6) goto L15f
            r4 = 1
            goto L161
        L15f:
            r4 = r21
        L161:
            r2 = r2 | r4
            boolean r4 = r11.O(r3)
            r2 = r2 | r4
            int r4 = r20.ordinal()
            boolean r4 = r11.e(r4)
            r2 = r2 | r4
            java.lang.Object r4 = r11.A()
            if (r2 != 0) goto L17c
            if (r4 != r12) goto L179
            goto L17c
        L179:
            r6 = r20
            goto L18d
        L17c:
            S1.n r15 = new S1.n
            r18 = r24
            r19 = r3
            r16 = r5
            r15.<init>(r16, r17, r18, r19, r20)
            r6 = r20
            r11.t(r15)
            r4 = r15
        L18d:
            oi.a r4 = (p308oi.a) r4
            r11.D(r4)
            boolean r2 = r11.C(r5)
            r0 = r0 & 14
            r3 = 4
            if (r0 != r3) goto L19d
            r21 = 1
        L19d:
            r0 = r2 | r21
            java.lang.Object r2 = r11.A()
            if (r0 != 0) goto L1a7
            if (r2 != r12) goto L1af
        L1a7:
            S1.p r2 = new S1.p
            r2.<init>(r5, r1)
            r11.t(r2)
        L1af:
            oi.l r2 = (p308oi.l) r2
            p506z0.V.c(r1, r2, r11)
            boolean r0 = r11.C(r5)
            java.lang.Object r2 = r11.A()
            if (r0 != 0) goto L1c0
            if (r2 != r12) goto L1c9
        L1c0:
            S1.q r2 = new S1.q
            r0 = 0
            r2.<init>(r5, r0)
            r11.t(r2)
        L1c9:
            oi.p r2 = (p308oi.p) r2
            p506z0.V.g(r5, r2, r11)
            O0.i$a r0 = O0.i.a.f14365a
            boolean r2 = r11.C(r5)
            java.lang.Object r3 = r11.A()
            if (r2 != 0) goto L1dc
            if (r3 != r12) goto L1e5
        L1dc:
            S1.r r3 = new S1.r
            r2 = 0
            r3.<init>(r5, r2)
            r11.t(r3)
        L1e5:
            oi.l r3 = (p308oi.l) r3
            O0.i r0 = p252m1.C5460n0.a(r0, r3)
            boolean r2 = r11.C(r5)
            int r3 = r6.ordinal()
            boolean r3 = r11.e(r3)
            r2 = r2 | r3
            java.lang.Object r3 = r11.A()
            if (r2 != 0) goto L200
            if (r3 != r12) goto L208
        L200:
            S1.s r3 = new S1.s
            r3.<init>(r5, r6)
            r11.t(r3)
        L208:
            m1.a0 r3 = (p252m1.InterfaceC5434a0) r3
            long r4 = r11.f86140T
            int r2 = java.lang.Long.hashCode(r4)
            z0.J0 r4 = r11.T()
            O0.i r0 = O0.h.c(r0, r11)
            o1.g$a r5 = p291o1.InterfaceC5563g.f66765I
            r5.getClass()
            o1.E$a r5 = p291o1.InterfaceC5563g.a.f66767b
            r11.G()
            boolean r6 = r11.f86139S
            if (r6 == 0) goto L22a
            r11.H(r5)
            goto L22d
        L22a:
            r11.r()
        L22d:
            o1.g$a$c r5 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r3, r5, r11)
            o1.g$a$e r3 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r4, r3, r11)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            o1.g$a$b r3 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r11, r2, r3)
            o1.g$a$a r2 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r11, r2)
            o1.g$a$d r2 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r0, r2, r11)
            r6 = 1
            r11.Y(r6)
            r2 = r17
            goto L255
        L251:
            r11.I()
            r2 = r3
        L255:
            z0.S0 r7 = r11.a0()
            if (r7 == 0) goto L268
            S1.t r0 = new S1.t
            r3 = r24
            r6 = r28
            r4 = r9
            r5 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        L268:
            return
    }

    public static final boolean b(android.view.View r1) {
            android.view.View r1 = r1.getRootView()
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            boolean r0 = r1 instanceof android.view.WindowManager.LayoutParams
            if (r0 == 0) goto Lf
            android.view.WindowManager$LayoutParams r1 = (android.view.WindowManager.LayoutParams) r1
            goto L10
        Lf:
            r1 = 0
        L10:
            r0 = 0
            if (r1 == 0) goto L1b
            int r1 = r1.flags
            r1 = r1 & 8192(0x2000, float:1.148E-41)
            if (r1 == 0) goto L1b
            r1 = 1
            return r1
        L1b:
            return r0
    }
}
