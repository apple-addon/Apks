package com.apple.android.music.browse;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class TopChartsFragment extends com.apple.android.music.common.BaseActivityFragment {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ int f38348x = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.apple.android.music.common.views.Loader f38349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.recyclerview.widget.RecyclerView f38350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.apple.android.music.browse.d f38351c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.apple.android.music.browse.TopChartViewModel f38352d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p010a8.a f38353e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public android.view.ViewStub f38354f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.apple.android.music.browse.c f38355g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Z6.d f38356h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.apple.android.music.browse.q f38357j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public java.lang.String f38358k;
    public java.lang.String l;


    /* JADX INFO: compiled from: MusicApp */
    public class a implements a8.d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.browse.TopChartsFragment f38359a;

        public a(com.apple.android.music.browse.TopChartsFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f38359a = r1
                return
        }

        @Override // a8.d.a
        public final void a(p010a8.a r3, android.widget.PopupWindow r4) {
                r2 = this;
                int r0 = r3.f28852e
                com.apple.android.music.browse.TopChartsFragment r2 = r2.f38359a
                r1 = 1001(0x3e9, float:1.403E-42)
                if (r0 != r1) goto L13
                android.content.Context r2 = r2.requireContext()
                r3 = 2131361932(0x7f0a008c, float:1.834363E38)
                M9.p.a(r2, r3)
                goto L4d
            L13:
                r1 = 1002(0x3ea, float:1.404E-42)
                if (r0 != r1) goto L22
                android.content.Context r2 = r2.requireContext()
                r3 = 2131361878(0x7f0a0056, float:1.834352E38)
                M9.p.a(r2, r3)
                goto L4d
            L22:
                boolean r0 = r3.f28853f
                if (r0 == 0) goto L4d
                com.apple.android.music.browse.TopChartViewModel r0 = r2.f38352d
                java.util.List r0 = r0.getChartGenreList()
                int r3 = r3.f28852e
                java.lang.Object r3 = r0.get(r3)
                com.apple.android.music.model.Link r3 = (com.apple.android.music.model.Link) r3
                com.apple.android.music.browse.TopChartViewModel r0 = r2.f38352d
                java.lang.String r1 = r3.getUrl()
                r0.setUrl(r1)
                com.apple.android.music.browse.TopChartViewModel r0 = r2.f38352d
                r0.setSelectedChartGenre(r3)
                com.apple.android.music.browse.TopChartViewModel r3 = r2.f38352d
                r3.invalidate()
                r3 = 0
                r2.f38357j = r3
                r2.reload()
            L4d:
                r4.dismiss()
                return
        }
    }

    public TopChartsFragment() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f38358k = r0
            r1.l = r0
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final com.apple.android.music.common.I0.b getCallback() {
            r0 = this;
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPage() {
            r1 = this;
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            com.apple.android.music.figarometrics.events.Event$PageType r0 = com.apple.android.music.figarometrics.events.Event.PageType.Genre
            java.lang.String r0 = r0.name()
            r1.append(r0)
            java.lang.String r0 = "_"
            r1.append(r0)
            com.apple.android.music.figarometrics.events.Event$PageId r0 = com.apple.android.music.figarometrics.events.Event.PageId.TopCharts
            java.lang.String r0 = r0.name()
            r1.append(r0)
            java.lang.String r1 = r1.toString()
            return r1
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageContext() {
            r0 = this;
            com.apple.android.music.figarometrics.events.Event$PageContext r0 = com.apple.android.music.figarometrics.events.Event.PageContext.New
            java.lang.String r0 = r0.name()
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.util.HashMap<java.lang.String, java.lang.Object> getMetricPageDetails() {
            r2 = this;
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            com.apple.android.music.figarometrics.events.Event$PageId r0 = com.apple.android.music.figarometrics.events.Event.PageId.TopCharts
            java.lang.String r0 = r0.name()
            java.lang.String r1 = "grouping"
            r2.put(r1, r0)
            return r2
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageId() {
            r0 = this;
            com.apple.android.music.figarometrics.events.Event$PageId r0 = com.apple.android.music.figarometrics.events.Event.PageId.TopCharts
            java.lang.String r0 = r0.name()
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageType() {
            r0 = this;
            com.apple.android.music.figarometrics.events.Event$PageType r0 = com.apple.android.music.figarometrics.events.Event.PageType.Genre
            java.lang.String r0 = r0.name()
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
            r0 = this;
            r0 = 2131689490(0x7f0f0012, float:1.9007997E38)
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final androidx.recyclerview.widget.RecyclerView getRecyclerView() {
            r0 = this;
            androidx.recyclerview.widget.RecyclerView r0 = r0.f38350b
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r3) {
            r2 = this;
            super.onCreate(r3)
            android.os.Bundle r3 = r2.getArguments()
            if (r3 == 0) goto L4d
            android.os.Bundle r3 = r2.getArguments()
            java.lang.String r0 = "url"
            if (r3 == 0) goto L26
            java.lang.String r1 = r3.getString(r0)
            if (r1 == 0) goto L26
            java.lang.String r0 = r3.getString(r0)
            r2.f38358k = r0
            java.lang.String r0 = "titleOfPage"
            java.lang.String r3 = r3.getString(r0)
            r2.l = r3
            goto L38
        L26:
            android.os.Bundle r3 = r2.getArguments()
            if (r3 == 0) goto L38
            android.os.Bundle r3 = r2.getArguments()
            java.lang.String r1 = ""
            java.lang.String r3 = r3.getString(r0, r1)
            r2.f38358k = r3
        L38:
            java.lang.String r3 = r2.f38358k
            android.net.Uri r3 = android.net.Uri.parse(r3)
            java.lang.String r3 = r3.getScheme()
            if (r3 != 0) goto L4d
            r3 = 2132020026(0x7f140b3a, float:1.9678404E38)
            java.lang.String r3 = r2.getString(r3)
            r2.f38358k = r3
        L4d:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreateOptionsMenu(android.view.Menu r6, android.view.MenuInflater r7) {
            r5 = this;
            super.onCreateOptionsMenu(r6, r7)
            com.apple.android.music.browse.TopChartViewModel r6 = r5.f38352d
            java.util.List r6 = r6.getChartGenreList()
            com.apple.android.music.browse.TopChartViewModel r7 = r5.f38352d
            com.apple.android.music.model.Link r7 = r7.getSelectedChartGenre()
            if (r6 == 0) goto L5d
            boolean r0 = r6.isEmpty()
            if (r0 != 0) goto L5d
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
        L1d:
            int r2 = r6.size()
            if (r1 >= r2) goto L4f
            a8.a r2 = new a8.a
            java.lang.Object r3 = r6.get(r1)
            com.apple.android.music.model.Link r3 = (com.apple.android.music.model.Link) r3
            java.lang.String r3 = r3.getTitle()
            r2.<init>(r1, r3)
            r3 = 1
            r2.f28853f = r3
            java.lang.String r3 = r7.getId()
            java.lang.Object r4 = r6.get(r1)
            com.apple.android.music.model.Link r4 = (com.apple.android.music.model.Link) r4
            java.lang.String r4 = r4.getId()
            boolean r3 = r3.equals(r4)
            r2.f28848a = r3
            r0.add(r2)
            int r1 = r1 + 1
            goto L1d
        L4f:
            a8.a r6 = new a8.a
            r7 = -10
            r1 = 2132018573(0x7f14058d, float:1.9675456E38)
            r6.<init>(r7, r1)
            r5.f38353e = r6
            r6.f28850c = r0
        L5d:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r5, android.view.ViewGroup r6, android.os.Bundle r7) {
            r4 = this;
            super.onCreateView(r5, r6, r7)
            android.view.ViewGroup r7 = r4.rootView
            java.util.Objects.toString(r7)
            android.view.ViewGroup r7 = r4.rootView
            if (r7 == 0) goto Ld
            return r7
        Ld:
            java.lang.String r7 = "top_charts"
            r4.pushPlayActivityFeatureName(r7)
            r7 = 2131559015(0x7f0d0267, float:1.8743362E38)
            r0 = 0
            android.view.View r5 = r5.inflate(r7, r6, r0)
            r6 = 2131362817(0x7f0a0401, float:1.8345425E38)
            android.view.View r6 = r5.findViewById(r6)
            android.view.ViewStub r6 = (android.view.ViewStub) r6
            r4.f38354f = r6
            r7 = 2131559323(0x7f0d039b, float:1.8743987E38)
            r6.setLayoutResource(r7)
            ic.b r6 = new ic.b
            com.apple.android.music.figarometrics.events.PageRenderEvent r7 = r4.metricsPageRenderEvent
            r6.<init>(r7)
            androidx.lifecycle.f0 r7 = r4.getViewModelStore()
            s3.a r1 = r4.getDefaultViewModelCreationExtras()
            java.lang.String r2 = "store"
            kotlin.jvm.internal.l.g(r7, r2)
            java.lang.String r2 = "defaultCreationExtras"
            kotlin.jvm.internal.l.g(r1, r2)
            u3.d r2 = new u3.d
            r2.<init>(r7, r6, r1)
            java.lang.Class<com.apple.android.music.browse.TopChartViewModel> r6 = com.apple.android.music.browse.TopChartViewModel.class
            vi.d r6 = p287ni.a.k(r6)
            java.lang.String r7 = r6.h()
            if (r7 == 0) goto Lf9
            java.lang.String r1 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r7 = r1.concat(r7)
            androidx.lifecycle.b0 r6 = r2.a(r7, r6)
            com.apple.android.music.browse.TopChartViewModel r6 = (com.apple.android.music.browse.TopChartViewModel) r6
            r4.f38352d = r6
            java.lang.String r7 = r4.f38358k
            if (r7 == 0) goto L71
            java.lang.String r1 = r4.l
            r6.init(r7, r1)
            com.apple.android.music.browse.TopChartViewModel r6 = r4.f38352d
            r6.reload()
        L71:
            android.view.ViewGroup r6 = r4.rootView
            r7 = 1
            if (r6 != 0) goto Ld0
            android.view.ViewStub r6 = r4.f38354f
            android.view.View r6 = r6.inflate()
            android.view.ViewParent r6 = r6.getParent()
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            r4.rootView = r6
            r1 = 2131362827(0x7f0a040b, float:1.8345446E38)
            android.view.View r6 = r6.findViewById(r1)
            com.apple.android.music.common.views.Loader r6 = (com.apple.android.music.common.views.Loader) r6
            r4.f38349a = r6
            android.view.ViewGroup r6 = r4.rootView
            r1 = 2131363597(0x7f0a070d, float:1.8347007E38)
            android.view.View r6 = r6.findViewById(r1)
            androidx.recyclerview.widget.RecyclerView r6 = (androidx.recyclerview.widget.RecyclerView) r6
            r4.f38350b = r6
            r6.setVisibility(r0)
            androidx.recyclerview.widget.LinearLayoutManager r6 = new androidx.recyclerview.widget.LinearLayoutManager
            r4.getContext()
            r6.<init>(r7)
            r6.v1(r7)
            androidx.recyclerview.widget.RecyclerView r0 = r4.f38350b
            r0.setLayoutManager(r6)
            androidx.recyclerview.widget.RecyclerView r6 = r4.f38350b
            com.apple.android.music.common.B0 r0 = new com.apple.android.music.common.B0
            r0.<init>()
            r0.f40337a = r6
            android.content.Context r1 = r6.getContext()
            android.view.ViewConfiguration r1 = android.view.ViewConfiguration.get(r1)
            int r1 = r1.getScaledTouchSlop()
            com.apple.android.music.common.B0.f40336g = r1
            r6.setOnTouchListener(r0)
            com.apple.android.music.browse.d r6 = new com.apple.android.music.browse.d
            r6.<init>()
            r4.f38351c = r6
        Ld0:
            com.apple.android.music.browse.c r6 = new com.apple.android.music.browse.c
            r6.<init>()
            lc.c r0 = new lc.c
            r0.<init>()
            r6.f38365c = r0
            r4.f38355g = r6
            Z6.d r6 = new Z6.d
            android.content.Context r0 = r4.getContext()
            com.apple.android.music.browse.c r1 = r4.f38355g
            com.apple.android.music.common.views.l0 r2 = r4.getScrollStateHolder()
            r3 = 0
            r6.<init>(r0, r3, r1, r2)
            r4.f38356h = r6
            androidx.recyclerview.widget.RecyclerView r0 = r4.f38350b
            r0.setAdapter(r6)
            r4.setHasOptionsMenu(r7)
            return r5
        Lf9:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "Local and anonymous classes can not be ViewModels"
            r4.<init>(r5)
            throw r4
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
            r1 = this;
            super.onDestroyView()
            r0 = 0
            r1.f38357j = r0
            r1.f38354f = r0
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDetach() {
            r1 = this;
            super.onDetach()
            r0 = 0
            r1.rootView = r0
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final boolean onOptionsItemSelected(android.view.MenuItem r5) {
            r4 = this;
            int r0 = r5.getItemId()
            r1 = 2131361921(0x7f0a0081, float:1.8343608E38)
            if (r0 != r1) goto L73
            androidx.fragment.app.t r5 = r4.getActivity()
            android.view.View r5 = r5.findViewById(r1)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            a8.a r1 = new a8.a
            r2 = 2132019512(0x7f140938, float:1.967736E38)
            java.lang.String r2 = r4.getString(r2)
            r3 = 1001(0x3e9, float:1.403E-42)
            r1.<init>(r3, r2)
            r0.add(r1)
            lb.b r1 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r1 = r1.a()
            boolean r1 = r1.isLoggedIn()
            if (r1 == 0) goto L46
            a8.a r1 = new a8.a
            r2 = 2132017461(0x7f140135, float:1.9673201E38)
            java.lang.String r2 = r4.getString(r2)
            r3 = 1002(0x3ea, float:1.404E-42)
            r1.<init>(r3, r2)
            r0.add(r1)
        L46:
            a8.a r1 = r4.f38353e
            if (r1 == 0) goto L65
            r0.add(r1)
            a8.a r1 = r4.f38353e
            java.util.ArrayList r1 = r1.f28850c
            java.util.Iterator r1 = r1.iterator()
        L55:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L65
            java.lang.Object r2 = r1.next()
            a8.a r2 = (p010a8.a) r2
            r0.add(r2)
            goto L55
        L65:
            android.content.Context r1 = r4.getContext()
            com.apple.android.music.browse.TopChartsFragment$a r2 = new com.apple.android.music.browse.TopChartsFragment$a
            r2.<init>(r4)
            p010a8.b.a(r1, r5, r0, r2)
            r4 = 0
            return r4
        L73:
            boolean r4 = super.onOptionsItemSelected(r5)
            return r4
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r4, android.os.Bundle r5) {
            r3 = this;
            super.onViewCreated(r4, r5)
            androidx.recyclerview.widget.RecyclerView r4 = r3.f38350b
            androidx.lifecycle.C r5 = r3.getViewLifecycleOwner()
            com.apple.android.music.viewmodel.FloatingElementsViewModel r0 = r3.getFloatingElementsViewModel()
            androidx.lifecycle.H r0 = r0.getContainerBottomGradientOverlayColor()
            r1 = 1
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.d(r4, r5, r0, r1)
            com.apple.android.music.browse.m r4 = com.apple.android.music.browse.m.f38382a
            android.view.View r4 = r3.getView()
            if (r4 == 0) goto L27
            r5 = 2131362134(0x7f0a0156, float:1.834404E38)
            android.view.View r4 = r4.findViewById(r5)
            eightbitlab.com.blurview.BlurTarget r4 = (eightbitlab.com.blurview.BlurTarget) r4
            goto L28
        L27:
            r4 = 0
        L28:
            android.view.View r5 = r3.getView()
            if (r5 == 0) goto L4e
            r0 = 2131362804(0x7f0a03f4, float:1.8345399E38)
            android.view.View r5 = r5.findViewById(r0)
            androidx.compose.ui.platform.ComposeView r5 = (androidx.compose.ui.platform.ComposeView) r5
            if (r5 == 0) goto L4e
            p1.i1$c r0 = p1.i1.c.f67935a
            r5.setViewCompositionStrategy(r0)
            com.apple.android.music.browse.p r0 = new com.apple.android.music.browse.p
            r0.<init>(r4, r3)
            H0.h r4 = new H0.h
            r2 = -935586956(0xffffffffc83c1374, float:-192589.81)
            r4.<init>(r2, r0, r1)
            r5.setContent(r4)
        L4e:
            com.apple.android.music.browse.TopChartViewModel r4 = r3.f38352d
            androidx.lifecycle.MutableLiveData r4 = r4.getPageResponse()
            androidx.lifecycle.C r5 = r3.getViewLifecycleOwner()
            com.apple.android.music.browse.TopChartsFragment$1 r0 = new com.apple.android.music.browse.TopChartsFragment$1
            r0.<init>(r3)
            r4.observe(r5, r0)
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void reload() {
            r1 = this;
            com.apple.android.music.browse.TopChartViewModel r0 = r1.f38352d
            if (r0 == 0) goto Lf
            boolean r0 = r1.initLoadContent()
            if (r0 == 0) goto Lf
            com.apple.android.music.browse.TopChartViewModel r1 = r1.f38352d
            r1.reload()
        Lf:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a
    public final void scrollToTop() {
            r1 = this;
            androidx.recyclerview.widget.RecyclerView r1 = r1.f38350b
            if (r1 == 0) goto L8
            r0 = 0
            r1.u0(r0)
        L8:
            return
    }
}
