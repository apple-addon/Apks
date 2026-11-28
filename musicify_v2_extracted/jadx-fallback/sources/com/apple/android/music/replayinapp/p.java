package com.apple.android.music.replayinapp;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class p {

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.replayinapp.ReplayTabBarKt$ReplayTabBar$1$1", f = "ReplayTabBar.kt", l = {33}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48534a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ U.L f48535b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f48536c;

        public a(U.L r1, int r2, kotlin.coroutines.Continuation<? super com.apple.android.music.replayinapp.p.a> r3) {
                r0 = this;
                r0.f48535b = r1
                r0.f48536c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.replayinapp.p$a r2 = new com.apple.android.music.replayinapp.p$a
                U.L r0 = r1.f48535b
                int r1 = r1.f48536c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.replayinapp.p$a r0 = (com.apple.android.music.replayinapp.p.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f48534a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L2c
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                float r4 = p456wa.u0.f82183a
                int r4 = r3.f48536c
                int r4 = r4 + (-2)
                if (r4 >= 0) goto L21
                r4 = 0
            L21:
                r3.f48534a = r2
                U.L r1 = r3.f48535b
                java.lang.Object r3 = U.L.f(r1, r4, r3)
                if (r3 != r0) goto L2c
                return r0
            L2c:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.l<p447w1.L, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p456wa.B0 f48537a;

        public b(p456wa.B0 r1) {
                r0 = this;
                r0.<init>()
                r0.f48537a = r1
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(p447w1.L r2) {
                r1 = this;
                w1.L r2 = (p447w1.L) r2
                java.lang.String r0 = "$this$semantics"
                kotlin.jvm.internal.l.g(r2, r0)
                wa.B0 r1 = r1.f48537a
                java.lang.String r1 = r1.a()
                p447w1.H.h(r1, r2)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.a<kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<p456wa.B0, kotlin.Unit> f48538a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p456wa.B0 f48539b;

        public c(p308oi.l<? super p456wa.B0, kotlin.Unit> r1, p456wa.B0 r2) {
                r0 = this;
                r0.<init>()
                r0.f48538a = r1
                r0.f48539b = r2
                return
        }

        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r1 = this;
                oi.l<wa.B0, kotlin.Unit> r0 = r1.f48538a
                wa.B0 r1 = r1.f48539b
                r0.invoke(r1)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p308oi.l<java.lang.Integer, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.util.List f48540a;

        public d(java.util.List r1) {
                r0 = this;
                r0.<init>()
                r0.f48540a = r1
                return
        }

        @Override // p308oi.l
        public final java.lang.Object invoke(java.lang.Integer r1) {
                r0 = this;
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                java.util.List r0 = r0.f48540a
                r0.get(r1)
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements p308oi.r<U.InterfaceC2404d, java.lang.Integer, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.util.List f48541a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p456wa.B0 f48542b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p308oi.l f48543c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.replayinapp.r.c f48544d;

        public e(java.util.List r1, p456wa.B0 r2, p308oi.l r3, com.apple.android.music.replayinapp.r.c r4) {
                r0 = this;
                r0.<init>()
                r0.f48541a = r1
                r0.f48542b = r2
                r0.f48543c = r3
                r0.f48544d = r4
                return
        }

        @Override // p308oi.r
        public final kotlin.Unit invoke(U.InterfaceC2404d r31, java.lang.Integer r32, p506z0.InterfaceC6988n r33, java.lang.Integer r34) {
                r30 = this;
                r0 = r30
                r1 = r31
                U.d r1 = (U.InterfaceC2404d) r1
                r2 = r32
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                r3 = r33
                z0.n r3 = (p506z0.InterfaceC6988n) r3
                r4 = r34
                java.lang.Number r4 = (java.lang.Number) r4
                int r4 = r4.intValue()
                r5 = r4 & 6
                if (r5 != 0) goto L29
                boolean r1 = r3.O(r1)
                if (r1 == 0) goto L26
                r1 = 4
                goto L27
            L26:
                r1 = 2
            L27:
                r1 = r1 | r4
                goto L2a
            L29:
                r1 = r4
            L2a:
                r4 = r4 & 48
                if (r4 != 0) goto L3a
                boolean r4 = r3.e(r2)
                if (r4 == 0) goto L37
                r4 = 32
                goto L39
            L37:
                r4 = 16
            L39:
                r1 = r1 | r4
            L3a:
                r4 = r1 & 147(0x93, float:2.06E-43)
                r5 = 0
                r6 = 146(0x92, float:2.05E-43)
                r7 = 1
                if (r4 == r6) goto L44
                r4 = r7
                goto L45
            L44:
                r4 = r5
            L45:
                r1 = r1 & r7
                boolean r1 = r3.s(r1, r4)
                if (r1 == 0) goto L168
                java.util.List r1 = r0.f48541a
                java.lang.Object r1 = r1.get(r2)
                wa.B0 r1 = (p456wa.B0) r1
                r4 = 1671449997(0x63a04d8d, float:5.9141343E21)
                r3.P(r4)
                wa.B0 r4 = r0.f48542b
                boolean r4 = kotlin.jvm.internal.l.c(r4, r1)
                java.lang.String r6 = r1.getDisplayName()
                O0.i$a r7 = O0.i.a.f14365a
                r8 = 331016644(0x13bae9c4, float:4.718351E-27)
                r3.P(r8)
                boolean r8 = r3.C(r1)
                java.lang.Object r9 = r3.A()
                z0.n$a$a r10 = p506z0.InterfaceC6988n.a.f86081a
                if (r8 != 0) goto L7a
                if (r9 != r10) goto L82
            L7a:
                com.apple.android.music.replayinapp.p$b r9 = new com.apple.android.music.replayinapp.p$b
                r9.<init>(r1)
                r3.t(r9)
            L82:
                oi.l r9 = (p308oi.l) r9
                r3.J()
                O0.i r11 = p447w1.v.b(r7, r5, r9)
                r5 = 331022123(0x13baff2b, float:4.7204616E-27)
                r3.P(r5)
                java.lang.Object r5 = r3.A()
                if (r5 != r10) goto L9b
                Q.l r5 = H4.b.b(r3)
            L9b:
                r12 = r5
                Q.k r12 = (Q.k) r12
                r3.J()
                r5 = 331025542(0x13bb0c86, float:4.7217786E-27)
                r3.P(r5)
                oi.l r5 = r0.f48543c
                boolean r8 = r3.O(r5)
                boolean r9 = r3.C(r1)
                r8 = r8 | r9
                java.lang.Object r9 = r3.A()
                if (r8 != 0) goto Lba
                if (r9 != r10) goto Lc2
            Lba:
                com.apple.android.music.replayinapp.p$c r9 = new com.apple.android.music.replayinapp.p$c
                r9.<init>(r5, r1)
                r3.t(r9)
            Lc2:
                r16 = r9
                oi.a r16 = (p308oi.a) r16
                r3.J()
                r14 = 0
                r17 = 28
                r13 = 0
                r15 = 0
                O0.i r1 = K.U.b(r11, r12, r13, r14, r15, r16, r17)
                z0.E1 r5 = Rb.n.f17010e
                java.lang.Object r5 = r3.y(r5)
                bc.g r5 = (p036bc.g) r5
                g8.a r5 = r5.f35710n
                z1.X r23 = r5.d(r3)
                if (r4 == 0) goto Lf6
                r4 = 1672059797(0x63a99b95, float:6.257421E21)
                r3.P(r4)
                z0.E1 r4 = Rb.n.f17009d
                java.lang.Object r4 = r3.y(r4)
                bc.a r4 = (p036bc.a) r4
                long r4 = r4.f35667z
                r3.J()
                goto L109
            Lf6:
                r4 = 1672138444(0x63aacecc, float:6.3016956E21)
                r3.P(r4)
                z0.E1 r4 = Rb.n.f17009d
                java.lang.Object r4 = r3.y(r4)
                bc.a r4 = (p036bc.a) r4
                long r4 = r4.f35614A
                r3.J()
            L109:
                r26 = 24576(0x6000, float:3.4438E-41)
                r27 = 114680(0x1bff8, float:1.60701E-40)
                r9 = r7
                r7 = 0
                r10 = r9
                r9 = 0
                r11 = r10
                r10 = 0
                r12 = r11
                r11 = 0
                r14 = r12
                r12 = 0
                r15 = r14
                r14 = 0
                r16 = r15
                r15 = 0
                r18 = r16
                r16 = 0
                r19 = r18
                r18 = 0
                r20 = r19
                r19 = 0
                r21 = r20
                r20 = 1
                r22 = r21
                r21 = 0
                r24 = r22
                r22 = 0
                r25 = 0
                r28 = r4
                r4 = r1
                r1 = r24
                r24 = r3
                r3 = r6
                r5 = r28
                p446w0.S5.b(r3, r4, r5, r7, r9, r10, r11, r12, r14, r15, r16, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
                r3 = r24
                r4 = 331039190(0x13bb41d6, float:4.7270356E-27)
                r3.P(r4)
                com.apple.android.music.replayinapp.r$c r0 = r0.f48544d
                java.util.List<wa.B0> r0 = r0.f48547a
                int r0 = p042bi.o.s(r0)
                if (r2 >= r0) goto L161
                float r0 = p456wa.u0.f82183a
                O0.i r0 = S.C2062f1.s(r1, r0)
                E1.M.c(r0, r3)
            L161:
                r3.J()
                r3.J()
                goto L16b
            L168:
                r3.I()
            L16b:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public static final void a(com.apple.android.music.replayinapp.r.c r17, p456wa.B0 r18, p308oi.l<? super p456wa.B0, kotlin.Unit> r19, p506z0.InterfaceC6988n r20, int r21) {
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = r21
            java.lang.String r4 = "tabBarUiState"
            kotlin.jvm.internal.l.g(r0, r4)
            java.lang.String r4 = "selectedTab"
            kotlin.jvm.internal.l.g(r1, r4)
            java.lang.String r4 = "onTabSelected"
            kotlin.jvm.internal.l.g(r2, r4)
            r4 = 1953485674(0x746fd36a, float:7.600384E31)
            r5 = r20
            z0.q r14 = r5.i(r4)
            boolean r4 = r14.C(r0)
            r5 = 2
            if (r4 == 0) goto L29
            r4 = 4
            goto L2a
        L29:
            r4 = r5
        L2a:
            r4 = r4 | r3
            boolean r6 = r14.O(r1)
            r7 = 32
            if (r6 == 0) goto L35
            r6 = r7
            goto L37
        L35:
            r6 = 16
        L37:
            r4 = r4 | r6
            boolean r6 = r14.C(r2)
            r8 = 256(0x100, float:3.59E-43)
            if (r6 == 0) goto L42
            r6 = r8
            goto L44
        L42:
            r6 = 128(0x80, float:1.8E-43)
        L44:
            r4 = r4 | r6
            r6 = r4 & 147(0x93, float:2.06E-43)
            r9 = 146(0x92, float:2.05E-43)
            if (r6 != r9) goto L57
            boolean r6 = r14.j()
            if (r6 != 0) goto L52
            goto L57
        L52:
            r14.I()
            goto Lde
        L57:
            java.util.List<wa.B0> r6 = r0.f48547a
            int r6 = r6.indexOf(r1)
            U.L r9 = U.O.a(r6, r14, r5)
            java.lang.String r10 = r1.getId()
            r11 = 99012580(0x5e6cfe4, float:2.1705463E-35)
            r14.P(r11)
            boolean r11 = r14.O(r9)
            boolean r12 = r14.e(r6)
            r11 = r11 | r12
            java.lang.Object r12 = r14.A()
            z0.n$a$a r13 = p506z0.InterfaceC6988n.a.f86081a
            if (r11 != 0) goto L7e
            if (r12 != r13) goto L87
        L7e:
            com.apple.android.music.replayinapp.p$a r12 = new com.apple.android.music.replayinapp.p$a
            r11 = 0
            r12.<init>(r9, r6, r11)
            r14.t(r12)
        L87:
            oi.p r12 = (p308oi.p) r12
            r6 = 0
            r14.Y(r6)
            p506z0.V.g(r10, r12, r14)
            z0.E1 r10 = Rb.n.f17008c
            java.lang.Object r10 = r14.y(r10)
            bc.l r10 = (p036bc.l) r10
            float r10 = r10.f35817b
            S.T0 r5 = S.O0.a(r10, r5)
            r10 = 99022257(0x5e6f5b1, float:2.1719349E-35)
            r14.P(r10)
            boolean r10 = r14.C(r0)
            r11 = r4 & 112(0x70, float:1.57E-43)
            r12 = 1
            if (r11 == r7) goto Laf
            r7 = r6
            goto Lb0
        Laf:
            r7 = r12
        Lb0:
            r7 = r7 | r10
            r4 = r4 & 896(0x380, float:1.256E-42)
            if (r4 != r8) goto Lb6
            goto Lb7
        Lb6:
            r12 = r6
        Lb7:
            r4 = r7 | r12
            java.lang.Object r7 = r14.A()
            if (r4 != 0) goto Lc1
            if (r7 != r13) goto Lca
        Lc1:
            com.apple.android.music.collection.mediaapi.fragment.O0 r7 = new com.apple.android.music.collection.mediaapi.fragment.O0
            r4 = 1
            r7.<init>(r0, r1, r2, r4)
            r14.t(r7)
        Lca:
            r13 = r7
            oi.l r13 = (p308oi.l) r13
            r14.Y(r6)
            r11 = 0
            r12 = 0
            r7 = r5
            r5 = 0
            r8 = 0
            r6 = r9
            r9 = 0
            r10 = 0
            r15 = 0
            r16 = 505(0x1f9, float:7.08E-43)
            U.C2403c.b(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
        Lde:
            z0.S0 r4 = r14.a0()
            if (r4 == 0) goto Leb
            com.apple.android.music.utils.X0 r5 = new com.apple.android.music.utils.X0
            r5.<init>(r0, r1, r2, r3)
            r4.f85921d = r5
        Leb:
            return
    }
}
