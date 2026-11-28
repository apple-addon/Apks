package Ei;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k0 implements Re.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3440a;

    public /* synthetic */ k0(int r1) {
            r0 = this;
            r0.f3440a = r1
            r0.<init>()
            return
    }

    public static final long b(float r4, float r5) {
            int r4 = java.lang.Float.floatToRawIntBits(r4)
            long r0 = (long) r4
            int r4 = java.lang.Float.floatToRawIntBits(r5)
            long r4 = (long) r4
            r2 = 32
            long r0 = r0 << r2
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            long r4 = r4 | r0
            return r4
    }

    public static final void c(p308oi.a r31, p308oi.a r32, long r33, H0.h r35, p506z0.InterfaceC6988n r36, int r37) {
            r3 = r31
            r7 = r37
            r8 = 1
            java.lang.String r0 = "onDismiss"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = -1370040395(0xffffffffae56d7b5, float:-4.8849553E-11)
            r1 = r36
            z0.q r13 = r1.i(r0)
            r0 = r7 & 6
            r15 = 4
            if (r0 != 0) goto L23
            boolean r0 = r13.C(r3)
            if (r0 == 0) goto L20
            r0 = r15
            goto L21
        L20:
            r0 = 2
        L21:
            r0 = r0 | r7
            goto L24
        L23:
            r0 = r7
        L24:
            r1 = r7 & 48
            r4 = r32
            if (r1 != 0) goto L36
            boolean r1 = r13.C(r4)
            if (r1 == 0) goto L33
            r1 = 32
            goto L35
        L33:
            r1 = 16
        L35:
            r0 = r0 | r1
        L36:
            r1 = r7 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L3c
            r0 = r0 | 128(0x80, float:1.8E-43)
        L3c:
            r1 = r7 & 3072(0xc00, float:4.305E-42)
            if (r1 != 0) goto L4f
            r1 = r35
            boolean r5 = r13.C(r1)
            if (r5 == 0) goto L4b
            r5 = 2048(0x800, float:2.87E-42)
            goto L4d
        L4b:
            r5 = 1024(0x400, float:1.435E-42)
        L4d:
            r0 = r0 | r5
            goto L51
        L4f:
            r1 = r35
        L51:
            r5 = r0 & 1171(0x493, float:1.641E-42)
            r6 = 1170(0x492, float:1.64E-42)
            if (r5 != r6) goto L65
            boolean r5 = r13.j()
            if (r5 != 0) goto L5e
            goto L65
        L5e:
            r13.I()
            r3 = r33
            goto L286
        L65:
            r13.z0()
            r5 = r7 & 1
            z0.n$a$a r6 = p506z0.InterfaceC6988n.a.f86081a
            if (r5 == 0) goto L7d
            boolean r5 = r13.g0()
            if (r5 == 0) goto L75
            goto L7d
        L75:
            r13.I()
            r0 = r0 & (-897(0xfffffffffffffc7f, float:NaN))
            r19 = r33
            goto L8b
        L7d:
            z0.E1 r5 = Rb.n.f17009d
            java.lang.Object r5 = r13.y(r5)
            bc.a r5 = (p036bc.a) r5
            long r9 = r5.f35659q
            r0 = r0 & (-897(0xfffffffffffffc7f, float:NaN))
            r19 = r9
        L8b:
            r13.Z()
            java.lang.Object r5 = r13.A()
            if (r5 != r6) goto L9e
            z0.S r5 = p506z0.V.f85954a
            ei.e r5 = r13.p()
            z0.e1 r5 = I.B0.f(r5, r13)
        L9e:
            Nj.G r5 = (Nj.G) r5
            Sb.v r9 = Sb.C2298v.f20504a
            r9.getClass()
            r9 = 0
            r10 = 54
            S.T0 r10 = Sb.C2298v.g(r9, r13, r10, r9)
            java.util.WeakHashMap<android.view.View, S.w1> r11 = S.w1.f18866x
            S.w1 r11 = S.w1.a.c(r13)
            S.b r11 = r11.f18871e
            S.m0 r11 = S.x1.b(r11, r13)
            float r11 = r11.a()
            z0.T r12 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29971a
            java.lang.Object r12 = r13.y(r12)
            android.content.res.Configuration r12 = (android.content.res.Configuration) r12
            r14 = -394046585(0xffffffffe8835387, float:-4.9613665E24)
            r13.P(r14)
            boolean r14 = r13.O(r12)
            float r10 = r10.f18671c
            boolean r16 = r13.d(r10)
            r14 = r14 | r16
            boolean r16 = r13.d(r11)
            r14 = r14 | r16
            java.lang.Object r8 = r13.A()
            if (r14 != 0) goto Le4
            if (r8 != r6) goto Lf5
        Le4:
            int r8 = r12.screenHeightDp
            float r8 = (float) r8
            float r8 = r8 - r10
            float r8 = r8 - r11
            float r11 = com.apple.android.music.ui.modal.N0.f50742a
            float r8 = r8 - r11
            O1.f r11 = new O1.f
            r11.<init>(r8)
            r13.t(r11)
            r8 = r11
        Lf5:
            O1.f r8 = (O1.f) r8
            float r8 = r8.f14397a
            r13.Y(r9)
            com.apple.android.music.ui.modal.u0 r11 = com.apple.android.music.ui.modal.EnumC4126u0.COLLAPSED
            r12 = -394037519(0xffffffffe88376f1, float:-4.966593E24)
            r13.P(r12)
            boolean r12 = r13.d(r10)
            java.lang.Object r14 = r13.A()
            if (r12 != 0) goto L110
            if (r14 != r6) goto L118
        L110:
            com.apple.android.music.ui.modal.E0 r14 = new com.apple.android.music.ui.modal.E0
            r14.<init>(r10)
            r13.t(r14)
        L118:
            r10 = r14
            oi.l r10 = (p308oi.l) r10
            r13.Y(r9)
            r12 = r9
            r9 = r11
            r11 = 0
            r14 = r12
            r12 = 0
            r16 = r14
            r14 = 60
            r2 = r16
            xh.Q r9 = O2.j.k(r9, r10, r11, r12, r13, r14)
            r10 = -394031869(0xffffffffe8838d03, float:-4.96985E24)
            r13.P(r10)
            java.lang.Object r10 = r13.A()
            if (r10 != r6) goto L142
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
            z0.C0 r10 = C4.f.h(r10)
            r13.t(r10)
        L142:
            z0.t0 r10 = (p506z0.InterfaceC7000t0) r10
            r11 = -394029981(0xffffffffe8839463, float:-4.970938E24)
            java.lang.Object r11 = J3.C.d(r11, r13, r2)
            if (r11 != r6) goto L156
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
            z0.C0 r11 = C4.f.h(r11)
            r13.t(r11)
        L156:
            z0.t0 r11 = (p506z0.InterfaceC7000t0) r11
            r13.Y(r2)
            java.lang.Object r12 = r9.b()
            r14 = -394019867(0xffffffffe883bbe5, float:-4.9767684E24)
            r13.P(r14)
            boolean r14 = r13.O(r9)
            r7 = r0 & 14
            if (r7 != r15) goto L170
            r16 = 1
            goto L172
        L170:
            r16 = r2
        L172:
            r14 = r14 | r16
            r0 = r0 & 112(0x70, float:1.57E-43)
            r2 = 32
            if (r0 != r2) goto L17d
            r17 = 1
            goto L17f
        L17d:
            r17 = 0
        L17f:
            r14 = r14 | r17
            java.lang.Object r2 = r13.A()
            if (r14 != 0) goto L189
            if (r2 != r6) goto L18b
        L189:
            r2 = r0
            goto L195
        L18b:
            r24 = r0
            r10 = r5
            r14 = r6
            r1 = r9
            r5 = r11
            r9 = 32
            r11 = 0
            goto L1a9
        L195:
            com.apple.android.music.ui.modal.H0 r0 = new com.apple.android.music.ui.modal.H0
            r14 = r6
            r6 = 0
            r24 = r2
            r1 = r9
            r2 = r10
            r9 = 32
            r10 = r5
            r5 = r11
            r11 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r13.t(r0)
            r2 = r0
        L1a9:
            oi.p r2 = (p308oi.p) r2
            r13.Y(r11)
            p506z0.V.g(r12, r2, r13)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            r2 = -394010916(0xffffffffe883dedc, float:-4.9819283E24)
            r13.P(r2)
            boolean r2 = r13.O(r1)
            java.lang.Object r3 = r13.A()
            if (r2 != 0) goto L1c5
            if (r3 != r14) goto L1ce
        L1c5:
            com.apple.android.music.ui.modal.I0 r3 = new com.apple.android.music.ui.modal.I0
            r2 = 0
            r3.<init>(r1, r2)
            r13.t(r3)
        L1ce:
            oi.p r3 = (p308oi.p) r3
            r13.Y(r11)
            p506z0.V.g(r0, r3, r13)
            r0 = -394006818(0xffffffffe883eede, float:-4.9842906E24)
            r13.P(r0)
            boolean r0 = r13.C(r10)
            boolean r2 = r13.O(r1)
            r0 = r0 | r2
            if (r7 != r15) goto L1e9
            r2 = 1
            goto L1ea
        L1e9:
            r2 = r11
        L1ea:
            r0 = r0 | r2
            r2 = r24
            if (r2 != r9) goto L1f1
            r9 = 1
            goto L1f2
        L1f1:
            r9 = r11
        L1f2:
            r0 = r0 | r9
            java.lang.Object r2 = r13.A()
            if (r0 != 0) goto L1fb
            if (r2 != r14) goto L20b
        L1fb:
            com.apple.android.music.ui.modal.F0 r0 = new com.apple.android.music.ui.modal.F0
            r3 = r31
            r4 = r32
            r2 = r1
            r1 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            r1 = r2
            r13.t(r0)
            r2 = r0
        L20b:
            oi.l r2 = (p308oi.l) r2
            r13.Y(r11)
            r0 = -394000580(0xffffffffe884073c, float:-4.9878866E24)
            r13.P(r0)
            boolean r0 = r13.O(r2)
            java.lang.Object r3 = r13.A()
            if (r0 != 0) goto L222
            if (r3 != r14) goto L22c
        L222:
            Aa.f r3 = new Aa.f
            r0 = 10
            r3.<init>(r2, r0)
            r13.t(r3)
        L22c:
            r17 = r3
            oi.a r17 = (p308oi.a) r17
            r13.Y(r11)
            r0 = -393998499(0xffffffffe8840f5d, float:-4.989086E24)
            r13.P(r0)
            boolean r0 = r13.O(r2)
            java.lang.Object r3 = r13.A()
            if (r0 != 0) goto L245
            if (r3 != r14) goto L24e
        L245:
            Ba.A r3 = new Ba.A
            r0 = 7
            r3.<init>(r2, r0)
            r13.t(r3)
        L24e:
            r23 = r3
            oi.a r23 = (p308oi.a) r23
            r13.Y(r11)
            S1.H r24 = new S1.H
            r28 = 0
            r29 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r30 = 39
            r24.<init>(r25, r26, r27, r28, r29, r30)
            r0 = r24
            com.apple.android.music.ui.modal.L0 r16 = new com.apple.android.music.ui.modal.L0
            r21 = r35
            r18 = r1
            r22 = r8
            r16.<init>(r17, r18, r19, r21, r22, r23)
            r1 = r16
            r3 = r17
            r2 = -1772340020(0xffffffff965c3ccc, float:-1.7790643E-25)
            r4 = 1
            H0.h r1 = H0.i.c(r2, r4, r1, r13)
            r2 = 432(0x1b0, float:6.05E-43)
            S1.C2115j.a(r3, r0, r1, r13, r2)
            r3 = r19
        L286:
            z0.S0 r7 = r13.a0()
            if (r7 == 0) goto L29b
            com.apple.android.music.ui.modal.G0 r0 = new com.apple.android.music.ui.modal.G0
            r1 = r31
            r2 = r32
            r5 = r35
            r6 = r37
            r0.<init>(r1, r2, r3, r5, r6)
            r7.f85921d = r0
        L29b:
            return
    }

    public static final float d(long r4, long r6) {
            r0 = 32
            long r1 = r6 >> r0
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            long r2 = r4 >> r0
            int r0 = (int) r2
            float r0 = java.lang.Float.intBitsToFloat(r0)
            float r1 = r1 / r0
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r6 = r6 & r2
            int r6 = (int) r6
            float r6 = java.lang.Float.intBitsToFloat(r6)
            long r4 = r4 & r2
            int r4 = (int) r4
            float r4 = java.lang.Float.intBitsToFloat(r4)
            float r6 = r6 / r4
            float r4 = java.lang.Math.min(r1, r6)
            return r4
    }

    public static boolean e(android.os.Bundle r6, android.os.Bundle r7) {
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            r1 = 0
            java.lang.String r2 = "android.media.browse.extra.PAGE_SIZE"
            java.lang.String r3 = "android.media.browse.extra.PAGE"
            r4 = -1
            if (r6 != 0) goto L1d
            r7.getClass()
            int r6 = r7.getInt(r3, r4)
            if (r6 != r4) goto L1c
            int r6 = r7.getInt(r2, r4)
            if (r6 != r4) goto L1c
            return r0
        L1c:
            return r1
        L1d:
            if (r7 != 0) goto L2d
            int r7 = r6.getInt(r3, r4)
            if (r7 != r4) goto L2c
            int r6 = r6.getInt(r2, r4)
            if (r6 != r4) goto L2c
            return r0
        L2c:
            return r1
        L2d:
            r7.getClass()
            int r5 = r6.getInt(r3, r4)
            int r3 = r7.getInt(r3, r4)
            if (r5 != r3) goto L45
            int r6 = r6.getInt(r2, r4)
            int r7 = r7.getInt(r2, r4)
            if (r6 != r7) goto L45
            return r0
        L45:
            return r1
    }

    public static final Ei.S f(p426uj.H r5, Ei.InterfaceC1076i r6, int r7) {
            r0 = 0
            if (r6 == 0) goto L5a
            boolean r1 = wj.l.f(r6)
            if (r1 == 0) goto La
            goto L5a
        La:
            java.util.List r1 = r6.n()
            int r1 = r1.size()
            int r1 = r1 + r7
            boolean r2 = r6.A()
            if (r2 != 0) goto L3d
            java.util.List r2 = r5.y()
            int r2 = r2.size()
            if (r1 == r2) goto L27
            boolean r1 = p151gj.h.o(r6)
        L27:
            Ei.S r1 = new Ei.S
            java.util.List r2 = r5.y()
            java.util.List r5 = r5.y()
            int r5 = r5.size()
            java.util.List r5 = r2.subList(r7, r5)
            r1.<init>(r6, r5, r0)
            return r1
        L3d:
            java.util.List r2 = r5.y()
            java.util.List r7 = r2.subList(r7, r1)
            Ei.S r2 = new Ei.S
            Ei.k r3 = r6.d()
            boolean r4 = r3 instanceof Ei.InterfaceC1076i
            if (r4 == 0) goto L52
            r0 = r3
            Ei.i r0 = (Ei.InterfaceC1076i) r0
        L52:
            Ei.S r5 = f(r5, r0, r1)
            r2.<init>(r6, r7, r5)
            return r2
        L5a:
            return r0
    }

    public static final java.util.List g(Ei.InterfaceC1076i r8) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r8, r0)
            java.util.List r0 = r8.n()
            java.lang.String r1 = "getDeclaredTypeParameters(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            boolean r2 = r8.A()
            if (r2 != 0) goto L1d
            Ei.k r2 = r8.d()
            boolean r2 = r2 instanceof Ei.InterfaceC1068a
            if (r2 != 0) goto L1d
            return r0
        L1d:
            int r2 = p232kj.d.f62951a
            kj.b r2 = p232kj.b.f62950a
            Fj.i r3 = Fj.p.x(r2, r8)
            r4 = 1
            Fj.i r3 = Fj.t.A(r3, r4)
            Ei.h0 r5 = Ei.h0.f3437a
            Fj.w r6 = new Fj.w
            r6.<init>(r3, r5)
            Ei.i0 r3 = Ei.i0.f3438a
            Fj.e r5 = new Fj.e
            r5.<init>(r6, r4, r3)
            Ei.j0 r3 = Ei.j0.f3439a
            Fj.f r6 = new Fj.f
            Fj.s r7 = Fj.s.f4504a
            r6.<init>(r5, r3, r7)
            java.util.List r3 = Fj.t.M(r6)
            Fj.i r2 = Fj.p.x(r2, r8)
            Fj.i r2 = Fj.t.A(r2, r4)
            java.util.Iterator r2 = r2.iterator()
        L51:
            boolean r4 = r2.hasNext()
            r5 = 0
            if (r4 == 0) goto L61
            java.lang.Object r4 = r2.next()
            boolean r6 = r4 instanceof Ei.InterfaceC1072e
            if (r6 == 0) goto L51
            goto L62
        L61:
            r4 = r5
        L62:
            Ei.e r4 = (Ei.InterfaceC1072e) r4
            if (r4 == 0) goto L70
            uj.Y r2 = r4.i()
            if (r2 == 0) goto L70
            java.util.List r5 = r2.getParameters()
        L70:
            if (r5 != 0) goto L74
            bi.x r5 = p042bi.x.f36258a
        L74:
            boolean r2 = r3.isEmpty()
            if (r2 == 0) goto L88
            boolean r2 = r5.isEmpty()
            if (r2 == 0) goto L88
            java.util.List r8 = r8.n()
            kotlin.jvm.internal.l.f(r8, r1)
            return r8
        L88:
            java.util.Collection r3 = (java.util.Collection) r3
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.ArrayList r1 = p042bi.v.u0(r5, r3)
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 10
            int r3 = p042bi.p.A(r1, r3)
            r2.<init>(r3)
            java.util.Iterator r1 = r1.iterator()
        L9f:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto Lbb
            java.lang.Object r3 = r1.next()
            Ei.g0 r3 = (Ei.g0) r3
            kotlin.jvm.internal.l.d(r3)
            int r4 = r0.size()
            Ei.c r5 = new Ei.c
            r5.<init>(r3, r8, r4)
            r2.add(r5)
            goto L9f
        Lbb:
            java.util.Collection r0 = (java.util.Collection) r0
            java.util.ArrayList r8 = p042bi.v.u0(r2, r0)
            return r8
    }

    public static final java.lang.String h(p252m1.Z r2) {
            java.lang.Object r2 = r2.d()
            boolean r0 = r2 instanceof U1.o
            r1 = 0
            if (r0 == 0) goto Lc
            U1.o r2 = (U1.o) r2
            goto Ld
        Lc:
            r2 = r1
        Ld:
            if (r2 == 0) goto L14
            java.lang.String r2 = r2.a()
            return r2
        L14:
            return r1
    }

    public static final p410u0.m i(boolean r7, p308oi.a r8, p506z0.InterfaceC6988n r9) {
            float r0 = p410u0.b.f76340a
            float r1 = p410u0.b.f76341b
            r2 = 0
            float r2 = (float) r2
            int r2 = O1.f.a(r0, r2)
            if (r2 <= 0) goto L90
            java.lang.Object r2 = r9.A()
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r3) goto L23
            z0.S r2 = p506z0.V.f85954a
            ei.e r2 = r9.p()
            z0.e1 r4 = new z0.e1
            r4.<init>(r2)
            r9.t(r4)
            r2 = r4
        L23:
            Nj.G r2 = (Nj.G) r2
            z0.t0 r8 = C4.f.j(r8, r9)
            kotlin.jvm.internal.C r4 = new kotlin.jvm.internal.C
            r4.<init>()
            kotlin.jvm.internal.C r5 = new kotlin.jvm.internal.C
            r5.<init>()
            z0.E1 r6 = p312p1.C5675o0.f67966h
            java.lang.Object r6 = r9.y(r6)
            O1.c r6 = (O1.c) r6
            float r0 = r6.A1(r0)
            r4.f62966a = r0
            float r0 = r6.A1(r1)
            r5.f62966a = r0
            boolean r0 = r9.O(r2)
            java.lang.Object r1 = r9.A()
            if (r0 != 0) goto L53
            if (r1 != r3) goto L5f
        L53:
            u0.m r1 = new u0.m
            float r0 = r5.f62966a
            float r6 = r4.f62966a
            r1.<init>(r2, r8, r0, r6)
            r9.t(r1)
        L5f:
            u0.m r1 = (p410u0.m) r1
            boolean r8 = r9.C(r1)
            boolean r0 = r9.c(r7)
            r8 = r8 | r0
            float r0 = r4.f62966a
            boolean r0 = r9.d(r0)
            r8 = r8 | r0
            float r0 = r5.f62966a
            boolean r0 = r9.d(r0)
            r8 = r8 | r0
            java.lang.Object r0 = r9.A()
            if (r8 != 0) goto L80
            if (r0 != r3) goto L88
        L80:
            u0.n r0 = new u0.n
            r0.<init>(r1, r7, r4, r5)
            r9.t(r0)
        L88:
            oi.a r0 = (p308oi.a) r0
            z0.S r7 = p506z0.V.f85954a
            r9.D(r0)
            return r1
        L90:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "The refresh trigger must be greater than zero!"
            r7.<init>(r8)
            throw r7
    }

    public static final p383sc.k j(p263mc.InterfaceC5482a r11) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r11, r0)
            sc.k r1 = new sc.k
            java.lang.String r2 = r11.getTitle()
            boolean r0 = r11 instanceof p263mc.x
            r3 = 0
            if (r0 == 0) goto L14
            r0 = r11
            mc.x r0 = (p263mc.x) r0
            goto L15
        L14:
            r0 = r3
        L15:
            if (r0 == 0) goto L1c
            java.lang.String r0 = r0.getSubtitle()
            goto L1d
        L1c:
            r0 = r3
        L1d:
            boolean r4 = r11 instanceof p263mc.InterfaceC5503w
            if (r4 == 0) goto L25
            r4 = r11
            mc.w r4 = (p263mc.InterfaceC5503w) r4
            goto L26
        L25:
            r4 = r3
        L26:
            if (r4 == 0) goto L2d
            java.lang.String r4 = r4.getCaption()
            goto L2e
        L2d:
            r4 = r3
        L2e:
            java.lang.String r5 = r11.getArtworkUrl()
            boolean r6 = r11 instanceof p263mc.C5496o
            if (r6 == 0) goto L3a
            r6 = r11
            mc.o r6 = (p263mc.C5496o) r6
            goto L3b
        L3a:
            r6 = r3
        L3b:
            r7 = 1
            if (r6 == 0) goto L4c
            java.lang.Integer r6 = r6.f65405h
            if (r6 == 0) goto L4c
            int r6 = r6.intValue()
            int r6 = r6 + r7
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            goto L4d
        L4c:
            r6 = r3
        L4d:
            boolean r8 = r11 instanceof p263mc.F
            if (r8 == 0) goto L55
            r9 = r11
            mc.F r9 = (p263mc.F) r9
            goto L56
        L55:
            r9 = r3
        L56:
            if (r9 == 0) goto L7c
            java.lang.Integer r9 = r9.f65221h
            if (r9 != 0) goto L5d
            goto L6b
        L5d:
            int r10 = r9.intValue()
            if (r10 != r7) goto L6b
            r3 = 2131232381(0x7f08067d, float:1.808087E38)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            goto L7c
        L6b:
            if (r9 != 0) goto L6e
            goto L7c
        L6e:
            int r9 = r9.intValue()
            r10 = 2
            if (r9 != r10) goto L7c
            r3 = 2131232382(0x7f08067e, float:1.8080872E38)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
        L7c:
            r9 = r8
            boolean r8 = r11.isExplicit()
            if (r9 == 0) goto L91
            r9 = r11
            mc.F r9 = (p263mc.F) r9
            com.apple.android.music.mediaapi.models.MediaEntity r9 = r9.f65217d
            int r9 = r9.getContentType()
            r10 = 6
            if (r9 != r10) goto L91
        L8f:
            r9 = r7
            goto L93
        L91:
            r7 = 0
            goto L8f
        L93:
            com.apple.android.music.mediaapi.models.MediaEntity r11 = r11.a()
            int r10 = p322pc.I.c(r11)
            r7 = r3
            r3 = r0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return r1
    }

    public static final java.util.ArrayList k(int r1, java.util.List r2) {
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.List r1 = p042bi.v.G0(r2, r1)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r0 = 10
            int r0 = p042bi.p.A(r1, r0)
            r2.<init>(r0)
            java.util.Iterator r1 = r1.iterator()
        L17:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L2b
            java.lang.Object r0 = r1.next()
            mc.a r0 = (p263mc.InterfaceC5482a) r0
            sc.k r0 = j(r0)
            r2.add(r0)
            goto L17
        L2b:
            return r2
    }

    public static java.lang.String l(Je.K r5) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r1 = r5.f()
            r0.<init>(r1)
            r1 = 0
        La:
            int r2 = r5.f()
            if (r1 >= r2) goto L8f
            byte r2 = r5.d(r1)
            r3 = 34
            if (r2 == r3) goto L86
            r3 = 39
            if (r2 == r3) goto L80
            r3 = 92
            if (r2 == r3) goto L7a
            switch(r2) {
                case 7: goto L74;
                case 8: goto L6e;
                case 9: goto L68;
                case 10: goto L62;
                case 11: goto L5c;
                case 12: goto L56;
                case 13: goto L50;
                default: goto L23;
            }
        L23:
            r4 = 32
            if (r2 < r4) goto L30
            r4 = 126(0x7e, float:1.77E-43)
            if (r2 > r4) goto L30
            char r2 = (char) r2
            r0.append(r2)
            goto L8b
        L30:
            r0.append(r3)
            int r3 = r2 >>> 6
            r3 = r3 & 3
            int r3 = r3 + 48
            char r3 = (char) r3
            r0.append(r3)
            int r3 = r2 >>> 3
            r3 = r3 & 7
            int r3 = r3 + 48
            char r3 = (char) r3
            r0.append(r3)
            r2 = r2 & 7
            int r2 = r2 + 48
            char r2 = (char) r2
            r0.append(r2)
            goto L8b
        L50:
            java.lang.String r2 = "\\r"
            r0.append(r2)
            goto L8b
        L56:
            java.lang.String r2 = "\\f"
            r0.append(r2)
            goto L8b
        L5c:
            java.lang.String r2 = "\\v"
            r0.append(r2)
            goto L8b
        L62:
            java.lang.String r2 = "\\n"
            r0.append(r2)
            goto L8b
        L68:
            java.lang.String r2 = "\\t"
            r0.append(r2)
            goto L8b
        L6e:
            java.lang.String r2 = "\\b"
            r0.append(r2)
            goto L8b
        L74:
            java.lang.String r2 = "\\a"
            r0.append(r2)
            goto L8b
        L7a:
            java.lang.String r2 = "\\\\"
            r0.append(r2)
            goto L8b
        L80:
            java.lang.String r2 = "\\'"
            r0.append(r2)
            goto L8b
        L86:
            java.lang.String r2 = "\\\""
            r0.append(r2)
        L8b:
            int r1 = r1 + 1
            goto La
        L8f:
            java.lang.String r5 = r0.toString()
            return r5
    }

    public static /* synthetic */ java.util.AbstractMap.SimpleImmutableEntry m(com.google.android.gms.internal.measurement.P2 r1, Re.M3 r2) {
            java.util.AbstractMap$SimpleImmutableEntry r0 = new java.util.AbstractMap$SimpleImmutableEntry
            java.util.Objects.requireNonNull(r1)
            java.util.Objects.requireNonNull(r2)
            r0.<init>(r1, r2)
            return r0
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r2 = this;
            int r2 = r2.f3440a
            switch(r2) {
                case 4: goto L16;
                default: goto L5;
            }
        L5:
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            long r0 = r2.m()
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            return r2
        L16:
            com.google.android.gms.internal.measurement.X5 r2 = com.google.android.gms.internal.measurement.X5.f53657b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.W5 r2 = (com.google.android.gms.internal.measurement.W5) r2
            boolean r2 = r2.a()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
    }
}
