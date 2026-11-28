package com.apple.android.music.profiles2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/profiles2/ArtistFragment;", "LYb/i;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ArtistFragment extends Yb.i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f47871f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p020ai.t f47872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.lifecycle.d0 f47873b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p020ai.t f47874c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p020ai.t f47875d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p242la.C5377t1 f47876e;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends kotlin.jvm.internal.C5267k implements p308oi.a<java.lang.Boolean> {
        @Override // p308oi.a
        public final java.lang.Boolean invoke() {
                r0 = this;
                java.lang.Object r0 = r0.receiver
                com.apple.android.music.profiles2.ArtistFragment r0 = (com.apple.android.music.profiles2.ArtistFragment) r0
                boolean r0 = r0.isAddMusicMode()
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b extends kotlin.jvm.internal.C5267k implements p308oi.a<java.lang.String> {
        @Override // p308oi.a
        public final java.lang.String invoke() {
                r1 = this;
                java.lang.Object r1 = r1.receiver
                com.apple.android.music.profiles2.ArtistFragment r1 = (com.apple.android.music.profiles2.ArtistFragment) r1
                int r0 = com.apple.android.music.profiles2.ArtistFragment.f47871f
                java.lang.String r1 = r1.u1()
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class c extends kotlin.jvm.internal.C5267k implements p308oi.a<java.lang.Boolean> {
        @Override // p308oi.a
        public final java.lang.Boolean invoke() {
                r1 = this;
                java.lang.Object r1 = r1.receiver
                com.apple.android.music.profiles2.ArtistFragment r1 = (com.apple.android.music.profiles2.ArtistFragment) r1
                int r0 = com.apple.android.music.profiles2.ArtistFragment.f47871f
                r1.getClass()
                boolean r0 = p202ja.C5107c.c()
                if (r0 != 0) goto L17
                boolean r1 = r1.isAddMusicMode()
                if (r1 != 0) goto L17
                r1 = 1
                goto L18
            L17:
                r1 = 0
            L18:
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class d extends kotlin.jvm.internal.C5267k implements p308oi.a<kotlin.Unit> {
        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r4 = this;
                java.lang.Object r4 = r4.receiver
                com.apple.android.music.profiles2.ArtistFragment r4 = (com.apple.android.music.profiles2.ArtistFragment) r4
                int r0 = com.apple.android.music.profiles2.ArtistFragment.f47871f
                r4.getClass()
                java.lang.String r0 = p220k7.f.f61884a
                N8.d r1 = r4.impressionLogger
                N8.c r1 = r1.e(r0)
                if (r1 != 0) goto L36
                N8.c$b r1 = new N8.c$b
                r1.<init>()
                r1.f13233a = r0
                r1.f13240h = r0
                java.lang.String r0 = "bubbleTip"
                r1.f13234b = r0
                r0 = -1
                r1.f13236d = r0
                long r2 = java.lang.System.currentTimeMillis()
                r1.b(r2)
                N8.c r0 = r1.a()
                N8.d r4 = r4.impressionLogger
                java.lang.String r1 = "0"
                r4.h(r0, r1)
                goto L3b
            L36:
                N8.d r4 = r4.impressionLogger
                r4.b(r0)
            L3b:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class e extends kotlin.jvm.internal.C5267k implements p308oi.a<kotlin.Unit> {
        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r6 = this;
                java.lang.Object r6 = r6.receiver
                com.apple.android.music.profiles2.ArtistFragment r6 = (com.apple.android.music.profiles2.ArtistFragment) r6
                int r0 = com.apple.android.music.profiles2.ArtistFragment.f47871f
                android.content.Context r0 = r6.getContext()
                if (r0 == 0) goto L34
                java.lang.String r1 = p220k7.f.f61884a
                kotlin.Pair r2 = new kotlin.Pair
                java.lang.String r3 = "id"
                r2.<init>(r3, r1)
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.bubbleTip
                kotlin.Pair r4 = new kotlin.Pair
                java.lang.String r5 = "locationType"
                r4.<init>(r5, r3)
                kotlin.Pair r3 = new kotlin.Pair
                java.lang.String r5 = "name"
                r3.<init>(r5, r1)
                kotlin.Pair[] r1 = new kotlin.Pair[]{r2, r4, r3}
                java.util.Map r1 = p042bi.H.s(r1)
                java.util.List r1 = Bd.c.l(r1)
                com.apple.android.music.metrics.b.x(r0, r1)
            L34:
                p202ja.C5107c.i()
                N8.d r0 = r6.impressionLogger
                java.lang.String r1 = p220k7.f.f61884a
                r0.j(r1)
                N8.d r6 = r6.impressionLogger
                r6.l(r1)
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.profiles2.ArtistFragment f47877a;

        public f(com.apple.android.music.profiles2.ArtistFragment r1) {
                r0 = this;
                r0.f47877a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.profiles2.ArtistFragment r0 = r0.f47877a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.profiles2.ArtistFragment.f f47878a;

        public g(com.apple.android.music.profiles2.ArtistFragment.f r1) {
                r0 = this;
                r0.f47878a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.profiles2.ArtistFragment$f r0 = r0.f47878a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f47879a;

        public h(p020ai.k r1) {
                r0 = this;
                r0.f47879a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f47879a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f47880a;

        public i(p020ai.k r1) {
                r0 = this;
                r0.f47880a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f47880a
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

    public ArtistFragment() {
            r5 = this;
            r5.<init>()
            L0.m r0 = new L0.m
            r1 = 4
            r0.<init>(r1)
            ai.t r0 = p020ai.l.b(r0)
            r5.f47872a = r0
            Ck.V r0 = new Ck.V
            r1 = 8
            r0.<init>(r5, r1)
            com.apple.android.music.profiles2.ArtistFragment$f r1 = new com.apple.android.music.profiles2.ArtistFragment$f
            r1.<init>(r5)
            ai.m r2 = p020ai.m.NONE
            com.apple.android.music.profiles2.ArtistFragment$g r3 = new com.apple.android.music.profiles2.ArtistFragment$g
            r3.<init>(r1)
            ai.k r1 = p020ai.l.a(r2, r3)
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.profiles2.ArtistViewModel> r3 = com.apple.android.music.profiles2.ArtistViewModel.class
            vi.d r2 = r2.b(r3)
            com.apple.android.music.profiles2.ArtistFragment$h r3 = new com.apple.android.music.profiles2.ArtistFragment$h
            r3.<init>(r1)
            com.apple.android.music.profiles2.ArtistFragment$i r4 = new com.apple.android.music.profiles2.ArtistFragment$i
            r4.<init>(r1)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r2, r3, r4, r0)
            r5.f47873b = r0
            Sa.r r0 = new Sa.r
            r1 = 7
            r0.<init>(r5, r1)
            ai.t r0 = p020ai.l.b(r0)
            r5.f47874c = r0
            Sa.s r0 = new Sa.s
            r1 = 6
            r0.<init>(r5, r1)
            ai.t r0 = p020ai.l.b(r0)
            r5.f47875d = r0
            boolean r0 = r5.isTablet()
            if (r0 == 0) goto L63
            la.v1 r0 = new la.v1
            r1 = 0
            r0.<init>(r1)
            goto L69
        L63:
            la.t1 r0 = new la.t1
            r1 = 1
            r0.<init>(r1)
        L69:
            r5.f47876e = r0
            return
    }

    public static com.apple.android.music.common.C3492t0 t1(com.apple.android.music.profiles2.ArtistFragment r3) {
            J9.a r0 = r3.getPlaylistSession()
            java.util.Objects.toString(r0)
            android.content.Context r0 = r3.requireContext()
            java.lang.String r1 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            com.apple.android.music.common.t0 r1 = new com.apple.android.music.common.t0
            r2 = 0
            r1.<init>(r0, r2)
            J9.a r0 = r3.getPlaylistSession()
            if (r0 == 0) goto L1e
            r1.f41695b = r0
        L1e:
            int r3 = r3.numOfFragmentsToPop
            r1.f41705y = r3
            return r1
    }

    public static java.util.Map w1(java.lang.String r3, int r4) {
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            kotlin.Pair r0 = new kotlin.Pair
            java.lang.String r1 = "locationPosition"
            r0.<init>(r1, r4)
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.String r1 = "name"
            r4.<init>(r1, r3)
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.String r1 = "locationType"
            java.lang.String r2 = "shelf"
            r3.<init>(r1, r2)
            kotlin.Pair[] r3 = new kotlin.Pair[]{r0, r4, r3}
            java.util.Map r3 = p042bi.H.s(r3)
            return r3
    }

    public final void A1(java.lang.String r9, com.apple.android.music.mediaapi.models.internals.Relationship r10, java.lang.String r11, boolean r12) {
            r8 = this;
            android.content.Context r0 = r8.getContext()
            if (r0 != 0) goto L7
            goto L60
        L7:
            if (r9 == 0) goto L60
            boolean r1 = Gj.A.Q(r9)
            if (r1 == 0) goto L10
            goto L60
        L10:
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            java.lang.String r1 = "intent_key_path"
            r4.putString(r1, r9)
            java.lang.String r1 = "url"
            r4.putString(r1, r9)
            java.lang.String r9 = "titleOfPage"
            r4.putString(r9, r11)
            com.apple.android.music.mediaapi.models.MediaEntity[] r9 = r10.getEntities()
            if (r9 == 0) goto L3b
            java.lang.Object r9 = p042bi.n.S(r9)
            com.apple.android.music.mediaapi.models.MediaEntity r9 = (com.apple.android.music.mediaapi.models.MediaEntity) r9
            if (r9 == 0) goto L3b
            int r9 = r9.getContentType()
            java.lang.String r10 = "intent_key_content_type"
            r4.putInt(r10, r9)
        L3b:
            java.lang.String r9 = "albumsShowReleaseYear"
            r4.putBoolean(r9, r12)
            com.apple.android.music.collection.fragment.DialogHostFragmentKt.f(r8, r4)
            O4.w r2 = E1.M.g(r8)
            r5 = 0
            r6 = 0
            r3 = 2131361892(0x7f0a0064, float:1.834355E38)
            r7 = 12
            M9.p.p(r2, r3, r4, r5, r6, r7)
            com.apple.android.music.common.t0 r8 = r8.x1()
            r9 = 0
            r10 = 0
            java.util.ArrayList r8 = r8.L(r10, r9)
            java.lang.String r10 = "seeAll"
            com.apple.android.music.metrics.b.K(r0, r9, r10, r8)
        L60:
            return
    }

    @Override // Yb.f
    public final void PageContent(p506z0.InterfaceC6988n r29, int r30) {
            r28 = this;
            r2 = r28
            r7 = r29
            r0 = -551053579(0xffffffffdf2796f5, float:-1.2076109E19)
            r7.P(r0)
            r0 = -1169536807(0xffffffffba4a48d9, float:-7.7165436E-4)
            r7.P(r0)
            java.lang.Object r0 = r7.A()
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r1) goto Ld5
            la.d r8 = new la.d
            N5.B r9 = new N5.B
            r0 = 12
            r9.<init>(r2, r0)
            I.Q r10 = new I.Q
            r10.<init>(r2, r0)
            Ba.W r11 = new Ba.W
            r11.<init>(r2, r0)
            Ba.X r12 = new Ba.X
            r0 = 10
            r12.<init>(r2, r0)
            Gj.l r13 = new Gj.l
            r0 = 9
            r13.<init>(r2, r0)
            U5.V r14 = new U5.V
            r0 = 7
            r14.<init>(r2, r0)
            la.a0 r15 = new la.a0
            r15.<init>(r2)
            la.b0 r0 = new la.b0
            r0.<init>(r2)
            la.c0 r1 = new la.c0
            r1.<init>(r2)
            Sa.p r3 = new Sa.p
            r4 = 9
            r3.<init>(r2, r4)
            K.F r4 = new K.F
            r5 = 8
            r4.<init>(r2, r5)
            O.l r5 = new O.l
            r6 = 6
            r5.<init>(r2, r6)
            bi.d r6 = new bi.d
            r16 = r0
            r0 = 7
            r6.<init>(r2, r0)
            com.apple.android.music.profiles2.ArtistFragment$a r0 = new com.apple.android.music.profiles2.ArtistFragment$a
            r20 = r5
            java.lang.String r5 = "isAddMusicMode()Z"
            r21 = r6
            r6 = 0
            r17 = r1
            r1 = 0
            r18 = r3
            java.lang.Class<com.apple.android.music.profiles2.ArtistFragment> r3 = com.apple.android.music.profiles2.ArtistFragment.class
            r19 = r4
            java.lang.String r4 = "isAddMusicMode"
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r22 = r0
            com.apple.android.music.profiles2.ArtistFragment$b r0 = new com.apple.android.music.profiles2.ArtistFragment$b
            java.lang.String r5 = "classicalUrl()Ljava/lang/String;"
            r6 = 0
            r1 = 0
            java.lang.Class<com.apple.android.music.profiles2.ArtistFragment> r3 = com.apple.android.music.profiles2.ArtistFragment.class
            java.lang.String r4 = "classicalUrl"
            r2 = r28
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r23 = r0
            Ck.e0 r0 = new Ck.e0
            r1 = 10
            r0.<init>(r2, r1)
            com.apple.android.music.profiles2.ArtistFragment$c r25 = new com.apple.android.music.profiles2.ArtistFragment$c
            java.lang.String r5 = "shouldShowClassicalTooltip()Z"
            r6 = 0
            r1 = 0
            java.lang.Class<com.apple.android.music.profiles2.ArtistFragment> r3 = com.apple.android.music.profiles2.ArtistFragment.class
            java.lang.String r4 = "shouldShowClassicalTooltip"
            r24 = r0
            r0 = r25
            r0.<init>(r1, r2, r3, r4, r5, r6)
            com.apple.android.music.profiles2.ArtistFragment$d r0 = new com.apple.android.music.profiles2.ArtistFragment$d
            java.lang.String r5 = "onClassicalTooltipShown()V"
            r6 = 0
            r1 = 0
            java.lang.Class<com.apple.android.music.profiles2.ArtistFragment> r3 = com.apple.android.music.profiles2.ArtistFragment.class
            java.lang.String r4 = "onClassicalTooltipShown"
            r2 = r28
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r26 = r0
            com.apple.android.music.profiles2.ArtistFragment$e r0 = new com.apple.android.music.profiles2.ArtistFragment$e
            java.lang.String r5 = "onClassicalTooltipDismissed()V"
            r6 = 0
            r1 = 0
            java.lang.Class<com.apple.android.music.profiles2.ArtistFragment> r3 = com.apple.android.music.profiles2.ArtistFragment.class
            java.lang.String r4 = "onClassicalTooltipDismissed"
            r2 = r28
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r27 = r0
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            r7.t(r8)
            r0 = r8
        Ld5:
            r3 = r0
            la.d r3 = (p242la.C5328d) r3
            r7.J()
            com.apple.android.music.profiles2.ArtistViewModel r0 = r2.y1()
            ai.t r1 = r2.f47875d
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.collection.mediaapi.controller.b r1 = (com.apple.android.music.collection.mediaapi.controller.b) r1
            r6 = 3072(0xc00, float:4.305E-42)
            r4 = 0
            la.t1 r2 = r2.f47876e
            r5 = r7
            p242la.I.a(r0, r1, r2, r3, r4, r5, r6)
            r29.J()
            return
    }

    @Override // Yb.i
    public final Zb.g getLockupFactory() {
            r0 = this;
            la.t1 r0 = r0.f47876e
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageId() {
            r0 = this;
            com.apple.android.music.profiles2.ArtistViewModel r0 = r0.y1()
            java.lang.String r0 = r0.getId()
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageType() {
            r0 = this;
            java.lang.String r0 = "Artist"
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
            r1 = this;
            android.os.Bundle r1 = r1.getArguments()
            if (r1 == 0) goto Lf
            boolean r1 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r1)
            r0 = 1
            if (r1 != r0) goto Lf
            r1 = 0
            return r1
        Lf:
            r1 = 2131689472(0x7f0f0000, float:1.900796E38)
            return r1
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

    @Override // Yb.f
    public final boolean isDarkTheme(p506z0.InterfaceC6988n r1, int r2) {
            r0 = this;
            r0 = 267811136(0xff67940, float:2.4304177E-29)
            r1.P(r0)
            r1.J()
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final boolean isMetricImpressionEnabled() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onBottomSheetCollapsed() {
            r1 = this;
            super.onBottomSheetCollapsed()
            com.apple.android.music.profiles2.ArtistViewModel r1 = r1.y1()
            r0 = 0
            r1.setPlayerExpanded(r0)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onBottomSheetExpanded() {
            r1 = this;
            super.onBottomSheetExpanded()
            com.apple.android.music.profiles2.ArtistViewModel r1 = r1.y1()
            r0 = 1
            r1.setPlayerExpanded(r0)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onBottomSheetSlide(float r2) {
            r1 = this;
            super.onBottomSheetSlide(r2)
            com.apple.android.music.profiles2.ArtistViewModel r1 = r1.y1()
            r0 = 0
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 <= 0) goto Le
            r2 = 1
            goto Lf
        Le:
            r2 = 0
        Lf:
            r1.setPlayerExpanded(r2)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r1) {
            r0 = this;
            super.onCreate(r1)
            com.apple.android.music.profiles2.ArtistViewModel r1 = r0.y1()
            android.os.Bundle r0 = r0.getArguments()
            r1.setArguments(r0)
            return
    }

    @Override // Yb.f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r2, android.view.ViewGroup r3, android.os.Bundle r4) {
            r1 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.profiles2.ArtistViewModel r0 = r1.y1()
            java.lang.String r0 = r0.getPlayActivityFeatureName()
            r1.pushPlayActivityFeatureName(r0)
            android.view.View r1 = super.onCreateView(r2, r3, r4)
            return r1
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onHiddenChanged(boolean r1) {
            r0 = this;
            super.onHiddenChanged(r1)
            com.apple.android.music.profiles2.ArtistViewModel r0 = r0.y1()
            r0.setHostHidden(r1)
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final boolean onOptionsItemSelected(android.view.MenuItem r7) {
            r6 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r7, r0)
            r7.getItemId()
            boolean r0 = r6.isAddMusicMode()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L1d
            int r7 = r7.getItemId()
            r0 = 2131363698(0x7f0a0772, float:1.8347212E38)
            if (r7 != r0) goto L5c
            r6.popUntilAddMusicFragment()
            return r1
        L1d:
            int r0 = r7.getItemId()
            r3 = 2131361921(0x7f0a0081, float:1.8343608E38)
            r4 = 0
            if (r0 == r3) goto L5d
            r3 = 2131364296(0x7f0a09c8, float:1.8348425E38)
            if (r0 == r3) goto L31
            boolean r6 = super.onOptionsItemSelected(r7)
            return r6
        L31:
            android.content.Context r7 = r6.getContext()
            if (r7 != 0) goto L38
            goto L5c
        L38:
            com.apple.android.music.profiles2.ArtistViewModel r0 = r6.y1()
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.getData()
            if (r0 == 0) goto L5c
            com.apple.android.music.model.CollectionItemView r0 = r0.toCollectionItemView(r4, r2)
            if (r0 != 0) goto L49
            goto L5c
        L49:
            com.apple.android.music.common.t0 r2 = r6.x1()
            r3 = 2132019623(0x7f1409a7, float:1.9677586E38)
            java.lang.String r6 = r6.getString(r3)
            java.lang.String r3 = r0.getId()
            r2.j0(r7, r0, r6, r3)
            return r1
        L5c:
            return r2
        L5d:
            android.content.Context r7 = r6.getContext()
            if (r7 == 0) goto L7a
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.ACTION_SHEET
            com.apple.android.music.profiles2.ArtistViewModel r5 = r6.y1()
            com.apple.android.music.mediaapi.models.MediaEntity r5 = r5.getData()
            if (r5 == 0) goto L76
            java.lang.String r5 = r5.getId()
            goto L77
        L76:
            r5 = r4
        L77:
            com.apple.android.music.metrics.b.v(r7, r0, r3, r5, r4)
        L7a:
            com.apple.android.music.common.t0 r7 = r6.x1()
            com.apple.android.music.profiles2.ArtistViewModel r0 = r6.y1()
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.getData()
            if (r0 == 0) goto L8d
            com.apple.android.music.model.CollectionItemView r0 = com.apple.android.music.mediaapi.models.MediaEntity.toCollectionItemView$default(r0, r4, r1, r4)
            goto L8e
        L8d:
            r0 = r4
        L8e:
            r6.v1()
            r7.b0(r0, r2, r4)
            return r1
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r2, android.os.Bundle r3) {
            r1 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onViewCreated(r2, r3)
            com.apple.android.music.profiles2.ArtistViewModel r1 = r1.y1()
            com.apple.android.music.profiles2.GenericProfileViewModel$a r2 = com.apple.android.music.profiles2.GenericProfileViewModel.a.GENERIC_PROFILE
            r1.getPageResponse(r2)
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void reload() {
            r2 = this;
            com.apple.android.music.profiles2.ArtistViewModel r0 = r2.y1()
            boolean r1 = r2.isAddMusicMode()
            r0.setAddMusicMode(r1)
            com.apple.android.music.profiles2.ArtistViewModel r2 = r2.y1()
            r2.reload()
            return
    }

    public final java.lang.String u1() {
            r1 = this;
            android.content.Context r0 = r1.getContext()
            if (r0 != 0) goto L7
            goto L2b
        L7:
            ai.t r0 = r1.f47872a
            java.lang.Object r0 = r0.getValue()
            k7.d r0 = (p220k7.d) r0
            boolean r0 = r0.a()
            if (r0 != 0) goto L16
            goto L2b
        L16:
            com.apple.android.music.profiles2.ArtistViewModel r1 = r1.y1()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r1.getData()
            if (r1 == 0) goto L2b
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r1.getAttributes()
            if (r1 == 0) goto L2b
            java.lang.String r1 = r1.getClassicalUrl()
            return r1
        L2b:
            r1 = 0
            return r1
    }

    public final android.view.View v1() {
            r1 = this;
            android.view.View r1 = r1.requireView()
            java.lang.String r0 = "requireView(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public final com.apple.android.music.common.C3492t0 x1() {
            r0 = this;
            ai.t r0 = r0.f47874c
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.t0 r0 = (com.apple.android.music.common.C3492t0) r0
            return r0
    }

    public final com.apple.android.music.profiles2.ArtistViewModel y1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f47873b
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.profiles2.ArtistViewModel r0 = (com.apple.android.music.profiles2.ArtistViewModel) r0
            return r0
    }

    public final void z1(java.lang.String r9) {
            r8 = this;
            boolean r0 = r8.isFragmentFinishing()
            if (r0 == 0) goto L7
            goto Ld
        L7:
            android.content.Context r0 = r8.getContext()
            if (r0 != 0) goto Le
        Ld:
            return
        Le:
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            com.apple.android.music.profiles2.ArtistViewModel r1 = r8.y1()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r1.getData()
            r7 = 0
            if (r1 == 0) goto L23
            java.lang.String r1 = r1.getId()
            goto L24
        L23:
            r1 = r7
        L24:
            java.lang.String r2 = "adamId"
            r3.putString(r2, r1)
            com.apple.android.music.collection.fragment.DialogHostFragmentKt.f(r8, r3)
            O4.w r1 = E1.M.g(r8)
            r4 = 0
            r5 = 0
            r2 = 2131362055(0x7f0a0107, float:1.834388E38)
            r6 = 12
            M9.p.p(r1, r2, r3, r4, r5, r6)
            com.apple.android.music.common.t0 r8 = r8.x1()
            r1 = 0
            java.util.ArrayList r8 = r8.L(r1, r7)
            com.apple.android.music.metrics.b.K(r0, r7, r9, r8)
            return
    }
}
