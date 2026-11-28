package com.apple.android.music.search.fragments.viewpager;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.C8878g;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.C9179m;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9141K;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.C11931r;
import com.apple.android.music.common.C11954v0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.C11934a;
import com.apple.android.music.common.views.CustomSearchView;
import com.apple.android.music.events.ConnectedToCellularEvent;
import com.apple.android.music.events.ConnectedToWifiEvent;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Search2Hint;
import com.apple.android.music.mediaapi.models.internals.ResultsHintsResponse;
import com.apple.android.music.metrics.C13333d;
import com.apple.android.music.metrics.C13335f;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.search.Search2HintsViewModel;
import com.apple.android.music.search2.RecentlySearchedViewModel;
import com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p076Da.AbstractC0841a;
import p116F7.C1319b;
import p116F7.C1320c;
import p140Ga.C1627b;
import p149Gj.C1708A;
import p160Ha.InterfaceC1911b;
import p160Ha.InterfaceC1912c;
import p181Ia.C2347d;
import p201J9.InterfaceC2854a;
import p282N8.C3932d;
import p347Qb.C4777a;
import p352Qg.RunnableC4793d;
import p445V7.C7050c;
import p803oi.InterfaceC21222a;
import p829q8.AbstractC22531m5;
import p865s3.AbstractC23015a;

/* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\t\u0010\f¨\u0006\r"}, m26487d2 = {"Lcom/apple/android/music/search/fragments/viewpager/b;", "Lcom/apple/android/music/search/fragments/viewpager/v;", "LHa/b;", "LHa/c;", "<init>", "()V", "Lcom/apple/android/music/events/ConnectedToCellularEvent;", "e", "", "onEventMainThread", "(Lcom/apple/android/music/events/ConnectedToCellularEvent;)V", "Lcom/apple/android/music/events/ConnectedToWifiEvent;", "(Lcom/apple/android/music/events/ConnectedToWifiEvent;)V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class C14719b extends AbstractC14739v implements InterfaceC1911b, InterfaceC1912c {

    /* JADX INFO: renamed from: n0 */
    public static final /* synthetic */ int f50351n0 = 0;

    /* JADX INFO: renamed from: f0 */
    public AbstractC22531m5 f50352f0;

    /* JADX INFO: renamed from: g0 */
    public boolean f50353g0;

    /* JADX INFO: renamed from: h0 */
    public SearchHintsEpoxyController f50354h0;

    /* JADX INFO: renamed from: i0 */
    public C13333d f50355i0;

    /* JADX INFO: renamed from: j0 */
    public final C9163d0 f50356j0;

    /* JADX INFO: renamed from: k0 */
    public final C9163d0 f50357k0;

    /* JADX INFO: renamed from: l0 */
    public b f50358l0;

    /* JADX INFO: renamed from: m0 */
    public a f50359m0;

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements RecyclerView.InterfaceC9417r {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC9417r
        /* JADX INFO: renamed from: a */
        public final void mo13605a(RecyclerView recyclerView, MotionEvent e10) {
            C19981l.m26525g(e10, "e");
            int i10 = C14719b.f50351n0;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC9417r
        /* JADX INFO: renamed from: c */
        public final boolean mo13606c(RecyclerView rv, MotionEvent e10) {
            C19981l.m26525g(rv, "rv");
            C19981l.m26525g(e10, "e");
            int i10 = C14719b.f50351n0;
            C14719b.this.dismissKeyboard();
            return false;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC9417r
        /* JADX INFO: renamed from: e */
        public final void mo13607e(boolean z10) {
            int i10 = C14719b.f50351n0;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends RecyclerView.AbstractC9418s {
        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9418s
        /* JADX INFO: renamed from: c */
        public final void mo13323c(RecyclerView recyclerView, int i10, int i11) {
            C19981l.m26525g(recyclerView, "recyclerView");
            int i12 = C14719b.f50351n0;
            if (i11 > 0 || i11 < 0) {
                C14719b.this.dismissKeyboard();
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public c() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return C14719b.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.b$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ c f50363a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(c cVar) {
            super(0);
            this.f50363a = cVar;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f50363a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.b$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f50364a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50364a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f50364a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.b$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f50365a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50365a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f50365a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.b$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public g() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return C14719b.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.b$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ g f50367a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(g gVar) {
            super(0);
            this.f50367a = gVar;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f50367a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.b$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f50368a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50368a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f50368a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.b$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f50369a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50369a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f50369a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    public C14719b() {
        C1319b c1319b = new C1319b(this, 2);
        c cVar = new c();
        EnumC8536m enumC8536m = EnumC8536m.NONE;
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(enumC8536m, new d(cVar));
        C19966H c19966h = C19965G.f64588a;
        this.f50356j0 = C9009a0.m12306a(this, c19966h.mo26494b(RecentlySearchedViewModel.class), new e(interfaceC8534kM11030a), new f(interfaceC8534kM11030a), c1319b);
        C1320c c1320c = new C1320c(this, 6);
        InterfaceC8534k interfaceC8534kM11030a2 = C8535l.m11030a(enumC8536m, new h(new g()));
        this.f50357k0 = C9009a0.m12306a(this, c19966h.mo26494b(Search2HintsViewModel.class), new i(interfaceC8534kM11030a2), new j(interfaceC8534kM11030a2), c1320c);
        this.f50358l0 = new b();
        this.f50359m0 = new a();
    }

    @Override // p160Ha.InterfaceC1912c
    /* JADX INFO: renamed from: C0 */
    public final void mo3212C0(MediaEntity item, int i10) {
        InterfaceC2854a playlistSession;
        C19981l.m26525g(item, "item");
        item.getTitle();
        item.getId();
        Search2HintsViewModel search2HintsViewModelM18939J1 = m18939J1();
        if (search2HintsViewModelM18939J1 == null || (playlistSession = search2HintsViewModelM18939J1.getPlaylistSession()) == null) {
            return;
        }
        InterfaceC2854a.m4701e(playlistSession, item, null, i10, 8);
    }

    @Override // p076Da.AbstractC0841a
    /* JADX INFO: renamed from: H1 */
    public final void mo1498H1(AbstractC0841a.a searchType) {
        C19981l.m26525g(searchType, "searchType");
        m1494D1();
    }

    @Override // com.apple.android.music.search.fragments.viewpager.AbstractC14739v
    /* JADX INFO: renamed from: I1 */
    public final void mo18896I1(String str, AbstractC0841a.a aVar) {
        reload();
    }

    /* JADX INFO: renamed from: J1 */
    public final Search2HintsViewModel m18939J1() {
        return (Search2HintsViewModel) this.f50357k0.getValue();
    }

    /* JADX INFO: renamed from: K1 */
    public final void m18940K1(String searchTerm) {
        C19981l.m26525g(searchTerm, "searchTerm");
        mo1498H1(AbstractC0841a.a.HINTS);
        Search2HintsViewModel search2HintsViewModelM18939J1 = m18939J1();
        if (search2HintsViewModelM18939J1 != null) {
            search2HintsViewModelM18939J1.performHintSearch(searchTerm);
        }
    }

    @Override // p160Ha.InterfaceC1912c
    /* JADX INFO: renamed from: U0 */
    public final void mo3213U0(MediaEntity item) {
        InterfaceC2854a playlistSession;
        C19981l.m26525g(item, "item");
        item.toString();
        Search2HintsViewModel search2HintsViewModelM18939J1 = m18939J1();
        if (search2HintsViewModelM18939J1 == null || (playlistSession = search2HintsViewModelM18939J1.getPlaylistSession()) == null) {
            return;
        }
        playlistSession.mo3689n(item, null);
    }

    @Override // p160Ha.InterfaceC1911b
    /* JADX INFO: renamed from: Y */
    public final void mo3207Y(MediaEntity mediaEntity) {
        Search2HintsViewModel search2HintsViewModelM18939J1;
        Long persistentId = mediaEntity.getPersistentId();
        if ((persistentId == null || persistentId.longValue() <= 0) && (search2HintsViewModelM18939J1 = m18939J1()) != null) {
            search2HintsViewModelM18939J1.getPid(mediaEntity);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean adapterAllowsExternalRefresh() {
        return false;
    }

    @Override // p160Ha.InterfaceC1911b
    /* JADX INFO: renamed from: c0 */
    public final void mo3208c0() {
        if (C0001b.m7g()) {
            C4777a.f15977a.getClass();
            if (C4777a.m7056j()) {
                C11931r.m16059u0(requireActivity());
                return;
            }
        }
        notifyActivityOfEvent(15, new CommerceUIPageEventPayload("subscribe", null, null));
    }

    @Override // p076Da.AbstractC0841a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    /* JADX INFO: renamed from: getMetricImpressionLogger */
    public final C3932d getF27290a() {
        return this.f50355i0;
    }

    @Override // p076Da.AbstractC0841a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPage() {
        return "Search_SearchHints";
    }

    @Override // p076Da.AbstractC0841a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageContext() {
        return "Search";
    }

    @Override // p076Da.AbstractC0841a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageId() {
        return "SearchHints";
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageSearchTerm() {
        CharSequence query;
        ComponentCallbacksC9028o parentFragment = getParentFragment();
        String string = null;
        ComponentCallbacksC9028o parentFragment2 = parentFragment != null ? parentFragment.getParentFragment() : null;
        if (!(parentFragment2 instanceof SearchActivityBaseFragment)) {
            return null;
        }
        SearchActivityBaseFragment searchActivityBaseFragment = (SearchActivityBaseFragment) parentFragment2;
        CustomSearchView customSearchView = searchActivityBaseFragment.f50316b;
        if (customSearchView != null && (query = customSearchView.getQuery()) != null) {
            string = query.toString();
        }
        return (string == null || C1708A.m2860Q(string)) ? searchActivityBaseFragment.f50324k : string;
    }

    @Override // p076Da.AbstractC0841a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageType() {
        return "Search";
    }

    @Override // p076Da.AbstractC0841a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageUrl() {
        Search2HintsViewModel search2HintsViewModelM18939J1;
        Search2HintsViewModel search2HintsViewModelM18939J2 = m18939J1();
        String storeFrontID = search2HintsViewModelM18939J2 != null ? search2HintsViewModelM18939J2.getStoreFrontID() : null;
        if (storeFrontID == null || C1708A.m2860Q(storeFrontID) || (search2HintsViewModelM18939J1 = m18939J1()) == null) {
            return null;
        }
        return search2HintsViewModelM18939J1.getPageUrl();
    }

    @Override // p160Ha.InterfaceC1912c
    public final Boolean isItemInSession(MediaEntity mediaEntity) {
        InterfaceC2854a playlistSession;
        mediaEntity.toString();
        Search2HintsViewModel search2HintsViewModelM18939J1 = m18939J1();
        if (search2HintsViewModelM18939J1 != null && (playlistSession = search2HintsViewModelM18939J1.getPlaylistSession()) != null) {
            playlistSession.mo3681f(mediaEntity);
        }
        return Boolean.FALSE;
    }

    @Override // p076Da.AbstractC0841a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    /* JADX INFO: renamed from: isMetricEnabled, reason: from getter */
    public final boolean getF50353g0() {
        return this.f50353g0;
    }

    @Override // p160Ha.InterfaceC1911b
    /* JADX INFO: renamed from: l0 */
    public final void mo3210l0(Search2Hint search2Hint) {
        this.f2846c0.setNewSearchTerm(search2Hint != null ? search2Hint.getSearchTerm() : null);
    }

    @Override // p160Ha.InterfaceC1911b
    /* JADX INFO: renamed from: o */
    public final void mo3211o(MediaEntity mediaEntity) {
        RecentlySearchedViewModel recentlySearchedViewModel;
        if (mediaEntity == null || getActivity() == null || isFragmentFinishing() || (recentlySearchedViewModel = (RecentlySearchedViewModel) this.f50356j0.getValue()) == null) {
            return;
        }
        recentlySearchedViewModel.addToRecentlySearched(mediaEntity);
    }

    @Override // p076Da.AbstractC0841a, com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f2847d0.setPageRequestTime(System.currentTimeMillis());
        Search2HintsViewModel search2HintsViewModelM18939J1 = m18939J1();
        if (search2HintsViewModelM18939J1 != null) {
            search2HintsViewModelM18939J1.setAddMusicMode(isAddMusicToPlaylistMode());
        }
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment, p508Yb.AbstractC7972f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C19981l.m26525g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        this.f50352f0 = (AbstractC22531m5) C8878g.m11715d(inflater, R.layout.fragment_search, viewGroup, false, C8878g.f31039b);
        Bundle arguments = getArguments();
        if (arguments != null && DialogHostFragmentKt.m15260c(arguments)) {
            float dimension = getResources().getDimension(R.dimen.favorite_icon_width_16);
            float dimension2 = getResources().getDimension(R.dimen.playlist_item_margin_horizontal);
            AbstractC22531m5 abstractC22531m5 = this.f50352f0;
            if (abstractC22531m5 != null) {
                abstractC22531m5.mo28981o0(Float.valueOf(dimension2 - dimension));
            }
        }
        AbstractC22531m5 abstractC22531m6 = this.f50352f0;
        if (abstractC22531m6 != null) {
            return abstractC22531m6.f31017d;
        }
        return null;
    }

    @Override // p076Da.AbstractC0841a, com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroyView() {
        b bVar = this.f50358l0;
        if (bVar != null) {
            this.f2837T.m13482l0(bVar);
            this.f50358l0 = null;
        }
        a aVar = this.f50359m0;
        if (aVar != null) {
            this.f2837T.m13481k0(aVar);
            this.f50359m0 = null;
        }
        this.f50354h0 = null;
        this.f50355i0 = null;
        this.f50352f0 = null;
        super.onDestroyView();
    }

    public final void onEventMainThread(ConnectedToCellularEvent e10) {
    }

    @Override // p076Da.AbstractC0841a, com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStart() {
        super.onStart();
        if (this.f50355i0 == null) {
            this.f50355i0 = new C13333d();
        }
        C13333d c13333d = this.f50355i0;
        if (c13333d != null) {
            c13333d.m6028a(this.f2837T);
        }
        SearchHintsEpoxyController searchHintsEpoxyController = this.f50354h0;
        if (searchHintsEpoxyController != null) {
            searchHintsEpoxyController.setImpressionLogger(this.f50355i0);
        }
    }

    @Override // p076Da.AbstractC0841a, com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStop() {
        super.onStop();
        PageRenderEvent pageRenderEvent = this.f2847d0;
        if (pageRenderEvent != null) {
            EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
            pageRenderEvent.collectData();
            C13335f.m16940f().m6046d(pageRenderEvent);
        }
        C13333d c13333d = this.f50355i0;
        if (c13333d != null) {
            c13333d.m6040m(this.f2837T);
        }
    }

    @Override // com.apple.android.music.search.fragments.viewpager.AbstractC14739v, p076Da.AbstractC0841a, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        InterfaceC9131C viewLifecycleOwner;
        Search2HintsViewModel search2HintsViewModelM18939J1;
        MutableLiveData<MediaEntity> pidLiveData;
        MutableLiveData<C11590T0<Search2HintsViewModel.C14642b>> pageResponse;
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        m1494D1();
        Search2HintsViewModel search2HintsViewModelM18939J2 = m18939J1();
        if (search2HintsViewModelM18939J2 != null && (pageResponse = search2HintsViewModelM18939J2.getPageResponse()) != null) {
            pageResponse.observe(getViewLifecycleOwner(), new InterfaceC9141K() { // from class: com.apple.android.music.search.fragments.viewpager.a
                /* JADX WARN: Multi-variable type inference failed */
                @Override // androidx.lifecycle.InterfaceC9141K
                public final void onChanged(Object obj) {
                    int i10 = 1;
                    C11590T0 c11590t0 = (C11590T0) obj;
                    int i11 = C14719b.f50351n0;
                    if (c11590t0 != null) {
                        C14719b c14719b = this.f50350a;
                        EnumC11592U0 enumC11592U0 = EnumC11592U0.LOADING;
                        EnumC11592U0 enumC11592U1 = c11590t0.f41890a;
                        if (enumC11592U0 == enumC11592U1) {
                            c14719b.mo1498H1(AbstractC0841a.a.HINTS);
                        }
                        if (EnumC11592U0.SUCCESS != enumC11592U1 && EnumC11592U0.CACHED != enumC11592U1) {
                            if (EnumC11592U0.FAIL == enumC11592U1) {
                                c14719b.m1493C1();
                                c14719b.m1497G1(new RuntimeException(), AbstractC0841a.a.HINTS);
                                return;
                            } else {
                                if (EnumC11592U0.NETWORK_FAIL == enumC11592U1) {
                                    c14719b.setShowOfflineBanner(true);
                                    c14719b.showNetworkErrorPage();
                                    return;
                                }
                                return;
                            }
                        }
                        c14719b.m1493C1();
                        Search2HintsViewModel.C14642b c14642b = (Search2HintsViewModel.C14642b) c11590t0.f41892c;
                        ResultsHintsResponse resultsHintsResponse = c14642b != null ? c14642b.f50164a : null;
                        Search2HintsViewModel search2HintsViewModelM18939J3 = c14719b.m18939J1();
                        c14719b.f2839V = search2HintsViewModelM18939J3 != null ? search2HintsViewModelM18939J3.getLastHintSearchTerm() : null;
                        c14719b.m1495E1(AbstractC0841a.a.HINTS);
                        if (resultsHintsResponse != null) {
                            SearchHintsEpoxyController searchHintsEpoxyController = c14719b.f50354h0;
                            if (searchHintsEpoxyController != null) {
                                Search2HintsViewModel search2HintsViewModelM18939J4 = c14719b.m18939J1();
                                searchHintsEpoxyController.setCurrentSearchingTerm(search2HintsViewModelM18939J4 != null ? search2HintsViewModelM18939J4.getLastHintSearchTerm() : null);
                            }
                            SearchHintsEpoxyController searchHintsEpoxyController2 = c14719b.f50354h0;
                            if (searchHintsEpoxyController2 != null) {
                                searchHintsEpoxyController2.setData(resultsHintsResponse);
                            }
                            View view2 = c14719b.getView();
                            if (view2 != null) {
                                view2.post(new RunnableC4793d(c14719b, i10));
                            }
                        }
                    }
                }
            });
        }
        ComponentCallbacksC9028o parentFragment = getParentFragment();
        if (parentFragment != null && (viewLifecycleOwner = parentFragment.getViewLifecycleOwner()) != null && (search2HintsViewModelM18939J1 = m18939J1()) != null && (pidLiveData = search2HintsViewModelM18939J1.getPidLiveData()) != null) {
            pidLiveData.observe(viewLifecycleOwner, new C9179m(this, 2));
        }
        Search2HintsViewModel search2HintsViewModelM18939J3 = m18939J1();
        if (search2HintsViewModelM18939J3 != null) {
            search2HintsViewModelM18939J3.setAddMusicMode(isAddMusicToPlaylistMode());
        }
        Search2HintsViewModel search2HintsViewModelM18939J4 = m18939J1();
        if (search2HintsViewModelM18939J4 != null) {
            InterfaceC9131C viewLifecycleOwner2 = getViewLifecycleOwner();
            C19981l.m26524f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
            search2HintsViewModelM18939J4.observeWithLifeCycleOwner(viewLifecycleOwner2);
        }
        C7050c c7050c = new C7050c(getResources().getDimension(R.dimen.padding_20), getContext());
        c7050c.f23819a.setColor(requireContext().getColor(R.color.translucent_separator_color));
        c7050c.f23820b = (int) TypedValue.applyDimension(1, 0.5f, getResources().getDisplayMetrics());
        this.f2837T.m13472g(c7050c);
        getContext();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(1);
        C1627b c1627b = new C1627b(false, this);
        Search2HintsViewModel search2HintsViewModelM18939J5 = m18939J1();
        InterfaceC2854a playlistSession = search2HintsViewModelM18939J5 != null ? search2HintsViewModelM18939J5.getPlaylistSession() : null;
        Bundle arguments = getArguments();
        int i10 = arguments != null ? arguments.getInt("intent_key_fragments_to_pop", 0) : 0;
        if (playlistSession != null) {
            c1627b.f42888b = playlistSession;
            c1627b.f42899y = i10;
        }
        InterfaceC9131C viewLifecycleOwner3 = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        this.f50354h0 = new SearchHintsEpoxyController(this, this, c1627b, viewLifecycleOwner3);
        RecyclerView recyclerView = this.f2837T;
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setHasFixedSize(true);
        SearchHintsEpoxyController searchHintsEpoxyController = this.f50354h0;
        recyclerView.setAdapter(searchHintsEpoxyController != null ? searchHintsEpoxyController.getAdapter() : null);
        if (!isAddMusicToPlaylistMode()) {
            InterfaceC9131C viewLifecycleOwner4 = getViewLifecycleOwner();
            C19981l.m26524f(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
            C11934a.m16096c(recyclerView, viewLifecycleOwner4, getFloatingElementsViewModel().getContainerBottomGradientOverlayColor(), false, 24);
        }
        SearchHintsEpoxyController searchHintsEpoxyController2 = this.f50354h0;
        if (searchHintsEpoxyController2 != null) {
            searchHintsEpoxyController2.setAddMusicMode(isAddMusicToPlaylistMode());
        }
        b bVar = this.f50358l0;
        if (bVar != null) {
            this.f2837T.m13478j(bVar);
        }
        a aVar = this.f50359m0;
        if (aVar != null) {
            this.f2837T.m13476i(aVar);
        }
        if (isAddMusicToPlaylistMode()) {
            return;
        }
        Drawable drawable = C2347d.f7637a;
        C2347d.a.m3722b(this.f2837T, this.f50354h0);
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void reload() {
        CustomSearchView customSearchView;
        CharSequence query;
        if (canLoadContent()) {
            removeErrorPage();
            ComponentCallbacksC9028o parentFragment = getParentFragment();
            String string = null;
            ComponentCallbacksC9028o parentFragment2 = parentFragment != null ? parentFragment.getParentFragment() : null;
            if ((parentFragment2 instanceof SearchActivityBaseFragment) && (customSearchView = ((SearchActivityBaseFragment) parentFragment2).f50316b) != null && (query = customSearchView.getQuery()) != null) {
                string = query.toString();
            }
            if (string == null || string.length() == 0) {
                return;
            }
            m18940K1(string);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadFromFavoriteUpdateEvent(C11954v0 newFavoriteStateItem) {
        String lastHintSearchTerm;
        C19981l.m26525g(newFavoriteStateItem, "newFavoriteStateItem");
        Search2HintsViewModel search2HintsViewModelM18939J1 = m18939J1();
        if (search2HintsViewModelM18939J1 == null || (lastHintSearchTerm = search2HintsViewModelM18939J1.getLastHintSearchTerm()) == null) {
            return;
        }
        Search2HintsViewModel search2HintsViewModelM18939J2 = m18939J1();
        if (search2HintsViewModelM18939J2 != null) {
            search2HintsViewModelM18939J2.setForceRequery(true);
        }
        Search2HintsViewModel search2HintsViewModelM18939J3 = m18939J1();
        if (search2HintsViewModelM18939J3 != null) {
            search2HintsViewModelM18939J3.performHintSearch(lastHintSearchTerm);
        }
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void uncheckCheckboxItemAtPosition(String str, int i10) {
        SearchHintsEpoxyController searchHintsEpoxyController = this.f50354h0;
        if (searchHintsEpoxyController != null) {
            searchHintsEpoxyController.putBackSwipedItem(i10);
        }
    }

    public final void onEventMainThread(ConnectedToWifiEvent e10) {
    }

    @Override // p160Ha.InterfaceC1911b
    /* JADX INFO: renamed from: j0 */
    public final void mo3209j0() {
    }
}
