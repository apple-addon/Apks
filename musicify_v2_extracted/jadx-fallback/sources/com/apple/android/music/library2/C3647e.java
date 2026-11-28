package com.apple.android.music.library2;

/* JADX INFO: renamed from: com.apple.android.music.library2.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/library2/e;", "Lcom/apple/android/music/common/BaseActivityFragment;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C3647e extends com.apple.android.music.common.BaseActivityFragment {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f44243e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p338q8.D4 f44244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.lifecycle.d0 f44245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.apple.android.music.library2.LibraryEditEpoxyController f44246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.apple.android.music.commerce.fragments.C3383q f44247d;

    /* JADX INFO: renamed from: com.apple.android.music.library2.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library2.C3647e f44248a;

        public a(com.apple.android.music.library2.C3647e r1) {
                r0 = this;
                r0.f44248a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.library2.e r0 = r0.f44248a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library2.C3647e f44249a;

        public b(com.apple.android.music.library2.C3647e r1) {
                r0 = this;
                r0.f44249a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.library2.e r0 = r0.f44249a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.e$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library2.C3647e f44250a;

        public c(com.apple.android.music.library2.C3647e r1) {
                r0 = this;
                r0.f44250a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.library2.e r1 = r1.f44250a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    public C3647e() {
            r4 = this;
            r4.<init>()
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.library2.LibraryViewModel> r1 = com.apple.android.music.library2.LibraryViewModel.class
            vi.d r0 = r0.b(r1)
            com.apple.android.music.library2.e$a r1 = new com.apple.android.music.library2.e$a
            r1.<init>(r4)
            com.apple.android.music.library2.e$b r2 = new com.apple.android.music.library2.e$b
            r2.<init>(r4)
            com.apple.android.music.library2.e$c r3 = new com.apple.android.music.library2.e$c
            r3.<init>(r4)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r4, r0, r1, r2, r3)
            r4.f44245b = r0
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
            q8.D4 r1 = r1.f44244a
            if (r1 == 0) goto Lc
            java.lang.String r0 = "libraryEditRecycler"
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r1 = r1.f69759Y
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
        Lc:
            java.lang.String r1 = "binding"
            kotlin.jvm.internal.l.m(r1)
            r1 = 0
            throw r1
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r2) {
            r1 = this;
            super.onCreate(r2)
            com.apple.android.music.commerce.fragments.q r2 = new com.apple.android.music.commerce.fragments.q
            r0 = 1
            r2.<init>(r1, r0)
            r1.f44247d = r2
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r9, android.view.ViewGroup r10, android.os.Bundle r11) {
            r8 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.l.g(r9, r0)
            super.onCreateView(r9, r10, r11)
            q8.W2 r11 = androidx.databinding.g.f30585b
            r0 = 2131558980(0x7f0d0244, float:1.8743291E38)
            r1 = 0
            androidx.databinding.ViewDataBinding r9 = androidx.databinding.g.d(r9, r0, r10, r1, r11)
            q8.D4 r9 = (p338q8.D4) r9
            r8.f44244a = r9
            com.apple.android.music.library2.LibraryEditEpoxyController r3 = new com.apple.android.music.library2.LibraryEditEpoxyController
            android.content.Context r9 = r8.requireContext()
            java.lang.String r10 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r9, r10)
            com.apple.android.music.library2.LibraryViewModel r10 = r8.r1()
            r3.<init>(r9, r10)
            q8.D4 r9 = r8.f44244a
            r10 = 0
            java.lang.String r11 = "binding"
            if (r9 == 0) goto L80
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r9 = r9.f69759Y
            r9.setController(r3)
            q8.D4 r9 = r8.f44244a
            if (r9 == 0) goto L7c
            r0 = 3
            int r5 = androidx.recyclerview.widget.p.d.n(r0, r1)
            java.util.ArrayList r7 = new java.util.ArrayList
            r0 = 1
            r7.<init>(r0)
            java.lang.Class<com.apple.android.music.k0> r6 = com.apple.android.music.C3613k0.class
            r7.add(r6)
            com.airbnb.epoxy.F r2 = new com.airbnb.epoxy.F
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r4 = r9.f69759Y
            r2.<init>(r3, r4, r5, r6, r7)
            com.apple.android.music.library2.d r9 = new com.apple.android.music.library2.d
            r9.<init>(r8, r3)
            androidx.recyclerview.widget.p r9 = r2.a(r9)
            r3.setItemTouchHelper(r9)
            com.apple.android.music.library2.LibraryViewModel r9 = r8.r1()
            androidx.lifecycle.H r9 = r9.getHeadersLiveResult()
            java.lang.Object r9 = r9.getValue()
            r3.setData(r9)
            r8.f44246c = r3
            q8.D4 r8 = r8.f44244a
            if (r8 == 0) goto L78
            android.view.View r8 = r8.f30564d
            java.lang.String r9 = "getRoot(...)"
            kotlin.jvm.internal.l.f(r8, r9)
            return r8
        L78:
            kotlin.jvm.internal.l.m(r11)
            throw r10
        L7c:
            kotlin.jvm.internal.l.m(r11)
            throw r10
        L80:
            kotlin.jvm.internal.l.m(r11)
            throw r10
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
            r0 = this;
            super.onDestroyView()
            q8.D4 r0 = r0.f44244a
            if (r0 == 0) goto Ld
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r0 = r0.f69759Y
            r0.z0()
            return
        Ld:
            java.lang.String r0 = "binding"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r2, android.os.Bundle r3) {
            r1 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onViewCreated(r2, r3)
            com.apple.android.music.commerce.fragments.q r2 = r1.f44247d
            if (r2 == 0) goto L1b
            com.apple.android.music.library2.LibraryViewModel r3 = r1.r1()
            androidx.lifecycle.H r3 = r3.getHeadersLiveResult()
            androidx.lifecycle.C r1 = r1.getViewLifecycleOwner()
            r3.observe(r1, r2)
        L1b:
            return
    }

    public final com.apple.android.music.library2.LibraryViewModel r1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f44245b
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.library2.LibraryViewModel r0 = (com.apple.android.music.library2.LibraryViewModel) r0
            return r0
    }
}
