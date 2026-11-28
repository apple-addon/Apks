package com.apple.android.music.collection2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u001e²\u0006\u000e\u0010\u0005\u001a\u0004\u0018\u00010\u00048\nX\u008a\u0084\u0002²\u0006\u0012\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\nX\u008a\u0084\u0002²\u0006\u000e\u0010\n\u001a\u0004\u0018\u00010\t8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u000b\u001a\u0004\u0018\u00010\t8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\r\u001a\u0004\u0018\u00010\f8\nX\u008a\u0084\u0002²\u0006\f\u0010\u000f\u001a\u00020\u000e8\nX\u008a\u0084\u0002²\u0006\f\u0010\u0011\u001a\u00020\u00108\nX\u008a\u0084\u0002²\u0006\f\u0010\u0013\u001a\u00020\u00128\nX\u008a\u0084\u0002²\u0006\f\u0010\u0015\u001a\u00020\u00148\nX\u008a\u0084\u0002²\u0006\u0018\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u00168\nX\u008a\u0084\u0002²\u0006\f\u0010\u001a\u001a\u00020\u00148\nX\u008a\u0084\u0002²\u0006\f\u0010\u001b\u001a\u00020\u00148\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u001c\u001a\u00020\u00148\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\u001d\u001a\u00020\u00148\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;", "LYb/i;", "<init>", "()V", "LA7/a;", "footerData", "", "LC7/a;", "sortedViews", "Lcom/apple/android/music/mediaapi/models/Album;", "album", "currentAlbum", "", "upsellBannerTitle", "Lcom/apple/android/music/collection/mediaapi/viewmodel/b;", "actionButtonState", "LB7/i;", "containerState", "LN8/q;", "currentMetricsProvider", "", "titleInImage", "Lkotlin/Function1;", "", "", "onAudioBadgeClick", "isExplicitContentAllowed", "isPageSettled", "alreadyRevealed", "showCompleteAlbumRowVisible", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AlbumPageFragment extends Yb.i {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f39671k = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.d0 f39672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p020ai.t f39673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final E7.i f39674c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final E7.C1067a<com.apple.android.music.mediaapi.models.Album> f39675d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p357r7.e f39676e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Jh.b f39677f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public android.app.AlertDialog f39678g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p506z0.C0 f39679h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.apple.android.music.collection2.fragment.AlbumPageFragment.l f39680j;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection2.fragment.AlbumPageFragment$AlbumLegibilityGradient$1$1", f = "AlbumPageFragment.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection2.fragment.AlbumPageFragment f39681a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p397t7.e f39682b;

        public a(com.apple.android.music.collection2.fragment.AlbumPageFragment r1, p397t7.e r2, kotlin.coroutines.Continuation<? super com.apple.android.music.collection2.fragment.AlbumPageFragment.a> r3) {
                r0 = this;
                r0.f39681a = r1
                r0.f39682b = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.collection2.fragment.AlbumPageFragment$a r2 = new com.apple.android.music.collection2.fragment.AlbumPageFragment$a
                com.apple.android.music.collection2.fragment.AlbumPageFragment r0 = r1.f39681a
                t7.e r1 = r1.f39682b
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection2.fragment.AlbumPageFragment$a r0 = (com.apple.android.music.collection2.fragment.AlbumPageFragment.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                int r2 = com.apple.android.music.collection2.fragment.AlbumPageFragment.f39671k
                com.apple.android.music.collection2.fragment.AlbumPageFragment r2 = r1.f39681a
                com.apple.android.music.viewmodel.FloatingElementsViewModel r2 = r2.getFloatingElementsViewModel()
                t7.e r1 = r1.f39682b
                z0.M r1 = r1.f76118c
                java.lang.Object r1 = r1.getValue()
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                boolean r1 = r1.booleanValue()
                r2.setTopGradientVisible(r1)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public final /* synthetic */ B7.d f39683H;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public final /* synthetic */ Rb.C1875d f39684L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public final /* synthetic */ boolean f39685M;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ B7.e f39686a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection2.fragment.AlbumPageFragment f39687b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ N8.q f39688c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p435v7.F f39689d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ boolean f39690e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ p397t7.e f39691f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ H0.h f39692g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ p268mh.C5525w f39693h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ long f39694j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ B7.c f39695k;
        public final /* synthetic */ B7.f l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final /* synthetic */ H0.h f39696x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f39697y;

        public b(B7.e r1, com.apple.android.music.collection2.fragment.AlbumPageFragment r2, N8.q r3, p435v7.F r4, boolean r5, p397t7.e r6, H0.h r7, p268mh.C5525w r8, long r9, B7.c r11, B7.f r12, H0.h r13, p506z0.InterfaceC7000t0 r14, B7.d r15, Rb.C1875d r16, boolean r17) {
                r0 = this;
                r0.<init>()
                r0.f39686a = r1
                r0.f39687b = r2
                r0.f39688c = r3
                r0.f39689d = r4
                r0.f39690e = r5
                r0.f39691f = r6
                r0.f39692g = r7
                r0.f39693h = r8
                r0.f39694j = r9
                r0.f39695k = r11
                r0.l = r12
                r0.f39696x = r13
                r0.f39697y = r14
                r0.f39683H = r15
                r1 = r16
                r0.f39684L = r1
                r1 = r17
                r0.f39685M = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r19, java.lang.Integer r20) {
                r18 = this;
                r0 = r18
                r9 = r19
                z0.n r9 = (p506z0.InterfaceC6988n) r9
                r1 = r20
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                r1 = r1 & 3
                r2 = 2
                if (r1 != r2) goto L1f
                boolean r1 = r9.j()
                if (r1 != 0) goto L1a
                goto L1f
            L1a:
                r9.I()
                goto Lc4
            L1f:
                B7.e r11 = r0.f39686a
                z0.C0 r1 = r11.f940a
                java.lang.Object r1 = r1.getValue()
                B7.d r1 = (B7.d) r1
                if (r1 == 0) goto Lc4
                N8.q r1 = r0.f39688c
                N8.d r1 = r1.getMetricImpressionLogger()
                int r2 = com.apple.android.music.collection2.fragment.AlbumPageFragment.f39671k
                com.apple.android.music.collection2.fragment.AlbumPageFragment r2 = r0.f39687b
                com.apple.android.music.collection2.viewmodel.AlbumViewModel r3 = r2.y1()
                com.apple.android.music.mediaapi.models.MediaEntity r3 = r3.getData()
                com.apple.android.music.mediaapi.models.Album r3 = (com.apple.android.music.mediaapi.models.Album) r3
                r4 = 0
                r2.t1(r1, r3, r9, r4)
                O0.i$a r12 = O0.i.a.f14365a
                v7.F r1 = r0.f39689d
                v7.H r2 = r1.f77441h
                r13 = 0
                r17 = 13
                float r14 = r2.f77446a
                r15 = 0
                r16 = 0
                O0.i r2 = S.O0.j(r12, r13, r14, r15, r16, r17)
                r3 = -229553379(0xfffffffff2514b1d, float:-4.145483E30)
                r9.P(r3)
                mh.w r14 = r0.f39693h
                boolean r3 = r0.f39690e
                r4 = 1
                if (r3 == 0) goto L72
                com.apple.android.music.collection2.fragment.o r3 = new com.apple.android.music.collection2.fragment.o
                long r5 = r0.f39694j
                r3.<init>(r14, r5)
                r5 = -1000533478(0xffffffffc45d121a, float:-884.28284)
                H0.h r3 = H0.i.c(r5, r4, r3, r9)
            L70:
                r6 = r3
                goto L74
            L72:
                r3 = 0
                goto L70
            L74:
                r9.J()
                t7.e r3 = r0.f39691f
                Sa.o r8 = r3.f76116a
                com.apple.android.music.collection2.fragment.p r3 = new com.apple.android.music.collection2.fragment.p
                H0.h r5 = r0.f39696x
                B7.c r7 = r0.f39695k
                B7.f r10 = r0.l
                r3.<init>(r1, r7, r10, r5)
                r5 = 706643109(0x2a1e84a5, float:1.407924E-13)
                H0.h r3 = H0.i.c(r5, r4, r3, r9)
                com.apple.android.music.collection2.fragment.q r5 = new com.apple.android.music.collection2.fragment.q
                z0.t0 r10 = r0.f39697y
                r5.<init>(r1, r7, r14, r10)
                r7 = 452091542(0x1af25e96, float:1.00241666E-22)
                H0.h r5 = H0.i.c(r7, r4, r5, r9)
                com.apple.android.music.collection2.fragment.r r10 = new com.apple.android.music.collection2.fragment.r
                Rb.d r15 = r0.f39684L
                boolean r7 = r0.f39685M
                com.apple.android.music.collection2.fragment.AlbumPageFragment r12 = r0.f39687b
                B7.d r13 = r0.f39683H
                r16 = r1
                r17 = r7
                r10.<init>(r11, r12, r13, r14, r15, r16, r17)
                r1 = -82479912(0xfffffffffb1574d8, float:-7.760221E35)
                H0.h r1 = H0.i.c(r1, r4, r10, r9)
                H0.h r7 = r0.f39692g
                r10 = 224256(0x36c00, float:3.1425E-40)
                boolean r0 = r0.f39690e
                r4 = r2
                r2 = r0
                r0 = r4
                r4 = r5
                r5 = r1
                r1 = r16
                p435v7.E.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            Lc4:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Rb.C1875d f39698a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p435v7.F f39699b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ A7.a.C0004a f39700c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection2.fragment.AlbumPageFragment f39701d;

        public c(Rb.C1875d r1, p435v7.F r2, A7.a.C0004a r3, com.apple.android.music.collection2.fragment.AlbumPageFragment r4) {
                r0 = this;
                r0.<init>()
                r0.f39698a = r1
                r0.f39699b = r2
                r0.f39700c = r3
                r0.f39701d = r4
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r12, java.lang.Integer r13) {
                r11 = this;
                r6 = r12
                z0.n r6 = (p506z0.InterfaceC6988n) r6
                java.lang.Number r13 = (java.lang.Number) r13
                int r12 = r13.intValue()
                r13 = 3
                r12 = r12 & r13
                r0 = 2
                if (r12 != r0) goto L1a
                boolean r12 = r6.j()
                if (r12 != 0) goto L15
                goto L1a
            L15:
                r6.I()
                goto Le4
            L1a:
                Rb.d r12 = r11.f39698a
                m7.d$a r12 = r12.f16994d
                int r0 = r12.f65136b
                long r0 = F3.m.c(r0)
                z0.E1 r2 = Rb.n.f17010e
                java.lang.Object r2 = r6.y(r2)
                bc.g r2 = (p036bc.g) r2
                g8.a r2 = r2.f35716t
                z1.X r2 = r2.d(r6)
                O0.i$a r3 = O0.i.a.f14365a
                r4 = 1065353216(0x3f800000, float:1.0)
                O0.i r3 = S.C2062f1.e(r3, r4)
                r4 = 0
                O0.i r13 = S.C2062f1.v(r3, r4, r13)
                v7.F r3 = r11.f39699b
                float r5 = p417u7.e.f76494b
                float r7 = p417u7.e.f76495c
                float r3 = r3.f77438e
                O0.i r13 = S.O0.i(r13, r3, r5, r3, r7)
                r3 = 928520298(0x3758186a, float:1.2880288E-5)
                r6.P(r3)
                A7.a$a r3 = r11.f39700c
                boolean r5 = r3.f349c
                r7 = 1
                if (r5 == 0) goto L65
                com.apple.android.music.collection2.fragment.s r5 = new com.apple.android.music.collection2.fragment.s
                r5.<init>(r12)
                r8 = 1653308175(0x628b7b0f, float:1.2864824E21)
                H0.h r5 = H0.i.c(r8, r7, r5, r6)
                goto L66
            L65:
                r5 = r4
            L66:
                r6.J()
                java.util.ArrayList r8 = r3.f352f
                if (r8 == 0) goto L74
                boolean r9 = r8.isEmpty()
                if (r9 != 0) goto L74
                goto L75
            L74:
                r8 = r4
            L75:
                r9 = 928531370(0x375843aa, float:1.28903575E-5)
                r6.P(r9)
                if (r8 != 0) goto L7f
                r12 = r4
                goto L8d
            L7f:
                com.apple.android.music.collection2.fragment.t r9 = new com.apple.android.music.collection2.fragment.t
                com.apple.android.music.collection2.fragment.AlbumPageFragment r10 = r11.f39701d
                r9.<init>(r8, r12, r10)
                r12 = -1009857411(0xffffffffc3cecc7d, float:-413.59756)
                H0.h r12 = H0.i.c(r12, r7, r9, r6)
            L8d:
                r6.J()
                java.lang.String r8 = r3.f350d
                if (r8 == 0) goto L9b
                int r9 = r8.length()
                if (r9 <= 0) goto L9b
                goto L9c
            L9b:
                r8 = r4
            L9c:
                r9 = 928564238(0x3758c40e, float:1.2920251E-5)
                r6.P(r9)
                if (r8 != 0) goto La6
                r8 = r4
                goto Lb2
            La6:
                com.apple.android.music.collection2.fragment.u r9 = new com.apple.android.music.collection2.fragment.u
                r9.<init>(r8, r0, r2)
                r8 = 121728811(0x7416f2b, float:1.4552376E-34)
                H0.h r8 = H0.i.c(r8, r7, r9, r6)
            Lb2:
                r6.J()
                java.lang.String r3 = r3.f351e
                if (r3 == 0) goto Lc0
                int r9 = r3.length()
                if (r9 <= 0) goto Lc0
                goto Lc1
            Lc0:
                r3 = r4
            Lc1:
                r9 = 928573290(0x3758e76a, float:1.2928484E-5)
                r6.P(r9)
                if (r3 != 0) goto Lca
                goto Ld6
            Lca:
                com.apple.android.music.collection2.fragment.v r4 = new com.apple.android.music.collection2.fragment.v
                r4.<init>(r3, r0, r2)
                r0 = -467205716(0xffffffffe42701ac, float:-1.2322907E22)
                H0.h r4 = H0.i.c(r0, r7, r4, r6)
            Ld6:
                r6.J()
                A7.a$a r1 = r11.f39700c
                r7 = 0
                r3 = r12
                r0 = r13
                r2 = r5
                r5 = r4
                r4 = r8
                p417u7.d.a(r0, r1, r2, r3, r4, r5, r6, r7)
            Le4:
                kotlin.Unit r11 = kotlin.Unit.f62964a
                return r11
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f39702a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Rb.C1875d f39703b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection2.fragment.AlbumPageFragment f39704c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ N8.q f39705d;

        public d(java.lang.String r1, Rb.C1875d r2, com.apple.android.music.collection2.fragment.AlbumPageFragment r3, N8.q r4) {
                r0 = this;
                r0.<init>()
                r0.f39702a = r1
                r0.f39703b = r2
                r0.f39704c = r3
                r0.f39705d = r4
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r13, java.lang.Integer r14) {
                r12 = this;
                r4 = r13
                z0.n r4 = (p506z0.InterfaceC6988n) r4
                java.lang.Number r14 = (java.lang.Number) r14
                int r13 = r14.intValue()
                r13 = r13 & 3
                r14 = 2
                if (r13 != r14) goto L1a
                boolean r13 = r4.j()
                if (r13 != 0) goto L15
                goto L1a
            L15:
                r4.I()
                goto L98
            L1a:
                O0.i$a r13 = O0.i.a.f14365a
                r14 = 10
                float r14 = (float) r14
                z0.E1 r0 = Rb.n.f17008c
                java.lang.Object r0 = r4.y(r0)
                bc.l r0 = (p036bc.l) r0
                float r0 = r0.f35817b
                O0.i r13 = S.O0.g(r13, r0, r14)
                r14 = 1065353216(0x3f800000, float:1.0)
                O0.i r0 = S.C2062f1.e(r13, r14)
                r13 = 1834471286(0x6d57cf76, float:4.17438E27)
                r4.P(r13)
                long r13 = V0.C2558y.f23307e
                z0.E1 r1 = Rb.n.f17009d
                java.lang.Object r2 = r4.y(r1)
                bc.a r2 = (p036bc.a) r2
                long r2 = r2.f35623J
                java.lang.Object r1 = r4.y(r1)
                bc.a r1 = (p036bc.a) r1
                long r10 = r1.f35639Z
                r4.J()
                Rb.d r1 = r12.f39703b
                m7.d r2 = r1.f16993c
                int r2 = r2.f65124a
                long r8 = F3.m.c(r2)
                boolean r1 = r1.f16991a
                if (r1 == 0) goto L60
                long r13 = V0.C2558y.f23304b
            L60:
                r6 = r13
                Sb.g4 r2 = new Sb.g4
                r5 = r2
                r5.<init>(r6, r8, r10)
                r13 = 2062361343(0x7aed22ff, float:6.156421E35)
                r4.P(r13)
                com.apple.android.music.collection2.fragment.AlbumPageFragment r13 = r12.f39704c
                boolean r14 = r4.C(r13)
                N8.q r1 = r12.f39705d
                boolean r3 = r4.C(r1)
                r14 = r14 | r3
                java.lang.Object r3 = r4.A()
                if (r14 != 0) goto L84
                z0.n$a$a r14 = p506z0.InterfaceC6988n.a.f86081a
                if (r3 != r14) goto L8c
            L84:
                com.apple.android.music.collection2.fragment.w r3 = new com.apple.android.music.collection2.fragment.w
                r3.<init>(r13, r1)
                r4.t(r3)
            L8c:
                oi.a r3 = (p308oi.a) r3
                r4.J()
                java.lang.String r1 = r12.f39702a
                r5 = 0
                r6 = 0
                Sb.C2185e4.a(r0, r1, r2, r3, r4, r5, r6)
            L98:
                kotlin.Unit r12 = kotlin.Unit.f62964a
                return r12
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f39706a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Integer f39707b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p435v7.F f39708c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f39709d;

        public e(java.lang.String r1, java.lang.Integer r2, p435v7.F r3, p506z0.InterfaceC7000t0 r4) {
                r0 = this;
                r0.<init>()
                r0.f39706a = r1
                r0.f39707b = r2
                r0.f39708c = r3
                r0.f39709d = r4
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r8, java.lang.Integer r9) {
                r7 = this;
                r5 = r8
                z0.n r5 = (p506z0.InterfaceC6988n) r5
                java.lang.Number r9 = (java.lang.Number) r9
                int r8 = r9.intValue()
                r8 = r8 & 3
                r9 = 2
                if (r8 != r9) goto L19
                boolean r8 = r5.j()
                if (r8 != 0) goto L15
                goto L19
            L15:
                r5.I()
                goto L31
            L19:
                v7.F r8 = r7.f39708c
                z1.X r3 = r8.f77435b
                int r8 = com.apple.android.music.collection2.fragment.AlbumPageFragment.f39671k
                z0.t0 r8 = r7.f39709d
                java.lang.Object r8 = r8.getValue()
                r4 = r8
                oi.l r4 = (p308oi.l) r4
                r0 = 0
                r6 = 0
                java.lang.String r1 = r7.f39706a
                java.lang.Integer r2 = r7.f39707b
                Sb.N.c(r0, r1, r2, r3, r4, r5, r6)
            L31:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p507z1.C7015c f39710a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p435v7.F f39711b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ B7.c f39712c;

        public f(p507z1.C7015c r1, p435v7.F r2, B7.c r3) {
                r0 = this;
                r0.<init>()
                r0.f39710a = r1
                r0.f39711b = r2
                r0.f39712c = r3
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r7, java.lang.Integer r8) {
                r6 = this;
                r4 = r7
                z0.n r4 = (p506z0.InterfaceC6988n) r4
                java.lang.Number r8 = (java.lang.Number) r8
                int r7 = r8.intValue()
                r7 = r7 & 3
                r8 = 2
                if (r7 != r8) goto L19
                boolean r7 = r4.j()
                if (r7 != 0) goto L15
                goto L19
            L15:
                r4.I()
                goto L27
            L19:
                B7.c r7 = r6.f39712c
                com.apple.android.music.collection2.fragment.c r3 = r7.f928b
                v7.F r2 = r6.f39711b
                z1.c r1 = r6.f39710a
                r5 = 27648(0x6c00, float:3.8743E-41)
                r0 = 0
                p435v7.E.b(r0, r1, r2, r3, r4, r5)
            L27:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection2.fragment.AlbumPageFragment$PageContent$1$1", f = "AlbumPageFragment.kt", l = {}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection2.fragment.AlbumPageFragment f39713a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ N8.q f39714b;

        public g(com.apple.android.music.collection2.fragment.AlbumPageFragment r1, N8.q r2, kotlin.coroutines.Continuation<? super com.apple.android.music.collection2.fragment.AlbumPageFragment.g> r3) {
                r0 = this;
                r0.f39713a = r1
                r0.f39714b = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.collection2.fragment.AlbumPageFragment$g r2 = new com.apple.android.music.collection2.fragment.AlbumPageFragment$g
                com.apple.android.music.collection2.fragment.AlbumPageFragment r0 = r1.f39713a
                N8.q r1 = r1.f39714b
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection2.fragment.AlbumPageFragment$g r0 = (com.apple.android.music.collection2.fragment.AlbumPageFragment.g) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                int r2 = com.apple.android.music.collection2.fragment.AlbumPageFragment.f39671k
                com.apple.android.music.collection2.fragment.AlbumPageFragment r2 = r1.f39713a
                com.apple.android.music.collection2.viewmodel.AlbumViewModel r2 = r2.y1()
                boolean r2 = r2.shouldLogPageEvent()
                if (r2 == 0) goto L19
                r2 = 0
                N8.q r1 = r1.f39714b
                com.apple.android.music.metrics.c.i(r1, r2)
            L19:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection2.fragment.AlbumPageFragment$PageContent$2$1", f = "AlbumPageFragment.kt", l = {}, m = "invokeSuspend")
    public static final class h extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection2.fragment.AlbumPageFragment f39715a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p258m7.f f39716b;

        public h(com.apple.android.music.collection2.fragment.AlbumPageFragment r1, p258m7.f r2, kotlin.coroutines.Continuation<? super com.apple.android.music.collection2.fragment.AlbumPageFragment.h> r3) {
                r0 = this;
                r0.f39715a = r1
                r0.f39716b = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.collection2.fragment.AlbumPageFragment$h r2 = new com.apple.android.music.collection2.fragment.AlbumPageFragment$h
                com.apple.android.music.collection2.fragment.AlbumPageFragment r0 = r1.f39715a
                m7.f r1 = r1.f39716b
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection2.fragment.AlbumPageFragment$h r0 = (com.apple.android.music.collection2.fragment.AlbumPageFragment.h) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                int r2 = com.apple.android.music.collection2.fragment.AlbumPageFragment.f39671k
                com.apple.android.music.collection2.fragment.AlbumPageFragment r2 = r1.f39715a
                com.apple.android.music.viewmodel.FloatingElementsViewModel r2 = r2.getFloatingElementsViewModel()
                m7.f r1 = r1.f39716b
                r2.propagate(r1)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection2.fragment.AlbumPageFragment$PageContent$3$1", f = "AlbumPageFragment.kt", l = {}, m = "invokeSuspend")
    public static final class i extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection2.fragment.AlbumPageFragment f39717a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f39718b;

        public i(com.apple.android.music.collection2.fragment.AlbumPageFragment r1, boolean r2, kotlin.coroutines.Continuation<? super com.apple.android.music.collection2.fragment.AlbumPageFragment.i> r3) {
                r0 = this;
                r0.f39717a = r1
                r0.f39718b = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.collection2.fragment.AlbumPageFragment$i r2 = new com.apple.android.music.collection2.fragment.AlbumPageFragment$i
                com.apple.android.music.collection2.fragment.AlbumPageFragment r0 = r1.f39717a
                boolean r1 = r1.f39718b
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection2.fragment.AlbumPageFragment$i r0 = (com.apple.android.music.collection2.fragment.AlbumPageFragment.i) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                int r2 = com.apple.android.music.collection2.fragment.AlbumPageFragment.f39671k
                com.apple.android.music.collection2.fragment.AlbumPageFragment r2 = r1.f39717a
                com.apple.android.music.collection2.viewmodel.AlbumViewModel r2 = r2.y1()
                boolean r1 = r1.f39718b
                r2.onTabletChanged(r1)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f39719H;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f39720L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection2.fragment.AlbumPageFragment f39721a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p268mh.C5525w f39722b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Rb.C1875d f39723c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p378s7.EnumC6282a f39724d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ boolean f39725e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f39726f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<kotlin.Unit> f39727g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ p220k7.g f39728h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<kotlin.Unit> f39729j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ N8.q f39730k;
        public final /* synthetic */ B7.e l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final /* synthetic */ p397t7.e f39731x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final /* synthetic */ U.L f39732y;

        public j(com.apple.android.music.collection2.fragment.AlbumPageFragment r1, p268mh.C5525w r2, Rb.C1875d r3, p378s7.EnumC6282a r4, boolean r5, java.lang.String r6, p308oi.a r7, p220k7.g r8, p308oi.a r9, N8.q r10, B7.e r11, p397t7.e r12, U.L r13, p506z0.InterfaceC7000t0 r14, p506z0.InterfaceC7000t0 r15) {
                r0 = this;
                r0.<init>()
                r0.f39721a = r1
                r0.f39722b = r2
                r0.f39723c = r3
                r0.f39724d = r4
                r0.f39725e = r5
                r0.f39726f = r6
                r0.f39727g = r7
                r0.f39728h = r8
                r0.f39729j = r9
                r0.f39730k = r10
                r0.l = r11
                r0.f39731x = r12
                r0.f39732y = r13
                r0.f39719H = r14
                r0.f39720L = r15
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r25, java.lang.Integer r26) {
                r24 = this;
                r0 = r24
                r7 = r25
                z0.n r7 = (p506z0.InterfaceC6988n) r7
                r2 = r26
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                r2 = r2 & 3
                r3 = 2
                if (r2 != r3) goto L1f
                boolean r2 = r7.j()
                if (r2 != 0) goto L1a
                goto L1f
            L1a:
                r7.I()
                goto L1fc
            L1f:
                O0.i$a r2 = O0.i.a.f14365a
                r3 = 1065353216(0x3f800000, float:1.0)
                O0.i r4 = S.C2062f1.d(r2, r3)
                O0.e r5 = O0.c.a.f14339a
                r9 = 0
                m1.a0 r5 = S.C2076l.d(r5, r9)
                long r10 = r7.m()
                int r6 = java.lang.Long.hashCode(r10)
                z0.J0 r8 = r7.q()
                O0.i r4 = O0.h.c(r4, r7)
                o1.g$a r10 = p291o1.InterfaceC5563g.f66765I
                r10.getClass()
                o1.E$a r10 = p291o1.InterfaceC5563g.a.f66767b
                z0.c r11 = r7.k()
                if (r11 == 0) goto L1ff
                r7.G()
                boolean r11 = r7.g()
                if (r11 == 0) goto L58
                r7.H(r10)
                goto L5b
            L58:
                r7.r()
            L5b:
                o1.g$a$c r10 = p291o1.InterfaceC5563g.a.f66771f
                p506z0.H1.c(r5, r10, r7)
                o1.g$a$e r5 = p291o1.InterfaceC5563g.a.f66770e
                p506z0.H1.c(r8, r5, r7)
                java.lang.Integer r5 = java.lang.Integer.valueOf(r6)
                o1.g$a$b r6 = p291o1.InterfaceC5563g.a.f66772g
                p506z0.H1.a(r7, r5, r6)
                o1.g$a$a r5 = p291o1.InterfaceC5563g.a.f66773h
                p506z0.H1.b(r7, r5)
                o1.g$a$d r5 = p291o1.InterfaceC5563g.a.f66769d
                p506z0.H1.c(r4, r5, r7)
                int r4 = com.apple.android.music.collection2.fragment.AlbumPageFragment.f39671k
                com.apple.android.music.collection2.fragment.AlbumPageFragment r15 = r0.f39721a
                mh.w r4 = r0.f39722b
                Rb.d r5 = r0.f39723c
                r6 = 6
                r15.x1(r4, r5, r7, r6)
                O0.i r2 = S.C2062f1.d(r2, r3)
                r3 = -525477236(0xffffffffe0adda8c, float:-1.0021983E20)
                r7.P(r3)
                k7.g r3 = r0.f39728h
                boolean r5 = r7.O(r3)
                java.lang.Object r6 = r7.A()
                z0.n$a$a r10 = p506z0.InterfaceC6988n.a.f86081a
                if (r5 != 0) goto La1
                if (r6 != r10) goto L9f
                goto La1
            L9f:
                r11 = r3
                goto Lb9
            La1:
                com.apple.android.music.collection2.fragment.x r16 = new com.apple.android.music.collection2.fragment.x
                java.lang.String r21 = "onButtonPlaced(Landroidx/compose/ui/geometry/Rect;)V"
                r22 = 0
                r17 = 1
                java.lang.Class<k7.g> r19 = p220k7.g.class
                java.lang.String r20 = "onButtonPlaced"
                r18 = r3
                r16.<init>(r17, r18, r19, r20, r21, r22)
                r6 = r16
                r11 = r18
                r7.t(r6)
            Lb9:
                vi.g r6 = (p445vi.g) r6
                r7.J()
                oi.l r6 = (p308oi.l) r6
                r3 = -242789315(0xfffffffff187543d, float:-1.340234E30)
                r7.P(r3)
                z0.E1 r3 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
                java.lang.Object r3 = r7.y(r3)
                android.content.Context r3 = (android.content.Context) r3
                z0.J r5 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29973c
                java.lang.Object r5 = r7.y(r5)
                android.content.res.Resources r5 = (android.content.res.Resources) r5
                r8 = 2137253813(0x7f63e7b5, float:3.0293785E38)
                r7.P(r8)
                boolean r8 = r7.O(r5)
                boolean r14 = r0.f39725e
                boolean r13 = r7.c(r14)
                r8 = r8 | r13
                java.lang.String r13 = r0.f39726f
                boolean r16 = r7.O(r13)
                r8 = r8 | r16
                r25 = 0
                java.lang.Object r12 = r7.A()
                if (r8 != 0) goto Lfe
                if (r12 != r10) goto Lfa
                goto Lfe
            Lfa:
                r23 = r2
                goto L16a
            Lfe:
                if (r14 != 0) goto L105
                r12 = r25
                r23 = r2
                goto L167
            L105:
                ci.b r8 = Bd.c.i()
                java.lang.String r12 = "getString(...)"
                if (r13 == 0) goto L13d
                Ba.C$d r16 = new Ba.C$d
                r9 = 2132019115(0x7f1407ab, float:1.9676556E38)
                java.lang.String r9 = r5.getString(r9)
                kotlin.jvm.internal.l.f(r9, r12)
                O.g1 r1 = new O.g1
                r23 = r2
                r2 = 4
                r1.<init>(r6, r2)
                b0.P1 r2 = new b0.P1
                r6 = 1
                r2.<init>(r15, r3, r13, r6)
                r19 = 0
                r22 = 4
                r18 = 2131232226(0x7f0805e2, float:1.8080555E38)
                r20 = r1
                r21 = r2
                r17 = r9
                r16.<init>(r17, r18, r19, r20, r21, r22)
                r1 = r16
                r8.add(r1)
                goto L13f
            L13d:
                r23 = r2
            L13f:
                Ba.C$d r16 = new Ba.C$d
                r1 = 2132019620(0x7f1409a4, float:1.967758E38)
                java.lang.String r1 = r5.getString(r1)
                kotlin.jvm.internal.l.f(r1, r12)
                r19 = 0
                r22 = 12
                r18 = 2131231957(0x7f0804d5, float:1.808001E38)
                r20 = 0
                oi.a<kotlin.Unit> r2 = r0.f39727g
                r17 = r1
                r21 = r2
                r16.<init>(r17, r18, r19, r20, r21, r22)
                r1 = r16
                r8.add(r1)
                ci.b r1 = Bd.c.d(r8)
                r12 = r1
            L167:
                r7.t(r12)
            L16a:
                java.util.List r12 = (java.util.List) r12
                r7.J()
                r7.J()
                if (r14 == 0) goto L179
                oi.a<kotlin.Unit> r1 = r0.f39729j
                r5 = r1
            L177:
                r1 = r13
                goto L17c
            L179:
                r5 = r25
                goto L177
            L17c:
                com.apple.android.music.collection2.fragment.y r13 = new com.apple.android.music.collection2.fragment.y
                B7.e r2 = r0.l
                t7.e r3 = r0.f39731x
                U.L r6 = r0.f39732y
                z0.t0 r8 = r0.f39719H
                z0.t0 r9 = r0.f39720L
                r16 = r2
                r17 = r3
                r19 = r4
                r18 = r6
                r20 = r8
                r21 = r9
                r13.<init>(r14, r15, r16, r17, r18, r19, r20, r21)
                r9 = r19
                r2 = 353711900(0x1515371c, float:3.0133784E-26)
                r6 = 1
                H0.h r6 = H0.i.c(r2, r6, r13, r7)
                s7.a r3 = r0.f39724d
                r8 = 1572870(0x180006, float:2.20406E-39)
                r4 = r12
                r2 = r23
                p378s7.C6286e.a(r2, r3, r4, r5, r6, r7, r8)
                r2 = -525407933(0xffffffffe0aee943, float:-1.0082943E20)
                r7.P(r2)
                if (r1 == 0) goto L1f6
                N8.q r0 = r0.f39730k
                N8.d r1 = r0.getMetricImpressionLogger()
                r2 = 0
                p423ue.a.b(r1, r7, r2)
                N8.d r4 = r0.getMetricImpressionLogger()
                r0 = -525393590(0xffffffffe0af214a, float:-1.0095559E20)
                r7.P(r0)
                boolean r0 = r7.C(r15)
                java.lang.Object r1 = r7.A()
                if (r0 != 0) goto L1d4
                if (r1 != r10) goto L1e6
            L1d4:
                com.apple.android.music.collection2.fragment.z r13 = new com.apple.android.music.collection2.fragment.z
                java.lang.Class<com.apple.android.music.collection2.fragment.AlbumPageFragment> r16 = com.apple.android.music.collection2.fragment.AlbumPageFragment.class
                java.lang.String r17 = "onClassicalTooltipDismissed"
                r14 = 0
                java.lang.String r18 = "onClassicalTooltipDismissed()V"
                r19 = 0
                r13.<init>(r14, r15, r16, r17, r18, r19)
                r7.t(r13)
                r1 = r13
            L1e6:
                vi.g r1 = (p445vi.g) r1
                r7.J()
                r5 = r1
                oi.a r5 = (p308oi.a) r5
                r6 = 0
                r8 = 384(0x180, float:5.38E-43)
                r3 = r9
                r2 = r11
                p220k7.b.a(r2, r3, r4, r5, r6, r7, r8)
            L1f6:
                r7.J()
                r7.u()
            L1fc:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
            L1ff:
                r25 = 0
                Nj.K.g()
                throw r25
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f39733a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f39734b = null;

        static {
                com.apple.android.music.collection.mediaapi.viewmodel.h[] r0 = com.apple.android.music.collection.mediaapi.viewmodel.h.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                com.apple.android.music.collection.mediaapi.viewmodel.h r2 = com.apple.android.music.collection.mediaapi.viewmodel.h.TRACKACTION_ML_NOT_READY     // Catch: java.lang.NoSuchFieldError -> L10
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                r2 = 2
                com.apple.android.music.collection.mediaapi.viewmodel.h r3 = com.apple.android.music.collection.mediaapi.viewmodel.h.TRACKACTION_SHOW_UPSELL     // Catch: java.lang.NoSuchFieldError -> L19
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r0[r3] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                r3 = 3
                com.apple.android.music.collection.mediaapi.viewmodel.h r4 = com.apple.android.music.collection.mediaapi.viewmodel.h.CONTAINER_REMOVED_FROM_LIB     // Catch: java.lang.NoSuchFieldError -> L22
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r0[r4] = r3     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                r4 = 4
                com.apple.android.music.collection.mediaapi.viewmodel.h r5 = com.apple.android.music.collection.mediaapi.viewmodel.h.GENERIC_ERROR_WITH_RETRY     // Catch: java.lang.NoSuchFieldError -> L2b
                int r5 = r5.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r0[r5] = r4     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                r5 = 5
                com.apple.android.music.collection.mediaapi.viewmodel.h r6 = com.apple.android.music.collection.mediaapi.viewmodel.h.CONTENT_NOT_AVAILABLE     // Catch: java.lang.NoSuchFieldError -> L34
                int r6 = r6.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r0[r6] = r5     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                com.apple.android.music.collection2.fragment.AlbumPageFragment.k.f39733a = r0
                com.apple.android.music.collection.mediaapi.viewmodel.a[] r0 = com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.collection.mediaapi.viewmodel.a r6 = com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a.DOWNLOADED     // Catch: java.lang.NoSuchFieldError -> L45
                int r6 = r6.ordinal()     // Catch: java.lang.NoSuchFieldError -> L45
                r0[r6] = r1     // Catch: java.lang.NoSuchFieldError -> L45
            L45:
                com.apple.android.music.collection.mediaapi.viewmodel.a r1 = com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a.DOWNLOAD     // Catch: java.lang.NoSuchFieldError -> L4d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L4d
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L4d
            L4d:
                com.apple.android.music.collection.mediaapi.viewmodel.a r1 = com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a.DOWNLOADING     // Catch: java.lang.NoSuchFieldError -> L55
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L55
                r0[r1] = r3     // Catch: java.lang.NoSuchFieldError -> L55
            L55:
                com.apple.android.music.collection.mediaapi.viewmodel.a r1 = com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a.ADD     // Catch: java.lang.NoSuchFieldError -> L5d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L5d
                r0[r1] = r4     // Catch: java.lang.NoSuchFieldError -> L5d
            L5d:
                com.apple.android.music.collection.mediaapi.viewmodel.a r1 = com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a.LOADING     // Catch: java.lang.NoSuchFieldError -> L65
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L65
                r0[r1] = r5     // Catch: java.lang.NoSuchFieldError -> L65
            L65:
                com.apple.android.music.collection2.fragment.AlbumPageFragment.k.f39734b = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection2.fragment.AlbumPageFragment f39735a;

        public l(com.apple.android.music.collection2.fragment.AlbumPageFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f39735a = r1
                return
        }

        public final void onEventMainThread(com.apple.android.music.download.events.DownloadServiceProgressAvailableEvent r2) {
                r1 = this;
                java.lang.String r0 = "event"
                kotlin.jvm.internal.l.g(r2, r0)
                int r0 = com.apple.android.music.collection2.fragment.AlbumPageFragment.f39671k
                com.apple.android.music.collection2.fragment.AlbumPageFragment r1 = r1.f39735a
                com.apple.android.music.collection2.viewmodel.AlbumViewModel r1 = r1.y1()
                Dh.b r2 = r2.a()
                r1.reRegisterDownloadListener(r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection2.fragment.AlbumPageFragment f39736a;

        public m(com.apple.android.music.collection2.fragment.AlbumPageFragment r1) {
                r0 = this;
                r0.f39736a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.collection2.fragment.AlbumPageFragment r0 = r0.f39736a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection2.fragment.AlbumPageFragment.m f39737a;

        public n(com.apple.android.music.collection2.fragment.AlbumPageFragment.m r1) {
                r0 = this;
                r0.f39737a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.collection2.fragment.AlbumPageFragment$m r0 = r0.f39737a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class o extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f39738a;

        public o(p020ai.k r1) {
                r0 = this;
                r0.f39738a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f39738a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class p extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f39739a;

        public p(p020ai.k r1) {
                r0 = this;
                r0.f39739a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f39739a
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

    public AlbumPageFragment() {
            r5 = this;
            r5.<init>()
            b7.a r0 = new b7.a
            r1 = 1
            r0.<init>(r5, r1)
            com.apple.android.music.collection2.fragment.AlbumPageFragment$m r1 = new com.apple.android.music.collection2.fragment.AlbumPageFragment$m
            r1.<init>(r5)
            ai.m r2 = p020ai.m.NONE
            com.apple.android.music.collection2.fragment.AlbumPageFragment$n r3 = new com.apple.android.music.collection2.fragment.AlbumPageFragment$n
            r3.<init>(r1)
            ai.k r1 = p020ai.l.a(r2, r3)
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.collection2.viewmodel.AlbumViewModel> r3 = com.apple.android.music.collection2.viewmodel.AlbumViewModel.class
            vi.d r2 = r2.b(r3)
            com.apple.android.music.collection2.fragment.AlbumPageFragment$o r3 = new com.apple.android.music.collection2.fragment.AlbumPageFragment$o
            r3.<init>(r1)
            com.apple.android.music.collection2.fragment.AlbumPageFragment$p r4 = new com.apple.android.music.collection2.fragment.AlbumPageFragment$p
            r4.<init>(r1)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r2, r3, r4, r0)
            r5.f39672a = r0
            Ck.h0 r0 = new Ck.h0
            r1 = 5
            r0.<init>(r5, r1)
            ai.t r0 = p020ai.l.b(r0)
            r5.f39673b = r0
            E7.i r0 = new E7.i
            r0.<init>()
            r5.f39674c = r0
            E7.a r0 = new E7.a
            Q9.f r1 = new Q9.f
            r2 = 3
            r1.<init>(r5, r2)
            Sa.J r2 = new Sa.J
            r3 = 1
            r2.<init>(r5, r3)
            O4.z r3 = new O4.z
            r4 = 4
            r3.<init>(r5, r4)
            r0.<init>(r1, r2, r3)
            r5.f39675d = r0
            r7.e r0 = new r7.e
            r0.<init>()
            r5.f39676e = r0
            r0 = 0
            z0.C0 r0 = C4.f.h(r0)
            r5.f39679h = r0
            com.apple.android.music.collection2.fragment.AlbumPageFragment$l r0 = new com.apple.android.music.collection2.fragment.AlbumPageFragment$l
            r0.<init>(r5)
            r5.f39680j = r0
            return
    }

    public final void A1(p493y7.H r22, android.view.View r23, com.apple.android.music.mediaapi.models.Album r24) {
            r21 = this;
            r1 = r22
            r2 = 0
            boolean r3 = r1 instanceof y7.H.d
            if (r3 == 0) goto L3e
            y7.H$d r1 = (y7.H.d) r1
            D7.s r1 = r1.f84927a
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r2 = r21.y1()
            java.lang.Integer r1 = r2.trackPositionOf(r1)
            if (r1 == 0) goto L145
            int r4 = r1.intValue()
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r1 = r21.y1()
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r1.getItemAtPos(r4)
            if (r2 != 0) goto L25
            goto L145
        L25:
            r2.getTitle()
            if (r23 == 0) goto L145
            if (r24 == 0) goto L145
            r3 = r21
            o7.E r0 = r3.z1()
            android.os.Bundle r5 = r3.getArguments()
            r3 = r23
            r1 = r24
            r0.L0(r1, r2, r3, r4, r5)
            return
        L3e:
            r3 = r21
            r0 = r23
            r4 = r24
            boolean r5 = r1 instanceof y7.H.b
            if (r5 == 0) goto L123
            r0 = r1
            y7.H$b r0 = (y7.H.b) r0
            java.util.List<D7.s> r0 = r0.f84925a
            if (r4 == 0) goto L145
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r1 = r3.y1()
            Qj.x0 r1 = r1.isAddMusicMode()
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L65
            goto L145
        L65:
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r1 = r3.y1()
            java.util.List r1 = r1.tracksOfGroup(r0)
            java.lang.Object r5 = p042bi.v.d0(r1)
            com.apple.android.music.mediaapi.models.MediaEntity r5 = (com.apple.android.music.mediaapi.models.MediaEntity) r5
            if (r5 == 0) goto L7a
            java.lang.String r6 = r5.getId()
            goto L7b
        L7a:
            r6 = 0
        L7b:
            if (r5 == 0) goto L11b
            if (r6 != 0) goto L81
            goto L11b
        L81:
            r1.size()
            r4.getTitle()
            o7.E r0 = r3.z1()
            android.os.Bundle r5 = r3.getArguments()
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r3 = r3.y1()
            int r3 = r3.getLaunchMode()
            r6 = 1
            if (r3 != r6) goto L9b
            goto L9c
        L9b:
            r6 = r2
        L9c:
            r0.getClass()
            com.apple.android.music.model.CollectionItemView r3 = r4.toCollectionItemView(r5)
            if (r3 != 0) goto La7
            goto L145
        La7:
            android.os.Bundle r7 = new android.os.Bundle
            if (r5 != 0) goto Lad
            android.os.Bundle r5 = android.os.Bundle.EMPTY
        Lad:
            r7.<init>(r5)
            java.lang.String r5 = "adamId"
            java.lang.String r8 = r3.getId()
            r7.putString(r5, r8)
            java.lang.String r5 = "KEY_COLLECTION_ID"
            java.lang.String r8 = r4.catalogId()
            r7.putString(r5, r8)
            r8 = 0
            if (r6 == 0) goto Lcb
            long r5 = r3.getPersistentId()
            goto Lcc
        Lcb:
            r5 = r8
        Lcc:
            java.lang.String r10 = "medialibrary_pid"
            r7.putLong(r10, r5)
            r7.toString()
            p7.a r11 = new p7.a
            java.util.Collection r1 = (java.util.Collection) r1
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = new com.apple.android.music.mediaapi.models.MediaEntity[r2]
            java.lang.Object[] r1 = r1.toArray(r5)
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r1
            r11.<init>(r1, r7, r4)
            com.apple.android.music.common.activity.BaseActivity r15 = r0.K()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.l.f(r15, r0)
            com.apple.android.music.player.L0 r0 = com.apple.android.music.player.L0.f45981a
            int r0 = r11.getItemCount()
            if (r0 != 0) goto Lf8
            r3.getTitle()
            return
        Lf8:
            r7.getLong(r10, r8)
            r3.getTitle()
            com.apple.android.music.model.CollectionItemView r12 = r11.getItemAtIndex(r2)
            java.lang.String r16 = r3.getRecommendationId()
            android.util.Pair[] r0 = new android.util.Pair[r2]
            com.apple.android.music.player.K0 r1 = new com.apple.android.music.player.K0
            r1.<init>(r15, r12, r3, r2)
            r13 = 0
            r20 = 64
            r14 = 1
            r17 = 0
            r18 = r0
            r19 = r1
            com.apple.android.music.player.L0.y(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            return
        L11b:
            java.lang.Object r0 = p042bi.v.d0(r0)
            java.util.Objects.toString(r0)
            return
        L123:
            boolean r5 = r1 instanceof y7.H.e
            if (r5 == 0) goto L12f
            y7.H$e r1 = (y7.H.e) r1
            D7.s r1 = r1.f84928a
            r3.B1(r1, r0, r4)
            return
        L12f:
            boolean r5 = r1 instanceof y7.H.a
            if (r5 == 0) goto L13b
            y7.H$a r1 = (y7.H.a) r1
            D7.s r1 = r1.f84924a
            r3.B1(r1, r0, r4)
            return
        L13b:
            boolean r0 = r1 instanceof y7.H.c
            if (r0 == 0) goto L164
            android.os.Bundle r0 = r3.getArguments()
            if (r0 != 0) goto L146
        L145:
            return
        L146:
            java.lang.String r1 = "intent_key_filter_by_entity"
            r0.remove(r1)
            java.lang.String r1 = "launchMode"
            r0.putInt(r1, r2)
            java.lang.String r1 = "intent_key_library_downloaded_music"
            r0.putBoolean(r1, r2)
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r1 = r3.y1()
            r1.withArguments(r0)
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r0 = r3.y1()
            r0.reloadData()
            return
        L164:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
    }

    public final void B1(D7.s r7, android.view.View r8, com.apple.android.music.mediaapi.models.Album r9) {
            r6 = this;
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r0 = r6.y1()
            java.lang.Integer r7 = r0.trackPositionOf(r7)
            if (r7 == 0) goto L29
            int r4 = r7.intValue()
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r7 = r6.y1()
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r7.getItemAtPos(r4)
            if (r8 == 0) goto L29
            if (r9 == 0) goto L29
            if (r2 == 0) goto L29
            o7.E r0 = r6.z1()
            android.os.Bundle r5 = r6.getArguments()
            r3 = r8
            r1 = r9
            r0.M0(r1, r2, r3, r4, r5)
        L29:
            return
    }

    public final void C1(com.apple.android.music.model.CollectionItemView r10) {
            r9 = this;
            boolean r0 = r9.isAdded()
            if (r0 != 0) goto L7
            return
        L7:
            r0 = 2132019622(0x7f1409a6, float:1.9677584E38)
            java.lang.String r0 = r9.getString(r0)
            java.lang.String r1 = "getString(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            android.content.Context r2 = r9.getContext()
            if (r2 == 0) goto L36
            com.apple.android.music.metrics.b r1 = com.apple.android.music.metrics.b.INSTANCE
            java.util.HashMap r8 = new java.util.HashMap
            r8.<init>()
            java.lang.String r1 = com.apple.android.music.metrics.b.q(r10)
            java.lang.String r3 = "kind"
            r8.put(r3, r1)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SHARE
            java.lang.String r5 = r10.getId()
            r6 = 0
            r7 = 0
            com.apple.android.music.metrics.b.t(r2, r3, r4, r5, r6, r7, r8)
        L36:
            com.apple.android.music.common.actionsheet.U r1 = new com.apple.android.music.common.actionsheet.U
            r1.<init>()
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            java.lang.String r3 = "BUNDLE_KEY_ITEM"
            r2.putSerializable(r3, r10)
            java.lang.String r10 = "BUNDLE_KEY_TITLE"
            r2.putString(r10, r0)
            r1.setArguments(r2)
            androidx.fragment.app.t r9 = r9.requireActivity()
            androidx.fragment.app.H r9 = r9.M()
            java.lang.String r10 = "ShareSheet"
            r1.show(r9, r10)
            return
    }

    @Override // Yb.f
    public final void PageContent(p506z0.InterfaceC6988n r56, int r57) {
            r55 = this;
            r1 = r55
            r0 = r56
            r2 = 2025088483(0x78b465e3, float:2.9271248E34)
            r0.P(r2)
            z0.E1 r2 = Rb.n.f17014i
            java.lang.Object r2 = r0.y(r2)
            r10 = r2
            N8.q r10 = (N8.q) r10
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r2 = r1.y1()
            B7.e r11 = r2.getHeaderState()
            z0.C0 r2 = r11.f943d
            java.lang.Object r2 = r2.getValue()
            m7.f r2 = (p258m7.f) r2
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r3 = r1.y1()
            Qj.x0 r3 = r3.getFooterData()
            z0.t0 r14 = p333q3.b.c(r3, r0)
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r3 = r1.y1()
            Qj.x0 r3 = r3.getSortedViews()
            z0.t0 r15 = p333q3.b.c(r3, r0)
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r3 = r1.y1()
            androidx.lifecycle.H r3 = r3.getResult()
            z0.t0 r3 = com.apple.android.music.library3.librarypin.j.g(r3, r0)
            r4 = 1579767428(0x5e295684, float:3.0505213E18)
            r0.P(r4)
            java.lang.Object r4 = r0.A()
            z0.n$a$a r5 = p506z0.InterfaceC6988n.a.f86081a
            if (r4 != r5) goto L64
            z0.a1 r4 = p506z0.C6955a1.f85997a
            b0.u0 r6 = new b0.u0
            r7 = 1
            r6.<init>(r3, r7)
            z0.M r4 = C4.f.g(r6, r4)
            r0.t(r4)
        L64:
            z0.D1 r4 = (p506z0.D1) r4
            r0.J()
            java.lang.Object r3 = r4.getValue()
            com.apple.android.music.mediaapi.models.Album r3 = (com.apple.android.music.mediaapi.models.Album) r3
            r6 = 0
            if (r3 == 0) goto L77
            java.lang.String r3 = r3.getId()
            goto L78
        L77:
            r3 = r6
        L78:
            r7 = 0
            r8 = 1
            if (r3 == 0) goto L85
            int r3 = r3.length()
            if (r3 != 0) goto L83
            goto L85
        L83:
            r3 = r7
            goto L86
        L85:
            r3 = r8
        L86:
            r3 = r3 ^ r8
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r3)
            r12 = 1579773217(0x5e296d21, float:3.0521126E18)
            r0.P(r12)
            boolean r12 = r0.C(r1)
            boolean r13 = r0.C(r10)
            r12 = r12 | r13
            java.lang.Object r13 = r0.A()
            if (r12 != 0) goto La2
            if (r13 != r5) goto Laa
        La2:
            com.apple.android.music.collection2.fragment.AlbumPageFragment$g r13 = new com.apple.android.music.collection2.fragment.AlbumPageFragment$g
            r13.<init>(r1, r10, r6)
            r0.t(r13)
        Laa:
            oi.p r13 = (p308oi.p) r13
            r0.J()
            p506z0.V.g(r9, r13, r0)
            java.lang.Object r9 = r4.getValue()
            com.apple.android.music.mediaapi.models.Album r9 = (com.apple.android.music.mediaapi.models.Album) r9
            z0.t0 r9 = C4.f.j(r9, r0)
            r12 = 3
            U.L r13 = U.O.a(r7, r0, r12)
            r7 = 1579782177(0x5e299021, float:3.0545755E18)
            r0.P(r7)
            java.lang.Object r7 = r0.A()
            if (r7 != r5) goto Ld6
            Xa.a r7 = new Xa.a
            r12 = 1
            r7.<init>(r1, r12, r9)
            r0.t(r7)
        Ld6:
            oi.a r7 = (p308oi.a) r7
            r12 = 1579784643(0x5e2999c3, float:3.0552534E18)
            java.lang.Object r12 = A.b.c(r0, r12)
            if (r12 != r5) goto Lea
            Sb.G2 r12 = new Sb.G2
            r8 = 1
            r12.<init>(r1, r8, r9)
            r0.t(r12)
        Lea:
            r9 = r12
            oi.a r9 = (p308oi.a) r9
            r0.J()
            java.lang.String r8 = "scheme"
            kotlin.jvm.internal.l.g(r2, r8)
            r8 = 261086134(0xf8fdbb6, float:1.4185518E-29)
            r0.P(r8)
            boolean r8 = com.apple.android.music.utils.ExtensionsKt.o()
            r12 = -1920667962(0xffffffff8d84eec6, float:-8.192611E-31)
            r0.P(r12)
            boolean r12 = r0.O(r2)
            boolean r8 = r0.c(r8)
            r8 = r8 | r12
            java.lang.Object r12 = r0.A()
            if (r8 != 0) goto L12b
            if (r12 != r5) goto L117
            goto L12b
        L117:
            r33 = r2
            r26 = r3
            r25 = r4
            r27 = r7
            r29 = r9
            r28 = r10
            r32 = r13
            r30 = r14
            r31 = r15
            goto L1ea
        L12b:
            Rb.d r16 = new Rb.d
            boolean r17 = r2.d()
            int r8 = r2.b()
            long r18 = F3.m.c(r8)
            m7.d r20 = r2.a()
            m7.d$a r21 = r2.c()
            int r8 = r2.f65150j
            long r22 = F3.m.c(r8)
            m7.d r8 = r2.a()
            m7.d$a r12 = r2.c()
            int r6 = r8.f65124a
            r26 = r3
            r25 = r4
            long r3 = F3.m.c(r6)
            int r6 = r12.f65136b
            r24 = r6
            r27 = r7
            long r6 = F3.m.c(r24)
            r29 = r9
            r28 = r10
            long r9 = F3.m.c(r24)
            r30 = r14
            int r14 = r12.f65137c
            r32 = r14
            r31 = r15
            long r14 = F3.m.c(r32)
            r33 = r2
            long r1 = F3.m.c(r32)
            int r32 = r33.b()
            long r35 = F3.m.c(r32)
            r32 = r13
            int r13 = r12.f65138d
            long r37 = F3.m.c(r13)
            int r13 = r12.f65139e
            long r39 = F3.m.c(r13)
            int r12 = r12.f65144j
            long r50 = F3.m.c(r12)
            Sb.z5 r41 = new Sb.z5
            bc.s r12 = new bc.s
            r12.<init>(r3, r14)
            bc.s r3 = new bc.s
            r3.<init>(r6, r14)
            bc.s r4 = new bc.s
            r4.<init>(r9, r1)
            bc.s r13 = new bc.s
            r13.<init>(r6, r14)
            bc.s r6 = new bc.s
            r6.<init>(r9, r1)
            bc.s r7 = new bc.s
            r7.<init>(r9, r1)
            bc.s r1 = new bc.s
            long r9 = F3.m.c(r24)
            r1.<init>(r9, r14)
            bc.y r49 = new bc.y
            r34 = r49
            r34.<init>(r35, r37, r39)
            int r2 = r8.f65131h
            long r52 = F3.m.c(r2)
            r48 = r1
            r43 = r3
            r44 = r4
            r46 = r6
            r47 = r7
            r42 = r12
            r45 = r13
            r41.<init>(r42, r43, r44, r45, r46, r47, r48, r49, r50, r52)
            r24 = r41
            r16.<init>(r17, r18, r20, r21, r22, r24)
            r12 = r16
            r0.t(r12)
        L1ea:
            r3 = r12
            Rb.d r3 = (Rb.C1875d) r3
            r0.J()
            r0.J()
            mh.w r2 = Gj.f.m(r0)
            r1 = 1579791319(0x5e29b3d7, float:3.0570885E18)
            r0.P(r1)
            r1 = r55
            boolean r4 = r0.C(r1)
            r6 = r33
            boolean r7 = r0.O(r6)
            r4 = r4 | r7
            java.lang.Object r7 = r0.A()
            if (r4 != 0) goto L212
            if (r7 != r5) goto L21b
        L212:
            com.apple.android.music.collection2.fragment.AlbumPageFragment$h r7 = new com.apple.android.music.collection2.fragment.AlbumPageFragment$h
            r4 = 0
            r7.<init>(r1, r6, r4)
            r0.t(r7)
        L21b:
            oi.p r7 = (p308oi.p) r7
            r0.J()
            p506z0.V.g(r6, r7, r0)
            z0.C0 r4 = r11.f941b
            java.lang.Object r4 = r4.getValue()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            java.lang.String r6 = "lazyListState"
            r13 = r32
            kotlin.jvm.internal.l.g(r13, r6)
            r6 = -2094839320(0xffffffff832349e8, float:-4.7986235E-37)
            r0.P(r6)
            r6 = 228179747(0xd99bf23, float:9.4753675E-31)
            r0.P(r6)
            boolean r6 = r0.O(r13)
            boolean r7 = r0.c(r4)
            r6 = r6 | r7
            java.lang.Object r7 = r0.A()
            if (r6 != 0) goto L253
            if (r7 != r5) goto L25b
        L253:
            t7.e r7 = new t7.e
            r7.<init>(r13, r4)
            r0.t(r7)
        L25b:
            r12 = r7
            t7.e r12 = (p397t7.e) r12
            r0.J()
            r0.J()
            boolean r6 = Rb.I.a(r0)
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r6)
            r8 = 1579800463(0x5e29d78f, float:3.059602E18)
            r0.P(r8)
            boolean r8 = r0.C(r1)
            boolean r9 = r0.c(r6)
            r8 = r8 | r9
            java.lang.Object r9 = r0.A()
            if (r8 != 0) goto L283
            if (r9 != r5) goto L28c
        L283:
            com.apple.android.music.collection2.fragment.AlbumPageFragment$i r9 = new com.apple.android.music.collection2.fragment.AlbumPageFragment$i
            r8 = 0
            r9.<init>(r1, r6, r8)
            r0.t(r9)
        L28c:
            oi.p r9 = (p308oi.p) r9
            r0.J()
            p506z0.V.g(r7, r9, r0)
            if (r4 == 0) goto L29b
            if (r6 != 0) goto L29b
            s7.a r4 = p378s7.EnumC6282a.Overlay
            goto L2a3
        L29b:
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r4 = r1.y1()
            s7.a r4 = r4.getAppBarLayoutStyle()
        L2a3:
            java.lang.Object r6 = r25.getValue()
            com.apple.android.music.mediaapi.models.Album r6 = (com.apple.android.music.mediaapi.models.Album) r6
            r7 = 1579809068(0x5e29f92c, float:3.0619673E18)
            r0.P(r7)
            boolean r6 = r0.O(r6)
            java.lang.Object r7 = r0.A()
            if (r6 != 0) goto L2bb
            if (r7 != r5) goto L2d0
        L2bb:
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r6 = r1.y1()
            k7.d r6 = r6.getClassicalHelper()
            java.lang.Object r7 = r25.getValue()
            com.apple.android.music.mediaapi.models.Album r7 = (com.apple.android.music.mediaapi.models.Album) r7
            java.lang.String r7 = r6.c(r7)
            r0.t(r7)
        L2d0:
            r6 = r7
            java.lang.String r6 = (java.lang.String) r6
            r0.J()
            r7 = 1579814054(0x5e2a0ca6, float:3.0633378E18)
            r0.P(r7)
            boolean r7 = r0.C(r1)
            java.lang.Object r8 = r0.A()
            if (r7 != 0) goto L2e8
            if (r8 != r5) goto L2f1
        L2e8:
            Ck.d0 r8 = new Ck.d0
            r7 = 4
            r8.<init>(r1, r7)
            r0.t(r8)
        L2f1:
            oi.a r8 = (p308oi.a) r8
            r0.J()
            java.lang.String r7 = "isOwed"
            kotlin.jvm.internal.l.g(r8, r7)
            r7 = -770408001(0xffffffffd21481bf, float:-1.5945798E11)
            r0.P(r7)
            r7 = -2017830225(0xffffffff87ba5aaf, float:-2.8039469E-34)
            r0.P(r7)
            java.lang.Object r7 = r0.A()
            if (r7 != r5) goto L31f
            k7.g r7 = new k7.g
            java.lang.Object r5 = r8.invoke()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            r7.<init>(r5)
            r0.t(r7)
        L31f:
            r8 = r7
            k7.g r8 = (p220k7.g) r8
            r0.J()
            r0.J()
            z0.E1 r5 = Rb.n.l
            z0.P0 r5 = r5.b(r3)
            z0.E1 r7 = Rb.n.f17013h
            r7.e r9 = r1.f39676e
            z0.P0 r7 = r7.b(r9)
            z0.E1 r9 = Rb.n.f17018n
            Sa.p r10 = r12.f76117b
            z0.P0 r9 = r9.b(r10)
            z0.P0[] r5 = new p506z0.P0[]{r5, r7, r9}
            com.apple.android.music.collection2.fragment.AlbumPageFragment$j r0 = new com.apple.android.music.collection2.fragment.AlbumPageFragment$j
            r54 = r5
            r5 = r26
            r7 = r27
            r10 = r28
            r9 = r29
            r14 = r30
            r15 = r31
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r1 = -1422796509(0xffffffffab31d923, float:-6.318437E-13)
            r2 = r56
            r3 = 1
            H0.h r0 = H0.i.c(r1, r3, r0, r2)
            r1 = 56
            r3 = r54
            p506z0.F.b(r3, r0, r2, r1)
            r2.J()
            return
    }

    @Override // Yb.i
    public final Zb.g getLockupFactory() {
            r0 = this;
            r7.e r0 = r0.f39676e
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageId() {
            r2 = this;
            android.os.Bundle r0 = r2.getArguments()
            if (r0 == 0) goto L12
            java.lang.String r1 = "launchMode"
            int r0 = r0.getInt(r1)
            r1 = 1
            if (r0 != r1) goto L12
            java.lang.String r2 = "LibraryAlbum"
            return r2
        L12:
            android.os.Bundle r2 = r2.getArguments()
            if (r2 == 0) goto L1f
            java.lang.String r0 = "adamId"
            java.lang.String r2 = r2.getString(r0)
            return r2
        L1f:
            r2 = 0
            return r2
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageType() {
            r0 = this;
            java.lang.String r0 = "Album"
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean isAddMusicMode() {
            r1 = this;
            boolean r0 = super.isAddMusicMode()
            if (r0 == 0) goto L14
            android.os.Bundle r1 = r1.getArguments()
            if (r1 == 0) goto L14
            boolean r1 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r1)
            r0 = 1
            if (r1 != r0) goto L14
            return r0
        L14:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final boolean isMetricImpressionEnabled() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r2) {
            r1 = this;
            super.onCreate(r2)
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r2 = r1.y1()
            android.os.Bundle r0 = r1.getArguments()
            r2.withArguments(r0)
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r2 = r1.y1()
            boolean r0 = r1.isAddMusicMode()
            r2.setAddMusicMode(r0)
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r1 = r1.y1()
            r1.startLibraryStateMachine()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroy() {
            r1 = this;
            Jh.b r0 = r1.f39677f
            if (r0 == 0) goto L7
            Eh.b.a(r0)
        L7:
            super.onDestroy()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
            r2 = this;
            E7.a<com.apple.android.music.mediaapi.models.Album> r0 = r2.f39675d
            r0.getClass()
            p182ia.a.f(r0)
            lh.b r0 = p248lh.b.b()
            com.apple.android.music.collection2.fragment.AlbumPageFragment$l r1 = r2.f39680j
            boolean r0 = r0.e(r1)
            if (r0 == 0) goto L1b
            lh.b r0 = p248lh.b.b()
            r0.l(r1)
        L1b:
            android.app.AlertDialog r0 = r2.f39678g
            if (r0 == 0) goto L22
            r0.dismiss()
        L22:
            r0 = 0
            r2.f39678g = r0
            super.onDestroyView()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onNetworkConnectionStateChangeEvent() {
            r0 = this;
            super.onNetworkConnectionStateChangeEvent()
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r0 = r0.y1()
            r0.onNetworkConnectionChanged()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
            r0 = this;
            super.onResume()
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r0 = r0.y1()
            r0.onNetworkConnectionChanged()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onSubscriptionStatusUpdateEvent(I7.b r2) {
            r1 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onSubscriptionStatusUpdateEvent(r2)
            boolean r0 = r2.b()
            if (r0 == 0) goto L28
            boolean r2 = r2.c()
            if (r2 == 0) goto L28
            boolean r2 = r1.isAdded()
            if (r2 == 0) goto L28
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r2 = r1.y1()
            r2.clearUpsellBanner()
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r1 = r1.y1()
            r1.reloadData()
        L28:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r3, android.os.Bundle r4) {
            r2 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r3, r0)
            super.onViewCreated(r3, r4)
            E7.a<com.apple.android.music.mediaapi.models.Album> r3 = r2.f39675d
            r3.getClass()
            p182ia.a.a(r3)
            lh.b r3 = p248lh.b.b()
            com.apple.android.music.collection2.fragment.AlbumPageFragment$l r4 = r2.f39680j
            boolean r3 = r3.e(r4)
            if (r3 != 0) goto L25
            lh.b r3 = p248lh.b.b()
            r0 = 1
            r1 = 0
            r3.j(r1, r4, r0)
        L25:
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r3 = r2.y1()
            androidx.lifecycle.MutableLiveData r3 = r3.getErrorLiveData()
            androidx.lifecycle.C r4 = r2.getViewLifecycleOwner()
            M0.s r0 = new M0.s
            r1 = 6
            r0.<init>(r2, r1)
            com.apple.android.music.collection2.fragment.AlbumPageFragment$sam$androidx_lifecycle_Observer$0 r1 = new com.apple.android.music.collection2.fragment.AlbumPageFragment$sam$androidx_lifecycle_Observer$0
            r1.<init>(r0)
            r3.observe(r4, r1)
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r3 = r2.y1()
            androidx.lifecycle.H r3 = r3.getResult()
            androidx.lifecycle.C r4 = r2.getViewLifecycleOwner()
            Y9.i r0 = new Y9.i
            r1 = 4
            r0.<init>(r2, r1)
            com.apple.android.music.collection2.fragment.AlbumPageFragment$sam$androidx_lifecycle_Observer$0 r2 = new com.apple.android.music.collection2.fragment.AlbumPageFragment$sam$androidx_lifecycle_Observer$0
            r2.<init>(r0)
            r3.observe(r4, r2)
            return
    }

    public final void t1(N8.d r10, com.apple.android.music.mediaapi.models.Album r11, p506z0.InterfaceC6988n r12, int r13) {
            r9 = this;
            r1 = 1060382547(0x3f342753, float:0.70372504)
            z0.q r6 = r12.i(r1)
            boolean r1 = r6.C(r10)
            if (r1 == 0) goto Lf
            r1 = 4
            goto L10
        Lf:
            r1 = 2
        L10:
            r1 = r1 | r13
            boolean r2 = r6.C(r11)
            if (r2 == 0) goto L1a
            r2 = 32
            goto L1c
        L1a:
            r2 = 16
        L1c:
            r1 = r1 | r2
            r2 = r1 & 19
            r3 = 18
            if (r2 != r3) goto L2e
            boolean r2 = r6.j()
            if (r2 != 0) goto L2a
            goto L2e
        L2a:
            r6.I()
            goto L93
        L2e:
            if (r11 == 0) goto La1
            r2 = r1
            java.lang.String r1 = r11.getId()
            if (r1 != 0) goto L38
            goto La1
        L38:
            r3 = -257159071(0xfffffffff0ac1061, float:-4.2600978E29)
            r6.P(r3)
            boolean r3 = r6.C(r11)
            java.lang.Object r4 = r6.A()
            z0.n$a$a r5 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != 0) goto L4c
            if (r4 != r5) goto L55
        L4c:
            Ba.M r4 = new Ba.M
            r3 = 4
            r4.<init>(r11, r3)
            r6.t(r4)
        L55:
            r3 = r4
            oi.a r3 = (p308oi.a) r3
            r4 = 0
            r6.Y(r4)
            r7 = -257156508(0xfffffffff0ac1a64, float:-4.261066E29)
            r6.P(r7)
            boolean r7 = r6.O(r1)
            boolean r8 = r6.C(r11)
            r7 = r7 | r8
            boolean r8 = r6.C(r10)
            r7 = r7 | r8
            java.lang.Object r8 = r6.A()
            if (r7 != 0) goto L78
            if (r8 != r5) goto L81
        L78:
            Sb.r4 r8 = new Sb.r4
            r5 = 1
            r8.<init>(r1, r11, r10, r5)
            r6.t(r8)
        L81:
            oi.a r8 = (p308oi.a) r8
            r6.Y(r4)
            r2 = r2 & 14
            r7 = r2 | 384(0x180, float:5.38E-43)
            r2 = 0
            r5 = 0
            r4 = r8
            r8 = 32
            r0 = r10
            G.b.b(r0, r1, r2, r3, r4, r5, r6, r7, r8)
        L93:
            z0.S0 r1 = r6.a0()
            if (r1 == 0) goto Lb3
            com.apple.android.music.collection2.fragment.f r2 = new com.apple.android.music.collection2.fragment.f
            r2.<init>(r9, r10, r11, r13)
            r1.f85921d = r2
            return
        La1:
            z0.S0 r6 = r6.a0()
            if (r6 == 0) goto Lb3
            com.apple.android.music.collection2.fragment.e r0 = new com.apple.android.music.collection2.fragment.e
            r5 = 0
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r13
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f85921d = r0
        Lb3:
            return
    }

    public final void u1(p397t7.e r6, p506z0.InterfaceC6988n r7, int r8) {
            r5 = this;
            r0 = -276669955(0xffffffffef8259fd, float:-8.068368E28)
            z0.q r7 = r7.i(r0)
            r0 = r8 & 6
            r1 = 4
            if (r0 != 0) goto L17
            boolean r0 = r7.O(r6)
            if (r0 == 0) goto L14
            r0 = r1
            goto L15
        L14:
            r0 = 2
        L15:
            r0 = r0 | r8
            goto L18
        L17:
            r0 = r8
        L18:
            r2 = r8 & 48
            if (r2 != 0) goto L28
            boolean r2 = r7.C(r5)
            if (r2 == 0) goto L25
            r2 = 32
            goto L27
        L25:
            r2 = 16
        L27:
            r0 = r0 | r2
        L28:
            r2 = r0 & 19
            r3 = 18
            if (r2 != r3) goto L39
            boolean r2 = r7.j()
            if (r2 != 0) goto L35
            goto L39
        L35:
            r7.I()
            goto L72
        L39:
            z0.M r2 = r6.f76118c
            java.lang.Object r2 = r2.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            r2.booleanValue()
            r3 = 1889830451(0x70a48633, float:4.0734223E29)
            r7.P(r3)
            boolean r3 = r7.C(r5)
            r0 = r0 & 14
            r4 = 0
            if (r0 != r1) goto L55
            r0 = 1
            goto L56
        L55:
            r0 = r4
        L56:
            r0 = r0 | r3
            java.lang.Object r1 = r7.A()
            if (r0 != 0) goto L61
            z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r0) goto L6a
        L61:
            com.apple.android.music.collection2.fragment.AlbumPageFragment$a r1 = new com.apple.android.music.collection2.fragment.AlbumPageFragment$a
            r0 = 0
            r1.<init>(r5, r6, r0)
            r7.t(r1)
        L6a:
            oi.p r1 = (p308oi.p) r1
            r7.Y(r4)
            p506z0.V.g(r2, r1, r7)
        L72:
            z0.S0 r7 = r7.a0()
            if (r7 == 0) goto L80
            com.apple.android.music.collection2.fragment.g r0 = new com.apple.android.music.collection2.fragment.g
            r1 = 0
            r0.<init>(r8, r1, r5, r6)
            r7.f85921d = r0
        L80:
            return
    }

    public final void v1(U.L r30, S.T0 r31, H0.h r32, H0.h r33, p308oi.p r34, p308oi.l r35, p506z0.InterfaceC6988n r36, int r37) {
            r29 = this;
            r1 = r29
            r8 = r37
            r0 = 1484765224(0x587fb828, float:1.12466564E15)
            r2 = r36
            z0.q r0 = r2.i(r0)
            r2 = r8 & 6
            r11 = r30
            if (r2 != 0) goto L1e
            boolean r2 = r0.O(r11)
            if (r2 == 0) goto L1b
            r2 = 4
            goto L1c
        L1b:
            r2 = 2
        L1c:
            r2 = r2 | r8
            goto L1f
        L1e:
            r2 = r8
        L1f:
            r3 = r8 & 48
            r10 = r31
            if (r3 != 0) goto L31
            boolean r3 = r0.O(r10)
            if (r3 == 0) goto L2e
            r3 = 32
            goto L30
        L2e:
            r3 = 16
        L30:
            r2 = r2 | r3
        L31:
            r3 = r8 & 384(0x180, float:5.38E-43)
            r4 = r32
            if (r3 != 0) goto L43
            boolean r3 = r0.C(r4)
            if (r3 == 0) goto L40
            r3 = 256(0x100, float:3.59E-43)
            goto L42
        L40:
            r3 = 128(0x80, float:1.8E-43)
        L42:
            r2 = r2 | r3
        L43:
            r3 = r8 & 3072(0xc00, float:4.305E-42)
            r5 = r33
            if (r3 != 0) goto L55
            boolean r3 = r0.C(r5)
            if (r3 == 0) goto L52
            r3 = 2048(0x800, float:2.87E-42)
            goto L54
        L52:
            r3 = 1024(0x400, float:1.435E-42)
        L54:
            r2 = r2 | r3
        L55:
            r3 = r8 & 24576(0x6000, float:3.4438E-41)
            r6 = r34
            if (r3 != 0) goto L67
            boolean r3 = r0.C(r6)
            if (r3 == 0) goto L64
            r3 = 16384(0x4000, float:2.2959E-41)
            goto L66
        L64:
            r3 = 8192(0x2000, float:1.148E-41)
        L66:
            r2 = r2 | r3
        L67:
            r3 = 196608(0x30000, float:2.75506E-40)
            r3 = r3 & r8
            r7 = r35
            if (r3 != 0) goto L7a
            boolean r3 = r0.C(r7)
            if (r3 == 0) goto L77
            r3 = 131072(0x20000, float:1.83671E-40)
            goto L79
        L77:
            r3 = 65536(0x10000, float:9.1835E-41)
        L79:
            r2 = r2 | r3
        L7a:
            r3 = 1572864(0x180000, float:2.204052E-39)
            r3 = r3 & r8
            if (r3 != 0) goto L8b
            boolean r3 = r0.C(r1)
            if (r3 == 0) goto L88
            r3 = 1048576(0x100000, float:1.469368E-39)
            goto L8a
        L88:
            r3 = 524288(0x80000, float:7.34684E-40)
        L8a:
            r2 = r2 | r3
        L8b:
            r3 = 599187(0x92493, float:8.3964E-40)
            r3 = r3 & r2
            r9 = 599186(0x92492, float:8.39638E-40)
            if (r3 != r9) goto La2
            boolean r3 = r0.j()
            if (r3 != 0) goto L9b
            goto La2
        L9b:
            r0.I()
            r26 = r0
            goto L280
        La2:
            Rb.d r3 = Rb.C1874c.b(r0)
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r9 = r1.y1()
            Qj.x0 r9 = r9.getTrackStates()
            z0.t0 r13 = p333q3.b.c(r9, r0)
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r9 = r1.y1()
            Qj.x0 r9 = r9.getNowPlaying()
            z0.t0 r9 = p333q3.b.c(r9, r0)
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r12 = r1.y1()
            Qj.x0 r12 = r12.getQueueCapabilityState()
            z0.t0 r12 = p333q3.b.c(r12, r0)
            ai.t r14 = p202ja.L0.f60520o
            java.lang.Object r14 = r14.getValue()
            Qj.x0 r14 = (Qj.x0) r14
            z0.t0 r14 = p333q3.b.c(r14, r0)
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r15 = r1.y1()
            Qj.x0 r15 = r15.isAddMusicMode()
            z0.t0 r15 = p333q3.b.c(r15, r0)
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r16 = r1.y1()
            androidx.lifecycle.H r4 = r16.getSelectedTrackIds()
            bi.z r5 = p042bi.z.f36260a
            r6 = 48
            z0.t0 r4 = com.apple.android.music.library3.librarypin.j.f(r4, r5, r0, r6)
            r5 = r14
            D7.q r14 = new D7.q
            r14.<init>(r9, r12)
            D7.r r9 = new D7.r
            r9.<init>(r15, r4)
            r4 = 1074504158(0x400ba1de, float:2.1817546)
            r0.P(r4)
            java.lang.Object r4 = r0.A()
            z0.n$a$a r12 = p506z0.InterfaceC6988n.a.f86081a
            if (r4 != r12) goto L114
            Gj.l r4 = new Gj.l
            r15 = 3
            r4.<init>(r1, r15)
            r0.t(r4)
        L114:
            r18 = r4
            oi.l r18 = (p308oi.l) r18
            r4 = 0
            r15 = 1074511825(0x400bbfd1, float:2.1835825)
            java.lang.Object r15 = J3.C.d(r15, r0, r4)
            if (r15 != r12) goto L12a
            Ba.Z r15 = new Ba.Z
            r15.<init>(r1)
            r0.t(r15)
        L12a:
            r19 = r15
            oi.p r19 = (p308oi.p) r19
            r15 = 1074516975(0x400bd3ef, float:2.1848104)
            java.lang.Object r15 = J3.C.d(r15, r0, r4)
            if (r15 != r12) goto L13f
            com.apple.android.music.collection2.fragment.i r15 = new com.apple.android.music.collection2.fragment.i
            r15.<init>(r1)
            r0.t(r15)
        L13f:
            r20 = r15
            oi.p r20 = (p308oi.p) r20
            r0.Y(r4)
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r15 = r1.y1()
            Qj.x0 r15 = r15.isPageSettled()
            z0.t0 r15 = p333q3.b.c(r15, r0)
            java.lang.Object[] r6 = new java.lang.Object[r4]
            r4 = 1074524175(0x400bf00f, float:2.186527)
            r0.P(r4)
            java.lang.Object r4 = r0.A()
            if (r4 != r12) goto L16c
            Y9.e r4 = new Y9.e
            r17 = r5
            r5 = 1
            r4.<init>(r5)
            r0.t(r4)
            goto L16e
        L16c:
            r17 = r5
        L16e:
            oi.a r4 = (p308oi.a) r4
            r5 = 0
            r0.Y(r5)
            r5 = 48
            java.lang.Object r4 = L0.d.d(r6, r4, r0, r5)
            z0.t0 r4 = (p506z0.InterfaceC7000t0) r4
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r5 = r1.y1()
            java.lang.String r5 = r5.getHighlightedTrackId()
            if (r5 == 0) goto L195
            java.lang.Object r21 = r4.getValue()
            java.lang.Boolean r21 = (java.lang.Boolean) r21
            boolean r21 = r21.booleanValue()
            if (r21 != 0) goto L195
            r23 = r5
            goto L197
        L195:
            r23 = 0
        L197:
            r5 = 1074528392(0x400c0088, float:2.1875324)
            r0.P(r5)
            r5 = 54
            r6 = 1
            if (r23 != 0) goto L1a6
            r7 = 0
            r22 = 0
            goto L209
        L1a6:
            Sb.v r21 = Sb.C2298v.f20504a
            r21.getClass()
            r7 = 0
            S.T0 r8 = Sb.C2298v.g(r6, r0, r5, r7)
            java.lang.Object r7 = r15.getValue()
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r25 = r7.booleanValue()
            r7 = -1874767569(0xffffffff9041512f, float:-3.812508E-29)
            r0.P(r7)
            boolean r7 = r0.O(r4)
            java.lang.Object r15 = r0.A()
            if (r7 != 0) goto L1cc
            if (r15 != r12) goto L1d5
        L1cc:
            Sa.o r15 = new Sa.o
            r7 = 5
            r15.<init>(r4, r7)
            r0.t(r15)
        L1d5:
            r26 = r15
            oi.a r26 = (p308oi.a) r26
            r7 = 0
            r0.Y(r7)
            r7 = -1874765809(0xffffffff9041580f, float:-3.8130377E-29)
            r0.P(r7)
            boolean r7 = r0.O(r4)
            java.lang.Object r15 = r0.A()
            if (r7 != 0) goto L1ef
            if (r15 != r12) goto L1f8
        L1ef:
            Sa.p r15 = new Sa.p
            r7 = 2
            r15.<init>(r4, r7)
            r0.t(r15)
        L1f8:
            r27 = r15
            oi.a r27 = (p308oi.a) r27
            r7 = 0
            r0.Y(r7)
            t7.i r22 = new t7.i
            float r4 = r8.f18671c
            r24 = r4
            r22.<init>(r23, r24, r25, r26, r27)
        L209:
            r0.Y(r7)
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r4 = r1.y1()
            Qj.x0 r4 = r4.getShowCompleteAlbumRowVisible()
            z0.t0 r4 = p333q3.b.c(r4, r0)
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r7 = r1.y1()
            Qj.g r12 = r7.getTrackListFlow()
            java.lang.Object r7 = r17.getValue()
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            r8 = 1074569404(0x400ca0bc, float:2.1973104)
            r0.P(r8)
            java.lang.Object r4 = r4.getValue()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L24c
            com.apple.android.music.collection2.fragment.n r4 = new com.apple.android.music.collection2.fragment.n
            r4.<init>(r3, r1)
            r3 = 1579959190(0x5e2c4396, float:3.1032325E18)
            H0.h r6 = H0.i.c(r3, r6, r4, r0)
            r25 = r6
        L24a:
            r3 = 0
            goto L24f
        L24c:
            r25 = 0
            goto L24a
        L24f:
            r0.Y(r3)
            r3 = r2 & 112(0x70, float:1.57E-43)
            r4 = 805306368(0x30000000, float:4.656613E-10)
            r3 = r3 | r4
            int r4 = r2 << 6
            r4 = r4 & 896(0x380, float:1.256E-42)
            r27 = r3 | r4
            r3 = r2 & 896(0x380, float:1.256E-42)
            r3 = r3 | r5
            r4 = r2 & 7168(0x1c00, float:1.0045E-41)
            r3 = r3 | r4
            r4 = 57344(0xe000, float:8.0356E-41)
            r4 = r4 & r2
            r3 = r3 | r4
            r4 = 458752(0x70000, float:6.42848E-40)
            r2 = r2 & r4
            r28 = r3 | r2
            r15 = r9
            r9 = 0
            r21 = r32
            r23 = r34
            r24 = r35
            r26 = r0
            r16 = r7
            r17 = r22
            r22 = r33
            p493y7.C6918o.b(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
        L280:
            z0.S0 r9 = r26.a0()
            if (r9 == 0) goto L29b
            com.apple.android.music.collection2.fragment.j r0 = new com.apple.android.music.collection2.fragment.j
            r2 = r30
            r3 = r31
            r4 = r32
            r5 = r33
            r6 = r34
            r7 = r35
            r8 = r37
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.f85921d = r0
        L29b:
            return
    }

    public final void w1(B7.e r69, A7.a.C0004a r70, java.util.List<C7.a> r71, p397t7.e r72, U.L r73, float r74, p268mh.C5525w r75, p506z0.InterfaceC6988n r76, int r77) {
            r68 = this;
            r0 = r68
            r1 = r69
            r2 = r70
            r3 = r71
            r6 = r72
            r4 = r77
            r8 = 48
            r11 = -454489196(0xffffffffe4e90b94, float:-3.4391405E22)
            r12 = r76
            z0.q r11 = r12.i(r11)
            r12 = r4 & 6
            if (r12 != 0) goto L26
            boolean r12 = r11.O(r1)
            if (r12 == 0) goto L23
            r12 = 4
            goto L24
        L23:
            r12 = 2
        L24:
            r12 = r12 | r4
            goto L27
        L26:
            r12 = r4
        L27:
            r14 = r4 & 48
            if (r14 != 0) goto L37
            boolean r14 = r11.C(r2)
            if (r14 == 0) goto L34
            r14 = 32
            goto L36
        L34:
            r14 = 16
        L36:
            r12 = r12 | r14
        L37:
            r14 = r4 & 384(0x180, float:5.38E-43)
            if (r14 != 0) goto L47
            boolean r14 = r11.C(r3)
            if (r14 == 0) goto L44
            r14 = 256(0x100, float:3.59E-43)
            goto L46
        L44:
            r14 = 128(0x80, float:1.8E-43)
        L46:
            r12 = r12 | r14
        L47:
            r14 = r4 & 3072(0xc00, float:4.305E-42)
            if (r14 != 0) goto L57
            boolean r14 = r11.O(r6)
            if (r14 == 0) goto L54
            r14 = 2048(0x800, float:2.87E-42)
            goto L56
        L54:
            r14 = 1024(0x400, float:1.435E-42)
        L56:
            r12 = r12 | r14
        L57:
            r14 = r4 & 24576(0x6000, float:3.4438E-41)
            if (r14 != 0) goto L6b
            r14 = r73
            boolean r17 = r11.O(r14)
            if (r17 == 0) goto L66
            r17 = 16384(0x4000, float:2.2959E-41)
            goto L68
        L66:
            r17 = 8192(0x2000, float:1.148E-41)
        L68:
            r12 = r12 | r17
            goto L6d
        L6b:
            r14 = r73
        L6d:
            r17 = 196608(0x30000, float:2.75506E-40)
            r17 = r4 & r17
            r10 = r74
            if (r17 != 0) goto L82
            boolean r17 = r11.d(r10)
            if (r17 == 0) goto L7e
            r17 = 131072(0x20000, float:1.83671E-40)
            goto L80
        L7e:
            r17 = 65536(0x10000, float:9.1835E-41)
        L80:
            r12 = r12 | r17
        L82:
            r17 = 1572864(0x180000, float:2.204052E-39)
            r17 = r4 & r17
            r7 = r75
            if (r17 != 0) goto L97
            boolean r18 = r11.O(r7)
            if (r18 == 0) goto L93
            r18 = 1048576(0x100000, float:1.469368E-39)
            goto L95
        L93:
            r18 = 524288(0x80000, float:7.34684E-40)
        L95:
            r12 = r12 | r18
        L97:
            r18 = 12582912(0xc00000, float:1.7632415E-38)
            r18 = r4 & r18
            if (r18 != 0) goto Laa
            boolean r18 = r11.C(r0)
            if (r18 == 0) goto La6
            r18 = 8388608(0x800000, float:1.1754944E-38)
            goto La8
        La6:
            r18 = 4194304(0x400000, float:5.877472E-39)
        La8:
            r12 = r12 | r18
        Laa:
            r19 = r12
            r12 = 4793491(0x492493, float:6.717112E-39)
            r12 = r19 & r12
            r5 = 4793490(0x492492, float:6.71711E-39)
            if (r12 != r5) goto Lc5
            boolean r5 = r11.j()
            if (r5 != 0) goto Lbd
            goto Lc5
        Lbd:
            r11.I()
            r9 = r2
            r10 = r3
            r13 = r11
            goto L67d
        Lc5:
            z0.E1 r5 = Rb.n.f17014i
            java.lang.Object r5 = r11.y(r5)
            N8.q r5 = (N8.q) r5
            z0.E1 r12 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r12 = r11.y(r12)
            android.content.Context r12 = (android.content.Context) r12
            Rb.d r8 = Rb.C1874c.b(r11)
            z0.C0 r13 = r1.f941b
            java.lang.Object r13 = r13.getValue()
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r21 = r13.booleanValue()
            boolean r22 = Rb.I.a(r11)
            if (r22 == 0) goto L1dd
            r13 = 1696990751(0x6526061f, float:4.900161E22)
            r11.P(r13)
            r13 = 338904080(0x14334410, float:9.0506135E-27)
            r11.P(r13)
            v7.G r28 = p435v7.G.Wide
            O0.e$a r30 = O0.c.a.f14350m
            S.e$k r31 = S.C2057e.f18731a
            z0.E1 r13 = Rb.n.f17008c
            java.lang.Object r13 = r11.y(r13)
            bc.l r13 = (p036bc.l) r13
            float r13 = r13.f35817b
            r9 = 46
            float r9 = (float) r9
            r15 = 168(0xa8, float:2.35E-43)
            float r15 = (float) r15
            z0.E1 r2 = Rb.n.f17010e
            java.lang.Object r29 = r11.y(r2)
            r3 = r29
            bc.g r3 = (p036bc.g) r3
            g8.a r3 = r3.f35719x
            z1.X r42 = r3.d(r11)
            r57 = 0
            r58 = 16744447(0xff7fff, float:2.3463968E-38)
            r43 = 0
            r45 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r51 = 0
            r52 = 5
            r53 = 0
            r55 = 0
            r56 = 0
            z1.X r29 = p507z1.X.a(r42, r43, r45, r47, r48, r49, r51, r52, r53, r55, r56, r57, r58)
            v7.H r32 = new v7.H
            r3 = 16
            float r3 = (float) r3
            r33 = r3
            r3 = 0
            float r4 = (float) r3
            r34 = r4
            r3 = 4
            float r4 = (float) r3
            r3 = 27
            float r3 = (float) r3
            r35 = r34
            r37 = r34
            r38 = r3
            r36 = r4
            r32.<init>(r33, r34, r35, r36, r37, r38)
            r3 = r34
            v7.s r4 = new v7.s
            r7 = 32
            float r7 = (float) r7
            r33 = r9
            r9 = 300(0x12c, float:4.2E-43)
            float r9 = (float) r9
            r25 = r13
            r10 = 14
            float r13 = (float) r10
            r4.<init>(r7, r9, r13)
            v7.t r7 = new v7.t
            r9 = 12
            float r10 = (float) r9
            r7.<init>(r13, r10)
            v7.u r9 = new v7.u
            r10 = 1
            float r13 = (float) r10
            r9.<init>(r13, r3)
            v7.J r3 = new v7.J
            java.lang.Object r10 = r11.y(r2)
            bc.g r10 = (p036bc.g) r10
            g8.a r10 = r10.f35703f
            z1.X r42 = r10.d(r11)
            r57 = 0
            r58 = 16744447(0xff7fff, float:2.3463968E-38)
            r43 = 0
            r45 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r51 = 0
            r52 = 5
            r53 = 0
            r55 = 0
            r56 = 0
            z1.X r10 = p507z1.X.a(r42, r43, r45, r47, r48, r49, r51, r52, r53, r55, r56, r57, r58)
            r3.<init>(r10)
            v7.I r10 = new v7.I
            java.lang.Object r13 = r11.y(r2)
            bc.g r13 = (p036bc.g) r13
            g8.a r13 = r13.f35700c
            java.lang.Object r2 = r11.y(r2)
            bc.g r2 = (p036bc.g) r2
            g8.a r2 = r2.f35702e
            r36 = r3
            r3 = 5
            r10.<init>(r13, r2, r3)
            v7.F r27 = new v7.F
            r38 = r4
            r39 = r7
            r40 = r9
            r37 = r10
            r34 = r15
            r35 = r32
            r32 = r25
            r27.<init>(r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40)
            r3 = 0
            r11.Y(r3)
            r11.Y(r3)
            r4 = r27
            r2 = 3
            goto L2af
        L1dd:
            r2 = 1697055324(0x6527025c, float:4.929242E22)
            r11.P(r2)
            r2 = -808310756(0xffffffffcfd2281c, float:-7.051688E9)
            r11.P(r2)
            v7.G r43 = p435v7.G.Compact
            O0.e$a r45 = O0.c.a.f14351n
            S.e$c r46 = S.C2057e.f18735e
            z0.E1 r2 = Rb.n.f17008c
            java.lang.Object r2 = r11.y(r2)
            bc.l r2 = (p036bc.l) r2
            float r2 = r2.f35817b
            r3 = 0
            float r4 = (float) r3
            z0.E1 r3 = Rb.n.f17010e
            java.lang.Object r7 = r11.y(r3)
            bc.g r7 = (p036bc.g) r7
            g8.a r7 = r7.f35690C
            z1.X r44 = r7.d(r11)
            v7.H r28 = new v7.H
            r10 = 14
            float r7 = (float) r10
            r9 = 22
            float r9 = (float) r9
            r10 = 3
            float r13 = (float) r10
            r10 = 5
            float r15 = (float) r10
            r10 = 15
            float r10 = (float) r10
            r47 = r2
            r2 = 32
            float r2 = (float) r2
            r34 = r2
            r29 = r7
            r30 = r9
            r33 = r10
            r31 = r13
            r32 = r15
            r28.<init>(r29, r30, r31, r32, r33, r34)
            r2 = r29
            v7.s r7 = new v7.s
            r9 = 68
            float r9 = (float) r9
            r10 = 300(0x12c, float:4.2E-43)
            float r10 = (float) r10
            r7.<init>(r9, r10, r2)
            v7.t r9 = new v7.t
            r10 = 12
            float r13 = (float) r10
            r9.<init>(r2, r13)
            v7.u r2 = new v7.u
            r13 = 1
            float r15 = (float) r13
            r13 = 16
            float r13 = (float) r13
            r2.<init>(r15, r13)
            v7.J r13 = new v7.J
            java.lang.Object r15 = r11.y(r3)
            bc.g r15 = (p036bc.g) r15
            g8.a r15 = r15.f35703f
            z1.X r48 = r15.d(r11)
            r63 = 0
            r64 = 16744447(0xff7fff, float:2.3463968E-38)
            r49 = 0
            r51 = 0
            r53 = 0
            r54 = 0
            r55 = 0
            r57 = 0
            r58 = 3
            r59 = 0
            r61 = 0
            r62 = 0
            z1.X r15 = p507z1.X.a(r48, r49, r51, r53, r54, r55, r57, r58, r59, r61, r62, r63, r64)
            r13.<init>(r15)
            v7.I r15 = new v7.I
            java.lang.Object r20 = r11.y(r3)
            r10 = r20
            bc.g r10 = (p036bc.g) r10
            g8.a r10 = r10.f35705h
            java.lang.Object r3 = r11.y(r3)
            bc.g r3 = (p036bc.g) r3
            g8.a r3 = r3.l
            r55 = r2
            r2 = 3
            r15.<init>(r10, r3, r2)
            v7.F r42 = new v7.F
            r49 = r4
            r48 = r4
            r53 = r7
            r54 = r9
            r51 = r13
            r52 = r15
            r50 = r28
            r42.<init>(r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55)
            r3 = 0
            r11.Y(r3)
            r11.Y(r3)
            r4 = r42
        L2af:
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r3 = r0.y1()
            Qj.x0 r3 = r3.getUpsellBannerTitle()
            z0.t0 r3 = p333q3.b.c(r3, r11)
            java.lang.Object r7 = r3.getValue()
            java.lang.String r7 = (java.lang.String) r7
            if (r7 == 0) goto L2ce
            int r7 = r7.length()
            if (r7 != 0) goto L2ca
            goto L2ce
        L2ca:
            if (r21 != 0) goto L2ce
            r7 = 1
            goto L2cf
        L2ce:
            r7 = 0
        L2cf:
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r9 = r0.y1()
            Qj.x0 r9 = r9.getActionButtonState()
            z0.t0 r9 = p333q3.b.c(r9, r11)
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r10 = r0.y1()
            Qj.x0 r10 = r10.getContainerState()
            z0.t0 r10 = p333q3.b.c(r10, r11)
            z0.t0 r13 = C4.f.j(r5, r11)
            r15 = 2132972757(0x7f2294d5, float:2.1610772E38)
            r11.P(r15)
            java.lang.Object r15 = r11.A()
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r15 != r2) goto L305
            com.apple.android.music.collection2.fragment.b r15 = new com.apple.android.music.collection2.fragment.b
            r76 = r3
            r3 = 0
            r15.<init>(r0, r3, r13)
            r11.t(r15)
            goto L308
        L305:
            r76 = r3
            r3 = 0
        L308:
            r30 = r15
            oi.a r30 = (p308oi.a) r30
            r15 = 2132975608(0x7f229ff8, float:2.1616554E38)
            java.lang.Object r15 = J3.C.d(r15, r11, r3)
            if (r15 != r2) goto L31f
            Ba.u r15 = new Ba.u
            r3 = 2
            r15.<init>(r0, r3, r13)
            r11.t(r15)
            goto L320
        L31f:
            r3 = 2
        L320:
            r31 = r15
            oi.a r31 = (p308oi.a) r31
            r13 = 2132978278(0x7f22aa66, float:2.162197E38)
            r15 = 0
            java.lang.Object r13 = J3.C.d(r13, r11, r15)
            if (r13 != r2) goto L336
            K.l1 r13 = new K.l1
            r13.<init>(r0, r3)
            r11.t(r13)
        L336:
            r32 = r13
            oi.a r32 = (p308oi.a) r32
            r11.Y(r15)
            z0.C0 r13 = r1.f940a
            java.lang.Object r13 = r13.getValue()
            B7.d r13 = (B7.d) r13
            r15 = 2132982592(0x7f22bb40, float:2.163072E38)
            r11.P(r15)
            java.lang.Object r15 = r11.A()
            if (r15 != r2) goto L35e
            Aa.e r15 = new Aa.e
            r3 = 4
            r15.<init>(r1, r3)
            z0.M r15 = C4.f.f(r15)
            r11.t(r15)
        L35e:
            z0.D1 r15 = (p506z0.D1) r15
            r3 = 0
            r11.Y(r3)
            java.lang.Object r3 = r10.getValue()
            B7.i r3 = (B7.i) r3
            boolean r3 = r3.f963e
            java.lang.Object r20 = r15.getValue()
            java.lang.Boolean r20 = (java.lang.Boolean) r20
            r33 = r7
            boolean r7 = r20.booleanValue()
            r20 = r9
            r9 = 2132985450(0x7f22c66a, float:2.1636516E38)
            r11.P(r9)
            boolean r9 = r11.O(r13)
            boolean r3 = r11.c(r3)
            r3 = r3 | r9
            boolean r7 = r11.c(r7)
            r3 = r3 | r7
            java.lang.Object r7 = r11.A()
            if (r3 != 0) goto L396
            if (r7 != r2) goto L3e2
        L396:
            java.lang.Object r3 = r10.getValue()
            B7.i r3 = (B7.i) r3
            boolean r3 = r3.f963e
            java.lang.Object r7 = r15.getValue()
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r39 = r7.booleanValue()
            B7.f r34 = new B7.f
            java.lang.String r7 = ""
            if (r13 == 0) goto L3b8
            java.lang.String r9 = r13.getTitle()
            if (r9 != 0) goto L3b5
            goto L3b8
        L3b5:
            r35 = r9
            goto L3ba
        L3b8:
            r35 = r7
        L3ba:
            if (r13 == 0) goto L3c6
            java.lang.String r9 = r13.getSubtitle()
            if (r9 != 0) goto L3c3
            goto L3c6
        L3c3:
            r36 = r9
            goto L3c8
        L3c6:
            r36 = r7
        L3c8:
            if (r13 == 0) goto L3d6
            boolean r7 = r13.isExplicit()
            r10 = 1
            if (r7 != r10) goto L3d6
            r37 = r3
            r38 = 1
            goto L3da
        L3d6:
            r37 = r3
            r38 = 0
        L3da:
            r34.<init>(r35, r36, r37, r38, r39)
            r7 = r34
            r11.t(r7)
        L3e2:
            B7.f r7 = (B7.f) r7
            r3 = 2132994365(0x7f22e93d, float:2.1654598E38)
            r15 = 0
            java.lang.Object r3 = J3.C.d(r3, r11, r15)
            if (r3 != r2) goto L407
            B7.c r27 = new B7.c
            Aa.f r3 = new Aa.f
            r10 = 5
            r3.<init>(r0, r10)
            com.apple.android.music.collection2.fragment.c r9 = new com.apple.android.music.collection2.fragment.c
            r9.<init>(r0, r15, r1)
            r28 = r3
            r29 = r9
            r27.<init>(r28, r29, r30, r31, r32)
            r3 = r27
            r11.t(r3)
        L407:
            B7.c r3 = (B7.c) r3
            r11.Y(r15)
            boolean r9 = r13 instanceof B7.d.a
            r27 = 0
            if (r9 == 0) goto L416
            r9 = r13
            B7.d$a r9 = (B7.d.a) r9
            goto L418
        L416:
            r9 = r27
        L418:
            if (r9 == 0) goto L42b
            boolean r10 = r9.f936e
            r15 = 1
            if (r10 != r15) goto L42b
            r9 = 2133028047(0x7f236ccf, float:2.1722913E38)
            r10 = 2132020101(0x7f140b85, float:1.9678556E38)
            r15 = 0
            java.lang.String r9 = I.W.c(r11, r9, r10, r11, r15)
            goto L479
        L42b:
            if (r9 == 0) goto L430
            java.lang.String r10 = r9.f934c
            goto L432
        L430:
            r10 = r27
        L432:
            if (r10 == 0) goto L452
            java.lang.String r10 = r9.f935d
            if (r10 == 0) goto L452
            r10 = 2133032488(0x7f237e28, float:2.173192E38)
            r11.P(r10)
            java.lang.String r10 = r9.f934c
            java.lang.String r9 = r9.f935d
            java.lang.Object[] r9 = new java.lang.Object[]{r10, r9}
            r10 = 2132018001(0x7f140351, float:1.9674296E38)
            java.lang.String r9 = O1.q.r(r10, r9, r11)
            r15 = 0
            r11.Y(r15)
            goto L479
        L452:
            if (r9 == 0) goto L457
            java.lang.String r10 = r9.f934c
            goto L459
        L457:
            r10 = r27
        L459:
            if (r10 == 0) goto L468
            r10 = 2133037357(0x7f23912d, float:2.1741796E38)
            r11.P(r10)
            r15 = 0
            r11.Y(r15)
            java.lang.String r9 = r9.f934c
            goto L479
        L468:
            r15 = 0
            r10 = 1699689487(0x654f340f, float:6.1155636E22)
            r11.P(r10)
            r11.Y(r15)
            if (r9 == 0) goto L477
            java.lang.String r9 = r9.f935d
            goto L479
        L477:
            r9 = r27
        L479:
            if (r13 == 0) goto L480
            java.lang.Integer r10 = r13.getAudioTraits()
            goto L482
        L480:
            r10 = r27
        L482:
            r15 = 2133043516(0x7f23a93c, float:2.1754288E38)
            r11.P(r15)
            boolean r15 = r11.C(r0)
            boolean r17 = r11.C(r12)
            r15 = r15 | r17
            java.lang.Object r1 = r11.A()
            if (r15 != 0) goto L49a
            if (r1 != r2) goto L4a3
        L49a:
            Aa.i r1 = new Aa.i
            r15 = 4
            r1.<init>(r0, r15, r12)
            r11.t(r1)
        L4a3:
            oi.l r1 = (p308oi.l) r1
            r15 = 0
            r11.Y(r15)
            z0.t0 r1 = C4.f.j(r1, r11)
            com.apple.android.music.collection2.fragment.AlbumPageFragment$e r15 = new com.apple.android.music.collection2.fragment.AlbumPageFragment$e
            r15.<init>(r9, r10, r4, r1)
            r1 = 284419521(0x10f3e5c1, float:9.620059E-29)
            r10 = 1
            H0.h r1 = H0.i.c(r1, r10, r15, r11)
            if (r13 == 0) goto L4c1
            java.lang.String r9 = r13.a()
            goto L4c3
        L4c1:
            r9 = r27
        L4c3:
            r10 = 2133075848(0x7f242788, float:2.1819865E38)
            r11.P(r10)
            if (r9 != 0) goto L4cf
            r9 = r27
            r15 = 0
            goto L4e9
        L4cf:
            O0.i r10 = p435v7.E.f77433a
            r10 = 1582648838(0x5e554e06, float:3.8425573E18)
            r11.P(r10)
            z0.E1 r10 = Rb.n.f17010e
            java.lang.Object r10 = r11.y(r10)
            bc.g r10 = (p036bc.g) r10
            g8.a r10 = r10.f35716t
            z1.c r9 = p140g8.c.b(r9, r10, r11)
            r15 = 0
            r11.Y(r15)
        L4e9:
            r11.Y(r15)
            r10 = 2133080352(0x7f243920, float:2.1829E38)
            r11.P(r10)
            if (r9 != 0) goto L4f7
            r9 = r27
            goto L505
        L4f7:
            com.apple.android.music.collection2.fragment.AlbumPageFragment$f r10 = new com.apple.android.music.collection2.fragment.AlbumPageFragment$f
            r10.<init>(r9, r4, r3)
            r9 = -1425801863(0xffffffffab03fd79, float:-4.6892313E-13)
            r15 = 1
            H0.h r9 = H0.i.c(r9, r15, r10, r11)
            r15 = 0
        L505:
            r11.Y(r15)
            int r10 = r19 >> 9
            r23 = 14
            r10 = r10 & 14
            int r15 = r19 >> 18
            r15 = r15 & 112(0x70, float:1.57E-43)
            r10 = r10 | r15
            r0.u1(r6, r11, r10)
            java.lang.Object r10 = r76.getValue()
            java.lang.String r10 = (java.lang.String) r10
            if (r10 == 0) goto L527
            if (r33 == 0) goto L527
            int r15 = r10.length()
            if (r15 <= 0) goto L527
            goto L529
        L527:
            r10 = r27
        L529:
            r15 = 2133095673(0x7f2474f9, float:2.1860075E38)
            r11.P(r15)
            if (r10 != 0) goto L536
            r26 = r27
            r0 = 1
        L534:
            r15 = 0
            goto L546
        L536:
            com.apple.android.music.collection2.fragment.AlbumPageFragment$d r15 = new com.apple.android.music.collection2.fragment.AlbumPageFragment$d
            r15.<init>(r10, r8, r0, r5)
            r10 = 2002264830(0x775822fe, float:4.3837728E33)
            r0 = 1
            H0.h r10 = H0.i.c(r10, r0, r15, r11)
            r26 = r10
            goto L534
        L546:
            r11.Y(r15)
            boolean r10 = r71.isEmpty()
            if (r10 == 0) goto L585
            r10 = 1702824486(0x657f0a26, float:7.5274416E22)
            r11.P(r10)
            Sb.v r10 = Sb.C2298v.f20504a
            r10.getClass()
            r10 = 0
            r15 = 48
            S.T0 r10 = Sb.C2298v.d(r10, r11, r15, r0)
            r15 = 0
            r16 = 0
            r17 = r13
            r13 = 0
            r18 = 13
            r14 = r10
            r10 = r0
            r0 = r12
            r12 = r14
            r14 = r17
            r17 = r11
            r11 = r14
            r14 = r74
            r24 = 3
            S.T0 r12 = com.apple.android.music.utils.ExtensionsKt.e(r12, r13, r14, r15, r16, r17, r18)
            r13 = r17
            r14 = 0
            r13.Y(r14)
            r10 = r14
        L581:
            r18 = r12
            r12 = r0
            goto L5b3
        L585:
            r10 = r13
            r13 = r11
            r11 = r10
            r10 = r0
            r0 = r12
            r14 = 0
            r24 = 3
            r12 = 1702916835(0x658072e3, float:7.582277E22)
            r13.P(r12)
            Sb.v r12 = Sb.C2298v.f20504a
            r12.getClass()
            r15 = 48
            S.T0 r12 = Sb.C2298v.g(r14, r13, r15, r10)
            r15 = 0
            r16 = 0
            r17 = r13
            r13 = 0
            r18 = 13
            r10 = r14
            r14 = r74
            S.T0 r12 = com.apple.android.music.utils.ExtensionsKt.e(r12, r13, r14, r15, r16, r17, r18)
            r13 = r17
            r13.Y(r10)
            goto L581
        L5b3:
            com.apple.android.music.collection2.fragment.AlbumPageFragment$b r0 = new com.apple.android.music.collection2.fragment.AlbumPageFragment$b
            r41 = r10
            r14 = r12
            r12 = r7
            r7 = r9
            long r9 = r8.f16992b
            r67 = r2
            r16 = r8
            r15 = r11
            r65 = r13
            r66 = r14
            r14 = r20
            r17 = r22
            r20 = 12
            r2 = r68
            r8 = r75
            r13 = r1
            r11 = r3
            r3 = r5
            r5 = r21
            r1 = r69
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r11, r12, r13, r14, r15, r16, r17)
            r1 = r2
            r2 = r0
            r0 = r1
            r1 = r16
            r3 = 1906144543(0x719d751f, float:1.5593836E30)
            r13 = r65
            r10 = 1
            H0.h r2 = H0.i.c(r3, r10, r2, r13)
            r3 = 2133299260(0x7f27903c, float:2.2272998E38)
            r13.P(r3)
            r9 = r70
            if (r9 != 0) goto L5f8
            r3 = r67
            r15 = 0
        L5f5:
            r5 = r27
            goto L63a
        L5f8:
            r3 = -229525041(0xfffffffff251b9cf, float:-4.1540477E30)
            r13.P(r3)
            boolean r3 = r13.O(r9)
            boolean r5 = r13.O(r1)
            r3 = r3 | r5
            boolean r5 = r13.O(r4)
            r3 = r3 | r5
            r12 = r66
            boolean r5 = r13.O(r12)
            r3 = r3 | r5
            java.lang.Object r5 = r13.A()
            if (r3 != 0) goto L61e
            r3 = r67
            if (r5 != r3) goto L631
            goto L620
        L61e:
            r3 = r67
        L620:
            com.apple.android.music.collection2.fragment.AlbumPageFragment$c r5 = new com.apple.android.music.collection2.fragment.AlbumPageFragment$c
            r5.<init>(r1, r4, r9, r0)
            H0.h r1 = new H0.h
            r4 = 363179788(0x15a5af0c, float:6.6919145E-26)
            r1.<init>(r4, r5, r10)
            r13.t(r1)
            r5 = r1
        L631:
            r27 = r5
            oi.p r27 = (p308oi.p) r27
            r15 = 0
            r13.Y(r15)
            goto L5f5
        L63a:
            r13.Y(r15)
            r1 = 2133389179(0x7f28ef7b, float:2.2455376E38)
            r13.P(r1)
            r10 = r71
            boolean r1 = r13.C(r10)
            boolean r4 = r13.C(r0)
            r1 = r1 | r4
            java.lang.Object r4 = r13.A()
            if (r1 != 0) goto L656
            if (r4 != r3) goto L65f
        L656:
            V.F r4 = new V.F
            r3 = 2
            r4.<init>(r10, r3, r0)
            r13.t(r4)
        L65f:
            r6 = r4
            oi.l r6 = (p308oi.l) r6
            r13.Y(r15)
            int r1 = r19 >> 12
            r1 = r1 & 14
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            r3 = 3670016(0x380000, float:5.142788E-39)
            int r4 = r19 >> 3
            r3 = r3 & r4
            r8 = r1 | r3
            r1 = r73
            r4 = r2
            r7 = r13
            r2 = r18
            r3 = r26
            r0.v1(r1, r2, r3, r4, r5, r6, r7, r8)
        L67d:
            z0.S0 r11 = r13.a0()
            if (r11 == 0) goto L69a
            com.apple.android.music.collection2.fragment.d r0 = new com.apple.android.music.collection2.fragment.d
            r1 = r68
            r2 = r69
            r5 = r72
            r6 = r73
            r7 = r74
            r8 = r75
            r3 = r9
            r4 = r10
            r9 = r77
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r11.f85921d = r0
        L69a:
            return
    }

    public final void x1(p268mh.C5525w r7, Rb.C1875d r8, p506z0.InterfaceC6988n r9, int r10) {
            r6 = this;
            S.q r0 = S.C2086q.f18836a
            r1 = -2022574262(0xffffffff8771f74a, float:-1.8203497E-34)
            z0.q r9 = r9.i(r1)
            boolean r1 = r9.O(r7)
            if (r1 == 0) goto L12
            r1 = 32
            goto L14
        L12:
            r1 = 16
        L14:
            r1 = r1 | r10
            boolean r2 = r9.O(r8)
            if (r2 == 0) goto L1e
            r2 = 256(0x100, float:3.59E-43)
            goto L20
        L1e:
            r2 = 128(0x80, float:1.8E-43)
        L20:
            r1 = r1 | r2
            r1 = r1 & 147(0x93, float:2.06E-43)
            r2 = 146(0x92, float:2.05E-43)
            if (r1 != r2) goto L32
            boolean r1 = r9.j()
            if (r1 != 0) goto L2e
            goto L32
        L2e:
            r9.I()
            goto L48
        L32:
            O0.i r0 = r0.b()
            t7.d r1 = p397t7.d.PageBackground
            O0.i r0 = Gj.r.c(r0, r7, r1)
            long r1 = r8.f16992b
            V0.a0$a r3 = V0.a0.f23213a
            O0.i r0 = K.C1565w.b(r0, r1, r3)
            r1 = 0
            S.C2076l.a(r0, r9, r1)
        L48:
            z0.S0 r9 = r9.a0()
            if (r9 == 0) goto L5a
            com.apple.android.music.collection2.fragment.a r0 = new com.apple.android.music.collection2.fragment.a
            r5 = 0
            r1 = r6
            r2 = r7
            r3 = r8
            r4 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            r9.f85921d = r0
        L5a:
            return
    }

    public final com.apple.android.music.collection2.viewmodel.AlbumViewModel y1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f39672a
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r0 = (com.apple.android.music.collection2.viewmodel.AlbumViewModel) r0
            return r0
    }

    public final p297o7.E z1() {
            r0 = this;
            ai.t r0 = r0.f39673b
            java.lang.Object r0 = r0.getValue()
            o7.E r0 = (p297o7.E) r0
            return r0
    }
}
