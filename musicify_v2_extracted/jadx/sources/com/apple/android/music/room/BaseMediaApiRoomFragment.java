package com.apple.android.music.room;

import Ba.W;
import Gj.A;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.a0;
import androidx.lifecycle.C;
import androidx.lifecycle.C2916n;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.Typed2EpoxyController;
import com.airbnb.epoxy.r;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.collection.mediaapi.fragment.c2;
import com.apple.android.music.collection.mediaapi.fragment.d2;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.F0;
import com.apple.android.music.common.U0;
import com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView;
import com.apple.android.music.common.v0;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.Recommendation;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.player.C3890e;
import com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel;
import com.apple.android.music.utils.C4175t0;
import com.apple.android.music.utils.f1;
import com.apple.android.music.viewmodel.SocialBadgingViewModel;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import p308oi.p;
import p312p1.i1;
import p338q8.AbstractC6023n4;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/apple/android/music/room/BaseMediaApiRoomFragment;", "T", "Lcom/airbnb/epoxy/r;", "U", "Lcom/apple/android/music/common/BaseActivityFragment;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BaseMediaApiRoomFragment<T, U extends r> extends BaseActivityFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f48552f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f48553a = a0.a(this, G.f62970a.b(SocialBadgingViewModel.class), new e(), new f(), new g());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AbstractC6023n4 f48554b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public U f48555c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Integer f48556d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f48557e;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f48558a;

        static {
            int[] iArr = new int[U0.values().length];
            try {
                iArr[U0.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[U0.NETWORK_FAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[U0.FAIL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[U0.FAIL_RETRY_SUGGESTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f48558a = iArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ BaseMediaApiRoomFragment<T, U> f48559a;

        public b(BaseMediaApiRoomFragment<T, U> baseMediaApiRoomFragment) {
            this.f48559a = baseMediaApiRoomFragment;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                p036bc.e.b(false, H0.i.c(-1568996815, true, new com.apple.android.music.room.a(this.f48559a), interfaceC6988n2), interfaceC6988n2, 48, 1);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends F0 {
        public final /* synthetic */ BaseMediaApiRoomFragment<T, U> l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i10, BaseMediaApiRoomFragment<T, U> baseMediaApiRoomFragment, int i11, int i12, int i13) {
            super(i10, i11, i12, i13);
            this.l = baseMediaApiRoomFragment;
        }

        @Override // com.apple.android.music.common.F0, androidx.recyclerview.widget.RecyclerView.m
        public final void f(Rect outRect, View view, RecyclerView parent, RecyclerView.z state) {
            kotlin.jvm.internal.l.g(outRect, "outRect");
            kotlin.jvm.internal.l.g(view, "view");
            kotlin.jvm.internal.l.g(parent, "parent");
            kotlin.jvm.internal.l.g(state, "state");
            super.f(outRect, view, parent, state);
            BaseMediaApiRoomFragment<T, U> baseMediaApiRoomFragment = this.l;
            baseMediaApiRoomFragment.getRecyclerView();
            int iM = RecyclerView.M(view);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            kotlin.jvm.internal.l.e(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager.LayoutParams");
            GridLayoutManager.b bVar = (GridLayoutManager.b) layoutParams;
            if (baseMediaApiRoomFragment.y1()) {
                iM--;
            }
            if (iM == bVar.f33065e) {
                outRect.top = view.getResources().getDimensionPixelSize(R.dimen.middleMargin);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends F0 {
        public final /* synthetic */ BaseMediaApiRoomFragment<T, U> l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i10, BaseMediaApiRoomFragment<T, U> baseMediaApiRoomFragment, int i11, int i12, int i13) {
            super(i10, i11, i12, i13);
            this.l = baseMediaApiRoomFragment;
        }

        @Override // com.apple.android.music.common.F0, androidx.recyclerview.widget.RecyclerView.m
        public final void f(Rect outRect, View view, RecyclerView parent, RecyclerView.z state) {
            kotlin.jvm.internal.l.g(outRect, "outRect");
            kotlin.jvm.internal.l.g(view, "view");
            kotlin.jvm.internal.l.g(parent, "parent");
            kotlin.jvm.internal.l.g(state, "state");
            super.f(outRect, view, parent, state);
            BaseMediaApiRoomFragment<T, U> baseMediaApiRoomFragment = this.l;
            baseMediaApiRoomFragment.getRecyclerView();
            int iM = RecyclerView.M(view);
            if (baseMediaApiRoomFragment.y1()) {
                iM--;
            }
            if (iM == 0) {
                outRect.top = view.getResources().getDimensionPixelSize(R.dimen.middleMargin);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<f0> {
        public e() {
            super(0);
        }

        @Override // p308oi.a
        public final f0 invoke() {
            return BaseMediaApiRoomFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public f() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return BaseMediaApiRoomFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {
        public g() {
            super(0);
        }

        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory = BaseMediaApiRoomFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    public boolean A1() {
        Integer num = this.f48556d;
        return num != null && num.intValue() == 1;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean adapterAllowsExternalRefresh() {
        return false;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageType() {
        return "SeeAll";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final RecyclerView getRecyclerView() {
        AbstractC6023n4 abstractC6023n4 = this.f48554b;
        if (abstractC6023n4 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        ExclusiveViewPoolEpoxyRecyclerView roomEpoxyRecycler = abstractC6023n4.f73038a0;
        kotlin.jvm.internal.l.f(roomEpoxyRecycler, "roomEpoxyRecycler");
        return roomEpoxyRecycler;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final boolean isMetricImpressionEnabled() {
        return true;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (bundle == null || !bundle.containsKey("saved_state_view_holders")) {
            u1().onRestoreInstanceState(this.f48555c);
            return;
        }
        U u9 = this.f48555c;
        if (u9 != null) {
            u9.onRestoreInstanceState(bundle);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onAttach(Context context) {
        kotlin.jvm.internal.l.g(context, "context");
        super.onAttach(context);
        t1().reload(true);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        String string;
        BaseMediaApiRoomFragment<T, U> baseMediaApiRoomFragment;
        Bundle arguments;
        kotlin.jvm.internal.l.g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        pushPlayActivityFeatureName(EditorialElement.Relationship.ROOM);
        boolean z10 = isAddMusicMode() && (arguments = getArguments()) != null && DialogHostFragmentKt.c(arguments);
        AbstractC6023n4 abstractC6023n4 = (AbstractC6023n4) androidx.databinding.g.d(inflater, R.layout.fragment_base_media_api_room, viewGroup, false, androidx.databinding.g.f30585b);
        this.f48554b = abstractC6023n4;
        if (abstractC6023n4 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        ComposeView composeView = abstractC6023n4.f73037Z;
        if (z10) {
            kotlin.jvm.internal.l.d(composeView);
            composeView.setVisibility(8);
        } else {
            composeView.setViewCompositionStrategy(i1.c.f67935a);
            composeView.setContent(new H0.h(1739647491, new b(this), true));
        }
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string = arguments2.getString("titleOfPage")) == null || z10) {
            string = null;
        }
        this.f48557e = string;
        U u9 = (U) r1(string);
        AbstractC6023n4 abstractC6023n5 = this.f48554b;
        if (abstractC6023n5 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        abstractC6023n5.f73038a0.setController(u9);
        this.f48555c = u9;
        int iW1 = w1();
        if (iW1 > 1) {
            U u10 = this.f48555c;
            if (u10 != null) {
                u10.setSpanCount(iW1);
            }
            getActivity();
            GridLayoutManager gridLayoutManager = new GridLayoutManager(iW1);
            U u11 = this.f48555c;
            gridLayoutManager.f33063n0 = u11 != null ? u11.getSpanSizeLookup() : null;
            getRecyclerView().setLayoutManager(gridLayoutManager);
            baseMediaApiRoomFragment = this;
            getRecyclerView().g(new c(iW1, baseMediaApiRoomFragment, x1(), v1(), s1()));
        } else {
            baseMediaApiRoomFragment = this;
            RecyclerView recyclerView = baseMediaApiRoomFragment.getRecyclerView();
            d dVar = new d(iW1, baseMediaApiRoomFragment, baseMediaApiRoomFragment.x1(), baseMediaApiRoomFragment.v1(), baseMediaApiRoomFragment.s1());
            dVar.f40451j = false;
            dVar.f40447f = 0;
            recyclerView.g(dVar);
        }
        AbstractC6023n4 abstractC6023n6 = baseMediaApiRoomFragment.f48554b;
        if (abstractC6023n6 != null) {
            return abstractC6023n6.f30564d;
        }
        kotlin.jvm.internal.l.m("mBinding");
        throw null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
        super.onDestroyView();
        RecyclerView.n layoutManager = getRecyclerView().getLayoutManager();
        GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
        if (gridLayoutManager != null) {
            gridLayoutManager.f33063n0 = null;
        }
        AbstractC6023n4 abstractC6023n4 = this.f48554b;
        if (abstractC6023n4 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        abstractC6023n4.f73038a0.z0();
        this.f48555c = null;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPause() {
        super.onPause();
        u1().onSaveInstanceState(this.f48555c);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(Bundle outState) {
        U u9;
        kotlin.jvm.internal.l.g(outState, "outState");
        super.onSaveInstanceState(outState);
        if (!isCurrentNavigationDestination() || (u9 = this.f48555c) == null) {
            return;
        }
        u9.onSaveInstanceState(outState);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onViewCreated(View view, Bundle bundle) {
        Bundle arguments;
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
        if (!isAddMusicMode() || (arguments = getArguments()) == null || !DialogHostFragmentKt.c(arguments)) {
            AbstractC6023n4 abstractC6023n4 = this.f48554b;
            if (abstractC6023n4 == null) {
                kotlin.jvm.internal.l.m("mBinding");
                throw null;
            }
            ExclusiveViewPoolEpoxyRecyclerView roomEpoxyRecycler = abstractC6023n4.f73038a0;
            kotlin.jvm.internal.l.f(roomEpoxyRecycler, "roomEpoxyRecycler");
            C viewLifecycleOwner = getViewLifecycleOwner();
            kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.d(roomEpoxyRecycler, viewLifecycleOwner, getFloatingElementsViewModel().getContainerBottomGradientOverlayColor(), !y1() || isTablet());
        }
        getF38316e().e(true);
        u1().load().observe(getViewLifecycleOwner(), new c2(this, 2));
        t1().getSocialBadgingLiveResult().observe(getViewLifecycleOwner(), new d2(this, 1));
        if (A1()) {
            C2916n.b(C3890e.f46365g, null, 3).observe(getViewLifecycleOwner(), new BaseMediaApiRoomFragment$sam$androidx_lifecycle_Observer$0(new W(this, 7)));
        }
    }

    public abstract U r1(String str);

    @Override // com.apple.android.music.common.fragment.C3464a
    public void reload() {
        getF38316e().e(true);
        removeErrorPage();
        u1().reload();
        t1().reload(false);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public void reloadFromFavoriteUpdateEvent(v0 newFavoriteStateItem) {
        kotlin.jvm.internal.l.g(newFavoriteStateItem, "newFavoriteStateItem");
        u1().reload();
    }

    public final int s1() {
        Bundle arguments = getArguments();
        if (arguments != null && DialogHostFragmentKt.c(arguments)) {
            return getResources().getDimensionPixelSize(R.dimen.playlist_item_margin_horizontal);
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return f1.j(AppleMusicApplication.a.a()) ? getResources().getDimensionPixelSize(R.dimen.endMargin) : getResources().getDimensionPixelSize(R.dimen.default_padding);
    }

    public final SocialBadgingViewModel t1() {
        return (SocialBadgingViewModel) this.f48553a.getValue();
    }

    public abstract BaseMediaApiRoomViewModel<T> u1();

    public final int v1() {
        Bundle arguments = getArguments();
        if (arguments == null || !DialogHostFragmentKt.c(arguments)) {
            return f1.j(getContext()) ? getResources().getDimensionPixelSize(R.dimen.middleMargin) : getResources().getDimensionPixelSize(R.dimen.default_padding);
        }
        return getResources().getDimensionPixelSize(R.dimen.default_padding);
    }

    public int w1() {
        Bundle arguments = getArguments();
        return (arguments == null || !DialogHostFragmentKt.c(arguments)) ? f1.e(getContext()) : getResources().getInteger(R.integer.playlist_flow_column_count);
    }

    public final int x1() {
        int dimensionPixelSize;
        Bundle arguments = getArguments();
        if (arguments == null || !DialogHostFragmentKt.c(arguments)) {
            dimensionPixelSize = f1.j(getContext()) ? getResources().getDimensionPixelSize(R.dimen.endMargin) : getResources().getDimensionPixelSize(R.dimen.default_padding);
        } else {
            dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.playlist_item_margin_horizontal);
        }
        Integer num = this.f48556d;
        return (num != null && num.intValue() == 1) ? dimensionPixelSize - getResources().getDimensionPixelSize(R.dimen.favorite_icon_width_16) : dimensionPixelSize;
    }

    public final boolean y1() {
        String str = this.f48557e;
        return !(str == null || A.Q(str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void z1(T t9, Map<String, ? extends List<C4175t0<String, SocialProfile>>> map) {
        Attributes attributes;
        removeErrorPage();
        U u9 = this.f48555c;
        String kind = null;
        Typed2EpoxyController typed2EpoxyController = u9 instanceof Typed2EpoxyController ? (Typed2EpoxyController) u9 : null;
        if (typed2EpoxyController != null) {
            typed2EpoxyController.setData(t9, map);
        }
        Recommendation recommendation = t9 instanceof Recommendation ? (Recommendation) t9 : null;
        if (recommendation != null && (attributes = recommendation.getAttributes()) != null) {
            kind = attributes.getKind();
        }
        if (String.valueOf(kind).equals(Recommendation.AttributeKind.CONCERTS_FOR_YOU)) {
            setPageEventExtraFields(p042bi.G.o(new Pair("name", "seeAllConcertsForYou")));
        }
        onPageContentReady(this.pageUrl);
    }
}
