package com.apple.android.music.library2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/library2/U;", "Lcom/apple/android/music/common/BaseActivityFragment;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class U extends com.apple.android.music.common.BaseActivityFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p338q8.J4 f44223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.lifecycle.d0 f44224b;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends kotlin.jvm.internal.C5267k implements p308oi.a<java.lang.Boolean> {
        @Override // p308oi.a
        public final java.lang.Boolean invoke() {
                r0 = this;
                java.lang.Object r0 = r0.receiver
                com.apple.android.music.library2.U r0 = (com.apple.android.music.library2.U) r0
                boolean r0 = r0.canLoadContent()
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b extends kotlin.jvm.internal.C5267k implements p308oi.a<kotlin.Unit> {
        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r0 = this;
                java.lang.Object r0 = r0.receiver
                com.apple.android.music.library2.LibraryTabbedContentFragment r0 = (com.apple.android.music.library2.LibraryTabbedContentFragment) r0
                r0.showNetworkErrorPage()
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library2.U f44225a;

        public c(com.apple.android.music.library2.U r1) {
                r0 = this;
                r0.f44225a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.library2.U r0 = r0.f44225a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library2.U f44226a;

        public d(com.apple.android.music.library2.U r1) {
                r0 = this;
                r0.f44226a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.library2.U r0 = r0.f44226a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library2.U f44227a;

        public e(com.apple.android.music.library2.U r1) {
                r0 = this;
                r0.f44227a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.library2.U r1 = r1.f44227a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    public U() {
            r4 = this;
            r4.<init>()
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.common.ActivityViewModel> r1 = com.apple.android.music.common.ActivityViewModel.class
            vi.d r0 = r0.b(r1)
            com.apple.android.music.library2.U$c r1 = new com.apple.android.music.library2.U$c
            r1.<init>(r4)
            com.apple.android.music.library2.U$d r2 = new com.apple.android.music.library2.U$d
            r2.<init>(r4)
            com.apple.android.music.library2.U$e r3 = new com.apple.android.music.library2.U$e
            r3.<init>(r4)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r4, r0, r1, r2, r3)
            r4.f44224b = r0
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean adapterAllowsExternalRefresh() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final androidx.recyclerview.widget.RecyclerView getRecyclerView() {
            r1 = this;
            q8.J4 r1 = r1.f44223a
            if (r1 == 0) goto Lc
            java.lang.String r0 = "libraryUpsellRecycler"
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r1 = r1.f70251Y
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
        Lc:
            java.lang.String r1 = "binding"
            kotlin.jvm.internal.l.m(r1)
            r1 = 0
            throw r1
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r10, android.view.ViewGroup r11, android.os.Bundle r12) {
            r9 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.l.g(r10, r0)
            super.onCreateView(r10, r11, r12)
            q8.W2 r12 = androidx.databinding.g.f30585b
            r0 = 2131558983(0x7f0d0247, float:1.8743297E38)
            r1 = 0
            androidx.databinding.ViewDataBinding r10 = androidx.databinding.g.d(r10, r0, r11, r1, r12)
            q8.J4 r10 = (p338q8.J4) r10
            r9.f44223a = r10
            androidx.fragment.app.o r10 = r9.getParentFragment()
            boolean r11 = r10 instanceof com.apple.android.music.library2.LibraryTabbedContentFragment
            r12 = 0
            if (r11 == 0) goto L23
            com.apple.android.music.library2.LibraryTabbedContentFragment r10 = (com.apple.android.music.library2.LibraryTabbedContentFragment) r10
            r2 = r10
            goto L24
        L23:
            r2 = r12
        L24:
            if (r2 == 0) goto L34
            com.apple.android.music.library2.U$b r0 = new com.apple.android.music.library2.U$b
            java.lang.String r5 = "showNetworkErrorPage()V"
            r6 = 0
            r1 = 0
            java.lang.Class<com.apple.android.music.library2.LibraryTabbedContentFragment> r3 = com.apple.android.music.library2.LibraryTabbedContentFragment.class
            java.lang.String r4 = "showNetworkErrorPage"
            r0.<init>(r1, r2, r3, r4, r5, r6)
            goto L35
        L34:
            r0 = r12
        L35:
            com.apple.android.music.library2.LibraryUpsellEpoxyController r10 = new com.apple.android.music.library2.LibraryUpsellEpoxyController
            android.content.Context r11 = r9.requireContext()
            java.lang.String r1 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r11, r1)
            androidx.lifecycle.d0 r1 = r9.f44224b
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.common.ActivityViewModel r1 = (com.apple.android.music.common.ActivityViewModel) r1
            com.apple.android.music.library2.U$a r2 = new com.apple.android.music.library2.U$a
            java.lang.String r7 = "canLoadContent()Z"
            r8 = 0
            r3 = 0
            java.lang.Class<com.apple.android.music.library2.U> r5 = com.apple.android.music.library2.U.class
            java.lang.String r6 = "canLoadContent"
            r4 = r9
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r10.<init>(r11, r1, r2, r0)
            q8.J4 r9 = r4.f44223a
            java.lang.String r11 = "binding"
            if (r9 == 0) goto L77
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r9 = r9.f70251Y
            r9.setController(r10)
            r10.requestModelBuild()
            q8.J4 r9 = r4.f44223a
            if (r9 == 0) goto L73
            android.view.View r9 = r9.f30564d
            java.lang.String r10 = "getRoot(...)"
            kotlin.jvm.internal.l.f(r9, r10)
            return r9
        L73:
            kotlin.jvm.internal.l.m(r11)
            throw r12
        L77:
            kotlin.jvm.internal.l.m(r11)
            throw r12
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
            r0 = this;
            super.onDestroyView()
            q8.J4 r0 = r0.f44223a
            if (r0 == 0) goto Ld
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r0 = r0.f70251Y
            r0.z0()
            return
        Ld:
            java.lang.String r0 = "binding"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }
}
