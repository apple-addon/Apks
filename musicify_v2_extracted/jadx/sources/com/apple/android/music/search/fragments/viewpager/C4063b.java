package com.apple.android.music.search.fragments.viewpager;

import F7.C1123b;
import F7.C1124c;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.a0;
import androidx.lifecycle.C2915m;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.K;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.common.v0;
import com.apple.android.music.common.views.CustomSearchView;
import com.apple.android.music.events.ConnectedToCellularEvent;
import com.apple.android.music.events.ConnectedToWifiEvent;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Search2Hint;
import com.apple.android.music.mediaapi.models.internals.ResultsHintsResponse;
import com.apple.android.music.search.Search2HintsViewModel;
import com.apple.android.music.search2.RecentlySearchedViewModel;
import com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload;
import kotlin.Metadata;
import p338q8.AbstractC6007m5;

/* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\t\u0010\f¨\u0006\r"}, d2 = {"Lcom/apple/android/music/search/fragments/viewpager/b;", "Lcom/apple/android/music/search/fragments/viewpager/v;", "LHa/b;", "LHa/c;", "<init>", "()V", "Lcom/apple/android/music/events/ConnectedToCellularEvent;", "e", "", "onEventMainThread", "(Lcom/apple/android/music/events/ConnectedToCellularEvent;)V", "Lcom/apple/android/music/events/ConnectedToWifiEvent;", "(Lcom/apple/android/music/events/ConnectedToWifiEvent;)V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C4063b extends v implements Ha.b, Ha.c {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final /* synthetic */ int f48984n0 = 0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public AbstractC6007m5 f48985f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f48986g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public SearchHintsEpoxyController f48987h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public com.apple.android.music.metrics.d f48988i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final d0 f48989j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final d0 f48990k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public C0572b f48991l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public a f48992m0;

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements RecyclerView.r {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.r
        public final void a(RecyclerView recyclerView, MotionEvent e10) {
            kotlin.jvm.internal.l.g(e10, "e");
            int i10 = C4063b.f48984n0;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.r
        public final boolean c(RecyclerView rv, MotionEvent e10) {
            kotlin.jvm.internal.l.g(rv, "rv");
            kotlin.jvm.internal.l.g(e10, "e");
            int i10 = C4063b.f48984n0;
            C4063b.this.dismissKeyboard();
            return false;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.r
        public final void e(boolean z10) {
            int i10 = C4063b.f48984n0;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0572b extends RecyclerView.s {
        public C0572b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public final void c(RecyclerView recyclerView, int i10, int i11) {
            kotlin.jvm.internal.l.g(recyclerView, "recyclerView");
            int i12 = C4063b.f48984n0;
            if (i11 > 0 || i11 < 0) {
                C4063b.this.dismissKeyboard();
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public c() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return C4063b.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.b$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ c f48996a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(c cVar) {
            super(0);
            this.f48996a = cVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f48996a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.b$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f48997a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(p020ai.k kVar) {
            super(0);
            this.f48997a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f48997a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.b$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f48998a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(p020ai.k kVar) {
            super(0);
            this.f48998a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f48998a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.b$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public g() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return C4063b.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.b$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ g f49000a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(g gVar) {
            super(0);
            this.f49000a = gVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f49000a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.b$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f49001a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(p020ai.k kVar) {
            super(0);
            this.f49001a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f49001a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.b$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f49002a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(p020ai.k kVar) {
            super(0);
            this.f49002a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f49002a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    public C4063b() {
        C1123b c1123b = new C1123b(this, 2);
        c cVar = new c();
        p020ai.m mVar = p020ai.m.NONE;
        p020ai.k kVarA = p020ai.l.a(mVar, new d(cVar));
        kotlin.jvm.internal.H h3 = kotlin.jvm.internal.G.f62970a;
        this.f48989j0 = a0.a(this, h3.b(RecentlySearchedViewModel.class), new e(kVarA), new f(kVarA), c1123b);
        C1124c c1124c = new C1124c(this, 6);
        p020ai.k kVarA2 = p020ai.l.a(mVar, new h(new g()));
        this.f48990k0 = a0.a(this, h3.b(Search2HintsViewModel.class), new i(kVarA2), new j(kVarA2), c1124c);
        this.f48991l0 = new C0572b();
        this.f48992m0 = new a();
    }

    @Override // Ha.c
    public final void C0(MediaEntity item, int i10) {
        J9.a playlistSession;
        kotlin.jvm.internal.l.g(item, "item");
        item.getTitle();
        item.getId();
        Search2HintsViewModel search2HintsViewModelJ1 = J1();
        if (search2HintsViewModelJ1 == null || (playlistSession = search2HintsViewModelJ1.getPlaylistSession()) == null) {
            return;
        }
        J9.a.e(playlistSession, item, null, i10, 8);
    }

    @Override // Da.a
    public final void H1(Da.a.EnumC0030a searchType) {
        kotlin.jvm.internal.l.g(searchType, "searchType");
        D1();
    }

    @Override // com.apple.android.music.search.fragments.viewpager.v
    public final void I1(String str, Da.a.EnumC0030a enumC0030a) {
        reload();
    }

    public final Search2HintsViewModel J1() {
        return (Search2HintsViewModel) this.f48990k0.getValue();
    }

    public final void K1(String searchTerm) {
        kotlin.jvm.internal.l.g(searchTerm, "searchTerm");
        H1(Da.a.EnumC0030a.HINTS);
        Search2HintsViewModel search2HintsViewModelJ1 = J1();
        if (search2HintsViewModelJ1 != null) {
            search2HintsViewModelJ1.performHintSearch(searchTerm);
        }
    }

    @Override // Ha.c
    public final void U0(MediaEntity item) {
        J9.a playlistSession;
        kotlin.jvm.internal.l.g(item, "item");
        item.toString();
        Search2HintsViewModel search2HintsViewModelJ1 = J1();
        if (search2HintsViewModelJ1 == null || (playlistSession = search2HintsViewModelJ1.getPlaylistSession()) == null) {
            return;
        }
        playlistSession.n(item, null);
    }

    @Override // Ha.b
    public final void Y(MediaEntity mediaEntity) {
        Search2HintsViewModel search2HintsViewModelJ1;
        Long persistentId = mediaEntity.getPersistentId();
        if ((persistentId == null || persistentId.longValue() <= 0) && (search2HintsViewModelJ1 = J1()) != null) {
            search2HintsViewModelJ1.getPid(mediaEntity);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean adapterAllowsExternalRefresh() {
        return false;
    }

    @Override // Ha.b
    public final void c0() {
        if (A.b.g()) {
            Qb.a.f15781a.getClass();
            if (Qb.a.j()) {
                com.apple.android.music.common.r.u0(requireActivity());
                return;
            }
        }
        notifyActivityOfEvent(15, new CommerceUIPageEventPayload("subscribe", null, null));
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    /* JADX INFO: renamed from: getMetricImpressionLogger */
    public final N8.d getF26924a() {
        return this.f48988i0;
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPage() {
        return "Search_SearchHints";
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageContext() {
        return "Search";
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageId() {
        return "SearchHints";
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageSearchTerm() {
        CharSequence query;
        ComponentCallbacksC2867o parentFragment = getParentFragment();
        String string = null;
        ComponentCallbacksC2867o parentFragment2 = parentFragment != null ? parentFragment.getParentFragment() : null;
        if (!(parentFragment2 instanceof SearchActivityBaseFragment)) {
            return null;
        }
        SearchActivityBaseFragment searchActivityBaseFragment = (SearchActivityBaseFragment) parentFragment2;
        CustomSearchView customSearchView = searchActivityBaseFragment.f48950b;
        if (customSearchView != null && (query = customSearchView.getQuery()) != null) {
            string = query.toString();
        }
        return (string == null || Gj.A.Q(string)) ? searchActivityBaseFragment.f48958k : string;
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageType() {
        return "Search";
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageUrl() {
        Search2HintsViewModel search2HintsViewModelJ1;
        Search2HintsViewModel search2HintsViewModelJ2 = J1();
        String storeFrontID = search2HintsViewModelJ2 != null ? search2HintsViewModelJ2.getStoreFrontID() : null;
        if (storeFrontID == null || Gj.A.Q(storeFrontID) || (search2HintsViewModelJ1 = J1()) == null) {
            return null;
        }
        return search2HintsViewModelJ1.getPageUrl();
    }

    @Override // Ha.c
    public final Boolean isItemInSession(MediaEntity mediaEntity) {
        J9.a playlistSession;
        mediaEntity.toString();
        Search2HintsViewModel search2HintsViewModelJ1 = J1();
        if (search2HintsViewModelJ1 != null && (playlistSession = search2HintsViewModelJ1.getPlaylistSession()) != null) {
            playlistSession.f(mediaEntity);
        }
        return Boolean.FALSE;
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    /* JADX INFO: renamed from: isMetricEnabled, reason: from getter */
    public final boolean getF48986g0() {
        return this.f48986g0;
    }

    @Override // Ha.b
    public final void l0(Search2Hint search2Hint) {
        this.f2844c0.setNewSearchTerm(search2Hint != null ? search2Hint.getSearchTerm() : null);
    }

    @Override // Ha.b
    public final void o(MediaEntity mediaEntity) {
        RecentlySearchedViewModel recentlySearchedViewModel;
        if (mediaEntity == null || getActivity() == null || isFragmentFinishing() || (recentlySearchedViewModel = (RecentlySearchedViewModel) this.f48989j0.getValue()) == null) {
            return;
        }
        recentlySearchedViewModel.addToRecentlySearched(mediaEntity);
    }

    @Override // Da.a, com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f2845d0.setPageRequestTime(System.currentTimeMillis());
        Search2HintsViewModel search2HintsViewModelJ1 = J1();
        if (search2HintsViewModelJ1 != null) {
            search2HintsViewModelJ1.setAddMusicMode(isAddMusicToPlaylistMode());
        }
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment, Yb.f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.l.g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        this.f48985f0 = (AbstractC6007m5) androidx.databinding.g.d(inflater, R.layout.fragment_search, viewGroup, false, androidx.databinding.g.f30585b);
        Bundle arguments = getArguments();
        if (arguments != null && DialogHostFragmentKt.c(arguments)) {
            float dimension = getResources().getDimension(R.dimen.favorite_icon_width_16);
            float dimension2 = getResources().getDimension(R.dimen.playlist_item_margin_horizontal);
            AbstractC6007m5 abstractC6007m5 = this.f48985f0;
            if (abstractC6007m5 != null) {
                abstractC6007m5.o0(Float.valueOf(dimension2 - dimension));
            }
        }
        AbstractC6007m5 abstractC6007m6 = this.f48985f0;
        if (abstractC6007m6 != null) {
            return abstractC6007m6.f30564d;
        }
        return null;
    }

    @Override // Da.a, com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
        C0572b c0572b = this.f48991l0;
        if (c0572b != null) {
            this.f2835T.l0(c0572b);
            this.f48991l0 = null;
        }
        a aVar = this.f48992m0;
        if (aVar != null) {
            this.f2835T.k0(aVar);
            this.f48992m0 = null;
        }
        this.f48987h0 = null;
        this.f48988i0 = null;
        this.f48985f0 = null;
        super.onDestroyView();
    }

    public final void onEventMainThread(ConnectedToCellularEvent e10) {
    }

    @Override // Da.a, com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
        super.onStart();
        if (this.f48988i0 == null) {
            this.f48988i0 = new com.apple.android.music.metrics.d();
        }
        com.apple.android.music.metrics.d dVar = this.f48988i0;
        if (dVar != null) {
            dVar.a(this.f2835T);
        }
        SearchHintsEpoxyController searchHintsEpoxyController = this.f48987h0;
        if (searchHintsEpoxyController != null) {
            searchHintsEpoxyController.setImpressionLogger(this.f48988i0);
        }
    }

    @Override // Da.a, com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStop() {
        super.onStop();
        PageRenderEvent pageRenderEvent = this.f2845d0;
        if (pageRenderEvent != null) {
            com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
            pageRenderEvent.collectData();
            com.apple.android.music.metrics.f.f().d(pageRenderEvent);
        }
        com.apple.android.music.metrics.d dVar = this.f48988i0;
        if (dVar != null) {
            dVar.m(this.f2835T);
        }
    }

    @Override // com.apple.android.music.search.fragments.viewpager.v, Da.a, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        androidx.lifecycle.C viewLifecycleOwner;
        Search2HintsViewModel search2HintsViewModelJ1;
        MutableLiveData<MediaEntity> pidLiveData;
        MutableLiveData<T0<Search2HintsViewModel.b>> pageResponse;
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
        D1();
        Search2HintsViewModel search2HintsViewModelJ2 = J1();
        if (search2HintsViewModelJ2 != null && (pageResponse = search2HintsViewModelJ2.getPageResponse()) != null) {
            pageResponse.observe(getViewLifecycleOwner(), new K() { // from class: com.apple.android.music.search.fragments.viewpager.a
                /* JADX WARN: Multi-variable type inference failed */
                @Override // androidx.lifecycle.K
                public final void onChanged(Object obj) {
                    int i10 = 1;
                    T0 t9 = (T0) obj;
                    int i11 = C4063b.f48984n0;
                    if (t9 != null) {
                        C4063b c4063b = this.f48983a;
                        U0 u9 = U0.LOADING;
                        U0 u10 = t9.f40702a;
                        if (u9 == u10) {
                            c4063b.H1(Da.a.EnumC0030a.HINTS);
                        }
                        if (U0.SUCCESS != u10 && U0.CACHED != u10) {
                            if (U0.FAIL == u10) {
                                c4063b.C1();
                                c4063b.G1(new RuntimeException(), Da.a.EnumC0030a.HINTS);
                                return;
                            } else {
                                if (U0.NETWORK_FAIL == u10) {
                                    c4063b.setShowOfflineBanner(true);
                                    c4063b.showNetworkErrorPage();
                                    return;
                                }
                                return;
                            }
                        }
                        c4063b.C1();
                        Search2HintsViewModel.b bVar = (Search2HintsViewModel.b) t9.f40704c;
                        ResultsHintsResponse resultsHintsResponse = bVar != null ? bVar.f48801a : null;
                        Search2HintsViewModel search2HintsViewModelJ3 = c4063b.J1();
                        c4063b.f2837V = search2HintsViewModelJ3 != null ? search2HintsViewModelJ3.getLastHintSearchTerm() : null;
                        c4063b.E1(Da.a.EnumC0030a.HINTS);
                        if (resultsHintsResponse != null) {
                            SearchHintsEpoxyController searchHintsEpoxyController = c4063b.f48987h0;
                            if (searchHintsEpoxyController != null) {
                                Search2HintsViewModel search2HintsViewModelJ4 = c4063b.J1();
                                searchHintsEpoxyController.setCurrentSearchingTerm(search2HintsViewModelJ4 != null ? search2HintsViewModelJ4.getLastHintSearchTerm() : null);
                            }
                            SearchHintsEpoxyController searchHintsEpoxyController2 = c4063b.f48987h0;
                            if (searchHintsEpoxyController2 != null) {
                                searchHintsEpoxyController2.setData(resultsHintsResponse);
                            }
                            View view2 = c4063b.getView();
                            if (view2 != null) {
                                view2.post(new Qg.d(c4063b, i10));
                            }
                        }
                    }
                }
            });
        }
        ComponentCallbacksC2867o parentFragment = getParentFragment();
        if (parentFragment != null && (viewLifecycleOwner = parentFragment.getViewLifecycleOwner()) != null && (search2HintsViewModelJ1 = J1()) != null && (pidLiveData = search2HintsViewModelJ1.getPidLiveData()) != null) {
            pidLiveData.observe(viewLifecycleOwner, new C2915m(this, 2));
        }
        Search2HintsViewModel search2HintsViewModelJ3 = J1();
        if (search2HintsViewModelJ3 != null) {
            search2HintsViewModelJ3.setAddMusicMode(isAddMusicToPlaylistMode());
        }
        Search2HintsViewModel search2HintsViewModelJ4 = J1();
        if (search2HintsViewModelJ4 != null) {
            androidx.lifecycle.C viewLifecycleOwner2 = getViewLifecycleOwner();
            kotlin.jvm.internal.l.f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
            search2HintsViewModelJ4.observeWithLifeCycleOwner(viewLifecycleOwner2);
        }
        V7.c cVar = new V7.c(getResources().getDimension(R.dimen.padding_20), getContext());
        cVar.f23515a.setColor(requireContext().getColor(R.color.translucent_separator_color));
        cVar.f23516b = (int) TypedValue.applyDimension(1, 0.5f, getResources().getDisplayMetrics());
        this.f2835T.g(cVar);
        getContext();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(1);
        Ga.b bVar = new Ga.b(false, this);
        Search2HintsViewModel search2HintsViewModelJ5 = J1();
        J9.a playlistSession = search2HintsViewModelJ5 != null ? search2HintsViewModelJ5.getPlaylistSession() : null;
        Bundle arguments = getArguments();
        int i10 = arguments != null ? arguments.getInt("intent_key_fragments_to_pop", 0) : 0;
        if (playlistSession != null) {
            bVar.f41695b = playlistSession;
            bVar.f41705y = i10;
        }
        androidx.lifecycle.C viewLifecycleOwner3 = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        this.f48987h0 = new SearchHintsEpoxyController(this, this, bVar, viewLifecycleOwner3);
        RecyclerView recyclerView = this.f2835T;
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setHasFixedSize(true);
        SearchHintsEpoxyController searchHintsEpoxyController = this.f48987h0;
        recyclerView.setAdapter(searchHintsEpoxyController != null ? searchHintsEpoxyController.getAdapter() : null);
        if (!isAddMusicToPlaylistMode()) {
            androidx.lifecycle.C viewLifecycleOwner4 = getViewLifecycleOwner();
            kotlin.jvm.internal.l.f(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.c(recyclerView, viewLifecycleOwner4, getFloatingElementsViewModel().getContainerBottomGradientOverlayColor(), false, 24);
        }
        SearchHintsEpoxyController searchHintsEpoxyController2 = this.f48987h0;
        if (searchHintsEpoxyController2 != null) {
            searchHintsEpoxyController2.setAddMusicMode(isAddMusicToPlaylistMode());
        }
        C0572b c0572b = this.f48991l0;
        if (c0572b != null) {
            this.f2835T.j(c0572b);
        }
        a aVar = this.f48992m0;
        if (aVar != null) {
            this.f2835T.i(aVar);
        }
        if (isAddMusicToPlaylistMode()) {
            return;
        }
        Drawable drawable = Ia.d.f7557a;
        Ia.d.a.b(this.f2835T, this.f48987h0);
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void reload() {
        CustomSearchView customSearchView;
        CharSequence query;
        if (canLoadContent()) {
            removeErrorPage();
            ComponentCallbacksC2867o parentFragment = getParentFragment();
            String string = null;
            ComponentCallbacksC2867o parentFragment2 = parentFragment != null ? parentFragment.getParentFragment() : null;
            if ((parentFragment2 instanceof SearchActivityBaseFragment) && (customSearchView = ((SearchActivityBaseFragment) parentFragment2).f48950b) != null && (query = customSearchView.getQuery()) != null) {
                string = query.toString();
            }
            if (string == null || string.length() == 0) {
                return;
            }
            K1(string);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadFromFavoriteUpdateEvent(v0 newFavoriteStateItem) {
        String lastHintSearchTerm;
        kotlin.jvm.internal.l.g(newFavoriteStateItem, "newFavoriteStateItem");
        Search2HintsViewModel search2HintsViewModelJ1 = J1();
        if (search2HintsViewModelJ1 == null || (lastHintSearchTerm = search2HintsViewModelJ1.getLastHintSearchTerm()) == null) {
            return;
        }
        Search2HintsViewModel search2HintsViewModelJ2 = J1();
        if (search2HintsViewModelJ2 != null) {
            search2HintsViewModelJ2.setForceRequery(true);
        }
        Search2HintsViewModel search2HintsViewModelJ3 = J1();
        if (search2HintsViewModelJ3 != null) {
            search2HintsViewModelJ3.performHintSearch(lastHintSearchTerm);
        }
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void uncheckCheckboxItemAtPosition(String str, int i10) {
        SearchHintsEpoxyController searchHintsEpoxyController = this.f48987h0;
        if (searchHintsEpoxyController != null) {
            searchHintsEpoxyController.putBackSwipedItem(i10);
        }
    }

    public final void onEventMainThread(ConnectedToWifiEvent e10) {
    }

    @Override // Ha.b
    public final void j0() {
    }
}
