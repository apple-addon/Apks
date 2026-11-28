package com.apple.android.music.common.fragment;

import H.C1151a;
import J3.I;
import Nj.C1699g;
import Nj.G;
import Nj.InterfaceC1721r0;
import Nj.J0;
import Nj.S;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import Qj.n0;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.C;
import androidx.lifecycle.K;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.C3241s;
import com.apple.android.music.R;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.I0;
import com.apple.android.music.figarometrics.events.ImpressionEvent;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.storeapi.stores.ConfigurationStore;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;", "Lcom/apple/android/music/common/BaseActivityFragment;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class TopNavigationEpoxyFragment extends BaseActivityFragment {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f41512e = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public J0 f41514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f41515c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MutableLiveData<Boolean> f41513a = new MutableLiveData<>(Boolean.FALSE);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashSet f41516d = new LinkedHashSet();

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.fragment.TopNavigationEpoxyFragment$loadContentOnStoreConfigurationAvailable$1", f = "TopNavigationEpoxyFragment.kt", l = {BR.isDescriptionVisible}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41517a;

        public a() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(2, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f41517a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                this.f41517a = 1;
                if (S.b(30000L, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends RecyclerView.s {
        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public final void a(RecyclerView recyclerView, int i10) {
            TopNavigationEpoxyFragment.this.f41513a.setValue(Boolean.valueOf(i10 != 0));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.fragment.TopNavigationEpoxyFragment$onViewCreated$2", f = "TopNavigationEpoxyFragment.kt", l = {85}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41519a;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.common.fragment.TopNavigationEpoxyFragment$onViewCreated$2$2", f = "TopNavigationEpoxyFragment.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<P9.a, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ TopNavigationEpoxyFragment f41521a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(TopNavigationEpoxyFragment topNavigationEpoxyFragment, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f41521a = topNavigationEpoxyFragment;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f41521a, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(P9.a aVar, Continuation<? super Unit> continuation) {
                return ((a) create(aVar, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                p020ai.r.b(obj);
                this.f41521a.u1();
                return Unit.f62964a;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements InterfaceC1832g<P9.a> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ n0 f41522a;

            /* JADX INFO: compiled from: MusicApp */
            public static final class a<T> implements InterfaceC1833h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ InterfaceC1833h f41523a;

                /* JADX INFO: renamed from: com.apple.android.music.common.fragment.TopNavigationEpoxyFragment$c$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MusicApp */
                @p150gi.e(c = "com.apple.android.music.common.fragment.TopNavigationEpoxyFragment$onViewCreated$2$invokeSuspend$$inlined$filter$1$2", f = "TopNavigationEpoxyFragment.kt", l = {50}, m = "emit")
                public static final class C0502a extends p150gi.c {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public /* synthetic */ Object f41524a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public int f41525b;

                    public C0502a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // p150gi.a
                    public final Object invokeSuspend(Object obj) {
                        this.f41524a = obj;
                        this.f41525b |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(InterfaceC1833h interfaceC1833h) {
                    this.f41523a = interfaceC1833h;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // Qj.InterfaceC1833h
                public final Object emit(Object obj, Continuation continuation) {
                    C0502a c0502a;
                    if (continuation instanceof C0502a) {
                        c0502a = (C0502a) continuation;
                        int i10 = c0502a.f41525b;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c0502a.f41525b = i10 - Integer.MIN_VALUE;
                        } else {
                            c0502a = new C0502a(continuation);
                        }
                    } else {
                        c0502a = new C0502a(continuation);
                    }
                    Object obj2 = c0502a.f41524a;
                    p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                    int i11 = c0502a.f41525b;
                    if (i11 == 0) {
                        p020ai.r.b(obj2);
                        if (((P9.a) obj).f15327a == com.apple.android.music.viewmodel.e.SOCIAL_ONBOARDED_CHANGED) {
                            c0502a.f41525b = 1;
                            if (this.f41523a.emit(obj, c0502a) == aVar) {
                                return aVar;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p020ai.r.b(obj2);
                    }
                    return Unit.f62964a;
                }
            }

            public b(n0 n0Var) {
                this.f41522a = n0Var;
            }

            @Override // Qj.InterfaceC1832g
            public final Object collect(InterfaceC1833h<? super P9.a> interfaceC1833h, Continuation continuation) {
                Object objCollect = this.f41522a.collect(new a(interfaceC1833h), continuation);
                return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
            }
        }

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TopNavigationEpoxyFragment.this.new c(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f41519a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                P9.f.f15333a.getClass();
                b bVar = new b(P9.f.f15342j);
                a aVar2 = new a(TopNavigationEpoxyFragment.this, null);
                this.f41519a = 1;
                if (Q0.k(bVar, aVar2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean adapterAllowsExternalRefresh() {
        return false;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
        return R.menu.app_bar_main;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final boolean isMetricImpressionEnabled() {
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public void onBottomSheetExpanded() {
        super.onBottomSheetExpanded();
        if (!getF48888h0() || this.f41515c) {
            return;
        }
        com.apple.android.music.metrics.b.B(getContext(), this.impressionLogger);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onDestroyView() {
        super.onDestroyView();
        J0 j10 = this.f41514b;
        if (j10 != null) {
            j10.a(null);
        }
        this.f41514b = null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public void onFragmentHidden(boolean z10) {
        super.onFragmentHidden(z10);
        this.f41515c = z10;
        if (z10 && getF48888h0()) {
            N8.d f26924a = getF26924a();
            com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
            if (f26924a == null) {
                return;
            }
            ArrayList arrayListF = f26924a.f();
            if (arrayListF.isEmpty()) {
                return;
            }
            N8.j.c().d(new ImpressionEvent(this, arrayListF));
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
        RecyclerView recyclerView = getRecyclerView();
        if (recyclerView != null) {
            recyclerView.j(new b());
        }
        C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        this.f41514b = C1699g.c(E.a.g(viewLifecycleOwner), null, null, new c(null), 3);
    }

    public final boolean r1() {
        RecyclerView recyclerView = getRecyclerView();
        RecyclerView.f adapter = recyclerView != null ? recyclerView.getAdapter() : null;
        C3241s c3241s = adapter instanceof C3241s ? (C3241s) adapter : null;
        return c3241s != null && c3241s.l > 0;
    }

    public final void s1(BagConfig bagConfig, p308oi.a<Unit> aVar) {
        LinkedHashSet linkedHashSet = this.f41516d;
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            I.a((InterfaceC1721r0) it.next(), "Reloading content; cancel the previous wait task");
        }
        C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        J0 j0C = C1699g.c(E.a.g(viewLifecycleOwner), null, null, new a(2, null), 3);
        linkedHashSet.add(j0C);
        j0C.G(new Q5.c(this, j0C));
        if (bagConfig == null) {
            bagConfig = C1151a.b();
        }
        if (bagConfig != null) {
            aVar.invoke();
            return;
        }
        final Y9.b bVar = new Y9.b(this, 1, aVar);
        if (getView() == null) {
            kotlin.jvm.internal.G.f62970a.b(getClass()).i();
            getViewLifecycleOwnerLiveData().observe(this, new K<C>() { // from class: com.apple.android.music.common.fragment.TopNavigationEpoxyFragment$onStoreConfigurationAvailable$1
                @Override // androidx.lifecycle.K
                public void onChanged(C viewLcOwner) {
                    kotlin.jvm.internal.l.g(viewLcOwner, "viewLcOwner");
                    this.this$0.getViewLifecycleOwnerLiveData().removeObserver(this);
                    TopNavigationEpoxyFragment topNavigationEpoxyFragment = this.this$0;
                    p308oi.l<BagConfig, Unit> lVar = bVar;
                    int i10 = TopNavigationEpoxyFragment.f41512e;
                    topNavigationEpoxyFragment.getClass();
                    ConfigurationStore.awaitBagConfigWithTimeout$default(D1.v.e().d(), E.a.g(viewLcOwner), lVar, new Aa.o(topNavigationEpoxyFragment, 2), 0L, 8, null);
                }
            });
        } else {
            kotlin.jvm.internal.G.f62970a.b(getClass()).i();
            C viewLifecycleOwner2 = getViewLifecycleOwner();
            kotlin.jvm.internal.l.f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
            ConfigurationStore.awaitBagConfigWithTimeout$default(D1.v.e().d(), E.a.g(viewLifecycleOwner2), bVar, new Aa.o(this, 2), 0L, 8, null);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a
    public final void scrollToTop() {
        RecyclerView recyclerView = getRecyclerView();
        if (recyclerView != null) {
            recyclerView.u0(0);
        }
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public void showLoader(boolean z10) {
        if (!z10) {
            Iterator it = this.f41516d.iterator();
            while (it.hasNext()) {
                I.a((InterfaceC1721r0) it.next(), "Loader is explicitly dismissed; cancel the page content wait task.");
            }
        }
        super.showLoader(z10);
    }

    public final void t1(final p308oi.a<Unit> aVar) {
        MutableLiveData<Boolean> mutableLiveData = this.f41513a;
        if (kotlin.jvm.internal.l.c(mutableLiveData.getValue(), Boolean.TRUE)) {
            mutableLiveData.observe(getViewLifecycleOwner(), new K<Boolean>() { // from class: com.apple.android.music.common.fragment.TopNavigationEpoxyFragment$onScrollIdle$1
                @Override // androidx.lifecycle.K
                public void onChanged(Boolean isScrolling) {
                    if (kotlin.jvm.internal.l.c(isScrolling, Boolean.TRUE)) {
                        return;
                    }
                    this.this$0.f41513a.removeObserver(this);
                    aVar.invoke();
                }
            });
        } else {
            aVar.invoke();
        }
    }

    public abstract void u1();

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final I0.b getCallback() {
        return this;
    }
}
