package com.apple.android.music.newtab;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.newtab.NewTabScreenKt$NewTabScreen$1$1$1", f = "NewTabScreen.kt", l = {94}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f45667a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Qj.InterfaceC1832g<kotlin.Unit> f45668b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ U.L f45669c;

        /* JADX INFO: renamed from: com.apple.android.music.newtab.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0547a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ U.L f45670a;

            public C0547a(U.L r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f45670a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    kotlin.Unit r1 = (kotlin.Unit) r1
                    r1 = 0
                    U.L r0 = r0.f45670a
                    java.lang.Object r0 = U.L.f(r0, r1, r2)
                    fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                    if (r0 != r1) goto Le
                    return r0
                Le:
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public a(Qj.InterfaceC1832g<kotlin.Unit> r1, U.L r2, kotlin.coroutines.Continuation<? super com.apple.android.music.newtab.e.a> r3) {
                r0 = this;
                r0.f45668b = r1
                r0.f45669c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.newtab.e$a r2 = new com.apple.android.music.newtab.e$a
                Qj.g<kotlin.Unit> r0 = r1.f45668b
                U.L r1 = r1.f45669c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.newtab.e$a r0 = (com.apple.android.music.newtab.e.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f45667a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L2a
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                com.apple.android.music.newtab.e$a$a r4 = new com.apple.android.music.newtab.e$a$a
                U.L r1 = r3.f45669c
                r4.<init>(r1)
                r3.f45667a = r2
                Qj.g<kotlin.Unit> r1 = r3.f45668b
                java.lang.Object r3 = r1.collect(r4, r3)
                if (r3 != r0) goto L2a
                return r0
            L2a:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<kotlin.Unit> f45671a;

        public b(p308oi.a<kotlin.Unit> r1) {
                r0 = this;
                r0.<init>()
                r0.f45671a = r1
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(U.InterfaceC2404d r8, p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
                r7 = this;
                U.d r8 = (U.InterfaceC2404d) r8
                r4 = r9
                z0.n r4 = (p506z0.InterfaceC6988n) r4
                java.lang.Number r10 = (java.lang.Number) r10
                int r9 = r10.intValue()
                java.lang.String r10 = "$this$item"
                kotlin.jvm.internal.l.g(r8, r10)
                r8 = r9 & 17
                r9 = 16
                if (r8 != r9) goto L22
                boolean r8 = r4.j()
                if (r8 != 0) goto L1d
                goto L22
            L1d:
                r4.I()
                goto Le3
            L22:
                r8 = 74679539(0x47384f3, float:2.862556E-36)
                r4.P(r8)
                java.lang.Object r8 = r4.A()
                z0.n$a$a r9 = p506z0.InterfaceC6988n.a.f86081a
                if (r8 != r9) goto L44
                ja.a1 r8 = p202ja.a1.f60659a
                r8.getClass()
                ja.E0 r8 = p202ja.a1.j()
                java.lang.Boolean r10 = java.lang.Boolean.TRUE
                O2.e$a<java.lang.Boolean> r0 = p202ja.a1.f60678u
                Qj.g r8 = r8.c(r0, r10)
                r4.t(r8)
            L44:
                Qj.g r8 = (Qj.InterfaceC1832g) r8
                r4.J()
                java.lang.Boolean r10 = java.lang.Boolean.TRUE
                r0 = 48
                z0.t0 r8 = p333q3.b.b(r8, r10, r4, r0)
                r10 = 74686134(0x4739eb6, float:2.863739E-36)
                r4.P(r10)
                java.lang.Object r10 = r4.A()
                java.lang.String r1 = ""
                if (r10 != r9) goto L71
                ja.a1 r9 = p202ja.a1.f60659a
                r9.getClass()
                ja.E0 r9 = p202ja.a1.j()
                O2.e$a<java.lang.String> r10 = p202ja.a1.f60675r
                Qj.g r10 = r9.c(r10, r1)
                r4.t(r10)
            L71:
                Qj.g r10 = (Qj.InterfaceC1832g) r10
                r4.J()
                z0.t0 r9 = p333q3.b.b(r10, r1, r4, r0)
                java.lang.Object r8 = r8.getValue()
                java.lang.Boolean r8 = (java.lang.Boolean) r8
                boolean r8 = r8.booleanValue()
                if (r8 != 0) goto La4
                r8 = -1979456456(0xffffffff8a03e438, float:-6.350344E-33)
                r4.P(r8)
                java.lang.Object r8 = r9.getValue()
                java.lang.String r8 = (java.lang.String) r8
                int r9 = r8.length()
                if (r9 != 0) goto L9f
                r8 = 2132018190(0x7f14040e, float:1.967468E38)
                java.lang.String r8 = O1.q.s(r4, r8)
            L9f:
                r4.J()
            La2:
                r1 = r8
                goto Laf
            La4:
                r8 = -1979295938(0xffffffff8a06573e, float:-6.468274E-33)
                r9 = 2132018189(0x7f14040d, float:1.9674678E38)
                java.lang.String r8 = C3.C0993k.b(r4, r8, r9, r4)
                goto La2
            Laf:
                float r8 = Sb.C2192f4.f20155a
                boolean r9 = Rb.I.a(r4)
                if (r9 == 0) goto Lba
                float r9 = p446w0.k6.f79333a
                goto Lbc
            Lba:
                r9 = 0
                float r9 = (float) r9
            Lbc:
                float r9 = r9 + r8
                O0.i$a r10 = O0.i.a.f14365a
                z0.E1 r0 = Rb.n.f17008c
                java.lang.Object r2 = r4.y(r0)
                bc.l r2 = (p036bc.l) r2
                float r2 = r2.f35817b
                java.lang.Object r0 = r4.y(r0)
                bc.l r0 = (p036bc.l) r0
                float r0 = r0.f35817b
                O0.i r8 = S.O0.i(r10, r2, r9, r0, r8)
                r9 = 1065353216(0x3f800000, float:1.0)
                O0.i r0 = S.C2062f1.e(r8, r9)
                r5 = 0
                r6 = 4
                r2 = 0
                oi.a<kotlin.Unit> r3 = r7.f45671a
                Sb.C2185e4.a(r0, r1, r2, r3, r4, r5, r6)
            Le3:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p268mh.C5525w f45672a;

        public c(p268mh.C5525w r1) {
                r0 = this;
                r0.<init>()
                r0.f45672a = r1
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(U.InterfaceC2404d r9, p506z0.InterfaceC6988n r10, java.lang.Integer r11) {
                r8 = this;
                U.d r9 = (U.InterfaceC2404d) r9
                r5 = r10
                z0.n r5 = (p506z0.InterfaceC6988n) r5
                java.lang.Number r11 = (java.lang.Number) r11
                int r10 = r11.intValue()
                java.lang.String r11 = "$this$item"
                kotlin.jvm.internal.l.g(r9, r11)
                r9 = r10 & 17
                r10 = 16
                if (r9 != r10) goto L21
                boolean r9 = r5.j()
                if (r9 != 0) goto L1d
                goto L21
            L1d:
                r5.I()
                goto L44
            L21:
                O0.i$a r9 = O0.i.a.f14365a
                z0.E1 r10 = Rb.n.f17008c
                java.lang.Object r10 = r5.y(r10)
                bc.l r10 = (p036bc.l) r10
                float r10 = r10.f35817b
                r11 = 0
                r0 = 2
                O0.i r0 = S.O0.h(r9, r10, r11, r0)
                r9 = 2132019078(0x7f140786, float:1.967648E38)
                java.lang.String r1 = O1.q.s(r5, r9)
                mh.w r4 = r8.f45672a
                r6 = 3456(0xd80, float:4.843E-42)
                r7 = 0
                r2 = 0
                r3 = 1
                Sb.T3.a(r0, r1, r2, r3, r4, r5, r6, r7)
            L44:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f45673a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ U.L f45674b;

        public d(U.L r1, boolean r2) {
                r0 = this;
                r0.<init>()
                r0.f45673a = r2
                r0.f45674b = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r3, java.lang.Integer r4) {
                r2 = this;
                z0.n r3 = (p506z0.InterfaceC6988n) r3
                java.lang.Number r4 = (java.lang.Number) r4
                int r4 = r4.intValue()
                r4 = r4 & 3
                r0 = 2
                if (r4 != r0) goto L18
                boolean r4 = r3.j()
                if (r4 != 0) goto L14
                goto L18
            L14:
                r3.I()
                goto L3f
            L18:
                boolean r4 = r2.f45673a
                r0 = 48
                if (r4 == 0) goto L2f
                r2 = -81289496(0xfffffffffb279ee8, float:-8.703366E35)
                r3.P(r2)
                Ba.C r2 = Ba.C.f988a
                r4 = 0
                r1 = 1
                r2.i(r4, r3, r0, r1)
                r3.J()
                goto L3f
            L2f:
                r4 = -81208183(0xfffffffffb28dc89, float:-8.7677886E35)
                r3.P(r4)
                Ba.C r4 = Ba.C.f988a
                U.L r2 = r2.f45674b
                r4.j(r2, r3, r0)
                r3.J()
            L3f:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    public static final void a(com.apple.android.music.newtab.f r24, p308oi.p<? super com.apple.android.music.mediaapi.models.MediaEntity, ? super java.lang.Boolean, kotlin.Unit> r25, p308oi.q<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, ? super android.os.Bundle, kotlin.Unit> r26, p308oi.q<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, ? super android.os.Bundle, kotlin.Unit> r27, p308oi.a<kotlin.Unit> r28, p308oi.a<kotlin.Unit> r29, Zb.g r30, p506z0.InterfaceC6988n r31, int r32) {
            r1 = r24
            r2 = r25
            r3 = r26
            r4 = r27
            r8 = r28
            r10 = r29
            r7 = r30
            java.lang.String r0 = "newTabUiState"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "onHeaderClicked"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "onLockupClicked"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "onLockupLongClicked"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "onUpSellButtonClick"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "onRetryButtonClicked"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "mixedContentLockupFactory"
            kotlin.jvm.internal.l.g(r7, r0)
            r0 = 760554845(0x2d55255d, float:1.21159445E-11)
            r5 = r31
            z0.q r11 = r5.i(r0)
            boolean r0 = r11.O(r1)
            if (r0 == 0) goto L42
            r0 = 4
            goto L43
        L42:
            r0 = 2
        L43:
            r0 = r32 | r0
            boolean r9 = r11.C(r2)
            if (r9 == 0) goto L4e
            r9 = 32
            goto L50
        L4e:
            r9 = 16
        L50:
            r0 = r0 | r9
            boolean r9 = r11.C(r3)
            if (r9 == 0) goto L5a
            r9 = 256(0x100, float:3.59E-43)
            goto L5c
        L5a:
            r9 = 128(0x80, float:1.8E-43)
        L5c:
            r0 = r0 | r9
            boolean r9 = r11.C(r4)
            if (r9 == 0) goto L66
            r9 = 2048(0x800, float:2.87E-42)
            goto L68
        L66:
            r9 = 1024(0x400, float:1.435E-42)
        L68:
            r0 = r0 | r9
            boolean r9 = r11.C(r8)
            if (r9 == 0) goto L72
            r9 = 16384(0x4000, float:2.2959E-41)
            goto L74
        L72:
            r9 = 8192(0x2000, float:1.148E-41)
        L74:
            r0 = r0 | r9
            boolean r9 = r11.C(r10)
            if (r9 == 0) goto L7e
            r9 = 131072(0x20000, float:1.83671E-40)
            goto L80
        L7e:
            r9 = 65536(0x10000, float:9.1835E-41)
        L80:
            r0 = r0 | r9
            boolean r9 = r11.O(r7)
            if (r9 == 0) goto L8a
            r9 = 1048576(0x100000, float:1.469368E-39)
            goto L8c
        L8a:
            r9 = 524288(0x80000, float:7.34684E-40)
        L8c:
            r0 = r0 | r9
            r9 = 599187(0x92493, float:8.3964E-40)
            r9 = r9 & r0
            r14 = 599186(0x92492, float:8.39638E-40)
            if (r9 != r14) goto La3
            boolean r9 = r11.j()
            if (r9 != 0) goto L9d
            goto La3
        L9d:
            r11.I()
        La0:
            r1 = r11
            goto L22c
        La3:
            boolean r9 = r1 instanceof com.apple.android.music.newtab.f.b
            r14 = 1
            r13 = 0
            r12 = 0
            if (r9 == 0) goto Lb7
            r0 = 16542369(0xfc6aa1, float:2.3180796E-38)
            r11.P(r0)
            Sb.E1.a(r12, r11, r13, r14)
            r11.Y(r13)
            goto La0
        Lb7:
            boolean r9 = r1 instanceof com.apple.android.music.newtab.f.a
            if (r9 == 0) goto Ld1
            r5 = 16629386(0xfdbe8a, float:2.3302733E-38)
            r11.P(r5)
            r5 = r1
            com.apple.android.music.newtab.f$a r5 = (com.apple.android.music.newtab.f.a) r5
            int r0 = r0 >> 12
            r0 = r0 & 112(0x70, float:1.57E-43)
            java.util.List<com.apple.android.music.mediaapi.models.Error> r5 = r5.f45675a
            Sb.C2189f1.d(r5, r10, r11, r0, r13)
            r11.Y(r13)
            goto La0
        Ld1:
            boolean r9 = r1 instanceof com.apple.android.music.newtab.f.c
            if (r9 == 0) goto L249
            r9 = 16971595(0x102f74b, float:2.4054653E-38)
            r11.P(r9)
            boolean r2 = Rb.I.a(r11)
            O0.i$a r9 = O0.i.a.f14365a
            O0.e r14 = O0.c.a.f14339a
            m1.a0 r14 = S.C2076l.d(r14, r13)
            long r6 = r11.f86140T
            int r6 = java.lang.Long.hashCode(r6)
            z0.J0 r7 = r11.T()
            O0.i r15 = O0.h.c(r9, r11)
            o1.g$a r22 = p291o1.InterfaceC5563g.f66765I
            r22.getClass()
            o1.E$a r5 = p291o1.InterfaceC5563g.a.f66767b
            r11.G()
            boolean r12 = r11.f86139S
            if (r12 == 0) goto L107
            r11.H(r5)
            goto L10a
        L107:
            r11.r()
        L10a:
            o1.g$a$c r5 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r14, r5, r11)
            o1.g$a$e r5 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r7, r5, r11)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r6)
            o1.g$a$b r6 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r11, r5, r6)
            o1.g$a$a r5 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r11, r5)
            o1.g$a$d r5 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r15, r5, r11)
            r5 = 3
            U.L r12 = U.O.a(r13, r11, r5)
            mh.w r5 = Gj.f.m(r11)
            z0.E1 r6 = Rb.n.f17013h
            java.lang.Object r6 = r11.y(r6)
            r7 = r6
            Zb.g r7 = (Zb.g) r7
            z0.E1 r6 = Rb.n.f17017m
            java.lang.Object r6 = r11.y(r6)
            Qj.g r6 = (Qj.InterfaceC1832g) r6
            kotlin.Unit r14 = kotlin.Unit.f62964a
            r15 = 1476142973(0x57fc277d, float:5.5449306E14)
            r11.P(r15)
            boolean r15 = r11.C(r6)
            boolean r23 = r11.O(r12)
            r15 = r15 | r23
            java.lang.Object r13 = r11.A()
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r15 != 0) goto L15d
            if (r13 != r1) goto L166
        L15d:
            com.apple.android.music.newtab.e$a r13 = new com.apple.android.music.newtab.e$a
            r15 = 0
            r13.<init>(r6, r12, r15)
            r11.t(r13)
        L166:
            oi.p r13 = (p308oi.p) r13
            r6 = 0
            r11.Y(r6)
            p506z0.V.g(r14, r13, r11)
            r13 = 6
            r14 = 0
            O0.i r13 = Gj.f.k(r9, r5, r14, r13)
            Sb.v r9 = Sb.C2298v.f20504a
            r9.getClass()
            r9 = 390(0x186, float:5.47E-43)
            r15 = 2
            S.T0 r14 = Sb.C2298v.e(r6, r14, r11, r9, r15)
            r6 = 1476160033(0x57fc6a21, float:5.550655E14)
            r11.P(r6)
            r6 = r0 & 14
            r9 = 4
            if (r6 == r9) goto L18e
            r6 = 0
            goto L18f
        L18e:
            r6 = 1
        L18f:
            r9 = 57344(0xe000, float:8.0356E-41)
            r9 = r9 & r0
            r15 = 16384(0x4000, float:2.2959E-41)
            if (r9 != r15) goto L199
            r9 = 1
            goto L19a
        L199:
            r9 = 0
        L19a:
            r6 = r6 | r9
            boolean r9 = r11.c(r2)
            r6 = r6 | r9
            boolean r9 = r11.O(r5)
            r6 = r6 | r9
            r9 = r0 & 112(0x70, float:1.57E-43)
            r15 = 32
            if (r9 != r15) goto L1ad
            r9 = 1
            goto L1ae
        L1ad:
            r9 = 0
        L1ae:
            r6 = r6 | r9
            r9 = r0 & 896(0x380, float:1.256E-42)
            r15 = 256(0x100, float:3.59E-43)
            if (r9 != r15) goto L1b7
            r9 = 1
            goto L1b8
        L1b7:
            r9 = 0
        L1b8:
            r6 = r6 | r9
            r9 = r0 & 7168(0x1c00, float:1.0045E-41)
            r15 = 2048(0x800, float:2.87E-42)
            if (r9 != r15) goto L1c1
            r9 = 1
            goto L1c2
        L1c1:
            r9 = 0
        L1c2:
            r6 = r6 | r9
            r9 = 3670016(0x380000, float:5.142788E-39)
            r0 = r0 & r9
            r9 = 1048576(0x100000, float:1.469368E-39)
            if (r0 == r9) goto L1cc
            r0 = 0
            goto L1cd
        L1cc:
            r0 = 1
        L1cd:
            r0 = r0 | r6
            boolean r6 = r11.C(r7)
            r0 = r0 | r6
            java.lang.Object r6 = r11.A()
            if (r0 != 0) goto L1de
            if (r6 != r1) goto L1dc
            goto L1de
        L1dc:
            r9 = r5
            goto L1f0
        L1de:
            O9.g r0 = new O9.g
            r1 = r24
            r6 = r30
            r9 = r5
            r5 = r4
            r4 = r3
            r3 = r25
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r11.t(r0)
            r6 = r0
        L1f0:
            oi.l r6 = (p308oi.l) r6
            r0 = 0
            r11.Y(r0)
            r17 = 0
            r18 = 0
            r20 = r11
            r11 = r13
            r13 = r14
            r14 = 0
            r15 = 0
            r16 = 0
            r21 = 0
            r22 = 504(0x1f8, float:7.06E-43)
            r19 = r6
            r6 = r0
            r0 = 1
            U.C2403c.a(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            r1 = r20
            z0.E1 r3 = Rb.n.f17007b
            z0.P0 r3 = r3.b(r9)
            com.apple.android.music.newtab.e$d r4 = new com.apple.android.music.newtab.e$d
            r4.<init>(r12, r2)
            r2 = -1807402473(0xffffffff94453a17, float:-9.9574145E-27)
            H0.h r2 = H0.i.c(r2, r0, r4, r1)
            r4 = 56
            p506z0.F.a(r3, r2, r1, r4)
            r1.Y(r0)
            r1.Y(r6)
        L22c:
            z0.S0 r9 = r1.a0()
            if (r9 == 0) goto L248
            O9.h r0 = new O9.h
            r1 = r24
            r2 = r25
            r3 = r26
            r4 = r27
            r5 = r28
            r7 = r30
            r8 = r32
            r6 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.f85921d = r0
        L248:
            return
        L249:
            r1 = r11
            r6 = r13
            r0 = 277631353(0x108c5179, float:5.534579E-29)
            ai.n r0 = J3.A.a(r0, r1, r6)
            throw r0
    }
}
