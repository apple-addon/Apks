package com.apple.android.music.ui.modal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class AnthemBottomSheetKt {
    public static final void a(O0.i r18, p308oi.l r19, p308oi.l r20, p337q7.j r21, p308oi.l r22, p482xh.Q r23, p308oi.l r24, p308oi.l r25, p506z0.InterfaceC6988n r26, int r27) {
            r1 = r18
            r2 = r19
            r3 = r20
            r9 = r21
            r5 = r22
            r6 = r23
            r7 = r24
            r0 = r27
            java.lang.String r4 = "onQueryUpdate"
            kotlin.jvm.internal.l.g(r2, r4)
            java.lang.String r4 = "onAnthemQuery"
            kotlin.jvm.internal.l.g(r3, r4)
            java.lang.String r4 = "playlistAudioPreviewState"
            kotlin.jvm.internal.l.g(r9, r4)
            java.lang.String r4 = "onEditFieldFocused"
            kotlin.jvm.internal.l.g(r5, r4)
            java.lang.String r4 = "bottomSheetState"
            kotlin.jvm.internal.l.g(r6, r4)
            java.lang.String r4 = "onSpeedChanged"
            kotlin.jvm.internal.l.g(r7, r4)
            r4 = 1104342790(0x41d2ef06, float:26.36671)
            r8 = r26
            z0.q r10 = r8.i(r4)
            r4 = r0 & 6
            if (r4 != 0) goto L46
            boolean r4 = r10.O(r1)
            if (r4 == 0) goto L43
            r4 = 4
            goto L44
        L43:
            r4 = 2
        L44:
            r4 = r4 | r0
            goto L47
        L46:
            r4 = r0
        L47:
            r8 = r0 & 48
            if (r8 != 0) goto L57
            boolean r8 = r10.C(r2)
            if (r8 == 0) goto L54
            r8 = 32
            goto L56
        L54:
            r8 = 16
        L56:
            r4 = r4 | r8
        L57:
            r8 = r0 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L67
            boolean r8 = r10.C(r3)
            if (r8 == 0) goto L64
            r8 = 256(0x100, float:3.59E-43)
            goto L66
        L64:
            r8 = 128(0x80, float:1.8E-43)
        L66:
            r4 = r4 | r8
        L67:
            r8 = r0 & 3072(0xc00, float:4.305E-42)
            if (r8 != 0) goto L77
            boolean r8 = r10.C(r9)
            if (r8 == 0) goto L74
            r8 = 2048(0x800, float:2.87E-42)
            goto L76
        L74:
            r8 = 1024(0x400, float:1.435E-42)
        L76:
            r4 = r4 | r8
        L77:
            r8 = r0 & 24576(0x6000, float:3.4438E-41)
            if (r8 != 0) goto L87
            boolean r8 = r10.C(r5)
            if (r8 == 0) goto L84
            r8 = 16384(0x4000, float:2.2959E-41)
            goto L86
        L84:
            r8 = 8192(0x2000, float:1.148E-41)
        L86:
            r4 = r4 | r8
        L87:
            r8 = 196608(0x30000, float:2.75506E-40)
            r8 = r8 & r0
            if (r8 != 0) goto L98
            boolean r8 = r10.O(r6)
            if (r8 == 0) goto L95
            r8 = 131072(0x20000, float:1.83671E-40)
            goto L97
        L95:
            r8 = 65536(0x10000, float:9.1835E-41)
        L97:
            r4 = r4 | r8
        L98:
            r8 = 1572864(0x180000, float:2.204052E-39)
            r8 = r8 & r0
            if (r8 != 0) goto La9
            boolean r8 = r10.C(r7)
            if (r8 == 0) goto La6
            r8 = 1048576(0x100000, float:1.469368E-39)
            goto La8
        La6:
            r8 = 524288(0x80000, float:7.34684E-40)
        La8:
            r4 = r4 | r8
        La9:
            r8 = 12582912(0xc00000, float:1.7632415E-38)
            r8 = r8 & r0
            if (r8 != 0) goto Lbd
            r8 = r25
            boolean r11 = r10.C(r8)
            if (r11 == 0) goto Lb9
            r11 = 8388608(0x800000, float:1.1754944E-38)
            goto Lbb
        Lb9:
            r11 = 4194304(0x400000, float:5.877472E-39)
        Lbb:
            r4 = r4 | r11
            goto Lbf
        Lbd:
            r8 = r25
        Lbf:
            r11 = 4793491(0x492493, float:6.717112E-39)
            r11 = r11 & r4
            r12 = 4793490(0x492492, float:6.71711E-39)
            if (r11 != r12) goto Ld4
            boolean r11 = r10.j()
            if (r11 != 0) goto Lcf
            goto Ld4
        Lcf:
            r10.I()
            goto L25c
        Ld4:
            z0.n$a$a r11 = p506z0.InterfaceC6988n.a.f86081a
            r12 = -1301088691(0xffffffffb272f64d, float:-1.4142256E-8)
            r10.P(r12)
            java.lang.Object r12 = r10.A()
            if (r12 != r11) goto Lea
            M0.q r12 = new M0.q
            r12.<init>()
            r10.t(r12)
        Lea:
            M0.q r12 = (M0.q) r12
            r13 = 0
            r10.Y(r13)
            z0.O0<androidx.lifecycle.C> r14 = p333q3.c.f69365a
            java.lang.Object r14 = r10.y(r14)
            androidx.lifecycle.C r14 = (androidx.lifecycle.C) r14
            androidx.lifecycle.g0 r15 = p393t3.a.a(r10)
            if (r15 == 0) goto L27a
            boolean r13 = r15 instanceof androidx.lifecycle.InterfaceC2919q
            if (r13 == 0) goto L10a
            r13 = r15
            androidx.lifecycle.q r13 = (androidx.lifecycle.InterfaceC2919q) r13
            s3.a r13 = r13.getDefaultViewModelCreationExtras()
            goto L10c
        L10a:
            s3.a$a r13 = p374s3.a.C0822a.f75177b
        L10c:
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel> r2 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.class
            vi.d r0 = r0.b(r2)
            androidx.lifecycle.b0 r0 = p393t3.b.a(r0, r15, r13, r10)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel) r0
            Qj.x0 r2 = r0.getShaderState()
            z0.t0 r2 = C4.f.c(r2, r10)
            Qj.x0 r13 = r0.getEditState()
            z0.t0 r13 = C4.f.c(r13, r10)
            kotlin.Unit r15 = kotlin.Unit.f62964a
            r16 = r2
            r2 = -1301078158(0xffffffffb2731f72, float:-1.4151611E-8)
            r10.P(r2)
            boolean r2 = r10.C(r0)
            boolean r17 = r10.C(r14)
            r2 = r2 | r17
            r17 = r2
            java.lang.Object r2 = r10.A()
            if (r17 != 0) goto L148
            if (r2 != r11) goto L151
        L148:
            com.apple.android.music.ui.modal.e r2 = new com.apple.android.music.ui.modal.e
            r3 = 0
            r2.<init>(r0, r14, r12, r3)
            r10.t(r2)
        L151:
            oi.p r2 = (p308oi.p) r2
            r0 = 0
            r10.Y(r0)
            p506z0.V.g(r15, r2, r10)
            r0 = -1301060744(0xffffffffb2736378, float:-1.4167078E-8)
            r10.P(r0)
            java.lang.Object r0 = r10.A()
            if (r0 != r11) goto L16f
            java.lang.String r0 = ""
            z0.C0 r0 = C4.f.h(r0)
            r10.t(r0)
        L16f:
            r3 = r0
            z0.t0 r3 = (p506z0.InterfaceC7000t0) r3
            r0 = 0
            r10.Y(r0)
            O0.e r2 = O0.c.a.f14339a
            m1.a0 r2 = S.C2076l.d(r2, r0)
            long r14 = r10.f86140T
            int r0 = java.lang.Long.hashCode(r14)
            z0.J0 r11 = r10.T()
            O0.i r14 = O0.h.c(r1, r10)
            o1.g$a r15 = p291o1.InterfaceC5563g.f66765I
            r15.getClass()
            o1.E$a r15 = p291o1.InterfaceC5563g.a.f66767b
            r10.G()
            r17 = r0
            boolean r0 = r10.f86139S
            if (r0 == 0) goto L19e
            r10.H(r15)
            goto L1a1
        L19e:
            r10.r()
        L1a1:
            o1.g$a$c r0 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r2, r0, r10)
            o1.g$a$e r0 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r11, r0, r10)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r17)
            o1.g$a$b r2 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r10, r0, r2)
            o1.g$a$a r0 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r10, r0)
            o1.g$a$d r0 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r14, r0, r10)
            r0 = -1060359818(0xffffffffc0cc3176, float:-6.3810377)
            r10.P(r0)
            z0.E1 r0 = Rb.n.f17008c
            java.lang.Object r2 = r10.y(r0)
            bc.l r2 = (p036bc.l) r2
            boolean r2 = r2.f35837x
            if (r2 != 0) goto L1e8
            java.lang.Object r2 = r13.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.j r2 = (com.apple.android.music.collection.mediaapi.viewmodel.j) r2
            java.lang.String r11 = "<this>"
            kotlin.jvm.internal.l.g(r2, r11)
            com.apple.android.music.collection.mediaapi.viewmodel.j r11 = com.apple.android.music.collection.mediaapi.viewmodel.j.LOADED
            if (r2 == r11) goto L1ea
            com.apple.android.music.collection.mediaapi.viewmodel.j r11 = com.apple.android.music.collection.mediaapi.viewmodel.j.REFINING
            if (r2 == r11) goto L1ea
            com.apple.android.music.collection.mediaapi.viewmodel.j r11 = com.apple.android.music.collection.mediaapi.viewmodel.j.ERROR
            if (r2 != r11) goto L1e8
            goto L1ea
        L1e8:
            r2 = 0
            goto L1fc
        L1ea:
            java.lang.Object r2 = r16.getValue()
            Ta.n0 r2 = (Ta.n0) r2
            Ta.n0$c r11 = Ta.n0.c.f21363a
            boolean r2 = kotlin.jvm.internal.l.c(r2, r11)
            if (r2 != 0) goto L1e8
            r2 = 0
            b(r10, r2)
        L1fc:
            r10.Y(r2)
            int r2 = r4 >> 12
            r2 = r2 & 14
            r2 = r2 | 24624(0x6030, float:3.4506E-41)
            int r11 = r4 << 3
            r13 = r11 & 896(0x380, float:1.256E-42)
            r2 = r2 | r13
            r13 = r11 & 7168(0x1c00, float:1.0045E-41)
            r2 = r2 | r13
            r13 = 458752(0x70000, float:6.42848E-40)
            int r14 = r4 >> 3
            r13 = r13 & r14
            r2 = r2 | r13
            r13 = 3670016(0x380000, float:5.142788E-39)
            r13 = r13 & r11
            r2 = r2 | r13
            r13 = 29360128(0x1c00000, float:7.052966E-38)
            int r4 = r4 << 12
            r4 = r4 & r13
            r2 = r2 | r4
            r4 = 234881024(0xe000000, float:1.5777218E-30)
            r4 = r4 & r11
            r2 = r2 | r4
            r4 = r19
            r11 = r10
            r10 = r8
            r8 = r6
            r6 = r12
            r12 = r2
            r2 = r5
            r5 = r20
            c(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r10 = r11
            r2 = -1060337283(0xffffffffc0cc897d, float:-6.391783)
            r10.P(r2)
            java.lang.Object r0 = r10.y(r0)
            bc.l r0 = (p036bc.l) r0
            boolean r0 = r0.f35837x
            r2 = 1
            if (r0 != 0) goto L255
            O0.i$a r0 = O0.i.a.f14365a
            float r3 = com.apple.android.music.ui.modal.L.l
            float r4 = -r3
            r5 = 0
            O0.i r0 = S.D0.c(r0, r5, r4, r2)
            O0.i r9 = S.C2062f1.f(r0, r3)
            r6 = 2
            r7 = 0
            r5 = 6
            com.apple.android.music.ui.modal.C4117p0.b(r5, r6, r7, r9, r10)
        L255:
            r0 = 0
            r10.Y(r0)
            r10.Y(r2)
        L25c:
            z0.S0 r10 = r10.a0()
            if (r10 == 0) goto L279
            com.apple.android.music.ui.modal.b r0 = new com.apple.android.music.ui.modal.b
            r2 = r19
            r3 = r20
            r4 = r21
            r5 = r22
            r6 = r23
            r7 = r24
            r8 = r25
            r9 = r27
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r10.f85921d = r0
        L279:
            return
        L27a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"
            r0.<init>(r1)
            throw r0
    }

    public static final void b(p506z0.InterfaceC6988n r9, int r10) {
            r0 = 420631978(0x191255aa, float:7.565323E-24)
            z0.q r4 = r9.i(r0)
            if (r10 != 0) goto L15
            boolean r9 = r4.j()
            if (r9 != 0) goto L10
            goto L15
        L10:
            r4.I()
            goto Lc2
        L15:
            O0.i$a r9 = O0.i.a.f14365a
            r0 = -811234918(0xffffffffcfa5899a, float:-5.554517E9)
            r4.P(r0)
            java.lang.Object r0 = r4.A()
            z0.n$a$a r7 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r7) goto L2e
            Aa.g r0 = new Aa.g
            r1 = 4
            r0.<init>(r1)
            r4.t(r0)
        L2e:
            oi.l r0 = (p308oi.l) r0
            r8 = 0
            r4.Y(r8)
            O0.i r9 = V0.L.a(r9, r0)
            O0.e r0 = O0.c.a.f14339a
            m1.a0 r0 = S.C2076l.d(r0, r8)
            long r1 = r4.f86140T
            int r1 = java.lang.Long.hashCode(r1)
            z0.J0 r2 = r4.T()
            O0.i r9 = O0.h.c(r9, r4)
            o1.g$a r3 = p291o1.InterfaceC5563g.f66765I
            r3.getClass()
            o1.E$a r3 = p291o1.InterfaceC5563g.a.f66767b
            r4.G()
            boolean r5 = r4.f86139S
            if (r5 == 0) goto L5e
            r4.H(r3)
            goto L61
        L5e:
            r4.r()
        L61:
            o1.g$a$c r3 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r0, r3, r4)
            o1.g$a$e r0 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r2, r0, r4)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            o1.g$a$b r1 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r4, r0, r1)
            o1.g$a$a r0 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r4, r0)
            o1.g$a$d r0 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r9, r0, r4)
            z0.T r9 = Ua.X.f22387a
            java.lang.Object r0 = r4.y(r9)
            Ua.c r0 = (Ua.C2452c) r0
            oi.a<V0.y> r1 = r0.f22420b
            java.lang.Object r9 = r4.y(r9)
            Ua.c r9 = (Ua.C2452c) r9
            oi.a<android.graphics.Bitmap> r2 = r9.f22421c
            r6 = 0
            r3 = 0
            r5 = 384(0x180, float:5.38E-43)
            Ua.X.c(r1, r2, r3, r4, r5, r6)
            r9 = 1154818766(0x44d522ce, float:1705.0876)
            r4.P(r9)
            java.lang.Object r9 = r4.A()
            if (r9 != r7) goto Lac
            Sa.g r9 = new Sa.g
            r0 = 4
            r9.<init>(r0)
            r4.t(r9)
        Lac:
            oi.a r9 = (p308oi.a) r9
            r4.Y(r8)
            Ta.h$b r0 = new Ta.h$b
            long r1 = V0.C2558y.f23304b
            r0.<init>(r1)
            r1 = 6
            r2 = 16
            Ta.a0.a(r9, r0, r2, r4, r1)
            r9 = 1
            r4.Y(r9)
        Lc2:
            z0.S0 r9 = r4.a0()
            if (r9 == 0) goto Ld0
            com.apple.android.music.ui.modal.d r0 = new com.apple.android.music.ui.modal.d
            r1 = 0
            r0.<init>(r10, r1)
            r9.f85921d = r0
        Ld0:
            return
    }

    public static final void c(p308oi.l r31, p506z0.InterfaceC7000t0 r32, p308oi.l r33, p308oi.l r34, M0.q r35, p308oi.l r36, p482xh.Q r37, p337q7.j r38, p308oi.l r39, p506z0.InterfaceC6988n r40, int r41) {
            r6 = r36
            r10 = r41
            r0 = -1619312524(0xffffffff9f7b4074, float:-5.3204632E-20)
            r1 = r40
            z0.q r14 = r1.i(r0)
            r0 = r10 & 6
            if (r0 != 0) goto L1e
            r0 = r31
            boolean r2 = r14.C(r0)
            if (r2 == 0) goto L1b
            r2 = 4
            goto L1c
        L1b:
            r2 = 2
        L1c:
            r2 = r2 | r10
            goto L21
        L1e:
            r0 = r31
            r2 = r10
        L21:
            r3 = r10 & 48
            if (r3 != 0) goto L34
            r3 = r32
            boolean r4 = r14.O(r3)
            if (r4 == 0) goto L30
            r4 = 32
            goto L32
        L30:
            r4 = 16
        L32:
            r2 = r2 | r4
            goto L36
        L34:
            r3 = r32
        L36:
            r4 = r10 & 384(0x180, float:5.38E-43)
            if (r4 != 0) goto L49
            r4 = r33
            boolean r5 = r14.C(r4)
            if (r5 == 0) goto L45
            r5 = 256(0x100, float:3.59E-43)
            goto L47
        L45:
            r5 = 128(0x80, float:1.8E-43)
        L47:
            r2 = r2 | r5
            goto L4b
        L49:
            r4 = r33
        L4b:
            r5 = r10 & 3072(0xc00, float:4.305E-42)
            if (r5 != 0) goto L5e
            r5 = r34
            boolean r7 = r14.C(r5)
            if (r7 == 0) goto L5a
            r7 = 2048(0x800, float:2.87E-42)
            goto L5c
        L5a:
            r7 = 1024(0x400, float:1.435E-42)
        L5c:
            r2 = r2 | r7
            goto L60
        L5e:
            r5 = r34
        L60:
            r7 = r10 & 24576(0x6000, float:3.4438E-41)
            if (r7 != 0) goto L73
            r7 = r35
            boolean r8 = r14.O(r7)
            if (r8 == 0) goto L6f
            r8 = 16384(0x4000, float:2.2959E-41)
            goto L71
        L6f:
            r8 = 8192(0x2000, float:1.148E-41)
        L71:
            r2 = r2 | r8
            goto L75
        L73:
            r7 = r35
        L75:
            r8 = 196608(0x30000, float:2.75506E-40)
            r8 = r8 & r10
            if (r8 != 0) goto L86
            boolean r8 = r14.C(r6)
            if (r8 == 0) goto L83
            r8 = 131072(0x20000, float:1.83671E-40)
            goto L85
        L83:
            r8 = 65536(0x10000, float:9.1835E-41)
        L85:
            r2 = r2 | r8
        L86:
            r8 = 1572864(0x180000, float:2.204052E-39)
            r8 = r8 & r10
            if (r8 != 0) goto L9a
            r8 = r37
            boolean r11 = r14.O(r8)
            if (r11 == 0) goto L96
            r11 = 1048576(0x100000, float:1.469368E-39)
            goto L98
        L96:
            r11 = 524288(0x80000, float:7.34684E-40)
        L98:
            r2 = r2 | r11
            goto L9c
        L9a:
            r8 = r37
        L9c:
            r11 = 12582912(0xc00000, float:1.7632415E-38)
            r11 = r11 & r10
            if (r11 != 0) goto Lb0
            r11 = r38
            boolean r12 = r14.C(r11)
            if (r12 == 0) goto Lac
            r12 = 8388608(0x800000, float:1.1754944E-38)
            goto Lae
        Lac:
            r12 = 4194304(0x400000, float:5.877472E-39)
        Lae:
            r2 = r2 | r12
            goto Lb2
        Lb0:
            r11 = r38
        Lb2:
            r12 = 100663296(0x6000000, float:2.4074124E-35)
            r12 = r12 & r10
            if (r12 != 0) goto Lc6
            r12 = r39
            boolean r13 = r14.C(r12)
            if (r13 == 0) goto Lc2
            r13 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lc4
        Lc2:
            r13 = 33554432(0x2000000, float:9.403955E-38)
        Lc4:
            r2 = r2 | r13
            goto Lc8
        Lc6:
            r12 = r39
        Lc8:
            r13 = 38347923(0x2492493, float:1.4777644E-37)
            r13 = r13 & r2
            r15 = 38347922(0x2492492, float:1.4777643E-37)
            if (r13 != r15) goto Ldd
            boolean r13 = r14.j()
            if (r13 != 0) goto Ld8
            goto Ldd
        Ld8:
            r14.I()
            goto L3e0
        Ldd:
            z0.n$a$a r13 = p506z0.InterfaceC6988n.a.f86081a
            z0.E1 r15 = p312p1.C5675o0.f67967i
            java.lang.Object r15 = r14.y(r15)
            T0.o r15 = (T0.InterfaceC2347o) r15
            z0.E1 r1 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r1 = r14.y(r1)
            r24 = r1
            android.content.Context r24 = (android.content.Context) r24
            androidx.lifecycle.g0 r1 = p393t3.a.a(r14)
            if (r1 == 0) goto L3fe
            boolean r9 = r1 instanceof androidx.lifecycle.InterfaceC2919q
            if (r9 == 0) goto L103
            r9 = r1
            androidx.lifecycle.q r9 = (androidx.lifecycle.InterfaceC2919q) r9
            s3.a r9 = r9.getDefaultViewModelCreationExtras()
            goto L105
        L103:
            s3.a$a r9 = p374s3.a.C0822a.f75177b
        L105:
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            r17 = r2
            java.lang.Class<com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel> r2 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.class
            vi.d r0 = r0.b(r2)
            androidx.lifecycle.b0 r0 = p393t3.b.a(r0, r1, r9, r14)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel) r0
            Qj.x0 r1 = r0.getEditState()
            z0.t0 r1 = C4.f.c(r1, r14)
            Qj.x0 r2 = r0.getMotionEnabled()
            z0.t0 r27 = C4.f.c(r2, r14)
            r2 = -1676129901(0xffffffff9c184993, float:-5.0387674E-22)
            r14.P(r2)
            java.lang.Object r2 = r14.A()
            if (r2 != r13) goto L139
            M0.q r2 = new M0.q
            r2.<init>()
            r14.t(r2)
        L139:
            M0.q r2 = (M0.q) r2
            r9 = 0
            r3 = -1676127777(0xffffffff9c1851df, float:-5.0398397E-22)
            java.lang.Object r3 = J3.C.d(r3, r14, r9)
            if (r3 != r13) goto L14e
            java.lang.String r3 = ""
            z0.C0 r3 = C4.f.h(r3)
            r14.t(r3)
        L14e:
            r22 = r3
            z0.t0 r22 = (p506z0.InterfaceC7000t0) r22
            r14.Y(r9)
            java.lang.Object r3 = r22.getValue()
            r9 = -1676125506(0xffffffff9c185abe, float:-5.0409863E-22)
            r14.P(r9)
            java.lang.Object r9 = r14.A()
            r12 = 0
            if (r9 != r13) goto L16e
            com.apple.android.music.ui.modal.f r9 = new com.apple.android.music.ui.modal.f
            r9.<init>(r2, r12)
            r14.t(r9)
        L16e:
            oi.p r9 = (p308oi.p) r9
            r12 = 0
            r14.Y(r12)
            p506z0.V.g(r3, r9, r14)
            java.lang.Object r3 = r1.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.j r3 = (com.apple.android.music.collection.mediaapi.viewmodel.j) r3
            r9 = -1676121557(0xffffffff9c186a2b, float:-5.04298E-22)
            r14.P(r9)
            boolean r9 = r14.O(r1)
            r12 = 458752(0x70000, float:6.42848E-40)
            r12 = r17 & r12
            r17 = r15
            r15 = 131072(0x20000, float:1.83671E-40)
            if (r12 != r15) goto L193
            r12 = 1
            goto L194
        L193:
            r12 = 0
        L194:
            r9 = r9 | r12
            java.lang.Object r12 = r14.A()
            if (r9 != 0) goto L1a0
            if (r12 != r13) goto L19e
            goto L1a0
        L19e:
            r9 = 0
            goto L1a9
        L1a0:
            com.apple.android.music.ui.modal.h r12 = new com.apple.android.music.ui.modal.h
            r9 = 0
            r12.<init>(r2, r6, r1, r9)
            r14.t(r12)
        L1a9:
            oi.p r12 = (p308oi.p) r12
            r2 = 0
            r14.Y(r2)
            p506z0.V.g(r3, r12, r14)
            K.p1 r2 = K.i1.b(r14)
            r3 = -1676102954(0xffffffff9c18b2d6, float:-5.052372E-22)
            r14.P(r3)
            java.lang.Object r3 = r14.A()
            if (r3 != r13) goto L1cf
            K.k1 r3 = new K.k1
            r12 = 6
            r3.<init>(r2, r12)
            z0.M r3 = C4.f.f(r3)
            r14.t(r3)
        L1cf:
            z0.D1 r3 = (p506z0.D1) r3
            r12 = 0
            r14.Y(r12)
            z0.E1 r12 = p312p1.C5675o0.f67966h
            java.lang.Object r12 = r14.y(r12)
            O1.c r12 = (O1.c) r12
            float r15 = com.apple.android.music.ui.modal.L.f50712a
            float r12 = r12.A1(r15)
            java.lang.Object r3 = r3.getValue()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            r15 = 0
            if (r3 == 0) goto L1f2
            r3 = r15
            goto L1fa
        L1f2:
            z0.A0 r3 = r2.f9759a
            int r3 = r3.p()
            float r3 = (float) r3
            float r3 = r3 + r12
        L1fa:
            r12 = 0
            r16 = r13
            java.lang.String r13 = "topFadeHeight"
            r18 = r15
            r15 = 3072(0xc00, float:4.305E-42)
            r20 = r16
            r16 = 22
            r29 = r2
            r11 = r3
            r2 = r9
            r9 = r17
            r3 = r20
            z0.D1 r30 = I.C1239g.b(r11, r12, r13, r14, r15, r16)
            z0.t0 r11 = r0.getLoadingText()
            java.lang.Object r11 = r11.getValue()
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r12 = r1.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.j r12 = (com.apple.android.music.collection.mediaapi.viewmodel.j) r12
            r13 = -1676087736(0xffffffff9c18ee48, float:-5.0600553E-22)
            r14.P(r13)
            boolean r11 = r14.O(r11)
            boolean r12 = r14.O(r12)
            r11 = r11 | r12
            java.lang.Object r12 = r14.A()
            if (r11 != 0) goto L23a
            if (r12 != r3) goto L247
        L23a:
            F7.z r11 = new F7.z
            r12 = 3
            r11.<init>(r0, r12, r1)
            z0.M r12 = C4.f.f(r11)
            r14.t(r12)
        L247:
            z0.D1 r12 = (p506z0.D1) r12
            r11 = 0
            r14.Y(r11)
            java.lang.Object[] r13 = new java.lang.Object[r11]
            r11 = -1676075850(0xffffffff9c191cb6, float:-5.066056E-22)
            r14.P(r11)
            java.lang.Object r11 = r14.A()
            if (r11 != r3) goto L264
            Sa.e r11 = new Sa.e
            r15 = 4
            r11.<init>(r15)
            r14.t(r11)
        L264:
            oi.a r11 = (p308oi.a) r11
            r15 = 0
            r14.Y(r15)
            r15 = 48
            java.lang.Object r11 = L0.d.d(r13, r11, r14, r15)
            z0.t0 r11 = (p506z0.InterfaceC7000t0) r11
            z0.t0 r13 = r0.getLoadingText()
            java.lang.Object r13 = r13.getValue()
            java.lang.Object r15 = r1.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.j r15 = (com.apple.android.music.collection.mediaapi.viewmodel.j) r15
            r2 = -1676072688(0xffffffff9c192910, float:-5.0676526E-22)
            r14.P(r2)
            boolean r2 = r14.O(r1)
            boolean r16 = r14.O(r11)
            r2 = r2 | r16
            boolean r16 = r14.C(r0)
            r2 = r2 | r16
            r16 = r2
            java.lang.Object r2 = r14.A()
            if (r16 != 0) goto L2a0
            if (r2 != r3) goto L2a9
        L2a0:
            com.apple.android.music.ui.modal.i r2 = new com.apple.android.music.ui.modal.i
            r4 = 0
            r2.<init>(r0, r1, r11, r4)
            r14.t(r2)
        L2a9:
            oi.p r2 = (p308oi.p) r2
            r4 = 0
            r14.Y(r4)
            p506z0.V.f(r13, r15, r2, r14)
            r2 = -1676054239(0xffffffff9c197121, float:-5.076967E-22)
            r14.P(r2)
            java.lang.Object r2 = r14.A()
            if (r2 != r3) goto L2c6
            z0.A0 r2 = new z0.A0
            r2.<init>(r4)
            r14.t(r2)
        L2c6:
            r21 = r2
            z0.r0 r21 = (p506z0.InterfaceC6996r0) r21
            r14.Y(r4)
            O0.i$a r2 = O0.i.a.f14365a
            r4 = 1065353216(0x3f800000, float:1.0)
            O0.i r2 = S.C2062f1.e(r2, r4)
            O0.i r2 = S.C2062f1.c(r2, r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            r13 = -1676048909(0xffffffff9c1985f3, float:-5.079658E-22)
            r14.P(r13)
            boolean r13 = r14.C(r9)
            java.lang.Object r15 = r14.A()
            if (r13 != 0) goto L2ed
            if (r15 != r3) goto L2f5
        L2ed:
            com.apple.android.music.ui.modal.j r15 = new com.apple.android.music.ui.modal.j
            r15.<init>(r9)
            r14.t(r15)
        L2f5:
            androidx.compose.ui.input.pointer.PointerInputEventHandler r15 = (androidx.compose.ui.input.pointer.PointerInputEventHandler) r15
            r3 = 0
            r14.Y(r3)
            O0.i r2 = p173i1.M.b(r2, r4, r15)
            float r4 = com.apple.android.music.ui.modal.L.f50721j
            r9 = 2
            r13 = 0
            O0.i r2 = S.O0.h(r2, r4, r13, r9)
            S.e$l r4 = S.C2057e.f18733c
            O0.e$a r9 = O0.c.a.f14350m
            S.z r4 = S.C2099x.a(r4, r9, r14, r3)
            r23 = r0
            r28 = r1
            long r0 = r14.f86140T
            int r0 = java.lang.Long.hashCode(r0)
            z0.J0 r1 = r14.T()
            O0.i r2 = O0.h.c(r2, r14)
            o1.g$a r3 = p291o1.InterfaceC5563g.f66765I
            r3.getClass()
            o1.E$a r3 = p291o1.InterfaceC5563g.a.f66767b
            r14.G()
            boolean r9 = r14.f86139S
            if (r9 == 0) goto L333
            r14.H(r3)
            goto L336
        L333:
            r14.r()
        L336:
            o1.g$a$c r3 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r4, r3, r14)
            o1.g$a$e r3 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r1, r3, r14)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            o1.g$a$b r1 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r14, r0, r1)
            o1.g$a$a r0 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r14, r0)
            o1.g$a$d r0 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r2, r0, r14)
            java.lang.Object r0 = r12.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            r0.getClass()
            com.apple.android.music.ui.modal.l r15 = new com.apple.android.music.ui.modal.l
            r16 = r31
            r18 = r32
            r19 = r33
            r17 = r39
            r20 = r5
            r25 = r8
            r26 = r11
            r15.<init>(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            r1 = -695551333(0xffffffffd68aba9b, float:-7.6267035E13)
            r2 = 1
            H0.h r17 = H0.i.c(r1, r2, r15, r14)
            r15 = 0
            r16 = 0
            r12 = 0
            r13 = 0
            r18 = r14
            r14 = 0
            r19 = 1572864(0x180000, float:2.204052E-39)
            r20 = 62
            r11 = r0
            H.C1155c.b(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            r14 = r18
            r0 = 1552560325(0x5c8a30c5, float:3.1117736E17)
            r14.P(r0)
            java.lang.Object r0 = r37.b()
            com.apple.android.music.ui.modal.u0 r1 = com.apple.android.music.ui.modal.EnumC4126u0.COLLAPSED
            if (r0 != r1) goto L3a7
            z0.E1 r0 = Rb.n.f17008c
            java.lang.Object r0 = r14.y(r0)
            bc.l r0 = (p036bc.l) r0
            boolean r0 = r0.f35837x
            if (r0 == 0) goto L3a4
            goto L3a7
        L3a4:
            r11 = 0
        L3a5:
            r12 = 0
            goto L3a9
        L3a7:
            r11 = r2
            goto L3a5
        L3a9:
            r14.Y(r12)
            r0 = 3
            r9 = 0
            H.N0 r13 = H.C1182p0.e(r9, r0)
            H.P0 r0 = H.C1182p0.f(r9, r0)
            com.apple.android.music.ui.modal.m r15 = new com.apple.android.music.ui.modal.m
            r19 = r38
            r20 = r7
            r16 = r23
            r21 = r28
            r17 = r29
            r18 = r30
            r15.<init>(r16, r17, r18, r19, r20, r21)
            r1 = -1544344730(0xffffffffa3f32b66, float:-2.6364493E-17)
            H0.h r16 = H0.i.c(r1, r2, r15, r14)
            r12 = 0
            r15 = 0
            r18 = 1600518(0x186c06, float:2.242803E-39)
            r19 = 18
            r17 = r14
            r14 = r0
            H.S.f(r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r14 = r17
            r14.Y(r2)
        L3e0:
            z0.S0 r11 = r14.a0()
            if (r11 == 0) goto L3fd
            com.apple.android.music.ui.modal.c r0 = new com.apple.android.music.ui.modal.c
            r1 = r31
            r2 = r32
            r3 = r33
            r4 = r34
            r5 = r35
            r7 = r37
            r8 = r38
            r9 = r39
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r11.f85921d = r0
        L3fd:
            return
        L3fe:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"
            r0.<init>(r1)
            throw r0
    }
}
