package com.apple.android.music.search.fragments.activityfragment;

import ai.C8535l;
import ai.C8543t;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p555ui.platform.ComposeView;
import androidx.databinding.C8878g;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.room.RunnableC9460C;
import com.airbnb.epoxy.stickyheader.StickyHeaderLinearLayoutManager;
import com.apple.android.medialibrary.playlist.events.C10512f;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.C10967d;
import com.apple.android.music.collection.mediaapi.viewmodel.ViewOnClickListenerC11157k;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.C11507I0;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView;
import com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.C11934a;
import com.apple.android.music.common.views.CustomSearchView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.figarometrics.events.SearchEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.metrics.C13333d;
import com.apple.android.music.search.C14660d;
import com.apple.android.music.search.SearchViewModel;
import com.apple.android.music.search2.SearchLandingEpoxyController;
import com.apple.android.music.search2.SearchLandingViewModel;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.storeapi.stores.ConfigurationStore;
import com.apple.android.music.utils.C15557f1;
import eightbitlab.com.blurview.BlurView;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p032Ba.C0326l0;
import p064Ck.C0693h0;
import p067D1.C0767v;
import p087E.C0911a;
import p089E1.C0953M;
import p114F5.C1288j;
import p150H.C1787a;
import p151H0.C1852h;
import p151H0.C1853i;
import p170I.C2147s0;
import p178I7.C2315b;
import p212K.C2971P;
import p262M9.C3671p;
import p282N8.C3932d;
import p282N8.InterfaceC3946r;
import p345Q9.C4772p;
import p368Rb.C5062h;
import p389Sb.C6166w1;
import p424U5.C6644e;
import p546a7.ViewOnClickListenerC8433f;
import p558b0.C9682g1;
import p568bc.C9920e;
import p669h8.C18884a;
import p694ic.C19138b;
import p712ja.C19390M0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p808p1.InterfaceC21454i1;
import p829q8.AbstractC21891B4;
import p829q8.AbstractC22521lc;
import p829q8.AbstractC22606qc;
import p865s3.AbstractC23015a;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;", "Lcom/apple/android/music/common/BaseActivityFragment;", "LN8/r;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SearchLandingFragment extends BaseActivityFragment implements InterfaceC3946r {

    /* JADX INFO: renamed from: l */
    public static final C14660d f50202l;

    /* JADX INFO: renamed from: a */
    public boolean f50203a;

    /* JADX INFO: renamed from: b */
    public final C9163d0 f50204b;

    /* JADX INFO: renamed from: c */
    public C13333d f50205c;

    /* JADX INFO: renamed from: d */
    public AbstractC22606qc f50206d;

    /* JADX INFO: renamed from: e */
    public AbstractC21891B4 f50207e;

    /* JADX INFO: renamed from: f */
    public final C8543t f50208f;

    /* JADX INFO: renamed from: g */
    public final C8543t f50209g;

    /* JADX INFO: renamed from: h */
    public final C9163d0 f50210h;

    /* JADX INFO: renamed from: j */
    public final C8543t f50211j;

    /* JADX INFO: renamed from: k */
    public CharSequence f50212k;

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C14663a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f50213a;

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
                iArr[EnumC11592U0.NETWORK_FAIL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC11592U0.FAIL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f50213a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14664b implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC21891B4 f50214a;

        public C14664b(AbstractC21891B4 abstractC21891B4) {
            this.f50214a = abstractC21891B4;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C9920e.m14195b(false, C1853i.m3073c(1479450297, true, new C14674d(this.f50214a), interfaceC25604n2), interfaceC25604n2, 48, 1);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14665c extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C14665c() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return SearchLandingFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14666d extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C14666d() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return SearchLandingFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14667e extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C14667e() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return SearchLandingFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14668f extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C14667e f50218a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14668f(C14667e c14667e) {
            super(0);
            this.f50218a = c14667e;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f50218a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14669g extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f50219a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14669g(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50219a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f50219a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14670h extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f50220a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14670h(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50220a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f50220a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    static {
        SearchEvent.ActionType actionType = SearchEvent.ActionType.hint;
        f50202l = new C14660d();
    }

    public SearchLandingFragment() {
        C1288j c1288j = new C1288j(this, 5);
        C19966H c19966h = C19965G.f64588a;
        this.f50204b = C9009a0.m12306a(this, c19966h.mo26494b(SearchViewModel.class), new C14665c(), new C14666d(), c1288j);
        int i10 = 5;
        this.f50208f = C8535l.m11031b(new C6166w1(this, i10));
        this.f50209g = C8535l.m11031b(new C2147s0(this, i10));
        C0693h0 c0693h0 = new C0693h0(this, 7);
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C14668f(new C14667e()));
        this.f50210h = C9009a0.m12306a(this, c19966h.mo26494b(SearchLandingViewModel.class), new C14669g(interfaceC8534kM11030a), new C14670h(interfaceC8534kM11030a), c0693h0);
        this.f50211j = C8535l.m11031b(new C5062h(2));
    }

    /* JADX INFO: renamed from: r1 */
    public static C19138b m18875r1(SearchLandingFragment searchLandingFragment) {
        return new C19138b(searchLandingFragment.metricsPageRenderEvent);
    }

    @Override // p282N8.InterfaceC3946r
    /* JADX INFO: renamed from: F0 */
    public final String getF46312X() {
        return m18877t1().getDataSetId();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean adapterAllowsExternalRefresh() {
        return false;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    /* JADX INFO: renamed from: getMetricImpressionLogger */
    public final C3932d getF27290a() {
        return this.f50205c;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPage() {
        return "Search_SearchLanding";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageContext() {
        return "Search";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageId() {
        return "SearchLanding";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageType() {
        return "Search";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageUrl() {
        return m18877t1().getMainDataMetricsPageUrl();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
        return R.menu.app_bar_main;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p669h8.InterfaceC18885b
    public final RecyclerView getRecyclerView() {
        AbstractC21891B4 abstractC21891B4 = this.f50207e;
        if (abstractC21891B4 != null) {
            return abstractC21891B4.f71310b0;
        }
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p669h8.InterfaceC18885b
    public final List<C18884a> getTitleScrollListenerViewBundles() {
        return (List) this.f50211j.getValue();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final boolean isMetricImpressionEnabled() {
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean logPageEvent(String str) {
        setPageReadyForMetric(true);
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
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

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        AbstractC21891B4 abstractC21891B4;
        AbstractC22521lc abstractC22521lc;
        View view;
        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView;
        AbstractC22521lc abstractC22521lc2;
        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView2;
        C19981l.m26525g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        AbstractC21891B4 abstractC21891B5 = (AbstractC21891B4) C8878g.m11715d(inflater, R.layout.fragment_landing_search, viewGroup, false, C8878g.f31039b);
        abstractC21891B5.mo11685g0(getViewLifecycleOwner());
        abstractC21891B5.mo28578p0(getMainViewModel().getLiveStatusBarHeight());
        if (isTablet()) {
            View view2 = abstractC21891B5.f71314f0.f31017d;
            C19981l.m26524f(view2, "getRoot(...)");
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            layoutParams.height = C15557f1.m19400d(requireContext());
            view2.setLayoutParams(layoutParams);
        }
        AbstractC9138H<C0326l0> floatingElementColorScheme = getFloatingElementsViewModel().getFloatingElementColorScheme();
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        AbstractC22521lc abstractC22521lc3 = abstractC21891B5.f71308Z;
        floatingElementColorScheme.observe(viewLifecycleOwner, new SearchLandingFragment$sam$androidx_lifecycle_Observer$0(new C2971P(abstractC22521lc3, 7)));
        abstractC22521lc3.f74619c0.setIconifiedByDefault(false);
        boolean z10 = C19390M0.m25704b() == 0;
        abstractC22521lc3.f74619c0.setQueryHint(z10 ? getString(R.string.search_hint_complete) : getString(R.string.search_your_library));
        String string = z10 ? getString(R.string.ax_search_view_apple_store_search_content_description) : getString(R.string.ax_search_view_your_library_search_content_description);
        CustomTextView customTextView = abstractC22521lc3.f74616Z;
        customTextView.setContentDescription(string);
        customTextView.setVisibility(0);
        InterfaceC21454i1.c cVar = InterfaceC21454i1.c.f69620a;
        ComposeView composeView = abstractC21891B5.f71307Y;
        composeView.setViewCompositionStrategy(cVar);
        composeView.setContent(new C1852h(505163943, new C14664b(abstractC21891B5), true));
        ExclusiveViewPoolEpoxyRecyclerView landingSearchRecycler = abstractC21891B5.f71310b0;
        C19981l.m26524f(landingSearchRecycler, "landingSearchRecycler");
        InterfaceC9131C viewLifecycleOwner2 = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C11934a.m16097d(landingSearchRecycler, viewLifecycleOwner2, getFloatingElementsViewModel().getContainerBottomGradientOverlayColor(), false);
        this.f50207e = abstractC21891B5;
        if (getArguments() != null) {
            isAddMusicMode();
        }
        setPlayActivityFeatureName("search");
        AbstractC21891B4 abstractC21891B6 = this.f50207e;
        if (abstractC21891B6 != null && (exclusiveViewPoolEpoxyRecyclerView2 = abstractC21891B6.f71310b0) != null) {
            exclusiveViewPoolEpoxyRecyclerView2.setOverScrollMode(2);
        }
        AbstractC21891B4 abstractC21891B7 = this.f50207e;
        if (abstractC21891B7 != null && (abstractC22521lc2 = abstractC21891B7.f71308Z) != null) {
            abstractC22521lc2.f74616Z.setOnClickListener(new ViewOnClickListenerC11157k(this, 1, abstractC22521lc2));
        }
        boolean zIsTablet = isTablet();
        View view3 = abstractC21891B5.f31017d;
        if (!zIsTablet && (abstractC21891B4 = this.f50207e) != null && (abstractC22521lc = abstractC21891B4.f71308Z) != null && (view = abstractC22521lc.f31017d) != null && (exclusiveViewPoolEpoxyRecyclerView = abstractC21891B4.f71310b0) != null) {
            exclusiveViewPoolEpoxyRecyclerView.m13478j(new C14675e(view, this));
        }
        return view3;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroyView() {
        View view;
        AbstractC22606qc abstractC22606qc = this.f50206d;
        if (abstractC22606qc != null && (view = abstractC22606qc.f31017d) != null && view.isAttachedToWindow()) {
            ViewGroup viewGroup = this.rootView;
            AbstractC22606qc abstractC22606qc2 = this.f50206d;
            viewGroup.removeView(abstractC22606qc2 != null ? abstractC22606qc2.f31017d : null);
        }
        this.f50212k = null;
        this.f50206d = null;
        this.f50207e = null;
        super.onDestroyView();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onFragmentChange(boolean z10) {
        super.onFragmentChange(z10);
        if (z10) {
            m18880w1();
        }
        m18881x1();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onPause() {
        super.onPause();
        m18879v1().logDisplayDurationTimes();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onSVPlaylistSessionEvent(C10512f svPlaylistSessionEvent) {
        C19981l.m26525g(svPlaylistSessionEvent, "svPlaylistSessionEvent");
        toString();
        svPlaylistSessionEvent.toString();
        if (svPlaylistSessionEvent.f38408a == C10512f.a.DUPLICATES_DIALOG) {
            super.onSVPlaylistSessionEvent(svPlaylistSessionEvent);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onSaveInstanceState(Bundle outState) {
        C19981l.m26525g(outState, "outState");
        super.onSaveInstanceState(outState);
        ActivityC9033t activity = getActivity();
        Boolean boolValueOf = activity != null ? Boolean.valueOf(activity.isChangingConfigurations()) : null;
        C19981l.m26522d(boolValueOf);
        outState.putBoolean("orientation_change", boolValueOf.booleanValue());
        CharSequence charSequence = this.f50212k;
        if (charSequence != null) {
            outState.putCharSequence("previous_search_query", charSequence);
        }
        this.f50212k = null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onSignInSuccessful() {
        m18876s1();
    }

    @Override // com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStart() {
        super.onStart();
        if (this.f50205c == null) {
            this.f50205c = new C13333d();
        }
        m18879v1().setImpressionLogger(this.f50205c);
        m18881x1();
        m18876s1();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onSubscriptionStatusUpdateEvent(C2315b e10) {
        C19981l.m26525g(e10, "e");
        super.onSubscriptionStatusUpdateEvent(e10);
        m18876s1();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView;
        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView2;
        StickyHeaderLinearLayoutManager stickyHeaderLinearLayoutManager;
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        AbstractC21891B4 abstractC21891B4 = this.f50207e;
        if (abstractC21891B4 != null && (exclusiveViewPoolEpoxyRecyclerView2 = abstractC21891B4.f71310b0) != null) {
            Context context = getContext();
            if (context != null) {
                stickyHeaderLinearLayoutManager = new StickyHeaderLinearLayoutManager(context);
                getMainViewModel().getLiveStatusBarHeight().observe(getViewLifecycleOwner(), new SearchLandingFragment$sam$androidx_lifecycle_Observer$0(new C9682g1(this, context, stickyHeaderLinearLayoutManager, 1)));
            } else {
                stickyHeaderLinearLayoutManager = null;
            }
            exclusiveViewPoolEpoxyRecyclerView2.setLayoutManager(stickyHeaderLinearLayoutManager);
        }
        AbstractC21891B4 abstractC21891B5 = this.f50207e;
        if (abstractC21891B5 != null && (exclusiveViewPoolEpoxyRecyclerView = abstractC21891B5.f71310b0) != null) {
            exclusiveViewPoolEpoxyRecyclerView.setController(m18879v1());
        }
        MutableLiveData<C11590T0<ArrayList<MediaEntity>>> pageResponse = m18877t1().getPageResponse();
        if (pageResponse != null) {
            pageResponse.observe(getViewLifecycleOwner(), new C10967d(this, 3));
        }
        m18880w1();
        AbstractC21891B4 abstractC21891B6 = this.f50207e;
        if (abstractC21891B6 != null) {
            View view2 = abstractC21891B6.f71308Z.f31017d;
            C19981l.m26524f(view2, "getRoot(...)");
            boolean zIsLaidOut = view2.isLaidOut();
            BlurView floatingSearchBarBlur = abstractC21891B6.f71309a0;
            if (!zIsLaidOut || view2.isLayoutRequested()) {
                view2.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC14673c(abstractC21891B6));
            } else {
                C19981l.m26524f(floatingSearchBarBlur, "floatingSearchBarBlur");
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
            C19981l.m26524f(decorView, "getDecorView(...)");
            floatingSearchBarBlur.m24335b(abstractC21891B6.f71306X).mo3102c().mo3103d(decorView.getBackground());
        }
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void reload() {
        showLoader(true);
        removeErrorPage();
        m18880w1();
    }

    @Override // com.apple.android.music.common.fragment.C11883a, com.apple.android.music.library2.InterfaceC12784J
    public final void removeErrorPage() {
        AbstractC22606qc abstractC22606qc;
        super.removeErrorPage();
        ViewGroup viewGroup = this.rootView;
        if (viewGroup == null || (abstractC22606qc = this.f50206d) == null) {
            return;
        }
        viewGroup.removeView(abstractC22606qc != null ? abstractC22606qc.f31017d : null);
        AbstractC21891B4 abstractC21891B4 = this.f50207e;
        if (abstractC21891B4 != null) {
            abstractC21891B4.mo28577o0(false);
        }
        this.rootView.requestLayout();
        this.f50206d = null;
    }

    /* JADX INFO: renamed from: s1 */
    public final void m18876s1() {
        if (m18879v1().getMSearchUpsell() == null || !C0001b.m7g()) {
            return;
        }
        m18879v1().setMSearchUpsell(null);
        showLoader(true, false);
        m18880w1();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a
    public final void scrollToTop() {
        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView;
        AbstractC21891B4 abstractC21891B4 = this.f50207e;
        if (abstractC21891B4 != null && (exclusiveViewPoolEpoxyRecyclerView = abstractC21891B4.f71310b0) != null) {
            exclusiveViewPoolEpoxyRecyclerView.m13499u0(0);
        }
        View view = getView();
        if (view != null) {
            view.postDelayed(new RunnableC9460C(this, 2), 50L);
        }
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void showLoader(boolean z10) {
        AbstractC22606qc abstractC22606qc;
        View view;
        AbstractC22606qc abstractC22606qc2;
        AbstractC22521lc abstractC22521lc;
        CustomTextView customTextView;
        AbstractC22606qc abstractC22606qc3;
        AbstractC22521lc abstractC22521lc2;
        CustomSearchView customSearchView;
        AbstractC22606qc abstractC22606qc4;
        AbstractC22521lc abstractC22521lc3;
        m18879v1().getItemCount();
        if (this.f50203a || !z10 || m18879v1().getItemCount() <= 0) {
            this.f50203a = false;
            super.showLoader(z10);
            if (z10 && m18879v1().getItemCount() == 0) {
                AbstractC21891B4 abstractC21891B4 = this.f50207e;
                if (abstractC21891B4 == null) {
                    return;
                }
                AbstractC22606qc abstractC22606qc5 = abstractC21891B4.f71312d0;
                abstractC22606qc5.f75009Y.f74619c0.setVisibility(0);
                AbstractC22521lc abstractC22521lc4 = abstractC22606qc5.f75009Y;
                abstractC22521lc4.f74616Z.setVisibility(0);
                boolean z11 = C19390M0.m25704b() == 0;
                String string = z11 ? getString(R.string.search_hint_complete) : getString(R.string.search_your_library);
                C19981l.m26522d(string);
                String string2 = z11 ? getString(R.string.ax_search_view_apple_store_search_content_description) : getString(R.string.ax_search_view_your_library_search_content_description);
                C19981l.m26522d(string2);
                Objects.toString(abstractC22521lc4.f74619c0);
                abstractC22521lc4.f74619c0.setQueryHint(string);
                abstractC22521lc4.f74616Z.setContentDescription(string2);
                abstractC22521lc4.f74619c0.setIconifiedByDefault(false);
                abstractC22521lc4.f74616Z.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.search.fragments.activityfragment.b
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        C14660d c14660d = SearchLandingFragment.f50202l;
                        SearchLandingFragment searchLandingFragment = this.f50223a;
                        ((SearchViewModel) searchLandingFragment.f50204b.getValue()).setShowSearchKeyboardAutomatically(Boolean.TRUE);
                        C3671p.m5699p(C0953M.m1666g(searchLandingFragment), R.id.recently_search_fragment, null, null, null, 14);
                    }
                });
                return;
            }
            AbstractC21891B4 abstractC21891B5 = this.f50207e;
            Objects.toString((abstractC21891B5 == null || (abstractC22606qc4 = abstractC21891B5.f71312d0) == null || (abstractC22521lc3 = abstractC22606qc4.f75009Y) == null) ? null : abstractC22521lc3.f74619c0);
            AbstractC21891B4 abstractC21891B6 = this.f50207e;
            if (abstractC21891B6 != null && (abstractC22606qc3 = abstractC21891B6.f71312d0) != null && (abstractC22521lc2 = abstractC22606qc3.f75009Y) != null && (customSearchView = abstractC22521lc2.f74619c0) != null) {
                customSearchView.setVisibility(8);
            }
            AbstractC21891B4 abstractC21891B7 = this.f50207e;
            if (abstractC21891B7 != null && (abstractC22606qc2 = abstractC21891B7.f71312d0) != null && (abstractC22521lc = abstractC22606qc2.f75009Y) != null && (customTextView = abstractC22521lc.f74616Z) != null) {
                customTextView.setVisibility(8);
            }
            AbstractC21891B4 abstractC21891B8 = this.f50207e;
            if (abstractC21891B8 == null || (abstractC22606qc = abstractC21891B8.f71312d0) == null || (view = abstractC22606qc.f31017d) == null) {
                return;
            }
            view.setVisibility(8);
        }
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void showNetworkErrorPage() {
        super.showNetworkErrorPage();
        this.f50206d = m18878u1();
        this.rootView.requestLayout();
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void showResponseErrorPage() {
        super.showResponseErrorPage();
        this.f50206d = m18878u1();
        this.rootView.requestLayout();
    }

    /* JADX INFO: renamed from: t1 */
    public final SearchLandingViewModel m18877t1() {
        return (SearchLandingViewModel) this.f50210h.getValue();
    }

    /* JADX INFO: renamed from: u1 */
    public final AbstractC22606qc m18878u1() {
        AbstractC21891B4 abstractC21891B4 = this.f50207e;
        if (abstractC21891B4 != null) {
            abstractC21891B4.mo28577o0(true);
        }
        ViewDataBinding viewDataBindingM11715d = C8878g.m11715d(LayoutInflater.from(getContext()), R.layout.search_offline_layout, this.rootView, true, C8878g.f31039b);
        AbstractC22606qc abstractC22606qc = (AbstractC22606qc) viewDataBindingM11715d;
        abstractC22606qc.mo11685g0(getViewLifecycleOwner());
        abstractC22606qc.mo29031q0(getMainViewModel().getLiveStatusBarHeight());
        abstractC22606qc.mo29030p0(isTablet());
        abstractC22606qc.mo29029o0(isTablet() ? C15557f1.m19400d(getContext()) : 0.0f);
        Context context = getContext();
        String string = context != null ? context.getString(R.string.search_your_library) : null;
        AbstractC22521lc abstractC22521lc = abstractC22606qc.f75009Y;
        abstractC22521lc.f74619c0.setQueryHint(string);
        abstractC22521lc.f74619c0.setIconifiedByDefault(false);
        CustomTextView customTextView = abstractC22521lc.f74616Z;
        customTextView.setVisibility(0);
        customTextView.setContentDescription(getString(R.string.ax_search_view_your_library_search_content_description));
        customTextView.setOnClickListener(new ViewOnClickListenerC8433f(this, 2));
        C19981l.m26524f(viewDataBindingM11715d, "apply(...)");
        return (AbstractC22606qc) viewDataBindingM11715d;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.InterfaceC11560P0
    public final boolean useWidescreenLayout() {
        float f10 = C15557f1.m19403g().widthPixels;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return C15557f1.m19399c(f10, AppleMusicApplication.C10541a.m15193a()) > 700.0f;
    }

    /* JADX INFO: renamed from: v1 */
    public final SearchLandingEpoxyController m18879v1() {
        return (SearchLandingEpoxyController) this.f50209g.getValue();
    }

    /* JADX INFO: renamed from: w1 */
    public final void m18880w1() {
        BagConfig bagConfigM3016b = C1787a.m3016b();
        if (bagConfigM3016b == null && !canLoadContent()) {
            showLoader(false);
            showNetworkErrorPage();
            return;
        }
        showLoader(true);
        if (bagConfigM3016b != null) {
            m18877t1().getLandingSearchItems();
            return;
        }
        ConfigurationStore configurationStoreM26792d = C0767v.m1394e().m26792d();
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        ConfigurationStore.awaitBagConfigWithTimeout$default(configurationStoreM26792d, C0911a.m1575g(viewLifecycleOwner), new C6644e(this, 6), new C4772p(this, 2), 0L, 8, null);
    }

    /* JADX INFO: renamed from: x1 */
    public final void m18881x1() {
        if (m18879v1().getMSearchUpsell() == null || getRecyclerView() == null) {
            return;
        }
        RecyclerView recyclerView = getRecyclerView();
        RecyclerView.AbstractC9413n layoutManager = recyclerView != null ? recyclerView.getLayoutManager() : null;
        C19981l.m26523e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        if (((LinearLayoutManager) layoutManager).m13398e1() <= 2) {
            m18879v1().logSearchUpsellImpressions(m18879v1().getMSearchUpsell());
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void dismissKeyboard() {
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p669h8.InterfaceC18885b
    public final C11507I0.b getCallback() {
        return this;
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void refreshAdapter(int i10) {
    }
}
