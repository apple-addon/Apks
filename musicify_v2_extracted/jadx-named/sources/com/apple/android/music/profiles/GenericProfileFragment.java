package com.apple.android.music.profiles;

import ai.C8535l;
import ai.C8543t;
import ai.EnumC8536m;
import ai.InterfaceC8527d;
import ai.InterfaceC8534k;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.databinding.C8878g;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9141K;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bb.ViewOnClickListenerC9909c;
import com.airbnb.epoxy.C10451s;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.collection.mediaapi.fragment.C10995k;
import com.apple.android.music.commerce.activities.C11272j;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.C11507I0;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.C11954v0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.common.actionsheet.ViewOnClickListenerC11633Q;
import com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library2.ViewOnClickListenerC12873w;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.navigation.NavigationIntentFragmentRequestCode;
import com.apple.android.music.pushnotifications.fragment.NotificationUpsellType;
import com.apple.android.music.utils.C15493F;
import com.apple.android.music.utils.C15557f1;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.material.card.MaterialCardView;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19968J;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p047C3.C0532k;
import p170I.C2058I0;
import p212K.C2964L0;
import p262M9.C3664i;
import p262M9.C3672q;
import p262M9.InterfaceC3668m;
import p282N8.C3931c;
import p282N8.C3932d;
import p282N8.InterfaceC3945q;
import p347Qb.C4777a;
import p424U5.C6623G;
import p567b9.C9892m;
import p669h8.C18884a;
import p712ja.C19422c;
import p730k7.C19687e;
import p730k7.C19688f;
import p733ka.C19876d;
import p771n2.C20727a;
import p803oi.InterfaceC21222a;
import p829q8.AbstractC22006I0;
import p865s3.AbstractC23015a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/profiles/GenericProfileFragment;", "Lcom/apple/android/music/common/BaseActivityFragment;", "Lcom/apple/android/music/profiles/BaseProfileEpoxyController$b;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class GenericProfileFragment extends BaseActivityFragment implements BaseProfileEpoxyController.InterfaceC14029b {

    /* JADX INFO: renamed from: y */
    public static final /* synthetic */ int f48895y = 0;

    /* JADX INFO: renamed from: a */
    public AbstractC22006I0 f48896a;

    /* JADX INFO: renamed from: b */
    public ScrollInterceptingEpoxyRecyclerView f48897b;

    /* JADX INFO: renamed from: c */
    public View f48898c;

    /* JADX INFO: renamed from: d */
    public View f48899d;

    /* JADX INFO: renamed from: e */
    public BaseProfileEpoxyController f48900e;

    /* JADX INFO: renamed from: f */
    public InterfaceC3945q f48901f;

    /* JADX INFO: renamed from: g */
    public C14072U f48902g;

    /* JADX INFO: renamed from: h */
    public C10995k f48903h;

    /* JADX INFO: renamed from: j */
    public C11272j f48904j;

    /* JADX INFO: renamed from: k */
    public C19687e f48905k;

    /* JADX INFO: renamed from: l */
    public final C9163d0 f48906l;

    /* JADX INFO: renamed from: x */
    public final C8543t f48907x;

    /* JADX INFO: renamed from: com.apple.android.music.profiles.GenericProfileFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C14046a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f48908a;

        static {
            int[] iArr = new int[EnumC11592U0.values().length];
            try {
                iArr[EnumC11592U0.CACHED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC11592U0.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC11592U0.NETWORK_FAIL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC11592U0.FAIL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC11592U0.FAIL_RETRY_SUGGESTED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f48908a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles.GenericProfileFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class ViewOnLayoutChangeListenerC14047b implements View.OnLayoutChangeListener {
        public ViewOnLayoutChangeListenerC14047b() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            GenericProfileFragment genericProfileFragment = GenericProfileFragment.this;
            View view2 = genericProfileFragment.f48899d;
            if (view2 == null) {
                C19981l.m26531m("classicalPrestoTooltipViewLayout");
                throw null;
            }
            if (!view2.isLaidOut() || view2.isLayoutRequested()) {
                view2.addOnLayoutChangeListener(genericProfileFragment.new ViewOnLayoutChangeListenerC14048c(view));
                return;
            }
            GenericProfileFragment genericProfileFragment2 = GenericProfileFragment.this;
            AbstractC22006I0 abstractC22006I0 = genericProfileFragment2.f48896a;
            if (abstractC22006I0 == null) {
                C19981l.m26531m("mBinding");
                throw null;
            }
            MaterialCardView materialCardView = abstractC22006I0.f71842Z.f72852X;
            View view3 = genericProfileFragment2.f48899d;
            if (view3 != null) {
                BaseActivityFragment.configureTooltipPointer$default(genericProfileFragment2, materialCardView, view3, view, null, 8, null);
            } else {
                C19981l.m26531m("classicalPrestoTooltipViewLayout");
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles.GenericProfileFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class ViewOnLayoutChangeListenerC14048c implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ View f48911b;

        public ViewOnLayoutChangeListenerC14048c(View view) {
            this.f48911b = view;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            GenericProfileFragment genericProfileFragment = GenericProfileFragment.this;
            AbstractC22006I0 abstractC22006I0 = genericProfileFragment.f48896a;
            if (abstractC22006I0 == null) {
                C19981l.m26531m("mBinding");
                throw null;
            }
            MaterialCardView materialCardView = abstractC22006I0.f71842Z.f72852X;
            View view2 = genericProfileFragment.f48899d;
            if (view2 != null) {
                BaseActivityFragment.configureTooltipPointer$default(genericProfileFragment, materialCardView, view2, this.f48911b, null, 8, null);
            } else {
                C19981l.m26531m("classicalPrestoTooltipViewLayout");
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles.GenericProfileFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class ViewOnLayoutChangeListenerC14049d implements View.OnLayoutChangeListener {
        public ViewOnLayoutChangeListenerC14049d() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            GenericProfileFragment genericProfileFragment = GenericProfileFragment.this;
            View view2 = genericProfileFragment.f48898c;
            if (view2 == null) {
                C19981l.m26531m("favoriteToolbarTooltipViewLayout");
                throw null;
            }
            if (!view2.isLaidOut() || view2.isLayoutRequested()) {
                view2.addOnLayoutChangeListener(genericProfileFragment.new ViewOnLayoutChangeListenerC14050e(view));
                return;
            }
            GenericProfileFragment genericProfileFragment2 = GenericProfileFragment.this;
            AbstractC22006I0 abstractC22006I0 = genericProfileFragment2.f48896a;
            if (abstractC22006I0 == null) {
                C19981l.m26531m("mBinding");
                throw null;
            }
            MaterialCardView materialCardView = abstractC22006I0.f71841Y.f72852X;
            View view3 = genericProfileFragment2.f48898c;
            if (view3 == null) {
                C19981l.m26531m("favoriteToolbarTooltipViewLayout");
                throw null;
            }
            BaseActivityFragment.configureTooltipPointer$default(genericProfileFragment2, materialCardView, view3, view, null, 8, null);
            GenericProfileFragment.m17605r1(genericProfileFragment);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles.GenericProfileFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class ViewOnLayoutChangeListenerC14050e implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ View f48914b;

        public ViewOnLayoutChangeListenerC14050e(View view) {
            this.f48914b = view;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            GenericProfileFragment genericProfileFragment = GenericProfileFragment.this;
            AbstractC22006I0 abstractC22006I0 = genericProfileFragment.f48896a;
            if (abstractC22006I0 == null) {
                C19981l.m26531m("mBinding");
                throw null;
            }
            MaterialCardView materialCardView = abstractC22006I0.f71841Y.f72852X;
            View view2 = genericProfileFragment.f48898c;
            if (view2 == null) {
                C19981l.m26531m("favoriteToolbarTooltipViewLayout");
                throw null;
            }
            BaseActivityFragment.configureTooltipPointer$default(genericProfileFragment, materialCardView, view2, this.f48914b, null, 8, null);
            GenericProfileFragment.m17605r1(GenericProfileFragment.this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles.GenericProfileFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14051f extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C14051f() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return GenericProfileFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles.GenericProfileFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14052g extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C14051f f48916a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14052g(C14051f c14051f) {
            super(0);
            this.f48916a = c14051f;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f48916a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles.GenericProfileFragment$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14053h extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f48917a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14053h(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f48917a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f48917a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles.GenericProfileFragment$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14054i extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f48918a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14054i(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f48918a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f48918a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    public GenericProfileFragment() {
        C2964L0 c2964l0 = new C2964L0(this, 4);
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C14052g(new C14051f()));
        this.f48906l = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(GenericProfileViewModel.class), new C14053h(interfaceC8534kM11030a), new C14054i(interfaceC8534kM11030a), c2964l0);
        this.f48907x = C8535l.m11031b(new C2058I0(3));
    }

    /* JADX INFO: renamed from: r1 */
    public static final void m17605r1(GenericProfileFragment genericProfileFragment) {
        if (genericProfileFragment.m17612x1()) {
            View view = genericProfileFragment.f48898c;
            if (view == null) {
                C19981l.m26531m("favoriteToolbarTooltipViewLayout");
                throw null;
            }
            if (view.getVisibility() != 0) {
                View view2 = genericProfileFragment.f48898c;
                if (view2 == null) {
                    C19981l.m26531m("favoriteToolbarTooltipViewLayout");
                    throw null;
                }
                view2.setVisibility(0);
                if (genericProfileFragment.impressionLogger.m6032e("FavoriteArtists") == null) {
                    C3931c.b bVar = new C3931c.b();
                    bVar.f13401a = "FavoriteArtists";
                    bVar.f13408h = "FavoriteArtists";
                    bVar.f13402b = ClickEvent.ClickTargetType.bubbleTip.getTargetName();
                    bVar.f13404d = -1;
                    bVar.m6023b(System.currentTimeMillis());
                    genericProfileFragment.impressionLogger.m6035h(bVar.m6022a(), "0");
                }
                genericProfileFragment.impressionLogger.m6029b("FavoriteArtists");
            }
        }
    }

    @Override // com.apple.android.music.profiles.BaseProfileEpoxyController.InterfaceC14029b
    /* JADX INFO: renamed from: A */
    public final void mo17601A(int i10) {
        ScrollInterceptingEpoxyRecyclerView scrollInterceptingEpoxyRecyclerView = this.f48897b;
        if (scrollInterceptingEpoxyRecyclerView != null) {
            scrollInterceptingEpoxyRecyclerView.m13499u0(i10);
        } else {
            C19981l.m26531m("recyclerView");
            throw null;
        }
    }

    /* JADX INFO: renamed from: A1 */
    public final void m17606A1(MediaEntity mediaEntity) {
        boolean zM17608t1 = m17608t1(mediaEntity);
        C8543t c8543t = C19876d.f64268a;
        String strM26336d = C19876d.a.m26336d(getContext(), mediaEntity);
        boolean z10 = false;
        if (strM26336d != null && C20727a.m27289e(C15493F.m19335o(strM26336d)) < 0.5d) {
            z10 = true;
        }
        Boolean boolValueOf = Boolean.valueOf(z10);
        if (zM17608t1) {
            boolValueOf.equals(Boolean.TRUE);
        } else {
            requireContext().getColor(R.color.color_primary);
        }
        if (zM17608t1) {
            return;
        }
        requireContext().getColor(R.color.color_primary);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean adapterAllowsExternalRefresh() {
        return false;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageId() {
        MediaEntity data = getVm().getData();
        if (data != null) {
            return data.getId();
        }
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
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

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageUrl() {
        if (getVm().getUrl() == null) {
            return "";
        }
        String url = getVm().getUrl();
        C19981l.m26522d(url);
        return url;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
        Bundle arguments = getArguments();
        if (arguments != null && DialogHostFragmentKt.m15260c(arguments)) {
            return 0;
        }
        Integer type = getVm().getType();
        return (type != null && type.intValue() == 6) ? R.menu.activity_artist : R.menu.social_profile;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p669h8.InterfaceC18885b
    public final RecyclerView getRecyclerView() {
        ScrollInterceptingEpoxyRecyclerView scrollInterceptingEpoxyRecyclerView = this.f48897b;
        if (scrollInterceptingEpoxyRecyclerView != null) {
            return scrollInterceptingEpoxyRecyclerView;
        }
        C19981l.m26531m("recyclerView");
        throw null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p669h8.InterfaceC18885b
    public final List<C18884a> getTitleScrollListenerViewBundles() {
        return (List) this.f48907x.getValue();
    }

    public final GenericProfileViewModel getVm() {
        return (GenericProfileViewModel) this.f48906l.getValue();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final boolean isMetricImpressionEnabled() {
        return true;
    }

    /* JADX WARN: Type inference failed for: r6v2, types: [com.apple.android.music.profiles.U] */
    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    @InterfaceC8527d
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        GenericProfileViewModel vm = getVm();
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        Context contextRequireContext = requireContext();
        C19981l.m26524f(contextRequireContext, "requireContext(...)");
        BaseProfileEpoxyController epoxyController = vm.getEpoxyController(viewLifecycleOwner, contextRequireContext, this);
        this.f48900e = epoxyController;
        if (epoxyController == null) {
            C19981l.m26531m("controller");
            throw null;
        }
        epoxyController.setRecommendationId(getVm().getRecommendationId());
        Bundle arguments = getArguments();
        this.numOfFragmentsToPop = arguments != null ? arguments.getInt("intent_key_fragments_to_pop", 0) : 0;
        if (bundle == null || !bundle.containsKey("saved_state_view_holders")) {
            GenericProfileViewModel vm2 = getVm();
            BaseProfileEpoxyController baseProfileEpoxyController = this.f48900e;
            if (baseProfileEpoxyController == null) {
                C19981l.m26531m("controller");
                throw null;
            }
            vm2.onRestoreInstanceState(baseProfileEpoxyController);
        } else {
            BaseProfileEpoxyController baseProfileEpoxyController2 = this.f48900e;
            if (baseProfileEpoxyController2 == null) {
                C19981l.m26531m("controller");
                throw null;
            }
            baseProfileEpoxyController2.onRestoreInstanceState(bundle);
        }
        this.f48902g = new InterfaceC9141K() { // from class: com.apple.android.music.profiles.U
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.InterfaceC9141K
            public final void onChanged(Object obj) {
                int i10 = 1;
                C11590T0 profileResult = (C11590T0) obj;
                int i11 = GenericProfileFragment.f48895y;
                C19981l.m26525g(profileResult, "profileResult");
                EnumC11592U0 enumC11592U0 = profileResult.f41890a;
                int i12 = enumC11592U0 == null ? -1 : GenericProfileFragment.C14046a.f48908a[enumC11592U0.ordinal()];
                GenericProfileFragment genericProfileFragment = this.f48962a;
                if (i12 != 1 && i12 != 2) {
                    if (i12 == 3) {
                        genericProfileFragment.getF39480e().m16160b();
                        if (genericProfileFragment.m17610v1()) {
                            C0532k.m1028e();
                            return;
                        } else {
                            genericProfileFragment.showNetworkErrorPage();
                            return;
                        }
                    }
                    if (i12 == 4) {
                        genericProfileFragment.getF39480e().m16160b();
                        if (genericProfileFragment.m17610v1()) {
                            C0532k.m1028e();
                            return;
                        } else {
                            genericProfileFragment.showResponseErrorPage(false);
                            return;
                        }
                    }
                    if (i12 != 5) {
                        C0532k.m1028e();
                        return;
                    }
                    genericProfileFragment.getF39480e().m16160b();
                    if (genericProfileFragment.m17610v1()) {
                        C0532k.m1028e();
                        return;
                    } else {
                        genericProfileFragment.showResponseErrorPage(true);
                        return;
                    }
                }
                T t9 = profileResult.f41892c;
                MediaEntity mediaEntity = (MediaEntity) t9;
                if (C19981l.m26521c(mediaEntity != null ? mediaEntity.getId() : null, genericProfileFragment.getVm().getId())) {
                    genericProfileFragment.getF39480e().m16160b();
                    BaseProfileEpoxyController baseProfileEpoxyController3 = genericProfileFragment.f48900e;
                    if (baseProfileEpoxyController3 == null) {
                        C19981l.m26531m("controller");
                        throw null;
                    }
                    baseProfileEpoxyController3.setData(t9, Boolean.valueOf(genericProfileFragment.isAddMusicMode()), genericProfileFragment.getVm().getSelectedItemIds());
                    genericProfileFragment.m17606A1(mediaEntity);
                    EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
                    C13332c.m16938i(genericProfileFragment, null);
                    MediaEntity data = genericProfileFragment.getVm().getData();
                    if (data != null) {
                        genericProfileFragment.getVm().getInvalidateMenuOptions().postValue(Boolean.TRUE);
                        genericProfileFragment.getVm().getArtistInFavorites(data);
                    }
                    genericProfileFragment.getVm().getPageResponse(GenericProfileViewModel.EnumC14055a.PLAYABLE_DEFAULT_CONTENT);
                }
                if (!C19422c.m25777c()) {
                    if (genericProfileFragment.m17608t1(genericProfileFragment.getVm().getData())) {
                        genericProfileFragment.getMainViewModel().getLiveStatusBarHeight().observe(genericProfileFragment.getViewLifecycleOwner(), new GenericProfileFragment$sam$androidx_lifecycle_Observer$0(new C9892m(genericProfileFragment, 3)));
                    } else {
                        View view = genericProfileFragment.f48899d;
                        if (view == null) {
                            C19981l.m26531m("classicalPrestoTooltipViewLayout");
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
                    AbstractC22006I0 abstractC22006I0 = genericProfileFragment.f48896a;
                    if (abstractC22006I0 == null) {
                        C19981l.m26531m("mBinding");
                        throw null;
                    }
                    abstractC22006I0.f71842Z.f72853Y.setOnClickListener(new ViewOnClickListenerC9909c(genericProfileFragment, i10));
                }
                if (C19422c.m25778d()) {
                    return;
                }
                if (genericProfileFragment.m17608t1(genericProfileFragment.getVm().getData())) {
                    genericProfileFragment.getMainViewModel().getLiveStatusBarHeight().observe(genericProfileFragment.getViewLifecycleOwner(), new GenericProfileFragment$sam$androidx_lifecycle_Observer$0(new C6623G(genericProfileFragment, 6)));
                } else {
                    View view2 = genericProfileFragment.f48898c;
                    if (view2 == null) {
                        C19981l.m26531m("favoriteToolbarTooltipViewLayout");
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
                AbstractC22006I0 abstractC22006I1 = genericProfileFragment.f48896a;
                if (abstractC22006I1 != null) {
                    abstractC22006I1.f71841Y.f72853Y.setOnClickListener(new ViewOnClickListenerC12873w(genericProfileFragment, i10));
                } else {
                    C19981l.m26531m("mBinding");
                    throw null;
                }
            }
        };
        this.f48903h = new C10995k(this, 2);
        this.f48904j = new C11272j(this, 1);
        m17611w1();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onBottomSheetCollapsed() {
        super.onBottomSheetCollapsed();
        Integer type = getVm().getType();
        if (type != null && type.intValue() == 6) {
            BaseProfileEpoxyController baseProfileEpoxyController = this.f48900e;
            if (baseProfileEpoxyController == null) {
                C19981l.m26531m("controller");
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
            BaseProfileEpoxyController baseProfileEpoxyController = this.f48900e;
            if (baseProfileEpoxyController == null) {
                C19981l.m26531m("controller");
                throw null;
            }
            ArtistEpoxyController artistEpoxyController = baseProfileEpoxyController instanceof ArtistEpoxyController ? (ArtistEpoxyController) baseProfileEpoxyController : null;
            if (artistEpoxyController != null) {
                artistEpoxyController.pauseMotion();
            }
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getVm().setArguments(getArguments());
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    @InterfaceC8527d
    public final void onCreateOptionsMenu(Menu menu, MenuInflater inflater) {
        C19981l.m26525g(menu, "menu");
        C19981l.m26525g(inflater, "inflater");
        super.onCreateOptionsMenu(menu, inflater);
        MenuItem menuItemFindItem = menu.findItem(R.id.open_in_classical);
        if (menuItemFindItem != null) {
            if (m17613y1()) {
                View actionView = menuItemFindItem.getActionView();
                if (actionView != null) {
                    if (!actionView.isLaidOut() || actionView.isLayoutRequested()) {
                        actionView.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC14047b());
                    } else {
                        View view = this.f48899d;
                        if (view == null) {
                            C19981l.m26531m("classicalPrestoTooltipViewLayout");
                            throw null;
                        }
                        if (!view.isLaidOut() || view.isLayoutRequested()) {
                            view.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC14048c(actionView));
                        } else {
                            AbstractC22006I0 abstractC22006I0 = this.f48896a;
                            if (abstractC22006I0 == null) {
                                C19981l.m26531m("mBinding");
                                throw null;
                            }
                            MaterialCardView materialCardView = abstractC22006I0.f71842Z.f72852X;
                            View view2 = this.f48899d;
                            if (view2 == null) {
                                C19981l.m26531m("classicalPrestoTooltipViewLayout");
                                throw null;
                            }
                            BaseActivityFragment.configureTooltipPointer$default(this, materialCardView, view2, actionView, null, 8, null);
                        }
                    }
                }
            } else {
                View view3 = this.f48899d;
                if (view3 == null) {
                    C19981l.m26531m("classicalPrestoTooltipViewLayout");
                    throw null;
                }
                view3.setVisibility(8);
            }
            View actionView2 = menuItemFindItem.getActionView();
            if (actionView2 != null) {
                actionView2.setOnClickListener(new ViewOnClickListenerC14073V(this, 0));
            }
        } else {
            View view4 = this.f48899d;
            if (view4 == null) {
                C19981l.m26531m("classicalPrestoTooltipViewLayout");
                throw null;
            }
            view4.setVisibility(8);
        }
        MenuItem menuItemFindItem2 = menu.findItem(R.id.favorite_artist_item);
        if (menuItemFindItem2 == null) {
            View view5 = this.f48898c;
            if (view5 != null) {
                view5.setVisibility(8);
                return;
            } else {
                C19981l.m26531m("favoriteToolbarTooltipViewLayout");
                throw null;
            }
        }
        if (m17612x1()) {
            View actionView3 = menuItemFindItem2.getActionView();
            if (actionView3 != null) {
                if (!actionView3.isLaidOut() || actionView3.isLayoutRequested()) {
                    actionView3.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC14049d());
                } else {
                    View view6 = this.f48898c;
                    if (view6 == null) {
                        C19981l.m26531m("favoriteToolbarTooltipViewLayout");
                        throw null;
                    }
                    if (!view6.isLaidOut() || view6.isLayoutRequested()) {
                        view6.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC14050e(actionView3));
                    } else {
                        AbstractC22006I0 abstractC22006I1 = this.f48896a;
                        if (abstractC22006I1 == null) {
                            C19981l.m26531m("mBinding");
                            throw null;
                        }
                        MaterialCardView materialCardView2 = abstractC22006I1.f71841Y.f72852X;
                        View view7 = this.f48898c;
                        if (view7 == null) {
                            C19981l.m26531m("favoriteToolbarTooltipViewLayout");
                            throw null;
                        }
                        BaseActivityFragment.configureTooltipPointer$default(this, materialCardView2, view7, actionView3, null, 8, null);
                        m17605r1(this);
                    }
                }
            }
        } else {
            View view8 = this.f48898c;
            if (view8 == null) {
                C19981l.m26531m("favoriteToolbarTooltipViewLayout");
                throw null;
            }
            view8.setVisibility(8);
        }
        View actionView4 = menuItemFindItem2.getActionView();
        if (actionView4 != null) {
            actionView4.setOnClickListener(new ViewOnClickListenerC11633Q(this, 1));
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C19981l.m26525g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        AbstractC22006I0 abstractC22006I0 = (AbstractC22006I0) C8878g.m11715d(inflater, R.layout.base_profile_main_view, viewGroup, false, C8878g.f31039b);
        this.f48896a = abstractC22006I0;
        if (abstractC22006I0 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        View view = abstractC22006I0.f31017d;
        this.rootView = view instanceof ViewGroup ? (ViewGroup) view : null;
        this.f48897b = abstractC22006I0.f71843a0;
        this.f48898c = abstractC22006I0.f71841Y.f31017d;
        this.f48899d = abstractC22006I0.f71842Z.f31017d;
        if (!m17613y1() && !m17612x1()) {
            AbstractC22006I0 abstractC22006I1 = this.f48896a;
            if (abstractC22006I1 == null) {
                C19981l.m26531m("mBinding");
                throw null;
            }
            abstractC22006I1.f71840X.setVisibility(8);
        }
        ScrollInterceptingEpoxyRecyclerView scrollInterceptingEpoxyRecyclerView = this.f48897b;
        if (scrollInterceptingEpoxyRecyclerView == null) {
            C19981l.m26531m("recyclerView");
            throw null;
        }
        scrollInterceptingEpoxyRecyclerView.getContext();
        scrollInterceptingEpoxyRecyclerView.setLayoutManager(new LinearLayoutManager(1));
        pushPlayActivityFeatureName(getVm().getPlayActivityFeatureName());
        this.f48905k = new C19687e();
        this.f48901f = EnumC13331b.m16917p(getContext());
        return this.rootView;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroyView() {
        this.rootView = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    @InterfaceC8527d
    public final boolean onOptionsItemSelected(MenuItem item) {
        C19981l.m26525g(item, "item");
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
        BaseProfileEpoxyController baseProfileEpoxyController = this.f48900e;
        if (baseProfileEpoxyController != null) {
            baseProfileEpoxyController.onOptionSelectedToolbar(item.getItemId(), getVm().getData());
            return true;
        }
        C19981l.m26531m("controller");
        throw null;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onPause() {
        super.onPause();
        if (this.f48900e != null) {
            GenericProfileViewModel vm = getVm();
            BaseProfileEpoxyController baseProfileEpoxyController = this.f48900e;
            if (baseProfileEpoxyController != null) {
                vm.onSaveInstanceState(baseProfileEpoxyController);
            } else {
                C19981l.m26531m("controller");
                throw null;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0054  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d9  */
    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    @InterfaceC8527d
    public final void onPrepareOptionsMenu(Menu menu) {
        Integer type;
        boolean z10;
        Attributes attributes;
        boolean z11;
        View actionView;
        ImageView imageView;
        String string;
        C19981l.m26525g(menu, "menu");
        if (getVm().getData() == null || (type = getVm().getType()) == null || type.intValue() != 6) {
            return;
        }
        MenuItem menuItemFindItem = menu.findItem(R.id.favorite_artist_item);
        m17609u1();
        if (menuItemFindItem != null && (actionView = menuItemFindItem.getActionView()) != null && (imageView = (ImageView) actionView.findViewById(R.id.favorite_artist_image)) != null) {
            if (m17609u1()) {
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
            imageView.setImageDrawable(m17609u1() ? requireContext().getDrawable(R.drawable.ic_navbar_favorite_selected) : requireContext().getDrawable(R.drawable.ic_navbar_favorite));
        }
        m17606A1(getVm().getData());
        if (menuItemFindItem != null) {
            if (C0001b.m7g()) {
                C4777a.f15977a.getClass();
                if (C4777a.m7056j()) {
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
            C19687e c19687e = this.f48905k;
            if (c19687e == null) {
                C19981l.m26531m("classicalHelper");
                throw null;
            }
            if (c19687e.mo26268a()) {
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
        if (menuItemFindItem2 != null && menuItemFindItem2.isVisible() && m17613y1() && m17613y1()) {
            View view = this.f48899d;
            if (view == null) {
                C19981l.m26531m("classicalPrestoTooltipViewLayout");
                throw null;
            }
            if (view.getVisibility() != 0) {
                View view2 = this.f48899d;
                if (view2 == null) {
                    C19981l.m26531m("classicalPrestoTooltipViewLayout");
                    throw null;
                }
                view2.setVisibility(0);
                C3932d c3932d = this.impressionLogger;
                String str = C19688f.f63488a;
                if (c3932d.m6032e(str) == null) {
                    C3931c.b bVar = new C3931c.b();
                    bVar.f13401a = str;
                    bVar.f13408h = str;
                    bVar.f13402b = "bubbleTip";
                    bVar.f13404d = -1;
                    bVar.m6023b(System.currentTimeMillis());
                    this.impressionLogger.m6035h(bVar.m6022a(), "0");
                }
                this.impressionLogger.m6029b(str);
            }
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onSaveInstanceState(Bundle outState) {
        BaseProfileEpoxyController baseProfileEpoxyController;
        C19981l.m26525g(outState, "outState");
        super.onSaveInstanceState(outState);
        if (!isCurrentNavigationDestination() || (baseProfileEpoxyController = this.f48900e) == null) {
            return;
        }
        if (baseProfileEpoxyController != null) {
            baseProfileEpoxyController.onSaveInstanceState(outState);
        } else {
            C19981l.m26531m("controller");
            throw null;
        }
    }

    @Override // com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStart() {
        super.onStart();
        BaseProfileEpoxyController baseProfileEpoxyController = this.f48900e;
        if (baseProfileEpoxyController == null) {
            C19981l.m26531m("controller");
            throw null;
        }
        baseProfileEpoxyController.setImpressionLogger(getF27290a());
        ScrollInterceptingEpoxyRecyclerView scrollInterceptingEpoxyRecyclerView = this.f48897b;
        if (scrollInterceptingEpoxyRecyclerView == null) {
            C19981l.m26531m("recyclerView");
            throw null;
        }
        BaseProfileEpoxyController baseProfileEpoxyController2 = this.f48900e;
        if (baseProfileEpoxyController2 != null) {
            scrollInterceptingEpoxyRecyclerView.setAdapter(baseProfileEpoxyController2.getAdapter());
        } else {
            C19981l.m26531m("controller");
            throw null;
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.C11507I0.b
    public final void onTitleViewScrolled(int i10, float f10) {
        if (isAddMusicMode()) {
            return;
        }
        if (i10 == R.id.header_page_b_top_imageview) {
            BaseProfileEpoxyController baseProfileEpoxyController = this.f48900e;
            if (baseProfileEpoxyController == null) {
                C19981l.m26531m("controller");
                throw null;
            }
            baseProfileEpoxyController.onTitleScrolled(i10, f10);
        }
        super.onTitleViewScrolled(i10, f10);
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void reload() {
        getVm().setAddMusicMode(isAddMusicMode());
        removeErrorPage();
        m17611w1();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadFromFavoriteUpdateEvent(C11954v0 newFavoriteStateItem) {
        C19981l.m26525g(newFavoriteStateItem, "newFavoriteStateItem");
        getVm().getPageResponse(GenericProfileViewModel.EnumC14055a.GENERIC_PROFILE);
    }

    /* JADX INFO: renamed from: s1 */
    public final void m17607s1() {
        View view = this.f48898c;
        if (view == null) {
            C19981l.m26531m("favoriteToolbarTooltipViewLayout");
            throw null;
        }
        view.setVisibility(8);
        Boolean bool = Boolean.TRUE;
        C19422c.f62310Z = bool;
        C19422c.f62311a.getClass();
        C19422c.m25780f().m25683h(C19422c.f62285A, bool);
        C3932d c3932d = this.impressionLogger;
        if (c3932d != null) {
            c3932d.m6037j("FavoriteArtists");
        }
        this.impressionLogger.m6039l("FavoriteArtists");
    }

    /* JADX INFO: renamed from: t1 */
    public final boolean m17608t1(MediaEntity mediaEntity) {
        Boolean boolValueOf;
        if (mediaEntity != null && mediaEntity.getContentType() == 45) {
            return true;
        }
        if (mediaEntity != null) {
            C8543t c8543t = C19876d.f64268a;
            String strM26339g = C19876d.a.m26339g(getContext(), mediaEntity);
            if (strM26339g != null) {
                boolValueOf = Boolean.valueOf(strM26339g.length() > 0);
            } else {
                boolValueOf = null;
            }
            if (boolValueOf != null) {
                return boolValueOf.booleanValue();
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: u1 */
    public final boolean m17609u1() {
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

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void uncheckCheckboxItemAtPosition(String str, int i10) {
        MediaEntity mediaEntity;
        isVisible();
        isResumed();
        Objects.toString(getLifecycle().mo12770b());
        C19968J.m26503a(getVm().getSelectedItemIds()).remove(str);
        C11590T0<MediaEntity> value = getVm().getMGenericProfileResult().getValue();
        if (value == null || (mediaEntity = value.f41892c) == null) {
            return;
        }
        BaseProfileEpoxyController baseProfileEpoxyController = this.f48900e;
        if (baseProfileEpoxyController != null) {
            baseProfileEpoxyController.setData(mediaEntity, Boolean.valueOf(isAddMusicMode()), getVm().getSelectedItemIds());
        } else {
            C19981l.m26531m("controller");
            throw null;
        }
    }

    /* JADX INFO: renamed from: v1 */
    public final boolean m17610v1() {
        ScrollInterceptingEpoxyRecyclerView scrollInterceptingEpoxyRecyclerView = this.f48897b;
        if (scrollInterceptingEpoxyRecyclerView == null) {
            C19981l.m26531m("recyclerView");
            throw null;
        }
        RecyclerView.AbstractC9405f adapter = scrollInterceptingEpoxyRecyclerView.getAdapter();
        C10451s c10451s = adapter instanceof C10451s ? (C10451s) adapter : null;
        return c10451s != null && c10451s.f38124l > 0;
    }

    /* JADX INFO: renamed from: w1 */
    public final void m17611w1() {
        getF39480e().m16163e(false);
        C14072U c14072u = this.f48902g;
        if (c14072u != null) {
            getVm().getMGenericProfileResult().observe(getViewLifecycleOwner(), c14072u);
            if (isAddMusicMode()) {
                getVm().getPageResponse(GenericProfileViewModel.EnumC14055a.SIMPLIFIED_RESPONSE);
            } else {
                getVm().getPageResponse(GenericProfileViewModel.EnumC14055a.GENERIC_PROFILE);
            }
        }
        C10995k c10995k = this.f48903h;
        if (c10995k != null) {
            getVm().getInvalidateMenuOptions().observe(getViewLifecycleOwner(), c10995k);
        }
        C11272j c11272j = this.f48904j;
        if (c11272j != null) {
            getVm().getPushNotificationEnablerError().observe(getViewLifecycleOwner(), c11272j);
        }
    }

    /* JADX INFO: renamed from: x1 */
    public final boolean m17612x1() {
        if (C19422c.m25778d() || !C0001b.m7g()) {
            return false;
        }
        C4777a.f15977a.getClass();
        return C4777a.m7056j() && !isAddMusicMode();
    }

    /* JADX INFO: renamed from: y1 */
    public final boolean m17613y1() {
        return (m17612x1() || C19422c.m25777c() || isAddMusicMode()) ? false : true;
    }

    /* JADX INFO: renamed from: z1 */
    public final void m17614z1(NotificationUpsellType notificationUpsellType) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("dialog_overlay", NavigationIntentFragmentRequestCode.DIALOG_NOTIFICATIONS_UPSELL);
        bundle.putSerializable("notificationUpsellDialogType", notificationUpsellType);
        bundle.putInt("intent_key_content_type", 6);
        int i10 = C15557f1.f52645a;
        bundle.putInt("startEnterTransition", R.anim.activity_slide_up);
        bundle.putInt("startExitTransition", R.anim.activity_hold);
        bundle.putInt("finishEnterTransition", R.anim.activity_hold);
        bundle.putInt("finishExitTransition", R.anim.activity_slide_down);
        Context context = getContext();
        if (context == null) {
            return;
        }
        C3664i.m5668a().getClass();
        if (context instanceof InterfaceC3668m) {
            C3664i.m5669b(context, NavigationIntentFragmentRequestCode.getFragmentForRequestCode((NavigationIntentFragmentRequestCode) ExtensionsKt.m19306l(bundle, "dialog_overlay", NavigationIntentFragmentRequestCode.class)), bundle, new C3672q(false));
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p669h8.InterfaceC18885b
    public final C11507I0.b getCallback() {
        return this;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void refreshViews() {
    }
}
