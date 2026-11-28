package com.apple.android.music.search.fragments.viewpager;

import F7.C1127f;
import F7.C1128g;
import Sb.F5;
import Sb.K1;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.a0;
import androidx.lifecycle.C2916n;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.common.v0;
import com.apple.android.music.common.views.CustomSearchView;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.library.LibraryBaseViewModel;
import com.apple.android.music.library.Search2LibraryTabViewModelImp;
import com.apple.android.music.library.fragments.LibraryBaseFragment;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Search2Hint;
import com.apple.android.music.player.C3890e;
import com.apple.android.music.search.Search2PageResultsViewModel;
import com.apple.android.music.search.SearchViewModel;
import com.apple.android.music.search2.RecentlySearchedViewModel;
import com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload;
import java.util.Objects;
import kotlin.Metadata;
import p202ja.Y;
import p338q8.AbstractC6058p5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;", "Lcom/apple/android/music/search/fragments/viewpager/v;", "LHa/b;", "LHa/c;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Search2LibraryFragment extends v implements Ha.b, Ha.c {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final /* synthetic */ int f48885o0 = 0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public Hh.i f48886f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public C4064c f48887g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f48888h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public SearchLibraryTopHintsEpoxyController f48889i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public com.apple.android.music.metrics.d f48890j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final d0 f48891k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final d0 f48892l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public b f48893m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public c f48894n0;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f48895a;

        static {
            int[] iArr = new int[U0.values().length];
            try {
                iArr[U0.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[U0.CACHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[U0.SUCCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[U0.FAIL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f48895a = iArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements RecyclerView.r {
        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.r
        public final void a(RecyclerView recyclerView, MotionEvent e10) {
            kotlin.jvm.internal.l.g(e10, "e");
            int i10 = Search2LibraryFragment.f48885o0;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.r
        public final boolean c(RecyclerView rv, MotionEvent e10) {
            kotlin.jvm.internal.l.g(rv, "rv");
            kotlin.jvm.internal.l.g(e10, "e");
            int i10 = Search2LibraryFragment.f48885o0;
            Search2LibraryFragment.this.dismissKeyboard();
            return false;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.r
        public final void e(boolean z10) {
            int i10 = Search2LibraryFragment.f48885o0;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends RecyclerView.s {
        public c() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public final void c(RecyclerView recyclerView, int i10, int i11) {
            kotlin.jvm.internal.l.g(recyclerView, "recyclerView");
            int i12 = Search2LibraryFragment.f48885o0;
            if (i11 > 0 || i11 < 0) {
                Search2LibraryFragment.this.dismissKeyboard();
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public d() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return Search2LibraryFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d f48899a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(d dVar) {
            super(0);
            this.f48899a = dVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f48899a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f48900a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(p020ai.k kVar) {
            super(0);
            this.f48900a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f48900a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f48901a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(p020ai.k kVar) {
            super(0);
            this.f48901a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f48901a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public h() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return Search2LibraryFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ h f48903a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(h hVar) {
            super(0);
            this.f48903a = hVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f48903a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f48904a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(p020ai.k kVar) {
            super(0);
            this.f48904a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f48904a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f48905a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(p020ai.k kVar) {
            super(0);
            this.f48905a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f48905a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    public Search2LibraryFragment() {
        C1127f c1127f = new C1127f(this, 9);
        d dVar = new d();
        p020ai.m mVar = p020ai.m.NONE;
        p020ai.k kVarA = p020ai.l.a(mVar, new e(dVar));
        kotlin.jvm.internal.H h3 = kotlin.jvm.internal.G.f62970a;
        this.f48891k0 = a0.a(this, h3.b(RecentlySearchedViewModel.class), new f(kVarA), new g(kVarA), c1127f);
        C1128g c1128g = new C1128g(this, 5);
        p020ai.k kVarA2 = p020ai.l.a(mVar, new i(new h()));
        this.f48892l0 = a0.a(this, h3.b(Search2PageResultsViewModel.class), new j(kVarA2), new k(kVarA2), c1128g);
        this.f48893m0 = new b();
        this.f48894n0 = new c();
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment
    public final void A1(boolean z10) {
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        boolean zE = mediaLibraryD0 != null ? ((com.apple.android.medialibrary.library.a) mediaLibraryD0).E() : false;
        boolean zR = mediaLibraryD0 != null ? ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r() : false;
        if (zE || zR) {
            super.A1(false);
        } else {
            super.A1(z10);
        }
    }

    @Override // Ha.c
    public final void C0(MediaEntity item, int i10) {
        J9.a playlistSession;
        kotlin.jvm.internal.l.g(item, "item");
        item.getTitle();
        item.getId();
        Search2PageResultsViewModel search2PageResultsViewModelJ1 = J1();
        if (search2PageResultsViewModelJ1 == null || (playlistSession = search2PageResultsViewModelJ1.getPlaylistSession()) == null) {
            return;
        }
        J9.a.e(playlistSession, item, null, i10, 8);
    }

    @Override // com.apple.android.music.search.fragments.viewpager.v
    public final void I1(String str, Da.a.EnumC0030a searchType) {
        kotlin.jvm.internal.l.g(searchType, "searchType");
    }

    public final Search2PageResultsViewModel J1() {
        return (Search2PageResultsViewModel) this.f48892l0.getValue();
    }

    public final void K1(String str) {
        if (!F9.o.t()) {
            G1(new RuntimeException("library_not_initialized"), Da.a.EnumC0030a.LIBRARY);
            return;
        }
        Search2PageResultsViewModel search2PageResultsViewModelJ1 = J1();
        if (search2PageResultsViewModelJ1 != null) {
            search2PageResultsViewModelJ1.performSearch(str, Da.a.EnumC0030a.LIBRARY);
        }
    }

    public final void L1() {
        SearchViewModel<Object> searchViewModel = this.f2844c0;
        String value = (searchViewModel == null || searchViewModel.getCurrentQueryTerm() == null) ? "" : this.f2844c0.getCurrentQueryTerm().getValue();
        Objects.toString(value);
        if (value == null || value.length() == 0) {
            return;
        }
        K1(value.toString());
    }

    @Override // Ha.c
    public final void U0(MediaEntity item) {
        J9.a playlistSession;
        kotlin.jvm.internal.l.g(item, "item");
        item.toString();
        Search2PageResultsViewModel search2PageResultsViewModelJ1 = J1();
        if (search2PageResultsViewModelJ1 == null || (playlistSession = search2PageResultsViewModelJ1.getPlaylistSession()) == null) {
            return;
        }
        playlistSession.n(item, null);
    }

    @Override // Ha.b
    public final void Y(MediaEntity mediaEntity) {
        Search2PageResultsViewModel search2PageResultsViewModelJ1 = J1();
        if (search2PageResultsViewModelJ1 != null) {
            search2PageResultsViewModelJ1.getPid(mediaEntity);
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
        return this.f48890j0;
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPage() {
        return "Library_SearchHints";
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
        return "Library";
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void initUI() {
        String string;
        super.initUI();
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        F9.o.t();
        Qb.a.f15781a.getClass();
        Qb.a.h();
        Objects.toString(mediaLibraryD0);
        if (!Qb.a.h()) {
            Y.x(false);
            Loader loader = this.f43792y;
            if (loader != null) {
                loader.b();
            }
            z1();
            return;
        }
        if (mediaLibraryD0 == null) {
            this.f43790M.showErrorView((SVMediaError.a) null);
            return;
        }
        com.apple.android.medialibrary.library.a aVar = (com.apple.android.medialibrary.library.a) mediaLibraryD0;
        SVMediaError sVMediaError = aVar.f37782k;
        if (sVMediaError != null) {
            sVMediaError.code().name();
            SVMediaError.a aVarCode = aVar.f37782k.code();
            SVMediaError.a aVar2 = SVMediaError.a.DeviceOutOfMemory;
            if (aVarCode == aVar2) {
                this.f43790M.showErrorView(aVar2);
                return;
            }
            F9.o.t();
            if (!F9.o.t()) {
                this.f43790M.showErrorView(false);
                return;
            } else {
                z1();
                Y.x(true);
                return;
            }
        }
        if (F9.o.t()) {
            z1();
            Y.x(true);
            return;
        }
        Loader loader2 = this.f43792y;
        if (loader2 != null) {
            loader2.e(true);
        }
        Loader loader3 = this.f43792y;
        if (loader3 != null) {
            loader3.setIsIndeterminate(true);
        }
        if (this.f43790M.getLatestUpdateEvent() != null) {
            this.f43790M.updateMainLoaderWithEvent(this.f43790M.getLatestUpdateEvent());
            return;
        }
        int i10 = LibraryBaseFragment.a.f43793a[aVar.f37779h.ordinal()];
        if (i10 == 1) {
            string = getString(R.string.library_loading_validation_message);
        } else if (i10 == 2 || i10 == 3) {
            string = getString(R.string.library_loading_songs);
        } else {
            if (i10 == 4) {
                CustomTextView customTextView = (CustomTextView) this.f43789L.findViewById(R.id.error_page_title);
                this.f43789L.findViewById(R.id.error_page_description).setVisibility(8);
                CustomTextButton customTextButton = (CustomTextButton) this.f43789L.findViewById(R.id.error_page_btn);
                customTextView.setText(this.f43790M.getLoadingErrorTitle());
                customTextButton.setText(getString(R.string.library_not_initialized_button));
                customTextButton.setVisibility(0);
                customTextButton.setOnClickListener(new LibraryBaseFragment.b());
            }
            string = getString(R.string.library_loading_validation_message);
        }
        this.f43790M.updateMainLoader(true, string, 0);
    }

    @Override // Ha.c
    public final Boolean isItemInSession(MediaEntity mediaEntity) {
        J9.a playlistSession;
        mediaEntity.getTitle();
        mediaEntity.getId();
        Search2PageResultsViewModel search2PageResultsViewModelJ1 = J1();
        if (search2PageResultsViewModelJ1 == null || (playlistSession = search2PageResultsViewModelJ1.getPlaylistSession()) == null) {
            return null;
        }
        return Boolean.valueOf(playlistSession.f(mediaEntity));
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    /* JADX INFO: renamed from: isMetricEnabled, reason: from getter */
    public final boolean getF48986g0() {
        return this.f48888h0;
    }

    @Override // Ha.b
    public final void o(MediaEntity mediaEntity) {
        RecentlySearchedViewModel recentlySearchedViewModel;
        if (mediaEntity == null || getActivity() == null || isFragmentFinishing() || (recentlySearchedViewModel = (RecentlySearchedViewModel) this.f48891k0.getValue()) == null) {
            return;
        }
        recentlySearchedViewModel.addToRecentlySearched(mediaEntity);
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onAttach(Context context) {
        kotlin.jvm.internal.l.g(context, "context");
        super.onAttach(context);
        Xh.c cVar = com.apple.android.medialibrary.library.a.f37767F;
        W6.a aVar = new W6.a(this);
        cVar.getClass();
        this.f48886f0 = new Kh.o(cVar, aVar).j(C4065d.f49004a, C4066e.f49005a);
    }

    @Override // Da.a, com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
        Hh.i iVar;
        c cVar = this.f48894n0;
        if (cVar != null) {
            this.f2835T.l0(cVar);
            this.f48894n0 = null;
        }
        b bVar = this.f48893m0;
        if (bVar != null) {
            this.f2835T.k0(bVar);
            this.f48893m0 = null;
        }
        Hh.i iVar2 = this.f48886f0;
        if (iVar2 != null && !iVar2.e() && (iVar = this.f48886f0) != null) {
            Eh.b.a(iVar);
        }
        this.f48889i0 = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDetach() {
        Hh.i iVar;
        C4064c c4064c;
        super.onDetach();
        C4064c c4064c2 = this.f48887g0;
        if (c4064c2 != null && !c4064c2.e() && (c4064c = this.f48887g0) != null) {
            c4064c.dispose();
        }
        Hh.i iVar2 = this.f48886f0;
        if (iVar2 == null || iVar2.e() || (iVar = this.f48886f0) == null) {
            return;
        }
        Eh.b.a(iVar);
    }

    @Override // Da.a, com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
        super.onStart();
        initUI();
        if (this.f48890j0 == null) {
            this.f48890j0 = new com.apple.android.music.metrics.d();
        }
        com.apple.android.music.metrics.d dVar = this.f48890j0;
        if (dVar != null) {
            dVar.a(this.f2835T);
        }
        SearchLibraryTopHintsEpoxyController searchLibraryTopHintsEpoxyController = this.f48889i0;
        if (searchLibraryTopHintsEpoxyController != null) {
            searchLibraryTopHintsEpoxyController.setImpressionLogger(this.f48890j0);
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
        com.apple.android.music.metrics.d dVar = this.f48890j0;
        if (dVar != null) {
            dVar.m(this.f2835T);
        }
    }

    @Override // com.apple.android.music.search.fragments.viewpager.v, Da.a, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        androidx.lifecycle.C viewLifecycleOwner;
        Search2PageResultsViewModel search2PageResultsViewModelJ1;
        MutableLiveData<MediaEntity> pidLiveData;
        MutableLiveData<T0<Search2PageResultsViewModel.d>> searchResultsPageLiveData;
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments != null && DialogHostFragmentKt.c(arguments)) {
            ViewDataBinding viewDataBinding = this.f43791x;
            AbstractC6058p5 abstractC6058p5 = viewDataBinding instanceof AbstractC6058p5 ? (AbstractC6058p5) viewDataBinding : null;
            if (abstractC6058p5 != null) {
                abstractC6058p5.o0(Float.valueOf(getResources().getDimension(R.dimen.playlist_item_margin_horizontal) - getResources().getDimension(R.dimen.favorite_icon_width_16)));
            }
        }
        D1();
        Search2PageResultsViewModel search2PageResultsViewModelJ2 = J1();
        if (search2PageResultsViewModelJ2 != null && (searchResultsPageLiveData = search2PageResultsViewModelJ2.getSearchResultsPageLiveData()) != null) {
            searchResultsPageLiveData.observe(getViewLifecycleOwner(), new Search2LibraryFragment$sam$androidx_lifecycle_Observer$0(new C9.k(this, 11)));
        }
        ComponentCallbacksC2867o parentFragment = getParentFragment();
        if (parentFragment != null && (viewLifecycleOwner = parentFragment.getViewLifecycleOwner()) != null && (search2PageResultsViewModelJ1 = J1()) != null && (pidLiveData = search2PageResultsViewModelJ1.getPidLiveData()) != null) {
            pidLiveData.observe(viewLifecycleOwner, new Search2LibraryFragment$sam$androidx_lifecycle_Observer$0(new K1(this, 7)));
        }
        getContext();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(1);
        Ga.b bVar = new Ga.b(true, this);
        Search2PageResultsViewModel search2PageResultsViewModelJ3 = J1();
        J9.a playlistSession = search2PageResultsViewModelJ3 != null ? search2PageResultsViewModelJ3.getPlaylistSession() : null;
        if (playlistSession != null) {
            bVar.f41695b = playlistSession;
        }
        androidx.lifecycle.C viewLifecycleOwner2 = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        SearchLibraryTopHintsEpoxyController searchLibraryTopHintsEpoxyController = new SearchLibraryTopHintsEpoxyController(this, this, bVar, viewLifecycleOwner2);
        this.f48889i0 = searchLibraryTopHintsEpoxyController;
        searchLibraryTopHintsEpoxyController.setAddMusicMode(isAddMusicToPlaylistMode());
        C2916n.b(C3890e.f46365g, null, 3).observe(getViewLifecycleOwner(), new Search2LibraryFragment$sam$androidx_lifecycle_Observer$0(new F5(this, 9)));
        RecyclerView recyclerView = this.f2835T;
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setHasFixedSize(true);
        SearchLibraryTopHintsEpoxyController searchLibraryTopHintsEpoxyController2 = this.f48889i0;
        recyclerView.setAdapter(searchLibraryTopHintsEpoxyController2 != null ? searchLibraryTopHintsEpoxyController2.getAdapter() : null);
        if (!isAddMusicToPlaylistMode()) {
            androidx.lifecycle.C viewLifecycleOwner3 = getViewLifecycleOwner();
            kotlin.jvm.internal.l.f(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.c(recyclerView, viewLifecycleOwner3, getFloatingElementsViewModel().getContainerBottomGradientOverlayColor(), false, 24);
        }
        c cVar = this.f48894n0;
        if (cVar != null) {
            this.f2835T.j(cVar);
        }
        b bVar2 = this.f48893m0;
        if (bVar2 != null) {
            this.f2835T.i(bVar2);
        }
        if (isAddMusicToPlaylistMode()) {
            return;
        }
        Drawable drawable = Ia.d.f7557a;
        Ia.d.a.b(this.f2835T, this.f48889i0);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadFromFavoriteUpdateEvent(v0 newFavoriteStateItem) {
        kotlin.jvm.internal.l.g(newFavoriteStateItem, "newFavoriteStateItem");
        Search2PageResultsViewModel search2PageResultsViewModelJ1 = J1();
        if (search2PageResultsViewModelJ1 != null) {
            search2PageResultsViewModelJ1.setForceRequery(true);
        }
        L1();
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void uncheckCheckboxItemAtPosition(String str, int i10) {
        SearchLibraryTopHintsEpoxyController searchLibraryTopHintsEpoxyController = this.f48889i0;
        if (searchLibraryTopHintsEpoxyController != null) {
            searchLibraryTopHintsEpoxyController.putBackSwipedItem(i10);
        }
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment
    public final Class<? extends LibraryBaseViewModel> w1() {
        return Search2LibraryTabViewModelImp.class;
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment
    public final int x1() {
        return R.layout.fragment_search_library;
    }

    @Override // Ha.b
    public final void j0() {
    }

    @Override // Ha.b
    public final void l0(Search2Hint search2Hint) {
    }
}
