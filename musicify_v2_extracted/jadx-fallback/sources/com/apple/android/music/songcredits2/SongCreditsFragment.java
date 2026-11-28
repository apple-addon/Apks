package com.apple.android.music.songcredits2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/songcredits2/SongCreditsFragment;", "LYb/i;", "<init>", "()V", "Lcom/apple/android/music/songcredits2/viewmodel/a;", "uiState", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SongCreditsFragment extends Yb.i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f50525d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Zb.f f50526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.lifecycle.d0 f50527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f50528c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.songcredits2.SongCreditsFragment f50529a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f50530b;

        public a(com.apple.android.music.songcredits2.SongCreditsFragment r1, p506z0.InterfaceC7000t0 r2) {
                r0 = this;
                r0.<init>()
                r0.f50529a = r1
                r0.f50530b = r2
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
                if (r15 != r0) goto L1c
                boolean r15 = r6.j()
                if (r15 != 0) goto L17
                goto L1c
            L17:
                r6.I()
                goto Lf9
            L1c:
                int r15 = com.apple.android.music.songcredits2.SongCreditsFragment.f50525d
                z0.t0 r15 = r14.f50530b
                java.lang.Object r15 = r15.getValue()
                r0 = r15
                com.apple.android.music.songcredits2.viewmodel.a r0 = (com.apple.android.music.songcredits2.viewmodel.a) r0
                r15 = -1088766163(0xffffffffbf1abf2d, float:-0.6044796)
                r6.P(r15)
                com.apple.android.music.songcredits2.SongCreditsFragment r9 = r14.f50529a
                boolean r14 = r6.C(r9)
                java.lang.Object r15 = r6.A()
                z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
                if (r14 != 0) goto L3d
                if (r15 != r1) goto L4e
            L3d:
                com.apple.android.music.songcredits2.a r7 = new com.apple.android.music.songcredits2.a
                java.lang.Class<com.apple.android.music.songcredits2.SongCreditsFragment> r10 = com.apple.android.music.songcredits2.SongCreditsFragment.class
                java.lang.String r11 = "onLyricsClicked"
                r8 = 0
                java.lang.String r12 = "onLyricsClicked()V"
                r13 = 0
                r7.<init>(r8, r9, r10, r11, r12, r13)
                r6.t(r7)
                r15 = r7
            L4e:
                vi.g r15 = (p445vi.g) r15
                r6.J()
                oi.a r15 = (p308oi.a) r15
                r14 = -1088764141(0xffffffffbf1ac713, float:-0.60460013)
                r6.P(r14)
                boolean r14 = r6.C(r9)
                java.lang.Object r2 = r6.A()
                if (r14 != 0) goto L67
                if (r2 != r1) goto L78
            L67:
                com.apple.android.music.songcredits2.b r7 = new com.apple.android.music.songcredits2.b
                java.lang.Class<com.apple.android.music.songcredits2.SongCreditsFragment> r10 = com.apple.android.music.songcredits2.SongCreditsFragment.class
                java.lang.String r11 = "onCreditArtistClicked"
                r8 = 2
                java.lang.String r12 = "onCreditArtistClicked(Lcom/apple/android/music/songcredits2/viewmodel/CreditItem$CreditArtist;I)V"
                r13 = 0
                r7.<init>(r8, r9, r10, r11, r12, r13)
                r6.t(r7)
                r2 = r7
            L78:
                vi.g r2 = (p445vi.g) r2
                r6.J()
                oi.p r2 = (p308oi.p) r2
                r14 = -1088761801(0xffffffffbf1ad037, float:-0.6047396)
                r6.P(r14)
                boolean r14 = r6.C(r9)
                java.lang.Object r3 = r6.A()
                if (r14 != 0) goto L91
                if (r3 != r1) goto La2
            L91:
                com.apple.android.music.songcredits2.c r7 = new com.apple.android.music.songcredits2.c
                java.lang.Class<com.apple.android.music.songcredits2.SongCreditsFragment> r10 = com.apple.android.music.songcredits2.SongCreditsFragment.class
                java.lang.String r11 = "onCreditArtistLongClicked"
                r8 = 2
                java.lang.String r12 = "onCreditArtistLongClicked(Lcom/apple/android/music/songcredits2/viewmodel/CreditItem$CreditArtist;I)V"
                r13 = 0
                r7.<init>(r8, r9, r10, r11, r12, r13)
                r6.t(r7)
                r3 = r7
            La2:
                vi.g r3 = (p445vi.g) r3
                r6.J()
                oi.p r3 = (p308oi.p) r3
                r14 = -1088759535(0xffffffffbf1ad911, float:-0.6048747)
                r6.P(r14)
                boolean r14 = r6.C(r9)
                java.lang.Object r4 = r6.A()
                if (r14 != 0) goto Lbb
                if (r4 != r1) goto Lcc
            Lbb:
                com.apple.android.music.songcredits2.d r7 = new com.apple.android.music.songcredits2.d
                java.lang.Class<com.apple.android.music.songcredits2.SongCreditsFragment> r10 = com.apple.android.music.songcredits2.SongCreditsFragment.class
                java.lang.String r11 = "onPlayButtonClicked"
                r8 = 0
                java.lang.String r12 = "onPlayButtonClicked()V"
                r13 = 0
                r7.<init>(r8, r9, r10, r11, r12, r13)
                r6.t(r7)
                r4 = r7
            Lcc:
                vi.g r4 = (p445vi.g) r4
                r6.J()
                oi.a r4 = (p308oi.a) r4
                r14 = -1088757319(0xffffffffbf1ae1b9, float:-0.60500675)
                r6.P(r14)
                boolean r14 = r6.C(r9)
                java.lang.Object r5 = r6.A()
                if (r14 != 0) goto Le5
                if (r5 != r1) goto Lef
            Le5:
                Sb.w1 r5 = new Sb.w1
                r14 = 9
                r5.<init>(r9, r14)
                r6.t(r5)
            Lef:
                oi.a r5 = (p308oi.a) r5
                r6.J()
                r7 = 0
                r1 = r15
                p162hb.q.a(r0, r1, r2, r3, r4, r5, r6, r7)
            Lf9:
                kotlin.Unit r14 = kotlin.Unit.f62964a
                return r14
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.songcredits2.SongCreditsFragment f50531a;

        public b(com.apple.android.music.songcredits2.SongCreditsFragment r1) {
                r0 = this;
                r0.f50531a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.songcredits2.SongCreditsFragment r0 = r0.f50531a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.songcredits2.SongCreditsFragment.b f50532a;

        public c(com.apple.android.music.songcredits2.SongCreditsFragment.b r1) {
                r0 = this;
                r0.f50532a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.songcredits2.SongCreditsFragment$b r0 = r0.f50532a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f50533a;

        public d(p020ai.k r1) {
                r0 = this;
                r0.f50533a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f50533a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f50534a;

        public e(p020ai.k r1) {
                r0 = this;
                r0.f50534a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f50534a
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

    public SongCreditsFragment() {
            r5 = this;
            r5.<init>()
            Zb.f r0 = new Zb.f
            r0.<init>()
            r5.f50526a = r0
            I.q0 r0 = new I.q0
            r1 = 11
            r0.<init>(r5, r1)
            com.apple.android.music.songcredits2.SongCreditsFragment$b r1 = new com.apple.android.music.songcredits2.SongCreditsFragment$b
            r1.<init>(r5)
            ai.m r2 = p020ai.m.NONE
            com.apple.android.music.songcredits2.SongCreditsFragment$c r3 = new com.apple.android.music.songcredits2.SongCreditsFragment$c
            r3.<init>(r1)
            ai.k r1 = p020ai.l.a(r2, r3)
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel> r3 = com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel.class
            vi.d r2 = r2.b(r3)
            com.apple.android.music.songcredits2.SongCreditsFragment$d r3 = new com.apple.android.music.songcredits2.SongCreditsFragment$d
            r3.<init>(r1)
            com.apple.android.music.songcredits2.SongCreditsFragment$e r4 = new com.apple.android.music.songcredits2.SongCreditsFragment$e
            r4.<init>(r1)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r2, r3, r4, r0)
            r5.f50527b = r0
            return
    }

    @Override // Yb.f
    public final void PageContent(p506z0.InterfaceC6988n r3, int r4) {
            r2 = this;
            r4 = -1763639272(0xffffffff96e10018, float:-3.635077E-25)
            r3.P(r4)
            androidx.lifecycle.d0 r4 = r2.f50527b
            java.lang.Object r4 = r4.getValue()
            com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel r4 = (com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel) r4
            Qj.x0 r4 = r4.getSongCreditsUiState()
            z0.t0 r4 = p333q3.b.c(r4, r3)
            r0 = 1509890825(0x59ff1b09, float:8.9757306E15)
            r3.P(r0)
            java.lang.Object r0 = r4.getValue()
            com.apple.android.music.songcredits2.viewmodel.a r0 = (com.apple.android.music.songcredits2.viewmodel.a) r0
            boolean r0 = r0 instanceof com.apple.android.music.songcredits2.viewmodel.a.c
            if (r0 == 0) goto L4c
            r0 = 1509892923(0x59ff233b, float:8.976857E15)
            r3.P(r0)
            boolean r0 = r3.C(r2)
            java.lang.Object r1 = r3.A()
            if (r0 != 0) goto L3a
            z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r0) goto L44
        L3a:
            Fj.m r1 = new Fj.m
            r0 = 12
            r1.<init>(r2, r0)
            r3.t(r1)
        L44:
            oi.a r1 = (p308oi.a) r1
            r3.J()
            r3.D(r1)
        L4c:
            r3.J()
            z0.E1 r0 = Rb.n.f17013h
            Zb.f r1 = r2.f50526a
            z0.P0 r0 = r0.b(r1)
            com.apple.android.music.songcredits2.SongCreditsFragment$a r1 = new com.apple.android.music.songcredits2.SongCreditsFragment$a
            r1.<init>(r2, r4)
            r2 = 1050284888(0x3e9a1358, float:0.30092883)
            r4 = 1
            H0.h r2 = H0.i.c(r2, r4, r1, r3)
            r4 = 56
            p506z0.F.a(r0, r2, r3, r4)
            r3.J()
            return
    }

    @Override // Yb.i
    public final boolean getHasDarkHeader() {
            r0 = this;
            boolean r0 = r0.f50528c
            return r0
    }

    @Override // Yb.i
    public final Zb.g getLockupFactory() {
            r0 = this;
            Zb.f r0 = r0.f50526a
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageId() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f50527b
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel r0 = (com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel) r0
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.getSongCreditsData()
            if (r0 == 0) goto L13
            java.lang.String r0 = r0.getId()
            return r0
        L13:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageType() {
            r0 = this;
            java.lang.String r0 = "Credits"
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
            r0 = this;
            r0 = 2131689473(0x7f0f0001, float:1.9007962E38)
            return r0
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final boolean onOptionsItemSelected(android.view.MenuItem r5) {
            r4 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r5, r0)
            int r0 = r5.getItemId()
            r1 = 2131361921(0x7f0a0081, float:1.8343608E38)
            if (r0 != r1) goto L4b
            androidx.lifecycle.d0 r5 = r4.f50527b
            java.lang.Object r5 = r5.getValue()
            com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel r5 = (com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel) r5
            com.apple.android.music.mediaapi.models.MediaEntity r5 = r5.getSongCreditsData()
            r0 = 1
            if (r5 == 0) goto L4a
            com.apple.android.music.common.t0 r1 = r4.getViewController()
            r2 = 2131363875(0x7f0a0823, float:1.8347571E38)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.ref.WeakReference r3 = new java.lang.ref.WeakReference
            O4.w r4 = E1.M.g(r4)
            r3.<init>(r4)
            kotlin.Pair r4 = new kotlin.Pair
            r4.<init>(r2, r3)
            java.util.Map r4 = p042bi.G.o(r4)
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            java.lang.String r3 = "is_song_credits"
            r2.putBoolean(r3, r0)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            r3 = 0
            r1.E0(r5, r4, r3, r2)
        L4a:
            return r0
        L4b:
            boolean r4 = super.onOptionsItemSelected(r5)
            return r4
    }

    @Override // Yb.i
    public final void setHasDarkHeader(boolean r1) {
            r0 = this;
            r0.f50528c = r1
            return
    }
}
