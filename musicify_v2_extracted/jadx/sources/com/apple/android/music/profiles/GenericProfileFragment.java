package com.apple.android.music.profiles;

import C3.C0993k;
import K.L0;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.lifecycle.InterfaceC2919q;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.C3241s;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.collection.mediaapi.fragment.C3294k;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView;
import com.apple.android.music.common.v0;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library2.ViewOnClickListenerC3664w;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.navigation.NavigationIntentFragmentRequestCode;
import com.apple.android.music.pushnotifications.fragment.NotificationUpsellType;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.utils.f1;
import com.google.android.material.card.MaterialCardView;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import p020ai.InterfaceC2824d;
import p033b9.C3099m;
import p202ja.C5107c;
import p338q8.I0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/profiles/GenericProfileFragment;", "Lcom/apple/android/music/common/BaseActivityFragment;", "Lcom/apple/android/music/profiles/BaseProfileEpoxyController$b;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GenericProfileFragment extends BaseActivityFragment implements BaseProfileEpoxyController.b {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ int f47608y = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public I0 f47609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ScrollInterceptingEpoxyRecyclerView f47610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f47611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public View f47612d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public BaseProfileEpoxyController f47613e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public N8.q f47614f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public U f47615g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C3294k f47616h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.apple.android.music.commerce.activities.j f47617j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p220k7.e f47618k;
    public final androidx.lifecycle.d0 l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final p020ai.t f47619x;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f47620a;

        static {
            int[] iArr = new int[U0.values().length];
            try {
                iArr[U0.CACHED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[U0.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[U0.NETWORK_FAIL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[U0.FAIL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[U0.FAIL_RETRY_SUGGESTED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f47620a = iArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements View.OnLayoutChangeListener {
        public b() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            GenericProfileFragment genericProfileFragment = GenericProfileFragment.this;
            View view2 = genericProfileFragment.f47612d;
            if (view2 == null) {
                kotlin.jvm.internal.l.m("classicalPrestoTooltipViewLayout");
                throw null;
            }
            if (!view2.isLaidOut() || view2.isLayoutRequested()) {
                view2.addOnLayoutChangeListener(genericProfileFragment.new c(view));
                return;
            }
            GenericProfileFragment genericProfileFragment2 = GenericProfileFragment.this;
            I0 i18 = genericProfileFragment2.f47609a;
            if (i18 == null) {
                kotlin.jvm.internal.l.m("mBinding");
                throw null;
            }
            MaterialCardView materialCardView = i18.f70134Z.f71144X;
            View view3 = genericProfileFragment2.f47612d;
            if (view3 != null) {
                BaseActivityFragment.configureTooltipPointer$default(genericProfileFragment2, materialCardView, view3, view, null, 8, null);
            } else {
                kotlin.jvm.internal.l.m("classicalPrestoTooltipViewLayout");
                throw null;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ View f47623b;

        public c(View view) {
            this.f47623b = view;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            GenericProfileFragment genericProfileFragment = GenericProfileFragment.this;
            I0 i18 = genericProfileFragment.f47609a;
            if (i18 == null) {
                kotlin.jvm.internal.l.m("mBinding");
                throw null;
            }
            MaterialCardView materialCardView = i18.f70134Z.f71144X;
            View view2 = genericProfileFragment.f47612d;
            if (view2 != null) {
                BaseActivityFragment.configureTooltipPointer$default(genericProfileFragment, materialCardView, view2, this.f47623b, null, 8, null);
            } else {
                kotlin.jvm.internal.l.m("classicalPrestoTooltipViewLayout");
                throw null;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements View.OnLayoutChangeListener {
        public d() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            GenericProfileFragment genericProfileFragment = GenericProfileFragment.this;
            View view2 = genericProfileFragment.f47611c;
            if (view2 == null) {
                kotlin.jvm.internal.l.m("favoriteToolbarTooltipViewLayout");
                throw null;
            }
            if (!view2.isLaidOut() || view2.isLayoutRequested()) {
                view2.addOnLayoutChangeListener(genericProfileFragment.new e(view));
                return;
            }
            GenericProfileFragment genericProfileFragment2 = GenericProfileFragment.this;
            I0 i18 = genericProfileFragment2.f47609a;
            if (i18 == null) {
                kotlin.jvm.internal.l.m("mBinding");
                throw null;
            }
            MaterialCardView materialCardView = i18.f70133Y.f71144X;
            View view3 = genericProfileFragment2.f47611c;
            if (view3 == null) {
                kotlin.jvm.internal.l.m("favoriteToolbarTooltipViewLayout");
                throw null;
            }
            BaseActivityFragment.configureTooltipPointer$default(genericProfileFragment2, materialCardView, view3, view, null, 8, null);
            GenericProfileFragment.r1(genericProfileFragment);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ View f47626b;

        public e(View view) {
            this.f47626b = view;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            GenericProfileFragment genericProfileFragment = GenericProfileFragment.this;
            I0 i18 = genericProfileFragment.f47609a;
            if (i18 == null) {
                kotlin.jvm.internal.l.m("mBinding");
                throw null;
            }
            MaterialCardView materialCardView = i18.f70133Y.f71144X;
            View view2 = genericProfileFragment.f47611c;
            if (view2 == null) {
                kotlin.jvm.internal.l.m("favoriteToolbarTooltipViewLayout");
                throw null;
            }
            BaseActivityFragment.configureTooltipPointer$default(genericProfileFragment, materialCardView, view2, this.f47626b, null, 8, null);
            GenericProfileFragment.r1(GenericProfileFragment.this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public f() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return GenericProfileFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ f f47628a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(f fVar) {
            super(0);
            this.f47628a = fVar;
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
            return (androidx.lifecycle.g0) this.f47628a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f47629a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(p020ai.k kVar) {
            super(0);
            this.f47629a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return ((androidx.lifecycle.g0) this.f47629a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f47630a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(p020ai.k kVar) {
            super(0);
            this.f47630a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            androidx.lifecycle.g0 g0Var = (androidx.lifecycle.g0) this.f47630a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    public GenericProfileFragment() {
        L0 l10 = new L0(this, 4);
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new g(new f()));
        this.l = androidx.fragment.app.a0.a(this, kotlin.jvm.internal.G.f62970a.b(GenericProfileViewModel.class), new h(kVarA), new i(kVarA), l10);
        this.f47619x = p020ai.l.b(new I.I0(3));
    }

    public static final void r1(GenericProfileFragment genericProfileFragment) {
        if (genericProfileFragment.x1()) {
            View view = genericProfileFragment.f47611c;
            if (view == null) {
                kotlin.jvm.internal.l.m("favoriteToolbarTooltipViewLayout");
                throw null;
            }
            if (view.getVisibility() != 0) {
                View view2 = genericProfileFragment.f47611c;
                if (view2 == null) {
                    kotlin.jvm.internal.l.m("favoriteToolbarTooltipViewLayout");
                    throw null;
                }
                view2.setVisibility(0);
                if (genericProfileFragment.impressionLogger.e("FavoriteArtists") == null) {
                    N8.c.b bVar = new N8.c.b();
                    bVar.f13233a = "FavoriteArtists";
                    bVar.f13240h = "FavoriteArtists";
                    bVar.f13234b = ClickEvent.ClickTargetType.bubbleTip.getTargetName();
                    bVar.f13236d = -1;
                    bVar.b(System.currentTimeMillis());
                    genericProfileFragment.impressionLogger.h(bVar.a(), "0");
                }
                genericProfileFragment.impressionLogger.b("FavoriteArtists");
            }
        }
    }

    @Override // com.apple.android.music.profiles.BaseProfileEpoxyController.b
    public final void A(int i10) {
        ScrollInterceptingEpoxyRecyclerView scrollInterceptingEpoxyRecyclerView = this.f47610b;
        if (scrollInterceptingEpoxyRecyclerView != null) {
            scrollInterceptingEpoxyRecyclerView.u0(i10);
        } else {
            kotlin.jvm.internal.l.m("recyclerView");
            throw null;
        }
    }

    public final void A1(MediaEntity mediaEntity) {
        boolean zT1 = t1(mediaEntity);
        p020ai.t tVar = p223ka.d.f62653a;
        String strD = ka.d.a.d(getContext(), mediaEntity);
        boolean z10 = false;
        if (strD != null && p272n2.a.e(com.apple.android.music.utils.F.o(strD)) < 0.5d) {
            z10 = true;
        }
        Boolean boolValueOf = Boolean.valueOf(z10);
        if (zT1) {
            boolValueOf.equals(Boolean.TRUE);
        } else {
            requireContext().getColor(R.color.color_primary);
        }
        if (zT1) {
            return;
        }
        requireContext().getColor(R.color.color_primary);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean adapterAllowsExternalRefresh() {
        return false;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageId() {
        MediaEntity data = getVm().getData();
        if (data != null) {
            return data.getId();
        }
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageType() {
        Integer type = getVm().getType();
        if (type != null && type.intValue() == 45) {
            return "RecordLabel";
        }
        if (type != null && type.intValue() == 6) {
            return "Artist";
        }
        if (type != null && type.intValue() == 11) {
            return "Brand";
        }
        getVm().getType();
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageUrl() {
        if (getVm().getUrl() == null) {
            return "";
        }
        String url = getVm().getUrl();
        kotlin.jvm.internal.l.d(url);
        return url;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
        Bundle arguments = getArguments();
        if (arguments != null && DialogHostFragmentKt.c(arguments)) {
            return 0;
        }
        Integer type = getVm().getType();
        return (type != null && type.intValue() == 6) ? R.menu.activity_artist : R.menu.social_profile;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final RecyclerView getRecyclerView() {
        ScrollInterceptingEpoxyRecyclerView scrollInterceptingEpoxyRecyclerView = this.f47610b;
        if (scrollInterceptingEpoxyRecyclerView != null) {
            return scrollInterceptingEpoxyRecyclerView;
        }
        kotlin.jvm.internal.l.m("recyclerView");
        throw null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final List<p160h8.a> getTitleScrollListenerViewBundles() {
        return (List) this.f47619x.getValue();
    }

    public final GenericProfileViewModel getVm() {
        return (GenericProfileViewModel) this.l.getValue();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final boolean isMetricImpressionEnabled() {
        return true;
    }

    /* JADX WARN: Type inference failed for: r6v2, types: [com.apple.android.music.profiles.U] */
    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    @InterfaceC2824d
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        GenericProfileViewModel vm = getVm();
        androidx.lifecycle.C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
        BaseProfileEpoxyController epoxyController = vm.getEpoxyController(viewLifecycleOwner, contextRequireContext, this);
        this.f47613e = epoxyController;
        if (epoxyController == null) {
            kotlin.jvm.internal.l.m("controller");
            throw null;
        }
        epoxyController.setRecommendationId(getVm().getRecommendationId());
        Bundle arguments = getArguments();
        this.numOfFragmentsToPop = arguments != null ? arguments.getInt("intent_key_fragments_to_pop", 0) : 0;
        if (bundle == null || !bundle.containsKey("saved_state_view_holders")) {
            GenericProfileViewModel vm2 = getVm();
            BaseProfileEpoxyController baseProfileEpoxyController = this.f47613e;
            if (baseProfileEpoxyController == null) {
                kotlin.jvm.internal.l.m("controller");
                throw null;
            }
            vm2.onRestoreInstanceState(baseProfileEpoxyController);
        } else {
            BaseProfileEpoxyController baseProfileEpoxyController2 = this.f47613e;
            if (baseProfileEpoxyController2 == null) {
                kotlin.jvm.internal.l.m("controller");
                throw null;
            }
            baseProfileEpoxyController2.onRestoreInstanceState(bundle);
        }
        this.f47615g = new androidx.lifecycle.K() { // from class: com.apple.android.music.profiles.U
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.K
            public final void onChanged(Object obj) {
                int i10 = 1;
                T0 profileResult = (T0) obj;
                int i11 = GenericProfileFragment.f47608y;
                kotlin.jvm.internal.l.g(profileResult, "profileResult");
                U0 u9 = profileResult.f40702a;
                int i12 = u9 == null ? -1 : GenericProfileFragment.a.f47620a[u9.ordinal()];
                GenericProfileFragment genericProfileFragment = this.f47674a;
                if (i12 != 1 && i12 != 2) {
                    if (i12 == 3) {
                        genericProfileFragment.getF38316e().b();
                        if (genericProfileFragment.v1()) {
                            C0993k.e();
                            return;
                        } else {
                            genericProfileFragment.showNetworkErrorPage();
                            return;
                        }
                    }
                    if (i12 == 4) {
                        genericProfileFragment.getF38316e().b();
                        if (genericProfileFragment.v1()) {
                            C0993k.e();
                            return;
                        } else {
                            genericProfileFragment.showResponseErrorPage(false);
                            return;
                        }
                    }
                    if (i12 != 5) {
                        C0993k.e();
                        return;
                    }
                    genericProfileFragment.getF38316e().b();
                    if (genericProfileFragment.v1()) {
                        C0993k.e();
                        return;
                    } else {
                        genericProfileFragment.showResponseErrorPage(true);
                        return;
                    }
                }
                T t9 = profileResult.f40704c;
                MediaEntity mediaEntity = (MediaEntity) t9;
                if (kotlin.jvm.internal.l.c(mediaEntity != null ? mediaEntity.getId() : null, genericProfileFragment.getVm().getId())) {
                    genericProfileFragment.getF38316e().b();
                    BaseProfileEpoxyController baseProfileEpoxyController3 = genericProfileFragment.f47613e;
                    if (baseProfileEpoxyController3 == null) {
                        kotlin.jvm.internal.l.m("controller");
                        throw null;
                    }
                    baseProfileEpoxyController3.setData(t9, Boolean.valueOf(genericProfileFragment.isAddMusicMode()), genericProfileFragment.getVm().getSelectedItemIds());
                    genericProfileFragment.A1(mediaEntity);
                    com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
                    com.apple.android.music.metrics.c.i(genericProfileFragment, null);
                    MediaEntity data = genericProfileFragment.getVm().getData();
                    if (data != null) {
                        genericProfileFragment.getVm().getInvalidateMenuOptions().postValue(Boolean.TRUE);
                        genericProfileFragment.getVm().getArtistInFavorites(data);
                    }
                    genericProfileFragment.getVm().getPageResponse(GenericProfileViewModel.a.PLAYABLE_DEFAULT_CONTENT);
                }
                if (!C5107c.c()) {
                    if (genericProfileFragment.t1(genericProfileFragment.getVm().getData())) {
                        genericProfileFragment.getMainViewModel().getLiveStatusBarHeight().observe(genericProfileFragment.getViewLifecycleOwner(), new GenericProfileFragment$sam$androidx_lifecycle_Observer$0(new C3099m(genericProfileFragment, 3)));
                    } else {
                        View view = genericProfileFragment.f47612d;
                        if (view == null) {
                            kotlin.jvm.internal.l.m("classicalPrestoTooltipViewLayout");
                            throw null;
                        }
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        if (layoutParams == null) {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        marginLayoutParams.topMargin = 0;
                        view.setLayoutParams(marginLayoutParams);
                    }
                    I0 i13 = genericProfileFragment.f47609a;
                    if (i13 == null) {
                        kotlin.jvm.internal.l.m("mBinding");
                        throw null;
                    }
                    i13.f70134Z.f71145Y.setOnClickListener(new p035bb.c(genericProfileFragment, i10));
                }
                if (C5107c.d()) {
                    return;
                }
                if (genericProfileFragment.t1(genericProfileFragment.getVm().getData())) {
                    genericProfileFragment.getMainViewModel().getLiveStatusBarHeight().observe(genericProfileFragment.getViewLifecycleOwner(), new GenericProfileFragment$sam$androidx_lifecycle_Observer$0(new U5.G(genericProfileFragment, 6)));
                } else {
                    View view2 = genericProfileFragment.f47611c;
                    if (view2 == null) {
                        kotlin.jvm.internal.l.m("favoriteToolbarTooltipViewLayout");
                        throw null;
                    }
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    if (layoutParams2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                    marginLayoutParams2.topMargin = 0;
                    view2.setLayoutParams(marginLayoutParams2);
                }
                I0 i14 = genericProfileFragment.f47609a;
                if (i14 != null) {
                    i14.f70133Y.f71145Y.setOnClickListener(new ViewOnClickListenerC3664w(genericProfileFragment, i10));
                } else {
                    kotlin.jvm.internal.l.m("mBinding");
                    throw null;
                }
            }
        };
        this.f47616h = new C3294k(this, 2);
        this.f47617j = new com.apple.android.music.commerce.activities.j(this, 1);
        w1();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onBottomSheetCollapsed() {
        super.onBottomSheetCollapsed();
        Integer type = getVm().getType();
        if (type != null && type.intValue() == 6) {
            BaseProfileEpoxyController baseProfileEpoxyController = this.f47613e;
            if (baseProfileEpoxyController == null) {
                kotlin.jvm.internal.l.m("controller");
                throw null;
            }
            ArtistEpoxyController artistEpoxyController = baseProfileEpoxyController instanceof ArtistEpoxyController ? (ArtistEpoxyController) baseProfileEpoxyController : null;
            if (artistEpoxyController != null) {
                artistEpoxyController.restartMotion();
            }
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onBottomSheetExpanded() {
        super.onBottomSheetExpanded();
        Integer type = getVm().getType();
        if (type != null && type.intValue() == 6) {
            BaseProfileEpoxyController baseProfileEpoxyController = this.f47613e;
            if (baseProfileEpoxyController == null) {
                kotlin.jvm.internal.l.m("controller");
                throw null;
            }
            ArtistEpoxyController artistEpoxyController = baseProfileEpoxyController instanceof ArtistEpoxyController ? (ArtistEpoxyController) baseProfileEpoxyController : null;
            if (artistEpoxyController != null) {
                artistEpoxyController.pauseMotion();
            }
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getVm().setArguments(getArguments());
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    @InterfaceC2824d
    public final void onCreateOptionsMenu(Menu menu, MenuInflater inflater) {
        kotlin.jvm.internal.l.g(menu, "menu");
        kotlin.jvm.internal.l.g(inflater, "inflater");
        super.onCreateOptionsMenu(menu, inflater);
        MenuItem menuItemFindItem = menu.findItem(R.id.open_in_classical);
        if (menuItemFindItem != null) {
            if (y1()) {
                View actionView = menuItemFindItem.getActionView();
                if (actionView != null) {
                    if (!actionView.isLaidOut() || actionView.isLayoutRequested()) {
                        actionView.addOnLayoutChangeListener(new b());
                    } else {
                        View view = this.f47612d;
                        if (view == null) {
                            kotlin.jvm.internal.l.m("classicalPrestoTooltipViewLayout");
                            throw null;
                        }
                        if (!view.isLaidOut() || view.isLayoutRequested()) {
                            view.addOnLayoutChangeListener(new c(actionView));
                        } else {
                            I0 i10 = this.f47609a;
                            if (i10 == null) {
                                kotlin.jvm.internal.l.m("mBinding");
                                throw null;
                            }
                            MaterialCardView materialCardView = i10.f70134Z.f71144X;
                            View view2 = this.f47612d;
                            if (view2 == null) {
                                kotlin.jvm.internal.l.m("classicalPrestoTooltipViewLayout");
                                throw null;
                            }
                            BaseActivityFragment.configureTooltipPointer$default(this, materialCardView, view2, actionView, null, 8, null);
                        }
                    }
                }
            } else {
                View view3 = this.f47612d;
                if (view3 == null) {
                    kotlin.jvm.internal.l.m("classicalPrestoTooltipViewLayout");
                    throw null;
                }
                view3.setVisibility(8);
            }
            View actionView2 = menuItemFindItem.getActionView();
            if (actionView2 != null) {
                actionView2.setOnClickListener(new V(this, 0));
            }
        } else {
            View view4 = this.f47612d;
            if (view4 == null) {
                kotlin.jvm.internal.l.m("classicalPrestoTooltipViewLayout");
                throw null;
            }
            view4.setVisibility(8);
        }
        MenuItem menuItemFindItem2 = menu.findItem(R.id.favorite_artist_item);
        if (menuItemFindItem2 == null) {
            View view5 = this.f47611c;
            if (view5 != null) {
                view5.setVisibility(8);
                return;
            } else {
                kotlin.jvm.internal.l.m("favoriteToolbarTooltipViewLayout");
                throw null;
            }
        }
        if (x1()) {
            View actionView3 = menuItemFindItem2.getActionView();
            if (actionView3 != null) {
                if (!actionView3.isLaidOut() || actionView3.isLayoutRequested()) {
                    actionView3.addOnLayoutChangeListener(new d());
                } else {
                    View view6 = this.f47611c;
                    if (view6 == null) {
                        kotlin.jvm.internal.l.m("favoriteToolbarTooltipViewLayout");
                        throw null;
                    }
                    if (!view6.isLaidOut() || view6.isLayoutRequested()) {
                        view6.addOnLayoutChangeListener(new e(actionView3));
                    } else {
                        I0 i11 = this.f47609a;
                        if (i11 == null) {
                            kotlin.jvm.internal.l.m("mBinding");
                            throw null;
                        }
                        MaterialCardView materialCardView2 = i11.f70133Y.f71144X;
                        View view7 = this.f47611c;
                        if (view7 == null) {
                            kotlin.jvm.internal.l.m("favoriteToolbarTooltipViewLayout");
                            throw null;
                        }
                        BaseActivityFragment.configureTooltipPointer$default(this, materialCardView2, view7, actionView3, null, 8, null);
                        r1(this);
                    }
                }
            }
        } else {
            View view8 = this.f47611c;
            if (view8 == null) {
                kotlin.jvm.internal.l.m("favoriteToolbarTooltipViewLayout");
                throw null;
            }
            view8.setVisibility(8);
        }
        View actionView4 = menuItemFindItem2.getActionView();
        if (actionView4 != null) {
            actionView4.setOnClickListener(new com.apple.android.music.common.actionsheet.Q(this, 1));
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.l.g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        I0 i10 = (I0) androidx.databinding.g.d(inflater, R.layout.base_profile_main_view, viewGroup, false, androidx.databinding.g.f30585b);
        this.f47609a = i10;
        if (i10 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        View view = i10.f30564d;
        this.rootView = view instanceof ViewGroup ? (ViewGroup) view : null;
        this.f47610b = i10.f70135a0;
        this.f47611c = i10.f70133Y.f30564d;
        this.f47612d = i10.f70134Z.f30564d;
        if (!y1() && !x1()) {
            I0 i11 = this.f47609a;
            if (i11 == null) {
                kotlin.jvm.internal.l.m("mBinding");
                throw null;
            }
            i11.f70132X.setVisibility(8);
        }
        ScrollInterceptingEpoxyRecyclerView scrollInterceptingEpoxyRecyclerView = this.f47610b;
        if (scrollInterceptingEpoxyRecyclerView == null) {
            kotlin.jvm.internal.l.m("recyclerView");
            throw null;
        }
        scrollInterceptingEpoxyRecyclerView.getContext();
        scrollInterceptingEpoxyRecyclerView.setLayoutManager(new LinearLayoutManager(1));
        pushPlayActivityFeatureName(getVm().getPlayActivityFeatureName());
        this.f47618k = new p220k7.e();
        this.f47614f = com.apple.android.music.metrics.b.p(getContext());
        return this.rootView;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
        this.rootView = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    @InterfaceC2824d
    public final boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.l.g(item, "item");
        item.getItemId();
        if (isAddMusicMode()) {
            if (item.getItemId() != R.id.menu_item_positive_option) {
                return false;
            }
            popUntilAddMusicFragment();
            return true;
        }
        int itemId = item.getItemId();
        if (itemId == 16908332) {
            return super.onOptionsItemSelected(item);
        }
        if (itemId != R.id.action_overflow) {
            return super.onOptionsItemSelected(item);
        }
        BaseProfileEpoxyController baseProfileEpoxyController = this.f47613e;
        if (baseProfileEpoxyController != null) {
            baseProfileEpoxyController.onOptionSelectedToolbar(item.getItemId(), getVm().getData());
            return true;
        }
        kotlin.jvm.internal.l.m("controller");
        throw null;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPause() {
        super.onPause();
        if (this.f47613e != null) {
            GenericProfileViewModel vm = getVm();
            BaseProfileEpoxyController baseProfileEpoxyController = this.f47613e;
            if (baseProfileEpoxyController != null) {
                vm.onSaveInstanceState(baseProfileEpoxyController);
            } else {
                kotlin.jvm.internal.l.m("controller");
                throw null;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0054  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d9  */
    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    @InterfaceC2824d
    public final void onPrepareOptionsMenu(Menu menu) {
        Integer type;
        boolean z10;
        Attributes attributes;
        boolean z11;
        View actionView;
        ImageView imageView;
        String string;
        kotlin.jvm.internal.l.g(menu, "menu");
        if (getVm().getData() == null || (type = getVm().getType()) == null || type.intValue() != 6) {
            return;
        }
        MenuItem menuItemFindItem = menu.findItem(R.id.favorite_artist_item);
        u1();
        if (menuItemFindItem != null && (actionView = menuItemFindItem.getActionView()) != null && (imageView = (ImageView) actionView.findViewById(R.id.favorite_artist_image)) != null) {
            if (u1()) {
                Context context = getContext();
                if (context != null) {
                    string = context.getString(R.string.ax_toolbar_unfavorite_artist_item_content_description);
                } else {
                    string = null;
                }
            } else {
                Context context2 = getContext();
                if (context2 != null) {
                    string = context2.getString(R.string.ax_toolbar_favorite_artist_item_content_description);
                } else {
                    string = null;
                }
            }
            imageView.setContentDescription(string);
            imageView.setImageDrawable(u1() ? requireContext().getDrawable(R.drawable.ic_navbar_favorite_selected) : requireContext().getDrawable(R.drawable.ic_navbar_favorite));
        }
        A1(getVm().getData());
        if (menuItemFindItem != null) {
            if (A.b.g()) {
                Qb.a.f15781a.getClass();
                if (Qb.a.j()) {
                    z11 = true;
                } else {
                    z11 = false;
                }
            } else {
                z11 = false;
            }
            menuItemFindItem.setVisible(z11);
        }
        MenuItem menuItemFindItem2 = menu.findItem(R.id.open_in_classical);
        if (menuItemFindItem2 != null) {
            p220k7.e eVar = this.f47618k;
            if (eVar == null) {
                kotlin.jvm.internal.l.m("classicalHelper");
                throw null;
            }
            if (eVar.a()) {
                MediaEntity data = getVm().getData();
                if (((data == null || (attributes = data.getAttributes()) == null) ? null : attributes.getClassicalUrl()) != null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            menuItemFindItem2.setVisible(z10);
        }
        if (menuItemFindItem2 != null && menuItemFindItem2.isVisible() && y1() && y1()) {
            View view = this.f47612d;
            if (view == null) {
                kotlin.jvm.internal.l.m("classicalPrestoTooltipViewLayout");
                throw null;
            }
            if (view.getVisibility() != 0) {
                View view2 = this.f47612d;
                if (view2 == null) {
                    kotlin.jvm.internal.l.m("classicalPrestoTooltipViewLayout");
                    throw null;
                }
                view2.setVisibility(0);
                N8.d dVar = this.impressionLogger;
                String str = p220k7.f.f61884a;
                if (dVar.e(str) == null) {
                    N8.c.b bVar = new N8.c.b();
                    bVar.f13233a = str;
                    bVar.f13240h = str;
                    bVar.f13234b = "bubbleTip";
                    bVar.f13236d = -1;
                    bVar.b(System.currentTimeMillis());
                    this.impressionLogger.h(bVar.a(), "0");
                }
                this.impressionLogger.b(str);
            }
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(Bundle outState) {
        BaseProfileEpoxyController baseProfileEpoxyController;
        kotlin.jvm.internal.l.g(outState, "outState");
        super.onSaveInstanceState(outState);
        if (!isCurrentNavigationDestination() || (baseProfileEpoxyController = this.f47613e) == null) {
            return;
        }
        if (baseProfileEpoxyController != null) {
            baseProfileEpoxyController.onSaveInstanceState(outState);
        } else {
            kotlin.jvm.internal.l.m("controller");
            throw null;
        }
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
        super.onStart();
        BaseProfileEpoxyController baseProfileEpoxyController = this.f47613e;
        if (baseProfileEpoxyController == null) {
            kotlin.jvm.internal.l.m("controller");
            throw null;
        }
        baseProfileEpoxyController.setImpressionLogger(getF26924a());
        ScrollInterceptingEpoxyRecyclerView scrollInterceptingEpoxyRecyclerView = this.f47610b;
        if (scrollInterceptingEpoxyRecyclerView == null) {
            kotlin.jvm.internal.l.m("recyclerView");
            throw null;
        }
        BaseProfileEpoxyController baseProfileEpoxyController2 = this.f47613e;
        if (baseProfileEpoxyController2 != null) {
            scrollInterceptingEpoxyRecyclerView.setAdapter(baseProfileEpoxyController2.getAdapter());
        } else {
            kotlin.jvm.internal.l.m("controller");
            throw null;
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.I0.b
    public final void onTitleViewScrolled(int i10, float f10) {
        if (isAddMusicMode()) {
            return;
        }
        if (i10 == R.id.header_page_b_top_imageview) {
            BaseProfileEpoxyController baseProfileEpoxyController = this.f47613e;
            if (baseProfileEpoxyController == null) {
                kotlin.jvm.internal.l.m("controller");
                throw null;
            }
            baseProfileEpoxyController.onTitleScrolled(i10, f10);
        }
        super.onTitleViewScrolled(i10, f10);
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void reload() {
        getVm().setAddMusicMode(isAddMusicMode());
        removeErrorPage();
        w1();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadFromFavoriteUpdateEvent(v0 newFavoriteStateItem) {
        kotlin.jvm.internal.l.g(newFavoriteStateItem, "newFavoriteStateItem");
        getVm().getPageResponse(GenericProfileViewModel.a.GENERIC_PROFILE);
    }

    public final void s1() {
        View view = this.f47611c;
        if (view == null) {
            kotlin.jvm.internal.l.m("favoriteToolbarTooltipViewLayout");
            throw null;
        }
        view.setVisibility(8);
        Boolean bool = Boolean.TRUE;
        C5107c.f60730Z = bool;
        C5107c.f60731a.getClass();
        C5107c.f().h(C5107c.f60705A, bool);
        N8.d dVar = this.impressionLogger;
        if (dVar != null) {
            dVar.j("FavoriteArtists");
        }
        this.impressionLogger.l("FavoriteArtists");
    }

    public final boolean t1(MediaEntity mediaEntity) {
        Boolean boolValueOf;
        if (mediaEntity != null && mediaEntity.getContentType() == 45) {
            return true;
        }
        if (mediaEntity != null) {
            p020ai.t tVar = p223ka.d.f62653a;
            String strG = ka.d.a.g(getContext(), mediaEntity);
            if (strG != null) {
                boolValueOf = Boolean.valueOf(strG.length() > 0);
            } else {
                boolValueOf = null;
            }
            if (boolValueOf != null) {
                return boolValueOf.booleanValue();
            }
        }
        return false;
    }

    public final boolean u1() {
        LibraryAttributes libraryAttributes;
        MediaEntity data = getVm().getData();
        if (data != null) {
            data.isFavorite();
        }
        MediaEntity data2 = getVm().getData();
        if (data2 != null && (libraryAttributes = data2.getLibraryAttributes()) != null) {
            libraryAttributes.getLikeState();
        }
        MediaEntity data3 = getVm().getData();
        return data3 != null && data3.isFavorite();
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void uncheckCheckboxItemAtPosition(String str, int i10) {
        MediaEntity mediaEntity;
        isVisible();
        isResumed();
        Objects.toString(getLifecycle().b());
        kotlin.jvm.internal.J.a(getVm().getSelectedItemIds()).remove(str);
        T0<MediaEntity> value = getVm().getMGenericProfileResult().getValue();
        if (value == null || (mediaEntity = value.f40704c) == null) {
            return;
        }
        BaseProfileEpoxyController baseProfileEpoxyController = this.f47613e;
        if (baseProfileEpoxyController != null) {
            baseProfileEpoxyController.setData(mediaEntity, Boolean.valueOf(isAddMusicMode()), getVm().getSelectedItemIds());
        } else {
            kotlin.jvm.internal.l.m("controller");
            throw null;
        }
    }

    public final boolean v1() {
        ScrollInterceptingEpoxyRecyclerView scrollInterceptingEpoxyRecyclerView = this.f47610b;
        if (scrollInterceptingEpoxyRecyclerView == null) {
            kotlin.jvm.internal.l.m("recyclerView");
            throw null;
        }
        RecyclerView.f adapter = scrollInterceptingEpoxyRecyclerView.getAdapter();
        C3241s c3241s = adapter instanceof C3241s ? (C3241s) adapter : null;
        return c3241s != null && c3241s.l > 0;
    }

    public final void w1() {
        getF38316e().e(false);
        U u9 = this.f47615g;
        if (u9 != null) {
            getVm().getMGenericProfileResult().observe(getViewLifecycleOwner(), u9);
            if (isAddMusicMode()) {
                getVm().getPageResponse(GenericProfileViewModel.a.SIMPLIFIED_RESPONSE);
            } else {
                getVm().getPageResponse(GenericProfileViewModel.a.GENERIC_PROFILE);
            }
        }
        C3294k c3294k = this.f47616h;
        if (c3294k != null) {
            getVm().getInvalidateMenuOptions().observe(getViewLifecycleOwner(), c3294k);
        }
        com.apple.android.music.commerce.activities.j jVar = this.f47617j;
        if (jVar != null) {
            getVm().getPushNotificationEnablerError().observe(getViewLifecycleOwner(), jVar);
        }
    }

    public final boolean x1() {
        if (C5107c.d() || !A.b.g()) {
            return false;
        }
        Qb.a.f15781a.getClass();
        return Qb.a.j() && !isAddMusicMode();
    }

    public final boolean y1() {
        return (x1() || C5107c.c() || isAddMusicMode()) ? false : true;
    }

    public final void z1(NotificationUpsellType notificationUpsellType) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("dialog_overlay", NavigationIntentFragmentRequestCode.DIALOG_NOTIFICATIONS_UPSELL);
        bundle.putSerializable("notificationUpsellDialogType", notificationUpsellType);
        bundle.putInt("intent_key_content_type", 6);
        int i10 = f1.f51264a;
        bundle.putInt("startEnterTransition", R.anim.activity_slide_up);
        bundle.putInt("startExitTransition", R.anim.activity_hold);
        bundle.putInt("finishEnterTransition", R.anim.activity_hold);
        bundle.putInt("finishExitTransition", R.anim.activity_slide_down);
        Context context = getContext();
        if (context == null) {
            return;
        }
        M9.i.a().getClass();
        if (context instanceof M9.m) {
            M9.i.b(context, NavigationIntentFragmentRequestCode.getFragmentForRequestCode((NavigationIntentFragmentRequestCode) ExtensionsKt.l(bundle, "dialog_overlay", NavigationIntentFragmentRequestCode.class)), bundle, new M9.q(false));
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final com.apple.android.music.common.I0.b getCallback() {
        return this;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void refreshViews() {
    }
}
