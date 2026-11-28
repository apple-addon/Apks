package com.apple.android.music.onboarding.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/onboarding/fragments/WhatsNewAndGDPRFragment;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WhatsNewAndGDPRFragment extends androidx.fragment.app.DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f45683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.lifecycle.d0 f45684b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements androidx.lifecycle.InterfaceC2910h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.onboarding.fragments.WhatsNewAndGDPRFragment f45685a;

        public a(com.apple.android.music.onboarding.fragments.WhatsNewAndGDPRFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f45685a = r1
                return
        }

        @Override // androidx.lifecycle.InterfaceC2910h
        public final void onStart(androidx.lifecycle.C r2) {
                r1 = this;
                java.lang.String r0 = "owner"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.onboarding.fragments.WhatsNewAndGDPRFragment r1 = r1.f45685a
                androidx.lifecycle.d0 r1 = r1.f45684b
                java.lang.Object r1 = r1.getValue()
                com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel r1 = (com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel) r1
                r1.onPrivacyPageStarted()
                return
        }

        @Override // androidx.lifecycle.InterfaceC2910h
        public final void onStop(androidx.lifecycle.C r1) {
                r0 = this;
                com.apple.android.music.onboarding.fragments.WhatsNewAndGDPRFragment r0 = r0.f45685a
                androidx.lifecycle.d0 r0 = r0.f45684b
                java.lang.Object r0 = r0.getValue()
                com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel r0 = (com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel) r0
                r0.onPrivacyPageStopped()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.onboarding.fragments.WhatsNewAndGDPRFragment f45686a;

        public b(com.apple.android.music.onboarding.fragments.WhatsNewAndGDPRFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f45686a = r1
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
                com.apple.android.music.onboarding.fragments.a r4 = new com.apple.android.music.onboarding.fragments.a
                com.apple.android.music.onboarding.fragments.WhatsNewAndGDPRFragment r2 = r2.f45686a
                r4.<init>(r2)
                r2 = -1261809893(0xffffffffb4ca4f1b, float:-3.768299E-7)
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
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.onboarding.fragments.WhatsNewAndGDPRFragment f45687a;

        public c(com.apple.android.music.onboarding.fragments.WhatsNewAndGDPRFragment r1) {
                r0 = this;
                r0.f45687a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.onboarding.fragments.WhatsNewAndGDPRFragment r0 = r0.f45687a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.onboarding.fragments.WhatsNewAndGDPRFragment f45688a;

        public d(com.apple.android.music.onboarding.fragments.WhatsNewAndGDPRFragment r1) {
                r0 = this;
                r0.f45688a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.onboarding.fragments.WhatsNewAndGDPRFragment r0 = r0.f45688a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.onboarding.fragments.WhatsNewAndGDPRFragment f45689a;

        public e(com.apple.android.music.onboarding.fragments.WhatsNewAndGDPRFragment r1) {
                r0 = this;
                r0.f45689a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.onboarding.fragments.WhatsNewAndGDPRFragment r1 = r1.f45689a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    public WhatsNewAndGDPRFragment() {
            r4 = this;
            r4.<init>()
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel> r1 = com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel.class
            vi.d r0 = r0.b(r1)
            com.apple.android.music.onboarding.fragments.WhatsNewAndGDPRFragment$c r1 = new com.apple.android.music.onboarding.fragments.WhatsNewAndGDPRFragment$c
            r1.<init>(r4)
            com.apple.android.music.onboarding.fragments.WhatsNewAndGDPRFragment$d r2 = new com.apple.android.music.onboarding.fragments.WhatsNewAndGDPRFragment$d
            r2.<init>(r4)
            com.apple.android.music.onboarding.fragments.WhatsNewAndGDPRFragment$e r3 = new com.apple.android.music.onboarding.fragments.WhatsNewAndGDPRFragment$e
            r3.<init>(r4)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r4, r0, r1, r2, r3)
            r4.f45684b = r0
            return
    }

    @Override // androidx.fragment.app.DialogFragment
    public final int getTheme() {
            r2 = this;
            android.content.Context r0 = r2.getContext()
            if (r0 == 0) goto L1b
            android.content.res.Resources r0 = r0.getResources()
            if (r0 == 0) goto L1b
            r1 = 2131034133(0x7f050015, float:1.7678775E38)
            boolean r0 = r0.getBoolean(r1)
            r1 = 1
            if (r0 != r1) goto L1b
            int r2 = super.getTheme()
            return r2
        L1b:
            r2 = 2132082718(0x7f15001e, float:1.9805558E38)
            return r2
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r2) {
            r1 = this;
            super.onCreate(r2)
            androidx.lifecycle.u r2 = r1.getLifecycle()
            com.apple.android.music.onboarding.fragments.WhatsNewAndGDPRFragment$a r0 = new com.apple.android.music.onboarding.fragments.WhatsNewAndGDPRFragment$a
            r0.<init>(r1)
            r2.a(r0)
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r3, android.view.ViewGroup r4, android.os.Bundle r5) {
            r2 = this;
            java.lang.String r4 = "inflater"
            kotlin.jvm.internal.l.g(r3, r4)
            androidx.compose.ui.platform.ComposeView r3 = new androidx.compose.ui.platform.ComposeView
            android.content.Context r4 = r2.requireContext()
            java.lang.String r5 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            r5 = 0
            r0 = 6
            r1 = 0
            r3.<init>(r4, r5, r0, r1)
            p1.i1$c r4 = p1.i1.c.f67935a
            r3.setViewCompositionStrategy(r4)
            r2.setCancelable(r1)
            com.apple.android.music.onboarding.fragments.WhatsNewAndGDPRFragment$b r4 = new com.apple.android.music.onboarding.fragments.WhatsNewAndGDPRFragment$b
            r4.<init>(r2)
            H0.h r2 = new H0.h
            r5 = 2709257(0x295709, float:3.796478E-39)
            r0 = 1
            r2.<init>(r5, r4, r0)
            r3.setContent(r2)
            return r3
    }
}
