package com.apple.android.music.search2;

import F7.C1123b;
import I.C1265t0;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.appcompat.widget.SearchView;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.a0;
import androidx.lifecycle.C;
import androidx.lifecycle.C2916n;
import androidx.lifecycle.H;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.collection.mediaapi.fragment.C3282g;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.r;
import com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView;
import com.apple.android.music.common.v0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Search2Hint;
import com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes;
import com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibraryFailedMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent;
import com.apple.android.music.player.C3890e;
import com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment;
import com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.l;
import p020ai.m;
import p042bi.n;
import p338q8.Ob;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/search2/RecentlySearchedFragment;", "LDa/a;", "LHa/b;", "LHa/c;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecentlySearchedFragment extends Da.a implements Ha.b, Ha.c {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final /* synthetic */ int f49053m0 = 0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public Ob f49054f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public RecentlySearchedEpoxyController f49055g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public Ga.d f49056h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public ExclusiveViewPoolEpoxyRecyclerView f49057i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public a f49058j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final Set<Integer> f49059k0 = n.q0(new Integer[]{4, 6, 3, 1, 36, 2, 5});

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final d0 f49060l0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements RecyclerView.r {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.r
        public final void a(RecyclerView recyclerView, MotionEvent e10) {
            l.g(e10, "e");
            int i10 = RecentlySearchedFragment.f49053m0;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.r
        public final boolean c(RecyclerView rv, MotionEvent e10) {
            l.g(rv, "rv");
            l.g(e10, "e");
            int i10 = RecentlySearchedFragment.f49053m0;
            SearchActivityBaseFragment searchActivityBaseFragment = (SearchActivityBaseFragment) RecentlySearchedFragment.this.getParentFragment();
            if (searchActivityBaseFragment == null) {
                return false;
            }
            searchActivityBaseFragment.dismissKeyboard();
            return false;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.r
        public final void e(boolean z10) {
            int i10 = RecentlySearchedFragment.f49053m0;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public b() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return RecentlySearchedFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b f49063a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(b bVar) {
            super(0);
            this.f49063a = bVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f49063a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f49064a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(p020ai.k kVar) {
            super(0);
            this.f49064a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f49064a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f49065a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(p020ai.k kVar) {
            super(0);
            this.f49065a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f49065a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    public RecentlySearchedFragment() {
        C1123b c1123b = new C1123b(this, 3);
        p020ai.k kVarA = p020ai.l.a(m.NONE, new c(new b()));
        this.f49060l0 = a0.a(this, G.f62970a.b(RecentlySearchedViewModel.class), new d(kVarA), new e(kVarA), c1123b);
    }

    @Override // Da.a
    public final p398t8.c B1() {
        RecentlySearchedEpoxyController recentlySearchedEpoxyController = this.f49055g0;
        if (recentlySearchedEpoxyController != null) {
            return recentlySearchedEpoxyController.getContainerDownloadProgressListener();
        }
        return null;
    }

    @Override // Ha.c
    public final void C0(MediaEntity item, int i10) {
        J9.a playlistSession;
        l.g(item, "item");
        item.getTitle();
        item.getId();
        item.toString();
        RecentlySearchedViewModel recentlySearchedViewModelI1 = I1();
        if (recentlySearchedViewModelI1 == null || (playlistSession = recentlySearchedViewModelI1.getPlaylistSession()) == null) {
            return;
        }
        J9.a.e(playlistSession, item, null, i10, 8);
    }

    public final RecentlySearchedViewModel I1() {
        return (RecentlySearchedViewModel) this.f49060l0.getValue();
    }

    @Override // Ha.c
    public final void U0(MediaEntity item) {
        J9.a playlistSession;
        l.g(item, "item");
        item.toString();
        RecentlySearchedViewModel recentlySearchedViewModelI1 = I1();
        if (recentlySearchedViewModelI1 == null || (playlistSession = recentlySearchedViewModelI1.getPlaylistSession()) == null) {
            return;
        }
        playlistSession.n(item, null);
    }

    @Override // Ha.b
    public final void Y(MediaEntity mediaEntity) {
        RecentlySearchedViewModel recentlySearchedViewModelI1;
        Long persistentId = mediaEntity.getPersistentId();
        if ((persistentId == null || persistentId.longValue() <= 0) && (recentlySearchedViewModelI1 = I1()) != null) {
            recentlySearchedViewModelI1.getPid(mediaEntity);
        }
    }

    @Override // Ha.c
    public final boolean Y0(MediaEntity mediaEntity) {
        Integer endPointType;
        try {
            RecentlySearchedViewModel recentlySearchedViewModelI1 = I1();
            J9.a playlistSession = recentlySearchedViewModelI1 != null ? recentlySearchedViewModelI1.getPlaylistSession() : null;
            if (playlistSession == null || !playlistSession.C() || !(mediaEntity.getLibraryAttributes() instanceof ItemLibraryAttributes)) {
                return mediaEntity.isAvailable();
            }
            if (!mediaEntity.isAvailable()) {
                return false;
            }
            ItemLibraryAttributes itemLibraryAttributes = (ItemLibraryAttributes) mediaEntity.getLibraryAttributes();
            return itemLibraryAttributes == null || (endPointType = itemLibraryAttributes.getEndPointType()) == null || endPointType.intValue() != 2;
        } catch (Exception unused) {
            return mediaEntity.isAvailable();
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
                r.u0(requireActivity());
                return;
            }
        }
        notifyActivityOfEvent(15, new CommerceUIPageEventPayload("subscribe", null, null));
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPage() {
        return "Search_recent";
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageContext() {
        return "Search";
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageId() {
        return "recent";
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageType() {
        return "Search";
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageUrl() {
        return null;
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void initUI() {
        a aVar = new a();
        this.f49058j0 = aVar;
        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = this.f49057i0;
        if (exclusiveViewPoolEpoxyRecyclerView != null) {
            exclusiveViewPoolEpoxyRecyclerView.i(aVar);
        }
    }

    @Override // Ha.c
    public final Boolean isItemInSession(MediaEntity mediaEntity) {
        J9.a playlistSession;
        mediaEntity.getTitle();
        mediaEntity.getId();
        RecentlySearchedViewModel recentlySearchedViewModelI1 = I1();
        if (recentlySearchedViewModelI1 == null || (playlistSession = recentlySearchedViewModelI1.getPlaylistSession()) == null) {
            return null;
        }
        return Boolean.valueOf(playlistSession.f(mediaEntity));
    }

    @Override // Da.a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    /* JADX INFO: renamed from: isPageReadyForMetric */
    public final boolean getIsPageReadyForMetric() {
        return true;
    }

    @Override // Ha.b
    public final void j0() {
        if (getActivity() == null || isFragmentFinishing()) {
            return;
        }
        RecentlySearchedViewModel recentlySearchedViewModelI1 = I1();
        if (recentlySearchedViewModelI1 != null) {
            recentlySearchedViewModelI1.clearAllRecentlySearched();
        }
        RecentlySearchedEpoxyController recentlySearchedEpoxyController = this.f49055g0;
        if (recentlySearchedEpoxyController != null) {
            recentlySearchedEpoxyController.requestModelBuild();
        }
    }

    @Override // Ha.b
    public final void o(MediaEntity mediaEntity) {
        RecentlySearchedViewModel recentlySearchedViewModelI1;
        if (mediaEntity == null || getActivity() == null || isFragmentFinishing() || (recentlySearchedViewModelI1 = I1()) == null) {
            return;
        }
        recentlySearchedViewModelI1.addToRecentlySearched(mediaEntity);
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onAddToLibrarySuccessMLEvent(AddToLibrarySuccessMLEvent e10) {
        l.g(e10, "e");
        RecentlySearchedEpoxyController recentlySearchedEpoxyController = this.f49055g0;
        if (recentlySearchedEpoxyController != null) {
            recentlySearchedEpoxyController.onAddToLibrarySuccessMLEvent(e10);
        }
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment, Yb.f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        View view;
        l.g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        Ob ob2 = (Ob) androidx.databinding.g.d(inflater, R.layout.recently_searched_fragment, viewGroup, false, androidx.databinding.g.f30585b);
        this.f49054f0 = ob2;
        SearchView searchView = (ob2 == null || (view = ob2.f30564d) == null) ? null : (SearchView) view.findViewById(R.id.searchview);
        Ob ob3 = this.f49054f0;
        this.f49057i0 = ob3 != null ? ob3.f70756X : null;
        EditText editText = searchView != null ? (EditText) searchView.findViewById(R.id.search_src_text) : null;
        if (editText != null) {
            editText.setTextDirection(2);
        }
        if (editText != null) {
            editText.setTextAlignment(2);
        }
        setPlayActivityFeatureName("search");
        initUI();
        Ob ob4 = this.f49054f0;
        if (ob4 != null) {
            return ob4.f30564d;
        }
        return null;
    }

    @Override // Da.a, com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
        a aVar = this.f49058j0;
        if (aVar != null) {
            ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = this.f49057i0;
            if (exclusiveViewPoolEpoxyRecyclerView != null) {
                exclusiveViewPoolEpoxyRecyclerView.k0(aVar);
            }
            this.f49058j0 = null;
        }
        this.f49055g0 = null;
        this.f49056h0 = null;
        this.f49057i0 = null;
        this.f49054f0 = null;
        super.onDestroyView();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibraryFailedMLEvent(RemoveFromLibraryFailedMLEvent e10) {
        l.g(e10, "e");
        RecentlySearchedEpoxyController recentlySearchedEpoxyController = this.f49055g0;
        if (recentlySearchedEpoxyController != null) {
            recentlySearchedEpoxyController.onRemoveFromLibraryFailedMLEvent(e10);
        }
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibrarySuccessMLEvent(RemoveFromLibrarySuccessMLEvent e10) {
        l.g(e10, "e");
        RecentlySearchedEpoxyController recentlySearchedEpoxyController = this.f49055g0;
        if (recentlySearchedEpoxyController != null) {
            recentlySearchedEpoxyController.onRemoveFromLibrarySuccessMLEvent(e10);
        }
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveOfflineAvailableSuccessMLEvent(RemoveOfflineAvailableSuccessMLEvent e10) {
        l.g(e10, "e");
        RecentlySearchedEpoxyController recentlySearchedEpoxyController = this.f49055g0;
        if (recentlySearchedEpoxyController != null) {
            recentlySearchedEpoxyController.onRemoveOfflineAvailableSuccessMLEvent(e10);
        }
    }

    @Override // Da.a, com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
        super.onStart();
        N8.d dVar = this.f2846e0;
        if (dVar != null) {
            dVar.a(this.f49057i0);
        }
        RecentlySearchedEpoxyController recentlySearchedEpoxyController = this.f49055g0;
        if (recentlySearchedEpoxyController != null) {
            recentlySearchedEpoxyController.setImpressionLogger(this.f2846e0);
        }
    }

    @Override // Da.a, com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStop() {
        super.onStop();
        N8.d dVar = this.f2846e0;
        if (dVar != null) {
            dVar.m(this.f49057i0);
        }
    }

    @Override // Da.a, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        MutableLiveData<MediaEntity> pidLiveData;
        H<T0<RecentlySearchedViewModel.a>> recentlySearchedPageResponse;
        int i10 = 3;
        l.g(view, "view");
        super.onViewCreated(view, bundle);
        Ga.d dVar = new Ga.d(this);
        this.f49056h0 = dVar;
        RecentlySearchedViewModel recentlySearchedViewModelI1 = I1();
        J9.a playlistSession = recentlySearchedViewModelI1 != null ? recentlySearchedViewModelI1.getPlaylistSession() : null;
        if (playlistSession != null) {
            dVar.f41695b = playlistSession;
        }
        Ga.d dVar2 = this.f49056h0;
        C viewLifecycleOwner = getViewLifecycleOwner();
        l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        Bundle arguments = getArguments();
        RecentlySearchedEpoxyController recentlySearchedEpoxyController = new RecentlySearchedEpoxyController(dVar2, this, this, viewLifecycleOwner, arguments != null && DialogHostFragmentKt.c(arguments));
        this.f49055g0 = recentlySearchedEpoxyController;
        recentlySearchedEpoxyController.setAddMusicMode(isAddMusicToPlaylistMode());
        C2916n.b(C3890e.f46365g, null, 3).observe(getViewLifecycleOwner(), new RecentlySearchedFragment$sam$androidx_lifecycle_Observer$0(new C3282g(this, i10)));
        RecentlySearchedViewModel recentlySearchedViewModelI2 = I1();
        if (recentlySearchedViewModelI2 != null && (recentlySearchedPageResponse = recentlySearchedViewModelI2.getRecentlySearchedPageResponse()) != null) {
            recentlySearchedPageResponse.observe(getViewLifecycleOwner(), new RecentlySearchedFragment$sam$androidx_lifecycle_Observer$0(new C1265t0(this, 6)));
        }
        RecentlySearchedViewModel recentlySearchedViewModelI3 = I1();
        if (recentlySearchedViewModelI3 != null && (pidLiveData = recentlySearchedViewModelI3.getPidLiveData()) != null) {
            pidLiveData.observe(getViewLifecycleOwner(), new RecentlySearchedFragment$sam$androidx_lifecycle_Observer$0(new D0.g(this, 5)));
        }
        RecentlySearchedViewModel recentlySearchedViewModelI4 = I1();
        if (recentlySearchedViewModelI4 != null) {
            C viewLifecycleOwner2 = getViewLifecycleOwner();
            l.f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
            recentlySearchedViewModelI4.observeWithLifeCycleOwner(viewLifecycleOwner2);
        }
        getContext();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(1);
        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = this.f49057i0;
        if (exclusiveViewPoolEpoxyRecyclerView != null) {
            exclusiveViewPoolEpoxyRecyclerView.setLayoutManager(linearLayoutManager);
            exclusiveViewPoolEpoxyRecyclerView.setHasFixedSize(true);
            RecentlySearchedEpoxyController recentlySearchedEpoxyController2 = this.f49055g0;
            if (recentlySearchedEpoxyController2 != null) {
                exclusiveViewPoolEpoxyRecyclerView.setController(recentlySearchedEpoxyController2);
            }
            if (!isAddMusicToPlaylistMode()) {
                C viewLifecycleOwner3 = getViewLifecycleOwner();
                l.f(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
                com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.c(exclusiveViewPoolEpoxyRecyclerView, viewLifecycleOwner3, getFloatingElementsViewModel().getContainerBottomGradientOverlayColor(), false, 24);
            }
        }
        if (!isAddMusicToPlaylistMode()) {
            Drawable drawable = Ia.d.f7557a;
            Ia.d.a.b(this.f49057i0, this.f49055g0);
        }
        RecentlySearchedViewModel recentlySearchedViewModelI5 = I1();
        if (recentlySearchedViewModelI5 != null) {
            recentlySearchedViewModelI5.getRecentlySearchedItems();
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadFromFavoriteUpdateEvent(v0 newFavoriteStateItem) {
        l.g(newFavoriteStateItem, "newFavoriteStateItem");
        RecentlySearchedViewModel recentlySearchedViewModelI1 = I1();
        if (recentlySearchedViewModelI1 != null) {
            recentlySearchedViewModelI1.getRecentlySearchedItems();
        }
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void uncheckCheckboxItemAtPosition(String str, int i10) {
        RecentlySearchedEpoxyController recentlySearchedEpoxyController = this.f49055g0;
        if (recentlySearchedEpoxyController != null) {
            recentlySearchedEpoxyController.putBackSwipedItem(i10);
        }
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void reload() {
    }

    @Override // Ha.b
    public final void l0(Search2Hint search2Hint) {
    }
}
