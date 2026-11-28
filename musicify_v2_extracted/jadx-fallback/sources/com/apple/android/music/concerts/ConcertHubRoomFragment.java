package com.apple.android.music.concerts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/concerts/ConcertHubRoomFragment;", "LYb/i;", "<init>", "()V", "Lcom/apple/android/music/concerts/x;", "uiState", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConcertHubRoomFragment extends Yb.i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f42801e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.String f42802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Object f42803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.lifecycle.d0 f42804c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p200j8.C5099h f42805d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.concerts.ConcertHubRoomFragment f42806a;

        public a(com.apple.android.music.concerts.ConcertHubRoomFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f42806a = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r2, java.lang.Integer r3) {
                r1 = this;
                z0.n r2 = (p506z0.InterfaceC6988n) r2
                java.lang.Number r3 = (java.lang.Number) r3
                int r3 = r3.intValue()
                r3 = r3 & 3
                r0 = 2
                if (r3 != r0) goto L18
                boolean r3 = r2.j()
                if (r3 != 0) goto L14
                goto L18
            L14:
                r2.I()
                goto L34
            L18:
                com.apple.android.music.concerts.ConcertHubRoomFragment r1 = r1.f42806a
                androidx.lifecycle.d0 r3 = r1.f42804c
                java.lang.Object r3 = r3.getValue()
                com.apple.android.music.concerts.ConcertHubRoomViewModel r3 = (com.apple.android.music.concerts.ConcertHubRoomViewModel) r3
                Qj.x0 r3 = r3.getShelvesUiStateFlow()
                z0.t0 r3 = p333q3.b.c(r3, r2)
                java.lang.Object r3 = r3.getValue()
                com.apple.android.music.concerts.x r3 = (com.apple.android.music.concerts.x) r3
                r0 = 0
                r1.t1(r3, r2, r0)
            L34:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f42807a;

        public b(java.lang.String r1) {
                r0 = this;
                r0.<init>()
                r0.f42807a = r1
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(U.InterfaceC2404d r7, p506z0.InterfaceC6988n r8, java.lang.Integer r9) {
                r6 = this;
                U.d r7 = (U.InterfaceC2404d) r7
                r3 = r8
                z0.n r3 = (p506z0.InterfaceC6988n) r3
                java.lang.Number r9 = (java.lang.Number) r9
                int r8 = r9.intValue()
                java.lang.String r9 = "$this$item"
                kotlin.jvm.internal.l.g(r7, r9)
                r7 = r8 & 17
                r8 = 16
                if (r7 != r8) goto L21
                boolean r7 = r3.j()
                if (r7 != 0) goto L1d
                goto L21
            L1d:
                r3.I()
                goto L2c
            L21:
                Ba.C r0 = Ba.C.f988a
                java.lang.String r1 = r6.f42807a
                r2 = 0
                r4 = 384(0x180, float:5.38E-43)
                r5 = 2
                r0.d(r1, r2, r3, r4, r5)
            L2c:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.q<V.InterfaceC2530v, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f42808a;

        public c(java.lang.String r1) {
                r0 = this;
                r0.<init>()
                r0.f42808a = r1
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(V.InterfaceC2530v r7, p506z0.InterfaceC6988n r8, java.lang.Integer r9) {
                r6 = this;
                V.v r7 = (V.InterfaceC2530v) r7
                r3 = r8
                z0.n r3 = (p506z0.InterfaceC6988n) r3
                java.lang.Number r9 = (java.lang.Number) r9
                int r8 = r9.intValue()
                java.lang.String r9 = "$this$item"
                kotlin.jvm.internal.l.g(r7, r9)
                r7 = r8 & 17
                r8 = 16
                if (r7 != r8) goto L21
                boolean r7 = r3.j()
                if (r7 != 0) goto L1d
                goto L21
            L1d:
                r3.I()
                goto L2c
            L21:
                Ba.C r0 = Ba.C.f988a
                java.lang.String r1 = r6.f42808a
                r2 = 0
                r4 = 384(0x180, float:5.38E-43)
                r5 = 2
                r0.d(r1, r2, r3, r4, r5)
            L2c:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.concerts.ConcertHubRoomFragment f42809a;

        public d(com.apple.android.music.concerts.ConcertHubRoomFragment r1) {
                r0 = this;
                r0.f42809a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.concerts.ConcertHubRoomFragment r0 = r0.f42809a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.concerts.ConcertHubRoomFragment.d f42810a;

        public e(com.apple.android.music.concerts.ConcertHubRoomFragment.d r1) {
                r0 = this;
                r0.f42810a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.concerts.ConcertHubRoomFragment$d r0 = r0.f42810a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f42811a;

        public f(p020ai.k r1) {
                r0 = this;
                r0.f42811a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f42811a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f42812a;

        public g(p020ai.k r1) {
                r0 = this;
                r0.f42812a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f42812a
                java.lang.Object r1 = r1.getValue()
                androidx.lifecycle.g0 r1 = (androidx.lifecycle.g0) r1
                boolean r0 = r1 instanceof androidx.lifecycle.InterfaceC2919q
                if (r0 == 0) goto Lf
                androidx.lifecycle.q r1 = (androidx.lifecycle.InterfaceC2919q) r1
                goto L10
            Lf:
                r1 = 0
            L10:
                if (r1 == 0) goto L17
                s3.a r1 = r1.getDefaultViewModelCreationExtras()
                return r1
            L17:
                s3.a$a r1 = p374s3.a.C0822a.f75177b
                return r1
        }
    }

    public ConcertHubRoomFragment() {
            r5 = this;
            r5.<init>()
            bi.y r0 = p042bi.y.f36259a
            r5.f42803b = r0
            Ck.F r0 = new Ck.F
            r1 = 5
            r0.<init>(r5, r1)
            com.apple.android.music.concerts.ConcertHubRoomFragment$d r1 = new com.apple.android.music.concerts.ConcertHubRoomFragment$d
            r1.<init>(r5)
            ai.m r2 = p020ai.m.NONE
            com.apple.android.music.concerts.ConcertHubRoomFragment$e r3 = new com.apple.android.music.concerts.ConcertHubRoomFragment$e
            r3.<init>(r1)
            ai.k r1 = p020ai.l.a(r2, r3)
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.concerts.ConcertHubRoomViewModel> r3 = com.apple.android.music.concerts.ConcertHubRoomViewModel.class
            vi.d r2 = r2.b(r3)
            com.apple.android.music.concerts.ConcertHubRoomFragment$f r3 = new com.apple.android.music.concerts.ConcertHubRoomFragment$f
            r3.<init>(r1)
            com.apple.android.music.concerts.ConcertHubRoomFragment$g r4 = new com.apple.android.music.concerts.ConcertHubRoomFragment$g
            r4.<init>(r1)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r2, r3, r4, r0)
            r5.f42804c = r0
            j8.h r0 = new j8.h
            r0.<init>()
            r5.f42805d = r0
            return
    }

    @Override // Yb.f
    public final void PageContent(p506z0.InterfaceC6988n r3, int r4) {
            r2 = this;
            r4 = 244174226(0xe8dcd92, float:3.495714E-30)
            r3.P(r4)
            z0.E1 r4 = Rb.n.f17013h
            j8.h r0 = r2.f42805d
            z0.P0 r4 = r4.b(r0)
            com.apple.android.music.concerts.ConcertHubRoomFragment$a r0 = new com.apple.android.music.concerts.ConcertHubRoomFragment$a
            r0.<init>(r2)
            r2 = -1404104494(0xffffffffac4f10d2, float:-2.9425806E-12)
            r1 = 1
            H0.h r2 = H0.i.c(r2, r1, r0, r3)
            r0 = 56
            p506z0.F.a(r4, r2, r3, r0)
            r3.J()
            return
    }

    @Override // Yb.i
    public final Zb.g getLockupFactory() {
            r0 = this;
            j8.h r0 = r0.f42805d
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r4) {
            r3 = this;
            super.onCreate(r4)
            android.os.Bundle r4 = r3.getArguments()
            r0 = 0
            if (r4 == 0) goto L11
            java.lang.String r1 = "intent_key_path"
            java.lang.String r4 = r4.getString(r1)
            goto L12
        L11:
            r4 = r0
        L12:
            if (r4 == 0) goto L21
            android.net.Uri r4 = android.net.Uri.parse(r4)
            if (r4 == 0) goto L21
            java.lang.String r1 = "containers"
            java.lang.String r4 = r4.getQueryParameter(r1)
            goto L22
        L21:
            r4 = r0
        L22:
            r3.f42802a = r4
            android.os.Bundle r4 = r3.getArguments()
            if (r4 == 0) goto L35
            java.lang.String r1 = "intent_key_query_parameters"
            java.lang.Class<java.util.HashMap> r2 = java.util.HashMap.class
            java.io.Serializable r4 = com.apple.android.music.utils.ExtensionsKt.l(r4, r1, r2)
            java.util.HashMap r4 = (java.util.HashMap) r4
            goto L36
        L35:
            r4 = r0
        L36:
            if (r4 == 0) goto L39
            r0 = r4
        L39:
            if (r0 == 0) goto L3c
            goto L3e
        L3c:
            bi.y r0 = p042bi.y.f36259a
        L3e:
            r3.f42803b = r0
            return
    }

    public final void t1(com.apple.android.music.concerts.x r20, p506z0.InterfaceC6988n r21, int r22) {
            r19 = this;
            r0 = r19
            r1 = r20
            r2 = r22
            java.lang.String r3 = "uiState"
            kotlin.jvm.internal.l.g(r1, r3)
            r3 = 2113024929(0x7df233a1, float:4.0242656E37)
            r4 = r21
            z0.q r12 = r4.i(r3)
            boolean r3 = r12.O(r1)
            r4 = 2
            if (r3 == 0) goto L1d
            r3 = 4
            goto L1e
        L1d:
            r3 = r4
        L1e:
            r3 = r3 | r2
            boolean r5 = r12.C(r0)
            if (r5 == 0) goto L28
            r5 = 32
            goto L2a
        L28:
            r5 = 16
        L2a:
            r3 = r3 | r5
            r3 = r3 & 19
            r5 = 18
            if (r3 != r5) goto L3e
            boolean r3 = r12.j()
            if (r3 != 0) goto L38
            goto L3e
        L38:
            r12.I()
        L3b:
            r14 = r12
            goto L2ca
        L3e:
            boolean r3 = r1 instanceof com.apple.android.music.concerts.x.b
            r5 = 0
            r6 = 0
            r7 = 1
            if (r3 == 0) goto L52
            r3 = 17741960(0x10eb888, float:2.6213676E-38)
            r12.P(r3)
            Sb.E1.a(r6, r12, r5, r7)
            r12.Y(r5)
            goto L3b
        L52:
            boolean r3 = r1 instanceof com.apple.android.music.concerts.x.a
            if (r3 == 0) goto L68
            r3 = 17844508(0x110491c, float:2.6501076E-38)
            r12.P(r3)
            r3 = r1
            com.apple.android.music.concerts.x$a r3 = (com.apple.android.music.concerts.x.a) r3
            java.util.List<com.apple.android.music.mediaapi.models.Error> r3 = r3.f42892a
            Sb.C2189f1.d(r3, r6, r12, r5, r4)
            r12.Y(r5)
            goto L3b
        L68:
            boolean r3 = r1 instanceof com.apple.android.music.concerts.x.c
            if (r3 == 0) goto L2d8
            r3 = 18081348(0x113e644, float:2.7164843E-38)
            r12.P(r3)
            r3 = r1
            com.apple.android.music.concerts.x$c r3 = (com.apple.android.music.concerts.x.c) r3
            java.util.ArrayList r3 = r3.f42894a
            java.lang.Object r3 = p042bi.v.d0(r3)
            kotlin.Pair r3 = (kotlin.Pair) r3
            if (r3 != 0) goto L90
            r12.Y(r5)
            z0.S0 r3 = r12.a0()
            if (r3 == 0) goto L2d7
            j8.j r4 = new j8.j
            r4.<init>(r0, r1, r2)
            r3.f85921d = r4
            return
        L90:
            java.lang.Object r8 = r3.getFirst()
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r3 = r3.getSecond()
            com.apple.android.music.mediaapi.models.internals.Relationship r3 = (com.apple.android.music.mediaapi.models.internals.Relationship) r3
            java.lang.String r9 = r3.getTitle()
            com.apple.android.music.mediaapi.models.MediaEntity[] r3 = r3.getEntities()
            if (r3 == 0) goto Lab
            java.util.List r3 = p042bi.n.m0(r3)
            goto Lac
        Lab:
            r3 = r6
        Lac:
            mh.w r10 = Gj.f.m(r12)
            r11 = r3
            java.util.Collection r11 = (java.util.Collection) r11
            if (r11 == 0) goto Lbb
            boolean r11 = r11.isEmpty()
            if (r11 == 0) goto Lbf
        Lbb:
            r3 = r5
            r14 = r12
            goto L2b5
        Lbf:
            r11 = 18530662(0x11ac166, float:2.842409E-38)
            r12.P(r11)
            if (r9 == 0) goto Ld0
            boolean r11 = Gj.A.Q(r9)
            if (r11 == 0) goto Lce
            goto Ld0
        Lce:
            r11 = r5
            goto Ld1
        Ld0:
            r11 = r7
        Ld1:
            r13 = -213290853(0xfffffffff349709b, float:-1.595971E31)
            r12.P(r13)
            if (r8 != 0) goto Lde
            r12.Y(r5)
            r13 = r6
            goto Lf7
        Lde:
            java.lang.String r13 = "favorite-artists-concerts"
            boolean r13 = r8.equals(r13)
            if (r13 != 0) goto Lf2
            java.lang.String r13 = "popular-concerts"
            boolean r13 = r8.equals(r13)
            if (r13 == 0) goto Lef
            goto Lf2
        Lef:
            W8.c r13 = W8.c.edgeToEdge
            goto Lf4
        Lf2:
            W8.c r13 = W8.c.f24807b
        Lf4:
            r12.Y(r5)
        Lf7:
            if (r13 != 0) goto L10e
            r12.Y(r5)
            r12.Y(r5)
            z0.S0 r3 = r12.a0()
            if (r3 == 0) goto L2d7
            cb.m0 r4 = new cb.m0
            r5 = 1
            r4.<init>(r2, r5, r0, r1)
            r3.f85921d = r4
            return
        L10e:
            W8.c r14 = W8.c.edgeToEdge
            z0.n$a$a r15 = p506z0.InterfaceC6988n.a.f86081a
            r7 = 6
            O0.i$a r4 = O0.i.a.f14365a
            r6 = 0
            if (r13 != r14) goto L1ed
            r13 = 18688700(0x11d2abc, float:2.8867006E-38)
            r12.P(r13)
            O0.i r4 = Gj.f.k(r4, r10, r6, r7)
            Sb.v r7 = Sb.C2298v.f20504a
            r13 = 831891940(0x3195a9e4, float:4.355785E-9)
            r12.P(r13)
            if (r11 != 0) goto L135
            boolean r11 = Rb.I.a(r12)
            if (r11 == 0) goto L133
            goto L135
        L133:
            r11 = r5
            goto L136
        L135:
            r11 = 1
        L136:
            r12.Y(r5)
            r7.getClass()
            r7 = 2
            r13 = 384(0x180, float:5.38E-43)
            S.T0 r7 = Sb.C2298v.e(r11, r6, r12, r13, r7)
            z0.E1 r11 = Rb.n.f17008c
            java.lang.Object r11 = r12.y(r11)
            bc.l r11 = (p036bc.l) r11
            float r11 = r11.f35817b
            r13 = 14
            S.T0 r6 = S.O0.b(r11, r6, r6, r6, r13)
            S.T0 r13 = O2.j.j(r7, r6, r12)
            r6 = 831897975(0x3195c177, float:4.358465E-9)
            r12.P(r6)
            if (r9 == 0) goto L188
            boolean r6 = Gj.A.Q(r9)
            if (r6 == 0) goto L166
            goto L188
        L166:
            r6 = 831900072(0x3195c9a8, float:4.3593964E-9)
            r12.P(r6)
            boolean r6 = r12.O(r9)
            java.lang.Object r7 = r12.A()
            if (r6 != 0) goto L178
            if (r7 != r15) goto L181
        L178:
            com.apple.android.music.collection.mediaapi.fragment.m0 r7 = new com.apple.android.music.collection.mediaapi.fragment.m0
            r6 = 7
            r7.<init>(r9, r6)
            r12.t(r7)
        L181:
            r6 = r7
            oi.l r6 = (p308oi.l) r6
            r12.Y(r5)
            goto L189
        L188:
            r6 = 0
        L189:
            r12.Y(r5)
            r7 = 831916436(0x31960994, float:4.3666635E-9)
            r12.P(r7)
            boolean r7 = r12.C(r0)
            java.lang.Object r9 = r12.A()
            if (r7 != 0) goto L19e
            if (r9 != r15) goto L1a7
        L19e:
            Aa.n r9 = new Aa.n
            r7 = 2
            r9.<init>(r0, r7)
            r12.t(r9)
        L1a7:
            oi.q r9 = (p308oi.q) r9
            r12.Y(r5)
            r7 = 831928717(0x3196398d, float:4.3721173E-9)
            r12.P(r7)
            boolean r7 = r12.C(r0)
            java.lang.Object r11 = r12.A()
            if (r7 != 0) goto L1be
            if (r11 != r15) goto L1c7
        L1be:
            Aa.o r11 = new Aa.o
            r7 = 3
            r11.<init>(r0, r7)
            r12.t(r11)
        L1c7:
            oi.p r11 = (p308oi.p) r11
            r12.Y(r5)
            r7 = r10
            r10 = r9
            r9 = 0
            r14 = r12
            r12 = 0
            r15 = r7
            r7 = r8
            r8 = 0
            r16 = r15
            r15 = 24576(0x6000, float:3.4438E-41)
            r17 = r16
            r16 = 288(0x120, float:4.04E-43)
            r18 = r5
            r5 = r3
            r3 = r18
            r18 = r17
            Sb.K3.a(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r14.Y(r3)
            r15 = r18
            goto L2a4
        L1ed:
            r14 = r5
            r5 = r3
            r3 = r14
            r18 = r10
            r14 = r12
            r10 = 20222580(0x1349274, float:3.3165854E-38)
            r14.P(r10)
            r10 = r18
            O0.i r4 = Gj.f.k(r4, r10, r6, r7)
            Sb.v r7 = Sb.C2298v.f20504a
            r12 = 831941412(0x31966b24, float:4.377755E-9)
            r14.P(r12)
            if (r11 != 0) goto L212
            boolean r11 = Rb.I.a(r14)
            if (r11 == 0) goto L210
            goto L212
        L210:
            r11 = r3
            goto L213
        L212:
            r11 = 1
        L213:
            r14.Y(r3)
            r7.getClass()
            r7 = 2
            r12 = 384(0x180, float:5.38E-43)
            S.T0 r11 = Sb.C2298v.e(r11, r6, r14, r12, r7)
            r6 = 831944267(0x3196764b, float:4.379023E-9)
            r14.P(r6)
            if (r9 == 0) goto L251
            boolean r6 = Gj.A.Q(r9)
            if (r6 == 0) goto L22f
            goto L251
        L22f:
            r6 = 831946364(0x31967e7c, float:4.379954E-9)
            r14.P(r6)
            boolean r6 = r14.O(r9)
            java.lang.Object r7 = r14.A()
            if (r6 != 0) goto L241
            if (r7 != r15) goto L24a
        L241:
            U5.Q r7 = new U5.Q
            r6 = 1
            r7.<init>(r9, r6)
            r14.t(r7)
        L24a:
            r6 = r7
            oi.l r6 = (p308oi.l) r6
            r14.Y(r3)
            goto L252
        L251:
            r6 = 0
        L252:
            r14.Y(r3)
            r7 = 831966164(0x3196cbd4, float:4.388747E-9)
            r14.P(r7)
            boolean r7 = r14.C(r0)
            java.lang.Object r9 = r14.A()
            if (r7 != 0) goto L267
            if (r9 != r15) goto L26f
        L267:
            j8.k r9 = new j8.k
            r9.<init>(r0)
            r14.t(r9)
        L26f:
            oi.q r9 = (p308oi.q) r9
            r14.Y(r3)
            r7 = 831978445(0x3196fbcd, float:4.394201E-9)
            r14.P(r7)
            boolean r7 = r14.C(r0)
            java.lang.Object r12 = r14.A()
            if (r7 != 0) goto L286
            if (r12 != r15) goto L28f
        L286:
            b3.j r12 = new b3.j
            r7 = 1
            r12.<init>(r0, r7)
            r14.t(r12)
        L28f:
            oi.p r12 = (p308oi.p) r12
            r14.Y(r3)
            r7 = r8
            r8 = r6
            r6 = r5
            r5 = r13
            r13 = 0
            r15 = r10
            r10 = r12
            r12 = r14
            r14 = 0
            Sb.E3.a(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r14 = r12
            r14.Y(r3)
        L2a4:
            z0.E1 r4 = Rb.n.f17007b
            z0.P0 r4 = r4.b(r15)
            H0.h r5 = p200j8.C5093b.f60281a
            r6 = 56
            p506z0.F.a(r4, r5, r14, r6)
            r14.Y(r3)
            goto L2c7
        L2b5:
            r4 = 18357186(0x1181bc2, float:2.7937906E-38)
            r14.P(r4)
            r5 = 0
            r6 = 0
            r4 = 0
            r8 = 0
            r9 = 7
            r7 = r14
            Sb.C2189f1.c(r4, r5, r6, r7, r8, r9)
            r14.Y(r3)
        L2c7:
            r14.Y(r3)
        L2ca:
            z0.S0 r3 = r14.a0()
            if (r3 == 0) goto L2d7
            j8.l r4 = new j8.l
            r4.<init>(r0, r1, r2)
            r3.f85921d = r4
        L2d7:
            return
        L2d8:
            r3 = r5
            r14 = r12
            r0 = 831858437(0x31952705, float:4.3409067E-9)
            ai.n r0 = J3.A.a(r0, r14, r3)
            throw r0
    }
}
