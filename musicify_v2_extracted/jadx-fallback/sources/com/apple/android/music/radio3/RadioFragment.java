package com.apple.android.music.radio3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007²\u0006\f\u0010\u0006\u001a\u00020\u00058\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/radio3/RadioFragment;", "LYb/i;", "LN8/r;", "<init>", "()V", "Lcom/apple/android/music/radio3/g;", "radioUiState", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RadioFragment extends Yb.i implements N8.r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f48273c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.d0 f48274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p020ai.t f48275b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.radio3.RadioFragment f48276a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f48277b;

        public a(com.apple.android.music.radio3.RadioFragment r1, p506z0.InterfaceC7000t0 r2) {
                r0 = this;
                r0.<init>()
                r0.f48276a = r1
                r0.f48277b = r2
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r17, java.lang.Integer r18) {
                r16 = this;
                r0 = r16
                r7 = r17
                z0.n r7 = (p506z0.InterfaceC6988n) r7
                r1 = r18
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                r1 = r1 & 3
                r2 = 2
                if (r1 != r2) goto L1f
                boolean r1 = r7.j()
                if (r1 != 0) goto L1a
                goto L1f
            L1a:
                r7.I()
                goto L105
            L1f:
                int r1 = com.apple.android.music.radio3.RadioFragment.f48273c
                z0.t0 r1 = r0.f48277b
                java.lang.Object r1 = r1.getValue()
                com.apple.android.music.radio3.g r1 = (com.apple.android.music.radio3.g) r1
                r2 = -647034318(0xffffffffd96f0a32, float:-4.205233E15)
                r7.P(r2)
                com.apple.android.music.radio3.RadioFragment r10 = r0.f48276a
                boolean r0 = r7.C(r10)
                java.lang.Object r2 = r7.A()
                z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
                if (r0 != 0) goto L3f
                if (r2 != r3) goto L50
            L3f:
                com.apple.android.music.radio3.a r8 = new com.apple.android.music.radio3.a
                java.lang.Class<com.apple.android.music.radio3.RadioFragment> r11 = com.apple.android.music.radio3.RadioFragment.class
                java.lang.String r12 = "onUpSellButtonClick"
                r9 = 0
                java.lang.String r13 = "onUpSellButtonClick()V"
                r14 = 0
                r8.<init>(r9, r10, r11, r12, r13, r14)
                r7.t(r8)
                r2 = r8
            L50:
                vi.g r2 = (p445vi.g) r2
                r7.J()
                oi.a r2 = (p308oi.a) r2
                r0 = -647032370(0xffffffffd96f11ce, float:-4.205756E15)
                r7.P(r0)
                boolean r0 = r7.C(r10)
                java.lang.Object r4 = r7.A()
                if (r0 != 0) goto L69
                if (r4 != r3) goto L7a
            L69:
                com.apple.android.music.radio3.b r8 = new com.apple.android.music.radio3.b
                java.lang.Class<com.apple.android.music.radio3.RadioFragment> r11 = com.apple.android.music.radio3.RadioFragment.class
                java.lang.String r12 = "onHeaderClicked"
                r9 = 2
                java.lang.String r13 = "onHeaderClicked(Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)V"
                r14 = 0
                r8.<init>(r9, r10, r11, r12, r13, r14)
                r7.t(r8)
                r4 = r8
            L7a:
                vi.g r4 = (p445vi.g) r4
                r7.J()
                oi.p r4 = (p308oi.p) r4
                r0 = -647030546(0xffffffffd96f18ee, float:-4.2062456E15)
                r7.P(r0)
                boolean r0 = r7.C(r10)
                java.lang.Object r5 = r7.A()
                if (r0 != 0) goto L93
                if (r5 != r3) goto La4
            L93:
                com.apple.android.music.radio3.c r8 = new com.apple.android.music.radio3.c
                java.lang.Class<com.apple.android.music.radio3.RadioFragment> r11 = com.apple.android.music.radio3.RadioFragment.class
                java.lang.String r12 = "onLockupClicked"
                r9 = 3
                java.lang.String r13 = "onLockupClicked(ILjava/util/List;Landroid/os/Bundle;)V"
                r14 = 0
                r8.<init>(r9, r10, r11, r12, r13, r14)
                r7.t(r8)
                r5 = r8
            La4:
                vi.g r5 = (p445vi.g) r5
                r7.J()
                oi.q r5 = (p308oi.q) r5
                r0 = -647028590(0xffffffffd96f2092, float:-4.2067707E15)
                r7.P(r0)
                boolean r0 = r7.C(r10)
                java.lang.Object r6 = r7.A()
                if (r0 != 0) goto Lbd
                if (r6 != r3) goto Lce
            Lbd:
                com.apple.android.music.radio3.d r8 = new com.apple.android.music.radio3.d
                java.lang.Class<com.apple.android.music.radio3.RadioFragment> r11 = com.apple.android.music.radio3.RadioFragment.class
                java.lang.String r12 = "onLockupLongClicked"
                r9 = 3
                java.lang.String r13 = "onLockupLongClicked(ILjava/util/List;Landroid/os/Bundle;)V"
                r14 = 0
                r8.<init>(r9, r10, r11, r12, r13, r14)
                r7.t(r8)
                r6 = r8
            Lce:
                vi.g r6 = (p445vi.g) r6
                r7.J()
                oi.q r6 = (p308oi.q) r6
                r0 = -647026445(0xffffffffd96f28f3, float:-4.2073465E15)
                r7.P(r0)
                boolean r0 = r7.C(r10)
                java.lang.Object r8 = r7.A()
                if (r0 != 0) goto Le7
                if (r8 != r3) goto Lf0
            Le7:
                b7.a r8 = new b7.a
                r0 = 7
                r8.<init>(r10, r0)
                r7.t(r8)
            Lf0:
                oi.a r8 = (p308oi.a) r8
                r7.J()
                Zb.g r0 = r10.getMixedContentLockupFactory()
                r3 = r5
                r5 = r8
                r8 = 0
                r15 = r6
                r6 = r0
                r0 = r1
                r1 = r2
                r2 = r4
                r4 = r15
                com.apple.android.music.radio3.f.a(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            L105:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.radio3.RadioFragment f48278a;

        public b(com.apple.android.music.radio3.RadioFragment r1) {
                r0 = this;
                r0.f48278a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.radio3.RadioFragment r0 = r0.f48278a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.radio3.RadioFragment f48279a;

        public c(com.apple.android.music.radio3.RadioFragment r1) {
                r0 = this;
                r0.f48279a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.radio3.RadioFragment r0 = r0.f48279a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.radio3.RadioFragment f48280a;

        public d(com.apple.android.music.radio3.RadioFragment r1) {
                r0 = this;
                r0.f48280a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.radio3.RadioFragment r1 = r1.f48280a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    public RadioFragment() {
            r4 = this;
            r4.<init>()
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.radio3.RadioViewModel> r1 = com.apple.android.music.radio3.RadioViewModel.class
            vi.d r0 = r0.b(r1)
            com.apple.android.music.radio3.RadioFragment$b r1 = new com.apple.android.music.radio3.RadioFragment$b
            r1.<init>(r4)
            com.apple.android.music.radio3.RadioFragment$c r2 = new com.apple.android.music.radio3.RadioFragment$c
            r2.<init>(r4)
            com.apple.android.music.radio3.RadioFragment$d r3 = new com.apple.android.music.radio3.RadioFragment$d
            r3.<init>(r4)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r4, r0, r1, r2, r3)
            r4.f48274a = r0
            Ck.e0 r0 = new Ck.e0
            r1 = 12
            r0.<init>(r4, r1)
            ai.t r0 = p020ai.l.b(r0)
            r4.f48275b = r0
            return
    }

    @Override // N8.r
    public final java.lang.String F0() {
            r0 = this;
            com.apple.android.music.radio3.RadioViewModel r0 = r0.t1()
            java.lang.String r0 = r0.getPageRecoId()
            return r0
    }

    @Override // Yb.f
    public final void PageContent(p506z0.InterfaceC6988n r3, int r4) {
            r2 = this;
            r4 = 674125591(0x282e5717, float:9.677825E-15)
            r3.P(r4)
            com.apple.android.music.radio3.RadioViewModel r4 = r2.t1()
            Qj.x0 r4 = r4.getRadioUiStateFlow()
            z0.t0 r4 = p333q3.b.c(r4, r3)
            java.lang.Object r0 = r4.getValue()
            com.apple.android.music.radio3.g r0 = (com.apple.android.music.radio3.g) r0
            r0.toString()
            z0.E1 r0 = Rb.n.f17013h
            Zb.g r1 = r2.getLockupFactory()
            z0.P0 r0 = r0.b(r1)
            com.apple.android.music.radio3.RadioFragment$a r1 = new com.apple.android.music.radio3.RadioFragment$a
            r1.<init>(r2, r4)
            r2 = 1078049367(0x4041ba57, float:3.0269983)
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
            ai.t r0 = r0.f48275b
            java.lang.Object r0 = r0.getValue()
            Zb.g r0 = (Zb.g) r0
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageContext() {
            r0 = this;
            java.lang.String r0 = "Radio"
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.util.HashMap<java.lang.String, java.lang.Object> getMetricPageDetails() {
            r3 = this;
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.util.HashMap r3 = super.getMetricPageDetails()
            if (r3 == 0) goto Lc
            goto Ld
        Lc:
            r3 = 0
        Ld:
            if (r3 == 0) goto L41
            java.util.Set r3 = r3.entrySet()
            java.util.Iterator r3 = r3.iterator()
        L17:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L41
            java.lang.Object r1 = r3.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            if (r2 == 0) goto L17
            java.lang.Object r2 = r1.getKey()
            java.lang.Object r1 = r1.getValue()
            if (r2 == 0) goto L17
            if (r1 == 0) goto L17
            java.lang.String r2 = r2.toString()
            java.lang.String r1 = r1.toString()
            r0.put(r2, r1)
            goto L17
        L41:
            java.lang.String r3 = "grouping"
            java.lang.String r1 = "Radio"
            r0.put(r3, r1)
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageId() {
            r0 = this;
            com.apple.android.music.radio3.RadioViewModel r0 = r0.t1()
            java.lang.String r0 = r0.getPageId()
            if (r0 != 0) goto Lc
            java.lang.String r0 = "MusicBrowseNavigation"
        Lc:
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageType() {
            r0 = this;
            java.lang.String r0 = "Genre"
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageUrl() {
            r0 = this;
            java.lang.String r0 = r0.getPageUrl()
            if (r0 != 0) goto L8
            java.lang.String r0 = ""
        L8:
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
            r0 = this;
            r0 = 2131689483(0x7f0f000b, float:1.9007983E38)
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final java.lang.String getPageUrl() {
            r3 = this;
            com.apple.android.music.storeapi.model.BagConfig r0 = H.C1151a.b()
            if (r0 == 0) goto Lc
            java.lang.String r0 = r0.getMediaApiDefaultDomain()
            if (r0 != 0) goto Le
        Lc:
            java.lang.String r0 = "amp-api.music.apple.com"
        Le:
            com.apple.android.music.radio3.RadioViewModel r3 = r3.t1()
            java.lang.String r3 = r3.getRootUrl()
            if (r3 == 0) goto L34
            android.net.Uri$Builder r1 = new android.net.Uri$Builder
            r1.<init>()
            java.lang.String r2 = "https"
            android.net.Uri$Builder r1 = r1.scheme(r2)
            android.net.Uri$Builder r0 = r1.authority(r0)
            android.net.Uri$Builder r3 = r0.path(r3)
            android.net.Uri r3 = r3.build()
            java.lang.String r3 = r3.toString()
            return r3
        L34:
            r3 = 0
            return r3
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final boolean isMetricImpressionEnabled() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p182ia.a.InterfaceC0705a
    public final void onBrowserConnected(J4.C1483x r4) {
            r3 = this;
            java.lang.String r0 = "mediaBrowser"
            kotlin.jvm.internal.l.g(r4, r0)
            android.os.Bundle r4 = r3.getArguments()
            if (r4 != 0) goto Lc
            goto L4a
        Lc:
            java.util.Set r0 = r4.keySet()
            java.util.Iterator r0 = r0.iterator()
        L14:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L28
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r1 = r4.get(r1)
            java.util.Objects.toString(r1)
            goto L14
        L28:
            java.lang.String r0 = "intent_key_play_content_url"
            java.lang.String r1 = r4.getString(r0)
            if (r1 == 0) goto L4a
            com.apple.android.music.radio3.RadioViewModel r2 = r3.t1()
            boolean r2 = r2.shouldUseDirectPlay(r1)
            if (r2 == 0) goto L46
            android.content.Context r3 = r3.requireContext()
            java.lang.String r2 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r3, r2)
            com.apple.android.music.player.L0.J(r3, r1)
        L46:
            r3 = 0
            r4.putString(r0, r3)
        L4a:
            return
    }

    @Override // Yb.f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r2, android.view.ViewGroup r3, android.os.Bundle r4) {
            r1 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "radio"
            r1.setPlayActivityFeatureName(r0)
            android.view.View r1 = super.onCreateView(r2, r3, r4)
            return r1
    }

    @Override // Yb.i
    public final void onLockupClicked(int r11, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r12, android.os.Bundle r13) {
            r10 = this;
            java.lang.String r0 = "entities"
            kotlin.jvm.internal.l.g(r12, r0)
            java.lang.Object r0 = r12.get(r11)
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            if (r13 == 0) goto Ld2
            java.lang.String r1 = "key_parent_fc_kind"
            int r1 = r13.getInt(r1)
            r2 = 488(0x1e8, float:6.84E-43)
            if (r1 != r2) goto Ld2
            java.util.Map r1 = r0.getRelationships()
            r2 = 0
            if (r1 == 0) goto L76
            java.lang.String r3 = "events"
            java.lang.Object r1 = r1.get(r3)
            com.apple.android.music.mediaapi.models.internals.Relationship r1 = (com.apple.android.music.mediaapi.models.internals.Relationship) r1
            if (r1 == 0) goto L76
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r1.getEntities()
            if (r1 == 0) goto L76
            int r3 = r1.length
            r4 = 0
        L30:
            if (r4 >= r3) goto L76
            r5 = r1[r4]
            com.apple.android.music.mediaapi.models.internals.Attributes r6 = r5.getAttributes()
            if (r6 == 0) goto L45
            java.lang.String r6 = r6.getStartTime()
            if (r6 == 0) goto L45
            java.time.Instant r6 = java.time.Instant.parse(r6)
            goto L46
        L45:
            r6 = r2
        L46:
            com.apple.android.music.mediaapi.models.internals.Attributes r7 = r5.getAttributes()
            if (r7 == 0) goto L57
            java.lang.String r7 = r7.getEndTime()
            if (r7 == 0) goto L57
            java.time.Instant r7 = java.time.Instant.parse(r7)
            goto L58
        L57:
            r7 = r2
        L58:
            java.time.Instant r8 = java.time.Instant.now()
            if (r6 == 0) goto L73
            if (r7 == 0) goto L73
            boolean r9 = r8.equals(r6)
            if (r9 != 0) goto L77
            boolean r6 = r8.isAfter(r6)
            if (r6 == 0) goto L73
            boolean r6 = r8.isBefore(r7)
            if (r6 == 0) goto L73
            goto L77
        L73:
            int r4 = r4 + 1
            goto L30
        L76:
            r5 = r2
        L77:
            boolean r1 = r5 instanceof com.apple.android.music.mediaapi.models.StationEvent
            if (r1 == 0) goto L7e
            com.apple.android.music.mediaapi.models.StationEvent r5 = (com.apple.android.music.mediaapi.models.StationEvent) r5
            goto L7f
        L7e:
            r5 = r2
        L7f:
            if (r5 == 0) goto L9e
            java.util.Map r1 = r5.getRelationships()
            if (r1 == 0) goto L9e
            java.lang.String r3 = "curator"
            java.lang.Object r1 = r1.get(r3)
            com.apple.android.music.mediaapi.models.internals.Relationship r1 = (com.apple.android.music.mediaapi.models.internals.Relationship) r1
            if (r1 == 0) goto L9e
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r1.getEntities()
            if (r1 == 0) goto L9e
            java.lang.Object r1 = p042bi.n.S(r1)
            r2 = r1
            com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
        L9e:
            if (r2 == 0) goto Ld2
            java.lang.String r0 = r0.getType()
            if (r0 == 0) goto Ld2
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>()
            java.lang.String r0 = "adamId"
            java.lang.String r1 = r2.getId()
            r5.putString(r0, r1)
            java.lang.String r0 = "url"
            java.lang.String r1 = r2.getUrl()
            r5.putString(r0, r1)
            java.lang.String r0 = "intent_key_content_type"
            r1 = 12
            r5.putInt(r0, r1)
            O4.w r3 = E1.M.g(r10)
            r6 = 0
            r7 = 0
            r4 = 2131362508(0x7f0a02cc, float:1.8344799E38)
            r8 = 12
            M9.p.p(r3, r4, r5, r6, r7, r8)
        Ld2:
            super.onLockupClicked(r11, r12, r13)
            return
    }

    @Override // Yb.i
    public final void onLockupLongClicked(int r10, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r11, android.os.Bundle r12) {
            r9 = this;
            java.lang.String r0 = "entities"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.Object r11 = r11.get(r10)
            com.apple.android.music.mediaapi.models.MediaEntity r11 = (com.apple.android.music.mediaapi.models.MediaEntity) r11
            java.util.Map r0 = r11.getRelationships()
            r1 = 0
            r2 = 0
            if (r0 == 0) goto L5e
            java.lang.String r3 = "events"
            java.lang.Object r0 = r0.get(r3)
            com.apple.android.music.mediaapi.models.internals.Relationship r0 = (com.apple.android.music.mediaapi.models.internals.Relationship) r0
            if (r0 == 0) goto L5e
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r0.getEntities()
            if (r0 == 0) goto L5e
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            int r4 = r0.length
            r5 = r2
        L2a:
            if (r5 >= r4) goto L55
            r6 = r0[r5]
            com.apple.android.music.mediaapi.models.internals.Attributes r7 = r6.getAttributes()
            if (r7 == 0) goto L4c
            java.lang.String r7 = r7.getEndTime()
            if (r7 == 0) goto L4c
            java.time.Instant r7 = java.time.Instant.parse(r7)     // Catch: java.lang.Exception -> L3f
            goto L40
        L3f:
            r7 = r1
        L40:
            if (r7 != 0) goto L43
            goto L4c
        L43:
            java.time.Instant r8 = java.time.Instant.now()
            boolean r7 = r8.isBefore(r7)
            goto L4d
        L4c:
            r7 = r2
        L4d:
            if (r7 == 0) goto L52
            r3.add(r6)
        L52:
            int r5 = r5 + 1
            goto L2a
        L55:
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = new com.apple.android.music.mediaapi.models.MediaEntity[r2]
            java.lang.Object[] r0 = r3.toArray(r0)
            r1 = r0
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r1
        L5e:
            if (r1 == 0) goto L6b
            int r0 = r1.length
            r3 = 1
            if (r0 != 0) goto L66
            r0 = r3
            goto L67
        L66:
            r0 = r2
        L67:
            r0 = r0 ^ r3
            if (r0 != r3) goto L6b
            r2 = r3
        L6b:
            if (r2 == 0) goto L88
            android.os.Bundle r0 = new android.os.Bundle
            if (r12 != 0) goto L76
            android.os.Bundle r12 = new android.os.Bundle
            r12.<init>()
        L76:
            r0.<init>(r12)
            java.lang.String r12 = "key_multiply_radio_upcoming_shows"
            r0.putSerializable(r12, r1)
            java.lang.String r12 = "key_id"
            java.lang.String r1 = r11.getId()
            r0.putString(r12, r1)
            r12 = r0
        L88:
            com.apple.android.music.common.t0 r0 = r9.getViewController()
            r1 = 2131363875(0x7f0a0823, float:1.8347571E38)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.ref.WeakReference r2 = new java.lang.ref.WeakReference
            O4.w r9 = E1.M.g(r9)
            r2.<init>(r9)
            kotlin.Pair r9 = new kotlin.Pair
            r9.<init>(r1, r2)
            java.util.Map r9 = p042bi.G.o(r9)
            r0.E0(r11, r9, r10, r12)
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
            r1 = this;
            super.onStart()
            java.lang.String r0 = "radio"
            r1.setPlayActivityFeatureName(r0)
            r1.reload()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onSubscriptionStatusUpdateEvent(I7.b r2) {
            r1 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onSubscriptionStatusUpdateEvent(r2)
            r1.reload()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void refreshViews() {
            r0 = this;
            r0.reload()
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void reload() {
            r0 = this;
            com.apple.android.music.radio3.RadioViewModel r0 = r0.t1()
            r0.reload()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadFromFavoriteUpdateEvent(com.apple.android.music.common.v0 r2) {
            r1 = this;
            java.lang.String r0 = "newFavoriteStateItem"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.reload()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadViews() {
            r0 = this;
            r0.reload()
            return
    }

    public final com.apple.android.music.radio3.RadioViewModel t1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f48274a
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.radio3.RadioViewModel r0 = (com.apple.android.music.radio3.RadioViewModel) r0
            return r0
    }
}
