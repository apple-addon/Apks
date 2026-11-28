package com.apple.android.music.groupings;

import Ck.l0;
import Nj.C1699g;
import Nj.J0;
import X8.C2719c;
import X8.C2736u;
import X8.C2737v;
import X8.C2738w;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.a0;
import androidx.lifecycle.C;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.C3241s;
import com.apple.android.music.R;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.I0;
import com.apple.android.music.common.U0;
import com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView;
import com.apple.android.music.common.v0;
import com.apple.android.music.viewmodel.SocialBadgingViewModel;
import eightbitlab.com.blurview.BlurTarget;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.H;
import kotlin.jvm.internal.n;
import p020ai.l;
import p020ai.m;
import p020ai.t;
import p312p1.i1;
import p338q8.AbstractC6226z4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/groupings/EditorialGroupingViewFragment;", "Lcom/apple/android/music/common/BaseActivityFragment;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EditorialGroupingViewFragment extends BaseActivityFragment {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f43256j = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f43257a = l.b(new Rb.l(2));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AbstractC6226z4 f43258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public EditorialGroupingEpoxyController f43259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d0 f43260d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d0 f43261e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C2736u f43262f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C2737v f43263g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public J0 f43264h;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f43265a;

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
            f43265a = iArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f43267b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(p020ai.k kVar) {
            super(0);
            this.f43267b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f43267b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = EditorialGroupingViewFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends n implements p308oi.a<ComponentCallbacksC2867o> {
        public c() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return EditorialGroupingViewFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ c f43269a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(c cVar) {
            super(0);
            this.f43269a = cVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f43269a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f43270a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(p020ai.k kVar) {
            super(0);
            this.f43270a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f43270a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f43271a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(p020ai.k kVar) {
            super(0);
            this.f43271a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f43271a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f43273b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(p020ai.k kVar) {
            super(0);
            this.f43273b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f43273b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = EditorialGroupingViewFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends n implements p308oi.a<ComponentCallbacksC2867o> {
        public h() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return EditorialGroupingViewFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ h f43275a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(h hVar) {
            super(0);
            this.f43275a = hVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f43275a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f43276a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(p020ai.k kVar) {
            super(0);
            this.f43276a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f43276a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f43277a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(p020ai.k kVar) {
            super(0);
            this.f43277a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f43277a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    public EditorialGroupingViewFragment() {
        c cVar = new c();
        m mVar = m.NONE;
        p020ai.k kVarA = l.a(mVar, new d(cVar));
        H h3 = G.f62970a;
        this.f43260d = a0.a(this, h3.b(EditorialGroupingPageViewModel.class), new e(kVarA), new f(kVarA), new g(kVarA));
        p020ai.k kVarA2 = l.a(mVar, new i(new h()));
        this.f43261e = a0.a(this, h3.b(SocialBadgingViewModel.class), new j(kVarA2), new k(kVarA2), new b(kVarA2));
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean adapterAllowsExternalRefresh() {
        return false;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final RecyclerView getRecyclerView() {
        AbstractC6226z4 abstractC6226z4 = this.f43258b;
        if (abstractC6226z4 != null) {
            return abstractC6226z4.f74027a0;
        }
        kotlin.jvm.internal.l.m("binding");
        throw null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final List<p160h8.a> getTitleScrollListenerViewBundles() {
        return (List) this.f43257a.getValue();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (bundle == null || !bundle.containsKey("saved_state_view_holders")) {
            r1().onRestoreInstanceState(this.f43259c);
            return;
        }
        EditorialGroupingEpoxyController editorialGroupingEpoxyController = this.f43259c;
        if (editorialGroupingEpoxyController != null) {
            editorialGroupingEpoxyController.onRestoreInstanceState(bundle);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int i10 = 0;
        this.f43262f = new C2736u(this, i10);
        this.f43263g = new C2737v(this, i10);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.l.g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        setPlayActivityFeatureName("new");
        this.f43258b = (AbstractC6226z4) androidx.databinding.g.d(inflater, R.layout.fragment_grouping, viewGroup, false, androidx.databinding.g.f30585b);
        ActivityC2871t activityC2871tRequireActivity = requireActivity();
        kotlin.jvm.internal.l.f(activityC2871tRequireActivity, "requireActivity(...)");
        C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        Xa.b bVar = new Xa.b(viewLifecycleOwner, (SocialBadgingViewModel) this.f43261e.getValue());
        C viewLifecycleOwner2 = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        EditorialGroupingEpoxyController editorialGroupingEpoxyController = new EditorialGroupingEpoxyController(activityC2871tRequireActivity, bVar, viewLifecycleOwner2);
        AbstractC6226z4 abstractC6226z4 = this.f43258b;
        if (abstractC6226z4 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        abstractC6226z4.f74027a0.setController(editorialGroupingEpoxyController);
        this.f43259c = editorialGroupingEpoxyController;
        AbstractC6226z4 abstractC6226z5 = this.f43258b;
        if (abstractC6226z5 != null) {
            return abstractC6226z5.f30564d;
        }
        kotlin.jvm.internal.l.m("binding");
        throw null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
        super.onDestroyView();
        AbstractC6226z4 abstractC6226z4 = this.f43258b;
        if (abstractC6226z4 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        abstractC6226z4.f74027a0.z0();
        this.f43259c = null;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPause() {
        super.onPause();
        r1().onSaveInstanceState(this.f43259c);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(Bundle outState) {
        EditorialGroupingEpoxyController editorialGroupingEpoxyController;
        kotlin.jvm.internal.l.g(outState, "outState");
        super.onSaveInstanceState(outState);
        if (!isCurrentNavigationDestination() || (editorialGroupingEpoxyController = this.f43259c) == null) {
            return;
        }
        editorialGroupingEpoxyController.onSaveInstanceState(outState);
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
        super.onStart();
        EditorialGroupingEpoxyController editorialGroupingEpoxyController = this.f43259c;
        if (editorialGroupingEpoxyController != null) {
            editorialGroupingEpoxyController.setImpressionLogger(getF26924a());
        }
        reload();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        ComposeView composeView;
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
        AbstractC6226z4 abstractC6226z4 = this.f43258b;
        if (abstractC6226z4 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        ScrollInterceptingEpoxyRecyclerView groupingRecycler = abstractC6226z4.f74027a0;
        kotlin.jvm.internal.l.f(groupingRecycler, "groupingRecycler");
        C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.d(groupingRecycler, viewLifecycleOwner, getFloatingElementsViewModel().getContainerBottomGradientOverlayColor(), true);
        View view2 = getView();
        BlurTarget blurTarget = view2 != null ? (BlurTarget) view2.findViewById(R.id.blur_target) : null;
        View view3 = getView();
        if (view3 != null && (composeView = (ComposeView) view3.findViewById(R.id.floating_app_bar_container)) != null) {
            composeView.setViewCompositionStrategy(i1.c.f67935a);
            composeView.setContent(new H0.h(-8775189, new C2719c(blurTarget), true));
        }
        r1().withArguments(getArguments());
        t1();
    }

    public final EditorialGroupingPageViewModel r1() {
        return (EditorialGroupingPageViewModel) this.f43260d.getValue();
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void reload() {
        removeErrorPage();
        t1();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadFromFavoriteUpdateEvent(v0 newFavoriteStateItem) {
        kotlin.jvm.internal.l.g(newFavoriteStateItem, "newFavoriteStateItem");
        r1().loadGroupingsPageResponse();
    }

    public final boolean s1() {
        RecyclerView recyclerView = getRecyclerView();
        RecyclerView.f adapter = recyclerView != null ? recyclerView.getAdapter() : null;
        C3241s c3241s = adapter instanceof C3241s ? (C3241s) adapter : null;
        return c3241s != null && c3241s.l > 0;
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void showLoader(boolean z10) {
        C3241s adapter;
        if (z10) {
            EditorialGroupingEpoxyController editorialGroupingEpoxyController = this.f43259c;
            if (editorialGroupingEpoxyController != null && (adapter = editorialGroupingEpoxyController.getAdapter()) != null && adapter.l > 0) {
                return;
            }
        } else {
            J0 j10 = this.f43264h;
            if (j10 != null) {
                j10.Q(new CancellationException("Loader is explicitly dismissed; cancel the Browse page request wait task."));
            }
        }
        super.showLoader(z10);
    }

    public final void t1() {
        if (initLoadContent() && this.f43264h == null) {
            showLoader(true);
            J0 j10 = this.f43264h;
            if (j10 != null) {
                j10.a(new CancellationException("Reloading Browse page content; cancel the previous wait task"));
            }
            C viewLifecycleOwner = getViewLifecycleOwner();
            kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            J0 j0C = C1699g.c(E.a.g(viewLifecycleOwner), null, null, new C2738w(2, null), 3);
            j0C.G(new l0(this, 1));
            this.f43264h = j0C;
            C2736u c2736u = this.f43262f;
            if (c2736u != null) {
                r1().loadGroupingsPageResponse().observe(getViewLifecycleOwner(), c2736u);
            } else {
                showLoader(false);
            }
            C2737v c2737v = this.f43263g;
            if (c2737v != null) {
                ((SocialBadgingViewModel) this.f43261e.getValue()).getSocialBadgingLiveResult().observe(getViewLifecycleOwner(), c2737v);
            }
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final I0.b getCallback() {
        return this;
    }
}
