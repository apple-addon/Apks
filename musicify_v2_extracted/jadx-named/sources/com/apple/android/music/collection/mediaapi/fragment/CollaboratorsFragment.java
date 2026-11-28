package com.apple.android.music.collection.mediaapi.fragment;

import ai.C8535l;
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
import androidx.fragment.app.AbstractC8989G;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView;
import com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.C11934a;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p010Aa.C0103i;
import p149Gj.C1708A;
import p151H0.C1852h;
import p151H0.C1853i;
import p234L0.C3414g;
import p568bc.C9920e;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p808p1.InterfaceC21454i1;
import p829q8.AbstractC22095N4;
import p865s3.AbstractC23015a;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/collection/mediaapi/fragment/CollaboratorsFragment;", "Lcom/apple/android/music/common/BaseActivityFragment;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class CollaboratorsFragment extends BaseActivityFragment {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f39869c = 0;

    /* JADX INFO: renamed from: a */
    public ExclusiveViewPoolEpoxyRecyclerView f39870a;

    /* JADX INFO: renamed from: b */
    public final C9163d0 f39871b;

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.CollaboratorsFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10798a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC22095N4 f39872a;

        public C10798a(AbstractC22095N4 abstractC22095N4) {
            this.f39872a = abstractC22095N4;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C9920e.m14195b(false, C1853i.m3073c(1454422770, true, new C11038y(this.f39872a), interfaceC25604n2), interfaceC25604n2, 48, 1);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.CollaboratorsFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10799b extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C10799b() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return CollaboratorsFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.CollaboratorsFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10800c extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C10799b f39874a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10800c(C10799b c10799b) {
            super(0);
            this.f39874a = c10799b;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f39874a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.CollaboratorsFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10801d extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f39875a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10801d(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f39875a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f39875a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.CollaboratorsFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10802e extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f39876a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10802e(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f39876a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f39876a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.CollaboratorsFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10803f extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f39878b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10803f(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f39878b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f39878b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = CollaboratorsFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public CollaboratorsFragment() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C10800c(new C10799b()));
        this.f39871b = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(ManageCollabViewModel.class), new C10801d(interfaceC8534kM11030a), new C10802e(interfaceC8534kM11030a), new C10803f(interfaceC8534kM11030a));
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C19981l.m26525g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        ViewDataBinding viewDataBindingM11715d = C8878g.m11715d(inflater, R.layout.fragment_manage_collaborators, viewGroup, false, C8878g.f31039b);
        AbstractC22095N4 abstractC22095N4 = (AbstractC22095N4) viewDataBindingM11715d;
        ComposeView composeView = abstractC22095N4.f72334a0;
        composeView.setViewCompositionStrategy(InterfaceC21454i1.c.f69620a);
        composeView.setContent(new C1852h(1411074756, new C10798a(abstractC22095N4), true));
        C19981l.m26524f(viewDataBindingM11715d, "apply(...)");
        AbstractC22095N4 abstractC22095N5 = (AbstractC22095N4) viewDataBindingM11715d;
        m15474r1().parseArguments(getArguments());
        View view = abstractC22095N5.f31017d;
        this.rootView = view instanceof ViewGroup ? (ViewGroup) view : null;
        abstractC22095N5.f72332Y.setVisibility(8);
        abstractC22095N5.f72336c0.setVisibility(8);
        ExclusiveViewPoolEpoxyRecyclerView recyclerView = abstractC22095N5.f72338e0;
        this.f39870a = recyclerView;
        Context contextRequireContext = requireContext();
        C19981l.m26524f(contextRequireContext, "requireContext(...)");
        CollaboratorsEpoxyController collaboratorsEpoxyController = new CollaboratorsEpoxyController(contextRequireContext, m15474r1());
        ExclusiveViewPoolEpoxyRecyclerView exclusiveViewPoolEpoxyRecyclerView = this.f39870a;
        if (exclusiveViewPoolEpoxyRecyclerView != null) {
            exclusiveViewPoolEpoxyRecyclerView.setController(collaboratorsEpoxyController);
        }
        C19981l.m26524f(recyclerView, "recyclerView");
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        AbstractC9138H<Integer> containerBottomGradientOverlayColor = getFloatingElementsViewModel().getContainerBottomGradientOverlayColor();
        String title = m15474r1().getPlaylistCollectionItemView().getTitle();
        C11934a.m16097d(recyclerView, viewLifecycleOwner, containerBottomGradientOverlayColor, title == null || C1708A.m2860Q(title) || isTablet());
        m15474r1().getCollaboratorsListReadOnly();
        m15474r1().getCollaboratorsListLiveData().observe(getViewLifecycleOwner(), new CollaboratorsFragment$sam$androidx_lifecycle_Observer$0(new C0103i(collaboratorsEpoxyController, 3, this)));
        m15474r1().getCollabActionsLiveData().observe(getViewLifecycleOwner(), new CollaboratorsFragment$sam$androidx_lifecycle_Observer$0(new C3414g(this, 3)));
        return this.rootView;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroy() {
        super.onDestroy();
        Objects.toString(m15474r1().getResultBundle());
        if (m15474r1().getResultBundle() != null) {
            AbstractC8989G parentFragmentManager = getParentFragmentManager();
            Bundle resultBundle = m15474r1().getResultBundle();
            C19981l.m26522d(resultBundle);
            parentFragmentManager.m12189g0("refreshcollabkey", resultBundle);
        }
        AbstractC8989G.o oVarRemove = getParentFragmentManager().f31349l.remove("refreshcollabkey");
        if (oVarRemove != null) {
            oVarRemove.f31378a.mo12772d(oVarRemove.f31380c);
        }
        AbstractC8989G.m12151M(2);
    }

    /* JADX INFO: renamed from: r1 */
    public final ManageCollabViewModel m15474r1() {
        return (ManageCollabViewModel) this.f39871b.getValue();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void observeChangesForNavigationFragment() {
    }
}
