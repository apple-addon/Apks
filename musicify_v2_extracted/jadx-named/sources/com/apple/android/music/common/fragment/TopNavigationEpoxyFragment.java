package com.apple.android.music.common.fragment;

import ai.C8541r;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9141K;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.C10451s;
import com.apple.android.music.R;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.C11507I0;
import com.apple.android.music.figarometrics.events.ImpressionEvent;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.storeapi.stores.ConfigurationStore;
import com.apple.android.music.viewmodel.EnumC15618e;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p010Aa.C0109o;
import p067D1.C0767v;
import p087E.C0911a;
import p150H.C1787a;
import p195J3.C2460I;
import p282N8.C3932d;
import p282N8.C3938j;
import p292Nj.C4059J0;
import p292Nj.C4075S;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p324P9.C4589a;
import p324P9.C4594f;
import p341Q5.C4730c;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4879n0;
import p507Y9.C7951b;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;", "Lcom/apple/android/music/common/BaseActivityFragment;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public abstract class TopNavigationEpoxyFragment extends BaseActivityFragment {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f42705e = 0;

    /* JADX INFO: renamed from: b */
    public C4059J0 f42707b;

    /* JADX INFO: renamed from: c */
    public boolean f42708c;

    /* JADX INFO: renamed from: a */
    public final MutableLiveData<Boolean> f42706a = new MutableLiveData<>(Boolean.FALSE);

    /* JADX INFO: renamed from: d */
    public final LinkedHashSet f42709d = new LinkedHashSet();

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.TopNavigationEpoxyFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.fragment.TopNavigationEpoxyFragment$loadContentOnStoreConfigurationAvailable$1", m24904f = "TopNavigationEpoxyFragment.kt", m24905l = {C13449BR.isDescriptionVisible}, m24906m = "invokeSuspend")
    public static final class C11880a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f42710a;

        public C11880a() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11880a(2, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11880a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f42710a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f42710a = 1;
                if (C4075S.m6178b(30000L, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.TopNavigationEpoxyFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11881b extends RecyclerView.AbstractC9418s {
        public C11881b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9418s
        /* JADX INFO: renamed from: a */
        public final void mo13322a(RecyclerView recyclerView, int i10) {
            TopNavigationEpoxyFragment.this.f42706a.setValue(Boolean.valueOf(i10 != 0));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.fragment.TopNavigationEpoxyFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.fragment.TopNavigationEpoxyFragment$onViewCreated$2", m24904f = "TopNavigationEpoxyFragment.kt", m24905l = {85}, m24906m = "invokeSuspend")
    public static final class C11882c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f42712a;

        /* JADX INFO: renamed from: com.apple.android.music.common.fragment.TopNavigationEpoxyFragment$c$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.common.fragment.TopNavigationEpoxyFragment$onViewCreated$2$2", m24904f = "TopNavigationEpoxyFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<C4589a, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ TopNavigationEpoxyFragment f42714a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(TopNavigationEpoxyFragment topNavigationEpoxyFragment, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f42714a = topNavigationEpoxyFragment;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f42714a, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(C4589a c4589a, Continuation<? super Unit> continuation) {
                return ((a) create(c4589a, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                this.f42714a.mo16044u1();
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.common.fragment.TopNavigationEpoxyFragment$c$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements InterfaceC4864g<C4589a> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC4879n0 f42715a;

            /* JADX INFO: renamed from: com.apple.android.music.common.fragment.TopNavigationEpoxyFragment$c$b$a */
            /* JADX INFO: compiled from: MusicApp */
            public static final class a<T> implements InterfaceC4866h {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceC4866h f42716a;

                /* JADX INFO: renamed from: com.apple.android.music.common.fragment.TopNavigationEpoxyFragment$c$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MusicApp */
                @InterfaceC18777e(m24903c = "com.apple.android.music.common.fragment.TopNavigationEpoxyFragment$onViewCreated$2$invokeSuspend$$inlined$filter$1$2", m24904f = "TopNavigationEpoxyFragment.kt", m24905l = {50}, m24906m = "emit")
                public static final class C26164a extends AbstractC18775c {

                    /* JADX INFO: renamed from: a */
                    public /* synthetic */ Object f42717a;

                    /* JADX INFO: renamed from: b */
                    public int f42718b;

                    public C26164a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // gi.AbstractC18773a
                    public final Object invokeSuspend(Object obj) {
                        this.f42717a = obj;
                        this.f42718b |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(InterfaceC4866h interfaceC4866h) {
                    this.f42716a = interfaceC4866h;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p355Qj.InterfaceC4866h
                public final Object emit(Object obj, Continuation continuation) {
                    C26164a c26164a;
                    if (continuation instanceof C26164a) {
                        c26164a = (C26164a) continuation;
                        int i10 = c26164a.f42718b;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c26164a.f42718b = i10 - Integer.MIN_VALUE;
                        } else {
                            c26164a = new C26164a(continuation);
                        }
                    } else {
                        c26164a = new C26164a(continuation);
                    }
                    Object obj2 = c26164a.f42717a;
                    EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                    int i11 = c26164a.f42718b;
                    if (i11 == 0) {
                        C8541r.m11034b(obj2);
                        if (((C4589a) obj).f15516a == EnumC15618e.SOCIAL_ONBOARDED_CHANGED) {
                            c26164a.f42718b = 1;
                            if (this.f42716a.emit(obj, c26164a) == enumC18475a) {
                                return enumC18475a;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C8541r.m11034b(obj2);
                    }
                    return Unit.f64582a;
                }
            }

            public b(InterfaceC4879n0 interfaceC4879n0) {
                this.f42715a = interfaceC4879n0;
            }

            @Override // p355Qj.InterfaceC4864g
            public final Object collect(InterfaceC4866h<? super C4589a> interfaceC4866h, Continuation continuation) {
                Object objCollect = this.f42715a.collect(new a(interfaceC4866h), continuation);
                return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
            }
        }

        public C11882c(Continuation<? super C11882c> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TopNavigationEpoxyFragment.this.new C11882c(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11882c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f42712a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C4594f.f15522a.getClass();
                b bVar = new b(C4594f.f15531j);
                a aVar = new a(TopNavigationEpoxyFragment.this, null);
                this.f42712a = 1;
                if (C12947Q0.m16681k(bVar, aVar, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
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

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final boolean isMetricImpressionEnabled() {
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public void onBottomSheetExpanded() {
        super.onBottomSheetExpanded();
        if (!getF50253h0() || this.f42708c) {
            return;
        }
        EnumC13331b.m16895B(getContext(), this.impressionLogger);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public void onDestroyView() {
        super.onDestroyView();
        C4059J0 c4059j0 = this.f42707b;
        if (c4059j0 != null) {
            c4059j0.mo6132a(null);
        }
        this.f42707b = null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public void onFragmentHidden(boolean z10) {
        super.onFragmentHidden(z10);
        this.f42708c = z10;
        if (z10 && getF50253h0()) {
            C3932d f27290a = getF27290a();
            EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
            if (f27290a == null) {
                return;
            }
            ArrayList arrayListMo6033f = f27290a.mo6033f();
            if (arrayListMo6033f.isEmpty()) {
                return;
            }
            C3938j.m6044c().m6046d(new ImpressionEvent(this, arrayListMo6033f));
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public void onViewCreated(View view, Bundle bundle) {
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        RecyclerView recyclerView = getRecyclerView();
        if (recyclerView != null) {
            recyclerView.m13478j(new C11881b());
        }
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        this.f42707b = C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner), null, null, new C11882c(null), 3);
    }

    /* JADX INFO: renamed from: r1 */
    public final boolean m16041r1() {
        RecyclerView recyclerView = getRecyclerView();
        RecyclerView.AbstractC9405f adapter = recyclerView != null ? recyclerView.getAdapter() : null;
        C10451s c10451s = adapter instanceof C10451s ? (C10451s) adapter : null;
        return c10451s != null && c10451s.f38124l > 0;
    }

    /* JADX INFO: renamed from: s1 */
    public final void m16042s1(BagConfig bagConfig, InterfaceC21222a<Unit> interfaceC21222a) {
        LinkedHashSet linkedHashSet = this.f42709d;
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            C2460I.m3873a((InterfaceC4124r0) it.next(), "Reloading content; cancel the previous wait task");
        }
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C4059J0 c4059j0M6221c = C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner), null, null, new C11880a(2, null), 3);
        linkedHashSet.add(c4059j0M6221c);
        c4059j0M6221c.mo6129G(new C4730c(this, c4059j0M6221c));
        if (bagConfig == null) {
            bagConfig = C1787a.m3016b();
        }
        if (bagConfig != null) {
            interfaceC21222a.invoke();
            return;
        }
        final C7951b c7951b = new C7951b(this, 1, interfaceC21222a);
        if (getView() == null) {
            C19965G.f64588a.mo26494b(getClass()).mo26515i();
            getViewLifecycleOwnerLiveData().observe(this, new InterfaceC9141K<InterfaceC9131C>() { // from class: com.apple.android.music.common.fragment.TopNavigationEpoxyFragment$onStoreConfigurationAvailable$1
                @Override // androidx.lifecycle.InterfaceC9141K
                public void onChanged(InterfaceC9131C viewLcOwner) {
                    C19981l.m26525g(viewLcOwner, "viewLcOwner");
                    this.this$0.getViewLifecycleOwnerLiveData().removeObserver(this);
                    TopNavigationEpoxyFragment topNavigationEpoxyFragment = this.this$0;
                    InterfaceC21233l<BagConfig, Unit> interfaceC21233l = c7951b;
                    int i10 = TopNavigationEpoxyFragment.f42705e;
                    topNavigationEpoxyFragment.getClass();
                    ConfigurationStore.awaitBagConfigWithTimeout$default(C0767v.m1394e().m26792d(), C0911a.m1575g(viewLcOwner), interfaceC21233l, new C0109o(topNavigationEpoxyFragment, 2), 0L, 8, null);
                }
            });
        } else {
            C19965G.f64588a.mo26494b(getClass()).mo26515i();
            InterfaceC9131C viewLifecycleOwner2 = getViewLifecycleOwner();
            C19981l.m26524f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
            ConfigurationStore.awaitBagConfigWithTimeout$default(C0767v.m1394e().m26792d(), C0911a.m1575g(viewLifecycleOwner2), c7951b, new C0109o(this, 2), 0L, 8, null);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a
    public final void scrollToTop() {
        RecyclerView recyclerView = getRecyclerView();
        if (recyclerView != null) {
            recyclerView.m13499u0(0);
        }
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public void showLoader(boolean z10) {
        if (!z10) {
            Iterator it = this.f42709d.iterator();
            while (it.hasNext()) {
                C2460I.m3873a((InterfaceC4124r0) it.next(), "Loader is explicitly dismissed; cancel the page content wait task.");
            }
        }
        super.showLoader(z10);
    }

    /* JADX INFO: renamed from: t1 */
    public final void m16043t1(final InterfaceC21222a<Unit> interfaceC21222a) {
        MutableLiveData<Boolean> mutableLiveData = this.f42706a;
        if (C19981l.m26521c(mutableLiveData.getValue(), Boolean.TRUE)) {
            mutableLiveData.observe(getViewLifecycleOwner(), new InterfaceC9141K<Boolean>() { // from class: com.apple.android.music.common.fragment.TopNavigationEpoxyFragment$onScrollIdle$1
                @Override // androidx.lifecycle.InterfaceC9141K
                public void onChanged(Boolean isScrolling) {
                    if (C19981l.m26521c(isScrolling, Boolean.TRUE)) {
                        return;
                    }
                    this.this$0.f42706a.removeObserver(this);
                    interfaceC21222a.invoke();
                }
            });
        } else {
            interfaceC21222a.invoke();
        }
    }

    /* JADX INFO: renamed from: u1 */
    public abstract void mo16044u1();

    @Override // com.apple.android.music.common.BaseActivityFragment, p669h8.InterfaceC18885b
    public final C11507I0.b getCallback() {
        return this;
    }
}
