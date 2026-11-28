package Da;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a extends com.apple.android.music.library.fragments.LibraryBaseFragment {

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public androidx.recyclerview.widget.RecyclerView f2835T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public Ga.e f2836U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public java.lang.String f2837V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public com.apple.android.music.common.views.Loader f2838W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public android.view.View f2839X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public android.view.View f2840Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public android.view.View f2841Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f2842a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f2843b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public com.apple.android.music.search.SearchViewModel<java.lang.Object> f2844c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public com.apple.android.music.figarometrics.events.PageRenderEvent f2845d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public N8.d f2846e0;

    /* JADX INFO: renamed from: Da.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final enum EnumC0030a extends java.lang.Enum<Da.a.EnumC0030a> {
        private static final /* synthetic */ Da.a.EnumC0030a[] $VALUES = null;
        public static final Da.a.EnumC0030a HINTS = null;
        public static final Da.a.EnumC0030a LIBRARY = null;
        public static final Da.a.EnumC0030a RECENT_LIBRARY = null;
        public static final Da.a.EnumC0030a STORE = null;
        public static final Da.a.EnumC0030a TRENDING_AND_RECENT = null;

        static {
                Da.a$a r0 = new Da.a$a
                java.lang.String r1 = "TRENDING_AND_RECENT"
                r2 = 0
                r0.<init>(r1, r2)
                Da.a.EnumC0030a.TRENDING_AND_RECENT = r0
                Da.a$a r1 = new Da.a$a
                java.lang.String r2 = "HINTS"
                r3 = 1
                r1.<init>(r2, r3)
                Da.a.EnumC0030a.HINTS = r1
                Da.a$a r2 = new Da.a$a
                java.lang.String r3 = "STORE"
                r4 = 2
                r2.<init>(r3, r4)
                Da.a.EnumC0030a.STORE = r2
                Da.a$a r3 = new Da.a$a
                java.lang.String r4 = "LIBRARY"
                r5 = 3
                r3.<init>(r4, r5)
                Da.a.EnumC0030a.LIBRARY = r3
                Da.a$a r4 = new Da.a$a
                java.lang.String r5 = "RECENT_LIBRARY"
                r6 = 4
                r4.<init>(r5, r6)
                Da.a.EnumC0030a.RECENT_LIBRARY = r4
                Da.a$a[] r0 = new Da.a.EnumC0030a[]{r0, r1, r2, r3, r4}
                Da.a.EnumC0030a.$VALUES = r0
                return
        }

        public EnumC0030a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static Da.a.EnumC0030a valueOf(java.lang.String r1) {
                java.lang.Class<Da.a$a> r0 = Da.a.EnumC0030a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                Da.a$a r1 = (Da.a.EnumC0030a) r1
                return r1
        }

        public static Da.a.EnumC0030a[] values() {
                Da.a$a[] r0 = Da.a.EnumC0030a.$VALUES
                java.lang.Object r0 = r0.clone()
                Da.a$a[] r0 = (Da.a.EnumC0030a[]) r0
                return r0
        }
    }

    public a() {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.f2842a0 = r0
            return
    }

    public p398t8.c B1() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final void C1() {
            r0 = this;
            com.apple.android.music.common.views.Loader r0 = r0.f2838W
            if (r0 == 0) goto L7
            r0.b()
        L7:
            return
    }

    public final void D1() {
            r2 = this;
            android.view.View r0 = r2.f2840Y
            r1 = 8
            r0.setVisibility(r1)
            com.apple.android.music.common.views.Loader r0 = r2.f2838W
            if (r0 == 0) goto Le
            r0.b()
        Le:
            android.view.View r2 = r2.f2841Z
            r2.setVisibility(r1)
            return
    }

    public final void E1(Da.a.EnumC0030a r2) {
            r1 = this;
            java.util.Objects.toString(r2)
            r1.removeErrorPage()
            android.view.View r2 = r1.f2839X
            r0 = 0
            r2.setVisibility(r0)
            com.apple.android.music.common.views.Loader r2 = r1.f2838W
            r2.b()
            android.view.View r2 = r1.f2840Y
            r0 = 8
            r2.setVisibility(r0)
            android.view.View r1 = r1.f2841Z
            r1.setVisibility(r0)
            return
    }

    public void F1(Da.a.EnumC0030a r2) {
            r1 = this;
            java.util.Objects.toString(r2)
            android.view.View r2 = r1.f2839X
            r0 = 8
            if (r2 == 0) goto Lc
            r2.setVisibility(r0)
        Lc:
            com.apple.android.music.common.views.Loader r2 = r1.f2838W
            if (r2 == 0) goto L13
            r2.b()
        L13:
            android.view.View r2 = r1.f2840Y
            r2.setVisibility(r0)
            android.view.View r1 = r1.f2841Z
            if (r1 == 0) goto L20
            r2 = 0
            r1.setVisibility(r2)
        L20:
            return
    }

    public final void G1(java.lang.Throwable r3, Da.a.EnumC0030a r4) {
            r2 = this;
            java.util.Objects.toString(r4)
            androidx.fragment.app.t r0 = r2.getActivity()
            if (r0 != 0) goto La
            return
        La:
            Da.a$a r0 = Da.a.EnumC0030a.LIBRARY
            if (r4 != r0) goto L32
            r4 = 2132018675(0x7f1405f3, float:1.9675663E38)
            java.lang.String r4 = r2.getString(r4)
            android.view.View r0 = r2.getView()
            if (r0 == 0) goto L2b
            android.view.View r0 = r2.getView()
            r1 = 2131362679(0x7f0a0377, float:1.8345145E38)
            android.view.View r0 = r0.findViewById(r1)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r0.setText(r4)
        L2b:
            android.view.View r4 = r2.f2840Y
            r0 = 0
            r4.setVisibility(r0)
            goto L47
        L32:
            r4 = 2132019073(0x7f140781, float:1.967647E38)
            java.lang.String r4 = r2.getString(r4)
            android.view.View r0 = r2.f2840Y
            boolean r1 = r0 instanceof android.widget.TextView
            if (r1 == 0) goto L44
            android.widget.TextView r0 = (android.widget.TextView) r0
            r0.setText(r4)
        L44:
            r2.showResponseErrorPage()
        L47:
            r3.getMessage()
            com.apple.android.music.common.views.Loader r3 = r2.f2838W
            r3.b()
            android.view.View r2 = r2.f2841Z
            r3 = 8
            r2.setVisibility(r3)
            return
    }

    public void H1(Da.a.EnumC0030a r3) {
            r2 = this;
            java.util.Objects.toString(r3)
            android.view.View r3 = r2.f2839X
            r0 = 8
            if (r3 == 0) goto Lc
            r3.setVisibility(r0)
        Lc:
            com.apple.android.music.common.views.Loader r3 = r2.f2838W
            if (r3 == 0) goto L14
            r1 = 1
            r3.e(r1)
        L14:
            android.view.View r3 = r2.f2840Y
            if (r3 == 0) goto L1b
            r3.setVisibility(r0)
        L1b:
            android.view.View r2 = r2.f2841Z
            if (r2 == 0) goto L22
            r2.setVisibility(r0)
        L22:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void dismissKeyboard() {
            r3 = this;
            androidx.fragment.app.t r3 = r3.getActivity()
            if (r3 == 0) goto L1f
            android.view.View r0 = r3.getCurrentFocus()
            if (r0 == 0) goto L1f
            java.lang.String r1 = "input_method"
            java.lang.Object r3 = r3.getSystemService(r1)
            android.view.inputmethod.InputMethodManager r3 = (android.view.inputmethod.InputMethodManager) r3
            android.os.IBinder r1 = r0.getWindowToken()
            r2 = 2
            r3.hideSoftInputFromWindow(r1, r2)
            r0.clearFocus()
        L1f:
            return
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public N8.d getMetricImpressionLogger() {
            r0 = this;
            N8.d r0 = r0.f2846e0
            return r0
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public java.lang.String getMetricPage() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public java.lang.String getMetricPageContext() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public java.util.HashMap<java.lang.String, java.lang.Object> getMetricPageDetails() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public java.lang.String getMetricPageId() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public java.lang.String getMetricPageType() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public java.lang.String getMetricPageUrl() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final java.lang.String getOpenUrl() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getRefApp() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean isAddMusicMode() {
            r0 = this;
            boolean r0 = r0.isAddMusicToPlaylistMode()
            return r0
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public boolean isMetricEnabled() {
            r0 = this;
            boolean r0 = r0 instanceof com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment
            r0 = r0 ^ 1
            return r0
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public boolean isMetricImpressionEnabled() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public boolean isPageReadyForMetric() {
            r0 = this;
            boolean r0 = r0 instanceof com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment
            return r0
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onCreate(android.os.Bundle r4) {
            r3 = this;
            super.onCreate(r4)
            androidx.fragment.app.t r4 = r3.getActivity()
            ic.b r0 = new ic.b
            com.apple.android.music.figarometrics.events.PageRenderEvent r1 = r3.f2845d0
            r0.<init>(r1)
            java.lang.String r1 = "owner"
            kotlin.jvm.internal.l.g(r4, r1)
            androidx.lifecycle.f0 r1 = r4.getViewModelStore()
            s3.a r4 = r4.getDefaultViewModelCreationExtras()
            u3.d r2 = new u3.d
            r2.<init>(r1, r0, r4)
            java.lang.Class<com.apple.android.music.search.SearchViewModel> r4 = com.apple.android.music.search.SearchViewModel.class
            vi.d r4 = p287ni.a.k(r4)
            java.lang.String r0 = r4.h()
            if (r0 == 0) goto L49
            java.lang.String r1 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r0 = r1.concat(r0)
            androidx.lifecycle.b0 r4 = r2.a(r0, r4)
            com.apple.android.music.search.SearchViewModel r4 = (com.apple.android.music.search.SearchViewModel) r4
            r3.f2844c0 = r4
            N8.d r4 = new N8.d
            r4.<init>()
            r3.f2846e0 = r4
            com.apple.android.music.figarometrics.events.PageRenderEvent r4 = new com.apple.android.music.figarometrics.events.PageRenderEvent
            r4.<init>(r3)
            r3.f2845d0 = r4
            return
        L49:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "Local and anonymous classes can not be ViewModels"
            r3.<init>(r4)
            throw r3
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onDestroyView() {
            r1 = this;
            r0 = 0
            r1.f2838W = r0
            r1.f2839X = r0
            r1.f2840Y = r0
            r1.f2841Z = r0
            r1.f2835T = r0
            r1.f2846e0 = r0
            r1.f2845d0 = r0
            super.onDestroyView()
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void onDownloadServiceProgressAvailableEvent(com.apple.android.music.download.events.DownloadServiceProgressAvailableEvent r2) {
            r1 = this;
            super.onDownloadServiceProgressAvailableEvent(r2)
            t8.c r1 = r1.B1()
            if (r1 == 0) goto L17
            Dh.b r2 = r2.a()     // Catch: java.lang.Throwable -> L13
            java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L13
            r2.a(r0, r1)     // Catch: java.lang.Throwable -> L13
            return
        L13:
            r1 = move-exception
            r1.getMessage()
        L17:
            return
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onStart() {
            r0 = this;
            super.onStart()
            t8.c r0 = r0.B1()
            if (r0 == 0) goto Lc
            com.apple.android.music.download.controller.a.q(r0)
        Lc:
            return
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onStop() {
            r0 = this;
            super.onStop()
            t8.c r0 = r0.B1()
            if (r0 == 0) goto Lc
            com.apple.android.music.download.controller.a.u(r0)
        Lc:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onViewCreated(android.view.View r4, android.os.Bundle r5) {
            r3 = this;
            super.onViewCreated(r4, r5)
            java.lang.String r5 = "search"
            r3.setPlayActivityFeatureName(r5)
            android.os.Bundle r5 = r3.getArguments()
            r0 = -1
            if (r5 == 0) goto L34
            android.os.Bundle r5 = r3.getArguments()
            java.lang.String r1 = "intent_key_playlist_edit_ongoing"
            int r5 = r5.getInt(r1, r0)
            r3.f2842a0 = r5
            android.os.Bundle r5 = r3.getArguments()
            java.lang.String r1 = "intent_key_playlist_track_count"
            r2 = 0
            int r5 = r5.getInt(r1, r2)
            r3.f2843b0 = r5
            android.os.Bundle r5 = r3.getArguments()
            java.lang.String r1 = "intent_key_fragments_to_pop"
            int r5 = r5.getInt(r1, r2)
            r3.numOfFragmentsToPop = r5
        L34:
            Ga.e r5 = new Ga.e
            boolean r1 = r3 instanceof com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment
            r5.<init>(r3, r1)
            r3.f2836U = r5
            int r1 = r3.f2842a0
            if (r1 == r0) goto L57
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.a.c()
            J9.a r0 = r0.f37876H
            if (r0 == 0) goto L4d
            r5.f41695b = r0
        L4d:
            Ga.e r5 = r3.f2836U
            int r0 = r3.f2843b0
            r5.f41696c = r0
            int r0 = r3.numOfFragmentsToPop
            r5.f41705y = r0
        L57:
            r5 = 2131362827(0x7f0a040b, float:1.8345446E38)
            android.view.View r5 = r4.findViewById(r5)
            com.apple.android.music.common.views.Loader r5 = (com.apple.android.music.common.views.Loader) r5
            r3.f2838W = r5
            r5 = 2131364232(0x7f0a0988, float:1.8348295E38)
            android.view.View r0 = r4.findViewById(r5)
            r3.f2839X = r0
            r0 = 2131362668(0x7f0a036c, float:1.8345123E38)
            android.view.View r0 = r4.findViewById(r0)
            r3.f2840Y = r0
            r0 = 2131362636(0x7f0a034c, float:1.8345058E38)
            android.view.View r0 = r4.findViewById(r0)
            r3.f2841Z = r0
            android.view.View r4 = r4.findViewById(r5)
            androidx.recyclerview.widget.RecyclerView r4 = (androidx.recyclerview.widget.RecyclerView) r4
            r3.f2835T = r4
            if (r4 == 0) goto L95
            androidx.recyclerview.widget.LinearLayoutManager r4 = new androidx.recyclerview.widget.LinearLayoutManager
            r3.getContext()
            r5 = 1
            r4.<init>(r5)
            androidx.recyclerview.widget.RecyclerView r3 = r3.f2835T
            r3.setLayoutManager(r4)
        L95:
            return
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void setPageReadyForMetric(boolean r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.P0
    public final boolean useWidescreenLayout() {
            r0 = this;
            android.content.Context r0 = r0.getContext()
            boolean r0 = com.apple.android.music.utils.f1.j(r0)
            return r0
    }
}
