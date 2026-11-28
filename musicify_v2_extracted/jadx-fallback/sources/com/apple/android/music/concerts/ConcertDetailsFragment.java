package com.apple.android.music.concerts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007²\u0006\f\u0010\u0006\u001a\u00020\u00058\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/concerts/ConcertDetailsFragment;", "LYb/i;", "LN8/r;", "<init>", "()V", "Lcom/apple/android/music/concerts/l;", "uiState", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConcertDetailsFragment extends Yb.i implements N8.r {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f42721g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.d0 f42722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f42723b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.String f42724c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.String f42725d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.lang.String f42726e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Zb.f f42727f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.concerts.ConcertDetailsFragment f42728a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f42729b;

        public a(com.apple.android.music.concerts.ConcertDetailsFragment r1, p506z0.InterfaceC7000t0 r2) {
                r0 = this;
                r0.<init>()
                r0.f42728a = r1
                r0.f42729b = r2
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r26, java.lang.Integer r27) {
                r25 = this;
                r0 = r25
                r12 = r26
                z0.n r12 = (p506z0.InterfaceC6988n) r12
                r1 = r27
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                r1 = r1 & 3
                r2 = 2
                if (r1 != r2) goto L1f
                boolean r1 = r12.j()
                if (r1 != 0) goto L1a
                goto L1f
            L1a:
                r12.I()
                goto L215
            L1f:
                int r1 = com.apple.android.music.concerts.ConcertDetailsFragment.f42721g
                z0.t0 r1 = r0.f42729b
                java.lang.Object r1 = r1.getValue()
                com.apple.android.music.concerts.l r1 = (com.apple.android.music.concerts.l) r1
                com.apple.android.music.concerts.ConcertDetailsFragment r4 = r0.f42728a
                com.apple.android.music.concerts.ConcertDetailsViewModel r0 = r4.t1()
                z0.t0 r0 = r0.getShowTicketSheetState()
                r2 = 1042778258(0x3e278892, float:0.16360691)
                r12.P(r2)
                boolean r2 = r12.C(r4)
                java.lang.Object r3 = r12.A()
                z0.n$a$a r9 = p506z0.InterfaceC6988n.a.f86081a
                if (r2 != 0) goto L47
                if (r3 != r9) goto L58
            L47:
                com.apple.android.music.concerts.d r2 = new com.apple.android.music.concerts.d
                java.lang.Class<com.apple.android.music.concerts.ConcertDetailsFragment> r5 = com.apple.android.music.concerts.ConcertDetailsFragment.class
                java.lang.String r6 = "onLinkClicked"
                r3 = 1
                java.lang.String r7 = "onLinkClicked(Ljava/lang/String;)V"
                r8 = 0
                r2.<init>(r3, r4, r5, r6, r7, r8)
                r12.t(r2)
                r3 = r2
            L58:
                vi.g r3 = (p445vi.g) r3
                r12.J()
                r10 = r3
                oi.l r10 = (p308oi.l) r10
                r2 = 1042780251(0x3e27905b, float:0.16363661)
                r12.P(r2)
                boolean r2 = r12.C(r4)
                java.lang.Object r3 = r12.A()
                if (r2 != 0) goto L72
                if (r3 != r9) goto L83
            L72:
                com.apple.android.music.concerts.e r2 = new com.apple.android.music.concerts.e
                java.lang.Class<com.apple.android.music.concerts.ConcertDetailsFragment> r5 = com.apple.android.music.concerts.ConcertDetailsFragment.class
                java.lang.String r6 = "onAddToCalendarClicked"
                r3 = 5
                java.lang.String r7 = "onAddToCalendarClicked(Ljava/lang/String;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;Ljava/time/ZoneId;Ljava/lang/String;)V"
                r8 = 0
                r2.<init>(r3, r4, r5, r6, r7, r8)
                r12.t(r2)
                r3 = r2
            L83:
                vi.g r3 = (p445vi.g) r3
                r12.J()
                r11 = r3
                oi.s r11 = (p308oi.s) r11
                r2 = 1042782523(0x3e27993b, float:0.16367047)
                r12.P(r2)
                boolean r2 = r12.C(r4)
                java.lang.Object r3 = r12.A()
                if (r2 != 0) goto L9d
                if (r3 != r9) goto Lae
            L9d:
                com.apple.android.music.concerts.f r2 = new com.apple.android.music.concerts.f
                java.lang.Class<com.apple.android.music.concerts.ConcertDetailsFragment> r5 = com.apple.android.music.concerts.ConcertDetailsFragment.class
                java.lang.String r6 = "onVenueLocationClicked"
                r3 = 1
                java.lang.String r7 = "onVenueLocationClicked(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V"
                r8 = 0
                r2.<init>(r3, r4, r5, r6, r7, r8)
                r12.t(r2)
                r3 = r2
            Lae:
                vi.g r3 = (p445vi.g) r3
                r12.J()
                r13 = r3
                oi.l r13 = (p308oi.l) r13
                r2 = 1042784729(0x3e27a1d9, float:0.16370334)
                r12.P(r2)
                boolean r2 = r12.C(r4)
                java.lang.Object r3 = r12.A()
                if (r2 != 0) goto Lc8
                if (r3 != r9) goto Ld9
            Lc8:
                com.apple.android.music.concerts.g r2 = new com.apple.android.music.concerts.g
                java.lang.Class<com.apple.android.music.concerts.ConcertDetailsFragment> r5 = com.apple.android.music.concerts.ConcertDetailsFragment.class
                java.lang.String r6 = "onSetListCardClicked"
                r3 = 1
                java.lang.String r7 = "onSetListCardClicked(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V"
                r8 = 0
                r2.<init>(r3, r4, r5, r6, r7, r8)
                r12.t(r2)
                r3 = r2
            Ld9:
                vi.g r3 = (p445vi.g) r3
                r12.J()
                r14 = r3
                oi.l r14 = (p308oi.l) r14
                r2 = 1042786972(0x3e27aa9c, float:0.16373676)
                r12.P(r2)
                boolean r2 = r12.C(r4)
                java.lang.Object r3 = r12.A()
                if (r2 != 0) goto Lf3
                if (r3 != r9) goto L104
            Lf3:
                com.apple.android.music.concerts.h r2 = new com.apple.android.music.concerts.h
                java.lang.Class<com.apple.android.music.concerts.ConcertDetailsFragment> r5 = com.apple.android.music.concerts.ConcertDetailsFragment.class
                java.lang.String r6 = "onPlayableContentPlayed"
                r3 = 1
                java.lang.String r7 = "onPlayableContentPlayed(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V"
                r8 = 0
                r2.<init>(r3, r4, r5, r6, r7, r8)
                r12.t(r2)
                r3 = r2
            L104:
                vi.g r3 = (p445vi.g) r3
                r12.J()
                r15 = r3
                oi.l r15 = (p308oi.l) r15
                r2 = 1042789044(0x3e27b2b4, float:0.16376764)
                r12.P(r2)
                boolean r2 = r12.C(r4)
                java.lang.Object r3 = r12.A()
                if (r2 != 0) goto L11e
                if (r3 != r9) goto L12f
            L11e:
                com.apple.android.music.concerts.i r2 = new com.apple.android.music.concerts.i
                java.lang.Class<com.apple.android.music.concerts.ConcertDetailsFragment> r5 = com.apple.android.music.concerts.ConcertDetailsFragment.class
                java.lang.String r6 = "onHeaderClicked"
                r3 = 2
                java.lang.String r7 = "onHeaderClicked(Ljava/lang/String;Ljava/lang/String;)V"
                r8 = 0
                r2.<init>(r3, r4, r5, r6, r7, r8)
                r12.t(r2)
                r3 = r2
            L12f:
                vi.g r3 = (p445vi.g) r3
                r12.J()
                r16 = r3
                oi.p r16 = (p308oi.p) r16
                r2 = 1042790868(0x3e27b9d4, float:0.16379482)
                r12.P(r2)
                boolean r2 = r12.C(r4)
                java.lang.Object r3 = r12.A()
                if (r2 != 0) goto L14a
                if (r3 != r9) goto L15b
            L14a:
                com.apple.android.music.concerts.j r2 = new com.apple.android.music.concerts.j
                java.lang.Class<com.apple.android.music.concerts.ConcertDetailsFragment> r5 = com.apple.android.music.concerts.ConcertDetailsFragment.class
                java.lang.String r6 = "onLockupClicked"
                r3 = 3
                java.lang.String r7 = "onLockupClicked(ILjava/util/List;Landroid/os/Bundle;)V"
                r8 = 0
                r2.<init>(r3, r4, r5, r6, r7, r8)
                r12.t(r2)
                r3 = r2
            L15b:
                vi.g r3 = (p445vi.g) r3
                r12.J()
                r17 = r3
                oi.q r17 = (p308oi.q) r17
                r2 = 1042792824(0x3e27c178, float:0.16382396)
                r12.P(r2)
                boolean r2 = r12.C(r4)
                java.lang.Object r3 = r12.A()
                if (r2 != 0) goto L176
                if (r3 != r9) goto L187
            L176:
                com.apple.android.music.concerts.k r2 = new com.apple.android.music.concerts.k
                java.lang.Class<com.apple.android.music.concerts.ConcertDetailsFragment> r5 = com.apple.android.music.concerts.ConcertDetailsFragment.class
                java.lang.String r6 = "onLockupLongClicked"
                r3 = 3
                java.lang.String r7 = "onLockupLongClicked(ILjava/util/List;Landroid/os/Bundle;)V"
                r8 = 0
                r2.<init>(r3, r4, r5, r6, r7, r8)
                r12.t(r2)
                r3 = r2
            L187:
                vi.g r3 = (p445vi.g) r3
                r12.J()
                oi.q r3 = (p308oi.q) r3
                r2 = 2018654853(0x78523a85, float:1.705577E34)
                r12.P(r2)
                z0.J r2 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29973c
                java.lang.Object r2 = r12.y(r2)
                android.content.res.Resources r2 = (android.content.res.Resources) r2
                r5 = 704985757(0x2a053a9d, float:1.1833109E-13)
                r12.P(r5)
                boolean r5 = r12.O(r2)
                java.lang.Object r6 = r12.A()
                if (r5 != 0) goto L1ae
                if (r6 != r9) goto L1da
            L1ae:
                Ba.C$d r18 = new Ba.C$d
                r5 = 2132019620(0x7f1409a4, float:1.967758E38)
                java.lang.String r2 = r2.getString(r5)
                java.lang.String r5 = "getString(...)"
                kotlin.jvm.internal.l.f(r2, r5)
                F7.m r5 = new F7.m
                r6 = 11
                r5.<init>(r4, r6)
                r20 = 2131231957(0x7f0804d5, float:1.808001E38)
                r24 = 12
                r21 = 0
                r22 = 0
                r19 = r2
                r23 = r5
                r18.<init>(r19, r20, r21, r22, r23, r24)
                java.util.List r6 = Bd.c.l(r18)
                r12.t(r6)
            L1da:
                java.util.List r6 = (java.util.List) r6
                r12.J()
                r12.J()
                r2 = 1042796960(0x3e27d1a0, float:0.1638856)
                r12.P(r2)
                boolean r2 = r12.C(r4)
                java.lang.Object r5 = r12.A()
                if (r2 != 0) goto L1f4
                if (r5 != r9) goto L1fd
            L1f4:
                F7.n r5 = new F7.n
                r2 = 7
                r5.<init>(r4, r2)
                r12.t(r5)
            L1fd:
                oi.a r5 = (p308oi.a) r5
                r12.J()
                r4 = r13
                r13 = 0
                r2 = r1
                r1 = r0
                r0 = r2
                r9 = r3
                r2 = r10
                r3 = r11
                r7 = r16
                r8 = r17
                r11 = r5
                r10 = r6
                r5 = r14
                r6 = r15
                p221k8.X.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            L215:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.concerts.ConcertDetailsFragment f42730a;

        public b(com.apple.android.music.concerts.ConcertDetailsFragment r1) {
                r0 = this;
                r0.f42730a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.concerts.ConcertDetailsFragment r0 = r0.f42730a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.concerts.ConcertDetailsFragment.b f42731a;

        public c(com.apple.android.music.concerts.ConcertDetailsFragment.b r1) {
                r0 = this;
                r0.f42731a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.concerts.ConcertDetailsFragment$b r0 = r0.f42731a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f42732a;

        public d(p020ai.k r1) {
                r0 = this;
                r0.f42732a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f42732a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f42733a;

        public e(p020ai.k r1) {
                r0 = this;
                r0.f42733a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f42733a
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

    public ConcertDetailsFragment() {
            r5 = this;
            r5.<init>()
            F7.l r0 = new F7.l
            r1 = 11
            r0.<init>(r5, r1)
            com.apple.android.music.concerts.ConcertDetailsFragment$b r1 = new com.apple.android.music.concerts.ConcertDetailsFragment$b
            r1.<init>(r5)
            ai.m r2 = p020ai.m.NONE
            com.apple.android.music.concerts.ConcertDetailsFragment$c r3 = new com.apple.android.music.concerts.ConcertDetailsFragment$c
            r3.<init>(r1)
            ai.k r1 = p020ai.l.a(r2, r3)
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.concerts.ConcertDetailsViewModel> r3 = com.apple.android.music.concerts.ConcertDetailsViewModel.class
            vi.d r2 = r2.b(r3)
            com.apple.android.music.concerts.ConcertDetailsFragment$d r3 = new com.apple.android.music.concerts.ConcertDetailsFragment$d
            r3.<init>(r1)
            com.apple.android.music.concerts.ConcertDetailsFragment$e r4 = new com.apple.android.music.concerts.ConcertDetailsFragment$e
            r4.<init>(r1)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r2, r3, r4, r0)
            r5.f42722a = r0
            r0 = 1
            r5.f42723b = r0
            Zb.f r0 = new Zb.f
            r0.<init>()
            r5.f42727f = r0
            return
    }

    @Override // N8.r
    public final java.lang.String F0() {
            r0 = this;
            java.lang.String r0 = r0.f42726e
            return r0
    }

    @Override // Yb.f
    public final void PageContent(p506z0.InterfaceC6988n r3, int r4) {
            r2 = this;
            r4 = -120194222(0xfffffffff8d5fb52, float:-3.472052E34)
            r3.P(r4)
            com.apple.android.music.concerts.ConcertDetailsViewModel r4 = r2.t1()
            Qj.x0 r4 = r4.getConcertDetailsUiState()
            z0.t0 r4 = p333q3.b.c(r4, r3)
            z0.E1 r0 = Rb.n.f17013h
            Zb.f r1 = r2.f42727f
            z0.P0 r0 = r0.b(r1)
            com.apple.android.music.concerts.ConcertDetailsFragment$a r1 = new com.apple.android.music.concerts.ConcertDetailsFragment$a
            r1.<init>(r2, r4)
            r2 = -1768472942(0xffffffff96973e92, float:-2.4434853E-25)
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
            boolean r0 = r0.f42723b
            return r0
    }

    @Override // Yb.i
    public final Zb.g getLockupFactory() {
            r0 = this;
            Zb.f r0 = r0.f42727f
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageId() {
            r1 = this;
            com.apple.android.music.concerts.ConcertDetailsViewModel r0 = r1.t1()
            Qj.x0 r0 = r0.getConcertDetailsUiState()
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.concerts.l r0 = (com.apple.android.music.concerts.l) r0
            com.apple.android.music.concerts.ConcertDetailsViewModel r1 = r1.t1()
            z0.t0 r1 = r1.getShowTicketSheetState()
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L25
            java.lang.String r1 = "GetTickets"
            return r1
        L25:
            boolean r1 = r0 instanceof com.apple.android.music.concerts.l.c
            if (r1 == 0) goto L32
            com.apple.android.music.concerts.l$c r0 = (com.apple.android.music.concerts.l.c) r0
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r0.f42884e
            java.lang.String r1 = r1.getId()
            return r1
        L32:
            boolean r1 = r0 instanceof com.apple.android.music.concerts.l.b
            if (r1 == 0) goto L3b
            com.apple.android.music.concerts.l$b r0 = (com.apple.android.music.concerts.l.b) r0
            java.lang.String r1 = r0.f42879a
            return r1
        L3b:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageType() {
            r0 = this;
            java.lang.String r0 = "ConcertDetails"
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
            r0 = this;
            r0 = 2131689485(0x7f0f000d, float:1.9007987E38)
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final boolean isMetricImpressionEnabled() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a
    public final boolean onBackPressed() {
            r7 = this;
            android.content.Context r0 = r7.requireContext()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            r5 = 0
            r6 = 0
            java.lang.String r3 = "Back"
            r4 = 0
            com.apple.android.music.metrics.b.t(r0, r1, r2, r3, r4, r5, r6)
            boolean r7 = super.onBackPressed()
            return r7
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r3) {
            r2 = this;
            super.onCreate(r3)
            android.os.Bundle r3 = r2.getArguments()
            r0 = 0
            if (r3 == 0) goto L11
            java.lang.String r1 = "adamId"
            java.lang.String r3 = r3.getString(r1)
            goto L12
        L11:
            r3 = r0
        L12:
            r2.f42724c = r3
            android.os.Bundle r3 = r2.getArguments()
            if (r3 == 0) goto L21
            java.lang.String r1 = "artist"
            java.lang.String r3 = r3.getString(r1)
            goto L22
        L21:
            r3 = r0
        L22:
            r2.f42725d = r3
            android.os.Bundle r3 = r2.getArguments()
            if (r3 == 0) goto L30
            java.lang.String r0 = "intent_key_recommendation_id"
            java.lang.String r0 = r3.getString(r0)
        L30:
            r2.f42726e = r0
            return
    }

    @Override // Yb.f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r2, android.view.ViewGroup r3, android.os.Bundle r4) {
            r1 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "concert_detail"
            r1.pushPlayActivityFeatureName(r0)
            android.view.View r1 = super.onCreateView(r2, r3, r4)
            return r1
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final boolean onOptionsItemSelected(android.view.MenuItem r5) {
            r4 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r5, r0)
            int r0 = r5.getItemId()
            r1 = 2131361921(0x7f0a0081, float:1.8343608E38)
            r2 = 1
            if (r0 == r1) goto L45
            r1 = 2131364295(0x7f0a09c7, float:1.8348423E38)
            if (r0 == r1) goto L19
            boolean r4 = super.onOptionsItemSelected(r5)
            return r4
        L19:
            com.apple.android.music.concerts.ConcertDetailsViewModel r5 = r4.t1()
            Qj.x0 r5 = r5.getConcertDetailsUiState()
            java.lang.Object r5 = r5.getValue()
            com.apple.android.music.concerts.l r5 = (com.apple.android.music.concerts.l) r5
            boolean r0 = r5 instanceof com.apple.android.music.concerts.l.c
            if (r0 == 0) goto L71
            com.apple.android.music.concerts.l$c r5 = (com.apple.android.music.concerts.l.c) r5
            java.lang.String r0 = r5.l
            if (r0 == 0) goto L71
            com.apple.android.music.common.E0 r1 = com.apple.android.music.common.E0.f40437a
            android.content.Context r4 = r4.requireContext()
            java.lang.String r3 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r4, r3)
            r1.getClass()
            java.lang.String r5 = r5.f42890k
            com.apple.android.music.common.E0.b(r4, r0, r5)
            return r2
        L45:
            com.apple.android.music.concerts.ConcertDetailsViewModel r5 = r4.t1()
            com.apple.android.music.mediaapi.models.MediaEntity r5 = r5.getConcertData()
            if (r5 == 0) goto L71
            com.apple.android.music.common.t0 r0 = r4.getViewController()
            r1 = 2131363875(0x7f0a0823, float:1.8347571E38)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.ref.WeakReference r3 = new java.lang.ref.WeakReference
            O4.w r4 = E1.M.g(r4)
            r3.<init>(r4)
            kotlin.Pair r4 = new kotlin.Pair
            r4.<init>(r1, r3)
            java.util.Map r4 = p042bi.G.o(r4)
            r1 = 0
            r3 = 0
            r0.E0(r5, r4, r1, r3)
        L71:
            return r2
    }

    @Override // Yb.i
    public final void setHasDarkHeader(boolean r1) {
            r0 = this;
            r0.f42723b = r1
            return
    }

    public final com.apple.android.music.concerts.ConcertDetailsViewModel t1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f42722a
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.concerts.ConcertDetailsViewModel r0 = (com.apple.android.music.concerts.ConcertDetailsViewModel) r0
            return r0
    }
}
