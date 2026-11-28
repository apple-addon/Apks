package com.apple.android.music.shows;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class ShowsFragment extends com.apple.android.music.common.BaseActivityFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static java.util.ArrayList f50007f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.apple.android.music.common.views.Loader f50008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.recyclerview.widget.RecyclerView f50009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.apple.android.music.shows.d f50010c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.apple.android.music.shows.ShowsViewModel f50011d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.apple.android.music.common.F0 f50012e;


    /* JADX INFO: compiled from: MusicApp */
    public class a implements java.lang.Runnable {
        @Override // java.lang.Runnable
        public final void run() {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum b extends java.lang.Enum<com.apple.android.music.shows.ShowsFragment.b> {
        private static final /* synthetic */ com.apple.android.music.shows.ShowsFragment.b[] $VALUES = null;
        public static final com.apple.android.music.shows.ShowsFragment.b CAST = null;
        public static final com.apple.android.music.shows.ShowsFragment.b DIRECTOR = null;
        public static final com.apple.android.music.shows.ShowsFragment.b PRODUCERS = null;
        public static final com.apple.android.music.shows.ShowsFragment.b SCREENWRITERS = null;
        private final java.lang.String value;

        static {
                com.apple.android.music.shows.ShowsFragment$b r0 = new com.apple.android.music.shows.ShowsFragment$b
                java.lang.String r1 = "cast"
                java.lang.String r2 = "CAST"
                r3 = 0
                r0.<init>(r2, r3, r1)
                com.apple.android.music.shows.ShowsFragment.b.CAST = r0
                com.apple.android.music.shows.ShowsFragment$b r1 = new com.apple.android.music.shows.ShowsFragment$b
                java.lang.String r2 = "producers"
                java.lang.String r3 = "PRODUCERS"
                r4 = 1
                r1.<init>(r3, r4, r2)
                com.apple.android.music.shows.ShowsFragment.b.PRODUCERS = r1
                com.apple.android.music.shows.ShowsFragment$b r2 = new com.apple.android.music.shows.ShowsFragment$b
                java.lang.String r3 = "directors"
                java.lang.String r4 = "DIRECTOR"
                r5 = 2
                r2.<init>(r4, r5, r3)
                com.apple.android.music.shows.ShowsFragment.b.DIRECTOR = r2
                com.apple.android.music.shows.ShowsFragment$b r3 = new com.apple.android.music.shows.ShowsFragment$b
                java.lang.String r4 = "screenwriters"
                java.lang.String r5 = "SCREENWRITERS"
                r6 = 3
                r3.<init>(r5, r6, r4)
                com.apple.android.music.shows.ShowsFragment.b.SCREENWRITERS = r3
                com.apple.android.music.shows.ShowsFragment$b[] r0 = new com.apple.android.music.shows.ShowsFragment.b[]{r0, r1, r2, r3}
                com.apple.android.music.shows.ShowsFragment.b.$VALUES = r0
                return
        }

        public b(java.lang.String r1, int r2, java.lang.String r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static com.apple.android.music.shows.ShowsFragment.b a(java.lang.String r6) {
                com.apple.android.music.shows.ShowsFragment$b[] r0 = values()
                int r1 = r0.length
                r2 = 0
                r3 = 0
            L7:
                if (r3 >= r1) goto L17
                r4 = r0[r3]
                java.lang.String r5 = r4.value
                boolean r5 = r5.equalsIgnoreCase(r6)
                if (r5 == 0) goto L14
                r2 = r4
            L14:
                int r3 = r3 + 1
                goto L7
            L17:
                return r2
        }

        public static com.apple.android.music.shows.ShowsFragment.b valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.shows.ShowsFragment$b> r0 = com.apple.android.music.shows.ShowsFragment.b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.shows.ShowsFragment$b r1 = (com.apple.android.music.shows.ShowsFragment.b) r1
                return r1
        }

        public static com.apple.android.music.shows.ShowsFragment.b[] values() {
                com.apple.android.music.shows.ShowsFragment$b[] r0 = com.apple.android.music.shows.ShowsFragment.b.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.shows.ShowsFragment$b[] r0 = (com.apple.android.music.shows.ShowsFragment.b[]) r0
                return r0
        }
    }

    public ShowsFragment() {
            r0 = this;
            r0.<init>()
            return
    }

    public static void r1(com.apple.android.music.shows.ShowsFragment r4, com.apple.android.music.shows.c r5) {
            Z6.d r0 = new Z6.d
            android.content.Context r1 = r4.getContext()
            com.apple.android.music.shows.e r2 = new com.apple.android.music.shows.e
            com.apple.android.music.shows.ShowsViewModel r3 = r4.f50011d
            boolean r3 = r3.isEpisode()
            r2.<init>(r3)
            com.apple.android.music.common.views.l0 r3 = r4.getScrollStateHolder()
            r0.<init>(r1, r5, r2, r3)
            com.apple.android.music.shows.a r5 = new com.apple.android.music.shows.a
            r5.<init>(r4)
            r0.l = r5
            com.apple.android.music.shows.d r5 = r4.f50010c
            r0.z(r5)
            androidx.recyclerview.widget.RecyclerView r5 = r4.f50009b
            androidx.recyclerview.widget.LinearLayoutManager r1 = r4.t1()
            r5.setLayoutManager(r1)
            com.apple.android.music.common.F0 r5 = r4.f50012e
            if (r5 != 0) goto L45
            com.apple.android.music.common.F0 r5 = new com.apple.android.music.common.F0
            android.content.Context r1 = r4.getContext()
            int r2 = r4.s1()
            r5.<init>(r1, r2)
            r4.f50012e = r5
            androidx.recyclerview.widget.RecyclerView r1 = r4.f50009b
            r1.g(r5)
        L45:
            androidx.recyclerview.widget.RecyclerView r5 = r4.f50009b
            r5.setAdapter(r0)
            com.apple.android.music.common.views.Loader r4 = r4.f50008a
            r4.b()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final com.apple.android.music.common.I0.b getCallback() {
            r0 = this;
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final androidx.recyclerview.widget.RecyclerView getRecyclerView() {
            r0 = this;
            androidx.recyclerview.widget.RecyclerView r0 = r0.f50009b
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final java.util.List<p160h8.a> getTitleScrollListenerViewBundles() {
            r0 = this;
            java.util.ArrayList r0 = com.apple.android.music.shows.ShowsFragment.f50007f
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onBookKeeperUpdateEvent(com.apple.android.music.player.bookkeeper.BookKeeperUpdateEvent r1) {
            r0 = this;
            androidx.fragment.app.t r1 = r0.getActivity()
            if (r1 != 0) goto L7
            return
        L7:
            androidx.fragment.app.t r0 = r0.getActivity()
            com.apple.android.music.shows.ShowsFragment$a r1 = new com.apple.android.music.shows.ShowsFragment$a
            r1.<init>()
            r0.runOnUiThread(r1)
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o, android.content.ComponentCallbacks
    public final void onConfigurationChanged(android.content.res.Configuration r2) {
            r1 = this;
            super.onConfigurationChanged(r2)
            android.content.Context r2 = r1.getContext()
            androidx.recyclerview.widget.RecyclerView r0 = r1.f50009b
            int r1 = r1.s1()
            com.apple.android.music.utils.f1.l(r2, r0, r1)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r6) {
            r5 = this;
            super.onCreate(r6)
            ic.d r6 = new ic.d
            com.apple.android.music.figarometrics.events.PageRenderEvent r0 = r5.metricsPageRenderEvent
            r6.<init>(r0)
            androidx.lifecycle.f0 r0 = r5.getViewModelStore()
            s3.a r1 = r5.getDefaultViewModelCreationExtras()
            java.lang.String r2 = "store"
            kotlin.jvm.internal.l.g(r0, r2)
            java.lang.String r2 = "defaultCreationExtras"
            kotlin.jvm.internal.l.g(r1, r2)
            u3.d r2 = new u3.d
            r2.<init>(r0, r6, r1)
            java.lang.Class<com.apple.android.music.shows.ShowsViewModel> r6 = com.apple.android.music.shows.ShowsViewModel.class
            vi.d r6 = p287ni.a.k(r6)
            java.lang.String r0 = r6.h()
            if (r0 == 0) goto La3
            java.lang.String r1 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r0 = r1.concat(r0)
            androidx.lifecycle.b0 r6 = r2.a(r0, r6)
            com.apple.android.music.shows.ShowsViewModel r6 = (com.apple.android.music.shows.ShowsViewModel) r6
            r5.f50011d = r6
            android.os.Bundle r6 = r5.getArguments()
            if (r6 == 0) goto L52
            java.lang.String r0 = "intent_key_recommendation_id"
            java.lang.String r6 = r6.getString(r0)
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            if (r0 != 0) goto L52
            com.apple.android.music.shows.ShowsViewModel r0 = r5.f50011d
            r0.setRecommendationId(r6)
        L52:
            com.apple.android.music.shows.d r6 = new com.apple.android.music.shows.d
            android.content.Context r0 = r5.getContext()
            r1 = 0
            r6.<init>(r0, r1)
            r5.f50010c = r6
            java.util.ArrayList r5 = com.apple.android.music.shows.ShowsFragment.f50007f
            if (r5 != 0) goto La2
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            com.apple.android.music.shows.ShowsFragment.f50007f = r5
            h8.a r6 = new h8.a
            r0 = 2131363376(0x7f0a0630, float:1.834656E38)
            r1 = 2131363400(0x7f0a0648, float:1.8346608E38)
            r2 = 0
            r6.<init>(r0, r1, r2)
            r5.add(r6)
            java.util.ArrayList r5 = com.apple.android.music.shows.ShowsFragment.f50007f
            h8.a r6 = new h8.a
            r3 = 2131363394(0x7f0a0642, float:1.8346596E38)
            r4 = 2131362002(0x7f0a00d2, float:1.8343772E38)
            r6.<init>(r0, r3, r4)
            r5.add(r6)
            java.util.ArrayList r5 = com.apple.android.music.shows.ShowsFragment.f50007f
            h8.a r6 = new h8.a
            r0 = 2131363395(0x7f0a0643, float:1.8346598E38)
            r6.<init>(r0, r1, r2)
            r5.add(r6)
            java.util.ArrayList r5 = com.apple.android.music.shows.ShowsFragment.f50007f
            h8.a r6 = new h8.a
            r1 = 2131363385(0x7f0a0639, float:1.8346577E38)
            r6.<init>(r0, r1, r4)
            r5.add(r6)
        La2:
            return
        La3:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "Local and anonymous classes can not be ViewModels"
            r5.<init>(r6)
            throw r5
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r3, android.view.ViewGroup r4, android.os.Bundle r5) {
            r2 = this;
            super.onCreateView(r3, r4, r5)
            java.lang.String r5 = "movies"
            r2.pushPlayActivityFeatureName(r5)
            q8.W2 r5 = androidx.databinding.g.f30585b
            r0 = 2131560241(0x7f0d0731, float:1.8745849E38)
            r1 = 0
            androidx.databinding.ViewDataBinding r3 = androidx.databinding.g.d(r3, r0, r4, r1, r5)
            android.view.View r3 = r3.f30564d
            r4 = 2131362827(0x7f0a040b, float:1.8345446E38)
            android.view.View r4 = r3.findViewById(r4)
            com.apple.android.music.common.views.Loader r4 = (com.apple.android.music.common.views.Loader) r4
            r2.f50008a = r4
            r5 = 1
            r4.e(r5)
            r4 = 2131363597(0x7f0a070d, float:1.8347007E38)
            android.view.View r4 = r3.findViewById(r4)
            androidx.recyclerview.widget.RecyclerView r4 = (androidx.recyclerview.widget.RecyclerView) r4
            r2.f50009b = r4
            r4.setVisibility(r1)
            androidx.recyclerview.widget.RecyclerView r4 = r2.f50009b
            androidx.recyclerview.widget.LinearLayoutManager r5 = r2.t1()
            r4.setLayoutManager(r5)
            r2.u1()
            com.apple.android.music.shows.ShowsViewModel r4 = r2.f50011d
            androidx.lifecycle.MutableLiveData r4 = r4.getPageResponse()
            androidx.lifecycle.C r5 = r2.getViewLifecycleOwner()
            com.apple.android.music.shows.ShowsFragment$1 r0 = new com.apple.android.music.shows.ShowsFragment$1
            r0.<init>(r2)
            r4.observe(r5, r0)
            C3.k r2 = new C3.k
            r2.<init>()
            java.util.WeakHashMap<android.view.View, x2.Q> r4 = p468x2.E.f82782a
            x2.E.d.m(r3, r2)
            return r3
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroy() {
            r2 = this;
            super.onDestroy()
            com.apple.android.music.common.F0 r0 = r2.f50012e
            if (r0 == 0) goto Lf
            androidx.recyclerview.widget.RecyclerView r1 = r2.f50009b
            r1.i0(r0)
            r0 = 0
            r2.f50012e = r0
        Lf:
            androidx.recyclerview.widget.RecyclerView r2 = r2.f50009b
            if (r2 == 0) goto L1a
            java.util.ArrayList r2 = r2.f33147M0
            if (r2 == 0) goto L1a
            r2.clear()
        L1a:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r1, android.os.Bundle r2) {
            r0 = this;
            super.onViewCreated(r1, r2)
            com.apple.android.music.shows.ShowsViewModel r2 = r0.f50011d
            java.lang.String r2 = r2.getUrl()
            if (r2 == 0) goto L10
            com.apple.android.music.shows.ShowsViewModel r0 = r0.f50011d
            r0.loadDataFromServer()
        L10:
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            x2.E.c.b(r1)
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void reload() {
            r0 = this;
            r0.u1()
            return
    }

    public final int s1() {
            r0 = this;
            android.content.Context r0 = r0.getContext()
            boolean r0 = com.apple.android.music.utils.f1.j(r0)
            if (r0 == 0) goto Lc
            r0 = 2
            return r0
        Lc:
            r0 = 1
            return r0
    }

    public final androidx.recyclerview.widget.LinearLayoutManager t1() {
            r2 = this;
            android.content.Context r0 = r2.getContext()
            boolean r0 = com.apple.android.music.utils.f1.j(r0)
            if (r0 == 0) goto L1e
            androidx.recyclerview.widget.GridLayoutManager r0 = new androidx.recyclerview.widget.GridLayoutManager
            r2.getContext()
            int r1 = r2.s1()
            r0.<init>(r1)
            com.apple.android.music.shows.b r1 = new com.apple.android.music.shows.b
            r1.<init>(r2)
            r0.f33063n0 = r1
            return r0
        L1e:
            androidx.recyclerview.widget.LinearLayoutManager r0 = new androidx.recyclerview.widget.LinearLayoutManager
            r2.getContext()
            r2 = 1
            r0.<init>(r2)
            return r0
    }

    public final void u1() {
            r6 = this;
            android.os.Bundle r0 = r6.getArguments()
            com.apple.android.music.shows.ShowsViewModel r1 = r6.f50011d
            android.content.res.Resources r2 = r6.getResources()
            r3 = 2131100656(0x7f0603f0, float:1.78137E38)
            int r2 = r2.getColor(r3)
            r1.setExtrasBackgroundColor(r2)
            com.apple.android.music.shows.ShowsViewModel r1 = r6.f50011d
            android.text.style.TextAppearanceSpan r2 = new android.text.style.TextAppearanceSpan
            android.content.Context r3 = r6.getContext()
            r4 = 2132083417(0x7f1502d9, float:1.9806976E38)
            r2.<init>(r3, r4)
            android.text.style.TextAppearanceSpan r3 = new android.text.style.TextAppearanceSpan
            android.content.Context r4 = r6.getContext()
            r5 = 2132083423(0x7f1502df, float:1.9806988E38)
            r3.<init>(r4, r5)
            r1.setCastCrewTextAppearanceSpans(r2, r3)
            com.apple.android.music.shows.ShowsViewModel r6 = r6.f50011d
            r6.init(r0)
            return
    }
}
