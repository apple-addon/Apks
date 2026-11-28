package com.apple.android.music.listennow;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import com.airbnb.epoxy.AbstractC10449r;
import com.apple.android.music.mediaapi.models.Recommendation;
import com.apple.android.music.room.BaseMediaApiRoomFragment;
import com.apple.android.music.room.epoxy.BaseMediaApiRoomEpoxyController;
import com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p487Xa.C7753b;
import p803oi.InterfaceC21222a;
import p865s3.AbstractC23015a;
import p973ya.C25359k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m26487d2 = {"Lcom/apple/android/music/listennow/ListenNowRoomFragment;", "Lcom/apple/android/music/room/BaseMediaApiRoomFragment;", "Lcom/apple/android/music/mediaapi/models/Recommendation;", "Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ListenNowRoomFragment extends BaseMediaApiRoomFragment<Recommendation, BaseMediaApiRoomEpoxyController<Recommendation>> {

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ int f46360j = 0;

    /* JADX INFO: renamed from: g */
    public final C9163d0 f46361g;

    /* JADX INFO: renamed from: h */
    public boolean f46362h;

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowRoomFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13145a extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C13145a() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return ListenNowRoomFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowRoomFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13146b extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C13145a f46364a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13146b(C13145a c13145a) {
            super(0);
            this.f46364a = c13145a;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f46364a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowRoomFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13147c extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f46365a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13147c(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f46365a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f46365a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowRoomFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13148d extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f46366a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13148d(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f46366a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f46366a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowRoomFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13149e extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f46368b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13149e(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f46368b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f46368b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = ListenNowRoomFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public ListenNowRoomFragment() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C13146b(new C13145a()));
        this.f46361g = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(ListenNowRoomViewModel.class), new C13147c(interfaceC8534kM11030a), new C13148d(interfaceC8534kM11030a), new C13149e(interfaceC8534kM11030a));
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageContext() {
        return "Home";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageId() {
        return ((ListenNowRoomViewModel) this.f46361g.getValue()).getRecommendationId();
    }

    @Override // com.apple.android.music.room.BaseMediaApiRoomFragment, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C19981l.m26525g(inflater, "inflater");
        C9163d0 c9163d0 = this.f46361g;
        ListenNowRoomViewModel listenNowRoomViewModel = (ListenNowRoomViewModel) c9163d0.getValue();
        Bundle arguments = getArguments();
        listenNowRoomViewModel.setRecommendationId(arguments != null ? arguments.getString("adamId") : null);
        ListenNowRoomViewModel listenNowRoomViewModel2 = (ListenNowRoomViewModel) c9163d0.getValue();
        Bundle arguments2 = getArguments();
        listenNowRoomViewModel2.setRequestForceRefresh(arguments2 != null ? Boolean.valueOf(arguments2.getBoolean("intent_key_media_api_force_refresh")) : null);
        Bundle arguments3 = getArguments();
        boolean z10 = false;
        if (arguments3 != null && arguments3.getBoolean("intent_key_enable_animation")) {
            z10 = true;
        }
        this.f46362h = z10;
        return super.onCreateView(inflater, viewGroup, bundle);
    }

    @Override // com.apple.android.music.room.BaseMediaApiRoomFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        if (this.f46362h) {
            return;
        }
        getRecyclerView().setItemAnimator(null);
    }

    @Override // com.apple.android.music.room.BaseMediaApiRoomFragment
    /* JADX INFO: renamed from: r1 */
    public final AbstractC10449r mo16835r1(String str) {
        Context contextRequireContext = requireContext();
        C19981l.m26524f(contextRequireContext, "requireContext(...)");
        ListenNowRoomViewModel listenNowRoomViewModel = (ListenNowRoomViewModel) this.f46361g.getValue();
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C7753b c7753b = new C7753b(viewLifecycleOwner, m18826t1());
        InterfaceC9131C viewLifecycleOwner2 = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        return new ListenNowRoomEpoxyController(contextRequireContext, listenNowRoomViewModel, new C25359k(c7753b, viewLifecycleOwner2), str);
    }

    @Override // com.apple.android.music.room.BaseMediaApiRoomFragment
    /* JADX INFO: renamed from: u1 */
    public final BaseMediaApiRoomViewModel<Recommendation> mo16836u1() {
        return (ListenNowRoomViewModel) this.f46361g.getValue();
    }

    @Override // com.apple.android.music.room.BaseMediaApiRoomFragment
    /* JADX INFO: renamed from: z1 */
    public final void mo16837z1(Recommendation recommendation, Map map) {
        BaseMediaApiRoomEpoxyController baseMediaApiRoomEpoxyController;
        Recommendation recommendation2 = recommendation;
        if (this.f46362h && (baseMediaApiRoomEpoxyController = (BaseMediaApiRoomEpoxyController) this.f49913c) != null) {
            baseMediaApiRoomEpoxyController.addModelBuildListener(new C13170P(this));
        }
        super.mo16837z1(recommendation2, map);
    }
}
