package com.apple.android.music.room;

import com.airbnb.epoxy.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/apple/android/music/room/BaseMediaApiRoomFragment;", "T", "Lcom/airbnb/epoxy/r;", "U", "Lcom/apple/android/music/common/BaseActivityFragment;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BaseMediaApiRoomFragment<T, U extends com.airbnb.epoxy.r> extends com.apple.android.music.common.BaseActivityFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f48552f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.d0 f48553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p338q8.AbstractC6023n4 f48554b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public U f48555c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.Integer f48556d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.lang.String f48557e;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f48558a = null;

        static {
                com.apple.android.music.common.U0[] r0 = com.apple.android.music.common.U0.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.SUCCESS     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.NETWORK_FAIL     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.FAIL     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.FAIL_RETRY_SUGGESTED     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                com.apple.android.music.room.BaseMediaApiRoomFragment.a.f48558a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.room.BaseMediaApiRoomFragment<T, U> f48559a;

        public b(com.apple.android.music.room.BaseMediaApiRoomFragment<T, U> r1) {
                r0 = this;
                r0.<init>()
                r0.f48559a = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r3, java.lang.Integer r4) {
                r2 = this;
                z0.n r3 = (p506z0.InterfaceC6988n) r3
                java.lang.Number r4 = (java.lang.Number) r4
                int r4 = r4.intValue()
                r4 = r4 & 3
                r0 = 2
                if (r4 != r0) goto L18
                boolean r4 = r3.j()
                if (r4 != 0) goto L14
                goto L18
            L14:
                r3.I()
                goto L2d
            L18:
                com.apple.android.music.room.a r4 = new com.apple.android.music.room.a
                com.apple.android.music.room.BaseMediaApiRoomFragment<T, U extends com.airbnb.epoxy.r> r2 = r2.f48559a
                r4.<init>(r2)
                r2 = -1568996815(0xffffffffa27b0231, float:-3.4018003E-18)
                r0 = 1
                H0.h r2 = H0.i.c(r2, r0, r4, r3)
                r4 = 48
                r1 = 0
                p036bc.e.b(r1, r2, r3, r4, r0)
            L2d:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends com.apple.android.music.common.F0 {
        public final /* synthetic */ com.apple.android.music.room.BaseMediaApiRoomFragment<T, U> l;

        public c(int r1, com.apple.android.music.room.BaseMediaApiRoomFragment<T, U> r2, int r3, int r4, int r5) {
                r0 = this;
                r0.l = r2
                r0.<init>(r1, r3, r4, r5)
                return
        }

        @Override // com.apple.android.music.common.F0, androidx.recyclerview.widget.RecyclerView.m
        public final void f(android.graphics.Rect r2, android.view.View r3, androidx.recyclerview.widget.RecyclerView r4, androidx.recyclerview.widget.RecyclerView.z r5) {
                r1 = this;
                java.lang.String r0 = "outRect"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "view"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "parent"
                kotlin.jvm.internal.l.g(r4, r0)
                java.lang.String r0 = "state"
                kotlin.jvm.internal.l.g(r5, r0)
                super.f(r2, r3, r4, r5)
                com.apple.android.music.room.BaseMediaApiRoomFragment<T, U extends com.airbnb.epoxy.r> r1 = r1.l
                r1.getRecyclerView()
                int r4 = androidx.recyclerview.widget.RecyclerView.M(r3)
                android.view.ViewGroup$LayoutParams r5 = r3.getLayoutParams()
                java.lang.String r0 = "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager.LayoutParams"
                kotlin.jvm.internal.l.e(r5, r0)
                androidx.recyclerview.widget.GridLayoutManager$b r5 = (androidx.recyclerview.widget.GridLayoutManager.b) r5
                boolean r1 = r1.y1()
                if (r1 == 0) goto L33
                int r4 = r4 + (-1)
            L33:
                int r1 = r5.f33065e
                if (r4 != r1) goto L44
                android.content.res.Resources r1 = r3.getResources()
                r3 = 2131166195(0x7f0703f3, float:1.7946628E38)
                int r1 = r1.getDimensionPixelSize(r3)
                r2.top = r1
            L44:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends com.apple.android.music.common.F0 {
        public final /* synthetic */ com.apple.android.music.room.BaseMediaApiRoomFragment<T, U> l;

        public d(int r1, com.apple.android.music.room.BaseMediaApiRoomFragment<T, U> r2, int r3, int r4, int r5) {
                r0 = this;
                r0.l = r2
                r0.<init>(r1, r3, r4, r5)
                return
        }

        @Override // com.apple.android.music.common.F0, androidx.recyclerview.widget.RecyclerView.m
        public final void f(android.graphics.Rect r2, android.view.View r3, androidx.recyclerview.widget.RecyclerView r4, androidx.recyclerview.widget.RecyclerView.z r5) {
                r1 = this;
                java.lang.String r0 = "outRect"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "view"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "parent"
                kotlin.jvm.internal.l.g(r4, r0)
                java.lang.String r0 = "state"
                kotlin.jvm.internal.l.g(r5, r0)
                super.f(r2, r3, r4, r5)
                com.apple.android.music.room.BaseMediaApiRoomFragment<T, U extends com.airbnb.epoxy.r> r1 = r1.l
                r1.getRecyclerView()
                int r4 = androidx.recyclerview.widget.RecyclerView.M(r3)
                boolean r1 = r1.y1()
                if (r1 == 0) goto L28
                int r4 = r4 + (-1)
            L28:
                if (r4 != 0) goto L37
                android.content.res.Resources r1 = r3.getResources()
                r3 = 2131166195(0x7f0703f3, float:1.7946628E38)
                int r1 = r1.getDimensionPixelSize(r3)
                r2.top = r1
            L37:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.room.BaseMediaApiRoomFragment f48560a;

        public e(com.apple.android.music.room.BaseMediaApiRoomFragment r1) {
                r0 = this;
                r0.f48560a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.room.BaseMediaApiRoomFragment r0 = r0.f48560a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.room.BaseMediaApiRoomFragment f48561a;

        public f(com.apple.android.music.room.BaseMediaApiRoomFragment r1) {
                r0 = this;
                r0.f48561a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.room.BaseMediaApiRoomFragment r0 = r0.f48561a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.room.BaseMediaApiRoomFragment f48562a;

        public g(com.apple.android.music.room.BaseMediaApiRoomFragment r1) {
                r0 = this;
                r0.f48562a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.room.BaseMediaApiRoomFragment r1 = r1.f48562a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    public BaseMediaApiRoomFragment() {
            r4 = this;
            r4.<init>()
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.viewmodel.SocialBadgingViewModel> r1 = com.apple.android.music.viewmodel.SocialBadgingViewModel.class
            vi.d r0 = r0.b(r1)
            com.apple.android.music.room.BaseMediaApiRoomFragment$e r1 = new com.apple.android.music.room.BaseMediaApiRoomFragment$e
            r1.<init>(r4)
            com.apple.android.music.room.BaseMediaApiRoomFragment$f r2 = new com.apple.android.music.room.BaseMediaApiRoomFragment$f
            r2.<init>(r4)
            com.apple.android.music.room.BaseMediaApiRoomFragment$g r3 = new com.apple.android.music.room.BaseMediaApiRoomFragment$g
            r3.<init>(r4)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r4, r0, r1, r2, r3)
            r4.f48553a = r0
            return
    }

    public boolean A1() {
            r1 = this;
            java.lang.Integer r1 = r1.f48556d
            if (r1 != 0) goto L5
            goto Ld
        L5:
            int r1 = r1.intValue()
            r0 = 1
            if (r1 != r0) goto Ld
            return r0
        Ld:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean adapterAllowsExternalRefresh() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageType() {
            r0 = this;
            java.lang.String r0 = "SeeAll"
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final androidx.recyclerview.widget.RecyclerView getRecyclerView() {
            r1 = this;
            q8.n4 r1 = r1.f48554b
            if (r1 == 0) goto Lc
            java.lang.String r0 = "roomEpoxyRecycler"
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r1 = r1.f73038a0
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
        Lc:
            java.lang.String r1 = "mBinding"
            kotlin.jvm.internal.l.m(r1)
            r1 = 0
            throw r1
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final boolean isMetricImpressionEnabled() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onActivityCreated(android.os.Bundle r2) {
            r1 = this;
            super.onActivityCreated(r2)
            if (r2 == 0) goto L15
            java.lang.String r0 = "saved_state_view_holders"
            boolean r0 = r2.containsKey(r0)
            if (r0 == 0) goto L15
            U extends com.airbnb.epoxy.r r1 = r1.f48555c
            if (r1 == 0) goto L14
            r1.onRestoreInstanceState(r2)
        L14:
            return
        L15:
            com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel r2 = r1.u1()
            U extends com.airbnb.epoxy.r r1 = r1.f48555c
            r2.onRestoreInstanceState(r1)
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onAttach(android.content.Context r2) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onAttach(r2)
            com.apple.android.music.viewmodel.SocialBadgingViewModel r1 = r1.t1()
            r2 = 1
            r1.reload(r2)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public android.view.View onCreateView(android.view.LayoutInflater r10, android.view.ViewGroup r11, android.os.Bundle r12) {
            r9 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.l.g(r10, r0)
            super.onCreateView(r10, r11, r12)
            java.lang.String r12 = "room"
            r9.pushPlayActivityFeatureName(r12)
            boolean r12 = r9.isAddMusicMode()
            r0 = 0
            r1 = 1
            if (r12 == 0) goto L23
            android.os.Bundle r12 = r9.getArguments()
            if (r12 == 0) goto L23
            boolean r12 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r12)
            if (r12 != r1) goto L23
            r12 = r1
            goto L24
        L23:
            r12 = r0
        L24:
            q8.W2 r2 = androidx.databinding.g.f30585b
            r3 = 2131558969(0x7f0d0239, float:1.8743269E38)
            androidx.databinding.ViewDataBinding r10 = androidx.databinding.g.d(r10, r3, r11, r0, r2)
            q8.n4 r10 = (p338q8.AbstractC6023n4) r10
            r9.f48554b = r10
            r11 = 0
            java.lang.String r2 = "mBinding"
            if (r10 == 0) goto Le9
            androidx.compose.ui.platform.ComposeView r10 = r10.f73037Z
            if (r12 == 0) goto L43
            kotlin.jvm.internal.l.d(r10)
            r3 = 8
            r10.setVisibility(r3)
            goto L58
        L43:
            p1.i1$c r3 = p1.i1.c.f67935a
            r10.setViewCompositionStrategy(r3)
            com.apple.android.music.room.BaseMediaApiRoomFragment$b r3 = new com.apple.android.music.room.BaseMediaApiRoomFragment$b
            r3.<init>(r9)
            H0.h r4 = new H0.h
            r5 = 1739647491(0x67b0ea03, float:1.6709065E24)
            r4.<init>(r5, r3, r1)
            r10.setContent(r4)
        L58:
            android.os.Bundle r10 = r9.getArguments()
            if (r10 == 0) goto L69
            java.lang.String r3 = "titleOfPage"
            java.lang.String r10 = r10.getString(r3)
            if (r10 == 0) goto L69
            if (r12 != 0) goto L69
            goto L6a
        L69:
            r10 = r11
        L6a:
            r9.f48557e = r10
            com.airbnb.epoxy.r r10 = r9.r1(r10)
            q8.n4 r12 = r9.f48554b
            if (r12 == 0) goto Le5
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r12 = r12.f73038a0
            r12.setController(r10)
            r9.f48555c = r10
            int r4 = r9.w1()
            if (r4 <= r1) goto Lbd
            U extends com.airbnb.epoxy.r r10 = r9.f48555c
            if (r10 == 0) goto L88
            r10.setSpanCount(r4)
        L88:
            androidx.recyclerview.widget.GridLayoutManager r10 = new androidx.recyclerview.widget.GridLayoutManager
            r9.getActivity()
            r10.<init>(r4)
            U extends com.airbnb.epoxy.r r12 = r9.f48555c
            if (r12 == 0) goto L99
            androidx.recyclerview.widget.GridLayoutManager$c r12 = r12.getSpanSizeLookup()
            goto L9a
        L99:
            r12 = r11
        L9a:
            r10.f33063n0 = r12
            androidx.recyclerview.widget.RecyclerView r12 = r9.getRecyclerView()
            r12.setLayoutManager(r10)
            androidx.recyclerview.widget.RecyclerView r10 = r9.getRecyclerView()
            int r6 = r9.x1()
            int r7 = r9.v1()
            int r8 = r9.s1()
            com.apple.android.music.room.BaseMediaApiRoomFragment$c r3 = new com.apple.android.music.room.BaseMediaApiRoomFragment$c
            r5 = r9
            r3.<init>(r4, r5, r6, r7, r8)
            r10.g(r3)
            goto Lda
        Lbd:
            r5 = r9
            androidx.recyclerview.widget.RecyclerView r9 = r5.getRecyclerView()
            int r6 = r5.x1()
            int r7 = r5.v1()
            int r8 = r5.s1()
            com.apple.android.music.room.BaseMediaApiRoomFragment$d r3 = new com.apple.android.music.room.BaseMediaApiRoomFragment$d
            r3.<init>(r4, r5, r6, r7, r8)
            r3.f40451j = r0
            r3.f40447f = r0
            r9.g(r3)
        Lda:
            q8.n4 r9 = r5.f48554b
            if (r9 == 0) goto Le1
            android.view.View r9 = r9.f30564d
            return r9
        Le1:
            kotlin.jvm.internal.l.m(r2)
            throw r11
        Le5:
            kotlin.jvm.internal.l.m(r2)
            throw r11
        Le9:
            kotlin.jvm.internal.l.m(r2)
            throw r11
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
            r3 = this;
            super.onDestroyView()
            androidx.recyclerview.widget.RecyclerView r0 = r3.getRecyclerView()
            androidx.recyclerview.widget.RecyclerView$n r0 = r0.getLayoutManager()
            boolean r1 = r0 instanceof androidx.recyclerview.widget.GridLayoutManager
            r2 = 0
            if (r1 == 0) goto L13
            androidx.recyclerview.widget.GridLayoutManager r0 = (androidx.recyclerview.widget.GridLayoutManager) r0
            goto L14
        L13:
            r0 = r2
        L14:
            if (r0 == 0) goto L18
            r0.f33063n0 = r2
        L18:
            q8.n4 r0 = r3.f48554b
            if (r0 == 0) goto L24
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r0 = r0.f73038a0
            r0.z0()
            r3.f48555c = r2
            return
        L24:
            java.lang.String r3 = "mBinding"
            kotlin.jvm.internal.l.m(r3)
            throw r2
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPause() {
            r1 = this;
            super.onPause()
            com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel r0 = r1.u1()
            U extends com.airbnb.epoxy.r r1 = r1.f48555c
            r0.onSaveInstanceState(r1)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(android.os.Bundle r2) {
            r1 = this;
            java.lang.String r0 = "outState"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onSaveInstanceState(r2)
            boolean r0 = r1.isCurrentNavigationDestination()
            if (r0 == 0) goto L15
            U extends com.airbnb.epoxy.r r1 = r1.f48555c
            if (r1 == 0) goto L15
            r1.onSaveInstanceState(r2)
        L15:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onViewCreated(android.view.View r5, android.os.Bundle r6) {
            r4 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r5, r0)
            super.onViewCreated(r5, r6)
            boolean r5 = r4.isAddMusicMode()
            r6 = 0
            r0 = 1
            if (r5 == 0) goto L1d
            android.os.Bundle r5 = r4.getArguments()
            if (r5 == 0) goto L1d
            boolean r5 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r5)
            if (r5 != r0) goto L1d
            goto L4c
        L1d:
            q8.n4 r5 = r4.f48554b
            if (r5 == 0) goto L9d
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r5 = r5.f73038a0
            java.lang.String r1 = "roomEpoxyRecycler"
            kotlin.jvm.internal.l.f(r5, r1)
            androidx.lifecycle.C r1 = r4.getViewLifecycleOwner()
            java.lang.String r2 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            com.apple.android.music.viewmodel.FloatingElementsViewModel r2 = r4.getFloatingElementsViewModel()
            androidx.lifecycle.H r2 = r2.getContainerBottomGradientOverlayColor()
            boolean r3 = r4.y1()
            if (r3 == 0) goto L48
            boolean r3 = r4.isTablet()
            if (r3 == 0) goto L46
            goto L48
        L46:
            r3 = 0
            goto L49
        L48:
            r3 = r0
        L49:
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.d(r5, r1, r2, r3)
        L4c:
            com.apple.android.music.common.views.Loader r5 = r4.getLoader()
            r5.e(r0)
            com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel r5 = r4.u1()
            androidx.lifecycle.H r5 = r5.load()
            androidx.lifecycle.C r0 = r4.getViewLifecycleOwner()
            com.apple.android.music.collection.mediaapi.fragment.c2 r1 = new com.apple.android.music.collection.mediaapi.fragment.c2
            r2 = 2
            r1.<init>(r4, r2)
            r5.observe(r0, r1)
            com.apple.android.music.viewmodel.SocialBadgingViewModel r5 = r4.t1()
            androidx.lifecycle.H r5 = r5.getSocialBadgingLiveResult()
            androidx.lifecycle.C r0 = r4.getViewLifecycleOwner()
            com.apple.android.music.collection.mediaapi.fragment.d2 r1 = new com.apple.android.music.collection.mediaapi.fragment.d2
            r2 = 1
            r1.<init>(r4, r2)
            r5.observe(r0, r1)
            boolean r5 = r4.A1()
            if (r5 == 0) goto L9c
            Qj.l0 r5 = com.apple.android.music.player.C3890e.f46365g
            r0 = 3
            androidx.lifecycle.CoroutineLiveData r5 = androidx.lifecycle.C2916n.b(r5, r6, r0)
            androidx.lifecycle.C r6 = r4.getViewLifecycleOwner()
            Ba.W r0 = new Ba.W
            r1 = 7
            r0.<init>(r4, r1)
            com.apple.android.music.room.BaseMediaApiRoomFragment$sam$androidx_lifecycle_Observer$0 r4 = new com.apple.android.music.room.BaseMediaApiRoomFragment$sam$androidx_lifecycle_Observer$0
            r4.<init>(r0)
            r5.observe(r6, r4)
        L9c:
            return
        L9d:
            java.lang.String r4 = "mBinding"
            kotlin.jvm.internal.l.m(r4)
            throw r6
    }

    public abstract U r1(java.lang.String r1);

    @Override // com.apple.android.music.common.fragment.C3464a
    public void reload() {
            r2 = this;
            com.apple.android.music.common.views.Loader r0 = r2.getLoader()
            r1 = 1
            r0.e(r1)
            r2.removeErrorPage()
            com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel r0 = r2.u1()
            r0.reload()
            com.apple.android.music.viewmodel.SocialBadgingViewModel r2 = r2.t1()
            r0 = 0
            r2.reload(r0)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public void reloadFromFavoriteUpdateEvent(com.apple.android.music.common.v0 r2) {
            r1 = this;
            java.lang.String r0 = "newFavoriteStateItem"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel r1 = r1.u1()
            r1.reload()
            return
    }

    public final int s1() {
            r2 = this;
            android.os.Bundle r0 = r2.getArguments()
            if (r0 == 0) goto L19
            boolean r0 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r0)
            r1 = 1
            if (r0 != r1) goto L19
            android.content.res.Resources r2 = r2.getResources()
            r0 = 2131166503(0x7f070527, float:1.7947253E38)
            int r2 = r2.getDimensionPixelSize(r0)
            return r2
        L19:
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            boolean r0 = com.apple.android.music.utils.f1.j(r0)
            if (r0 == 0) goto L31
            android.content.res.Resources r2 = r2.getResources()
            r0 = 2131165498(0x7f07013a, float:1.7945215E38)
            int r2 = r2.getDimensionPixelSize(r0)
            return r2
        L31:
            android.content.res.Resources r2 = r2.getResources()
            r0 = 2131165414(0x7f0700e6, float:1.7945044E38)
            int r2 = r2.getDimensionPixelSize(r0)
            return r2
    }

    public final com.apple.android.music.viewmodel.SocialBadgingViewModel t1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f48553a
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.viewmodel.SocialBadgingViewModel r0 = (com.apple.android.music.viewmodel.SocialBadgingViewModel) r0
            return r0
    }

    public abstract com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel<T> u1();

    public final int v1() {
            r3 = this;
            android.os.Bundle r0 = r3.getArguments()
            r1 = 2131165414(0x7f0700e6, float:1.7945044E38)
            if (r0 == 0) goto L19
            boolean r0 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r0)
            r2 = 1
            if (r0 != r2) goto L19
            android.content.res.Resources r3 = r3.getResources()
            int r3 = r3.getDimensionPixelSize(r1)
            return r3
        L19:
            android.content.Context r0 = r3.getContext()
            boolean r0 = com.apple.android.music.utils.f1.j(r0)
            if (r0 == 0) goto L2f
            android.content.res.Resources r3 = r3.getResources()
            r0 = 2131166195(0x7f0703f3, float:1.7946628E38)
            int r3 = r3.getDimensionPixelSize(r0)
            return r3
        L2f:
            android.content.res.Resources r3 = r3.getResources()
            int r3 = r3.getDimensionPixelSize(r1)
            return r3
    }

    public int w1() {
            r2 = this;
            android.os.Bundle r0 = r2.getArguments()
            if (r0 == 0) goto L19
            boolean r0 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r0)
            r1 = 1
            if (r0 != r1) goto L19
            android.content.res.Resources r2 = r2.getResources()
            r0 = 2131427448(0x7f0b0078, float:1.8476513E38)
            int r2 = r2.getInteger(r0)
            return r2
        L19:
            android.content.Context r2 = r2.getContext()
            int r2 = com.apple.android.music.utils.f1.e(r2)
            return r2
    }

    public final int x1() {
            r3 = this;
            android.os.Bundle r0 = r3.getArguments()
            r1 = 1
            if (r0 == 0) goto L19
            boolean r0 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r0)
            if (r0 != r1) goto L19
            android.content.res.Resources r0 = r3.getResources()
            r2 = 2131166503(0x7f070527, float:1.7947253E38)
            int r0 = r0.getDimensionPixelSize(r2)
            goto L3a
        L19:
            android.content.Context r0 = r3.getContext()
            boolean r0 = com.apple.android.music.utils.f1.j(r0)
            if (r0 == 0) goto L2f
            android.content.res.Resources r0 = r3.getResources()
            r2 = 2131165498(0x7f07013a, float:1.7945215E38)
            int r0 = r0.getDimensionPixelSize(r2)
            goto L3a
        L2f:
            android.content.res.Resources r0 = r3.getResources()
            r2 = 2131165414(0x7f0700e6, float:1.7945044E38)
            int r0 = r0.getDimensionPixelSize(r2)
        L3a:
            java.lang.Integer r2 = r3.f48556d
            if (r2 != 0) goto L3f
            goto L51
        L3f:
            int r2 = r2.intValue()
            if (r2 != r1) goto L51
            android.content.res.Resources r3 = r3.getResources()
            r1 = 2131165588(0x7f070194, float:1.7945397E38)
            int r3 = r3.getDimensionPixelSize(r1)
            int r0 = r0 - r3
        L51:
            return r0
    }

    public final boolean y1() {
            r1 = this;
            java.lang.String r1 = r1.f48557e
            r0 = 1
            if (r1 == 0) goto Le
            boolean r1 = Gj.A.Q(r1)
            if (r1 == 0) goto Lc
            goto Le
        Lc:
            r1 = 0
            goto Lf
        Le:
            r1 = r0
        Lf:
            r1 = r1 ^ r0
            return r1
    }

    public void z1(T r4, java.util.Map<java.lang.String, ? extends java.util.List<com.apple.android.music.utils.C4175t0<java.lang.String, com.apple.android.music.mediaapi.models.SocialProfile>>> r5) {
            r3 = this;
            r3.removeErrorPage()
            U extends com.airbnb.epoxy.r r0 = r3.f48555c
            boolean r1 = r0 instanceof com.airbnb.epoxy.Typed2EpoxyController
            r2 = 0
            if (r1 == 0) goto Ld
            com.airbnb.epoxy.Typed2EpoxyController r0 = (com.airbnb.epoxy.Typed2EpoxyController) r0
            goto Le
        Ld:
            r0 = r2
        Le:
            if (r0 == 0) goto L13
            r0.setData(r4, r5)
        L13:
            boolean r5 = r4 instanceof com.apple.android.music.mediaapi.models.Recommendation
            if (r5 == 0) goto L1a
            com.apple.android.music.mediaapi.models.Recommendation r4 = (com.apple.android.music.mediaapi.models.Recommendation) r4
            goto L1b
        L1a:
            r4 = r2
        L1b:
            if (r4 == 0) goto L27
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r4.getAttributes()
            if (r4 == 0) goto L27
            java.lang.String r2 = r4.getKind()
        L27:
            java.lang.String r4 = java.lang.String.valueOf(r2)
            java.lang.String r5 = "concerts-for-you"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L43
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.String r5 = "name"
            java.lang.String r0 = "seeAllConcertsForYou"
            r4.<init>(r5, r0)
            java.util.Map r4 = p042bi.G.o(r4)
            r3.setPageEventExtraFields(r4)
        L43:
            java.lang.String r4 = r3.pageUrl
            r3.onPageContentReady(r4)
            return
    }
}
