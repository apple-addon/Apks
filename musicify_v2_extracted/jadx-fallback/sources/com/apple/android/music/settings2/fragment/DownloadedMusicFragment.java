package com.apple.android.music.settings2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\t²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\u0018\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00068\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/settings2/fragment/DownloadedMusicFragment;", "LYb/f;", "<init>", "()V", "Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;", "state", "", "", "artworkUrls", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DownloadedMusicFragment extends Yb.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f49362b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.d0 f49363a;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends kotlin.jvm.internal.C5267k implements p308oi.a<kotlin.Unit> {
        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r1 = this;
                java.lang.Object r1 = r1.receiver
                com.apple.android.music.settings2.fragment.DownloadedMusicFragment r1 = (com.apple.android.music.settings2.fragment.DownloadedMusicFragment) r1
                int r0 = com.apple.android.music.settings2.fragment.DownloadedMusicFragment.f49362b
                boolean r0 = r1.isAdded()
                if (r0 == 0) goto L13
                O4.w r1 = E1.M.g(r1)
                r1.f()
            L13:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.fragment.DownloadedMusicFragment f49364a;

        public b(com.apple.android.music.settings2.fragment.DownloadedMusicFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f49364a = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r15, java.lang.Integer r16) {
                r14 = this;
                r6 = r15
                z0.n r6 = (p506z0.InterfaceC6988n) r6
                r15 = r16
                java.lang.Number r15 = (java.lang.Number) r15
                int r15 = r15.intValue()
                r15 = r15 & 3
                r0 = 2
                if (r15 != r0) goto L1b
                boolean r15 = r6.j()
                if (r15 != 0) goto L17
                goto L1b
            L17:
                r6.I()
                goto L5b
            L1b:
                r15 = 2132019111(0x7f1407a7, float:1.9676548E38)
                java.lang.String r0 = O1.q.s(r6, r15)
                r15 = 1538923999(0x5bba1ddf, float:1.0477438E17)
                r6.P(r15)
                com.apple.android.music.settings2.fragment.DownloadedMusicFragment r9 = r14.f49364a
                boolean r14 = r6.C(r9)
                java.lang.Object r15 = r6.A()
                if (r14 != 0) goto L38
                z0.n$a$a r14 = p506z0.InterfaceC6988n.a.f86081a
                if (r15 != r14) goto L49
            L38:
                com.apple.android.music.settings2.fragment.x r7 = new com.apple.android.music.settings2.fragment.x
                java.lang.Class<com.apple.android.music.settings2.fragment.DownloadedMusicFragment> r10 = com.apple.android.music.settings2.fragment.DownloadedMusicFragment.class
                java.lang.String r11 = "navigateUp"
                r8 = 0
                java.lang.String r12 = "navigateUp()V"
                r13 = 0
                r7.<init>(r8, r9, r10, r11, r12, r13)
                r6.t(r7)
                r15 = r7
            L49:
                vi.g r15 = (p445vi.g) r15
                r6.J()
                r1 = r15
                oi.a r1 = (p308oi.a) r1
                r7 = 0
                r8 = 28
                r2 = 0
                r3 = 0
                r5 = 0
                p014ac.b.a(r0, r1, r2, r3, r5, r6, r7, r8)
            L5b:
                kotlin.Unit r14 = kotlin.Unit.f62964a
                return r14
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.fragment.DownloadedMusicFragment$PageContent$3$1", f = "DownloadedMusicFragment.kt", l = {}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.fragment.DownloadedMusicFragment f49365a;

        public c(com.apple.android.music.settings2.fragment.DownloadedMusicFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.fragment.DownloadedMusicFragment.c> r2) {
                r0 = this;
                r0.f49365a = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.settings2.fragment.DownloadedMusicFragment$c r1 = new com.apple.android.music.settings2.fragment.DownloadedMusicFragment$c
                com.apple.android.music.settings2.fragment.DownloadedMusicFragment r0 = r0.f49365a
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.settings2.fragment.DownloadedMusicFragment$c r0 = (com.apple.android.music.settings2.fragment.DownloadedMusicFragment.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                com.apple.android.music.settings2.fragment.DownloadedMusicFragment r1 = r1.f49365a
                int r2 = com.apple.android.music.settings2.fragment.DownloadedMusicFragment.f49362b
                boolean r2 = r1.isAdded()
                if (r2 == 0) goto L16
                O4.w r1 = E1.M.g(r1)
                r1.f()
            L16:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class d extends kotlin.jvm.internal.C5267k implements p308oi.l<com.apple.android.music.settings2.model.DownloadedMusicViewModel.b, kotlin.Unit> {
        @Override // p308oi.l
        public final kotlin.Unit invoke(com.apple.android.music.settings2.model.DownloadedMusicViewModel.b r8) {
                r7 = this;
                com.apple.android.music.settings2.model.DownloadedMusicViewModel$b r8 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel.b) r8
                java.lang.String r0 = "p0"
                kotlin.jvm.internal.l.g(r8, r0)
                java.lang.Object r7 = r7.receiver
                com.apple.android.music.settings2.fragment.DownloadedMusicFragment r7 = (com.apple.android.music.settings2.fragment.DownloadedMusicFragment) r7
                int r0 = com.apple.android.music.settings2.fragment.DownloadedMusicFragment.f49362b
                boolean r0 = r7.isAdded()
                if (r0 != 0) goto L14
                goto L4d
            L14:
                O4.w r1 = E1.M.g(r7)
                long r2 = r8.f49724j
                java.lang.Long r7 = java.lang.Long.valueOf(r2)
                kotlin.Pair r0 = new kotlin.Pair
                java.lang.String r2 = "medialibrary_pid"
                r0.<init>(r2, r7)
                int r7 = r8.f49723i
                java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
                kotlin.Pair r2 = new kotlin.Pair
                java.lang.String r3 = "intent_key_content_type"
                r2.<init>(r3, r7)
                kotlin.Pair r7 = new kotlin.Pair
                java.lang.String r8 = r8.f49716b
                java.lang.String r3 = "titleOfPage"
                r7.<init>(r3, r8)
                kotlin.Pair[] r7 = new kotlin.Pair[]{r0, r2, r7}
                android.os.Bundle r3 = p352r2.c.a(r7)
                r2 = 2131364287(0x7f0a09bf, float:1.8348407E38)
                r6 = 12
                r4 = 0
                r5 = 0
                M9.p.p(r1, r2, r3, r4, r5, r6)
            L4d:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.fragment.DownloadedMusicFragment f49366a;

        public e(com.apple.android.music.settings2.fragment.DownloadedMusicFragment r1) {
                r0 = this;
                r0.f49366a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.settings2.fragment.DownloadedMusicFragment r0 = r0.f49366a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.fragment.DownloadedMusicFragment.e f49367a;

        public f(com.apple.android.music.settings2.fragment.DownloadedMusicFragment.e r1) {
                r0 = this;
                r0.f49367a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.settings2.fragment.DownloadedMusicFragment$e r0 = r0.f49367a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f49368a;

        public g(p020ai.k r1) {
                r0 = this;
                r0.f49368a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f49368a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f49369a;

        public h(p020ai.k r1) {
                r0 = this;
                r0.f49369a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f49369a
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
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.fragment.DownloadedMusicFragment f49370a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f49371b;

        public i(com.apple.android.music.settings2.fragment.DownloadedMusicFragment r1, p020ai.k r2) {
                r0 = this;
                r0.f49370a = r1
                r0.f49371b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f49371b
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
                com.apple.android.music.settings2.fragment.DownloadedMusicFragment r2 = r2.f49370a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    public DownloadedMusicFragment() {
            r5 = this;
            r5.<init>()
            com.apple.android.music.settings2.fragment.DownloadedMusicFragment$e r0 = new com.apple.android.music.settings2.fragment.DownloadedMusicFragment$e
            r0.<init>(r5)
            ai.m r1 = p020ai.m.NONE
            com.apple.android.music.settings2.fragment.DownloadedMusicFragment$f r2 = new com.apple.android.music.settings2.fragment.DownloadedMusicFragment$f
            r2.<init>(r0)
            ai.k r0 = p020ai.l.a(r1, r2)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.settings2.model.DownloadedMusicViewModel> r2 = com.apple.android.music.settings2.model.DownloadedMusicViewModel.class
            vi.d r1 = r1.b(r2)
            com.apple.android.music.settings2.fragment.DownloadedMusicFragment$g r2 = new com.apple.android.music.settings2.fragment.DownloadedMusicFragment$g
            r2.<init>(r0)
            com.apple.android.music.settings2.fragment.DownloadedMusicFragment$h r3 = new com.apple.android.music.settings2.fragment.DownloadedMusicFragment$h
            r3.<init>(r0)
            com.apple.android.music.settings2.fragment.DownloadedMusicFragment$i r4 = new com.apple.android.music.settings2.fragment.DownloadedMusicFragment$i
            r4.<init>(r5, r0)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r1, r2, r3, r4)
            r5.f49363a = r0
            return
    }

    @Override // Yb.f
    public final void PageContent(p506z0.InterfaceC6988n r25, int r26) {
            r24 = this;
            r9 = r25
            r0 = -1436388440(0xffffffffaa6273a8, float:-2.0112959E-13)
            r9.P(r0)
            com.apple.android.music.settings2.model.DownloadedMusicViewModel r0 = r24.s1()
            Qj.x0 r0 = r0.getState()
            z0.t0 r12 = p333q3.b.c(r0, r9)
            com.apple.android.music.settings2.model.DownloadedMusicViewModel r0 = r24.s1()
            Qj.x0 r0 = r0.getArtworkUrls()
            z0.t0 r0 = p333q3.b.c(r0, r9)
            r1 = 2132018311(0x7f140487, float:1.9674925E38)
            java.lang.String r7 = O1.q.s(r9, r1)
            r1 = -1557991198(0xffffffffa322f0e2, float:-8.8330465E-18)
            r9.P(r1)
            java.lang.Object r1 = r12.getValue()
            com.apple.android.music.settings2.model.DownloadedMusicViewModel$c r1 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel.c) r1
            java.util.List<com.apple.android.music.settings2.model.DownloadedMusicViewModel$e> r1 = r1.f49725a
            r13 = 1
            r8 = 0
            r14 = 0
            if (r1 != 0) goto L44
            Sb.E1.b(r14, r9, r8, r13)
            r9.J()
            r9.J()
            return
        L44:
            r9.J()
            java.lang.Object r1 = r12.getValue()
            com.apple.android.music.settings2.model.DownloadedMusicViewModel$c r1 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel.c) r1
            java.lang.Object r2 = r0.getValue()
            java.util.Map r2 = (java.util.Map) r2
            r3 = -1557981953(0xffffffffa32314ff, float:-8.840694E-18)
            r9.P(r3)
            boolean r1 = r9.O(r1)
            boolean r2 = r9.O(r2)
            r1 = r1 | r2
            java.lang.Object r2 = r9.A()
            z0.n$a$a r15 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != 0) goto L70
            if (r2 != r15) goto L6d
            goto L70
        L6d:
            r0 = r24
            goto L9c
        L70:
            com.apple.android.music.settings2.model.DownloadedMusicViewModel r10 = r24.s1()
            java.lang.Object r1 = r12.getValue()
            r11 = r1
            com.apple.android.music.settings2.model.DownloadedMusicViewModel$c r11 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel.c) r11
            java.lang.Object r0 = r0.getValue()
            java.util.Map r0 = (java.util.Map) r0
            r1 = r0
            com.apple.android.music.settings2.fragment.DownloadedMusicFragment$d r0 = new com.apple.android.music.settings2.fragment.DownloadedMusicFragment$d
            java.lang.String r5 = "navigateToChildPage(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$DownloadedItem;)V"
            r6 = 0
            r2 = r1
            r1 = 1
            java.lang.Class<com.apple.android.music.settings2.fragment.DownloadedMusicFragment> r3 = com.apple.android.music.settings2.fragment.DownloadedMusicFragment.class
            java.lang.String r4 = "navigateToChildPage"
            r8 = r2
            r2 = r24
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r1 = r0
            r0 = r2
            java.util.List r2 = r10.getPreferenceItems(r11, r8, r1)
            r9.t(r2)
        L9c:
            java.util.List r2 = (java.util.List) r2
            r9.J()
            com.apple.android.music.settings2.model.DownloadedMusicViewModel r1 = r0.s1()
            ja.E0 r1 = r1.getSettingsManager()
            com.apple.android.music.settings2.model.DownloadedMusicViewModel r3 = r0.s1()
            java.lang.String r3 = r3.getPageTitle()
            if (r3 != 0) goto Lb5
            r4 = r7
            goto Lb6
        Lb5:
            r4 = r3
        Lb6:
            java.lang.Object r3 = r12.getValue()
            com.apple.android.music.settings2.model.DownloadedMusicViewModel$c r3 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel.c) r3
            r5 = 480542809(0x1ca48059, float:1.0885787E-21)
            r9.P(r5)
            z0.J r5 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29973c
            java.lang.Object r5 = r9.y(r5)
            android.content.res.Resources r5 = (android.content.res.Resources) r5
            java.util.List<com.apple.android.music.settings2.model.DownloadedMusicViewModel$e> r6 = r3.f49725a
            java.util.Collection r6 = (java.util.Collection) r6
            if (r6 == 0) goto Ld9
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto Ld7
            goto Ld9
        Ld7:
            r6 = 0
            goto Lda
        Ld9:
            r6 = r13
        Lda:
            r7 = r6 ^ 1
            java.util.Set<java.lang.String> r8 = r3.f49727c
            java.util.Collection r8 = (java.util.Collection) r8
            boolean r8 = r8.isEmpty()
            if (r8 != 0) goto Lec
            boolean r8 = r3.f49729e
            if (r8 != 0) goto Lec
            r8 = r13
            goto Led
        Lec:
            r8 = 0
        Led:
            r10 = 525492544(0x1f526140, float:4.4549673E-20)
            r9.P(r10)
            boolean r10 = r9.O(r5)
            boolean r7 = r9.c(r7)
            r7 = r7 | r10
            boolean r3 = r3.f49726b
            boolean r10 = r9.c(r3)
            r7 = r7 | r10
            boolean r10 = r9.c(r8)
            r7 = r7 | r10
            java.lang.Object r10 = r9.A()
            if (r7 != 0) goto L110
            if (r10 != r15) goto L1b2
        L110:
            if (r6 == 0) goto L117
            bi.x r3 = p042bi.x.f36258a
        L114:
            r10 = r3
            goto L1af
        L117:
            java.lang.String r6 = "getString(...)"
            if (r3 != 0) goto L142
            Ba.C$d r16 = new Ba.C$d
            r3 = 2132019198(0x7f1407fe, float:1.9676724E38)
            java.lang.String r3 = r5.getString(r3)
            kotlin.jvm.internal.l.f(r3, r6)
            Ck.C r5 = new Ck.C
            r6 = 5
            r5.<init>(r0, r6)
            r18 = 2131232656(0x7f080790, float:1.8081427E38)
            r22 = 12
            r19 = 0
            r20 = 0
            r17 = r3
            r21 = r5
            r16.<init>(r17, r18, r19, r20, r21, r22)
            java.util.List r3 = Bd.c.l(r16)
            goto L114
        L142:
            Ba.C$d r16 = new Ba.C$d
            r3 = 2132018284(0x7f14046c, float:1.967487E38)
            java.lang.String r3 = r5.getString(r3)
            kotlin.jvm.internal.l.f(r3, r6)
            long r10 = V0.C2558y.f23311i
            V0.y r7 = new V0.y
            r7.<init>(r10)
            Ck.D r10 = new Ck.D
            r11 = 3
            r10.<init>(r0, r11)
            r20 = 0
            r22 = 8
            r18 = 2131231984(0x7f0804f0, float:1.8080064E38)
            r17 = r3
            r19 = r7
            r21 = r10
            r16.<init>(r17, r18, r19, r20, r21, r22)
            r3 = r16
            if (r8 != 0) goto L174
            java.util.List r3 = Bd.c.l(r3)
            goto L114
        L174:
            Ba.C$d r16 = new Ba.C$d
            r7 = 2132019197(0x7f1407fd, float:1.9676722E38)
            java.lang.String r5 = r5.getString(r7)
            kotlin.jvm.internal.l.f(r5, r6)
            com.apple.android.music.settings2.fragment.y r17 = new com.apple.android.music.settings2.fragment.y
            com.apple.android.music.settings2.model.DownloadedMusicViewModel r19 = r0.s1()
            java.lang.String r22 = "deleteSelected()V"
            r23 = 0
            r18 = 0
            java.lang.Class<com.apple.android.music.settings2.model.DownloadedMusicViewModel> r20 = com.apple.android.music.settings2.model.DownloadedMusicViewModel.class
            java.lang.String r21 = "deleteSelected"
            r17.<init>(r18, r19, r20, r21, r22, r23)
            r18 = 2131232319(0x7f08063f, float:1.8080744E38)
            r22 = 12
            r19 = 0
            r20 = 0
            r21 = r17
            r17 = r5
            r16.<init>(r17, r18, r19, r20, r21, r22)
            r5 = r16
            Ba.C$d[] r3 = new Ba.C.d[]{r5, r3}
            java.util.List r3 = p042bi.o.t(r3)
            goto L114
        L1af:
            r9.t(r10)
        L1b2:
            r6 = r10
            java.util.List r6 = (java.util.List) r6
            r9.J()
            r9.J()
            r7 = 0
            r8 = 0
            r0 = r2
            r2 = 0
            r3 = 0
            r5 = 0
            r10 = 0
            r11 = 428(0x1ac, float:6.0E-43)
            r14 = r24
            Sb.C2253o2.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.Object r0 = r12.getValue()
            com.apple.android.music.settings2.model.DownloadedMusicViewModel$c r0 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel.c) r0
            boolean r0 = r0.f49730f
            if (r0 == 0) goto L227
            r0 = -1052272262(0xffffffffc147997a, float:-12.47497)
            r9.P(r0)
            r0 = -1557960480(0xffffffffa32368e0, float:-8.858456E-18)
            r9.P(r0)
            boolean r0 = r9.C(r14)
            java.lang.Object r1 = r9.A()
            if (r0 != 0) goto L1ee
            if (r1 != r15) goto L1ec
            goto L1ee
        L1ec:
            r2 = r14
            goto L200
        L1ee:
            com.apple.android.music.settings2.fragment.DownloadedMusicFragment$a r0 = new com.apple.android.music.settings2.fragment.DownloadedMusicFragment$a
            java.lang.String r5 = "navigateUp()V"
            r6 = 0
            r1 = 0
            java.lang.Class<com.apple.android.music.settings2.fragment.DownloadedMusicFragment> r3 = com.apple.android.music.settings2.fragment.DownloadedMusicFragment.class
            java.lang.String r4 = "navigateUp"
            r2 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r9.t(r0)
            r1 = r0
        L200:
            vi.g r1 = (p445vi.g) r1
            r9.J()
            r0 = r1
            oi.a r0 = (p308oi.a) r0
            com.apple.android.music.settings2.fragment.DownloadedMusicFragment$b r1 = new com.apple.android.music.settings2.fragment.DownloadedMusicFragment$b
            r1.<init>(r2)
            r2 = -1949077186(0xffffffff8bd3713e, float:-8.144463E-32)
            H0.h r1 = H0.i.c(r2, r13, r1, r9)
            H0.h r4 = com.apple.android.music.settings2.fragment.s.f49571a
            H0.h r5 = com.apple.android.music.settings2.fragment.s.f49572b
            r2 = 0
            r3 = 0
            r7 = 221232(0x36030, float:3.10012E-40)
            r8 = 12
            r6 = r9
            com.apple.android.music.ui.modal.C4116p.a(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            r9.J()
            goto L26a
        L227:
            r2 = r14
            java.lang.Object r0 = r12.getValue()
            com.apple.android.music.settings2.model.DownloadedMusicViewModel$c r0 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel.c) r0
            boolean r0 = r0.f49731g
            if (r0 == 0) goto L261
            r0 = -1051630190(0xffffffffc1516592, float:-13.087297)
            r9.P(r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            r1 = -1557934236(0xffffffffa323cf64, float:-8.880164E-18)
            r9.P(r1)
            boolean r1 = r9.C(r2)
            java.lang.Object r3 = r9.A()
            if (r1 != 0) goto L24c
            if (r3 != r15) goto L255
        L24c:
            com.apple.android.music.settings2.fragment.DownloadedMusicFragment$c r3 = new com.apple.android.music.settings2.fragment.DownloadedMusicFragment$c
            r1 = 0
            r3.<init>(r2, r1)
            r9.t(r3)
        L255:
            oi.p r3 = (p308oi.p) r3
            r9.J()
            p506z0.V.g(r0, r3, r9)
            r9.J()
            goto L26a
        L261:
            r0 = -1051295762(0xffffffffc1567fee, float:-13.406233)
            r9.P(r0)
            r9.J()
        L26a:
            r9.J()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a
    public final boolean onBackPressed() {
            r1 = this;
            com.apple.android.music.settings2.model.DownloadedMusicViewModel r0 = r1.s1()
            Qj.x0 r0 = r0.getState()
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.settings2.model.DownloadedMusicViewModel$c r0 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel.c) r0
            boolean r0 = r0.f49726b
            if (r0 == 0) goto L1c
            com.apple.android.music.settings2.model.DownloadedMusicViewModel r1 = r1.s1()
            r0 = 0
            r1.setEditMode(r0)
            r1 = 1
            return r1
        L1c:
            boolean r1 = super.onBackPressed()
            return r1
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
            r0 = this;
            super.onStart()
            com.apple.android.music.settings2.model.DownloadedMusicViewModel r0 = r0.s1()
            r0.refresh()
            return
    }

    public final com.apple.android.music.settings2.model.DownloadedMusicViewModel s1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f49363a
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.settings2.model.DownloadedMusicViewModel r0 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel) r0
            return r0
    }
}
