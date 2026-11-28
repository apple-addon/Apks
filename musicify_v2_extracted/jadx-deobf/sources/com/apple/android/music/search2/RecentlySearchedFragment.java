package com.apple.android.music.search2;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.appcompat.widget.SearchView;
import androidx.databinding.C8878g;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.C9180n;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bi.C10075n;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.collection.mediaapi.fragment.C10979g;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.C11931r;
import com.apple.android.music.common.C11954v0;
import com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView;
import com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.C11934a;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Search2Hint;
import com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes;
import com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibraryFailedMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent;
import com.apple.android.music.player.C13653e;
import com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment;
import com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p066D0.C0737g;
import p076Da.AbstractC0841a;
import p116F7.C1319b;
import p140Ga.C1629d;
import p160Ha.InterfaceC1911b;
import p160Ha.InterfaceC1912c;
import p170I.C2150t0;
import p181Ia.C2347d;
import p201J9.InterfaceC2854a;
import p282N8.C3932d;
import p347Qb.C4777a;
import p803oi.InterfaceC21222a;
import p829q8.AbstractC22119Ob;
import p865s3.AbstractC23015a;
import p881t8.InterfaceC23302c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m26487d2 = {"Lcom/apple/android/music/search2/RecentlySearchedFragment;", "LDa/a;", "LHa/b;", "LHa/c;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class RecentlySearchedFragment extends AbstractC0841a implements InterfaceC1911b, InterfaceC1912c {

    /* JADX INFO: renamed from: m0 */
    public static final /* synthetic */ int f50420m0 = 0;

    /* JADX INFO: renamed from: f0 */
    public AbstractC22119Ob f50421f0;

    /* JADX INFO: renamed from: g0 */
    public RecentlySearchedEpoxyController f50422g0;

    /* JADX INFO: renamed from: h0 */
    public C1629d f50423h0;

    /* JADX INFO: renamed from: i0 */
    public ExclusiveViewPoolEpoxyRecyclerView f50424i0;

    /* JADX INFO: renamed from: j0 */
    public C14747a f50425j0;

    /* JADX INFO: renamed from: k0 */
    public final Set<Integer> f50426k0 = C10075n.m14383q0(new Integer[]{4, 6, 3, 1, 36, 2, 5});

    /* JADX INFO: renamed from: l0 */
    public final C9163d0 f50427l0;

    /* JADX INFO: renamed from: com.apple.android.music.search2.RecentlySearchedFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14747a implements RecyclerView.InterfaceC9417r {
        public C14747a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC9417r
        /* JADX INFO: renamed from: a */
        public final void mo13605a(RecyclerView recyclerView, MotionEvent e10) {
            C19981l.m26525g(e10, "e");
            int i10 = RecentlySearchedFragment.f50420m0;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC9417r
        /* JADX INFO: renamed from: c */
        public final boolean mo13606c(RecyclerView rv, MotionEvent e10) {
            C19981l.m26525g(rv, "rv");
            C19981l.m26525g(e10, "e");
            int i10 = RecentlySearchedFragment.f50420m0;
            SearchActivityBaseFragment searchActivityBaseFragment = (SearchActivityBaseFragment) RecentlySearchedFragment.this.getParentFragment();
            if (searchActivityBaseFragment == null) {
                return false;
            }
            searchActivityBaseFragment.dismissKeyboard();
            return false;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC9417r
        /* JADX INFO: renamed from: e */
        public final void mo13607e(boolean z10) {
            int i10 = RecentlySearchedFragment.f50420m0;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search2.RecentlySearchedFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14748b extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C14748b() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return RecentlySearchedFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search2.RecentlySearchedFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14749c extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C14748b f50430a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14749c(C14748b c14748b) {
            super(0);
            this.f50430a = c14748b;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f50430a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search2.RecentlySearchedFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14750d extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f50431a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14750d(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50431a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f50431a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search2.RecentlySearchedFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14751e extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f50432a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14751e(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50432a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f50432a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    public RecentlySearchedFragment() {
        C1319b c1319b = new C1319b(this, 3);
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C14749c(new C14748b()));
        this.f50427l0 = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(RecentlySearchedViewModel.class), new C14750d(interfaceC8534kM11030a), new C14751e(interfaceC8534kM11030a), c1319b);
    }

    @Override // p076Da.AbstractC0841a
    /* JADX INFO: renamed from: B1 */
    public final InterfaceC23302c mo1492B1() {
        RecentlySearchedEpoxyController recentlySearchedEpoxyController = this.f50422g0;
        if (recentlySearchedEpoxyController != null) {
            return recentlySearchedEpoxyController.getContainerDownloadProgressListener();
        }
        return null;
    }

    @Override // p160Ha.InterfaceC1912c
    /* JADX INFO: renamed from: C0 */
    public final void mo3212C0(MediaEntity item, int i10) {
        InterfaceC2854a playlistSession;
        C19981l.m26525g(item, "item");
        item.getTitle();
        item.getId();
        item.toString();
        RecentlySearchedViewModel recentlySearchedViewModelM18948I1 = m18948I1();
        if (recentlySearchedViewModelM18948I1 == null || (playlistSession = recentlySearchedViewModelM18948I1.getPlaylistSession()) == null) {
            return;
        }
        InterfaceC2854a.m4701e(playlistSession, item, null, i10, 8);
    }

    /* JADX INFO: renamed from: I1 */
    public final RecentlySearchedViewModel m18948I1() {
        return (RecentlySearchedViewModel) this.f50427l0.getValue();
    }

    @Override // p160Ha.InterfaceC1912c
    /* JADX INFO: renamed from: U0 */
    public final void mo3213U0(MediaEntity item) {
        InterfaceC2854a playlistSession;
        C19981l.m26525g(item, "item");
        item.toString();
        RecentlySearchedViewModel recentlySearchedViewModelM18948I1 = m18948I1();
        if (recentlySearchedViewModelM18948I1 == null || (playlistSession = recentlySearchedViewModelM18948I1.getPlaylistSession()) == null) {
            return;
        }
        playlistSession.mo3689n(item, null);
    }

    @Override // p160Ha.InterfaceC1911b
    /* JADX INFO: renamed from: Y */
    public final void mo3207Y(MediaEntity mediaEntity) {
        RecentlySearchedViewModel recentlySearchedViewModelM18948I1;
        Long persistentId = mediaEntity.getPersistentId();
        if ((persistentId == null || persistentId.longValue() <= 0) && (recentlySearchedViewModelM18948I1 = m18948I1()) != null) {
            recentlySearchedViewModelM18948I1.getPid(mediaEntity);
        }
    }

    @Override // p160Ha.InterfaceC1912c
    /* JADX INFO: renamed from: Y0 */
    public final boolean mo3214Y0(MediaEntity mediaEntity) {
        Integer endPointType;
        try {
            RecentlySearchedViewModel recentlySearchedViewModelM18948I1 = m18948I1();
            InterfaceC2854a playlistSession = recentlySearchedViewModelM18948I1 != null ? recentlySearchedViewModelM18948I1.getPlaylistSession() : null;
            if (playlistSession == null || !playlistSession.mo3665C() || !(mediaEntity.getLibraryAttributes() instanceof ItemLibraryAttributes)) {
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
    public final String getMetricPage() {
        return "Search_recent";
    }

    @Override // p076Da.AbstractC0841a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageContext() {
        return "Search";
    }

    @Override // p076Da.AbstractC0841a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageId() {
        return "recent";
    }

    @Override // p076Da.AbstractC0841a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageType() {
        return "Search";
    }

    @Override // p076Da.AbstractC0841a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageUrl() {
        return null;
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void initUI() {
        C14747a c14747a = new C14747a();
        this.f50425j0 = c14747a;
        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = this.f50424i0;
        if (exclusiveViewPoolEpoxyRecyclerView != null) {
            exclusiveViewPoolEpoxyRecyclerView.m13476i(c14747a);
        }
    }

    @Override // p160Ha.InterfaceC1912c
    public final Boolean isItemInSession(MediaEntity mediaEntity) {
        InterfaceC2854a playlistSession;
        mediaEntity.getTitle();
        mediaEntity.getId();
        RecentlySearchedViewModel recentlySearchedViewModelM18948I1 = m18948I1();
        if (recentlySearchedViewModelM18948I1 == null || (playlistSession = recentlySearchedViewModelM18948I1.getPlaylistSession()) == null) {
            return null;
        }
        return Boolean.valueOf(playlistSession.mo3681f(mediaEntity));
    }

    @Override // p076Da.AbstractC0841a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    /* JADX INFO: renamed from: isPageReadyForMetric */
    public final boolean getIsPageReadyForMetric() {
        return true;
    }

    @Override // p160Ha.InterfaceC1911b
    /* JADX INFO: renamed from: j0 */
    public final void mo3209j0() {
        if (getActivity() == null || isFragmentFinishing()) {
            return;
        }
        RecentlySearchedViewModel recentlySearchedViewModelM18948I1 = m18948I1();
        if (recentlySearchedViewModelM18948I1 != null) {
            recentlySearchedViewModelM18948I1.clearAllRecentlySearched();
        }
        RecentlySearchedEpoxyController recentlySearchedEpoxyController = this.f50422g0;
        if (recentlySearchedEpoxyController != null) {
            recentlySearchedEpoxyController.requestModelBuild();
        }
    }

    @Override // p160Ha.InterfaceC1911b
    /* JADX INFO: renamed from: o */
    public final void mo3211o(MediaEntity mediaEntity) {
        RecentlySearchedViewModel recentlySearchedViewModelM18948I1;
        if (mediaEntity == null || getActivity() == null || isFragmentFinishing() || (recentlySearchedViewModelM18948I1 = m18948I1()) == null) {
            return;
        }
        recentlySearchedViewModelM18948I1.addToRecentlySearched(mediaEntity);
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onAddToLibrarySuccessMLEvent(AddToLibrarySuccessMLEvent e10) {
        C19981l.m26525g(e10, "e");
        RecentlySearchedEpoxyController recentlySearchedEpoxyController = this.f50422g0;
        if (recentlySearchedEpoxyController != null) {
            recentlySearchedEpoxyController.onAddToLibrarySuccessMLEvent(e10);
        }
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment, p508Yb.AbstractC7972f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        View view;
        C19981l.m26525g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        AbstractC22119Ob abstractC22119Ob = (AbstractC22119Ob) C8878g.m11715d(inflater, R.layout.recently_searched_fragment, viewGroup, false, C8878g.f31039b);
        this.f50421f0 = abstractC22119Ob;
        SearchView searchView = (abstractC22119Ob == null || (view = abstractC22119Ob.f31017d) == null) ? null : (SearchView) view.findViewById(R.id.searchview);
        AbstractC22119Ob abstractC22119Ob2 = this.f50421f0;
        this.f50424i0 = abstractC22119Ob2 != null ? abstractC22119Ob2.f72464X : null;
        EditText editText = searchView != null ? (EditText) searchView.findViewById(R.id.search_src_text) : null;
        if (editText != null) {
            editText.setTextDirection(2);
        }
        if (editText != null) {
            editText.setTextAlignment(2);
        }
        setPlayActivityFeatureName("search");
        initUI();
        AbstractC22119Ob abstractC22119Ob3 = this.f50421f0;
        if (abstractC22119Ob3 != null) {
            return abstractC22119Ob3.f31017d;
        }
        return null;
    }

    @Override // p076Da.AbstractC0841a, com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroyView() {
        C14747a c14747a = this.f50425j0;
        if (c14747a != null) {
            ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = this.f50424i0;
            if (exclusiveViewPoolEpoxyRecyclerView != null) {
                exclusiveViewPoolEpoxyRecyclerView.m13481k0(c14747a);
            }
            this.f50425j0 = null;
        }
        this.f50422g0 = null;
        this.f50423h0 = null;
        this.f50424i0 = null;
        this.f50421f0 = null;
        super.onDestroyView();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibraryFailedMLEvent(RemoveFromLibraryFailedMLEvent e10) {
        C19981l.m26525g(e10, "e");
        RecentlySearchedEpoxyController recentlySearchedEpoxyController = this.f50422g0;
        if (recentlySearchedEpoxyController != null) {
            recentlySearchedEpoxyController.onRemoveFromLibraryFailedMLEvent(e10);
        }
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibrarySuccessMLEvent(RemoveFromLibrarySuccessMLEvent e10) {
        C19981l.m26525g(e10, "e");
        RecentlySearchedEpoxyController recentlySearchedEpoxyController = this.f50422g0;
        if (recentlySearchedEpoxyController != null) {
            recentlySearchedEpoxyController.onRemoveFromLibrarySuccessMLEvent(e10);
        }
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveOfflineAvailableSuccessMLEvent(RemoveOfflineAvailableSuccessMLEvent e10) {
        C19981l.m26525g(e10, "e");
        RecentlySearchedEpoxyController recentlySearchedEpoxyController = this.f50422g0;
        if (recentlySearchedEpoxyController != null) {
            recentlySearchedEpoxyController.onRemoveOfflineAvailableSuccessMLEvent(e10);
        }
    }

    @Override // p076Da.AbstractC0841a, com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStart() {
        super.onStart();
        C3932d c3932d = this.f2848e0;
        if (c3932d != null) {
            c3932d.m6028a(this.f50424i0);
        }
        RecentlySearchedEpoxyController recentlySearchedEpoxyController = this.f50422g0;
        if (recentlySearchedEpoxyController != null) {
            recentlySearchedEpoxyController.setImpressionLogger(this.f2848e0);
        }
    }

    @Override // p076Da.AbstractC0841a, com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStop() {
        super.onStop();
        C3932d c3932d = this.f2848e0;
        if (c3932d != null) {
            c3932d.m6040m(this.f50424i0);
        }
    }

    @Override // p076Da.AbstractC0841a, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        MutableLiveData<MediaEntity> pidLiveData;
        AbstractC9138H<C11590T0<RecentlySearchedViewModel.C14752a>> recentlySearchedPageResponse;
        int i10 = 3;
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        C1629d c1629d = new C1629d(this);
        this.f50423h0 = c1629d;
        RecentlySearchedViewModel recentlySearchedViewModelM18948I1 = m18948I1();
        InterfaceC2854a playlistSession = recentlySearchedViewModelM18948I1 != null ? recentlySearchedViewModelM18948I1.getPlaylistSession() : null;
        if (playlistSession != null) {
            c1629d.f42888b = playlistSession;
        }
        C1629d c1629d2 = this.f50423h0;
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        Bundle arguments = getArguments();
        RecentlySearchedEpoxyController recentlySearchedEpoxyController = new RecentlySearchedEpoxyController(c1629d2, this, this, viewLifecycleOwner, arguments != null && DialogHostFragmentKt.m15260c(arguments));
        this.f50422g0 = recentlySearchedEpoxyController;
        recentlySearchedEpoxyController.setAddMusicMode(isAddMusicToPlaylistMode());
        C9180n.m12819b(C13653e.f47636g, null, 3).observe(getViewLifecycleOwner(), new RecentlySearchedFragment$sam$androidx_lifecycle_Observer$0(new C10979g(this, i10)));
        RecentlySearchedViewModel recentlySearchedViewModelM18948I2 = m18948I1();
        if (recentlySearchedViewModelM18948I2 != null && (recentlySearchedPageResponse = recentlySearchedViewModelM18948I2.getRecentlySearchedPageResponse()) != null) {
            recentlySearchedPageResponse.observe(getViewLifecycleOwner(), new RecentlySearchedFragment$sam$androidx_lifecycle_Observer$0(new C2150t0(this, 6)));
        }
        RecentlySearchedViewModel recentlySearchedViewModelM18948I3 = m18948I1();
        if (recentlySearchedViewModelM18948I3 != null && (pidLiveData = recentlySearchedViewModelM18948I3.getPidLiveData()) != null) {
            pidLiveData.observe(getViewLifecycleOwner(), new RecentlySearchedFragment$sam$androidx_lifecycle_Observer$0(new C0737g(this, 5)));
        }
        RecentlySearchedViewModel recentlySearchedViewModelM18948I4 = m18948I1();
        if (recentlySearchedViewModelM18948I4 != null) {
            InterfaceC9131C viewLifecycleOwner2 = getViewLifecycleOwner();
            C19981l.m26524f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
            recentlySearchedViewModelM18948I4.observeWithLifeCycleOwner(viewLifecycleOwner2);
        }
        getContext();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(1);
        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = this.f50424i0;
        if (exclusiveViewPoolEpoxyRecyclerView != null) {
            exclusiveViewPoolEpoxyRecyclerView.setLayoutManager(linearLayoutManager);
            exclusiveViewPoolEpoxyRecyclerView.setHasFixedSize(true);
            RecentlySearchedEpoxyController recentlySearchedEpoxyController2 = this.f50422g0;
            if (recentlySearchedEpoxyController2 != null) {
                exclusiveViewPoolEpoxyRecyclerView.setController(recentlySearchedEpoxyController2);
            }
            if (!isAddMusicToPlaylistMode()) {
                InterfaceC9131C viewLifecycleOwner3 = getViewLifecycleOwner();
                C19981l.m26524f(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
                C11934a.m16096c(exclusiveViewPoolEpoxyRecyclerView, viewLifecycleOwner3, getFloatingElementsViewModel().getContainerBottomGradientOverlayColor(), false, 24);
            }
        }
        if (!isAddMusicToPlaylistMode()) {
            Drawable drawable = C2347d.f7637a;
            C2347d.a.m3722b(this.f50424i0, this.f50422g0);
        }
        RecentlySearchedViewModel recentlySearchedViewModelM18948I5 = m18948I1();
        if (recentlySearchedViewModelM18948I5 != null) {
            recentlySearchedViewModelM18948I5.getRecentlySearchedItems();
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadFromFavoriteUpdateEvent(C11954v0 newFavoriteStateItem) {
        C19981l.m26525g(newFavoriteStateItem, "newFavoriteStateItem");
        RecentlySearchedViewModel recentlySearchedViewModelM18948I1 = m18948I1();
        if (recentlySearchedViewModelM18948I1 != null) {
            recentlySearchedViewModelM18948I1.getRecentlySearchedItems();
        }
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void uncheckCheckboxItemAtPosition(String str, int i10) {
        RecentlySearchedEpoxyController recentlySearchedEpoxyController = this.f50422g0;
        if (recentlySearchedEpoxyController != null) {
            recentlySearchedEpoxyController.putBackSwipedItem(i10);
        }
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void reload() {
    }

    @Override // p160Ha.InterfaceC1911b
    /* JADX INFO: renamed from: l0 */
    public final void mo3210l0(Search2Hint search2Hint) {
    }
}
