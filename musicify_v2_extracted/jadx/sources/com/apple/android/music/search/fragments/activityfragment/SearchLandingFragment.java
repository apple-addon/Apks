package com.apple.android.music.search.fragments.activityfragment;

import Ba.l0;
import Ck.h0;
import D1.v;
import E1.M;
import F5.j;
import H.C1151a;
import H0.i;
import I.C1263s0;
import K.P;
import N8.r;
import Rb.C1879h;
import Sb.C2307w1;
import U5.C2431e;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.a0;
import androidx.lifecycle.C;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.C3273d;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.I0;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView;
import com.apple.android.music.common.views.CustomSearchView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.figarometrics.events.SearchEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.search.SearchViewModel;
import com.apple.android.music.search2.SearchLandingEpoxyController;
import com.apple.android.music.search2.SearchLandingViewModel;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.storeapi.stores.ConfigurationStore;
import com.apple.android.music.utils.f1;
import eightbitlab.com.blurview.BlurView;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.H;
import kotlin.jvm.internal.n;
import p020ai.k;
import p020ai.l;
import p020ai.m;
import p020ai.t;
import p024b0.C3006g1;
import p202ja.M0;
import p308oi.p;
import p312p1.i1;
import p338q8.AbstractC5997lc;
import p338q8.AbstractC6082qc;
import p338q8.B4;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;", "Lcom/apple/android/music/common/BaseActivityFragment;", "LN8/r;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SearchLandingFragment extends BaseActivityFragment implements r {
    public static final com.apple.android.music.search.d l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f48838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d0 f48839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.apple.android.music.metrics.d f48840c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AbstractC6082qc f48841d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public B4 f48842e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final t f48843f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final t f48844g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d0 f48845h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final t f48846j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence f48847k;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f48848a;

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
                iArr[U0.NETWORK_FAIL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[U0.FAIL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f48848a = iArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ B4 f48849a;

        public b(B4 b10) {
            this.f48849a = b10;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                p036bc.e.b(false, i.c(1479450297, true, new com.apple.android.music.search.fragments.activityfragment.d(this.f48849a), interfaceC6988n2), interfaceC6988n2, 48, 1);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends n implements p308oi.a<f0> {
        public c() {
            super(0);
        }

        @Override // p308oi.a
        public final f0 invoke() {
            return SearchLandingFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends n implements p308oi.a<p374s3.a> {
        public d() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return SearchLandingFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends n implements p308oi.a<ComponentCallbacksC2867o> {
        public e() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return SearchLandingFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ e f48853a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(e eVar) {
            super(0);
            this.f48853a = eVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f48853a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f48854a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(k kVar) {
            super(0);
            this.f48854a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f48854a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f48855a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(k kVar) {
            super(0);
            this.f48855a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f48855a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    static {
        SearchEvent.ActionType actionType = SearchEvent.ActionType.hint;
        l = new com.apple.android.music.search.d();
    }

    public SearchLandingFragment() {
        j jVar = new j(this, 5);
        H h3 = G.f62970a;
        this.f48839b = a0.a(this, h3.b(SearchViewModel.class), new c(), new d(), jVar);
        int i10 = 5;
        this.f48843f = l.b(new C2307w1(this, i10));
        this.f48844g = l.b(new C1263s0(this, i10));
        h0 h0Var = new h0(this, 7);
        k kVarA = l.a(m.NONE, new f(new e()));
        this.f48845h = a0.a(this, h3.b(SearchLandingViewModel.class), new g(kVarA), new h(kVarA), h0Var);
        this.f48846j = l.b(new C1879h(2));
    }

    public static p184ic.b r1(SearchLandingFragment searchLandingFragment) {
        return new p184ic.b(searchLandingFragment.metricsPageRenderEvent);
    }

    @Override // N8.r
    /* JADX INFO: renamed from: F0 */
    public final String getF45079X() {
        return t1().getDataSetId();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean adapterAllowsExternalRefresh() {
        return false;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    /* JADX INFO: renamed from: getMetricImpressionLogger */
    public final N8.d getF26924a() {
        return this.f48840c;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPage() {
        return "Search_SearchLanding";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageContext() {
        return "Search";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageId() {
        return "SearchLanding";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageType() {
        return "Search";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageUrl() {
        return t1().getMainDataMetricsPageUrl();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
        return R.menu.app_bar_main;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final RecyclerView getRecyclerView() {
        B4 b10 = this.f48842e;
        if (b10 != null) {
            return b10.f69602b0;
        }
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final List<p160h8.a> getTitleScrollListenerViewBundles() {
        return (List) this.f48846j.getValue();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final boolean isMetricImpressionEnabled() {
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean logPageEvent(String str) {
        setPageReadyForMetric(true);
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            bundle.getBoolean("orientation_change", false);
            bundle.getCharSequence("previous_search_query", null);
        }
        if (getArguments() != null) {
            isAddMusicMode();
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        B4 b10;
        AbstractC5997lc abstractC5997lc;
        View view;
        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView;
        AbstractC5997lc abstractC5997lc2;
        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView2;
        kotlin.jvm.internal.l.g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        B4 b11 = (B4) androidx.databinding.g.d(inflater, R.layout.fragment_landing_search, viewGroup, false, androidx.databinding.g.f30585b);
        b11.g0(getViewLifecycleOwner());
        b11.p0(getMainViewModel().getLiveStatusBarHeight());
        if (isTablet()) {
            View view2 = b11.f69606f0.f30564d;
            kotlin.jvm.internal.l.f(view2, "getRoot(...)");
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            layoutParams.height = f1.d(requireContext());
            view2.setLayoutParams(layoutParams);
        }
        androidx.lifecycle.H<l0> floatingElementColorScheme = getFloatingElementsViewModel().getFloatingElementColorScheme();
        C viewLifecycleOwner = getViewLifecycleOwner();
        AbstractC5997lc abstractC5997lc3 = b11.f69600Z;
        floatingElementColorScheme.observe(viewLifecycleOwner, new SearchLandingFragment$sam$androidx_lifecycle_Observer$0(new P(abstractC5997lc3, 7)));
        abstractC5997lc3.f72911c0.setIconifiedByDefault(false);
        boolean z10 = M0.b() == 0;
        abstractC5997lc3.f72911c0.setQueryHint(z10 ? getString(R.string.search_hint_complete) : getString(R.string.search_your_library));
        String string = z10 ? getString(R.string.ax_search_view_apple_store_search_content_description) : getString(R.string.ax_search_view_your_library_search_content_description);
        CustomTextView customTextView = abstractC5997lc3.f72908Z;
        customTextView.setContentDescription(string);
        customTextView.setVisibility(0);
        i1.c cVar = i1.c.f67935a;
        ComposeView composeView = b11.f69599Y;
        composeView.setViewCompositionStrategy(cVar);
        composeView.setContent(new H0.h(505163943, new b(b11), true));
        ExclusiveViewPoolEpoxyRecyclerView landingSearchRecycler = b11.f69602b0;
        kotlin.jvm.internal.l.f(landingSearchRecycler, "landingSearchRecycler");
        C viewLifecycleOwner2 = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.d(landingSearchRecycler, viewLifecycleOwner2, getFloatingElementsViewModel().getContainerBottomGradientOverlayColor(), false);
        this.f48842e = b11;
        if (getArguments() != null) {
            isAddMusicMode();
        }
        setPlayActivityFeatureName("search");
        B4 b12 = this.f48842e;
        if (b12 != null && (exclusiveViewPoolEpoxyRecyclerView2 = b12.f69602b0) != null) {
            exclusiveViewPoolEpoxyRecyclerView2.setOverScrollMode(2);
        }
        B4 b13 = this.f48842e;
        if (b13 != null && (abstractC5997lc2 = b13.f69600Z) != null) {
            abstractC5997lc2.f72908Z.setOnClickListener(new com.apple.android.music.collection.mediaapi.viewmodel.k(this, 1, abstractC5997lc2));
        }
        boolean zIsTablet = isTablet();
        View view3 = b11.f30564d;
        if (!zIsTablet && (b10 = this.f48842e) != null && (abstractC5997lc = b10.f69600Z) != null && (view = abstractC5997lc.f30564d) != null && (exclusiveViewPoolEpoxyRecyclerView = b10.f69602b0) != null) {
            exclusiveViewPoolEpoxyRecyclerView.j(new com.apple.android.music.search.fragments.activityfragment.e(view, this));
        }
        return view3;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
        View view;
        AbstractC6082qc abstractC6082qc = this.f48841d;
        if (abstractC6082qc != null && (view = abstractC6082qc.f30564d) != null && view.isAttachedToWindow()) {
            ViewGroup viewGroup = this.rootView;
            AbstractC6082qc abstractC6082qc2 = this.f48841d;
            viewGroup.removeView(abstractC6082qc2 != null ? abstractC6082qc2.f30564d : null);
        }
        this.f48847k = null;
        this.f48841d = null;
        this.f48842e = null;
        super.onDestroyView();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onFragmentChange(boolean z10) {
        super.onFragmentChange(z10);
        if (z10) {
            w1();
        }
        x1();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPause() {
        super.onPause();
        v1().logDisplayDurationTimes();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onSVPlaylistSessionEvent(com.apple.android.medialibrary.playlist.events.f svPlaylistSessionEvent) {
        kotlin.jvm.internal.l.g(svPlaylistSessionEvent, "svPlaylistSessionEvent");
        toString();
        svPlaylistSessionEvent.toString();
        if (svPlaylistSessionEvent.f37813a == com.apple.android.medialibrary.playlist.events.f.a.DUPLICATES_DIALOG) {
            super.onSVPlaylistSessionEvent(svPlaylistSessionEvent);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(Bundle outState) {
        kotlin.jvm.internal.l.g(outState, "outState");
        super.onSaveInstanceState(outState);
        ActivityC2871t activity = getActivity();
        Boolean boolValueOf = activity != null ? Boolean.valueOf(activity.isChangingConfigurations()) : null;
        kotlin.jvm.internal.l.d(boolValueOf);
        outState.putBoolean("orientation_change", boolValueOf.booleanValue());
        CharSequence charSequence = this.f48847k;
        if (charSequence != null) {
            outState.putCharSequence("previous_search_query", charSequence);
        }
        this.f48847k = null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onSignInSuccessful() {
        s1();
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
        super.onStart();
        if (this.f48840c == null) {
            this.f48840c = new com.apple.android.music.metrics.d();
        }
        v1().setImpressionLogger(this.f48840c);
        x1();
        s1();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onSubscriptionStatusUpdateEvent(I7.b e10) {
        kotlin.jvm.internal.l.g(e10, "e");
        super.onSubscriptionStatusUpdateEvent(e10);
        s1();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView;
        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView2;
        StickyHeaderLinearLayoutManager stickyHeaderLinearLayoutManager;
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
        B4 b10 = this.f48842e;
        if (b10 != null && (exclusiveViewPoolEpoxyRecyclerView2 = b10.f69602b0) != null) {
            Context context = getContext();
            if (context != null) {
                stickyHeaderLinearLayoutManager = new StickyHeaderLinearLayoutManager(context);
                getMainViewModel().getLiveStatusBarHeight().observe(getViewLifecycleOwner(), new SearchLandingFragment$sam$androidx_lifecycle_Observer$0(new C3006g1(this, context, stickyHeaderLinearLayoutManager, 1)));
            } else {
                stickyHeaderLinearLayoutManager = null;
            }
            exclusiveViewPoolEpoxyRecyclerView2.setLayoutManager(stickyHeaderLinearLayoutManager);
        }
        B4 b11 = this.f48842e;
        if (b11 != null && (exclusiveViewPoolEpoxyRecyclerView = b11.f69602b0) != null) {
            exclusiveViewPoolEpoxyRecyclerView.setController(v1());
        }
        MutableLiveData<T0<ArrayList<MediaEntity>>> pageResponse = t1().getPageResponse();
        if (pageResponse != null) {
            pageResponse.observe(getViewLifecycleOwner(), new C3273d(this, 3));
        }
        w1();
        B4 b12 = this.f48842e;
        if (b12 != null) {
            View view2 = b12.f69600Z.f30564d;
            kotlin.jvm.internal.l.f(view2, "getRoot(...)");
            boolean zIsLaidOut = view2.isLaidOut();
            BlurView floatingSearchBarBlur = b12.f69601a0;
            if (!zIsLaidOut || view2.isLayoutRequested()) {
                view2.addOnLayoutChangeListener(new com.apple.android.music.search.fragments.activityfragment.c(b12));
            } else {
                kotlin.jvm.internal.l.f(floatingSearchBarBlur, "floatingSearchBarBlur");
                ViewGroup.LayoutParams layoutParams = floatingSearchBarBlur.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.setMarginStart(view2.getPaddingStart());
                marginLayoutParams.setMarginEnd(view2.getPaddingEnd());
                floatingSearchBarBlur.setLayoutParams(marginLayoutParams);
            }
            View decorView = requireActivity().getWindow().getDecorView();
            kotlin.jvm.internal.l.f(decorView, "getDecorView(...)");
            floatingSearchBarBlur.b(b12.f69598X).c().d(decorView.getBackground());
        }
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void reload() {
        showLoader(true);
        removeErrorPage();
        w1();
    }

    @Override // com.apple.android.music.common.fragment.C3464a, com.apple.android.music.library2.J
    public final void removeErrorPage() {
        AbstractC6082qc abstractC6082qc;
        super.removeErrorPage();
        ViewGroup viewGroup = this.rootView;
        if (viewGroup == null || (abstractC6082qc = this.f48841d) == null) {
            return;
        }
        viewGroup.removeView(abstractC6082qc != null ? abstractC6082qc.f30564d : null);
        B4 b10 = this.f48842e;
        if (b10 != null) {
            b10.o0(false);
        }
        this.rootView.requestLayout();
        this.f48841d = null;
    }

    public final void s1() {
        if (v1().getMSearchUpsell() == null || !A.b.g()) {
            return;
        }
        v1().setMSearchUpsell(null);
        showLoader(true, false);
        w1();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a
    public final void scrollToTop() {
        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView;
        B4 b10 = this.f48842e;
        if (b10 != null && (exclusiveViewPoolEpoxyRecyclerView = b10.f69602b0) != null) {
            exclusiveViewPoolEpoxyRecyclerView.u0(0);
        }
        View view = getView();
        if (view != null) {
            view.postDelayed(new androidx.room.C(this, 2), 50L);
        }
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void showLoader(boolean z10) {
        AbstractC6082qc abstractC6082qc;
        View view;
        AbstractC6082qc abstractC6082qc2;
        AbstractC5997lc abstractC5997lc;
        CustomTextView customTextView;
        AbstractC6082qc abstractC6082qc3;
        AbstractC5997lc abstractC5997lc2;
        CustomSearchView customSearchView;
        AbstractC6082qc abstractC6082qc4;
        AbstractC5997lc abstractC5997lc3;
        v1().getItemCount();
        if (this.f48838a || !z10 || v1().getItemCount() <= 0) {
            this.f48838a = false;
            super.showLoader(z10);
            if (z10 && v1().getItemCount() == 0) {
                B4 b10 = this.f48842e;
                if (b10 == null) {
                    return;
                }
                AbstractC6082qc abstractC6082qc5 = b10.f69604d0;
                abstractC6082qc5.f73301Y.f72911c0.setVisibility(0);
                AbstractC5997lc abstractC5997lc4 = abstractC6082qc5.f73301Y;
                abstractC5997lc4.f72908Z.setVisibility(0);
                boolean z11 = M0.b() == 0;
                String string = z11 ? getString(R.string.search_hint_complete) : getString(R.string.search_your_library);
                kotlin.jvm.internal.l.d(string);
                String string2 = z11 ? getString(R.string.ax_search_view_apple_store_search_content_description) : getString(R.string.ax_search_view_your_library_search_content_description);
                kotlin.jvm.internal.l.d(string2);
                Objects.toString(abstractC5997lc4.f72911c0);
                abstractC5997lc4.f72911c0.setQueryHint(string);
                abstractC5997lc4.f72908Z.setContentDescription(string2);
                abstractC5997lc4.f72911c0.setIconifiedByDefault(false);
                abstractC5997lc4.f72908Z.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.search.fragments.activityfragment.b
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        com.apple.android.music.search.d dVar = SearchLandingFragment.l;
                        SearchLandingFragment searchLandingFragment = this.f48858a;
                        ((SearchViewModel) searchLandingFragment.f48839b.getValue()).setShowSearchKeyboardAutomatically(Boolean.TRUE);
                        M9.p.p(M.g(searchLandingFragment), R.id.recently_search_fragment, null, null, null, 14);
                    }
                });
                return;
            }
            B4 b11 = this.f48842e;
            Objects.toString((b11 == null || (abstractC6082qc4 = b11.f69604d0) == null || (abstractC5997lc3 = abstractC6082qc4.f73301Y) == null) ? null : abstractC5997lc3.f72911c0);
            B4 b12 = this.f48842e;
            if (b12 != null && (abstractC6082qc3 = b12.f69604d0) != null && (abstractC5997lc2 = abstractC6082qc3.f73301Y) != null && (customSearchView = abstractC5997lc2.f72911c0) != null) {
                customSearchView.setVisibility(8);
            }
            B4 b13 = this.f48842e;
            if (b13 != null && (abstractC6082qc2 = b13.f69604d0) != null && (abstractC5997lc = abstractC6082qc2.f73301Y) != null && (customTextView = abstractC5997lc.f72908Z) != null) {
                customTextView.setVisibility(8);
            }
            B4 b14 = this.f48842e;
            if (b14 == null || (abstractC6082qc = b14.f69604d0) == null || (view = abstractC6082qc.f30564d) == null) {
                return;
            }
            view.setVisibility(8);
        }
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void showNetworkErrorPage() {
        super.showNetworkErrorPage();
        this.f48841d = u1();
        this.rootView.requestLayout();
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void showResponseErrorPage() {
        super.showResponseErrorPage();
        this.f48841d = u1();
        this.rootView.requestLayout();
    }

    public final SearchLandingViewModel t1() {
        return (SearchLandingViewModel) this.f48845h.getValue();
    }

    public final AbstractC6082qc u1() {
        B4 b10 = this.f48842e;
        if (b10 != null) {
            b10.o0(true);
        }
        ViewDataBinding viewDataBindingD = androidx.databinding.g.d(LayoutInflater.from(getContext()), R.layout.search_offline_layout, this.rootView, true, androidx.databinding.g.f30585b);
        AbstractC6082qc abstractC6082qc = (AbstractC6082qc) viewDataBindingD;
        abstractC6082qc.g0(getViewLifecycleOwner());
        abstractC6082qc.q0(getMainViewModel().getLiveStatusBarHeight());
        abstractC6082qc.p0(isTablet());
        abstractC6082qc.o0(isTablet() ? f1.d(getContext()) : 0.0f);
        Context context = getContext();
        String string = context != null ? context.getString(R.string.search_your_library) : null;
        AbstractC5997lc abstractC5997lc = abstractC6082qc.f73301Y;
        abstractC5997lc.f72911c0.setQueryHint(string);
        abstractC5997lc.f72911c0.setIconifiedByDefault(false);
        CustomTextView customTextView = abstractC5997lc.f72908Z;
        customTextView.setVisibility(0);
        customTextView.setContentDescription(getString(R.string.ax_search_view_your_library_search_content_description));
        customTextView.setOnClickListener(new p009a7.f(this, 2));
        kotlin.jvm.internal.l.f(viewDataBindingD, "apply(...)");
        return (AbstractC6082qc) viewDataBindingD;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.P0
    public final boolean useWidescreenLayout() {
        float f10 = f1.g().widthPixels;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return f1.c(f10, AppleMusicApplication.a.a()) > 700.0f;
    }

    public final SearchLandingEpoxyController v1() {
        return (SearchLandingEpoxyController) this.f48844g.getValue();
    }

    public final void w1() {
        BagConfig bagConfigB = C1151a.b();
        if (bagConfigB == null && !canLoadContent()) {
            showLoader(false);
            showNetworkErrorPage();
            return;
        }
        showLoader(true);
        if (bagConfigB != null) {
            t1().getLandingSearchItems();
            return;
        }
        ConfigurationStore configurationStoreD = v.e().d();
        C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        ConfigurationStore.awaitBagConfigWithTimeout$default(configurationStoreD, E.a.g(viewLifecycleOwner), new C2431e(this, 6), new Q9.p(this, 2), 0L, 8, null);
    }

    public final void x1() {
        if (v1().getMSearchUpsell() == null || getRecyclerView() == null) {
            return;
        }
        RecyclerView recyclerView = getRecyclerView();
        RecyclerView.n layoutManager = recyclerView != null ? recyclerView.getLayoutManager() : null;
        kotlin.jvm.internal.l.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        if (((LinearLayoutManager) layoutManager).e1() <= 2) {
            v1().logSearchUpsellImpressions(v1().getMSearchUpsell());
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void dismissKeyboard() {
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final I0.b getCallback() {
        return this;
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void refreshAdapter(int i10) {
    }
}
