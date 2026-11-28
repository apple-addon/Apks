package com.apple.android.music.listennow;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.a0;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.apple.android.music.mediaapi.models.Recommendation;
import com.apple.android.music.room.BaseMediaApiRoomFragment;
import com.apple.android.music.room.epoxy.BaseMediaApiRoomEpoxyController;
import com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/listennow/ListenNowRoomFragment;", "Lcom/apple/android/music/room/BaseMediaApiRoomFragment;", "Lcom/apple/android/music/mediaapi/models/Recommendation;", "Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ListenNowRoomFragment extends BaseMediaApiRoomFragment<Recommendation, BaseMediaApiRoomEpoxyController<Recommendation>> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f45126j = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d0 f45127g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f45128h;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public a() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return ListenNowRoomFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ a f45130a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(a aVar) {
            super(0);
            this.f45130a = aVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f45130a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f45131a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(p020ai.k kVar) {
            super(0);
            this.f45131a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f45131a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f45132a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(p020ai.k kVar) {
            super(0);
            this.f45132a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f45132a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f45134b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(p020ai.k kVar) {
            super(0);
            this.f45134b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f45134b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = ListenNowRoomFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public ListenNowRoomFragment() {
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new b(new a()));
        this.f45127g = a0.a(this, kotlin.jvm.internal.G.f62970a.b(ListenNowRoomViewModel.class), new c(kVarA), new d(kVarA), new e(kVarA));
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageContext() {
        return "Home";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageId() {
        return ((ListenNowRoomViewModel) this.f45127g.getValue()).getRecommendationId();
    }

    @Override // com.apple.android.music.room.BaseMediaApiRoomFragment, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.l.g(inflater, "inflater");
        d0 d0Var = this.f45127g;
        ListenNowRoomViewModel listenNowRoomViewModel = (ListenNowRoomViewModel) d0Var.getValue();
        Bundle arguments = getArguments();
        listenNowRoomViewModel.setRecommendationId(arguments != null ? arguments.getString("adamId") : null);
        ListenNowRoomViewModel listenNowRoomViewModel2 = (ListenNowRoomViewModel) d0Var.getValue();
        Bundle arguments2 = getArguments();
        listenNowRoomViewModel2.setRequestForceRefresh(arguments2 != null ? Boolean.valueOf(arguments2.getBoolean("intent_key_media_api_force_refresh")) : null);
        Bundle arguments3 = getArguments();
        boolean z10 = false;
        if (arguments3 != null && arguments3.getBoolean("intent_key_enable_animation")) {
            z10 = true;
        }
        this.f45128h = z10;
        return super.onCreateView(inflater, viewGroup, bundle);
    }

    @Override // com.apple.android.music.room.BaseMediaApiRoomFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
        if (this.f45128h) {
            return;
        }
        getRecyclerView().setItemAnimator(null);
    }

    @Override // com.apple.android.music.room.BaseMediaApiRoomFragment
    public final com.airbnb.epoxy.r r1(String str) {
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
        ListenNowRoomViewModel listenNowRoomViewModel = (ListenNowRoomViewModel) this.f45127g.getValue();
        androidx.lifecycle.C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        Xa.b bVar = new Xa.b(viewLifecycleOwner, t1());
        androidx.lifecycle.C viewLifecycleOwner2 = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        return new ListenNowRoomEpoxyController(contextRequireContext, listenNowRoomViewModel, new ya.k(bVar, viewLifecycleOwner2), str);
    }

    @Override // com.apple.android.music.room.BaseMediaApiRoomFragment
    public final BaseMediaApiRoomViewModel<Recommendation> u1() {
        return (ListenNowRoomViewModel) this.f45127g.getValue();
    }

    @Override // com.apple.android.music.room.BaseMediaApiRoomFragment
    public final void z1(Recommendation recommendation, Map map) {
        BaseMediaApiRoomEpoxyController baseMediaApiRoomEpoxyController;
        Recommendation recommendation2 = recommendation;
        if (this.f45128h && (baseMediaApiRoomEpoxyController = (BaseMediaApiRoomEpoxyController) this.f48555c) != null) {
            baseMediaApiRoomEpoxyController.addModelBuildListener(new P(this));
        }
        super.z1(recommendation2, map);
    }
}
