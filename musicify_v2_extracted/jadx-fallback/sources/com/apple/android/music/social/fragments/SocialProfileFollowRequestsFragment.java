package com.apple.android.music.social.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/social/fragments/SocialProfileFollowRequestsFragment;", "Lcom/apple/android/music/common/BaseActivityFragment;", "<init>", "()V", "Lcom/apple/android/music/social/viewmodel/b;", "uiState", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SocialProfileFollowRequestsFragment extends com.apple.android.music.common.BaseActivityFragment {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f50059b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.d0 f50060a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment f50061a;

        public a(com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f50061a = r1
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
                com.apple.android.music.social.fragments.n r4 = new com.apple.android.music.social.fragments.n
                com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment r2 = r2.f50061a
                r4.<init>(r2)
                r2 = 1631636373(0x6140cb95, float:2.2227778E20)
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
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment f50062a;

        public b(com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment r1) {
                r0 = this;
                r0.f50062a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment r0 = r0.f50062a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment.b f50063a;

        public c(com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment.b r1) {
                r0 = this;
                r0.f50063a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment$b r0 = r0.f50063a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f50064a;

        public d(p020ai.k r1) {
                r0 = this;
                r0.f50064a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f50064a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f50065a;

        public e(p020ai.k r1) {
                r0 = this;
                r0.f50065a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f50065a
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

    public SocialProfileFollowRequestsFragment() {
            r5 = this;
            r5.<init>()
            I.q0 r0 = new I.q0
            r1 = 5
            r0.<init>(r5, r1)
            com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment$b r1 = new com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment$b
            r1.<init>(r5)
            ai.m r2 = p020ai.m.NONE
            com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment$c r3 = new com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment$c
            r3.<init>(r1)
            ai.k r1 = p020ai.l.a(r2, r3)
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel> r3 = com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel.class
            vi.d r2 = r2.b(r3)
            com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment$d r3 = new com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment$d
            r3.<init>(r1)
            com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment$e r4 = new com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment$e
            r4.<init>(r1)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r2, r3, r4, r0)
            r5.f50060a = r0
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageContext() {
            r0 = this;
            java.lang.String r0 = "SocialOnBoarding"
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageId() {
            r0 = this;
            java.lang.String r0 = "AppleMusicFriends-FindFriends"
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageType() {
            r0 = this;
            java.lang.String r0 = "Picker"
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r3, android.view.ViewGroup r4, android.os.Bundle r5) {
            r2 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.l.g(r3, r0)
            super.onCreateView(r3, r4, r5)
            androidx.fragment.app.t r3 = r2.getActivity()
            r4 = 0
            if (r3 == 0) goto L18
            android.view.Window r3 = r3.getWindow()
            if (r3 == 0) goto L18
            p468x2.T.a(r3, r4)
        L18:
            androidx.compose.ui.platform.ComposeView r3 = new androidx.compose.ui.platform.ComposeView
            android.content.Context r5 = r2.requireContext()
            java.lang.String r0 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r5, r0)
            r0 = 6
            r1 = 0
            r3.<init>(r5, r1, r0, r4)
            p1.i1$c r4 = p1.i1.c.f67935a
            r3.setViewCompositionStrategy(r4)
            com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment$a r4 = new com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment$a
            r4.<init>(r2)
            H0.h r2 = new H0.h
            r5 = 738889859(0x2c0a9083, float:1.96912E-12)
            r0 = 1
            r2.<init>(r5, r4, r0)
            r3.setContent(r2)
            return r3
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r4, android.os.Bundle r5) {
            r3 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r4, r0)
            super.onViewCreated(r4, r5)
            com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel r5 = r3.r1()
            androidx.lifecycle.H r5 = r5.getActionFailed()
            androidx.lifecycle.C r0 = r3.getViewLifecycleOwner()
            O.b0 r1 = new O.b0
            r2 = 4
            r1.<init>(r4, r2, r3)
            com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment$sam$androidx_lifecycle_Observer$0 r4 = new com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment$sam$androidx_lifecycle_Observer$0
            r4.<init>(r1)
            r5.observe(r0, r4)
            com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel r3 = r3.r1()
            r3.loadFollowRequests()
            return
    }

    public final com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel r1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f50060a
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel r0 = (com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel) r0
            return r0
    }
}
