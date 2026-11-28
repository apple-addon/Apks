package com.apple.android.music.social.fragments;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.compose.p555ui.platform.ComposeView;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p151H0.C1853i;
import p170I.C2141q0;
import p293O.C4198b0;
import p568bc.C9920e;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p808p1.InterfaceC21454i1;
import p865s3.AbstractC23015a;
import p943x2.C24875T;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, m26487d2 = {"Lcom/apple/android/music/social/fragments/SocialProfileFollowRequestsFragment;", "Lcom/apple/android/music/common/BaseActivityFragment;", "<init>", "()V", "Lcom/apple/android/music/social/viewmodel/b;", "uiState", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SocialProfileFollowRequestsFragment extends BaseActivityFragment {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f51430b = 0;

    /* JADX INFO: renamed from: a */
    public final C9163d0 f51431a;

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15132a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
        public C15132a() {
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C9920e.m14195b(false, C1853i.m3073c(1631636373, true, new C15164n(SocialProfileFollowRequestsFragment.this), interfaceC25604n2), interfaceC25604n2, 48, 1);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15133b extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C15133b() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return SocialProfileFollowRequestsFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15134c extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C15133b f51434a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15134c(C15133b c15133b) {
            super(0);
            this.f51434a = c15133b;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f51434a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15135d extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f51435a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15135d(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f51435a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f51435a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15136e extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f51436a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15136e(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f51436a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f51436a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    public SocialProfileFollowRequestsFragment() {
        C2141q0 c2141q0 = new C2141q0(this, 5);
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C15134c(new C15133b()));
        this.f51431a = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(SocialProfileFollowViewModel.class), new C15135d(interfaceC8534kM11030a), new C15136e(interfaceC8534kM11030a), c2141q0);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageContext() {
        return "SocialOnBoarding";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageId() {
        return "AppleMusicFriends-FindFriends";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageType() {
        return "Picker";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Window window;
        C19981l.m26525g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        ActivityC9033t activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            C24875T.m30975a(window, false);
        }
        Context contextRequireContext = requireContext();
        C19981l.m26524f(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 6, 0);
        composeView.setViewCompositionStrategy(InterfaceC21454i1.c.f69620a);
        composeView.setContent(new C1852h(738889859, new C15132a(), true));
        return composeView;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        m19140r1().getActionFailed().observe(getViewLifecycleOwner(), new C15137xc13a7325(new C4198b0(view, 4, this)));
        m19140r1().loadFollowRequests();
    }

    /* JADX INFO: renamed from: r1 */
    public final SocialProfileFollowViewModel m19140r1() {
        return (SocialProfileFollowViewModel) this.f51431a.getValue();
    }
}
