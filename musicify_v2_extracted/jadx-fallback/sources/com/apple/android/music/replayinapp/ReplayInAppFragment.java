package com.apple.android.music.replayinapp;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u000e²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\f\u0010\u0007\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\t\u001a\u00020\b8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u000b\u001a\u0004\u0018\u00010\n8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\r\u001a\u0004\u0018\u00010\f8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/replayinapp/ReplayInAppFragment;", "LYb/i;", "<init>", "()V", "Lcom/apple/android/music/replayinapp/s;", "yearSelectorUiState", "Lcom/apple/android/music/replayinapp/r;", "tabBarUiState", "Lcom/apple/android/music/replayinapp/b;", "mainContentUiState", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "selectedYear", "Lwa/B0;", "selectedTab", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReplayInAppFragment extends Yb.i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f48404e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.d0 f48405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.lifecycle.d0 f48406b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p456wa.s0 f48407c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p020ai.t f48408d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.replayinapp.ReplayInAppFragment f48409a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f48410b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f48411c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f48412d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f48413e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f48414f;

        /* JADX INFO: renamed from: com.apple.android.music.replayinapp.ReplayInAppFragment$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C0563a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f48415a = null;

            static {
                    com.apple.android.music.replayinapp.a[] r0 = com.apple.android.music.replayinapp.a.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    com.apple.android.music.replayinapp.a r1 = com.apple.android.music.replayinapp.a.YearlyTopGenres     // Catch: java.lang.NoSuchFieldError -> L10
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r2 = 1
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    com.apple.android.music.replayinapp.a r1 = com.apple.android.music.replayinapp.a.YearSummaryArtistComparison     // Catch: java.lang.NoSuchFieldError -> L19
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r2 = 2
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    com.apple.android.music.replayinapp.a r1 = com.apple.android.music.replayinapp.a.YearSummaryAlbumComparison     // Catch: java.lang.NoSuchFieldError -> L22
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                    r2 = 3
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
                L22:
                    com.apple.android.music.replayinapp.a r1 = com.apple.android.music.replayinapp.a.YearSummarySongComparison     // Catch: java.lang.NoSuchFieldError -> L2b
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                    r2 = 4
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
                L2b:
                    com.apple.android.music.replayinapp.ReplayInAppFragment.a.C0563a.f48415a = r0
                    return
            }
        }

        public a(com.apple.android.music.replayinapp.ReplayInAppFragment r1, p506z0.InterfaceC7000t0 r2, p506z0.InterfaceC7000t0 r3, p506z0.InterfaceC7000t0 r4, p506z0.InterfaceC7000t0 r5, p506z0.InterfaceC7000t0 r6) {
                r0 = this;
                r0.<init>()
                r0.f48409a = r1
                r0.f48410b = r2
                r0.f48411c = r3
                r0.f48412d = r4
                r0.f48413e = r5
                r0.f48414f = r6
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r21, java.lang.Integer r22) {
                r20 = this;
                r0 = r20
                r15 = r21
                z0.n r15 = (p506z0.InterfaceC6988n) r15
                r1 = r22
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                r1 = r1 & 3
                r2 = 2
                if (r1 != r2) goto L1f
                boolean r1 = r15.j()
                if (r1 != 0) goto L1a
                goto L1f
            L1a:
                r15.I()
                goto L1b9
            L1f:
                int r1 = com.apple.android.music.replayinapp.ReplayInAppFragment.f48404e
                z0.t0 r1 = r0.f48410b
                java.lang.Object r1 = r1.getValue()
                com.apple.android.music.replayinapp.s r1 = (com.apple.android.music.replayinapp.s) r1
                z0.t0 r2 = r0.f48411c
                java.lang.Object r2 = r2.getValue()
                com.apple.android.music.replayinapp.r r2 = (com.apple.android.music.replayinapp.r) r2
                z0.t0 r3 = r0.f48412d
                java.lang.Object r3 = r3.getValue()
                com.apple.android.music.replayinapp.b r3 = (com.apple.android.music.replayinapp.b) r3
                z0.t0 r4 = r0.f48413e
                java.lang.Object r4 = r4.getValue()
                com.apple.android.music.mediaapi.models.MediaEntity r4 = (com.apple.android.music.mediaapi.models.MediaEntity) r4
                z0.t0 r5 = r0.f48414f
                java.lang.Object r5 = r5.getValue()
                wa.B0 r5 = (p456wa.B0) r5
                com.apple.android.music.replayinapp.ReplayInAppFragment r8 = r0.f48409a
                ai.t r0 = r8.f48408d
                java.lang.Object r0 = r0.getValue()
                wa.E0 r0 = (p456wa.E0) r0
                r6 = 1661956333(0x630f70ed, float:2.6460216E21)
                r15.P(r6)
                boolean r6 = r15.C(r8)
                java.lang.Object r7 = r15.A()
                z0.n$a$a r13 = p506z0.InterfaceC6988n.a.f86081a
                if (r6 != 0) goto L67
                if (r7 != r13) goto L71
            L67:
                Sb.p5 r7 = new Sb.p5
                r6 = 9
                r7.<init>(r8, r6)
                r15.t(r7)
            L71:
                r14 = r7
                oi.l r14 = (p308oi.l) r14
                r15.J()
                r6 = 1661970169(0x630fa6f9, float:2.649916E21)
                r15.P(r6)
                boolean r6 = r15.C(r8)
                java.lang.Object r7 = r15.A()
                if (r6 != 0) goto L89
                if (r7 != r13) goto L93
            L89:
                bb.a r7 = new bb.a
                r6 = 8
                r7.<init>(r8, r6)
                r15.t(r7)
            L93:
                r16 = r7
                oi.l r16 = (p308oi.l) r16
                r15.J()
                r6 = 1661983091(0x630fd973, float:2.6535533E21)
                r15.P(r6)
                boolean r6 = r15.C(r8)
                java.lang.Object r7 = r15.A()
                if (r6 != 0) goto Lac
                if (r7 != r13) goto Lbd
            Lac:
                com.apple.android.music.replayinapp.f r6 = new com.apple.android.music.replayinapp.f
                java.lang.Class<com.apple.android.music.replayinapp.ReplayInAppFragment> r9 = com.apple.android.music.replayinapp.ReplayInAppFragment.class
                java.lang.String r10 = "onHeaderClicked"
                r7 = 1
                java.lang.String r11 = "onHeaderClicked(Lcom/apple/android/music/replayinapp/data/ReplayRoomData;)V"
                r12 = 0
                r6.<init>(r7, r8, r9, r10, r11, r12)
                r15.t(r6)
                r7 = r6
            Lbd:
                vi.g r7 = (p445vi.g) r7
                r15.J()
                r17 = r7
                oi.l r17 = (p308oi.l) r17
                r6 = 1661985689(0x630fe399, float:2.6542845E21)
                r15.P(r6)
                boolean r6 = r15.C(r8)
                java.lang.Object r7 = r15.A()
                if (r6 != 0) goto Ld8
                if (r7 != r13) goto Le1
            Ld8:
                l0.Z0 r7 = new l0.Z0
                r6 = 1
                r7.<init>(r8, r6)
                r15.t(r7)
            Le1:
                r18 = r7
                oi.q r18 = (p308oi.q) r18
                r15.J()
                r6 = 1662011639(0x631048f7, float:2.6615888E21)
                r15.P(r6)
                boolean r6 = r15.C(r8)
                java.lang.Object r7 = r15.A()
                if (r6 != 0) goto Lfa
                if (r7 != r13) goto L10b
            Lfa:
                com.apple.android.music.replayinapp.g r6 = new com.apple.android.music.replayinapp.g
                java.lang.Class<com.apple.android.music.replayinapp.ReplayInAppFragment> r9 = com.apple.android.music.replayinapp.ReplayInAppFragment.class
                java.lang.String r10 = "onLockupLongClicked"
                r7 = 3
                java.lang.String r11 = "onLockupLongClicked(ILjava/util/List;Landroid/os/Bundle;)V"
                r12 = 0
                r6.<init>(r7, r8, r9, r10, r11, r12)
                r15.t(r6)
                r7 = r6
            L10b:
                vi.g r7 = (p445vi.g) r7
                r15.J()
                r19 = r7
                oi.q r19 = (p308oi.q) r19
                r6 = 1662013818(0x6310517a, float:2.6622022E21)
                r15.P(r6)
                boolean r6 = r15.C(r8)
                java.lang.Object r7 = r15.A()
                if (r6 != 0) goto L126
                if (r7 != r13) goto L137
            L126:
                com.apple.android.music.replayinapp.h r6 = new com.apple.android.music.replayinapp.h
                java.lang.Class<com.apple.android.music.replayinapp.ReplayInAppFragment> r9 = com.apple.android.music.replayinapp.ReplayInAppFragment.class
                java.lang.String r10 = "onHighlightReelClicked"
                r7 = 2
                java.lang.String r11 = "onHighlightReelClicked(Ljava/lang/String;Ljava/lang/String;)V"
                r12 = 0
                r6.<init>(r7, r8, r9, r10, r11, r12)
                r15.t(r6)
                r7 = r6
            L137:
                vi.g r7 = (p445vi.g) r7
                r15.J()
                r11 = r7
                oi.p r11 = (p308oi.p) r11
                r6 = 1662017984(0x631061c0, float:2.6633748E21)
                r15.P(r6)
                boolean r6 = r15.C(r8)
                java.lang.Object r7 = r15.A()
                if (r6 != 0) goto L151
                if (r7 != r13) goto L15a
            L151:
                com.apple.android.music.commerce.fragments.Z r7 = new com.apple.android.music.commerce.fragments.Z
                r6 = 5
                r7.<init>(r8, r6)
                r15.t(r7)
            L15a:
                r12 = r7
                oi.p r12 = (p308oi.p) r12
                r15.J()
                r6 = 1662080920(0x63115798, float:2.6810897E21)
                r15.P(r6)
                boolean r6 = r15.C(r8)
                java.lang.Object r7 = r15.A()
                if (r6 != 0) goto L172
                if (r7 != r13) goto L17c
            L172:
                F7.f r7 = new F7.f
                r6 = 14
                r7.<init>(r8, r6)
                r15.t(r7)
            L17c:
                oi.a r7 = (p308oi.a) r7
                r15.J()
                r6 = 1662084283(0x631164bb, float:2.6820363E21)
                r15.P(r6)
                boolean r6 = r15.C(r8)
                java.lang.Object r9 = r15.A()
                if (r6 != 0) goto L193
                if (r9 != r13) goto L19d
            L193:
                I.E0 r9 = new I.E0
                r6 = 12
                r9.<init>(r8, r6)
                r15.t(r9)
            L19d:
                oi.l r9 = (p308oi.l) r9
                r15.J()
                r13 = r7
                r7 = r16
                r16 = 0
                r6 = r5
                r5 = r0
                r0 = r1
                r1 = r2
                r2 = r3
                r3 = r4
                r4 = r6
                r6 = r14
                r8 = r17
                r10 = r19
                r14 = r9
                r9 = r18
                com.apple.android.music.replayinapp.o.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            L1b9:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p506z0.Q {
        @Override // p506z0.Q
        public final void dispose() {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p506z0.Q {
        @Override // p506z0.Q
        public final void dispose() {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p506z0.Q {
        @Override // p506z0.Q
        public final void dispose() {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.replayinapp.ReplayInAppFragment f48416a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f48417b;

        public e(com.apple.android.music.replayinapp.ReplayInAppFragment r1, p020ai.k r2) {
                r0 = this;
                r0.f48416a = r1
                r0.f48417b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f48417b
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                boolean r1 = r0 instanceof androidx.lifecycle.InterfaceC2919q
                if (r1 == 0) goto Lf
                androidx.lifecycle.q r0 = (androidx.lifecycle.InterfaceC2919q) r0
                goto L10
            Lf:
                r0 = 0
            L10:
                if (r0 == 0) goto L1a
                androidx.lifecycle.e0$c r0 = r0.getDefaultViewModelProviderFactory()
                if (r0 != 0) goto L19
                goto L1a
            L19:
                return r0
            L1a:
                com.apple.android.music.replayinapp.ReplayInAppFragment r2 = r2.f48416a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.replayinapp.ReplayInAppFragment f48418a;

        public f(com.apple.android.music.replayinapp.ReplayInAppFragment r1) {
                r0 = this;
                r0.f48418a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.replayinapp.ReplayInAppFragment r0 = r0.f48418a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.replayinapp.ReplayInAppFragment.f f48419a;

        public g(com.apple.android.music.replayinapp.ReplayInAppFragment.f r1) {
                r0 = this;
                r0.f48419a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.replayinapp.ReplayInAppFragment$f r0 = r0.f48419a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f48420a;

        public h(p020ai.k r1) {
                r0 = this;
                r0.f48420a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f48420a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f48421a;

        public i(p020ai.k r1) {
                r0 = this;
                r0.f48421a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f48421a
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

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.replayinapp.ReplayInAppFragment f48422a;

        public j(com.apple.android.music.replayinapp.ReplayInAppFragment r1) {
                r0 = this;
                r0.f48422a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.replayinapp.ReplayInAppFragment r0 = r0.f48422a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.replayinapp.ReplayInAppFragment.j f48423a;

        public k(com.apple.android.music.replayinapp.ReplayInAppFragment.j r1) {
                r0 = this;
                r0.f48423a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.replayinapp.ReplayInAppFragment$j r0 = r0.f48423a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f48424a;

        public l(p020ai.k r1) {
                r0 = this;
                r0.f48424a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f48424a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f48425a;

        public m(p020ai.k r1) {
                r0 = this;
                r0.f48425a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f48425a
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

    public ReplayInAppFragment() {
            r7 = this;
            r7.<init>()
            I.q0 r0 = new I.q0
            r1 = 14
            r0.<init>(r7, r1)
            com.apple.android.music.replayinapp.ReplayInAppFragment$f r1 = new com.apple.android.music.replayinapp.ReplayInAppFragment$f
            r1.<init>(r7)
            ai.m r2 = p020ai.m.NONE
            com.apple.android.music.replayinapp.ReplayInAppFragment$g r3 = new com.apple.android.music.replayinapp.ReplayInAppFragment$g
            r3.<init>(r1)
            ai.k r1 = p020ai.l.a(r2, r3)
            kotlin.jvm.internal.H r3 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.replayinapp.ReplayInAppViewModel> r4 = com.apple.android.music.replayinapp.ReplayInAppViewModel.class
            vi.d r4 = r3.b(r4)
            com.apple.android.music.replayinapp.ReplayInAppFragment$h r5 = new com.apple.android.music.replayinapp.ReplayInAppFragment$h
            r5.<init>(r1)
            com.apple.android.music.replayinapp.ReplayInAppFragment$i r6 = new com.apple.android.music.replayinapp.ReplayInAppFragment$i
            r6.<init>(r1)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r7, r4, r5, r6, r0)
            r7.f48405a = r0
            com.apple.android.music.replayinapp.ReplayInAppFragment$j r0 = new com.apple.android.music.replayinapp.ReplayInAppFragment$j
            r0.<init>(r7)
            com.apple.android.music.replayinapp.ReplayInAppFragment$k r1 = new com.apple.android.music.replayinapp.ReplayInAppFragment$k
            r1.<init>(r0)
            ai.k r0 = p020ai.l.a(r2, r1)
            java.lang.Class<com.apple.android.music.replayinapp.ReplayShareViewModel> r1 = com.apple.android.music.replayinapp.ReplayShareViewModel.class
            vi.d r1 = r3.b(r1)
            com.apple.android.music.replayinapp.ReplayInAppFragment$l r2 = new com.apple.android.music.replayinapp.ReplayInAppFragment$l
            r2.<init>(r0)
            com.apple.android.music.replayinapp.ReplayInAppFragment$m r3 = new com.apple.android.music.replayinapp.ReplayInAppFragment$m
            r3.<init>(r0)
            com.apple.android.music.replayinapp.ReplayInAppFragment$e r4 = new com.apple.android.music.replayinapp.ReplayInAppFragment$e
            r4.<init>(r7, r0)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r7, r1, r2, r3, r4)
            r7.f48406b = r0
            wa.s0 r0 = new wa.s0
            r0.<init>()
            r7.f48407c = r0
            F5.j r0 = new F5.j
            r1 = 11
            r0.<init>(r7, r1)
            ai.t r0 = p020ai.l.b(r0)
            r7.f48408d = r0
            return
    }

    @Override // Yb.f
    public final void PageContent(p506z0.InterfaceC6988n r9, int r10) {
            r8 = this;
            r10 = 1875224018(0x6fc5a5d2, float:1.2233802E29)
            r9.P(r10)
            com.apple.android.music.replayinapp.ReplayInAppViewModel r10 = r8.t1()
            Qj.x0 r10 = r10.getYearSelectorUiStateFlow()
            z0.t0 r2 = p333q3.b.c(r10, r9)
            com.apple.android.music.replayinapp.ReplayInAppViewModel r10 = r8.t1()
            Qj.x0 r10 = r10.getTabBarUiStateFlow()
            z0.t0 r3 = p333q3.b.c(r10, r9)
            com.apple.android.music.replayinapp.ReplayInAppViewModel r10 = r8.t1()
            Qj.x0 r10 = r10.getMainContentUiState()
            z0.t0 r4 = p333q3.b.c(r10, r9)
            com.apple.android.music.replayinapp.ReplayInAppViewModel r10 = r8.t1()
            Qj.x0 r10 = r10.getSelectedYearStateFlow()
            z0.t0 r5 = p333q3.b.c(r10, r9)
            com.apple.android.music.replayinapp.ReplayInAppViewModel r10 = r8.t1()
            Qj.x0 r10 = r10.getSelectedTabStateFlow()
            z0.t0 r6 = p333q3.b.c(r10, r9)
            java.lang.Object r10 = r6.getValue()
            wa.B0 r10 = (p456wa.B0) r10
            r0 = 856638553(0x330f4459, float:3.3356944E-8)
            r9.P(r0)
            boolean r0 = r9.O(r6)
            boolean r1 = r9.C(r8)
            r0 = r0 | r1
            java.lang.Object r1 = r9.A()
            z0.n$a$a r7 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != 0) goto L61
            if (r1 != r7) goto L6a
        L61:
            Sb.Y2 r1 = new Sb.Y2
            r0 = 2
            r1.<init>(r8, r0, r6)
            r9.t(r1)
        L6a:
            oi.l r1 = (p308oi.l) r1
            r9.J()
            p506z0.V.c(r10, r1, r9)
            java.lang.Object r10 = r4.getValue()
            com.apple.android.music.replayinapp.b r10 = (com.apple.android.music.replayinapp.b) r10
            r0 = 856646825(0x330f64a9, float:3.3386332E-8)
            r9.P(r0)
            boolean r0 = r9.C(r8)
            java.lang.Object r1 = r9.A()
            if (r0 != 0) goto L8a
            if (r1 != r7) goto L94
        L8a:
            b9.a r1 = new b9.a
            r0 = 8
            r1.<init>(r8, r0)
            r9.t(r1)
        L94:
            oi.l r1 = (p308oi.l) r1
            r9.J()
            p506z0.V.c(r10, r1, r9)
            r10 = 856649634(0x330f6fa2, float:3.339631E-8)
            r9.P(r10)
            java.lang.Object r10 = r2.getValue()
            com.apple.android.music.replayinapp.s r10 = (com.apple.android.music.replayinapp.s) r10
            com.apple.android.music.replayinapp.s$c r0 = com.apple.android.music.replayinapp.s.c.f48550a
            boolean r10 = kotlin.jvm.internal.l.c(r10, r0)
            if (r10 == 0) goto Lda
            java.lang.Object r10 = r2.getValue()
            com.apple.android.music.replayinapp.s r10 = (com.apple.android.music.replayinapp.s) r10
            r0 = 856653065(0x330f7d09, float:3.34085E-8)
            r9.P(r0)
            boolean r0 = r9.C(r8)
            java.lang.Object r1 = r9.A()
            if (r0 != 0) goto Lc8
            if (r1 != r7) goto Ld2
        Lc8:
            U5.e r1 = new U5.e
            r0 = 10
            r1.<init>(r8, r0)
            r9.t(r1)
        Ld2:
            oi.l r1 = (p308oi.l) r1
            r9.J()
            p506z0.V.c(r10, r1, r9)
        Lda:
            r9.J()
            z0.E1 r10 = Rb.n.f17013h
            wa.s0 r0 = r8.f48407c
            z0.P0 r10 = r10.b(r0)
            com.apple.android.music.replayinapp.ReplayInAppFragment$a r0 = new com.apple.android.music.replayinapp.ReplayInAppFragment$a
            r1 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r8 = -1359140206(0xffffffffaefd2a92, float:-1.151267E-10)
            r1 = 1
            H0.h r8 = H0.i.c(r8, r1, r0, r9)
            r0 = 56
            p506z0.F.a(r10, r8, r9, r0)
            r9.J()
            return
    }

    @Override // Yb.i
    public final Zb.g getLockupFactory() {
            r0 = this;
            wa.s0 r0 = r0.f48407c
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageId() {
            r4 = this;
            com.apple.android.music.replayinapp.ReplayInAppViewModel r0 = r4.t1()
            Qj.x0 r0 = r0.getSelectedTabStateFlow()
            java.lang.Object r0 = r0.getValue()
            wa.B0 r0 = (p456wa.B0) r0
            if (r0 != 0) goto L11
            goto L61
        L11:
            boolean r1 = r0 instanceof p456wa.C6690m
            if (r1 == 0) goto L3c
            java.util.Locale r1 = java.util.Locale.getDefault()
            wa.m r0 = (p456wa.C6690m) r0
            int r2 = r0.f82109f
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            r3 = 1
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r2, r3)
            java.lang.String r3 = "%02d"
            java.lang.String r1 = java.lang.String.format(r1, r3, r2)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            int r0 = r0.f82105b
            java.lang.String r0 = G8.m.b(r0, r1, r2)
            goto L4f
        L3c:
            boolean r1 = r0 instanceof p456wa.Q0
            if (r1 == 0) goto L49
            wa.Q0 r0 = (p456wa.Q0) r0
            int r0 = r0.f81976b
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L4f
        L49:
            boolean r0 = r0 instanceof p456wa.C6666a
            if (r0 == 0) goto L63
            java.lang.String r0 = "all-time"
        L4f:
            android.content.Context r4 = r4.getContext()
            if (r4 == 0) goto L61
            r1 = 2132019366(0x7f1408a6, float:1.9677065E38)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r4 = r4.getString(r1, r0)
            return r4
        L61:
            r4 = 0
            return r4
        L63:
            ai.n r4 = new ai.n
            r4.<init>()
            throw r4
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageType() {
            r0 = this;
            java.lang.String r0 = "Replay"
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
            r0 = this;
            r0 = 2131689494(0x7f0f0016, float:1.9008005E38)
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final boolean isMetricImpressionEnabled() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // Yb.f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r2, android.view.ViewGroup r3, android.os.Bundle r4) {
            r1 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "Replay"
            r1.pushPlayActivityFeatureName(r0)
            android.view.View r1 = super.onCreateView(r2, r3, r4)
            return r1
    }

    @Override // Yb.i
    public final void onLockupClicked(int r20, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r21, android.os.Bundle r22) {
            r19 = this;
            r0 = r21
            r1 = r22
            java.lang.String r2 = "entities"
            kotlin.jvm.internal.l.g(r0, r2)
            r5 = r20
            java.lang.Object r2 = r0.get(r5)
            com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
            boolean r3 = r2 instanceof com.apple.android.music.mediaapi.models.MusicSummariesMilestones
            if (r3 == 0) goto Lc2
            r0 = 0
            if (r1 == 0) goto L20
            java.lang.String r3 = "intent_key_tab_id"
            java.lang.String r3 = r1.getString(r3)
            r9 = r3
            goto L21
        L20:
            r9 = r0
        L21:
            if (r1 == 0) goto L2f
            java.lang.String r3 = "intent_key_selected_year"
            int r3 = r1.getInt(r3)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r10 = r3
            goto L30
        L2f:
            r10 = r0
        L30:
            if (r1 == 0) goto L3d
            java.lang.String r3 = "intent_key_selected_month"
            int r3 = r1.getInt(r3)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            goto L3e
        L3d:
            r3 = r0
        L3e:
            if (r3 != 0) goto L41
            goto L47
        L41:
            int r4 = r3.intValue()
            if (r4 == 0) goto L49
        L47:
            r11 = r3
            goto L4a
        L49:
            r11 = r0
        L4a:
            if (r1 == 0) goto L53
            java.lang.String r3 = "KEY_RELATIONSHIP_TITLE"
            java.lang.String r3 = r1.getString(r3)
            goto L54
        L53:
            r3 = r0
        L54:
            if (r1 == 0) goto L5d
            java.lang.String r4 = "KEY_SHELF_INDEX"
            int r1 = r1.getInt(r4)
            goto L5e
        L5d:
            r1 = 0
        L5e:
            java.util.HashMap r1 = com.apple.android.music.metrics.c.e(r1, r3)
            com.apple.android.music.common.t0 r3 = r19.getViewController()
            r3.f41698e = r1
            com.apple.android.music.common.t0 r3 = r19.getViewController()
            java.lang.String r4 = r2.getId()
            java.lang.String r7 = r2.getTitle()
            java.lang.String r8 = r2.getType()
            java.lang.String r6 = "ShelfItem"
            java.util.List r17 = r3.y0(r4, r5, r6, r7, r8)
            android.content.Context r12 = r19.requireContext()
            java.lang.String r15 = r2.getId()
            java.lang.String r1 = r2.getTitle()
            java.lang.String r16 = r2.getUrl()
            android.content.Context r3 = r19.getContext()
            if (r3 == 0) goto L9b
            r0 = 2132018913(0x7f1406e1, float:1.9676146E38)
            java.lang.String r0 = r3.getString(r0)
        L9b:
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.posterItem
            java.lang.String r4 = "navigateTo"
            java.util.HashMap r1 = J3.B.b(r4, r1)
            if (r0 == 0) goto Laa
            java.lang.String r4 = "kind"
            r1.put(r4, r0)
        Laa:
            if (r3 == 0) goto Lae
        Lac:
            r13 = r3
            goto Lb1
        Lae:
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.shelfItem
            goto Lac
        Lb1:
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r14 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            r18 = r1
            com.apple.android.music.metrics.b.t(r12, r13, r14, r15, r16, r17, r18)
            O4.w r0 = E1.M.g(r19)
            com.apple.android.music.mediaapi.models.MusicSummariesMilestones r2 = (com.apple.android.music.mediaapi.models.MusicSummariesMilestones) r2
            com.apple.android.music.replayinapp.q.d(r0, r2, r9, r10, r11)
            return
        Lc2:
            super.onLockupClicked(r20, r21, r22)
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final boolean onOptionsItemSelected(android.view.MenuItem r5) {
            r4 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r5, r0)
            int r0 = r5.getItemId()
            r1 = 2131364295(0x7f0a09c7, float:1.8348423E38)
            if (r0 != r1) goto L4e
            com.apple.android.music.replayinapp.ReplayInAppViewModel r5 = r4.t1()
            Qj.x0 r5 = r5.getSelectedTabStateFlow()
            java.lang.Object r5 = r5.getValue()
            wa.B0 r5 = (p456wa.B0) r5
            r0 = 0
            if (r5 != 0) goto L3e
            com.apple.android.music.ui.modal.a r5 = new com.apple.android.music.ui.modal.a
            android.content.Context r1 = r4.getContext()
            if (r1 == 0) goto L2f
            r2 = 2132019345(0x7f140891, float:1.9677022E38)
            java.lang.String r1 = r1.getString(r2)
            goto L30
        L2f:
            r1 = r0
        L30:
            Fj.m r2 = new Fj.m
            r3 = 15
            r2.<init>(r4, r3)
            r5.<init>(r1, r0, r2)
            r4.showAlertDialog(r5)
            goto L41
        L3e:
            r4.u1(r5, r0)
        L41:
            android.content.Context r5 = r4.requireContext()
            java.lang.String r4 = r4.getMetricPageId()
            com.apple.android.music.metrics.b.L(r5, r4)
            r4 = 1
            return r4
        L4e:
            boolean r4 = super.onOptionsItemSelected(r5)
            return r4
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPrepareOptionsMenu(android.view.Menu r3) {
            r2 = this;
            java.lang.String r0 = "menu"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 2131364295(0x7f0a09c7, float:1.8348423E38)
            android.view.MenuItem r0 = r3.findItem(r0)
            com.apple.android.music.replayinapp.ReplayInAppViewModel r1 = r2.t1()
            Qj.x0 r1 = r1.getTabBarUiStateFlow()
            java.lang.Object r1 = r1.getValue()
            boolean r1 = r1 instanceof com.apple.android.music.replayinapp.r.c
            if (r1 == 0) goto L31
            com.apple.android.music.replayinapp.ReplayInAppViewModel r1 = r2.t1()
            Qj.x0 r1 = r1.getMainContentUiState()
            java.lang.Object r1 = r1.getValue()
            boolean r1 = r1 instanceof com.apple.android.music.replayinapp.b.a
            if (r1 != 0) goto L31
            r1 = 1
            r0.setVisible(r1)
            goto L35
        L31:
            r1 = 0
            r0.setVisible(r1)
        L35:
            super.onPrepareOptionsMenu(r3)
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
            r0 = this;
            super.onStart()
            com.apple.android.music.replayinapp.ReplayInAppViewModel r0 = r0.t1()
            r0.reloadMainContent()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onSubscriptionStatusUpdateEvent(I7.b r2) {
            r1 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onSubscriptionStatusUpdateEvent(r2)
            com.apple.android.music.replayinapp.ReplayInAppViewModel r1 = r1.t1()
            r1.reload()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadFromFavoriteUpdateEvent(com.apple.android.music.common.v0 r2) {
            r1 = this;
            java.lang.String r0 = "newFavoriteStateItem"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.replayinapp.ReplayInAppViewModel r1 = r1.t1()
            r1.reloadMainContent()
            return
    }

    public final com.apple.android.music.replayinapp.ReplayInAppViewModel t1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f48405a
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.replayinapp.ReplayInAppViewModel r0 = (com.apple.android.music.replayinapp.ReplayInAppViewModel) r0
            return r0
    }

    public final void u1(p456wa.B0 r11, com.apple.android.music.replayinapp.a r12) {
            r10 = this;
            com.apple.android.music.ui.modal.B0 r0 = new com.apple.android.music.ui.modal.B0
            android.content.Context r1 = r10.requireContext()
            r2 = 2132019359(0x7f14089f, float:1.967705E38)
            java.lang.String r1 = r1.getString(r2)
            java.lang.String r2 = "getString(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            Sb.w1 r2 = new Sb.w1
            r3 = 14
            r2.<init>(r10, r3)
            r3 = 0
            r0.<init>(r1, r3, r2)
            r10.showAlertDialog(r0)
            if (r12 != 0) goto L2f
            boolean r12 = r11 instanceof p456wa.C6666a
            if (r12 == 0) goto L31
            com.apple.android.music.replayinapp.a$a r12 = com.apple.android.music.replayinapp.a.Companion
            r12.getClass()
            com.apple.android.music.replayinapp.a r12 = com.apple.android.music.replayinapp.a.C0564a.a(r3)
        L2f:
            r2 = r12
            goto L4a
        L31:
            boolean r12 = r11 instanceof p456wa.C6690m
            if (r12 == 0) goto L3f
            com.apple.android.music.replayinapp.a$a r12 = com.apple.android.music.replayinapp.a.Companion
            r12.getClass()
            com.apple.android.music.replayinapp.a r12 = com.apple.android.music.replayinapp.a.C0564a.b(r3)
            goto L2f
        L3f:
            com.apple.android.music.replayinapp.a$a r12 = com.apple.android.music.replayinapp.a.Companion
            r12.getClass()
            r12 = 0
            com.apple.android.music.replayinapp.a r12 = com.apple.android.music.replayinapp.a.C0564a.c(r3, r12)
            goto L2f
        L4a:
            android.content.Context r12 = r10.requireContext()
            java.lang.String r0 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r12, r0)
            boolean r12 = com.apple.android.music.utils.C4153i.x(r12)
            if (r12 == 0) goto L5d
            wa.b r12 = p456wa.EnumC6668b.DARK
        L5b:
            r4 = r12
            goto L60
        L5d:
            wa.b r12 = p456wa.EnumC6668b.LIGHT
            goto L5b
        L60:
            androidx.lifecycle.d0 r12 = r10.f48406b
            java.lang.Object r12 = r12.getValue()
            r0 = r12
            com.apple.android.music.replayinapp.ReplayShareViewModel r0 = (com.apple.android.music.replayinapp.ReplayShareViewModel) r0
            java.lang.String r1 = r11.getId()
            if (r2 != 0) goto L70
            return
        L70:
            int r3 = r11.getYear()
            I.s0 r6 = new I.s0
            r11 = 8
            r6.<init>(r10, r11)
            I.t0 r7 = new I.t0
            r11 = 10
            r7.<init>(r10, r11)
            r9 = 0
            r5 = 0
            r8 = 16
            com.apple.android.music.replayinapp.ReplayShareViewModel.downloadShareAsset$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return
    }
}
