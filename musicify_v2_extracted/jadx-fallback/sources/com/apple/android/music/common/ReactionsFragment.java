package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/common/ReactionsFragment;", "Lcom/google/android/material/bottomsheet/c;", "<init>", "()V", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReactionsFragment extends com.google.android.material.bottomsheet.c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f40627g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p338q8.AbstractC5940i5 f40628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.lifecycle.d0 f40629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.lifecycle.d0 f40630c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public android.support.v4.media.session.MediaControllerCompat f40631d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.apple.android.music.common.ReactionsFragment.a f40632e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f40633f;

    /* JADX INFO: compiled from: MusicApp */
    public final class a extends android.support.v4.media.session.MediaControllerCompat.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.ReactionsFragment f40634d;

        public a(com.apple.android.music.common.ReactionsFragment r1) {
                r0 = this;
                r0.f40634d = r1
                r0.<init>()
                return
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.a
        public final void a(android.support.v4.media.MediaMetadataCompat r5) {
                r4 = this;
                if (r5 == 0) goto L11
                android.os.Bundle r5 = r5.f29199a
                r0 = 0
                java.lang.String r2 = "com.apple.android.music.playback.metadata.PLAYLIST_ITEM_PERSISTENT_ID"
                long r0 = r5.getLong(r2, r0)
                java.lang.Long r5 = java.lang.Long.valueOf(r0)
                goto L12
            L11:
                r5 = 0
            L12:
                if (r5 == 0) goto L33
                com.apple.android.music.common.ReactionsFragment r4 = r4.f40634d
                com.apple.android.music.common.actionsheet.ReactionsViewModel r0 = r4.d1()
                long r0 = r0.getTrackPlaylistItemPid()
                long r2 = r5.longValue()
                int r5 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r5 == 0) goto L33
                com.apple.android.music.common.actionsheet.ReactionsViewModel r5 = r4.d1()
                r5.getTrackPlaylistItemPid()
                r5 = 0
                r4.f40633f = r5
                com.apple.android.music.utils.ExtensionsKt.w(r4)
            L33:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends androidx.viewpager2.widget.ViewPager2.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.viewpager2.widget.ViewPager2 f40635a;

        public b(androidx.viewpager2.widget.ViewPager2 r1) {
                r0 = this;
                r0.f40635a = r1
                r0.<init>()
                return
        }

        @Override // androidx.viewpager2.widget.ViewPager2.g
        public final void b(float r1, int r2, int r3) {
                r0 = this;
                if (r2 <= 0) goto L1a
                r2 = 0
                int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
                if (r1 != 0) goto L1a
                if (r3 != 0) goto L1a
                androidx.viewpager2.widget.ViewPager2 r0 = r0.f40635a
                android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
                r2 = 0
                android.view.View r0 = r0.getChildAt(r2)
                int r0 = r0.getHeight()
                r1.height = r0
            L1a:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.ReactionsFragment f40636a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f40637b;

        public c(com.apple.android.music.common.ReactionsFragment r1, p020ai.k r2) {
                r0 = this;
                r0.f40636a = r1
                r0.f40637b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f40637b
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
                com.apple.android.music.common.ReactionsFragment r2 = r2.f40636a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.ReactionsFragment f40638a;

        public d(com.apple.android.music.common.ReactionsFragment r1) {
                r0 = this;
                r0.f40638a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.common.ReactionsFragment r0 = r0.f40638a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.ReactionsFragment.d f40639a;

        public e(com.apple.android.music.common.ReactionsFragment.d r1) {
                r0 = this;
                r0.f40639a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.common.ReactionsFragment$d r0 = r0.f40639a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f40640a;

        public f(p020ai.k r1) {
                r0 = this;
                r0.f40640a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f40640a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f40641a;

        public g(p020ai.k r1) {
                r0 = this;
                r0.f40641a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f40641a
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
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.ReactionsFragment f40642a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f40643b;

        public h(com.apple.android.music.common.ReactionsFragment r1, p020ai.k r2) {
                r0 = this;
                r0.f40642a = r1
                r0.f40643b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f40643b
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
                com.apple.android.music.common.ReactionsFragment r2 = r2.f40642a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.ReactionsFragment f40644a;

        public i(com.apple.android.music.common.ReactionsFragment r1) {
                r0 = this;
                r0.f40644a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.common.ReactionsFragment r0 = r0.f40644a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.ReactionsFragment.i f40645a;

        public j(com.apple.android.music.common.ReactionsFragment.i r1) {
                r0 = this;
                r0.f40645a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.common.ReactionsFragment$i r0 = r0.f40645a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f40646a;

        public k(p020ai.k r1) {
                r0 = this;
                r0.f40646a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f40646a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f40647a;

        public l(p020ai.k r1) {
                r0 = this;
                r0.f40647a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f40647a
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

    public ReactionsFragment() {
            r7 = this;
            r7.<init>()
            com.apple.android.music.common.ReactionsFragment$d r0 = new com.apple.android.music.common.ReactionsFragment$d
            r0.<init>(r7)
            ai.m r1 = p020ai.m.NONE
            com.apple.android.music.common.ReactionsFragment$e r2 = new com.apple.android.music.common.ReactionsFragment$e
            r2.<init>(r0)
            ai.k r0 = p020ai.l.a(r1, r2)
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.common.actionsheet.ReactionsViewModel> r3 = com.apple.android.music.common.actionsheet.ReactionsViewModel.class
            vi.d r3 = r2.b(r3)
            com.apple.android.music.common.ReactionsFragment$f r4 = new com.apple.android.music.common.ReactionsFragment$f
            r4.<init>(r0)
            com.apple.android.music.common.ReactionsFragment$g r5 = new com.apple.android.music.common.ReactionsFragment$g
            r5.<init>(r0)
            com.apple.android.music.common.ReactionsFragment$h r6 = new com.apple.android.music.common.ReactionsFragment$h
            r6.<init>(r7, r0)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r7, r3, r4, r5, r6)
            r7.f40629b = r0
            com.apple.android.music.common.ReactionsFragment$i r0 = new com.apple.android.music.common.ReactionsFragment$i
            r0.<init>(r7)
            com.apple.android.music.common.ReactionsFragment$j r3 = new com.apple.android.music.common.ReactionsFragment$j
            r3.<init>(r0)
            ai.k r0 = p020ai.l.a(r1, r3)
            java.lang.Class<com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel> r1 = com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel.class
            vi.d r1 = r2.b(r1)
            com.apple.android.music.common.ReactionsFragment$k r2 = new com.apple.android.music.common.ReactionsFragment$k
            r2.<init>(r0)
            com.apple.android.music.common.ReactionsFragment$l r3 = new com.apple.android.music.common.ReactionsFragment$l
            r3.<init>(r0)
            com.apple.android.music.common.ReactionsFragment$c r4 = new com.apple.android.music.common.ReactionsFragment$c
            r4.<init>(r7, r0)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r7, r1, r2, r3, r4)
            r7.f40630c = r0
            com.apple.android.music.common.ReactionsFragment$a r0 = new com.apple.android.music.common.ReactionsFragment$a
            r0.<init>(r7)
            r7.f40632e = r0
            r0 = 1
            r7.f40633f = r0
            return
    }

    public final com.apple.android.music.common.actionsheet.ReactionsViewModel d1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f40629b
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.actionsheet.ReactionsViewModel r0 = (com.apple.android.music.common.actionsheet.ReactionsViewModel) r0
            return r0
    }

    public final void e1(java.util.List<java.lang.String> r8) {
            r7 = this;
            q8.i5 r0 = r7.f40628a
            r1 = 0
            java.lang.String r2 = "binding"
            if (r0 == 0) goto L8a
            com.apple.android.music.player.viewmodel.EmojiBar r0 = r0.f72584X
            int r0 = r0.getRight()
            q8.i5 r3 = r7.f40628a
            if (r3 == 0) goto L86
            com.apple.android.music.player.viewmodel.EmojiBar r3 = r3.f72584X
            int r3 = r3.getWidth()
            int r3 = r3 / 2
            int r0 = r0 - r3
            q8.i5 r3 = r7.f40628a
            if (r3 == 0) goto L82
            com.apple.android.music.player.viewmodel.EmojiBar r3 = r3.f72584X
            int r3 = r3.getTop()
            android.content.Context r4 = r7.getContext()
            int r4 = com.apple.android.music.utils.f1.i(r4)
            int r3 = r3 - r4
            android.content.res.Resources r4 = r7.getResources()
            r5 = 2131165414(0x7f0700e6, float:1.7945044E38)
            int r4 = r4.getDimensionPixelSize(r5)
            int r3 = r3 - r4
            com.apple.android.music.common.EmojiModel r4 = new com.apple.android.music.common.EmojiModel
            float r0 = (float) r0
            android.content.Context r5 = r7.getContext()
            float r0 = com.apple.android.music.utils.f1.c(r0, r5)
            int r0 = (int) r0
            android.content.res.Resources r5 = r7.getResources()
            r6 = 2131427449(0x7f0b0079, float:1.8476515E38)
            int r5 = r5.getInteger(r6)
            int r5 = r5 / 2
            int r0 = r0 - r5
            float r3 = (float) r3
            android.content.Context r5 = r7.getContext()
            float r3 = com.apple.android.music.utils.f1.c(r3, r5)
            int r3 = (int) r3
            r4.<init>(r8, r0, r3)
            com.apple.android.music.common.views.Z r8 = new com.apple.android.music.common.views.Z
            android.content.Context r0 = r7.requireContext()
            java.lang.String r3 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r0, r3)
            Ba.c0 r3 = new Ba.c0
            r5 = 5
            r3.<init>(r7, r5)
            r8.<init>(r0, r4, r3)
            q8.i5 r7 = r7.f40628a
            if (r7 == 0) goto L7e
            androidx.constraintlayout.widget.ConstraintLayout r7 = r7.f72585Y
            r7.addView(r8)
            return
        L7e:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L82:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L86:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L8a:
            kotlin.jvm.internal.l.m(r2)
            throw r1
    }

    @Override // androidx.fragment.app.DialogFragment
    public final int getTheme() {
            r0 = this;
            r0 = 2132083057(0x7f150171, float:1.9806246E38)
            return r0
    }

    @Override // com.google.android.material.bottomsheet.c, p212k.s, androidx.fragment.app.DialogFragment
    public final android.app.Dialog onCreateDialog(android.os.Bundle r3) {
            r2 = this;
            com.apple.android.music.common.actionsheet.v r3 = new com.apple.android.music.common.actionsheet.v
            android.content.Context r2 = r2.requireContext()
            r0 = 2132083057(0x7f150171, float:1.9806246E38)
            r3.<init>(r2, r0)
            android.view.Window r2 = r3.getWindow()
            if (r2 == 0) goto L20
            android.content.Context r0 = r2.getContext()
            r1 = 2131099698(0x7f060032, float:1.7811757E38)
            int r0 = r0.getColor(r1)
            r2.setNavigationBarColor(r0)
        L20:
            return r3
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r6, android.view.ViewGroup r7, android.os.Bundle r8) {
            r5 = this;
            java.lang.String r8 = "inflater"
            kotlin.jvm.internal.l.g(r6, r8)
            q8.W2 r8 = androidx.databinding.g.f30585b
            r0 = 2131558998(0x7f0d0256, float:1.8743328E38)
            r1 = 1
            androidx.databinding.ViewDataBinding r6 = androidx.databinding.g.d(r6, r0, r7, r1, r8)
            q8.i5 r6 = (p338q8.AbstractC5940i5) r6
            r5.f40628a = r6
            r7 = 0
            java.lang.String r8 = "binding"
            if (r6 == 0) goto Ld6
            com.google.android.material.tabs.TabLayout r6 = r6.f72587a0
            java.lang.String r0 = "tabLayout"
            kotlin.jvm.internal.l.f(r6, r0)
            q8.i5 r0 = r5.f40628a
            if (r0 == 0) goto Ld2
            androidx.viewpager2.widget.ViewPager2 r0 = r0.f72586Z
            java.lang.String r2 = "pager"
            kotlin.jvm.internal.l.f(r0, r2)
            q8.i5 r2 = r5.f40628a
            if (r2 == 0) goto Lce
            androidx.constraintlayout.widget.ConstraintLayout r2 = r2.f72585Y
            java.lang.String r3 = "layoutReactionsBaseLayout"
            kotlin.jvm.internal.l.f(r2, r3)
            com.apple.android.music.commerce.fragments.t r3 = new com.apple.android.music.commerce.fragments.t
            r4 = 1
            r3.<init>(r5, r4)
            r2.setOnClickListener(r3)
            com.apple.android.music.common.actionsheet.ReactionsViewModel r2 = r5.d1()
            android.os.Bundle r3 = r5.getArguments()
            r2.parseArguments(r3)
            com.apple.android.music.common.z0 r2 = new com.apple.android.music.common.z0
            com.apple.android.music.common.actionsheet.ReactionsViewModel r3 = r5.d1()
            r2.<init>(r5, r3)
            r0.setAdapter(r2)
            com.apple.android.music.common.ReactionsFragment$b r2 = new com.apple.android.music.common.ReactionsFragment$b
            r2.<init>(r0)
            r0.b(r2)
            com.google.android.material.tabs.c r2 = new com.google.android.material.tabs.c
            J4.o3 r3 = new J4.o3
            r4 = 2
            r3.<init>(r5, r4)
            r2.<init>(r6, r0, r1, r3)
            r2.a()
            com.apple.android.music.common.actionsheet.ReactionsViewModel r6 = r5.d1()
            androidx.lifecycle.H r6 = r6.getCurrentUsersReactionLiveData()
            androidx.lifecycle.C r1 = r5.getViewLifecycleOwner()
            Gj.l r2 = new Gj.l
            r3 = 4
            r2.<init>(r5, r3)
            com.apple.android.music.common.ReactionsFragment$sam$androidx_lifecycle_Observer$0 r3 = new com.apple.android.music.common.ReactionsFragment$sam$androidx_lifecycle_Observer$0
            r3.<init>(r2)
            r6.observe(r1, r3)
            q8.i5 r6 = r5.f40628a
            if (r6 == 0) goto Lca
            com.apple.android.music.player.viewmodel.EmojiBar r6 = r6.f72584X
            androidx.lifecycle.MutableLiveData r6 = r6.getOnEmojiBarEmojiSelectedLiveData()
            androidx.lifecycle.C r1 = r5.getViewLifecycleOwner()
            com.apple.android.music.common.A0 r2 = new com.apple.android.music.common.A0
            r2.<init>(r5)
            com.apple.android.music.common.ReactionsFragment$sam$androidx_lifecycle_Observer$0 r3 = new com.apple.android.music.common.ReactionsFragment$sam$androidx_lifecycle_Observer$0
            r3.<init>(r2)
            r6.observe(r1, r3)
            com.apple.android.music.common.actionsheet.ReactionsViewModel r6 = r5.d1()
            androidx.lifecycle.H r6 = r6.getCollabPageLiveData()
            androidx.lifecycle.C r1 = r5.getViewLifecycleOwner()
            Ba.a0 r2 = new Ba.a0
            r3 = 6
            r2.<init>(r0, r3)
            com.apple.android.music.common.ReactionsFragment$sam$androidx_lifecycle_Observer$0 r0 = new com.apple.android.music.common.ReactionsFragment$sam$androidx_lifecycle_Observer$0
            r0.<init>(r2)
            r6.observe(r1, r0)
            q8.i5 r5 = r5.f40628a
            if (r5 == 0) goto Lc6
            android.view.View r5 = r5.f30564d
            java.lang.String r6 = "getRoot(...)"
            kotlin.jvm.internal.l.f(r5, r6)
            return r5
        Lc6:
            kotlin.jvm.internal.l.m(r8)
            throw r7
        Lca:
            kotlin.jvm.internal.l.m(r8)
            throw r7
        Lce:
            kotlin.jvm.internal.l.m(r8)
            throw r7
        Ld2:
            kotlin.jvm.internal.l.m(r8)
            throw r7
        Ld6:
            kotlin.jvm.internal.l.m(r8)
            throw r7
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroy() {
            r3 = this;
            super.onDestroy()
            boolean r0 = r3.f40633f
            if (r0 == 0) goto L41
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            com.apple.android.music.common.actionsheet.ReactionsViewModel r1 = r3.d1()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r1.getLatestReaction()
            if (r1 == 0) goto L1f
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r1.getAttributes()
            if (r1 == 0) goto L1f
            r1.getReaction()
        L1f:
            com.apple.android.music.common.actionsheet.ReactionsViewModel r1 = r3.d1()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r1.getLatestReaction()
            if (r1 == 0) goto L34
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r1.getAttributes()
            if (r1 == 0) goto L34
            java.lang.String r1 = r1.getReaction()
            goto L35
        L34:
            r1 = 0
        L35:
            java.lang.String r2 = "reaction_fragment_latest"
            r0.putString(r2, r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.String r1 = "reaction_fragment"
            p221k8.V.d(r0, r3, r1)
        L41:
            return
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
            r3 = this;
            super.onStart()
            android.support.v4.media.session.MediaControllerCompat r0 = r3.f40631d
            r1 = 0
            if (r0 != 0) goto L16
            androidx.fragment.app.t r0 = r3.getActivity()
            if (r0 == 0) goto L13
            android.support.v4.media.session.MediaControllerCompat r0 = android.support.v4.media.session.MediaControllerCompat.a(r0)
            goto L14
        L13:
            r0 = r1
        L14:
            r3.f40631d = r0
        L16:
            android.support.v4.media.session.MediaControllerCompat r0 = r3.f40631d
            com.apple.android.music.common.ReactionsFragment$a r2 = r3.f40632e
            if (r0 == 0) goto L1f
            r0.e(r2)
        L1f:
            android.support.v4.media.session.MediaControllerCompat r3 = r3.f40631d
            if (r3 == 0) goto L26
            r3.d(r2, r1)
        L26:
            return
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStop() {
            r1 = this;
            super.onStop()
            android.support.v4.media.session.MediaControllerCompat r0 = r1.f40631d
            if (r0 == 0) goto Lc
            com.apple.android.music.common.ReactionsFragment$a r1 = r1.f40632e
            r0.e(r1)
        Lc:
            return
    }
}
