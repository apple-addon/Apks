package com.apple.android.music.concerts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/concerts/ArtistConcertRoomFragment;", "LYb/i;", "<init>", "()V", "Lcom/apple/android/music/concerts/c;", "uiState", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ArtistConcertRoomFragment extends Yb.i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f42699d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.d0 f42700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Zb.f f42701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.String f42702c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.concerts.ArtistConcertRoomFragment f42703a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f42704b;

        public a(com.apple.android.music.concerts.ArtistConcertRoomFragment r1, p506z0.InterfaceC7000t0 r2) {
                r0 = this;
                r0.<init>()
                r0.f42703a = r1
                r0.f42704b = r2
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
                if (r13 != r14) goto L19
                boolean r13 = r4.j()
                if (r13 != 0) goto L15
                goto L19
            L15:
                r4.I()
                goto L83
            L19:
                int r13 = com.apple.android.music.concerts.ArtistConcertRoomFragment.f42699d
                z0.t0 r13 = r12.f42704b
                java.lang.Object r13 = r13.getValue()
                r0 = r13
                com.apple.android.music.concerts.c r0 = (com.apple.android.music.concerts.c) r0
                r13 = 1075184450(0x40160342, float:2.3439488)
                r4.P(r13)
                com.apple.android.music.concerts.ArtistConcertRoomFragment r7 = r12.f42703a
                boolean r12 = r4.C(r7)
                java.lang.Object r13 = r4.A()
                z0.n$a$a r14 = p506z0.InterfaceC6988n.a.f86081a
                if (r12 != 0) goto L3a
                if (r13 != r14) goto L4b
            L3a:
                com.apple.android.music.concerts.a r5 = new com.apple.android.music.concerts.a
                java.lang.Class<com.apple.android.music.concerts.ArtistConcertRoomFragment> r8 = com.apple.android.music.concerts.ArtistConcertRoomFragment.class
                java.lang.String r9 = "onLockupClicked"
                r6 = 3
                java.lang.String r10 = "onLockupClicked(ILjava/util/List;Landroid/os/Bundle;)V"
                r11 = 0
                r5.<init>(r6, r7, r8, r9, r10, r11)
                r4.t(r5)
                r13 = r5
            L4b:
                vi.g r13 = (p445vi.g) r13
                r4.J()
                r1 = r13
                oi.q r1 = (p308oi.q) r1
                r12 = 1075186406(0x40160ae6, float:2.3444152)
                r4.P(r12)
                boolean r12 = r4.C(r7)
                java.lang.Object r13 = r4.A()
                if (r12 != 0) goto L65
                if (r13 != r14) goto L76
            L65:
                com.apple.android.music.concerts.b r5 = new com.apple.android.music.concerts.b
                java.lang.Class<com.apple.android.music.concerts.ArtistConcertRoomFragment> r8 = com.apple.android.music.concerts.ArtistConcertRoomFragment.class
                java.lang.String r9 = "onLockupLongClicked"
                r6 = 3
                java.lang.String r10 = "onLockupLongClicked(ILjava/util/List;Landroid/os/Bundle;)V"
                r11 = 0
                r5.<init>(r6, r7, r8, r9, r10, r11)
                r4.t(r5)
                r13 = r5
            L76:
                vi.g r13 = (p445vi.g) r13
                r4.J()
                r2 = r13
                oi.q r2 = (p308oi.q) r2
                r5 = 0
                r3 = r7
                p221k8.C5194i.a(r0, r1, r2, r3, r4, r5)
            L83:
                kotlin.Unit r12 = kotlin.Unit.f62964a
                return r12
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.concerts.ArtistConcertRoomFragment f42705a;

        public b(com.apple.android.music.concerts.ArtistConcertRoomFragment r1) {
                r0 = this;
                r0.f42705a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.concerts.ArtistConcertRoomFragment r0 = r0.f42705a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.concerts.ArtistConcertRoomFragment.b f42706a;

        public c(com.apple.android.music.concerts.ArtistConcertRoomFragment.b r1) {
                r0 = this;
                r0.f42706a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.concerts.ArtistConcertRoomFragment$b r0 = r0.f42706a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f42707a;

        public d(p020ai.k r1) {
                r0 = this;
                r0.f42707a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f42707a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f42708a;

        public e(p020ai.k r1) {
                r0 = this;
                r0.f42708a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f42708a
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

    public ArtistConcertRoomFragment() {
            r5 = this;
            r5.<init>()
            O4.u r0 = new O4.u
            r1 = 7
            r0.<init>(r5, r1)
            com.apple.android.music.concerts.ArtistConcertRoomFragment$b r1 = new com.apple.android.music.concerts.ArtistConcertRoomFragment$b
            r1.<init>(r5)
            ai.m r2 = p020ai.m.NONE
            com.apple.android.music.concerts.ArtistConcertRoomFragment$c r3 = new com.apple.android.music.concerts.ArtistConcertRoomFragment$c
            r3.<init>(r1)
            ai.k r1 = p020ai.l.a(r2, r3)
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.concerts.ArtistConcertRoomViewModel> r3 = com.apple.android.music.concerts.ArtistConcertRoomViewModel.class
            vi.d r2 = r2.b(r3)
            com.apple.android.music.concerts.ArtistConcertRoomFragment$d r3 = new com.apple.android.music.concerts.ArtistConcertRoomFragment$d
            r3.<init>(r1)
            com.apple.android.music.concerts.ArtistConcertRoomFragment$e r4 = new com.apple.android.music.concerts.ArtistConcertRoomFragment$e
            r4.<init>(r1)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r2, r3, r4, r0)
            r5.f42700a = r0
            Zb.f r0 = new Zb.f
            r0.<init>()
            r5.f42701b = r0
            return
    }

    @Override // Yb.f
    public final void PageContent(p506z0.InterfaceC6988n r3, int r4) {
            r2 = this;
            r4 = -1003328882(0xffffffffc4326a8e, float:-713.6649)
            r3.P(r4)
            androidx.lifecycle.d0 r4 = r2.f42700a
            java.lang.Object r4 = r4.getValue()
            com.apple.android.music.concerts.ArtistConcertRoomViewModel r4 = (com.apple.android.music.concerts.ArtistConcertRoomViewModel) r4
            Qj.x0 r4 = r4.getUiState()
            z0.t0 r4 = p333q3.b.c(r4, r3)
            z0.E1 r0 = Rb.n.f17013h
            Zb.f r1 = r2.f42701b
            z0.P0 r0 = r0.b(r1)
            com.apple.android.music.concerts.ArtistConcertRoomFragment$a r1 = new com.apple.android.music.concerts.ArtistConcertRoomFragment$a
            r1.<init>(r2, r4)
            r2 = -935051826(0xffffffffc8443dce, float:-200951.22)
            r4 = 1
            H0.h r2 = H0.i.c(r2, r4, r1, r3)
            r4 = 56
            p506z0.F.a(r0, r2, r3, r4)
            r3.J()
            return
    }

    @Override // Yb.i
    public final Zb.g getLockupFactory() {
            r0 = this;
            Zb.f r0 = r0.f42701b
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageId() {
            r3 = this;
            androidx.lifecycle.d0 r3 = r3.f42700a
            java.lang.Object r3 = r3.getValue()
            com.apple.android.music.concerts.ArtistConcertRoomViewModel r3 = (com.apple.android.music.concerts.ArtistConcertRoomViewModel) r3
            Qj.x0 r3 = r3.getUiState()
            java.lang.Object r3 = r3.getValue()
            com.apple.android.music.concerts.c r3 = (com.apple.android.music.concerts.c) r3
            boolean r0 = r3 instanceof com.apple.android.music.concerts.c.C0512c
            java.lang.String r1 = "UpcomingShows_"
            r2 = 0
            if (r0 == 0) goto L29
            com.apple.android.music.concerts.c$c r3 = (com.apple.android.music.concerts.c.C0512c) r3
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r3.f42877a
            java.lang.String r3 = r3.getId()
            if (r3 == 0) goto L28
            java.lang.String r3 = r1.concat(r3)
            return r3
        L28:
            return r2
        L29:
            boolean r0 = r3 instanceof com.apple.android.music.concerts.c.b
            if (r0 == 0) goto L38
            com.apple.android.music.concerts.c$b r3 = (com.apple.android.music.concerts.c.b) r3
            java.lang.String r3 = r3.f42876a
            if (r3 == 0) goto L38
            java.lang.String r3 = r1.concat(r3)
            return r3
        L38:
            return r2
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageType() {
            r0 = this;
            java.lang.String r0 = "SeeAll"
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
            r0 = this;
            r0 = 2131689486(0x7f0f000e, float:1.9007989E38)
            return r0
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
            android.os.Bundle r2 = r1.getArguments()
            if (r2 == 0) goto L10
            java.lang.String r0 = "adamId"
            java.lang.String r2 = r2.getString(r0)
            goto L11
        L10:
            r2 = 0
        L11:
            r1.f42702c = r2
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final boolean onOptionsItemSelected(android.view.MenuItem r3) {
            r2 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r3, r0)
            int r0 = r3.getItemId()
            r1 = 2131364295(0x7f0a09c7, float:1.8348423E38)
            if (r0 != r1) goto L30
            androidx.lifecycle.d0 r3 = r2.f42700a
            java.lang.Object r3 = r3.getValue()
            com.apple.android.music.concerts.ArtistConcertRoomViewModel r3 = (com.apple.android.music.concerts.ArtistConcertRoomViewModel) r3
            java.lang.String r3 = r3.getShareUrl()
            if (r3 == 0) goto L2e
            com.apple.android.music.common.E0 r0 = com.apple.android.music.common.E0.f40437a
            android.content.Context r2 = r2.requireContext()
            java.lang.String r1 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r2, r1)
            r0.getClass()
            r0 = 0
            com.apple.android.music.common.E0.b(r2, r3, r0)
        L2e:
            r2 = 1
            return r2
        L30:
            boolean r2 = super.onOptionsItemSelected(r3)
            return r2
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPrepareOptionsMenu(android.view.Menu r2) {
            r1 = this;
            java.lang.String r0 = "menu"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 2131364295(0x7f0a09c7, float:1.8348423E38)
            android.view.MenuItem r2 = r2.findItem(r0)
            if (r2 == 0) goto L22
            androidx.lifecycle.d0 r1 = r1.f42700a
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.concerts.ArtistConcertRoomViewModel r1 = (com.apple.android.music.concerts.ArtistConcertRoomViewModel) r1
            java.lang.String r1 = r1.getShareUrl()
            if (r1 == 0) goto L1e
            r1 = 1
            goto L1f
        L1e:
            r1 = 0
        L1f:
            r2.setVisible(r1)
        L22:
            return
    }
}
