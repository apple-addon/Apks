package com.apple.android.music.search.fragments.viewpager;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.C9180n;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.C11931r;
import com.apple.android.music.common.C11954v0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.C11934a;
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
import com.apple.android.music.metrics.C13333d;
import com.apple.android.music.metrics.C13335f;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.player.C13653e;
import com.apple.android.music.search.Search2PageResultsViewModel;
import com.apple.android.music.search.SearchViewModel;
import com.apple.android.music.search2.RecentlySearchedViewModel;
import com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p053C9.C0595k;
import p076Da.AbstractC0841a;
import p105Eh.EnumC1101b;
import p116F7.C1323f;
import p116F7.C1324g;
import p118F9.C1369o;
import p140Ga.C1627b;
import p149Gj.C1708A;
import p160Ha.InterfaceC1911b;
import p160Ha.InterfaceC1912c;
import p167Hh.C1976i;
import p181Ia.C2347d;
import p201J9.InterfaceC2854a;
import p230Kh.C3334o;
import p282N8.C3932d;
import p347Qb.C4777a;
import p389Sb.C5863F5;
import p389Sb.C5894K1;
import p464W6.C7418a;
import p494Xh.C7847c;
import p712ja.C19412Y;
import p803oi.InterfaceC21222a;
import p829q8.AbstractC22582p5;
import p865s3.AbstractC23015a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m26487d2 = {"Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;", "Lcom/apple/android/music/search/fragments/viewpager/v;", "LHa/b;", "LHa/c;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class Search2LibraryFragment extends AbstractC14739v implements InterfaceC1911b, InterfaceC1912c {

    /* JADX INFO: renamed from: o0 */
    public static final /* synthetic */ int f50250o0 = 0;

    /* JADX INFO: renamed from: f0 */
    public C1976i f50251f0;

    /* JADX INFO: renamed from: g0 */
    public C14720c f50252g0;

    /* JADX INFO: renamed from: h0 */
    public boolean f50253h0;

    /* JADX INFO: renamed from: i0 */
    public SearchLibraryTopHintsEpoxyController f50254i0;

    /* JADX INFO: renamed from: j0 */
    public C13333d f50255j0;

    /* JADX INFO: renamed from: k0 */
    public final C9163d0 f50256k0;

    /* JADX INFO: renamed from: l0 */
    public final C9163d0 f50257l0;

    /* JADX INFO: renamed from: m0 */
    public C14685b f50258m0;

    /* JADX INFO: renamed from: n0 */
    public C14686c f50259n0;

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C14684a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f50260a;

        static {
            int[] iArr = new int[EnumC11592U0.values().length];
            try {
                iArr[EnumC11592U0.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC11592U0.CACHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC11592U0.SUCCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC11592U0.FAIL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f50260a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14685b implements RecyclerView.InterfaceC9417r {
        public C14685b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC9417r
        /* JADX INFO: renamed from: a */
        public final void mo13605a(RecyclerView recyclerView, MotionEvent e10) {
            C19981l.m26525g(e10, "e");
            int i10 = Search2LibraryFragment.f50250o0;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC9417r
        /* JADX INFO: renamed from: c */
        public final boolean mo13606c(RecyclerView rv, MotionEvent e10) {
            C19981l.m26525g(rv, "rv");
            C19981l.m26525g(e10, "e");
            int i10 = Search2LibraryFragment.f50250o0;
            Search2LibraryFragment.this.dismissKeyboard();
            return false;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC9417r
        /* JADX INFO: renamed from: e */
        public final void mo13607e(boolean z10) {
            int i10 = Search2LibraryFragment.f50250o0;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14686c extends RecyclerView.AbstractC9418s {
        public C14686c() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9418s
        /* JADX INFO: renamed from: c */
        public final void mo13323c(RecyclerView recyclerView, int i10, int i11) {
            C19981l.m26525g(recyclerView, "recyclerView");
            int i12 = Search2LibraryFragment.f50250o0;
            if (i11 > 0 || i11 < 0) {
                Search2LibraryFragment.this.dismissKeyboard();
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14687d extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C14687d() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return Search2LibraryFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14688e extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C14687d f50264a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14688e(C14687d c14687d) {
            super(0);
            this.f50264a = c14687d;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f50264a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14689f extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f50265a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14689f(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50265a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f50265a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14690g extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f50266a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14690g(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50266a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f50266a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14691h extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C14691h() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return Search2LibraryFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14692i extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C14691h f50268a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14692i(C14691h c14691h) {
            super(0);
            this.f50268a = c14691h;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f50268a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14693j extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f50269a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14693j(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50269a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f50269a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14694k extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f50270a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14694k(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50270a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f50270a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    public Search2LibraryFragment() {
        C1323f c1323f = new C1323f(this, 9);
        C14687d c14687d = new C14687d();
        EnumC8536m enumC8536m = EnumC8536m.NONE;
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(enumC8536m, new C14688e(c14687d));
        C19966H c19966h = C19965G.f64588a;
        this.f50256k0 = C9009a0.m12306a(this, c19966h.mo26494b(RecentlySearchedViewModel.class), new C14689f(interfaceC8534kM11030a), new C14690g(interfaceC8534kM11030a), c1323f);
        C1324g c1324g = new C1324g(this, 5);
        InterfaceC8534k interfaceC8534kM11030a2 = C8535l.m11030a(enumC8536m, new C14692i(new C14691h()));
        this.f50257l0 = C9009a0.m12306a(this, c19966h.mo26494b(Search2PageResultsViewModel.class), new C14693j(interfaceC8534kM11030a2), new C14694k(interfaceC8534kM11030a2), c1324g);
        this.f50258m0 = new C14685b();
        this.f50259n0 = new C14686c();
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment
    /* JADX INFO: renamed from: A1 */
    public final void mo16467A1(boolean z10) {
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        boolean zMo2670E = mediaLibraryM15114d0 != null ? ((C10503a) mediaLibraryM15114d0).mo2670E() : false;
        boolean zMo15094r = mediaLibraryM15114d0 != null ? ((C10503a) mediaLibraryM15114d0).mo15094r() : false;
        if (zMo2670E || zMo15094r) {
            super.mo16467A1(false);
        } else {
            super.mo16467A1(z10);
        }
    }

    @Override // p160Ha.InterfaceC1912c
    /* JADX INFO: renamed from: C0 */
    public final void mo3212C0(MediaEntity item, int i10) {
        InterfaceC2854a playlistSession;
        C19981l.m26525g(item, "item");
        item.getTitle();
        item.getId();
        Search2PageResultsViewModel search2PageResultsViewModelM18897J1 = m18897J1();
        if (search2PageResultsViewModelM18897J1 == null || (playlistSession = search2PageResultsViewModelM18897J1.getPlaylistSession()) == null) {
            return;
        }
        InterfaceC2854a.m4701e(playlistSession, item, null, i10, 8);
    }

    @Override // com.apple.android.music.search.fragments.viewpager.AbstractC14739v
    /* JADX INFO: renamed from: I1 */
    public final void mo18896I1(String str, AbstractC0841a.a searchType) {
        C19981l.m26525g(searchType, "searchType");
    }

    /* JADX INFO: renamed from: J1 */
    public final Search2PageResultsViewModel m18897J1() {
        return (Search2PageResultsViewModel) this.f50257l0.getValue();
    }

    /* JADX INFO: renamed from: K1 */
    public final void m18898K1(String str) {
        if (!C1369o.m2323t()) {
            m1497G1(new RuntimeException("library_not_initialized"), AbstractC0841a.a.LIBRARY);
            return;
        }
        Search2PageResultsViewModel search2PageResultsViewModelM18897J1 = m18897J1();
        if (search2PageResultsViewModelM18897J1 != null) {
            search2PageResultsViewModelM18897J1.performSearch(str, AbstractC0841a.a.LIBRARY);
        }
    }

    /* JADX INFO: renamed from: L1 */
    public final void m18899L1() {
        SearchViewModel<Object> searchViewModel = this.f2846c0;
        String value = (searchViewModel == null || searchViewModel.getCurrentQueryTerm() == null) ? "" : this.f2846c0.getCurrentQueryTerm().getValue();
        Objects.toString(value);
        if (value == null || value.length() == 0) {
            return;
        }
        m18898K1(value.toString());
    }

    @Override // p160Ha.InterfaceC1912c
    /* JADX INFO: renamed from: U0 */
    public final void mo3213U0(MediaEntity item) {
        InterfaceC2854a playlistSession;
        C19981l.m26525g(item, "item");
        item.toString();
        Search2PageResultsViewModel search2PageResultsViewModelM18897J1 = m18897J1();
        if (search2PageResultsViewModelM18897J1 == null || (playlistSession = search2PageResultsViewModelM18897J1.getPlaylistSession()) == null) {
            return;
        }
        playlistSession.mo3689n(item, null);
    }

    @Override // p160Ha.InterfaceC1911b
    /* JADX INFO: renamed from: Y */
    public final void mo3207Y(MediaEntity mediaEntity) {
        Search2PageResultsViewModel search2PageResultsViewModelM18897J1 = m18897J1();
        if (search2PageResultsViewModelM18897J1 != null) {
            search2PageResultsViewModelM18897J1.getPid(mediaEntity);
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
        return this.f50255j0;
    }

    @Override // p076Da.AbstractC0841a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPage() {
        return "Library_SearchHints";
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
        return "Library";
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void initUI() {
        String string;
        super.initUI();
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        C1369o.m2323t();
        C4777a.f15977a.getClass();
        C4777a.m7054h();
        Objects.toString(mediaLibraryM15114d0);
        if (!C4777a.m7054h()) {
            C19412Y.m25754x(false);
            Loader loader = this.f45018y;
            if (loader != null) {
                loader.m16160b();
            }
            m16471z1();
            return;
        }
        if (mediaLibraryM15114d0 == null) {
            this.f45016M.showErrorView((SVMediaError.EnumC10513a) null);
            return;
        }
        C10503a c10503a = (C10503a) mediaLibraryM15114d0;
        SVMediaError sVMediaError = c10503a.f38375k;
        if (sVMediaError != null) {
            sVMediaError.code().name();
            SVMediaError.EnumC10513a enumC10513aCode = c10503a.f38375k.code();
            SVMediaError.EnumC10513a enumC10513a = SVMediaError.EnumC10513a.DeviceOutOfMemory;
            if (enumC10513aCode == enumC10513a) {
                this.f45016M.showErrorView(enumC10513a);
                return;
            }
            C1369o.m2323t();
            if (!C1369o.m2323t()) {
                this.f45016M.showErrorView(false);
                return;
            } else {
                m16471z1();
                C19412Y.m25754x(true);
                return;
            }
        }
        if (C1369o.m2323t()) {
            m16471z1();
            C19412Y.m25754x(true);
            return;
        }
        Loader loader2 = this.f45018y;
        if (loader2 != null) {
            loader2.m16163e(true);
        }
        Loader loader3 = this.f45018y;
        if (loader3 != null) {
            loader3.setIsIndeterminate(true);
        }
        if (this.f45016M.getLatestUpdateEvent() != null) {
            this.f45016M.updateMainLoaderWithEvent(this.f45016M.getLatestUpdateEvent());
            return;
        }
        int i10 = LibraryBaseFragment.C12643a.f45019a[c10503a.f38372h.ordinal()];
        if (i10 == 1) {
            string = getString(R.string.library_loading_validation_message);
        } else if (i10 == 2 || i10 == 3) {
            string = getString(R.string.library_loading_songs);
        } else {
            if (i10 == 4) {
                CustomTextView customTextView = (CustomTextView) this.f45015L.findViewById(R.id.error_page_title);
                this.f45015L.findViewById(R.id.error_page_description).setVisibility(8);
                CustomTextButton customTextButton = (CustomTextButton) this.f45015L.findViewById(R.id.error_page_btn);
                customTextView.setText(this.f45016M.getLoadingErrorTitle());
                customTextButton.setText(getString(R.string.library_not_initialized_button));
                customTextButton.setVisibility(0);
                customTextButton.setOnClickListener(new LibraryBaseFragment.ViewOnClickListenerC12644b());
            }
            string = getString(R.string.library_loading_validation_message);
        }
        this.f45016M.updateMainLoader(true, string, 0);
    }

    @Override // p160Ha.InterfaceC1912c
    public final Boolean isItemInSession(MediaEntity mediaEntity) {
        InterfaceC2854a playlistSession;
        mediaEntity.getTitle();
        mediaEntity.getId();
        Search2PageResultsViewModel search2PageResultsViewModelM18897J1 = m18897J1();
        if (search2PageResultsViewModelM18897J1 == null || (playlistSession = search2PageResultsViewModelM18897J1.getPlaylistSession()) == null) {
            return null;
        }
        return Boolean.valueOf(playlistSession.mo3681f(mediaEntity));
    }

    @Override // p076Da.AbstractC0841a, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    /* JADX INFO: renamed from: isMetricEnabled, reason: from getter */
    public final boolean getF50353g0() {
        return this.f50253h0;
    }

    @Override // p160Ha.InterfaceC1911b
    /* JADX INFO: renamed from: o */
    public final void mo3211o(MediaEntity mediaEntity) {
        RecentlySearchedViewModel recentlySearchedViewModel;
        if (mediaEntity == null || getActivity() == null || isFragmentFinishing() || (recentlySearchedViewModel = (RecentlySearchedViewModel) this.f50256k0.getValue()) == null) {
            return;
        }
        recentlySearchedViewModel.addToRecentlySearched(mediaEntity);
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onAttach(Context context) {
        C19981l.m26525g(context, "context");
        super.onAttach(context);
        C7847c c7847c = C10503a.f38360F;
        C7418a c7418a = new C7418a(this);
        c7847c.getClass();
        this.f50251f0 = new C3334o(c7847c, c7418a).m32279j(C14721d.f50371a, C14722e.f50372a);
    }

    @Override // p076Da.AbstractC0841a, com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroyView() {
        C1976i c1976i;
        C14686c c14686c = this.f50259n0;
        if (c14686c != null) {
            this.f2837T.m13482l0(c14686c);
            this.f50259n0 = null;
        }
        C14685b c14685b = this.f50258m0;
        if (c14685b != null) {
            this.f2837T.m13481k0(c14685b);
            this.f50258m0 = null;
        }
        C1976i c1976i2 = this.f50251f0;
        if (c1976i2 != null && !c1976i2.mo318e() && (c1976i = this.f50251f0) != null) {
            EnumC1101b.m1809a(c1976i);
        }
        this.f50254i0 = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDetach() {
        C1976i c1976i;
        C14720c c14720c;
        super.onDetach();
        C14720c c14720c2 = this.f50252g0;
        if (c14720c2 != null && !c14720c2.mo318e() && (c14720c = this.f50252g0) != null) {
            c14720c.dispose();
        }
        C1976i c1976i2 = this.f50251f0;
        if (c1976i2 == null || c1976i2.mo318e() || (c1976i = this.f50251f0) == null) {
            return;
        }
        EnumC1101b.m1809a(c1976i);
    }

    @Override // p076Da.AbstractC0841a, com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStart() {
        super.onStart();
        initUI();
        if (this.f50255j0 == null) {
            this.f50255j0 = new C13333d();
        }
        C13333d c13333d = this.f50255j0;
        if (c13333d != null) {
            c13333d.m6028a(this.f2837T);
        }
        SearchLibraryTopHintsEpoxyController searchLibraryTopHintsEpoxyController = this.f50254i0;
        if (searchLibraryTopHintsEpoxyController != null) {
            searchLibraryTopHintsEpoxyController.setImpressionLogger(this.f50255j0);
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
        C13333d c13333d = this.f50255j0;
        if (c13333d != null) {
            c13333d.m6040m(this.f2837T);
        }
    }

    @Override // com.apple.android.music.search.fragments.viewpager.AbstractC14739v, p076Da.AbstractC0841a, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        InterfaceC9131C viewLifecycleOwner;
        Search2PageResultsViewModel search2PageResultsViewModelM18897J1;
        MutableLiveData<MediaEntity> pidLiveData;
        MutableLiveData<C11590T0<Search2PageResultsViewModel.C14648d>> searchResultsPageLiveData;
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments != null && DialogHostFragmentKt.m15260c(arguments)) {
            ViewDataBinding viewDataBinding = this.f45017x;
            AbstractC22582p5 abstractC22582p5 = viewDataBinding instanceof AbstractC22582p5 ? (AbstractC22582p5) viewDataBinding : null;
            if (abstractC22582p5 != null) {
                abstractC22582p5.mo29018o0(Float.valueOf(getResources().getDimension(R.dimen.playlist_item_margin_horizontal) - getResources().getDimension(R.dimen.favorite_icon_width_16)));
            }
        }
        m1494D1();
        Search2PageResultsViewModel search2PageResultsViewModelM18897J2 = m18897J1();
        if (search2PageResultsViewModelM18897J2 != null && (searchResultsPageLiveData = search2PageResultsViewModelM18897J2.getSearchResultsPageLiveData()) != null) {
            searchResultsPageLiveData.observe(getViewLifecycleOwner(), new Search2LibraryFragment$sam$androidx_lifecycle_Observer$0(new C0595k(this, 11)));
        }
        ComponentCallbacksC9028o parentFragment = getParentFragment();
        if (parentFragment != null && (viewLifecycleOwner = parentFragment.getViewLifecycleOwner()) != null && (search2PageResultsViewModelM18897J1 = m18897J1()) != null && (pidLiveData = search2PageResultsViewModelM18897J1.getPidLiveData()) != null) {
            pidLiveData.observe(viewLifecycleOwner, new Search2LibraryFragment$sam$androidx_lifecycle_Observer$0(new C5894K1(this, 7)));
        }
        getContext();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(1);
        C1627b c1627b = new C1627b(true, this);
        Search2PageResultsViewModel search2PageResultsViewModelM18897J3 = m18897J1();
        InterfaceC2854a playlistSession = search2PageResultsViewModelM18897J3 != null ? search2PageResultsViewModelM18897J3.getPlaylistSession() : null;
        if (playlistSession != null) {
            c1627b.f42888b = playlistSession;
        }
        InterfaceC9131C viewLifecycleOwner2 = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        SearchLibraryTopHintsEpoxyController searchLibraryTopHintsEpoxyController = new SearchLibraryTopHintsEpoxyController(this, this, c1627b, viewLifecycleOwner2);
        this.f50254i0 = searchLibraryTopHintsEpoxyController;
        searchLibraryTopHintsEpoxyController.setAddMusicMode(isAddMusicToPlaylistMode());
        C9180n.m12819b(C13653e.f47636g, null, 3).observe(getViewLifecycleOwner(), new Search2LibraryFragment$sam$androidx_lifecycle_Observer$0(new C5863F5(this, 9)));
        RecyclerView recyclerView = this.f2837T;
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setHasFixedSize(true);
        SearchLibraryTopHintsEpoxyController searchLibraryTopHintsEpoxyController2 = this.f50254i0;
        recyclerView.setAdapter(searchLibraryTopHintsEpoxyController2 != null ? searchLibraryTopHintsEpoxyController2.getAdapter() : null);
        if (!isAddMusicToPlaylistMode()) {
            InterfaceC9131C viewLifecycleOwner3 = getViewLifecycleOwner();
            C19981l.m26524f(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
            C11934a.m16096c(recyclerView, viewLifecycleOwner3, getFloatingElementsViewModel().getContainerBottomGradientOverlayColor(), false, 24);
        }
        C14686c c14686c = this.f50259n0;
        if (c14686c != null) {
            this.f2837T.m13478j(c14686c);
        }
        C14685b c14685b = this.f50258m0;
        if (c14685b != null) {
            this.f2837T.m13476i(c14685b);
        }
        if (isAddMusicToPlaylistMode()) {
            return;
        }
        Drawable drawable = C2347d.f7637a;
        C2347d.a.m3722b(this.f2837T, this.f50254i0);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadFromFavoriteUpdateEvent(C11954v0 newFavoriteStateItem) {
        C19981l.m26525g(newFavoriteStateItem, "newFavoriteStateItem");
        Search2PageResultsViewModel search2PageResultsViewModelM18897J1 = m18897J1();
        if (search2PageResultsViewModelM18897J1 != null) {
            search2PageResultsViewModelM18897J1.setForceRequery(true);
        }
        m18899L1();
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void uncheckCheckboxItemAtPosition(String str, int i10) {
        SearchLibraryTopHintsEpoxyController searchLibraryTopHintsEpoxyController = this.f50254i0;
        if (searchLibraryTopHintsEpoxyController != null) {
            searchLibraryTopHintsEpoxyController.putBackSwipedItem(i10);
        }
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment
    /* JADX INFO: renamed from: w1 */
    public final Class<? extends LibraryBaseViewModel> mo16468w1() {
        return Search2LibraryTabViewModelImp.class;
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment
    /* JADX INFO: renamed from: x1 */
    public final int mo16469x1() {
        return R.layout.fragment_search_library;
    }

    @Override // p160Ha.InterfaceC1911b
    /* JADX INFO: renamed from: j0 */
    public final void mo3209j0() {
    }

    @Override // p160Ha.InterfaceC1911b
    /* JADX INFO: renamed from: l0 */
    public final void mo3210l0(Search2Hint search2Hint) {
    }
}
