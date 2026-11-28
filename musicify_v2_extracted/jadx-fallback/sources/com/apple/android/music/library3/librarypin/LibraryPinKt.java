package com.apple.android.music.library3.librarypin;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class LibraryPinKt {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<S.A, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f44661a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f44662b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f44663c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.String> f44664d;

        public a(java.lang.String r1, java.lang.String r2, com.apple.android.music.mediaapi.models.MediaEntity r3, boolean r4, long r5, p506z0.InterfaceC7000t0<java.lang.String> r7) {
                r0 = this;
                r0.<init>()
                r0.f44661a = r3
                r0.f44662b = r4
                r0.f44663c = r5
                r0.f44664d = r7
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(S.A r20, p506z0.InterfaceC6988n r21, java.lang.Integer r22) {
                r19 = this;
                r0 = r19
                r1 = r20
                S.A r1 = (S.A) r1
                r15 = r21
                z0.n r15 = (p506z0.InterfaceC6988n) r15
                r2 = r22
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                java.lang.String r3 = "$this$Card"
                kotlin.jvm.internal.l.g(r1, r3)
                r1 = r2 & 17
                r2 = 16
                if (r1 != r2) goto L29
                boolean r1 = r15.j()
                if (r1 != 0) goto L24
                goto L29
            L24:
                r15.I()
                goto L146
            L29:
                O0.i$a r1 = O0.i.a.f14365a
                r2 = 1065353216(0x3f800000, float:1.0)
                O0.i r3 = S.C2062f1.e(r1, r2)
                O0.i r2 = S.C2062f1.c(r3, r2)
                O0.e r3 = O0.c.a.f14343e
                r4 = 0
                m1.a0 r3 = S.C2076l.d(r3, r4)
                long r5 = r15.m()
                int r5 = java.lang.Long.hashCode(r5)
                z0.J0 r6 = r15.q()
                O0.i r2 = O0.h.c(r2, r15)
                o1.g$a r7 = p291o1.InterfaceC5563g.f66765I
                r7.getClass()
                o1.E$a r7 = p291o1.InterfaceC5563g.a.f66767b
                z0.c r8 = r15.k()
                if (r8 == 0) goto L149
                r15.G()
                boolean r8 = r15.g()
                if (r8 == 0) goto L66
                r15.H(r7)
                goto L69
            L66:
                r15.r()
            L69:
                o1.g$a$c r7 = p291o1.InterfaceC5563g.a.f66771f
                p506z0.H1.c(r3, r7, r15)
                o1.g$a$e r3 = p291o1.InterfaceC5563g.a.f66770e
                p506z0.H1.c(r6, r3, r15)
                java.lang.Integer r3 = java.lang.Integer.valueOf(r5)
                o1.g$a$b r5 = p291o1.InterfaceC5563g.a.f66772g
                p506z0.H1.a(r15, r3, r5)
                o1.g$a$a r3 = p291o1.InterfaceC5563g.a.f66773h
                p506z0.H1.b(r15, r3)
                o1.g$a$d r3 = p291o1.InterfaceC5563g.a.f66769d
                p506z0.H1.c(r2, r3, r15)
                com.apple.android.music.mediaapi.models.MediaEntity r2 = r0.f44661a
                r2.getImageAspectRatio()
                z0.E1 r3 = Rb.n.f17009d
                java.lang.Object r3 = r15.y(r3)
                bc.a r3 = (p036bc.a) r3
                long r5 = r3.f35637X
                int r3 = F3.m.L(r5)
                android.graphics.drawable.ColorDrawable r8 = new android.graphics.drawable.ColorDrawable
                r8.<init>(r3)
                float r3 = r2.getImageAspectRatio()
                O0.i r1 = S.J0.a(r1, r3, r4)
                r3 = 41153867(0x273f54b, float:1.7923216E-37)
                r15.P(r3)
                int r3 = r2.getContentType()
                r5 = 2
                if (r3 == r5) goto Lc4
                r6 = 6
                if (r3 == r6) goto Lc1
                z0.E1 r3 = Rb.n.f17011f
                java.lang.Object r3 = r15.y(r3)
                bc.f r3 = (p036bc.f) r3
                a0.g r3 = r3.f35682g
                goto Lc6
            Lc1:
                a0.g r3 = p003a0.h.f28635a
                goto Lc6
            Lc4:
                V0.a0$a r3 = V0.a0.f23213a
            Lc6:
                r15.J()
                O0.i r1 = Kf.f.f(r1, r3)
                int r3 = r2.getContentType()
                if (r3 != r5) goto Lda
                j7.a r3 = p199j7.a.BOUNDED_BOX
                java.lang.String r3 = r3.a()
                goto Le0
            Lda:
                j7.a r3 = p199j7.a.SPECIFIC_RECTANGLE
                java.lang.String r3 = r3.a()
            Le0:
                z0.t0<java.lang.String> r6 = r0.f44664d
                java.lang.Object r7 = r6.getValue()
                java.lang.String r7 = (java.lang.String) r7
                boolean r9 = r0.f44662b
                if (r9 == 0) goto Lef
                m1.k$a$d r5 = p252m1.InterfaceC5453k.a.f64982d
                goto Lfa
            Lef:
                int r9 = r2.getContentType()
                if (r9 != r5) goto Lf8
                m1.k$a$a r5 = p252m1.InterfaceC5453k.a.f64979a
                goto Lfa
            Lf8:
                m1.k$a$e r5 = p252m1.InterfaceC5453k.a.f64980b
            Lfa:
                int r9 = com.apple.android.music.utils.C4170q0.c(r2)
                Z0.c r12 = p411u1.c.a(r9, r15, r4)
                U0.f r13 = new U0.f
                long r9 = r0.f44663c
                r13.<init>(r9)
                r0 = -87369327(0xfffffffffacad991, float:-5.2662837E35)
                r15.P(r0)
                boolean r0 = r15.C(r2)
                boolean r4 = r15.O(r6)
                r0 = r0 | r4
                java.lang.Object r4 = r15.A()
                if (r0 != 0) goto L122
                z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
                if (r4 != r0) goto L12b
            L122:
                W.u r4 = new W.u
                r0 = 1
                r4.<init>(r2, r0, r6)
                r15.t(r4)
            L12b:
                r14 = r4
                oi.l r14 = (p308oi.l) r14
                r15.J()
                r17 = 8
                r18 = 658(0x292, float:9.22E-43)
                r4 = r7
                r7 = r5
                r5 = r3
                r3 = 0
                r6 = 0
                r9 = 0
                r10 = 3
                r11 = 0
                r16 = 0
                r2 = r1
                Sb.F0.a(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
                r15.u()
            L146:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
            L149:
                Nj.K.g()
                r0 = 0
                throw r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements androidx.compose.ui.input.pointer.PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<kotlin.Unit> f44665a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<kotlin.Unit> f44666b;

        public c(p308oi.a<kotlin.Unit> r1, p308oi.a<kotlin.Unit> r2) {
                r0 = this;
                r0.<init>()
                r0.f44665a = r1
                r0.f44666b = r2
                return
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final java.lang.Object invoke(p173i1.E r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
                r6 = this;
                Ck.k0 r1 = new Ck.k0
                oi.a<kotlin.Unit> r0 = r6.f44665a
                r2 = 4
                r1.<init>(r0, r2)
                Ck.l0 r3 = new Ck.l0
                oi.a<kotlin.Unit> r6 = r6.f44666b
                r0 = 5
                r3.<init>(r6, r0)
                r5 = 5
                r2 = 0
                r0 = r7
                r4 = r8
                java.lang.Object r6 = O.n1.e(r0, r1, r2, r3, r4, r5)
                fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
                if (r6 != r7) goto L1d
                return r6
            L1d:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e {
    }

    public static final void a(com.apple.android.music.mediaapi.models.MediaEntity r21, p506z0.InterfaceC6988n r22, int r23) {
            r3 = r21
            r8 = r23
            r9 = 0
            r0 = -345339190(0xffffffffeb6a8aca, float:-2.8354405E26)
            r1 = r22
            z0.q r14 = r1.i(r0)
            r0 = 6
            r1 = r8 & 6
            r2 = 2
            if (r1 != 0) goto L1f
            boolean r1 = r14.C(r3)
            if (r1 == 0) goto L1c
            r1 = 4
            goto L1d
        L1c:
            r1 = r2
        L1d:
            r1 = r1 | r8
            goto L20
        L1f:
            r1 = r8
        L20:
            r1 = r1 & 3
            if (r1 != r2) goto L30
            boolean r1 = r14.j()
            if (r1 != 0) goto L2b
            goto L30
        L2b:
            r14.I()
            goto L1e1
        L30:
            r1 = -1020992273(0xffffffffc324e4ef, float:-164.89427)
            r14.P(r1)
            java.lang.Object r1 = r14.A()
            z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
            r5 = 0
            if (r1 != r4) goto L50
            java.lang.Class<com.apple.android.music.library3.librarypin.LibraryPinKt$b> r1 = com.apple.android.music.library3.librarypin.LibraryPinKt.b.class
            java.lang.reflect.Method r1 = r1.getEnclosingMethod()
            if (r1 == 0) goto L4c
            java.lang.String r1 = r1.getName()
            goto L4d
        L4c:
            r1 = r5
        L4d:
            r14.t(r1)
        L50:
            java.lang.String r1 = (java.lang.String) r1
            r14.Y(r9)
            com.apple.android.music.common.N r6 = com.apple.android.music.common.N.INSTANCE
            r6.getClass()
            java.lang.String r7 = com.apple.android.music.common.N.s(r3)
            z0.O0<androidx.lifecycle.C> r10 = p333q3.c.f69365a
            java.lang.Object r10 = r14.y(r10)
            androidx.lifecycle.C r10 = (androidx.lifecycle.C) r10
            r3.getTitle()
            r3.getId()
            r3.getPersistentId()
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r11 = r3.getLibraryAttributes()
            if (r11 == 0) goto L78
            r11.getPinAction()
        L78:
            r3.getFetchableArtworkToken()
            java.lang.String r11 = r3.getId()
            r12 = -1020974430(0xffffffffc3252aa2, float:-165.16653)
            r14.P(r12)
            boolean r11 = r14.O(r11)
            java.lang.Object r12 = r14.A()
            if (r11 != 0) goto L91
            if (r12 != r4) goto L98
        L91:
            z0.C0 r12 = C4.f.h(r7)
            r14.t(r12)
        L98:
            r11 = r12
            z0.t0 r11 = (p506z0.InterfaceC7000t0) r11
            r14.Y(r9)
            boolean r17 = r3.isUserCreatedPlaylist()
            r12 = -1020969226(0xffffffffc3253ef6, float:-165.24594)
            r14.P(r12)
            if (r7 == 0) goto Lb0
            int r12 = r7.length()
            if (r12 != 0) goto Lfd
        Lb0:
            com.apple.android.music.model.CollectionItemView r5 = r3.toCollectionItemView(r5, r9)
            if (r5 != 0) goto Lb7
            goto Lfd
        Lb7:
            com.apple.android.music.model.extensions.DelegatingCollectionItemView r12 = new com.apple.android.music.model.extensions.DelegatingCollectionItemView
            r12.<init>(r5)
            java.util.Map r5 = r3.getAllArtworkTokens()
            com.apple.android.music.model.ArtworkVariantType r13 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
            boolean r5 = r5.containsKey(r13)
            if (r5 == 0) goto Lc9
            goto Lcb
        Lc9:
            com.apple.android.music.model.ArtworkVariantType r13 = com.apple.android.music.model.ArtworkVariantType.PORTRAIT
        Lcb:
            r6.x(r12, r13)
            androidx.lifecycle.H r5 = r12.getLiveImageUrls()
            r6 = -971780175(0xffffffffc613cfb1, float:-9459.923)
            r14.P(r6)
            boolean r6 = r14.O(r11)
            java.lang.Object r13 = r14.A()
            if (r6 != 0) goto Le4
            if (r13 != r4) goto Lf2
        Le4:
            W.n r4 = new W.n
            r6 = 7
            r4.<init>(r11, r6)
            com.apple.android.music.library3.librarypin.LibraryPinKt$sam$androidx_lifecycle_Observer$0 r13 = new com.apple.android.music.library3.librarypin.LibraryPinKt$sam$androidx_lifecycle_Observer$0
            r13.<init>(r4)
            r14.t(r13)
        Lf2:
            androidx.lifecycle.K r13 = (androidx.lifecycle.K) r13
            r14.Y(r9)
            r5.observe(r10, r13)
            r12.notifyInitialImageUrl()
        Lfd:
            r14.Y(r9)
            int r4 = r3.getContentType()
            r5 = 1551841360(0x5c7f3850, float:2.8735214E17)
            r14.P(r5)
            z0.T r5 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29971a
            java.lang.Object r5 = r14.y(r5)
            android.content.res.Configuration r5 = (android.content.res.Configuration) r5
            int r5 = r5.screenWidthDp
            float r5 = (float) r5
            float r5 = com.apple.android.music.utils.ExtensionsKt.B(r5, r14)
            r6 = -494547876(0xffffffffe285cc5c, float:-1.2340713E21)
            r14.P(r6)
            z0.E1 r6 = Rb.n.f17008c
            java.lang.Object r6 = r14.y(r6)
            bc.l r6 = (p036bc.l) r6
            oi.q<W8.c, z0.n, java.lang.Integer, W8.b> r6 = r6.f35816a
            W8.c r10 = W8.c.lsm6
            java.lang.Integer r12 = java.lang.Integer.valueOf(r0)
            java.lang.Object r6 = r6.invoke(r10, r14, r12)
            W8.b r6 = (W8.b) r6
            float r6 = r6.f24803c
            int r6 = (int) r6
            r14.Y(r9)
            float r6 = (float) r6
            float r5 = r5 / r6
            int r5 = (int) r5
            java.util.concurrent.atomic.AtomicReference<Ic.f> r6 = p179i7.e.f59690a
            int r6 = r5 % 50
            if (r6 == 0) goto L147
            int r6 = 50 - r6
            int r5 = r5 + r6
        L147:
            if (r4 != r2) goto L14c
            int r2 = r5 / 2
            goto L14d
        L14c:
            r2 = r5
        L14d:
            float r4 = (float) r5
            float r2 = (float) r2
            int r4 = java.lang.Float.floatToRawIntBits(r4)
            long r4 = (long) r4
            int r2 = java.lang.Float.floatToRawIntBits(r2)
            long r12 = (long) r2
            r2 = 32
            long r4 = r4 << r2
            r15 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r12 = r12 & r15
            long r5 = r4 | r12
            r14.Y(r9)
            O0.i$a r2 = O0.i.a.f14365a
            r4 = 1065353216(0x3f800000, float:1.0)
            O0.i r18 = S.J0.a(r2, r4, r9)
            z0.E1 r2 = Rb.n.f17009d
            java.lang.Object r4 = r14.y(r2)
            bc.a r4 = (p036bc.a) r4
            long r12 = r4.f35636W
            java.lang.Object r4 = r14.y(r2)
            bc.a r4 = (p036bc.a) r4
            long r9 = r4.f35636W
            r15 = 0
            r16 = 12
            r4 = r11
            r19 = r12
            r12 = r9
            r10 = r19
            w0.N r12 = p446w0.O.a(r10, r12, r14, r15, r16)
            r9 = 2131165653(0x7f0701d5, float:1.794553E38)
            float r9 = E1.M.f(r14, r9)
            java.lang.Object r2 = r14.y(r2)
            bc.a r2 = (p036bc.a) r2
            long r10 = r2.f35629P
            K.M r9 = Bd.c.b(r10, r9)
            r2 = -1020913292(0xffffffffc3261974, float:-166.09943)
            r14.P(r2)
            int r2 = r3.getContentType()
            if (r2 != r0) goto L1b2
            a0.g r0 = p003a0.h.f28635a
        L1af:
            r11 = r0
            r0 = 0
            goto L1bd
        L1b2:
            z0.E1 r0 = Rb.n.f17011f
            java.lang.Object r0 = r14.y(r0)
            bc.f r0 = (p036bc.f) r0
            a0.g r0 = r0.f35682g
            goto L1af
        L1bd:
            r14.Y(r0)
            com.apple.android.music.library3.librarypin.LibraryPinKt$a r0 = new com.apple.android.music.library3.librarypin.LibraryPinKt$a
            r2 = r7
            r7 = r4
            r4 = r17
            r0.<init>(r1, r2, r3, r4, r5, r7)
            r1 = 130601752(0x7c8d318, float:3.0216725E-34)
            r2 = 1
            H0.h r15 = H0.i.c(r1, r2, r0, r14)
            r10 = r18
            r18 = 8
            r13 = 0
            r17 = 196614(0x30006, float:2.75515E-40)
            r16 = r14
            r14 = r9
            p446w0.T.a(r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r14 = r16
        L1e1:
            z0.S0 r0 = r14.a0()
            if (r0 == 0) goto L1ef
            com.apple.android.music.library3.librarypin.n r1 = new com.apple.android.music.library3.librarypin.n
            r2 = 0
            r1.<init>(r8, r2, r3)
            r0.f85921d = r1
        L1ef:
            return
    }

    public static final void b(Ck.InterfaceC1032q r48, com.apple.android.music.mediaapi.models.MediaEntity r49, p308oi.a<kotlin.Unit> r50, p308oi.a<kotlin.Unit> r51, p308oi.a<kotlin.Unit> r52, boolean r53, p308oi.l<? super com.apple.android.music.mediaapi.models.MediaEntity, kotlin.Unit> r54, p506z0.InterfaceC6988n r55, int r56) {
            r0 = r48
            r6 = r49
            r7 = r50
            r8 = r51
            r9 = r52
            r2 = r53
            r10 = r54
            r11 = r56
            r13 = 48
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.l.g(r0, r1)
            java.lang.String r1 = "saveNewItemPositions"
            kotlin.jvm.internal.l.g(r7, r1)
            java.lang.String r1 = "onClickItem"
            kotlin.jvm.internal.l.g(r8, r1)
            java.lang.String r1 = "onLongClickItem"
            kotlin.jvm.internal.l.g(r9, r1)
            java.lang.String r1 = "onUnpinItem"
            kotlin.jvm.internal.l.g(r10, r1)
            r1 = 107201593(0x663c439, float:4.2838116E-35)
            r3 = r55
            z0.q r1 = r3.i(r1)
            r3 = 6
            r4 = r11 & 6
            if (r4 != 0) goto L44
            boolean r4 = r1.O(r0)
            if (r4 == 0) goto L41
            r4 = 4
            goto L42
        L41:
            r4 = 2
        L42:
            r4 = r4 | r11
            goto L45
        L44:
            r4 = r11
        L45:
            r14 = r11 & 48
            if (r14 != 0) goto L55
            boolean r14 = r1.C(r6)
            if (r14 == 0) goto L52
            r14 = 32
            goto L54
        L52:
            r14 = 16
        L54:
            r4 = r4 | r14
        L55:
            r14 = r11 & 384(0x180, float:5.38E-43)
            if (r14 != 0) goto L65
            boolean r14 = r1.C(r7)
            if (r14 == 0) goto L62
            r14 = 256(0x100, float:3.59E-43)
            goto L64
        L62:
            r14 = 128(0x80, float:1.8E-43)
        L64:
            r4 = r4 | r14
        L65:
            r14 = r11 & 3072(0xc00, float:4.305E-42)
            if (r14 != 0) goto L75
            boolean r14 = r1.C(r8)
            if (r14 == 0) goto L72
            r14 = 2048(0x800, float:2.87E-42)
            goto L74
        L72:
            r14 = 1024(0x400, float:1.435E-42)
        L74:
            r4 = r4 | r14
        L75:
            r14 = r11 & 24576(0x6000, float:3.4438E-41)
            r20 = 3
            if (r14 != 0) goto L87
            boolean r14 = r1.C(r9)
            if (r14 == 0) goto L84
            r14 = 16384(0x4000, float:2.2959E-41)
            goto L86
        L84:
            r14 = 8192(0x2000, float:1.148E-41)
        L86:
            r4 = r4 | r14
        L87:
            r14 = 196608(0x30000, float:2.75506E-40)
            r14 = r14 & r11
            if (r14 != 0) goto L98
            boolean r14 = r1.c(r2)
            if (r14 == 0) goto L95
            r14 = 131072(0x20000, float:1.83671E-40)
            goto L97
        L95:
            r14 = 65536(0x10000, float:9.1835E-41)
        L97:
            r4 = r4 | r14
        L98:
            r14 = 1572864(0x180000, float:2.204052E-39)
            r14 = r14 & r11
            if (r14 != 0) goto La9
            boolean r14 = r1.C(r10)
            if (r14 == 0) goto La6
            r14 = 1048576(0x100000, float:1.469368E-39)
            goto La8
        La6:
            r14 = 524288(0x80000, float:7.34684E-40)
        La8:
            r4 = r4 | r14
        La9:
            r14 = 599187(0x92493, float:8.3964E-40)
            r14 = r14 & r4
            r15 = 599186(0x92492, float:8.39638E-40)
            if (r14 != r15) goto Lc0
            boolean r14 = r1.j()
            if (r14 != 0) goto Lb9
            goto Lc0
        Lb9:
            r1.I()
            r15 = r1
            r7 = r10
            goto L4cf
        Lc0:
            r14 = -1550219229(0xffffffffa3998823, float:-1.664595E-17)
            r1.P(r14)
            java.lang.Object r14 = r1.A()
            z0.n$a$a r15 = p506z0.InterfaceC6988n.a.f86081a
            if (r14 != r15) goto Ldf
            java.lang.Class<com.apple.android.music.library3.librarypin.LibraryPinKt$d> r14 = com.apple.android.music.library3.librarypin.LibraryPinKt.d.class
            java.lang.reflect.Method r14 = r14.getEnclosingMethod()
            if (r14 == 0) goto Ldb
            java.lang.String r14 = r14.getName()
            goto Ldc
        Ldb:
            r14 = 0
        Ldc:
            r1.t(r14)
        Ldf:
            java.lang.String r14 = (java.lang.String) r14
            r13 = 0
            r1.Y(r13)
            r6.getTitle()
            r6.getId()
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r17 = r6.getLibraryAttributes()
            if (r17 == 0) goto Lf4
            r17.getPinAction()
        Lf4:
            O0.i$a r5 = O0.i.a.f14365a
            O0.e r3 = O0.c.a.f14339a
            m1.a0 r3 = S.C2076l.d(r3, r13)
            r17 = r14
            long r13 = r1.f86140T
            int r13 = java.lang.Long.hashCode(r13)
            z0.J0 r14 = r1.T()
            O0.i r12 = O0.h.c(r5, r1)
            o1.g$a r18 = p291o1.InterfaceC5563g.f66765I
            r18.getClass()
            r18 = r15
            o1.E$a r15 = p291o1.InterfaceC5563g.a.f66767b
            r1.G()
            boolean r0 = r1.f86139S
            if (r0 == 0) goto L120
            r1.H(r15)
            goto L123
        L120:
            r1.r()
        L123:
            o1.g$a$c r0 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r3, r0, r1)
            o1.g$a$e r3 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r14, r3, r1)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            o1.g$a$b r14 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r1, r13, r14)
            o1.g$a$a r13 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r1, r13)
            r19 = r15
            o1.g$a$d r15 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r12, r15, r1)
            if (r2 == 0) goto L14c
            float r26 = com.apple.android.music.library3.librarypin.l.f44711a
            r26 = 1063172178(0x3f5eb852, float:0.87)
        L149:
            r27 = r15
            goto L151
        L14c:
            float r26 = com.apple.android.music.library3.librarypin.l.f44711a
            r26 = 1065353216(0x3f800000, float:1.0)
            goto L149
        L151:
            r15 = 0
            r28 = 256(0x100, float:3.59E-43)
            java.lang.String r16 = "scale"
            r29 = r18
            r18 = 3072(0xc00, float:4.305E-42)
            r30 = r19
            r19 = 22
            r41 = r14
            r39 = r17
            r14 = r26
            r42 = r27
            r12 = r29
            r40 = r30
            r17 = r1
            r1 = r28
            z0.D1 r14 = I.C1239g.b(r14, r15, r16, r17, r18, r19)
            r15 = r17
            java.lang.Long r1 = r6.getPersistentId()
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r17 = r6.getLibraryAttributes()
            if (r17 == 0) goto L18d
            int r17 = r17.getPinAction()
            java.lang.Integer r17 = java.lang.Integer.valueOf(r17)
            r47 = r17
            r17 = r0
            r0 = r47
            goto L190
        L18d:
            r17 = r0
            r0 = 0
        L190:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r1)
            java.lang.String r1 = "-"
            r2.append(r1)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1 = -1497922301(0xffffffffa6b78503, float:-1.2734229E-15)
            r15.P(r1)
            r1 = 57344(0xe000, float:8.0356E-41)
            r1 = r1 & r4
            r2 = 16384(0x4000, float:2.2959E-41)
            if (r1 != r2) goto L1b4
            r1 = 1
            goto L1b5
        L1b4:
            r1 = 0
        L1b5:
            r2 = r4 & 7168(0x1c00, float:1.0045E-41)
            r19 = r1
            r1 = 2048(0x800, float:2.87E-42)
            if (r2 != r1) goto L1bf
            r1 = 1
            goto L1c0
        L1bf:
            r1 = 0
        L1c0:
            r1 = r19 | r1
            java.lang.Object r2 = r15.A()
            if (r1 != 0) goto L1ca
            if (r2 != r12) goto L1d2
        L1ca:
            com.apple.android.music.library3.librarypin.LibraryPinKt$c r2 = new com.apple.android.music.library3.librarypin.LibraryPinKt$c
            r2.<init>(r9, r8)
            r15.t(r2)
        L1d2:
            androidx.compose.ui.input.pointer.PointerInputEventHandler r2 = (androidx.compose.ui.input.pointer.PointerInputEventHandler) r2
            r1 = 0
            r15.Y(r1)
            O0.i r1 = p173i1.M.b(r5, r0, r2)
            r0 = -1497912491(0xffffffffa6b7ab55, float:-1.2744615E-15)
            r15.P(r0)
            java.lang.Object r0 = r15.A()
            if (r0 != r12) goto L1f2
            Sb.O4 r0 = new Sb.O4
            r2 = 2
            r0.<init>(r2)
            r15.t(r0)
            goto L1f3
        L1f2:
            r2 = 2
        L1f3:
            oi.l r0 = (p308oi.l) r0
            r2 = 0
            r15.Y(r2)
            r2 = -1497911163(0xffffffffa6b7b085, float:-1.2746022E-15)
            r15.P(r2)
            r2 = r4 & 896(0x380, float:1.256E-42)
            r19 = r0
            r0 = 256(0x100, float:3.59E-43)
            if (r2 != r0) goto L209
            r0 = 1
            goto L20a
        L209:
            r0 = 0
        L20a:
            java.lang.Object r2 = r15.A()
            if (r0 != 0) goto L212
            if (r2 != r12) goto L21c
        L212:
            Ck.d0 r2 = new Ck.d0
            r0 = r39
            r2.<init>(r0, r7)
            r15.t(r2)
        L21c:
            oi.a r2 = (p308oi.a) r2
            r0 = 0
            r15.Y(r0)
            r0 = r5
            r5 = 16
            r7 = 2
            r44 = r0
            r46 = r3
            r43 = r4
            r45 = r17
            r3 = r19
            r0 = r48
            r4 = r2
            r2 = r53
            O0.i r1 = Ck.InterfaceC1032q.a.a(r0, r1, r2, r3, r4, r5)
            r0 = -1497906461(0xffffffffa6b7c2e3, float:-1.2751E-15)
            r15.P(r0)
            java.lang.Object r0 = r15.A()
            if (r0 != r12) goto L24d
            Bc.b r0 = new Bc.b
            r0.<init>(r7)
            r15.t(r0)
        L24d:
            oi.l r0 = (p308oi.l) r0
            r2 = 0
            r15.Y(r2)
            O0.i r0 = p447w1.v.a(r1, r0)
            O0.e$a r1 = O0.c.a.f14351n
            java.lang.Object r2 = r14.getValue()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            O0.i r0 = F3.m.I(r0, r2, r2)
            S.e$l r2 = S.C2057e.f18733c
            r3 = 48
            S.z r2 = S.C2099x.a(r2, r1, r15, r3)
            long r3 = r15.f86140T
            int r3 = java.lang.Long.hashCode(r3)
            z0.J0 r4 = r15.T()
            O0.i r0 = O0.h.c(r0, r15)
            r15.G()
            boolean r5 = r15.f86139S
            if (r5 == 0) goto L28c
            r5 = r40
            r15.H(r5)
        L289:
            r14 = r45
            goto L292
        L28c:
            r5 = r40
            r15.r()
            goto L289
        L292:
            p506z0.H1.c(r2, r14, r15)
            r2 = r46
            p506z0.H1.c(r4, r2, r15)
            r4 = r41
            J3.C1366x.f(r3, r15, r4, r15, r13)
            r3 = r42
            p506z0.H1.c(r0, r3, r15)
            int r0 = r43 >> 3
            r0 = r0 & 14
            a(r6, r15, r0)
            r0 = 2131165664(0x7f0701e0, float:1.7945551E38)
            float r0 = E1.M.f(r15, r0)
            r7 = r44
            O0.i r0 = S.C2062f1.f(r7, r0)
            r8 = 1065353216(0x3f800000, float:1.0)
            O0.i r0 = S.C2062f1.e(r0, r8)
            E1.M.c(r0, r15)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r6.getLibraryAttributes()
            if (r0 == 0) goto L2d0
            int r0 = r0.getPinAction()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L2d1
        L2d0:
            r0 = 0
        L2d1:
            if (r0 != 0) goto L2d6
            r16 = r0
            goto L2e3
        L2d6:
            int r8 = r0.intValue()
            r16 = r0
            r0 = 1
            if (r8 != r0) goto L2e3
            r0 = 2131232381(0x7f08067d, float:1.808087E38)
            goto L2f2
        L2e3:
            if (r16 != 0) goto L2e6
            goto L2f1
        L2e6:
            int r0 = r16.intValue()
            r8 = 2
            if (r0 != r8) goto L2f1
            r0 = 2131232382(0x7f08067e, float:1.8080872E38)
            goto L2f2
        L2f1:
            r0 = -1
        L2f2:
            java.lang.Class<com.apple.android.music.library3.librarypin.q> r8 = com.apple.android.music.library3.librarypin.q.class
            java.lang.reflect.Method r8 = r8.getEnclosingMethod()
            if (r8 == 0) goto L2fd
            r8.getName()
        L2fd:
            boolean r8 = f(r6)
            if (r8 == 0) goto L30c
            boolean r8 = g(r6)
            r6.getTitle()
            if (r8 == 0) goto L30e
        L30c:
            r8 = 1
            goto L32c
        L30e:
            boolean r8 = r6 instanceof com.apple.android.music.mediaapi.models.Artist
            if (r8 == 0) goto L328
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r8 = r6.getLibraryAttributes()
            if (r8 == 0) goto L328
            int r8 = r8.getPinAction()
            r9 = r20
            if (r8 != r9) goto L328
            boolean r8 = com.apple.android.music.collection.mediaapi.controller.b.c.g(r6)
            if (r8 == 0) goto L328
            r8 = 1
            goto L329
        L328:
            r8 = 0
        L329:
            r6.getTitle()
        L32c:
            S.e0 r9 = new S.e0
            r9.<init>(r1)
            O0.e$b r1 = O0.c.a.f14349k
            r23 = r8
            S.e$k r8 = S.C2057e.f18731a
            r11 = 48
            S.a1 r1 = S.Y0.a(r8, r1, r15, r11)
            long r10 = r15.f86140T
            int r8 = java.lang.Long.hashCode(r10)
            z0.J0 r10 = r15.T()
            O0.i r9 = O0.h.c(r9, r15)
            r15.G()
            boolean r11 = r15.f86139S
            if (r11 == 0) goto L356
            r15.H(r5)
            goto L359
        L356:
            r15.r()
        L359:
            p506z0.H1.c(r1, r14, r15)
            p506z0.H1.c(r10, r2, r15)
            J3.C1366x.f(r8, r15, r4, r15, r13)
            p506z0.H1.c(r9, r3, r15)
            r1 = 943053426(0x3835da72, float:4.3357206E-5)
            r15.P(r1)
            r1 = -1
            if (r0 == r1) goto L39c
            r1 = 6
            b1.d r14 = p411u1.f.b(r0, r15, r1)
            r0 = 0
            r9 = 3
            O0.i r16 = S.C2062f1.w(r7, r0, r9)
            z0.E1 r0 = Rb.n.f17009d
            java.lang.Object r0 = r15.y(r0)
            bc.a r0 = (p036bc.a) r0
            long r2 = r0.f35642b
            V0.r r0 = new V0.r
            r4 = 5
            r0.<init>(r2, r4)
            r20 = 48
            r17 = r15
            java.lang.String r15 = ""
            r19 = 3504(0xdb0, float:4.91E-42)
            r18 = r17
            r17 = r0
            K.A0.b(r14, r15, r16, r17, r18, r19, r20)
            r15 = r18
        L39a:
            r2 = 0
            goto L39e
        L39c:
            r1 = 6
            goto L39a
        L39e:
            r15.Y(r2)
            java.lang.String r14 = r6.getTitle()
            r0 = 943073848(0x38362a38, float:4.34315E-5)
            r15.P(r0)
            if (r14 == 0) goto L42f
            boolean r0 = Gj.A.Q(r14)
            if (r0 == 0) goto L3b5
            goto L42f
        L3b5:
            r8 = 1065353216(0x3f800000, float:1.0)
            double r2 = (double) r8
            r4 = 0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 <= 0) goto L3bf
            goto L3c4
        L3bf:
            java.lang.String r0 = "invalid weight; must be greater than zero"
            T.a.a(r0)
        L3c4:
            S.x0 r0 = new S.x0
            r2 = 0
            r0.<init>(r8, r2)
            z0.E1 r2 = Rb.n.f17010e
            java.lang.Object r2 = r15.y(r2)
            bc.g r2 = (p036bc.g) r2
            g8.a r2 = r2.f35688A
            z1.X r34 = r2.d(r15)
            if (r23 == 0) goto L3f1
            r2 = -829096917(0xffffffffce94fc2b, float:-1.249777E9)
            r15.P(r2)
            z0.E1 r2 = Rb.n.f17009d
            java.lang.Object r2 = r15.y(r2)
            bc.a r2 = (p036bc.a) r2
            long r2 = r2.f35667z
            r4 = 0
            r15.Y(r4)
        L3ee:
            r16 = r2
            goto L406
        L3f1:
            r2 = -829002522(0xffffffffce966ce6, float:-1.2618596E9)
            r15.P(r2)
            z0.E1 r2 = Rb.n.f17009d
            java.lang.Object r2 = r15.y(r2)
            bc.a r2 = (p036bc.a) r2
            long r2 = r2.f35642b
            r4 = 0
            r15.Y(r4)
            goto L3ee
        L406:
            r33 = 0
            r36 = 0
            r18 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r29 = 2
            r30 = 0
            r31 = 1
            r32 = 0
            r37 = 24960(0x6180, float:3.4976E-41)
            r38 = 110584(0x1aff8, float:1.54961E-40)
            r35 = r15
            r15 = r0
            p446w0.S5.b(r14, r15, r16, r18, r20, r21, r22, r23, r25, r26, r27, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38)
            r15 = r35
        L42f:
            r2 = 0
            r15.Y(r2)
            r0 = 1
            r15.Y(r0)
            r15.Y(r0)
            r0 = -1497841616(0xffffffffa6b8c030, float:-1.2819657E-15)
            r15.P(r0)
            if (r53 == 0) goto L4c5
            r0 = 2131232380(0x7f08067c, float:1.8080868E38)
            Z0.c r14 = p411u1.c.a(r0, r15, r1)
            r0 = 2132017713(0x7f140231, float:1.9673712E38)
            java.lang.String r0 = O1.q.s(r15, r0)
            float r1 = com.apple.android.music.library3.librarypin.l.f44711a
            O0.i r1 = S.C2062f1.n(r7, r1)
            a0.g r2 = p003a0.h.f28635a
            O0.i r16 = Kf.f.f(r1, r2)
            r1 = -1497830936(0xffffffffa6b8e9e8, float:-1.2830965E-15)
            r15.P(r1)
            r1 = 3670016(0x380000, float:5.142788E-39)
            r1 = r43 & r1
            r3 = 1048576(0x100000, float:1.469368E-39)
            if (r1 != r3) goto L46c
            r1 = 1
            goto L46d
        L46c:
            r1 = 0
        L46d:
            boolean r3 = r15.C(r6)
            r1 = r1 | r3
            java.lang.Object r3 = r15.A()
            if (r1 != 0) goto L47e
            if (r3 != r12) goto L47b
            goto L47e
        L47b:
            r7 = r54
            goto L488
        L47e:
            cb.H0 r3 = new cb.H0
            r7 = r54
            r3.<init>(r6, r7)
            r15.t(r3)
        L488:
            r20 = r3
            oi.a r20 = (p308oi.a) r20
            r4 = 0
            r15.Y(r4)
            r18 = 0
            r19 = 0
            r17 = 0
            r21 = 15
            O0.i r16 = K.U.c(r16, r17, r18, r19, r20, r21)
            r1 = 2131165660(0x7f0701dc, float:1.7945543E38)
            float r17 = E1.M.f(r15, r1)
            r19 = 0
            r20 = 0
            r22 = 28
            r18 = r2
            O0.i r16 = S0.w.a(r16, r17, r18, r19, r20, r22)
            r19 = 0
            r20 = 0
            r17 = 0
            r18 = 0
            r22 = 8
            r23 = 120(0x78, float:1.68E-43)
            r21 = r15
            r15 = r0
            K.A0.a(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            r15 = r21
        L4c3:
            r2 = 0
            goto L4c8
        L4c5:
            r7 = r54
            goto L4c3
        L4c8:
            r15.Y(r2)
            r0 = 1
            r15.Y(r0)
        L4cf:
            z0.S0 r9 = r15.a0()
            if (r9 == 0) goto L4e9
            com.apple.android.music.library3.librarypin.m r0 = new com.apple.android.music.library3.librarypin.m
            r1 = r48
            r3 = r50
            r4 = r51
            r5 = r52
            r8 = r56
            r2 = r6
            r6 = r53
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.f85921d = r0
        L4e9:
            return
    }

    public static final F9.a c(com.apple.android.music.library.model.LibraryState r2) {
            com.apple.android.music.library.model.LibraryState r0 = com.apple.android.music.library.model.LibraryState.DOWNLOADED_MUSIC
            r1 = 1
            if (r2 != r0) goto L7
            r2 = r1
            goto L8
        L7:
            r2 = 0
        L8:
            F9.a$b r0 = new F9.a$b
            r0.<init>()
            r0.f4110a = r2
            r0.f4114e = r1
            F9.a r2 = new F9.a
            r2.<init>(r0)
            return r2
    }

    public static final void d(com.apple.android.music.mediaapi.models.MediaEntity r9, com.apple.android.music.common.C3492t0 r10, android.content.Context r11, int r12, java.util.List r13) {
            java.lang.String r0 = "pins"
            kotlin.jvm.internal.l.g(r13, r0)
            r0 = 0
            r1 = 1
            com.apple.android.music.model.CollectionItemView r2 = com.apple.android.music.mediaapi.models.MediaEntity.toCollectionItemView$default(r9, r0, r1, r0)
            if (r2 == 0) goto L12
            java.lang.String r3 = r2.getCollectionId()
            goto L13
        L12:
            r3 = r0
        L13:
            if (r3 != 0) goto L17
            r3 = r0
            goto L50
        L17:
            com.apple.android.music.mediaapi.models.Album r3 = new com.apple.android.music.mediaapi.models.Album
            r3.<init>()
            java.lang.String r4 = r2.getCollectionId()
            r3.setId(r4)
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r3.getAttributes()
            if (r4 == 0) goto L30
            java.lang.String r5 = r2.getUrl()
            r4.setUrl(r5)
        L30:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r4 = r3.getLibraryAttributes()
            if (r4 == 0) goto L3d
            boolean r5 = r2.isInLibrary()
            r4.setInMyLibrary(r5)
        L3d:
            boolean r4 = r2.isInLibrary()
            if (r4 == 0) goto L50
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r4 = r3.getLibraryAttributes()
            if (r4 == 0) goto L50
            long r5 = r2.getCollectionPersistentId()
            r4.setPersistentId(r5)
        L50:
            android.view.View r2 = new android.view.View
            r2.<init>(r11)
            if (r3 == 0) goto L6c
            r9.getId()
            if (r10 == 0) goto L62
            java.lang.String r4 = r9.getId()
            r10.f41693M = r4
        L62:
            if (r10 == 0) goto L75
            com.apple.android.music.model.CollectionItemView r1 = com.apple.android.music.mediaapi.models.MediaEntity.toCollectionItemView$default(r3, r0, r1, r0)
            r10.a0(r1, r2, r12, r0)
            goto L75
        L6c:
            if (r10 == 0) goto L75
            com.apple.android.music.model.CollectionItemView r1 = com.apple.android.music.mediaapi.models.MediaEntity.toCollectionItemView$default(r9, r0, r1, r0)
            r10.a0(r1, r2, r12, r0)
        L75:
            if (r3 == 0) goto L7b
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r10 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
        L79:
            r2 = r10
            goto L7e
        L7b:
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r10 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.PLAY
            goto L79
        L7e:
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.pin
            java.lang.String r3 = r9.getId()
            java.util.ArrayList r5 = e(r9, r12, r13)
            int r9 = r9.getContentType()
            java.util.HashMap r6 = com.apple.android.music.common.actionsheet.C3413e.x0(r9)
            java.lang.String r8 = "contextualAction"
            r4 = 0
            r7 = 0
            r0 = r11
            com.apple.android.music.metrics.b.u(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            return
    }

    public static final java.util.ArrayList e(com.apple.android.music.mediaapi.models.MediaEntity r10, int r11, java.util.List r12) {
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "originalList"
            kotlin.jvm.internal.l.g(r12, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.lang.String r2 = r10.getId()
            java.lang.String r3 = "id"
            r1.put(r3, r2)
            java.lang.String r2 = "locationType"
            java.lang.String r4 = "pin"
            r1.put(r2, r4)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            java.lang.String r5 = "locationPosition"
            r1.put(r5, r11)
            java.lang.String r11 = r10.getTitle()
            java.lang.String r6 = "name"
            r1.put(r6, r11)
            N8.c$c r11 = N8.c.Companion
            int r7 = r10.getContentType()
            r11.getClass()
            java.lang.String r11 = N8.c.C0128c.a(r7)
            java.lang.String r7 = "kind"
            r1.put(r7, r11)
            r0.add(r1)
            java.util.Collection r12 = (java.util.Collection) r12
            java.util.ArrayList r11 = p042bi.v.O0(r12)
            r11.remove(r10)
            java.util.Iterator r11 = r11.iterator()
            r12 = 0
        L59:
            boolean r1 = r11.hasNext()
            if (r1 == 0) goto La0
            java.lang.Object r1 = r11.next()
            int r8 = r12 + 1
            if (r12 < 0) goto L9b
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            java.util.HashMap r12 = new java.util.HashMap
            r12.<init>()
            java.lang.String r9 = r1.getId()
            r12.put(r3, r9)
            r12.put(r2, r4)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r8)
            r12.put(r5, r9)
            java.lang.String r9 = r10.getTitle()
            r12.put(r6, r9)
            N8.c$c r9 = N8.c.Companion
            int r1 = r1.getContentType()
            r9.getClass()
            java.lang.String r1 = N8.c.C0128c.a(r1)
            r12.put(r7, r1)
            r0.add(r12)
            r12 = r8
            goto L59
        L9b:
            p042bi.o.z()
            r10 = 0
            throw r10
        La0:
            return r0
    }

    public static final boolean f(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            int r1 = r1.getContentType()
            r0 = 3
            if (r1 == r0) goto L12
            r0 = 4
            if (r1 == r0) goto L12
            r0 = 5
            if (r1 == r0) goto L12
            r0 = 6
            if (r1 == r0) goto L12
            r1 = 0
            return r1
        L12:
            r1 = 1
            return r1
    }

    public static final boolean g(com.apple.android.music.mediaapi.models.MediaEntity r3) {
            java.lang.Class<com.apple.android.music.library3.librarypin.LibraryPinKt$e> r0 = com.apple.android.music.library3.librarypin.LibraryPinKt.e.class
            java.lang.reflect.Method r0 = r0.getEnclosingMethod()
            if (r0 == 0) goto Lb
            r0.getName()
        Lb:
            boolean r0 = r3 instanceof com.apple.android.music.mediaapi.models.Artist
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L24
            com.apple.android.music.mediaapi.models.Artist r3 = (com.apple.android.music.mediaapi.models.Artist) r3
            r3.getTitle()
            r3.getId()
            r3.getLibraryItemCount()
            int r3 = r3.getLibraryItemCount()
            if (r3 <= 0) goto L23
            return r1
        L23:
            return r2
        L24:
            boolean r0 = r3 instanceof com.apple.android.music.mediaapi.models.Playlist
            if (r0 == 0) goto L3b
            com.apple.android.music.mediaapi.models.Playlist r3 = (com.apple.android.music.mediaapi.models.Playlist) r3
            r3.getTitle()
            r3.getId()
            r3.getItemCount()
            int r3 = r3.getItemCount()
            if (r3 <= 0) goto L3a
            return r1
        L3a:
            return r2
        L3b:
            boolean r0 = r3 instanceof com.apple.android.music.mediaapi.models.Album
            if (r0 == 0) goto L51
            com.apple.android.music.mediaapi.models.Album r3 = (com.apple.android.music.mediaapi.models.Album) r3
            r3.getTitle()
            r3.getId()
            r3.getLibraryItemCount()
            int r3 = r3.getLibraryItemCount()
            if (r3 <= 0) goto L51
            return r1
        L51:
            return r2
    }

    public static final void h(com.apple.android.music.model.CollectionItemView r4, boolean r5, android.content.Context r6, com.apple.android.music.library.model.LibraryState r7) {
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r6, r0)
            F9.a$b r0 = new F9.a$b
            r0.<init>()
            r1 = 1
            r0.f4114e = r1
            if (r4 == 0) goto L14
            long r2 = r4.getPersistentId()
            goto L16
        L14:
            r2 = 0
        L16:
            r4 = 6
            r0.f4111b = r4
            r0.f4113d = r2
            com.apple.android.music.library.model.LibraryState r4 = com.apple.android.music.library.model.LibraryState.DOWNLOADED_MUSIC
            r2 = 0
            if (r7 != r4) goto L21
            goto L22
        L21:
            r1 = r2
        L22:
            r0.f4110a = r1
            r0.f4116g = r2
            r0.f4112c = r2
            F9.a r4 = new F9.a
            r4.<init>(r0)
            java.lang.String r7 = "library / pins"
            if (r5 == 0) goto L37
            float r5 = com.apple.android.music.library3.librarypin.l.f44711a
            com.apple.android.music.player.L0.L(r4, r6, r7)
            return
        L37:
            float r5 = com.apple.android.music.library3.librarypin.l.f44711a
            com.apple.android.music.player.L0.z(r4, r6, r7)
            return
    }
}
