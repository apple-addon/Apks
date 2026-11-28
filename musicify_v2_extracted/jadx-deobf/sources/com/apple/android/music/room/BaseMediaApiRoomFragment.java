package com.apple.android.music.room;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p555ui.platform.ComposeView;
import androidx.databinding.C8878g;
import androidx.fragment.app.C9009a0;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.C9180n;
import androidx.lifecycle.InterfaceC9131C;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bi.C10055G;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.Typed2EpoxyController;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.collection.mediaapi.fragment.C10966c2;
import com.apple.android.music.collection.mediaapi.fragment.C10970d2;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.C11501F0;
import com.apple.android.music.common.C11954v0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView;
import com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.C11934a;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.Recommendation;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.player.C13653e;
import com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel;
import com.apple.android.music.utils.C15557f1;
import com.apple.android.music.utils.C15588t0;
import com.apple.android.music.viewmodel.SocialBadgingViewModel;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0299W;
import p149Gj.C1708A;
import p151H0.C1852h;
import p151H0.C1853i;
import p568bc.C9920e;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p808p1.InterfaceC21454i1;
import p829q8.AbstractC22547n4;
import p865s3.AbstractC23015a;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m26487d2 = {"Lcom/apple/android/music/room/BaseMediaApiRoomFragment;", "T", "Lcom/airbnb/epoxy/r;", "U", "Lcom/apple/android/music/common/BaseActivityFragment;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public abstract class BaseMediaApiRoomFragment<T, U extends AbstractC10449r> extends BaseActivityFragment {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f49910f = 0;

    /* JADX INFO: renamed from: a */
    public final C9163d0 f49911a = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(SocialBadgingViewModel.class), new C14531e(), new C14532f(), new C14533g());

    /* JADX INFO: renamed from: b */
    public AbstractC22547n4 f49912b;

    /* JADX INFO: renamed from: c */
    public U f49913c;

    /* JADX INFO: renamed from: d */
    public Integer f49914d;

    /* JADX INFO: renamed from: e */
    public String f49915e;

    /* JADX INFO: renamed from: com.apple.android.music.room.BaseMediaApiRoomFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C14527a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f49916a;

        static {
            int[] iArr = new int[EnumC11592U0.values().length];
            try {
                iArr[EnumC11592U0.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC11592U0.NETWORK_FAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC11592U0.FAIL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC11592U0.FAIL_RETRY_SUGGESTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f49916a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.room.BaseMediaApiRoomFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14528b implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ BaseMediaApiRoomFragment<T, U> f49917a;

        public C14528b(BaseMediaApiRoomFragment<T, U> baseMediaApiRoomFragment) {
            this.f49917a = baseMediaApiRoomFragment;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C9920e.m14195b(false, C1853i.m3073c(-1568996815, true, new C14565a(this.f49917a), interfaceC25604n2), interfaceC25604n2, 48, 1);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.room.BaseMediaApiRoomFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14529c extends C11501F0 {

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ BaseMediaApiRoomFragment<T, U> f49918l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14529c(int i10, BaseMediaApiRoomFragment<T, U> baseMediaApiRoomFragment, int i11, int i12, int i13) {
            super(i10, i11, i12, i13);
            this.f49918l = baseMediaApiRoomFragment;
        }

        @Override // com.apple.android.music.common.C11501F0, androidx.recyclerview.widget.RecyclerView.AbstractC9412m
        /* JADX INFO: renamed from: f */
        public final void mo13264f(Rect outRect, View view, RecyclerView parent, RecyclerView.C9425z state) {
            C19981l.m26525g(outRect, "outRect");
            C19981l.m26525g(view, "view");
            C19981l.m26525g(parent, "parent");
            C19981l.m26525g(state, "state");
            super.mo13264f(outRect, view, parent, state);
            BaseMediaApiRoomFragment<T, U> baseMediaApiRoomFragment = this.f49918l;
            baseMediaApiRoomFragment.getRecyclerView();
            int iM13434M = RecyclerView.m13434M(view);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            C19981l.m26523e(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager.LayoutParams");
            GridLayoutManager.C9387b c9387b = (GridLayoutManager.C9387b) layoutParams;
            if (baseMediaApiRoomFragment.m18830y1()) {
                iM13434M--;
            }
            if (iM13434M == c9387b.f33566e) {
                outRect.top = view.getResources().getDimensionPixelSize(R.dimen.middleMargin);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.room.BaseMediaApiRoomFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14530d extends C11501F0 {

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ BaseMediaApiRoomFragment<T, U> f49919l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14530d(int i10, BaseMediaApiRoomFragment<T, U> baseMediaApiRoomFragment, int i11, int i12, int i13) {
            super(i10, i11, i12, i13);
            this.f49919l = baseMediaApiRoomFragment;
        }

        @Override // com.apple.android.music.common.C11501F0, androidx.recyclerview.widget.RecyclerView.AbstractC9412m
        /* JADX INFO: renamed from: f */
        public final void mo13264f(Rect outRect, View view, RecyclerView parent, RecyclerView.C9425z state) {
            C19981l.m26525g(outRect, "outRect");
            C19981l.m26525g(view, "view");
            C19981l.m26525g(parent, "parent");
            C19981l.m26525g(state, "state");
            super.mo13264f(outRect, view, parent, state);
            BaseMediaApiRoomFragment<T, U> baseMediaApiRoomFragment = this.f49919l;
            baseMediaApiRoomFragment.getRecyclerView();
            int iM13434M = RecyclerView.m13434M(view);
            if (baseMediaApiRoomFragment.m18830y1()) {
                iM13434M--;
            }
            if (iM13434M == 0) {
                outRect.top = view.getResources().getDimensionPixelSize(R.dimen.middleMargin);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.room.BaseMediaApiRoomFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14531e extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C14531e() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return BaseMediaApiRoomFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.room.BaseMediaApiRoomFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14532f extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C14532f() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return BaseMediaApiRoomFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.room.BaseMediaApiRoomFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14533g extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C14533g() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = BaseMediaApiRoomFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: A1 */
    public boolean mo18824A1() {
        Integer num = this.f49914d;
        return num != null && num.intValue() == 1;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean adapterAllowsExternalRefresh() {
        return false;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageType() {
        return "SeeAll";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p669h8.InterfaceC18885b
    public final RecyclerView getRecyclerView() {
        AbstractC22547n4 abstractC22547n4 = this.f49912b;
        if (abstractC22547n4 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        ExclusiveViewPoolEpoxyRecyclerView roomEpoxyRecycler = abstractC22547n4.f74746a0;
        C19981l.m26524f(roomEpoxyRecycler, "roomEpoxyRecycler");
        return roomEpoxyRecycler;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final boolean isMetricImpressionEnabled() {
        return true;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (bundle == null || !bundle.containsKey("saved_state_view_holders")) {
            mo16836u1().onRestoreInstanceState(this.f49913c);
            return;
        }
        U u9 = this.f49913c;
        if (u9 != null) {
            u9.onRestoreInstanceState(bundle);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onAttach(Context context) {
        C19981l.m26525g(context, "context");
        super.onAttach(context);
        m18826t1().reload(true);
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
    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        String string;
        BaseMediaApiRoomFragment<T, U> baseMediaApiRoomFragment;
        Bundle arguments;
        C19981l.m26525g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        pushPlayActivityFeatureName(EditorialElement.Relationship.ROOM);
        boolean z10 = isAddMusicMode() && (arguments = getArguments()) != null && DialogHostFragmentKt.m15260c(arguments);
        AbstractC22547n4 abstractC22547n4 = (AbstractC22547n4) C8878g.m11715d(inflater, R.layout.fragment_base_media_api_room, viewGroup, false, C8878g.f31039b);
        this.f49912b = abstractC22547n4;
        if (abstractC22547n4 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        ComposeView composeView = abstractC22547n4.f74745Z;
        if (z10) {
            C19981l.m26522d(composeView);
            composeView.setVisibility(8);
        } else {
            composeView.setViewCompositionStrategy(InterfaceC21454i1.c.f69620a);
            composeView.setContent(new C1852h(1739647491, new C14528b(this), true));
        }
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string = arguments2.getString("titleOfPage")) == null || z10) {
            string = null;
        }
        this.f49915e = string;
        U u9 = (U) mo16835r1(string);
        AbstractC22547n4 abstractC22547n5 = this.f49912b;
        if (abstractC22547n5 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        abstractC22547n5.f74746a0.setController(u9);
        this.f49913c = u9;
        int iMo18828w1 = mo18828w1();
        if (iMo18828w1 > 1) {
            U u10 = this.f49913c;
            if (u10 != null) {
                u10.setSpanCount(iMo18828w1);
            }
            getActivity();
            GridLayoutManager gridLayoutManager = new GridLayoutManager(iMo18828w1);
            U u11 = this.f49913c;
            gridLayoutManager.f33564n0 = u11 != null ? u11.getSpanSizeLookup() : null;
            getRecyclerView().setLayoutManager(gridLayoutManager);
            baseMediaApiRoomFragment = this;
            getRecyclerView().m13472g(new C14529c(iMo18828w1, baseMediaApiRoomFragment, m18829x1(), m18827v1(), m18825s1()));
        } else {
            baseMediaApiRoomFragment = this;
            RecyclerView recyclerView = baseMediaApiRoomFragment.getRecyclerView();
            C14530d c14530d = new C14530d(iMo18828w1, baseMediaApiRoomFragment, baseMediaApiRoomFragment.m18829x1(), baseMediaApiRoomFragment.m18827v1(), baseMediaApiRoomFragment.m18825s1());
            c14530d.f41636j = false;
            c14530d.f41632f = 0;
            recyclerView.m13472g(c14530d);
        }
        AbstractC22547n4 abstractC22547n6 = baseMediaApiRoomFragment.f49912b;
        if (abstractC22547n6 != null) {
            return abstractC22547n6.f31017d;
        }
        C19981l.m26531m("mBinding");
        throw null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroyView() {
        super.onDestroyView();
        RecyclerView.AbstractC9413n layoutManager = getRecyclerView().getLayoutManager();
        GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
        if (gridLayoutManager != null) {
            gridLayoutManager.f33564n0 = null;
        }
        AbstractC22547n4 abstractC22547n4 = this.f49912b;
        if (abstractC22547n4 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        abstractC22547n4.f74746a0.m14892z0();
        this.f49913c = null;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onPause() {
        super.onPause();
        mo16836u1().onSaveInstanceState(this.f49913c);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onSaveInstanceState(Bundle outState) {
        U u9;
        C19981l.m26525g(outState, "outState");
        super.onSaveInstanceState(outState);
        if (!isCurrentNavigationDestination() || (u9 = this.f49913c) == null) {
            return;
        }
        u9.onSaveInstanceState(outState);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public void onViewCreated(View view, Bundle bundle) {
        Bundle arguments;
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        if (!isAddMusicMode() || (arguments = getArguments()) == null || !DialogHostFragmentKt.m15260c(arguments)) {
            AbstractC22547n4 abstractC22547n4 = this.f49912b;
            if (abstractC22547n4 == null) {
                C19981l.m26531m("mBinding");
                throw null;
            }
            ExclusiveViewPoolEpoxyRecyclerView roomEpoxyRecycler = abstractC22547n4.f74746a0;
            C19981l.m26524f(roomEpoxyRecycler, "roomEpoxyRecycler");
            InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
            C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            C11934a.m16097d(roomEpoxyRecycler, viewLifecycleOwner, getFloatingElementsViewModel().getContainerBottomGradientOverlayColor(), !m18830y1() || isTablet());
        }
        getF39480e().m16163e(true);
        mo16836u1().load().observe(getViewLifecycleOwner(), new C10966c2(this, 2));
        m18826t1().getSocialBadgingLiveResult().observe(getViewLifecycleOwner(), new C10970d2(this, 1));
        if (mo18824A1()) {
            C9180n.m12819b(C13653e.f47636g, null, 3).observe(getViewLifecycleOwner(), new BaseMediaApiRoomFragment$sam$androidx_lifecycle_Observer$0(new C0299W(this, 7)));
        }
    }

    /* JADX INFO: renamed from: r1 */
    public abstract U mo16835r1(String str);

    @Override // com.apple.android.music.common.fragment.C11883a
    public void reload() {
        getF39480e().m16163e(true);
        removeErrorPage();
        mo16836u1().reload();
        m18826t1().reload(false);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public void reloadFromFavoriteUpdateEvent(C11954v0 newFavoriteStateItem) {
        C19981l.m26525g(newFavoriteStateItem, "newFavoriteStateItem");
        mo16836u1().reload();
    }

    /* JADX INFO: renamed from: s1 */
    public final int m18825s1() {
        Bundle arguments = getArguments();
        if (arguments != null && DialogHostFragmentKt.m15260c(arguments)) {
            return getResources().getDimensionPixelSize(R.dimen.playlist_item_margin_horizontal);
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return C15557f1.m19406j(AppleMusicApplication.C10541a.m15193a()) ? getResources().getDimensionPixelSize(R.dimen.endMargin) : getResources().getDimensionPixelSize(R.dimen.default_padding);
    }

    /* JADX INFO: renamed from: t1 */
    public final SocialBadgingViewModel m18826t1() {
        return (SocialBadgingViewModel) this.f49911a.getValue();
    }

    /* JADX INFO: renamed from: u1 */
    public abstract BaseMediaApiRoomViewModel<T> mo16836u1();

    /* JADX INFO: renamed from: v1 */
    public final int m18827v1() {
        Bundle arguments = getArguments();
        if (arguments == null || !DialogHostFragmentKt.m15260c(arguments)) {
            return C15557f1.m19406j(getContext()) ? getResources().getDimensionPixelSize(R.dimen.middleMargin) : getResources().getDimensionPixelSize(R.dimen.default_padding);
        }
        return getResources().getDimensionPixelSize(R.dimen.default_padding);
    }

    /* JADX INFO: renamed from: w1 */
    public int mo18828w1() {
        Bundle arguments = getArguments();
        return (arguments == null || !DialogHostFragmentKt.m15260c(arguments)) ? C15557f1.m19401e(getContext()) : getResources().getInteger(R.integer.playlist_flow_column_count);
    }

    /* JADX INFO: renamed from: x1 */
    public final int m18829x1() {
        int dimensionPixelSize;
        Bundle arguments = getArguments();
        if (arguments == null || !DialogHostFragmentKt.m15260c(arguments)) {
            dimensionPixelSize = C15557f1.m19406j(getContext()) ? getResources().getDimensionPixelSize(R.dimen.endMargin) : getResources().getDimensionPixelSize(R.dimen.default_padding);
        } else {
            dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.playlist_item_margin_horizontal);
        }
        Integer num = this.f49914d;
        return (num != null && num.intValue() == 1) ? dimensionPixelSize - getResources().getDimensionPixelSize(R.dimen.favorite_icon_width_16) : dimensionPixelSize;
    }

    /* JADX INFO: renamed from: y1 */
    public final boolean m18830y1() {
        String str = this.f49915e;
        return !(str == null || C1708A.m2860Q(str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: z1 */
    public void mo16837z1(T t9, Map<String, ? extends List<C15588t0<String, SocialProfile>>> map) {
        Attributes attributes;
        removeErrorPage();
        U u9 = this.f49913c;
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
            setPageEventExtraFields(C10055G.m14318o(new Pair("name", "seeAllConcertsForYou")));
        }
        onPageContentReady(this.pageUrl);
    }
}
