package com.apple.android.music.profiles;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/profiles/GenericProfileFragment;", "Lcom/apple/android/music/common/BaseActivityFragment;", "Lcom/apple/android/music/profiles/BaseProfileEpoxyController$b;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GenericProfileFragment extends com.apple.android.music.common.BaseActivityFragment implements com.apple.android.music.profiles.BaseProfileEpoxyController.b {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ int f47608y = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p338q8.I0 f47609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView f47610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.view.View f47611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public android.view.View f47612d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.apple.android.music.profiles.BaseProfileEpoxyController f47613e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public N8.q f47614f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.apple.android.music.profiles.U f47615g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.apple.android.music.collection.mediaapi.fragment.C3294k f47616h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.apple.android.music.commerce.activities.j f47617j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p220k7.e f47618k;
    public final androidx.lifecycle.d0 l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final p020ai.t f47619x;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f47620a = null;

        static {
                com.apple.android.music.common.U0[] r0 = com.apple.android.music.common.U0.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.CACHED     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.SUCCESS     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.NETWORK_FAIL     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.FAIL     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.FAIL_RETRY_SUGGESTED     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                com.apple.android.music.profiles.GenericProfileFragment.a.f47620a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements android.view.View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.profiles.GenericProfileFragment f47621a;

        public b(com.apple.android.music.profiles.GenericProfileFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f47621a = r1
                return
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(android.view.View r7, int r8, int r9, int r10, int r11, int r12, int r13, int r14, int r15) {
                r6 = this;
                r7.removeOnLayoutChangeListener(r6)
                com.apple.android.music.profiles.GenericProfileFragment r1 = r6.f47621a
                android.view.View r2 = r1.f47612d
                java.lang.String r3 = "classicalPrestoTooltipViewLayout"
                r4 = 0
                if (r2 == 0) goto L48
                boolean r5 = r2.isLaidOut()
                if (r5 == 0) goto L3f
                boolean r5 = r2.isLayoutRequested()
                if (r5 != 0) goto L3f
                com.apple.android.music.profiles.GenericProfileFragment r0 = r6.f47621a
                q8.I0 r1 = r0.f47609a
                if (r1 == 0) goto L39
                q8.T0 r1 = r1.f70134Z
                com.google.android.material.card.MaterialCardView r1 = r1.f71144X
                android.view.View r2 = r0.f47612d
                if (r2 == 0) goto L35
                r3 = 8
                r4 = 0
                r5 = 0
                r11 = r7
                r8 = r0
                r9 = r1
                r10 = r2
                r13 = r3
                r14 = r4
                r12 = r5
                com.apple.android.music.common.BaseActivityFragment.configureTooltipPointer$default(r8, r9, r10, r11, r12, r13, r14)
                return
            L35:
                kotlin.jvm.internal.l.m(r3)
                throw r4
            L39:
                java.lang.String r0 = "mBinding"
                kotlin.jvm.internal.l.m(r0)
                throw r4
            L3f:
                com.apple.android.music.profiles.GenericProfileFragment$c r0 = new com.apple.android.music.profiles.GenericProfileFragment$c
                r0.<init>(r1, r7)
                r2.addOnLayoutChangeListener(r0)
                return
            L48:
                kotlin.jvm.internal.l.m(r3)
                throw r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements android.view.View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.profiles.GenericProfileFragment f47622a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ android.view.View f47623b;

        public c(com.apple.android.music.profiles.GenericProfileFragment r1, android.view.View r2) {
                r0 = this;
                r0.<init>()
                r0.f47622a = r1
                r0.f47623b = r2
                return
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(android.view.View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
                r0 = this;
                r1.removeOnLayoutChangeListener(r0)
                r1 = r0
                com.apple.android.music.profiles.GenericProfileFragment r0 = r1.f47622a
                q8.I0 r2 = r0.f47609a
                r3 = 0
                if (r2 == 0) goto L25
                q8.T0 r2 = r2.f70134Z
                com.google.android.material.card.MaterialCardView r2 = r2.f71144X
                r4 = r1
                r1 = r2
                android.view.View r2 = r0.f47612d
                if (r2 == 0) goto L1f
                r5 = 8
                r6 = 0
                android.view.View r3 = r4.f47623b
                r4 = 0
                com.apple.android.music.common.BaseActivityFragment.configureTooltipPointer$default(r0, r1, r2, r3, r4, r5, r6)
                return
            L1f:
                java.lang.String r0 = "classicalPrestoTooltipViewLayout"
                kotlin.jvm.internal.l.m(r0)
                throw r3
            L25:
                java.lang.String r0 = "mBinding"
                kotlin.jvm.internal.l.m(r0)
                throw r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements android.view.View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.profiles.GenericProfileFragment f47624a;

        public d(com.apple.android.music.profiles.GenericProfileFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f47624a = r1
                return
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(android.view.View r8, int r9, int r10, int r11, int r12, int r13, int r14, int r15, int r16) {
                r7 = this;
                r8.removeOnLayoutChangeListener(r7)
                com.apple.android.music.profiles.GenericProfileFragment r9 = r7.f47624a
                android.view.View r10 = r9.f47611c
                java.lang.String r11 = "favoriteToolbarTooltipViewLayout"
                r12 = 0
                if (r10 == 0) goto L45
                boolean r13 = r10.isLaidOut()
                if (r13 == 0) goto L3c
                boolean r13 = r10.isLayoutRequested()
                if (r13 != 0) goto L3c
                com.apple.android.music.profiles.GenericProfileFragment r0 = r7.f47624a
                q8.I0 r7 = r0.f47609a
                if (r7 == 0) goto L36
                q8.T0 r7 = r7.f70133Y
                com.google.android.material.card.MaterialCardView r1 = r7.f71144X
                android.view.View r2 = r0.f47611c
                if (r2 == 0) goto L32
                r5 = 8
                r6 = 0
                r4 = 0
                r3 = r8
                com.apple.android.music.common.BaseActivityFragment.configureTooltipPointer$default(r0, r1, r2, r3, r4, r5, r6)
                com.apple.android.music.profiles.GenericProfileFragment.r1(r9)
                return
            L32:
                kotlin.jvm.internal.l.m(r11)
                throw r12
            L36:
                java.lang.String r7 = "mBinding"
                kotlin.jvm.internal.l.m(r7)
                throw r12
            L3c:
                com.apple.android.music.profiles.GenericProfileFragment$e r7 = new com.apple.android.music.profiles.GenericProfileFragment$e
                r7.<init>(r9, r8)
                r10.addOnLayoutChangeListener(r7)
                return
            L45:
                kotlin.jvm.internal.l.m(r11)
                throw r12
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements android.view.View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.profiles.GenericProfileFragment f47625a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ android.view.View f47626b;

        public e(com.apple.android.music.profiles.GenericProfileFragment r1, android.view.View r2) {
                r0 = this;
                r0.<init>()
                r0.f47625a = r1
                r0.f47626b = r2
                return
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(android.view.View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
                r0 = this;
                r1.removeOnLayoutChangeListener(r0)
                com.apple.android.music.profiles.GenericProfileFragment r1 = r0.f47625a
                q8.I0 r2 = r1.f47609a
                r3 = 0
                if (r2 == 0) goto L28
                q8.T0 r2 = r2.f70133Y
                com.google.android.material.card.MaterialCardView r2 = r2.f71144X
                r4 = r3
                android.view.View r3 = r1.f47611c
                if (r3 == 0) goto L22
                r6 = 8
                r7 = 0
                android.view.View r4 = r0.f47626b
                r5 = 0
                com.apple.android.music.common.BaseActivityFragment.configureTooltipPointer$default(r1, r2, r3, r4, r5, r6, r7)
                com.apple.android.music.profiles.GenericProfileFragment r0 = r0.f47625a
                com.apple.android.music.profiles.GenericProfileFragment.r1(r0)
                return
            L22:
                java.lang.String r0 = "favoriteToolbarTooltipViewLayout"
                kotlin.jvm.internal.l.m(r0)
                throw r4
            L28:
                r4 = r3
                java.lang.String r0 = "mBinding"
                kotlin.jvm.internal.l.m(r0)
                throw r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.profiles.GenericProfileFragment f47627a;

        public f(com.apple.android.music.profiles.GenericProfileFragment r1) {
                r0 = this;
                r0.f47627a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.profiles.GenericProfileFragment r0 = r0.f47627a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.profiles.GenericProfileFragment.f f47628a;

        public g(com.apple.android.music.profiles.GenericProfileFragment.f r1) {
                r0 = this;
                r0.f47628a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.profiles.GenericProfileFragment$f r0 = r0.f47628a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f47629a;

        public h(p020ai.k r1) {
                r0 = this;
                r0.f47629a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f47629a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f47630a;

        public i(p020ai.k r1) {
                r0 = this;
                r0.f47630a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f47630a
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

    public GenericProfileFragment() {
            r5 = this;
            r5.<init>()
            K.L0 r0 = new K.L0
            r1 = 4
            r0.<init>(r5, r1)
            com.apple.android.music.profiles.GenericProfileFragment$f r1 = new com.apple.android.music.profiles.GenericProfileFragment$f
            r1.<init>(r5)
            ai.m r2 = p020ai.m.NONE
            com.apple.android.music.profiles.GenericProfileFragment$g r3 = new com.apple.android.music.profiles.GenericProfileFragment$g
            r3.<init>(r1)
            ai.k r1 = p020ai.l.a(r2, r3)
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.profiles.GenericProfileViewModel> r3 = com.apple.android.music.profiles.GenericProfileViewModel.class
            vi.d r2 = r2.b(r3)
            com.apple.android.music.profiles.GenericProfileFragment$h r3 = new com.apple.android.music.profiles.GenericProfileFragment$h
            r3.<init>(r1)
            com.apple.android.music.profiles.GenericProfileFragment$i r4 = new com.apple.android.music.profiles.GenericProfileFragment$i
            r4.<init>(r1)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r2, r3, r4, r0)
            r5.l = r0
            I.I0 r0 = new I.I0
            r1 = 3
            r0.<init>(r1)
            ai.t r0 = p020ai.l.b(r0)
            r5.f47619x = r0
            return
    }

    public static final void r1(com.apple.android.music.profiles.GenericProfileFragment r4) {
            boolean r0 = r4.x1()
            if (r0 != 0) goto L7
            goto L56
        L7:
            android.view.View r0 = r4.f47611c
            r1 = 0
            java.lang.String r2 = "favoriteToolbarTooltipViewLayout"
            if (r0 == 0) goto L57
            int r0 = r0.getVisibility()
            if (r0 == 0) goto L56
            android.view.View r0 = r4.f47611c
            if (r0 == 0) goto L52
            r1 = 0
            r0.setVisibility(r1)
            N8.d r0 = r4.impressionLogger
            java.lang.String r1 = "FavoriteArtists"
            N8.c r0 = r0.e(r1)
            if (r0 != 0) goto L4c
            N8.c$b r0 = new N8.c$b
            r0.<init>()
            r0.f13233a = r1
            r0.f13240h = r1
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.bubbleTip
            java.lang.String r2 = r2.getTargetName()
            r0.f13234b = r2
            r2 = -1
            r0.f13236d = r2
            long r2 = java.lang.System.currentTimeMillis()
            r0.b(r2)
            N8.c r0 = r0.a()
            N8.d r2 = r4.impressionLogger
            java.lang.String r3 = "0"
            r2.h(r0, r3)
        L4c:
            N8.d r4 = r4.impressionLogger
            r4.b(r1)
            return
        L52:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L56:
            return
        L57:
            kotlin.jvm.internal.l.m(r2)
            throw r1
    }

    @Override // com.apple.android.music.profiles.BaseProfileEpoxyController.b
    public final void A(int r1) {
            r0 = this;
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r0 = r0.f47610b
            if (r0 == 0) goto L8
            r0.u0(r1)
            return
        L8:
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    public final void A1(com.apple.android.music.mediaapi.models.MediaEntity r7) {
            r6 = this;
            boolean r0 = r6.t1(r7)
            ai.t r1 = p223ka.d.f62653a
            android.content.Context r1 = r6.getContext()
            java.lang.String r7 = ka.d.a.d(r1, r7)
            r1 = 0
            if (r7 == 0) goto L20
            int r7 = com.apple.android.music.utils.F.o(r7)
            double r2 = p272n2.a.e(r7)
            r4 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 >= 0) goto L20
            r1 = 1
        L20:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r1)
            r1 = 2131099777(0x7f060081, float:1.7811917E38)
            if (r0 == 0) goto L2f
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r7.equals(r2)
            goto L36
        L2f:
            android.content.Context r7 = r6.requireContext()
            r7.getColor(r1)
        L36:
            if (r0 == 0) goto L39
            return
        L39:
            android.content.Context r6 = r6.requireContext()
            r6.getColor(r1)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean adapterAllowsExternalRefresh() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final com.apple.android.music.common.I0.b getCallback() {
            r0 = this;
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageId() {
            r0 = this;
            com.apple.android.music.profiles.GenericProfileViewModel r0 = r0.getVm()
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.getData()
            if (r0 == 0) goto Lf
            java.lang.String r0 = r0.getId()
            return r0
        Lf:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageType() {
            r3 = this;
            com.apple.android.music.profiles.GenericProfileViewModel r0 = r3.getVm()
            java.lang.Integer r0 = r0.getType()
            if (r0 != 0) goto Lb
            goto L16
        Lb:
            int r1 = r0.intValue()
            r2 = 45
            if (r1 != r2) goto L16
            java.lang.String r3 = "RecordLabel"
            return r3
        L16:
            if (r0 != 0) goto L19
            goto L23
        L19:
            int r1 = r0.intValue()
            r2 = 6
            if (r1 != r2) goto L23
            java.lang.String r3 = "Artist"
            return r3
        L23:
            if (r0 != 0) goto L26
            goto L31
        L26:
            int r0 = r0.intValue()
            r1 = 11
            if (r0 != r1) goto L31
            java.lang.String r3 = "Brand"
            return r3
        L31:
            com.apple.android.music.profiles.GenericProfileViewModel r3 = r3.getVm()
            r3.getType()
            r3 = 0
            return r3
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageUrl() {
            r1 = this;
            com.apple.android.music.profiles.GenericProfileViewModel r0 = r1.getVm()
            java.lang.String r0 = r0.getUrl()
            if (r0 == 0) goto L16
            com.apple.android.music.profiles.GenericProfileViewModel r1 = r1.getVm()
            java.lang.String r1 = r1.getUrl()
            kotlin.jvm.internal.l.d(r1)
            return r1
        L16:
            java.lang.String r1 = ""
            return r1
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
            r2 = this;
            android.os.Bundle r0 = r2.getArguments()
            if (r0 == 0) goto Lf
            boolean r0 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r0)
            r1 = 1
            if (r0 != r1) goto Lf
            r2 = 0
            return r2
        Lf:
            com.apple.android.music.profiles.GenericProfileViewModel r2 = r2.getVm()
            java.lang.Integer r2 = r2.getType()
            if (r2 != 0) goto L1a
            goto L24
        L1a:
            int r2 = r2.intValue()
            r0 = 6
            if (r2 != r0) goto L24
            r2 = 2131689472(0x7f0f0000, float:1.900796E38)
            return r2
        L24:
            r2 = 2131689496(0x7f0f0018, float:1.900801E38)
            return r2
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final androidx.recyclerview.widget.RecyclerView getRecyclerView() {
            r0 = this;
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r0 = r0.f47610b
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final java.util.List<p160h8.a> getTitleScrollListenerViewBundles() {
            r0 = this;
            ai.t r0 = r0.f47619x
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            return r0
    }

    public final com.apple.android.music.profiles.GenericProfileViewModel getVm() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.l
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.profiles.GenericProfileViewModel r0 = (com.apple.android.music.profiles.GenericProfileViewModel) r0
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final boolean isMetricImpressionEnabled() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    @p020ai.InterfaceC2824d
    public final void onActivityCreated(android.os.Bundle r6) {
            r5 = this;
            super.onActivityCreated(r6)
            com.apple.android.music.profiles.GenericProfileViewModel r0 = r5.getVm()
            androidx.lifecycle.C r1 = r5.getViewLifecycleOwner()
            java.lang.String r2 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            android.content.Context r2 = r5.requireContext()
            java.lang.String r3 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            com.apple.android.music.profiles.BaseProfileEpoxyController r0 = r0.getEpoxyController(r1, r2, r5)
            r5.f47613e = r0
            r1 = 0
            java.lang.String r2 = "controller"
            if (r0 == 0) goto L7e
            com.apple.android.music.profiles.GenericProfileViewModel r3 = r5.getVm()
            java.lang.String r3 = r3.getRecommendationId()
            r0.setRecommendationId(r3)
            android.os.Bundle r0 = r5.getArguments()
            r3 = 0
            if (r0 == 0) goto L3c
            java.lang.String r4 = "intent_key_fragments_to_pop"
            int r3 = r0.getInt(r4, r3)
        L3c:
            r5.numOfFragmentsToPop = r3
            if (r6 == 0) goto L54
            java.lang.String r0 = "saved_state_view_holders"
            boolean r0 = r6.containsKey(r0)
            if (r0 == 0) goto L54
            com.apple.android.music.profiles.BaseProfileEpoxyController r0 = r5.f47613e
            if (r0 == 0) goto L50
            r0.onRestoreInstanceState(r6)
            goto L5f
        L50:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L54:
            com.apple.android.music.profiles.GenericProfileViewModel r6 = r5.getVm()
            com.apple.android.music.profiles.BaseProfileEpoxyController r0 = r5.f47613e
            if (r0 == 0) goto L7a
            r6.onRestoreInstanceState(r0)
        L5f:
            com.apple.android.music.profiles.U r6 = new com.apple.android.music.profiles.U
            r6.<init>(r5)
            r5.f47615g = r6
            com.apple.android.music.collection.mediaapi.fragment.k r6 = new com.apple.android.music.collection.mediaapi.fragment.k
            r0 = 2
            r6.<init>(r5, r0)
            r5.f47616h = r6
            com.apple.android.music.commerce.activities.j r6 = new com.apple.android.music.commerce.activities.j
            r0 = 1
            r6.<init>(r5, r0)
            r5.f47617j = r6
            r5.w1()
            return
        L7a:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L7e:
            kotlin.jvm.internal.l.m(r2)
            throw r1
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onBottomSheetCollapsed() {
            r2 = this;
            super.onBottomSheetCollapsed()
            com.apple.android.music.profiles.GenericProfileViewModel r0 = r2.getVm()
            java.lang.Integer r0 = r0.getType()
            if (r0 != 0) goto Le
            goto L2d
        Le:
            int r0 = r0.intValue()
            r1 = 6
            if (r0 != r1) goto L2d
            com.apple.android.music.profiles.BaseProfileEpoxyController r2 = r2.f47613e
            r0 = 0
            if (r2 == 0) goto L27
            boolean r1 = r2 instanceof com.apple.android.music.profiles.ArtistEpoxyController
            if (r1 == 0) goto L21
            r0 = r2
            com.apple.android.music.profiles.ArtistEpoxyController r0 = (com.apple.android.music.profiles.ArtistEpoxyController) r0
        L21:
            if (r0 == 0) goto L2d
            r0.restartMotion()
            return
        L27:
            java.lang.String r2 = "controller"
            kotlin.jvm.internal.l.m(r2)
            throw r0
        L2d:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onBottomSheetExpanded() {
            r2 = this;
            super.onBottomSheetExpanded()
            com.apple.android.music.profiles.GenericProfileViewModel r0 = r2.getVm()
            java.lang.Integer r0 = r0.getType()
            if (r0 != 0) goto Le
            goto L2d
        Le:
            int r0 = r0.intValue()
            r1 = 6
            if (r0 != r1) goto L2d
            com.apple.android.music.profiles.BaseProfileEpoxyController r2 = r2.f47613e
            r0 = 0
            if (r2 == 0) goto L27
            boolean r1 = r2 instanceof com.apple.android.music.profiles.ArtistEpoxyController
            if (r1 == 0) goto L21
            r0 = r2
            com.apple.android.music.profiles.ArtistEpoxyController r0 = (com.apple.android.music.profiles.ArtistEpoxyController) r0
        L21:
            if (r0 == 0) goto L2d
            r0.pauseMotion()
            return
        L27:
            java.lang.String r2 = "controller"
            kotlin.jvm.internal.l.m(r2)
            throw r0
        L2d:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r1) {
            r0 = this;
            super.onCreate(r1)
            com.apple.android.music.profiles.GenericProfileViewModel r1 = r0.getVm()
            android.os.Bundle r0 = r0.getArguments()
            r1.setArguments(r0)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    @p020ai.InterfaceC2824d
    public final void onCreateOptionsMenu(android.view.Menu r13, android.view.MenuInflater r14) {
            r12 = this;
            java.lang.String r1 = "menu"
            kotlin.jvm.internal.l.g(r13, r1)
            java.lang.String r1 = "inflater"
            kotlin.jvm.internal.l.g(r14, r1)
            super.onCreateOptionsMenu(r13, r14)
            r1 = 2131363953(0x7f0a0871, float:1.834773E38)
            android.view.MenuItem r8 = r13.findItem(r1)
            r9 = 0
            java.lang.String r10 = "mBinding"
            r11 = 8
            java.lang.String r1 = "classicalPrestoTooltipViewLayout"
            if (r8 == 0) goto L97
            boolean r2 = r12.y1()
            if (r2 == 0) goto L7b
            android.view.View r3 = r8.getActionView()
            if (r3 == 0) goto L83
            boolean r2 = r3.isLaidOut()
            if (r2 == 0) goto L72
            boolean r2 = r3.isLayoutRequested()
            if (r2 != 0) goto L72
            android.view.View r2 = r12.f47612d
            if (r2 == 0) goto L6d
            boolean r4 = r2.isLaidOut()
            if (r4 == 0) goto L64
            boolean r4 = r2.isLayoutRequested()
            if (r4 != 0) goto L64
            q8.I0 r2 = r12.f47609a
            if (r2 == 0) goto L60
            q8.T0 r2 = r2.f70134Z
            com.google.android.material.card.MaterialCardView r2 = r2.f71144X
            r4 = r1
            r1 = r2
            android.view.View r2 = r12.f47612d
            if (r2 == 0) goto L5c
            r6 = 0
            r4 = 0
            r5 = 8
            r0 = r12
            com.apple.android.music.common.BaseActivityFragment.configureTooltipPointer$default(r0, r1, r2, r3, r4, r5, r6)
            goto L83
        L5c:
            kotlin.jvm.internal.l.m(r4)
            throw r9
        L60:
            kotlin.jvm.internal.l.m(r10)
            throw r9
        L64:
            com.apple.android.music.profiles.GenericProfileFragment$c r1 = new com.apple.android.music.profiles.GenericProfileFragment$c
            r1.<init>(r12, r3)
            r2.addOnLayoutChangeListener(r1)
            goto L83
        L6d:
            r4 = r1
            kotlin.jvm.internal.l.m(r4)
            throw r9
        L72:
            com.apple.android.music.profiles.GenericProfileFragment$b r1 = new com.apple.android.music.profiles.GenericProfileFragment$b
            r1.<init>(r12)
            r3.addOnLayoutChangeListener(r1)
            goto L83
        L7b:
            r4 = r1
            android.view.View r1 = r12.f47612d
            if (r1 == 0) goto L93
            r1.setVisibility(r11)
        L83:
            android.view.View r1 = r8.getActionView()
            if (r1 == 0) goto L9f
            com.apple.android.music.profiles.V r2 = new com.apple.android.music.profiles.V
            r3 = 0
            r2.<init>(r12, r3)
            r1.setOnClickListener(r2)
            goto L9f
        L93:
            kotlin.jvm.internal.l.m(r4)
            throw r9
        L97:
            r4 = r1
            android.view.View r1 = r12.f47612d
            if (r1 == 0) goto L134
            r1.setVisibility(r11)
        L9f:
            r1 = 2131362777(0x7f0a03d9, float:1.8345344E38)
            android.view.MenuItem r7 = r13.findItem(r1)
            java.lang.String r1 = "favoriteToolbarTooltipViewLayout"
            if (r7 == 0) goto L127
            boolean r2 = r12.x1()
            if (r2 == 0) goto L10b
            android.view.View r3 = r7.getActionView()
            if (r3 == 0) goto L113
            boolean r2 = r3.isLaidOut()
            if (r2 == 0) goto L102
            boolean r2 = r3.isLayoutRequested()
            if (r2 != 0) goto L102
            android.view.View r2 = r12.f47611c
            if (r2 == 0) goto Lfd
            boolean r4 = r2.isLaidOut()
            if (r4 == 0) goto Lf4
            boolean r4 = r2.isLayoutRequested()
            if (r4 != 0) goto Lf4
            q8.I0 r2 = r12.f47609a
            if (r2 == 0) goto Lf0
            q8.T0 r2 = r2.f70133Y
            com.google.android.material.card.MaterialCardView r2 = r2.f71144X
            r4 = r1
            r1 = r2
            android.view.View r2 = r12.f47611c
            if (r2 == 0) goto Lec
            r6 = 0
            r4 = 0
            r5 = 8
            r0 = r12
            com.apple.android.music.common.BaseActivityFragment.configureTooltipPointer$default(r0, r1, r2, r3, r4, r5, r6)
            r1(r12)
            goto L113
        Lec:
            kotlin.jvm.internal.l.m(r4)
            throw r9
        Lf0:
            kotlin.jvm.internal.l.m(r10)
            throw r9
        Lf4:
            com.apple.android.music.profiles.GenericProfileFragment$e r1 = new com.apple.android.music.profiles.GenericProfileFragment$e
            r1.<init>(r12, r3)
            r2.addOnLayoutChangeListener(r1)
            goto L113
        Lfd:
            r4 = r1
            kotlin.jvm.internal.l.m(r4)
            throw r9
        L102:
            com.apple.android.music.profiles.GenericProfileFragment$d r1 = new com.apple.android.music.profiles.GenericProfileFragment$d
            r1.<init>(r12)
            r3.addOnLayoutChangeListener(r1)
            goto L113
        L10b:
            r4 = r1
            android.view.View r1 = r12.f47611c
            if (r1 == 0) goto L123
            r1.setVisibility(r11)
        L113:
            android.view.View r1 = r7.getActionView()
            if (r1 == 0) goto L122
            com.apple.android.music.common.actionsheet.Q r2 = new com.apple.android.music.common.actionsheet.Q
            r3 = 1
            r2.<init>(r12, r3)
            r1.setOnClickListener(r2)
        L122:
            return
        L123:
            kotlin.jvm.internal.l.m(r4)
            throw r9
        L127:
            r4 = r1
            android.view.View r0 = r12.f47611c
            if (r0 == 0) goto L130
            r0.setVisibility(r11)
            return
        L130:
            kotlin.jvm.internal.l.m(r4)
            throw r9
        L134:
            kotlin.jvm.internal.l.m(r4)
            throw r9
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r3, android.view.ViewGroup r4, android.os.Bundle r5) {
            r2 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.l.g(r3, r0)
            super.onCreateView(r3, r4, r5)
            q8.W2 r5 = androidx.databinding.g.f30585b
            r0 = 2131558531(0x7f0d0083, float:1.874238E38)
            r1 = 0
            androidx.databinding.ViewDataBinding r3 = androidx.databinding.g.d(r3, r0, r4, r1, r5)
            q8.I0 r3 = (p338q8.I0) r3
            r2.f47609a = r3
            r4 = 0
            java.lang.String r5 = "mBinding"
            if (r3 == 0) goto L88
            android.view.View r0 = r3.f30564d
            boolean r1 = r0 instanceof android.view.ViewGroup
            if (r1 == 0) goto L24
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            goto L25
        L24:
            r0 = r4
        L25:
            r2.rootView = r0
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r0 = r3.f70135a0
            r2.f47610b = r0
            q8.T0 r0 = r3.f70133Y
            android.view.View r0 = r0.f30564d
            r2.f47611c = r0
            q8.T0 r3 = r3.f70134Z
            android.view.View r3 = r3.f30564d
            r2.f47612d = r3
            boolean r3 = r2.y1()
            if (r3 != 0) goto L53
            boolean r3 = r2.x1()
            if (r3 != 0) goto L53
            q8.I0 r3 = r2.f47609a
            if (r3 == 0) goto L4f
            androidx.constraintlayout.widget.ConstraintLayout r3 = r3.f70132X
            r5 = 8
            r3.setVisibility(r5)
            goto L53
        L4f:
            kotlin.jvm.internal.l.m(r5)
            throw r4
        L53:
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r3 = r2.f47610b
            if (r3 == 0) goto L82
            androidx.recyclerview.widget.LinearLayoutManager r4 = new androidx.recyclerview.widget.LinearLayoutManager
            r3.getContext()
            r5 = 1
            r4.<init>(r5)
            r3.setLayoutManager(r4)
            com.apple.android.music.profiles.GenericProfileViewModel r3 = r2.getVm()
            java.lang.String r3 = r3.getPlayActivityFeatureName()
            r2.pushPlayActivityFeatureName(r3)
            k7.e r3 = new k7.e
            r3.<init>()
            r2.f47618k = r3
            android.content.Context r3 = r2.getContext()
            N8.q r3 = com.apple.android.music.metrics.b.p(r3)
            r2.f47614f = r3
            android.view.ViewGroup r2 = r2.rootView
            return r2
        L82:
            java.lang.String r2 = "recyclerView"
            kotlin.jvm.internal.l.m(r2)
            throw r4
        L88:
            kotlin.jvm.internal.l.m(r5)
            throw r4
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
            r1 = this;
            r0 = 0
            r1.rootView = r0
            super.onDestroyView()
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    @p020ai.InterfaceC2824d
    public final boolean onOptionsItemSelected(android.view.MenuItem r4) {
            r3 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r4, r0)
            r4.getItemId()
            boolean r0 = r3.isAddMusicMode()
            r1 = 1
            if (r0 == 0) goto L1e
            int r4 = r4.getItemId()
            r0 = 2131363698(0x7f0a0772, float:1.8347212E38)
            if (r4 != r0) goto L1c
            r3.popUntilAddMusicFragment()
            return r1
        L1c:
            r3 = 0
            return r3
        L1e:
            int r0 = r4.getItemId()
            r2 = 16908332(0x102002c, float:2.3877352E-38)
            if (r0 == r2) goto L4c
            r2 = 2131361921(0x7f0a0081, float:1.8343608E38)
            if (r0 == r2) goto L31
            boolean r3 = super.onOptionsItemSelected(r4)
            return r3
        L31:
            com.apple.android.music.profiles.BaseProfileEpoxyController r0 = r3.f47613e
            if (r0 == 0) goto L45
            int r4 = r4.getItemId()
            com.apple.android.music.profiles.GenericProfileViewModel r3 = r3.getVm()
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r3.getData()
            r0.onOptionSelectedToolbar(r4, r3)
            return r1
        L45:
            java.lang.String r3 = "controller"
            kotlin.jvm.internal.l.m(r3)
            r3 = 0
            throw r3
        L4c:
            boolean r3 = super.onOptionsItemSelected(r4)
            return r3
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPause() {
            r1 = this;
            super.onPause()
            com.apple.android.music.profiles.BaseProfileEpoxyController r0 = r1.f47613e
            if (r0 == 0) goto L1a
            com.apple.android.music.profiles.GenericProfileViewModel r0 = r1.getVm()
            com.apple.android.music.profiles.BaseProfileEpoxyController r1 = r1.f47613e
            if (r1 == 0) goto L13
            r0.onSaveInstanceState(r1)
            return
        L13:
            java.lang.String r1 = "controller"
            kotlin.jvm.internal.l.m(r1)
            r1 = 0
            throw r1
        L1a:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    @p020ai.InterfaceC2824d
    public final void onPrepareOptionsMenu(android.view.Menu r6) {
            r5 = this;
            java.lang.String r0 = "menu"
            kotlin.jvm.internal.l.g(r6, r0)
            com.apple.android.music.profiles.GenericProfileViewModel r0 = r5.getVm()
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.getData()
            if (r0 == 0) goto L146
            com.apple.android.music.profiles.GenericProfileViewModel r0 = r5.getVm()
            java.lang.Integer r0 = r0.getType()
            if (r0 != 0) goto L1b
            goto L146
        L1b:
            int r0 = r0.intValue()
            r1 = 6
            if (r0 != r1) goto L146
            r0 = 2131362777(0x7f0a03d9, float:1.8345344E38)
            android.view.MenuItem r0 = r6.findItem(r0)
            r5.u1()
            r1 = 0
            if (r0 == 0) goto L86
            android.view.View r2 = r0.getActionView()
            if (r2 == 0) goto L86
            r3 = 2131362776(0x7f0a03d8, float:1.8345342E38)
            android.view.View r2 = r2.findViewById(r3)
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            if (r2 == 0) goto L86
            boolean r3 = r5.u1()
            if (r3 == 0) goto L56
            android.content.Context r3 = r5.getContext()
            if (r3 == 0) goto L54
            r4 = 2132017749(0x7f140255, float:1.9673785E38)
            java.lang.String r3 = r3.getString(r4)
            goto L63
        L54:
            r3 = r1
            goto L63
        L56:
            android.content.Context r3 = r5.getContext()
            if (r3 == 0) goto L54
            r4 = 2132017747(0x7f140253, float:1.9673781E38)
            java.lang.String r3 = r3.getString(r4)
        L63:
            r2.setContentDescription(r3)
            boolean r3 = r5.u1()
            if (r3 == 0) goto L78
            android.content.Context r3 = r5.requireContext()
            r4 = 2131232230(0x7f0805e6, float:1.8080563E38)
            android.graphics.drawable.Drawable r3 = r3.getDrawable(r4)
            goto L83
        L78:
            android.content.Context r3 = r5.requireContext()
            r4 = 2131232229(0x7f0805e5, float:1.8080561E38)
            android.graphics.drawable.Drawable r3 = r3.getDrawable(r4)
        L83:
            r2.setImageDrawable(r3)
        L86:
            com.apple.android.music.profiles.GenericProfileViewModel r2 = r5.getVm()
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r2.getData()
            r5.A1(r2)
            r2 = 0
            r3 = 1
            if (r0 == 0) goto Lac
            boolean r4 = A.b.g()
            if (r4 == 0) goto La8
            Qb.a r4 = Qb.a.f15781a
            r4.getClass()
            boolean r4 = Qb.a.j()
            if (r4 == 0) goto La8
            r4 = r3
            goto La9
        La8:
            r4 = r2
        La9:
            r0.setVisible(r4)
        Lac:
            r0 = 2131363953(0x7f0a0871, float:1.834773E38)
            android.view.MenuItem r6 = r6.findItem(r0)
            if (r6 == 0) goto Le4
            k7.e r0 = r5.f47618k
            if (r0 == 0) goto Lde
            boolean r0 = r0.a()
            if (r0 == 0) goto Ld9
            com.apple.android.music.profiles.GenericProfileViewModel r0 = r5.getVm()
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.getData()
            if (r0 == 0) goto Ld4
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()
            if (r0 == 0) goto Ld4
            java.lang.String r0 = r0.getClassicalUrl()
            goto Ld5
        Ld4:
            r0 = r1
        Ld5:
            if (r0 == 0) goto Ld9
            r0 = r3
            goto Lda
        Ld9:
            r0 = r2
        Lda:
            r6.setVisible(r0)
            goto Le4
        Lde:
            java.lang.String r5 = "classicalHelper"
            kotlin.jvm.internal.l.m(r5)
            throw r1
        Le4:
            if (r6 == 0) goto L146
            boolean r6 = r6.isVisible()
            if (r6 != r3) goto L146
            boolean r6 = r5.y1()
            if (r6 == 0) goto L146
            boolean r6 = r5.y1()
            if (r6 != 0) goto Lf9
            goto L146
        Lf9:
            android.view.View r6 = r5.f47612d
            java.lang.String r0 = "classicalPrestoTooltipViewLayout"
            if (r6 == 0) goto L142
            int r6 = r6.getVisibility()
            if (r6 == 0) goto L146
            android.view.View r6 = r5.f47612d
            if (r6 == 0) goto L13e
            r6.setVisibility(r2)
            N8.d r6 = r5.impressionLogger
            java.lang.String r0 = p220k7.f.f61884a
            N8.c r6 = r6.e(r0)
            if (r6 != 0) goto L138
            N8.c$b r6 = new N8.c$b
            r6.<init>()
            r6.f13233a = r0
            r6.f13240h = r0
            java.lang.String r1 = "bubbleTip"
            r6.f13234b = r1
            r1 = -1
            r6.f13236d = r1
            long r1 = java.lang.System.currentTimeMillis()
            r6.b(r1)
            N8.c r6 = r6.a()
            N8.d r1 = r5.impressionLogger
            java.lang.String r2 = "0"
            r1.h(r6, r2)
        L138:
            N8.d r5 = r5.impressionLogger
            r5.b(r0)
            return
        L13e:
            kotlin.jvm.internal.l.m(r0)
            throw r1
        L142:
            kotlin.jvm.internal.l.m(r0)
            throw r1
        L146:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(android.os.Bundle r2) {
            r1 = this;
            java.lang.String r0 = "outState"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onSaveInstanceState(r2)
            boolean r0 = r1.isCurrentNavigationDestination()
            if (r0 == 0) goto L1f
            com.apple.android.music.profiles.BaseProfileEpoxyController r1 = r1.f47613e
            if (r1 == 0) goto L1f
            if (r1 == 0) goto L18
            r1.onSaveInstanceState(r2)
            return
        L18:
            java.lang.String r1 = "controller"
            kotlin.jvm.internal.l.m(r1)
            r1 = 0
            throw r1
        L1f:
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
            r4 = this;
            super.onStart()
            com.apple.android.music.profiles.BaseProfileEpoxyController r0 = r4.f47613e
            r1 = 0
            java.lang.String r2 = "controller"
            if (r0 == 0) goto L2b
            N8.d r3 = r4.getMetricImpressionLogger()
            r0.setImpressionLogger(r3)
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r0 = r4.f47610b
            if (r0 == 0) goto L25
            com.apple.android.music.profiles.BaseProfileEpoxyController r4 = r4.f47613e
            if (r4 == 0) goto L21
            com.airbnb.epoxy.s r4 = r4.getAdapter()
            r0.setAdapter(r4)
            return
        L21:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L25:
            java.lang.String r4 = "recyclerView"
            kotlin.jvm.internal.l.m(r4)
            throw r1
        L2b:
            kotlin.jvm.internal.l.m(r2)
            throw r1
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.I0.b
    public final void onTitleViewScrolled(int r2, float r3) {
            r1 = this;
            boolean r0 = r1.isAddMusicMode()
            if (r0 != 0) goto L1d
            r0 = 2131363383(0x7f0a0637, float:1.8346573E38)
            if (r2 != r0) goto L1a
            com.apple.android.music.profiles.BaseProfileEpoxyController r0 = r1.f47613e
            if (r0 == 0) goto L13
            r0.onTitleScrolled(r2, r3)
            goto L1a
        L13:
            java.lang.String r1 = "controller"
            kotlin.jvm.internal.l.m(r1)
            r1 = 0
            throw r1
        L1a:
            super.onTitleViewScrolled(r2, r3)
        L1d:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void refreshViews() {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void reload() {
            r2 = this;
            com.apple.android.music.profiles.GenericProfileViewModel r0 = r2.getVm()
            boolean r1 = r2.isAddMusicMode()
            r0.setAddMusicMode(r1)
            r2.removeErrorPage()
            r2.w1()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadFromFavoriteUpdateEvent(com.apple.android.music.common.v0 r2) {
            r1 = this;
            java.lang.String r0 = "newFavoriteStateItem"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.profiles.GenericProfileViewModel r1 = r1.getVm()
            com.apple.android.music.profiles.GenericProfileViewModel$a r2 = com.apple.android.music.profiles.GenericProfileViewModel.a.GENERIC_PROFILE
            r1.getPageResponse(r2)
            return
    }

    public final void s1() {
            r3 = this;
            android.view.View r0 = r3.f47611c
            if (r0 == 0) goto L2a
            r1 = 8
            r0.setVisibility(r1)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            p202ja.C5107c.f60730Z = r0
            ja.c r1 = p202ja.C5107c.f60731a
            r1.getClass()
            ja.E0 r1 = p202ja.C5107c.f()
            O2.e$a<java.lang.Boolean> r2 = p202ja.C5107c.f60705A
            r1.h(r2, r0)
            N8.d r0 = r3.impressionLogger
            java.lang.String r1 = "FavoriteArtists"
            if (r0 == 0) goto L24
            r0.j(r1)
        L24:
            N8.d r3 = r3.impressionLogger
            r3.l(r1)
            return
        L2a:
            java.lang.String r3 = "favoriteToolbarTooltipViewLayout"
            kotlin.jvm.internal.l.m(r3)
            r3 = 0
            throw r3
    }

    public final boolean t1(com.apple.android.music.mediaapi.models.MediaEntity r4) {
            r3 = this;
            r0 = 1
            if (r4 == 0) goto Lc
            int r1 = r4.getContentType()
            r2 = 45
            if (r1 != r2) goto Lc
            return r0
        Lc:
            r1 = 0
            if (r4 == 0) goto L30
            ai.t r2 = p223ka.d.f62653a
            android.content.Context r3 = r3.getContext()
            java.lang.String r3 = ka.d.a.g(r3, r4)
            if (r3 == 0) goto L28
            int r3 = r3.length()
            if (r3 <= 0) goto L22
            goto L23
        L22:
            r0 = r1
        L23:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r0)
            goto L29
        L28:
            r3 = 0
        L29:
            if (r3 == 0) goto L30
            boolean r3 = r3.booleanValue()
            return r3
        L30:
            return r1
    }

    public final boolean u1() {
            r2 = this;
            com.apple.android.music.profiles.GenericProfileViewModel r0 = r2.getVm()
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.getData()
            if (r0 == 0) goto Ld
            r0.isFavorite()
        Ld:
            com.apple.android.music.profiles.GenericProfileViewModel r0 = r2.getVm()
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.getData()
            if (r0 == 0) goto L20
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r0.getLibraryAttributes()
            if (r0 == 0) goto L20
            r0.getLikeState()
        L20:
            com.apple.android.music.profiles.GenericProfileViewModel r2 = r2.getVm()
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r2.getData()
            r0 = 0
            if (r2 == 0) goto L33
            boolean r2 = r2.isFavorite()
            r1 = 1
            if (r2 != r1) goto L33
            return r1
        L33:
            return r0
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void uncheckCheckboxItemAtPosition(java.lang.String r2, int r3) {
            r1 = this;
            r1.isVisible()
            r1.isResumed()
            androidx.lifecycle.u r3 = r1.getLifecycle()
            androidx.lifecycle.u$b r3 = r3.b()
            java.util.Objects.toString(r3)
            com.apple.android.music.profiles.GenericProfileViewModel r3 = r1.getVm()
            java.util.Set r3 = r3.getSelectedItemIds()
            java.util.Collection r3 = (java.util.Collection) r3
            java.util.Collection r3 = kotlin.jvm.internal.J.a(r3)
            r3.remove(r2)
            com.apple.android.music.profiles.GenericProfileViewModel r2 = r1.getVm()
            androidx.lifecycle.MediatorLiveData r2 = r2.getMGenericProfileResult()
            java.lang.Object r2 = r2.getValue()
            com.apple.android.music.common.T0 r2 = (com.apple.android.music.common.T0) r2
            if (r2 == 0) goto L57
            T r2 = r2.f40704c
            com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
            if (r2 == 0) goto L57
            com.apple.android.music.profiles.BaseProfileEpoxyController r3 = r1.f47613e
            if (r3 == 0) goto L50
            boolean r0 = r1.isAddMusicMode()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            com.apple.android.music.profiles.GenericProfileViewModel r1 = r1.getVm()
            java.util.Set r1 = r1.getSelectedItemIds()
            r3.setData(r2, r0, r1)
            return
        L50:
            java.lang.String r1 = "controller"
            kotlin.jvm.internal.l.m(r1)
            r1 = 0
            throw r1
        L57:
            return
    }

    public final boolean v1() {
            r2 = this;
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r2 = r2.f47610b
            r0 = 0
            if (r2 == 0) goto L1a
            androidx.recyclerview.widget.RecyclerView$f r2 = r2.getAdapter()
            boolean r1 = r2 instanceof com.airbnb.epoxy.C3241s
            if (r1 == 0) goto L10
            r0 = r2
            com.airbnb.epoxy.s r0 = (com.airbnb.epoxy.C3241s) r0
        L10:
            if (r0 == 0) goto L18
            int r2 = r0.l
            if (r2 <= 0) goto L18
            r2 = 1
            return r2
        L18:
            r2 = 0
            return r2
        L1a:
            java.lang.String r2 = "recyclerView"
            kotlin.jvm.internal.l.m(r2)
            throw r0
    }

    public final void w1() {
            r3 = this;
            com.apple.android.music.common.views.Loader r0 = r3.getLoader()
            r1 = 0
            r0.e(r1)
            com.apple.android.music.profiles.U r0 = r3.f47615g
            if (r0 == 0) goto L34
            com.apple.android.music.profiles.GenericProfileViewModel r1 = r3.getVm()
            androidx.lifecycle.MediatorLiveData r1 = r1.getMGenericProfileResult()
            androidx.lifecycle.C r2 = r3.getViewLifecycleOwner()
            r1.observe(r2, r0)
            boolean r0 = r3.isAddMusicMode()
            if (r0 == 0) goto L2b
            com.apple.android.music.profiles.GenericProfileViewModel r0 = r3.getVm()
            com.apple.android.music.profiles.GenericProfileViewModel$a r1 = com.apple.android.music.profiles.GenericProfileViewModel.a.SIMPLIFIED_RESPONSE
            r0.getPageResponse(r1)
            goto L34
        L2b:
            com.apple.android.music.profiles.GenericProfileViewModel r0 = r3.getVm()
            com.apple.android.music.profiles.GenericProfileViewModel$a r1 = com.apple.android.music.profiles.GenericProfileViewModel.a.GENERIC_PROFILE
            r0.getPageResponse(r1)
        L34:
            com.apple.android.music.collection.mediaapi.fragment.k r0 = r3.f47616h
            if (r0 == 0) goto L47
            com.apple.android.music.profiles.GenericProfileViewModel r1 = r3.getVm()
            androidx.lifecycle.MutableLiveData r1 = r1.getInvalidateMenuOptions()
            androidx.lifecycle.C r2 = r3.getViewLifecycleOwner()
            r1.observe(r2, r0)
        L47:
            com.apple.android.music.commerce.activities.j r0 = r3.f47617j
            if (r0 == 0) goto L5a
            com.apple.android.music.profiles.GenericProfileViewModel r1 = r3.getVm()
            androidx.lifecycle.MutableLiveData r1 = r1.getPushNotificationEnablerError()
            androidx.lifecycle.C r3 = r3.getViewLifecycleOwner()
            r1.observe(r3, r0)
        L5a:
            return
    }

    public final boolean x1() {
            r1 = this;
            boolean r0 = p202ja.C5107c.d()
            if (r0 != 0) goto L1f
            boolean r0 = A.b.g()
            if (r0 == 0) goto L1f
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            boolean r0 = Qb.a.j()
            if (r0 == 0) goto L1f
            boolean r1 = r1.isAddMusicMode()
            if (r1 != 0) goto L1f
            r1 = 1
            return r1
        L1f:
            r1 = 0
            return r1
    }

    public final boolean y1() {
            r1 = this;
            boolean r0 = r1.x1()
            if (r0 != 0) goto L14
            boolean r0 = p202ja.C5107c.c()
            if (r0 != 0) goto L14
            boolean r1 = r1.isAddMusicMode()
            if (r1 != 0) goto L14
            r1 = 1
            return r1
        L14:
            r1 = 0
            return r1
    }

    public final void z1(com.apple.android.music.pushnotifications.fragment.NotificationUpsellType r4) {
            r3 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            com.apple.android.music.navigation.NavigationIntentFragmentRequestCode r1 = com.apple.android.music.navigation.NavigationIntentFragmentRequestCode.DIALOG_NOTIFICATIONS_UPSELL
            java.lang.String r2 = "dialog_overlay"
            r0.putSerializable(r2, r1)
            java.lang.String r1 = "notificationUpsellDialogType"
            r0.putSerializable(r1, r4)
            java.lang.String r4 = "intent_key_content_type"
            r1 = 6
            r0.putInt(r4, r1)
            int r4 = com.apple.android.music.utils.f1.f51264a
            java.lang.String r4 = "startEnterTransition"
            r1 = 2130771988(0x7f010014, float:1.7147082E38)
            r0.putInt(r4, r1)
            java.lang.String r4 = "startExitTransition"
            r1 = 2130771982(0x7f01000e, float:1.714707E38)
            r0.putInt(r4, r1)
            java.lang.String r4 = "finishEnterTransition"
            r0.putInt(r4, r1)
            java.lang.String r4 = "finishExitTransition"
            r1 = 2130771983(0x7f01000f, float:1.7147072E38)
            r0.putInt(r4, r1)
            android.content.Context r3 = r3.getContext()
            if (r3 != 0) goto L3d
            goto L5d
        L3d:
            M9.i r4 = M9.i.a()
            r4.getClass()
            boolean r4 = r3 instanceof M9.m
            if (r4 == 0) goto L5d
            java.lang.Class<com.apple.android.music.navigation.NavigationIntentFragmentRequestCode> r4 = com.apple.android.music.navigation.NavigationIntentFragmentRequestCode.class
            java.io.Serializable r4 = com.apple.android.music.utils.ExtensionsKt.l(r0, r2, r4)
            com.apple.android.music.navigation.NavigationIntentFragmentRequestCode r4 = (com.apple.android.music.navigation.NavigationIntentFragmentRequestCode) r4
            androidx.fragment.app.o r4 = com.apple.android.music.navigation.NavigationIntentFragmentRequestCode.getFragmentForRequestCode(r4)
            M9.q r1 = new M9.q
            r2 = 0
            r1.<init>(r2)
            M9.i.b(r3, r4, r0, r1)
        L5d:
            return
    }
}
