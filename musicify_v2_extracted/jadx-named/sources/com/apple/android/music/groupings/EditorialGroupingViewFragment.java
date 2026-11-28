package com.apple.android.music.groupings;

import ai.C8535l;
import ai.C8543t;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p555ui.platform.ComposeView;
import androidx.databinding.C8878g;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.C10451s;
import com.apple.android.music.R;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.C11507I0;
import com.apple.android.music.common.C11954v0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView;
import com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.C11934a;
import com.apple.android.music.viewmodel.SocialBadgingViewModel;
import eightbitlab.com.blurview.BlurTarget;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import p064Ck.C0701l0;
import p087E.C0911a;
import p151H0.C1852h;
import p292Nj.C4059J0;
import p292Nj.C4101g;
import p368Rb.C5066l;
import p485X8.C7714c;
import p485X8.C7745u;
import p485X8.C7746v;
import p485X8.C7747w;
import p487Xa.C7753b;
import p669h8.C18884a;
import p803oi.InterfaceC21222a;
import p808p1.InterfaceC21454i1;
import p829q8.AbstractC22751z4;
import p865s3.AbstractC23015a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;", "Lcom/apple/android/music/common/BaseActivityFragment;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class EditorialGroupingViewFragment extends BaseActivityFragment {

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ int f44472j = 0;

    /* JADX INFO: renamed from: a */
    public final C8543t f44473a = C8535l.m11031b(new C5066l(2));

    /* JADX INFO: renamed from: b */
    public AbstractC22751z4 f44474b;

    /* JADX INFO: renamed from: c */
    public EditorialGroupingEpoxyController f44475c;

    /* JADX INFO: renamed from: d */
    public final C9163d0 f44476d;

    /* JADX INFO: renamed from: e */
    public final C9163d0 f44477e;

    /* JADX INFO: renamed from: f */
    public C7745u f44478f;

    /* JADX INFO: renamed from: g */
    public C7746v f44479g;

    /* JADX INFO: renamed from: h */
    public C4059J0 f44480h;

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingViewFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C12428a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f44481a;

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
            f44481a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingViewFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12429b extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f44483b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12429b(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f44483b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f44483b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = EditorialGroupingViewFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingViewFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12430c extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C12430c() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return EditorialGroupingViewFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingViewFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12431d extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C12430c f44485a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12431d(C12430c c12430c) {
            super(0);
            this.f44485a = c12430c;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f44485a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingViewFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12432e extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f44486a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12432e(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f44486a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f44486a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingViewFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12433f extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f44487a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12433f(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f44487a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f44487a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingViewFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12434g extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f44489b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12434g(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f44489b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f44489b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = EditorialGroupingViewFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingViewFragment$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12435h extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C12435h() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return EditorialGroupingViewFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingViewFragment$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12436i extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C12435h f44491a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12436i(C12435h c12435h) {
            super(0);
            this.f44491a = c12435h;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f44491a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingViewFragment$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12437j extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f44492a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12437j(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f44492a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f44492a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.groupings.EditorialGroupingViewFragment$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12438k extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f44493a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12438k(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f44493a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f44493a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    public EditorialGroupingViewFragment() {
        C12430c c12430c = new C12430c();
        EnumC8536m enumC8536m = EnumC8536m.NONE;
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(enumC8536m, new C12431d(c12430c));
        C19966H c19966h = C19965G.f64588a;
        this.f44476d = C9009a0.m12306a(this, c19966h.mo26494b(EditorialGroupingPageViewModel.class), new C12432e(interfaceC8534kM11030a), new C12433f(interfaceC8534kM11030a), new C12434g(interfaceC8534kM11030a));
        InterfaceC8534k interfaceC8534kM11030a2 = C8535l.m11030a(enumC8536m, new C12436i(new C12435h()));
        this.f44477e = C9009a0.m12306a(this, c19966h.mo26494b(SocialBadgingViewModel.class), new C12437j(interfaceC8534kM11030a2), new C12438k(interfaceC8534kM11030a2), new C12429b(interfaceC8534kM11030a2));
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean adapterAllowsExternalRefresh() {
        return false;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p669h8.InterfaceC18885b
    public final RecyclerView getRecyclerView() {
        AbstractC22751z4 abstractC22751z4 = this.f44474b;
        if (abstractC22751z4 != null) {
            return abstractC22751z4.f75735a0;
        }
        C19981l.m26531m("binding");
        throw null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p669h8.InterfaceC18885b
    public final List<C18884a> getTitleScrollListenerViewBundles() {
        return (List) this.f44473a.getValue();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (bundle == null || !bundle.containsKey("saved_state_view_holders")) {
            m16362r1().onRestoreInstanceState(this.f44475c);
            return;
        }
        EditorialGroupingEpoxyController editorialGroupingEpoxyController = this.f44475c;
        if (editorialGroupingEpoxyController != null) {
            editorialGroupingEpoxyController.onRestoreInstanceState(bundle);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int i10 = 0;
        this.f44478f = new C7745u(this, i10);
        this.f44479g = new C7746v(this, i10);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C19981l.m26525g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        setPlayActivityFeatureName("new");
        this.f44474b = (AbstractC22751z4) C8878g.m11715d(inflater, R.layout.fragment_grouping, viewGroup, false, C8878g.f31039b);
        ActivityC9033t activityC9033tRequireActivity = requireActivity();
        C19981l.m26524f(activityC9033tRequireActivity, "requireActivity(...)");
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C7753b c7753b = new C7753b(viewLifecycleOwner, (SocialBadgingViewModel) this.f44477e.getValue());
        InterfaceC9131C viewLifecycleOwner2 = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        EditorialGroupingEpoxyController editorialGroupingEpoxyController = new EditorialGroupingEpoxyController(activityC9033tRequireActivity, c7753b, viewLifecycleOwner2);
        AbstractC22751z4 abstractC22751z4 = this.f44474b;
        if (abstractC22751z4 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        abstractC22751z4.f75735a0.setController(editorialGroupingEpoxyController);
        this.f44475c = editorialGroupingEpoxyController;
        AbstractC22751z4 abstractC22751z5 = this.f44474b;
        if (abstractC22751z5 != null) {
            return abstractC22751z5.f31017d;
        }
        C19981l.m26531m("binding");
        throw null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroyView() {
        super.onDestroyView();
        AbstractC22751z4 abstractC22751z4 = this.f44474b;
        if (abstractC22751z4 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        abstractC22751z4.f75735a0.m14892z0();
        this.f44475c = null;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onPause() {
        super.onPause();
        m16362r1().onSaveInstanceState(this.f44475c);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onSaveInstanceState(Bundle outState) {
        EditorialGroupingEpoxyController editorialGroupingEpoxyController;
        C19981l.m26525g(outState, "outState");
        super.onSaveInstanceState(outState);
        if (!isCurrentNavigationDestination() || (editorialGroupingEpoxyController = this.f44475c) == null) {
            return;
        }
        editorialGroupingEpoxyController.onSaveInstanceState(outState);
    }

    @Override // com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStart() {
        super.onStart();
        EditorialGroupingEpoxyController editorialGroupingEpoxyController = this.f44475c;
        if (editorialGroupingEpoxyController != null) {
            editorialGroupingEpoxyController.setImpressionLogger(getF27290a());
        }
        reload();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        ComposeView composeView;
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        AbstractC22751z4 abstractC22751z4 = this.f44474b;
        if (abstractC22751z4 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        ScrollInterceptingEpoxyRecyclerView groupingRecycler = abstractC22751z4.f75735a0;
        C19981l.m26524f(groupingRecycler, "groupingRecycler");
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C11934a.m16097d(groupingRecycler, viewLifecycleOwner, getFloatingElementsViewModel().getContainerBottomGradientOverlayColor(), true);
        View view2 = getView();
        BlurTarget blurTarget = view2 != null ? (BlurTarget) view2.findViewById(R.id.blur_target) : null;
        View view3 = getView();
        if (view3 != null && (composeView = (ComposeView) view3.findViewById(R.id.floating_app_bar_container)) != null) {
            composeView.setViewCompositionStrategy(InterfaceC21454i1.c.f69620a);
            composeView.setContent(new C1852h(-8775189, new C7714c(blurTarget), true));
        }
        m16362r1().withArguments(getArguments());
        m16364t1();
    }

    /* JADX INFO: renamed from: r1 */
    public final EditorialGroupingPageViewModel m16362r1() {
        return (EditorialGroupingPageViewModel) this.f44476d.getValue();
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void reload() {
        removeErrorPage();
        m16364t1();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadFromFavoriteUpdateEvent(C11954v0 newFavoriteStateItem) {
        C19981l.m26525g(newFavoriteStateItem, "newFavoriteStateItem");
        m16362r1().loadGroupingsPageResponse();
    }

    /* JADX INFO: renamed from: s1 */
    public final boolean m16363s1() {
        RecyclerView recyclerView = getRecyclerView();
        RecyclerView.AbstractC9405f adapter = recyclerView != null ? recyclerView.getAdapter() : null;
        C10451s c10451s = adapter instanceof C10451s ? (C10451s) adapter : null;
        return c10451s != null && c10451s.f38124l > 0;
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void showLoader(boolean z10) {
        C10451s adapter;
        if (z10) {
            EditorialGroupingEpoxyController editorialGroupingEpoxyController = this.f44475c;
            if (editorialGroupingEpoxyController != null && (adapter = editorialGroupingEpoxyController.getAdapter()) != null && adapter.f38124l > 0) {
                return;
            }
        } else {
            C4059J0 c4059j0 = this.f44480h;
            if (c4059j0 != null) {
                c4059j0.mo6280Q(new CancellationException("Loader is explicitly dismissed; cancel the Browse page request wait task."));
            }
        }
        super.showLoader(z10);
    }

    /* JADX INFO: renamed from: t1 */
    public final void m16364t1() {
        if (initLoadContent() && this.f44480h == null) {
            showLoader(true);
            C4059J0 c4059j0 = this.f44480h;
            if (c4059j0 != null) {
                c4059j0.mo6132a(new CancellationException("Reloading Browse page content; cancel the previous wait task"));
            }
            InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
            C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            C4059J0 c4059j0M6221c = C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner), null, null, new C7747w(2, null), 3);
            c4059j0M6221c.mo6129G(new C0701l0(this, 1));
            this.f44480h = c4059j0M6221c;
            C7745u c7745u = this.f44478f;
            if (c7745u != null) {
                m16362r1().loadGroupingsPageResponse().observe(getViewLifecycleOwner(), c7745u);
            } else {
                showLoader(false);
            }
            C7746v c7746v = this.f44479g;
            if (c7746v != null) {
                ((SocialBadgingViewModel) this.f44477e.getValue()).getSocialBadgingLiveResult().observe(getViewLifecycleOwner(), c7746v);
            }
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p669h8.InterfaceC18885b
    public final C11507I0.b getCallback() {
        return this;
    }
}
