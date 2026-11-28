package com.apple.android.music.listennow;

import C3.C0993k;
import Nj.C1699g;
import Nj.InterfaceC1721r0;
import Rb.C1876e;
import X8.C2737v;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.a0;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.C2916n;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.airbnb.epoxy.C3238o;
import com.airbnb.epoxy.C3241s;
import com.airbnb.epoxy.c0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.E1;
import com.apple.android.music.common.J0;
import com.apple.android.music.common.Q0;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.common.fragment.TopNavigationEpoxyFragment;
import com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView;
import com.apple.android.music.common.v0;
import com.apple.android.music.common.w0;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.library.fragments.C3635s;
import com.apple.android.music.library3.C3688h;
import com.apple.android.music.listennow.ListenNowFragment.e;
import com.apple.android.music.mediaapi.models.MarketingItems;
import com.apple.android.music.mediaapi.models.Recommendation;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.mediaapi.models.internals.InflectionPoints;
import com.apple.android.music.model.BaseCollectionItemView;
import com.apple.android.music.model.notifications.BannerTargetLocation;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.C4175t0;
import com.apple.android.music.utils.EnumC4182x;
import com.apple.android.music.utils.StoreListener;
import com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver;
import com.apple.android.music.viewmodel.SocialBadgingViewModel;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5267k;
import p202ja.C5143u0;
import p312p1.i1;
import p338q8.L4;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/apple/android/music/listennow/ListenNowFragment;", "Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;", "LN8/r;", "Lcom/apple/android/music/common/J0;", "<init>", "()V", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ListenNowFragment extends TopNavigationEpoxyFragment implements N8.r, J0 {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final BannerTargetLocation f45070d0 = BannerTargetLocation.ForYou;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public ListenNowUnsubscribedEpoxyController f45071H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public C2737v f45072L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public C3635s f45073M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public E1 f45074Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public com.apple.android.music.collection.mediaapi.viewmodel.n f45075T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public C3688h f45076U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public J f45077V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public H f45078W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public String f45079X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public com.airbnb.epoxy.r f45080Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final p020ai.t f45081Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public Nj.J0 f45082a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final p020ai.t f45083b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public Nj.J0 f45084c0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p020ai.t f45085f = p020ai.l.b(new C1876e(3));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a f45086g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d0 f45087h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final d0 f45088j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final d0 f45089k;
    public final p020ai.t l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public L4 f45090x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ListenNowEpoxyController f45091y;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements androidx.lifecycle.C {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ActivityC2871t f45092a;

        public a(ActivityC2871t activityC2871t) {
            this.f45092a = activityC2871t;
        }

        @Override // androidx.lifecycle.C
        public final AbstractC2922u getLifecycle() {
            return this.f45092a.f61764a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f45093a;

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
            try {
                iArr[U0.NONE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f45093a = iArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends p278n8.a<p200j8.B> {

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.listennow.ListenNowFragment$concertLocationCollectorDelegate$1$1", f = "ListenNowFragment.kt", l = {144}, m = "emit")
        public static final class a extends p150gi.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public c f45095a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public /* synthetic */ Object f45096b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f45098d;

            public a(Continuation<? super a> continuation) {
                super(continuation);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                this.f45096b = obj;
                this.f45098d |= Integer.MIN_VALUE;
                return c.this.emit(null, this);
            }
        }

        public c() {
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // Qj.InterfaceC1833h
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object emit(p200j8.B b10, Continuation<? super Unit> continuation) {
            a aVar;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i10 = aVar.f45098d;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f45098d = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(continuation);
                }
            } else {
                aVar = new a(continuation);
            }
            Object obj = aVar.f45096b;
            p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
            int i11 = aVar.f45098d;
            if (i11 == 0) {
                p020ai.r.b(obj);
                aVar.f45095a = this;
                aVar.f45098d = 1;
                this.f65777a.set((T) b10);
                if (Unit.f62964a == aVar2) {
                    return aVar2;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = aVar.f45095a;
                p020ai.r.b(obj);
            }
            ListenNowFragment listenNowFragment = ListenNowFragment.this;
            BannerTargetLocation bannerTargetLocation = ListenNowFragment.f45070d0;
            listenNowFragment.D1().loadRecommendations(true);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends p278n8.a<Boolean> {

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.listennow.ListenNowFragment$isMotionEnabledCollectorDelegate$1$1", f = "ListenNowFragment.kt", l = {BR.drawableResId}, m = "emit")
        public static final class a extends p150gi.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public d f45100a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public boolean f45101b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public /* synthetic */ Object f45102c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public int f45104e;

            public a(Continuation<? super a> continuation) {
                super(continuation);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                this.f45102c = obj;
                this.f45104e |= Integer.MIN_VALUE;
                return d.this.c(false, this);
            }
        }

        public d() {
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public final Object c(boolean z10, Continuation<? super Unit> continuation) {
            a aVar;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i10 = aVar.f45104e;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f45104e = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(continuation);
                }
            } else {
                aVar = new a(continuation);
            }
            Object obj = aVar.f45102c;
            p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
            int i11 = aVar.f45104e;
            if (i11 == 0) {
                p020ai.r.b(obj);
                Object objValueOf = Boolean.valueOf(z10);
                aVar.f45100a = this;
                aVar.f45101b = z10;
                aVar.f45104e = 1;
                this.f65777a.set((T) objValueOf);
                if (Unit.f62964a == aVar2) {
                    return aVar2;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z10 = aVar.f45101b;
                this = aVar.f45100a;
                p020ai.r.b(obj);
            }
            ListenNowFragment listenNowFragment = ListenNowFragment.this;
            BannerTargetLocation bannerTargetLocation = ListenNowFragment.f45070d0;
            T0<List<Recommendation>> value = listenNowFragment.D1().getRecommendationsLiveResult().getValue();
            if (value != null) {
                if (value.f40702a != U0.SUCCESS) {
                    value = null;
                }
                if (value != null) {
                    List<Recommendation> list = value.f40704c;
                    ListenNowFragment listenNowFragment2 = ListenNowFragment.this;
                    T0<SocialProfile> value2 = listenNowFragment2.D1().getUserSocialProfileLiveResult().getValue();
                    SocialProfile socialProfile = value2 != null ? value2.f40704c : null;
                    T0<Map<String, List<C4175t0<String, SocialProfile>>>> value3 = listenNowFragment2.B1().getSocialBadgingLiveResult().getValue();
                    Map<String, List<C4175t0<String, SocialProfile>>> map = value3 != null ? value3.f40704c : null;
                    T0<Map<String, InflectionPoints>> value4 = listenNowFragment2.D1().getLiveEventInflectionPointsLiveResult().getValue();
                    Map<String, InflectionPoints> map2 = value4 != null ? value4.f40704c : null;
                    Q7.n.a aVar3 = Q7.n.f15730a;
                    T0<R7.a<w0>> value5 = listenNowFragment2.D1().getUpsellBannerLiveResult().getValue();
                    R7.a<w0> aVar4 = value5 != null ? value5.f40704c : null;
                    aVar3.getClass();
                    BaseCollectionItemView baseCollectionItemViewE = Q7.n.a.e(aVar4);
                    p020ai.t tVar = listenNowFragment2.f45083b0;
                    listenNowFragment2.F1(list, socialProfile, map, map2, baseCollectionItemViewE, new C3752b(z10, tVar.isInitialized() ? (p200j8.B) ((c) tVar.getValue()).f65777a.get() : null));
                }
            }
            return Unit.f62964a;
        }

        @Override // Qj.InterfaceC1833h
        public final /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return c(((Boolean) obj).booleanValue(), continuation);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ L4 f45108b;

        public f(L4 l10) {
            this.f45108b = l10;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                p036bc.e.b(false, H0.i.c(-26683887, true, new M(ListenNowFragment.this, this.f45108b), interfaceC6988n2), interfaceC6988n2, 48, 1);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class g extends C5267k implements p308oi.a<Unit> {
        @Override // p308oi.a
        public final Unit invoke() {
            ListenNowFragment listenNowFragment = (ListenNowFragment) this.receiver;
            BannerTargetLocation bannerTargetLocation = ListenNowFragment.f45070d0;
            listenNowFragment.getClass();
            M9.p.p(E1.M.g(listenNowFragment), R.id.concert_hub_location_picker_fragment, null, null, new M9.n.a(M9.n.b.ADD), 6);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<f0> {
        public h() {
            super(0);
        }

        @Override // p308oi.a
        public final f0 invoke() {
            return ListenNowFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public i() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return ListenNowFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {
        public j() {
            super(0);
        }

        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory = ListenNowFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f45113b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(p020ai.k kVar) {
            super(0);
            this.f45113b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f45113b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = ListenNowFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public l() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return ListenNowFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ l f45115a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(l lVar) {
            super(0);
            this.f45115a = lVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f45115a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f45116a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(p020ai.k kVar) {
            super(0);
            this.f45116a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f45116a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class o extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f45117a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(p020ai.k kVar) {
            super(0);
            this.f45117a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f45117a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class p extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f45119b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(p020ai.k kVar) {
            super(0);
            this.f45119b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f45119b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = ListenNowFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class q extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public q() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return ListenNowFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class r extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ q f45121a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(q qVar) {
            super(0);
            this.f45121a = qVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f45121a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class s extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f45122a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(p020ai.k kVar) {
            super(0);
            this.f45122a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f45122a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class t extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f45123a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(p020ai.k kVar) {
            super(0);
            this.f45123a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f45123a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    public ListenNowFragment() {
        l lVar = new l();
        p020ai.m mVar = p020ai.m.NONE;
        p020ai.k kVarA = p020ai.l.a(mVar, new m(lVar));
        kotlin.jvm.internal.H h3 = kotlin.jvm.internal.G.f62970a;
        this.f45087h = a0.a(this, h3.b(ListenNowViewModel.class), new n(kVarA), new o(kVarA), new p(kVarA));
        p020ai.k kVarA2 = p020ai.l.a(mVar, new r(new q()));
        this.f45088j = a0.a(this, h3.b(ListenNowUnsubscribedViewModel.class), new s(kVarA2), new t(kVarA2), new k(kVarA2));
        this.f45089k = a0.a(this, h3.b(SocialBadgingViewModel.class), new h(), new i(), new j());
        this.l = p020ai.l.b(new Rb.j(7));
        this.f45081Z = p020ai.l.b(new N5.P(this, 6));
        this.f45083b0 = p020ai.l.b(new N5.Q(this, 4));
    }

    public static Unit v1(ListenNowFragment listenNowFragment) {
        C3635s c3635s = listenNowFragment.f45073M;
        if (c3635s != null) {
            listenNowFragment.C1().getIsCarrier();
            listenNowFragment.C1().loadUnsubscribedMarketingItems().observe(listenNowFragment.getViewLifecycleOwner(), c3635s);
        } else {
            super.showLoader(false);
        }
        return Unit.f62964a;
    }

    public static Unit w1(ListenNowFragment listenNowFragment) {
        C2737v c2737v = listenNowFragment.f45072L;
        if (c2737v != null) {
            listenNowFragment.D1().loadRecommendations(false).observe(listenNowFragment.getViewLifecycleOwner(), c2737v);
        } else {
            super.showLoader(false);
        }
        E1 e10 = listenNowFragment.f45074Q;
        if (e10 != null) {
            p020ai.t tVar = RecommendationHelper.f45194c;
            RecommendationHelper.b.a().a().observe(listenNowFragment.getViewLifecycleOwner(), e10);
        }
        com.apple.android.music.collection.mediaapi.viewmodel.n nVar = listenNowFragment.f45075T;
        if (nVar != null) {
            listenNowFragment.D1().getUserSocialProfileLiveResult().observe(listenNowFragment.getViewLifecycleOwner(), nVar);
        }
        C3688h c3688h = listenNowFragment.f45076U;
        if (c3688h != null) {
            listenNowFragment.B1().getSocialBadgingLiveResult().observe(listenNowFragment.getViewLifecycleOwner(), c3688h);
        }
        J j10 = listenNowFragment.f45077V;
        if (j10 != null) {
            listenNowFragment.D1().getLiveEventInflectionPointsLiveResult().observe(listenNowFragment.getViewLifecycleOwner(), j10);
        }
        H h3 = listenNowFragment.f45078W;
        if (h3 != null) {
            listenNowFragment.D1().getUpsellBannerLiveResult().observe(listenNowFragment.getViewLifecycleOwner(), h3);
        }
        Nj.J0 j11 = listenNowFragment.f45082a0;
        if (j11 == null || !j11.isActive()) {
            androidx.lifecycle.C viewLifecycleOwner = listenNowFragment.getViewLifecycleOwner();
            kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            listenNowFragment.f45082a0 = C1699g.c(E.a.g(viewLifecycleOwner), null, null, new K(listenNowFragment, null), 3);
        }
        Nj.J0 j12 = listenNowFragment.f45084c0;
        if (j12 == null || !j12.isActive()) {
            androidx.lifecycle.C viewLifecycleOwner2 = listenNowFragment.getViewLifecycleOwner();
            kotlin.jvm.internal.l.f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
            listenNowFragment.f45084c0 = C1699g.c(E.a.g(viewLifecycleOwner2), null, null, new L(listenNowFragment, null), 3);
        }
        return Unit.f62964a;
    }

    public static void x1(ListenNowFragment listenNowFragment, T0 itemsResult) {
        kotlin.jvm.internal.l.g(itemsResult, "itemsResult");
        super.showLoader(false);
        L4 l10 = listenNowFragment.f45090x;
        if (l10 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        l10.f70419b0.setRefreshing(false);
        U0 u9 = itemsResult.f40702a;
        int i10 = u9 == null ? -1 : b.f45093a[u9.ordinal()];
        if (i10 == 1) {
            T0<List<MarketingItems>> value = listenNowFragment.C1().getMarketingItemsLiveResult().getValue();
            if (value != null) {
                List<MarketingItems> list = value.f40704c;
                Objects.toString(list);
                List<MarketingItems> list2 = list;
                ListenNowUnsubscribedEpoxyController listenNowUnsubscribedEpoxyController = listenNowFragment.f45071H;
                if (listenNowUnsubscribedEpoxyController != null) {
                    listenNowUnsubscribedEpoxyController.setData(list2, Boolean.valueOf(listenNowFragment.C1().getIsCarrier()));
                }
                listenNowFragment.onPageContentReady(listenNowFragment.pageUrl);
                return;
            }
            return;
        }
        if (i10 == 2) {
            if (listenNowFragment.r1()) {
                C0993k.e();
                return;
            } else {
                listenNowFragment.showNetworkErrorPage();
                return;
            }
        }
        if (i10 == 3) {
            if (listenNowFragment.r1()) {
                C0993k.e();
                return;
            } else {
                listenNowFragment.showResponseErrorPage(false);
                return;
            }
        }
        if (i10 != 4) {
            if (i10 != 5) {
                Objects.toString(u9);
                return;
            } else {
                listenNowFragment.showResponseErrorPage(true);
                return;
            }
        }
        if (listenNowFragment.r1()) {
            C0993k.e();
        } else {
            listenNowFragment.showResponseErrorPage(true);
        }
    }

    public static void y1(ListenNowFragment listenNowFragment, T0 recommendationsResult) {
        kotlin.jvm.internal.l.g(recommendationsResult, "recommendationsResult");
        super.showLoader(false);
        L4 l10 = listenNowFragment.f45090x;
        if (l10 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        l10.f70419b0.setRefreshing(false);
        U0 u9 = recommendationsResult.f40702a;
        int i10 = u9 == null ? -1 : b.f45093a[u9.ordinal()];
        if (i10 == 1) {
            List<? extends Recommendation> list = (List) recommendationsResult.f40704c;
            T0<SocialProfile> value = listenNowFragment.D1().getUserSocialProfileLiveResult().getValue();
            SocialProfile socialProfile = value != null ? value.f40704c : null;
            T0<Map<String, List<C4175t0<String, SocialProfile>>>> value2 = listenNowFragment.B1().getSocialBadgingLiveResult().getValue();
            Map<String, List<C4175t0<String, SocialProfile>>> map = value2 != null ? value2.f40704c : null;
            T0<Map<String, InflectionPoints>> value3 = listenNowFragment.D1().getLiveEventInflectionPointsLiveResult().getValue();
            Map<String, InflectionPoints> map2 = value3 != null ? value3.f40704c : null;
            Q7.n.a aVar = Q7.n.f15730a;
            T0<R7.a<w0>> value4 = listenNowFragment.D1().getUpsellBannerLiveResult().getValue();
            R7.a<w0> aVar2 = value4 != null ? value4.f40704c : null;
            aVar.getClass();
            listenNowFragment.F1(list, socialProfile, map, map2, Q7.n.a.e(aVar2), listenNowFragment.A1());
            return;
        }
        if (i10 == 2) {
            if (listenNowFragment.r1()) {
                C0993k.e();
                return;
            } else {
                listenNowFragment.showNetworkErrorPage();
                return;
            }
        }
        if (i10 == 3) {
            if (listenNowFragment.r1()) {
                C0993k.e();
                return;
            } else {
                listenNowFragment.showResponseErrorPage(false);
                return;
            }
        }
        if (i10 == 4) {
            if (listenNowFragment.r1()) {
                C0993k.e();
                return;
            } else {
                listenNowFragment.showResponseErrorPage(true);
                return;
            }
        }
        if (i10 != 5) {
            Objects.toString(u9);
        } else {
            new Throwable().fillInStackTrace();
            listenNowFragment.showResponseErrorPage(true);
        }
    }

    public final C3752b A1() {
        Boolean bool;
        p020ai.t tVar = this.f45081Z;
        boolean zBooleanValue = true;
        if (tVar.isInitialized() && (bool = (Boolean) ((d) tVar.getValue()).f65777a.get()) != null) {
            zBooleanValue = bool.booleanValue();
        }
        p020ai.t tVar2 = this.f45083b0;
        return new C3752b(zBooleanValue, tVar2.isInitialized() ? (p200j8.B) ((c) tVar2.getValue()).f65777a.get() : null);
    }

    public final SocialBadgingViewModel B1() {
        return (SocialBadgingViewModel) this.f45089k.getValue();
    }

    public final ListenNowUnsubscribedViewModel C1() {
        return (ListenNowUnsubscribedViewModel) this.f45088j.getValue();
    }

    public final ListenNowViewModel D1() {
        return (ListenNowViewModel) this.f45087h.getValue();
    }

    public final void E1() {
        com.airbnb.epoxy.r rVar = this.f45080Y;
        if (rVar == null || rVar != this.f45091y) {
            ListenNowEpoxyController listenNowEpoxyController = this.f45091y;
            if (listenNowEpoxyController != null) {
                L4 l10 = this.f45090x;
                if (l10 == null) {
                    kotlin.jvm.internal.l.m("mBinding");
                    throw null;
                }
                l10.f70418a0.setController(listenNowEpoxyController);
            }
            this.f45080Y = this.f45091y;
            this.f45071H = null;
        }
        L4 l11 = this.f45090x;
        if (l11 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        SwipeRefreshLayout listenNowRefreshLayout = l11.f70419b0;
        kotlin.jvm.internal.l.f(listenNowRefreshLayout, "listenNowRefreshLayout");
        ActivityC2871t activity = getActivity();
        if (activity == null || !C4153i.w(activity)) {
            listenNowRefreshLayout.setEnabled(true);
        }
        L4 l12 = this.f45090x;
        if (l12 != null) {
            l12.f70418a0.setOverScrollMode(1);
        } else {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
    }

    @Override // N8.r
    /* JADX INFO: renamed from: F0, reason: from getter */
    public final String getF45079X() {
        return this.f45079X;
    }

    public final void F1(final List<? extends Recommendation> list, final SocialProfile socialProfile, final Map<String, ? extends List<C4175t0<String, SocialProfile>>> map, final Map<String, InflectionPoints> map2, final BaseCollectionItemView baseCollectionItemView, final C3752b c3752b) {
        t1(new p308oi.a() { // from class: com.apple.android.music.listennow.I
            @Override // p308oi.a
            public final Object invoke() {
                Recommendation recommendation;
                BannerTargetLocation bannerTargetLocation = ListenNowFragment.f45070d0;
                ListenNowFragment listenNowFragment = this.f44850a;
                listenNowFragment.removeErrorPage();
                List list2 = list;
                listenNowFragment.f45079X = (list2 == null || (recommendation = (Recommendation) p042bi.v.d0(list2)) == null) ? null : recommendation.getParentRecommendationId();
                ListenNowEpoxyController listenNowEpoxyController = listenNowFragment.f45091y;
                if (listenNowEpoxyController != null) {
                    listenNowEpoxyController.setData(list2, socialProfile, map, map2, baseCollectionItemView, c3752b);
                }
                return Unit.f62964a;
            }
        });
    }

    @Override // com.apple.android.music.common.J0
    public final void P() {
        toString();
        ListenNowViewModel listenNowViewModelD1 = D1();
        androidx.lifecycle.C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        listenNowViewModelD1.refreshForUpsellBanner(viewLifecycleOwner);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageContext() {
        return "Home";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final HashMap<String, Object> getMetricPageDetails() {
        HashMap<String, Object> map = new HashMap<>();
        HashMap<String, Object> metricPageDetails = super.getMetricPageDetails();
        if (metricPageDetails == null) {
            metricPageDetails = null;
        }
        if (metricPageDetails != null) {
            for (Map.Entry<String, Object> entry : metricPageDetails.entrySet()) {
                if (entry.getKey() != null) {
                    map.put(String.valueOf(entry.getKey()), String.valueOf(entry.getValue()));
                }
            }
        }
        map.put("name", getString(R.string.listen_now));
        return map;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageId() {
        return "HomeLanding";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageType() {
        return "Home";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final RecyclerView getRecyclerView() {
        L4 l10 = this.f45090x;
        if (l10 != null) {
            return l10.f70418a0;
        }
        kotlin.jvm.internal.l.m("mBinding");
        throw null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final List<p160h8.a> getTitleScrollListenerViewBundles() {
        return (List) this.l.getValue();
    }

    @Override // com.apple.android.music.common.J0
    public final boolean h0(String bannerSetId) {
        R7.a<w0> aVar;
        kotlin.jvm.internal.l.g(bannerSetId, "bannerSetId");
        T0<R7.a<w0>> value = D1().getUpsellBannerLiveResult().getValue();
        return kotlin.jvm.internal.l.c((value == null || (aVar = value.f40704c) == null) ? null : aVar.b(), bannerSetId);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void observeChangesForNavigationFragment() {
        super.observeChangesForNavigationFragment();
        final a aVar = this.f45086g;
        if (aVar != null) {
            com.apple.android.music.viewmodel.d dVar = this.observeChangesFromActivity;
            if (dVar != null) {
                dVar.clearAllObservers(aVar);
            }
            com.apple.android.music.viewmodel.d dVar2 = this.observeChangesFromActivity;
            if (dVar2 != null) {
                dVar2.observeEvent(72, new BasePropertiesChangeViewModelObserver<Object>(aVar) { // from class: com.apple.android.music.listennow.ListenNowFragment$observeChangesForNavigationFragment$1$1
                    @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                    public void onUpdate(Object payload) {
                        BannerTargetLocation bannerTargetLocation = ListenNowFragment.f45070d0;
                        this.D1().reload(false);
                    }
                });
            }
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (bundle == null || !bundle.containsKey("saved_state_view_holders")) {
            D1().onRestoreInstanceState(this.f45091y);
            return;
        }
        ListenNowEpoxyController listenNowEpoxyController = this.f45091y;
        if (listenNowEpoxyController != null) {
            listenNowEpoxyController.onRestoreInstanceState(bundle);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onBottomSheetCollapsed() {
        super.onBottomSheetCollapsed();
        ListenNowEpoxyController listenNowEpoxyController = this.f45091y;
        if (listenNowEpoxyController != null) {
            listenNowEpoxyController.restartMotion();
        }
    }

    @Override // com.apple.android.music.common.fragment.TopNavigationEpoxyFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onBottomSheetExpanded() {
        super.onBottomSheetExpanded();
        ListenNowEpoxyController listenNowEpoxyController = this.f45091y;
        if (listenNowEpoxyController != null) {
            listenNowEpoxyController.pauseMotion();
        }
    }

    /* JADX WARN: Type inference failed for: r3v7, types: [com.apple.android.music.listennow.J] */
    /* JADX WARN: Type inference failed for: r3v8, types: [com.apple.android.music.listennow.H] */
    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityC2871t activityC2871tRequireActivity = requireActivity();
        kotlin.jvm.internal.l.f(activityC2871tRequireActivity, "requireActivity(...)");
        this.f45086g = new a(activityC2871tRequireActivity);
        this.metricsPageRenderEvent = new PageRenderEvent(this);
        this.f45072L = new C2737v(this, 2);
        int i10 = 1;
        this.f45074Q = new E1(this, i10);
        this.f45075T = new com.apple.android.music.collection.mediaapi.viewmodel.n(this, i10);
        this.f45076U = new C3688h(this, i10);
        this.f45077V = new androidx.lifecycle.K() { // from class: com.apple.android.music.listennow.J
            @Override // androidx.lifecycle.K
            public final void onChanged(Object obj) {
                T0 inflectionResult = (T0) obj;
                BannerTargetLocation bannerTargetLocation = ListenNowFragment.f45070d0;
                kotlin.jvm.internal.l.g(inflectionResult, "inflectionResult");
                U0 u9 = inflectionResult.f40702a;
                if ((u9 == null ? -1 : ListenNowFragment.b.f45093a[u9.ordinal()]) != 1) {
                    Objects.toString(u9);
                    return;
                }
                ListenNowFragment listenNowFragment = this.f44857a;
                T0<List<Recommendation>> value = listenNowFragment.D1().getRecommendationsLiveResult().getValue();
                if (value != null) {
                    List<Recommendation> list = value.f40704c;
                    T0<SocialProfile> value2 = listenNowFragment.D1().getUserSocialProfileLiveResult().getValue();
                    SocialProfile socialProfile = value2 != null ? value2.f40704c : null;
                    T0<Map<String, List<C4175t0<String, SocialProfile>>>> value3 = listenNowFragment.B1().getSocialBadgingLiveResult().getValue();
                    Map<String, List<C4175t0<String, SocialProfile>>> map = value3 != null ? value3.f40704c : null;
                    Map<String, InflectionPoints> map2 = (Map) inflectionResult.f40704c;
                    Q7.n.a aVar = Q7.n.f15730a;
                    T0<R7.a<w0>> value4 = listenNowFragment.D1().getUpsellBannerLiveResult().getValue();
                    R7.a<w0> aVar2 = value4 != null ? value4.f40704c : null;
                    aVar.getClass();
                    listenNowFragment.F1(list, socialProfile, map, map2, Q7.n.a.e(aVar2), listenNowFragment.A1());
                }
            }
        };
        this.f45078W = new androidx.lifecycle.K() { // from class: com.apple.android.music.listennow.H
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.K
            public final void onChanged(Object obj) {
                ListenNowEpoxyController listenNowEpoxyController;
                T0 bannerResult = (T0) obj;
                BannerTargetLocation bannerTargetLocation = ListenNowFragment.f45070d0;
                kotlin.jvm.internal.l.g(bannerResult, "bannerResult");
                U0 u9 = bannerResult.f40702a;
                if ((u9 == null ? -1 : ListenNowFragment.b.f45093a[u9.ordinal()]) != 1) {
                    Objects.toString(u9);
                    return;
                }
                ListenNowFragment listenNowFragment = this.f44849a;
                T0<List<Recommendation>> value = listenNowFragment.D1().getRecommendationsLiveResult().getValue();
                if (value != null) {
                    Q7.n.a aVar = Q7.n.f15730a;
                    w0 w0Var = (w0) bannerResult.f40704c;
                    aVar.getClass();
                    BaseCollectionItemView baseCollectionItemViewE = Q7.n.a.e(w0Var);
                    List<Recommendation> list = value.f40704c;
                    T0<SocialProfile> value2 = listenNowFragment.D1().getUserSocialProfileLiveResult().getValue();
                    SocialProfile socialProfile = value2 != null ? value2.f40704c : null;
                    T0<Map<String, List<C4175t0<String, SocialProfile>>>> value3 = listenNowFragment.B1().getSocialBadgingLiveResult().getValue();
                    Map<String, List<C4175t0<String, SocialProfile>>> map = value3 != null ? value3.f40704c : null;
                    T0<Map<String, InflectionPoints>> value4 = listenNowFragment.D1().getLiveEventInflectionPointsLiveResult().getValue();
                    listenNowFragment.F1(list, socialProfile, map, value4 != null ? value4.f40704c : null, baseCollectionItemViewE, listenNowFragment.A1());
                    if (baseCollectionItemViewE == null || (listenNowEpoxyController = listenNowFragment.f45091y) == null) {
                        return;
                    }
                    listenNowEpoxyController.addModelBuildListener(listenNowFragment.new e());
                }
            }
        };
        this.f45073M = new C3635s(this, 1);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.l.g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        setPlayActivityFeatureName("home");
        L4 l10 = (L4) androidx.databinding.g.d(inflater, R.layout.fragment_listen_now, viewGroup, false, androidx.databinding.g.f30585b);
        ComposeView composeView = l10.f70416Y;
        composeView.setViewCompositionStrategy(i1.c.f67935a);
        composeView.setContent(new H0.h(239807103, new f(l10), true));
        l10.f70419b0.setEnabled(!C4153i.w(getActivity()));
        ScrollInterceptingEpoxyRecyclerView listenNowRecycler = l10.f70418a0;
        kotlin.jvm.internal.l.f(listenNowRecycler, "listenNowRecycler");
        androidx.lifecycle.C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.d(listenNowRecycler, viewLifecycleOwner, getFloatingElementsViewModel().getContainerBottomGradientOverlayColor(), false);
        this.f45090x = l10;
        ActivityC2871t activityC2871tRequireActivity = requireActivity();
        kotlin.jvm.internal.l.f(activityC2871tRequireActivity, "requireActivity(...)");
        ListenNowViewModel listenNowViewModelD1 = D1();
        g gVar = new g(0, this, ListenNowFragment.class, "showConcertLocationPicker", "showConcertLocationPicker()V", 0);
        androidx.lifecycle.C viewLifecycleOwner2 = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        Xa.b bVar = new Xa.b(viewLifecycleOwner2, B1());
        androidx.lifecycle.C viewLifecycleOwner3 = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        ListenNowEpoxyController listenNowEpoxyController = new ListenNowEpoxyController(activityC2871tRequireActivity, listenNowViewModelD1, gVar, bVar, viewLifecycleOwner3);
        L4 l11 = this.f45090x;
        if (l11 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        l11.f70418a0.setController(listenNowEpoxyController);
        this.f45091y = listenNowEpoxyController;
        L4 l12 = this.f45090x;
        if (l12 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        l12.f70419b0.setOnRefreshListener(new N(this));
        MutableLiveData mutableLiveData = StoreListener.f51179i;
        if (mutableLiveData != null) {
            mutableLiveData.observe(getViewLifecycleOwner(), new androidx.lifecycle.K<I7.b>() { // from class: com.apple.android.music.listennow.ListenNowFragment$setupListeners$2
                @Override // androidx.lifecycle.K
                public void onChanged(I7.b e10) {
                    if (e10 != null) {
                        ListenNowFragment listenNowFragment = this.this$0;
                        BannerTargetLocation bannerTargetLocation = ListenNowFragment.f45070d0;
                        listenNowFragment.onSubscriptionStatusUpdateEvent(e10);
                    }
                }
            });
        }
        C5143u0.f60961a.getClass();
        C2916n.b(C5143u0.l(), null, 3).observe(getViewLifecycleOwner(), new androidx.lifecycle.K<Boolean>() { // from class: com.apple.android.music.listennow.ListenNowFragment$setupListeners$3
            @Override // androidx.lifecycle.K
            public void onChanged(Boolean t9) {
                BannerTargetLocation bannerTargetLocation = ListenNowFragment.f45070d0;
                this.this$0.reload();
            }
        });
        L4 l13 = this.f45090x;
        if (l13 != null) {
            return l13.f30564d;
        }
        kotlin.jvm.internal.l.m("mBinding");
        throw null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroy() {
        com.apple.android.music.viewmodel.d dVar;
        super.onDestroy();
        a aVar = this.f45086g;
        if (aVar == null || (dVar = this.observeChangesFromActivity) == null) {
            return;
        }
        dVar.clearAllObservers(aVar);
    }

    @Override // com.apple.android.music.common.fragment.TopNavigationEpoxyFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
        super.onDestroyView();
        L4 l10 = this.f45090x;
        if (l10 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        l10.f70418a0.z0();
        this.f45091y = null;
        this.f45080Y = null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onFragmentChange(boolean z10) {
        super.onFragmentChange(z10);
        ((Q0) this.f45085f.getValue()).getClass();
        Qb.a.f15781a.getClass();
        boolean zH = Qb.a.h();
        if (z10) {
            boolean z11 = this.f45080Y == this.f45091y;
            boolean isCarrier = C1().getIsCarrier();
            if (zH && z11) {
                reload();
                ListenNowEpoxyController listenNowEpoxyController = this.f45091y;
                if (listenNowEpoxyController != null) {
                    listenNowEpoxyController.onListenNowTabShown();
                }
            } else if (z11 ^ zH) {
                z1();
            } else if (!zH && isCarrier) {
                z1();
            }
            RecyclerView recyclerView = getRecyclerView();
            RecyclerView.n layoutManager = recyclerView != null ? recyclerView.getLayoutManager() : null;
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            if (linearLayoutManager != null) {
                T0<R7.a<w0>> value = D1().getUpsellBannerLiveResult().getValue();
                R7.a<w0> aVar = value != null ? value.f40704c : null;
                R7.a<w0> aVar2 = aVar != null ? aVar : null;
                if (aVar2 != null) {
                    Q7.n.a aVar3 = Q7.n.f15730a;
                    int iE1 = linearLayoutManager.e1();
                    aVar3.getClass();
                    Q7.n.a.f(aVar2, iE1);
                }
            }
        }
        if (getContext() == null || MediaPlaybackPreferences.getInstance().areMusicVideosAllowed() == this.areMusicVideosAllowed) {
            return;
        }
        this.areMusicVideosAllowed = MediaPlaybackPreferences.getInstance().areMusicVideosAllowed();
        if (zH) {
            D1().reload(true);
        }
    }

    @Override // com.apple.android.music.common.fragment.TopNavigationEpoxyFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onFragmentHidden(boolean z10) {
        super.onFragmentHidden(z10);
        if (z10) {
            ListenNowEpoxyController listenNowEpoxyController = this.f45091y;
            if (listenNowEpoxyController != null) {
                listenNowEpoxyController.pauseMotion();
                return;
            }
            return;
        }
        ListenNowEpoxyController listenNowEpoxyController2 = this.f45091y;
        if (listenNowEpoxyController2 != null) {
            listenNowEpoxyController2.restartMotion();
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPause() {
        super.onPause();
        D1().onSaveInstanceState(this.f45091y);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(Bundle outState) {
        ListenNowEpoxyController listenNowEpoxyController;
        kotlin.jvm.internal.l.g(outState, "outState");
        super.onSaveInstanceState(outState);
        if (!isCurrentNavigationDestination() || (listenNowEpoxyController = this.f45091y) == null) {
            return;
        }
        listenNowEpoxyController.onSaveInstanceState(outState);
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
        super.onStart();
        ListenNowEpoxyController listenNowEpoxyController = this.f45091y;
        if (listenNowEpoxyController != null) {
            listenNowEpoxyController.setImpressionLogger(getF26924a());
        }
        if (C1() != null) {
            C1().setShowTasteProfileUpsell(false);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onSubscriptionStatusUpdateEvent(I7.b e10) {
        kotlin.jvm.internal.l.g(e10, "e");
        e10.c();
        e10.a();
        e10.d();
        if (e10.c() && e10.a()) {
            if (e10.b()) {
                Iterator it = this.f41516d.iterator();
                while (it.hasNext()) {
                    J3.I.a((InterfaceC1721r0) it.next(), null);
                }
            }
            z1();
            return;
        }
        if (e10.d()) {
            C1().setCarrier(true);
            z1();
        } else if (!e10.c()) {
            z1();
        } else if (e10.b()) {
            z1();
        }
    }

    @Override // com.apple.android.music.common.fragment.TopNavigationEpoxyFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
        ((Q0) this.f45085f.getValue()).getClass();
        Qb.a.f15781a.getClass();
        if (Qb.a.h()) {
            z1();
        }
        onPageContentReady(this.pageUrl);
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void reload() {
        removeErrorPage();
        z1();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadFromFavoriteUpdateEvent(v0 newFavoriteStateItem) {
        kotlin.jvm.internal.l.g(newFavoriteStateItem, "newFavoriteStateItem");
        D1().reload(false);
    }

    @Override // com.apple.android.music.common.fragment.TopNavigationEpoxyFragment, com.apple.android.music.common.fragment.C3464a
    public final void showLoader(boolean z10) {
        ListenNowEpoxyController listenNowEpoxyController;
        C3241s adapter;
        if (!z10 || !kotlin.jvm.internal.l.c(this.f45080Y, this.f45091y) || (listenNowEpoxyController = this.f45091y) == null || (adapter = listenNowEpoxyController.getAdapter()) == null || adapter.l <= 0) {
            super.showLoader(z10);
        }
    }

    @Override // com.apple.android.music.common.fragment.TopNavigationEpoxyFragment
    public final void u1() {
        D1().reload(false);
        B1().reload(true);
    }

    @Override // com.apple.android.music.common.J0
    public final boolean z(String bannerId) {
        R7.a<w0> aVar;
        kotlin.jvm.internal.l.g(bannerId, "bannerId");
        T0<R7.a<w0>> value = D1().getUpsellBannerLiveResult().getValue();
        return kotlin.jvm.internal.l.c((value == null || (aVar = value.f40704c) == null) ? null : aVar.j(), bannerId);
    }

    public final void z1() {
        if (initLoadContent()) {
            p020ai.t tVar = this.f45085f;
            ((Q0) tVar.getValue()).getClass();
            Qb.a.f15781a.getClass();
            boolean zH = Qb.a.h();
            LinkedHashSet linkedHashSet = this.f41516d;
            if (zH && !C1().getShowTasteProfileUpsell()) {
                E1();
                if (linkedHashSet.isEmpty()) {
                    showLoader(true);
                    s1(null, new N5.S(this, 4));
                    return;
                }
                return;
            }
            if (C4153i.s() == EnumC4182x.HAS_CIP_LINKED_INDICATOR) {
                E1();
                return;
            }
            com.airbnb.epoxy.r rVar = this.f45080Y;
            if (rVar == null || rVar != this.f45071H) {
                ListenNowUnsubscribedEpoxyController listenNowUnsubscribedEpoxyController = new ListenNowUnsubscribedEpoxyController(new WeakReference(requireActivity()));
                L4 l10 = this.f45090x;
                if (l10 == null) {
                    kotlin.jvm.internal.l.m("mBinding");
                    throw null;
                }
                l10.f70418a0.setController(listenNowUnsubscribedEpoxyController);
                this.f45071H = listenNowUnsubscribedEpoxyController;
                this.f45080Y = listenNowUnsubscribedEpoxyController;
            }
            ((Q0) tVar.getValue()).getClass();
            if (Qb.a.h()) {
                ListenNowUnsubscribedEpoxyController listenNowUnsubscribedEpoxyController2 = this.f45071H;
                if (listenNowUnsubscribedEpoxyController2 != null) {
                    listenNowUnsubscribedEpoxyController2.setData(null, Boolean.valueOf(C1().getIsCarrier()));
                }
                onPageContentReady(this.pageUrl);
                return;
            }
            if (linkedHashSet.isEmpty()) {
                showLoader(true);
                s1(null, new Q9.f(this, 5));
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements c0 {
        public e() {
        }

        @Override // com.airbnb.epoxy.c0
        public final void a(C3238o result) {
            kotlin.jvm.internal.l.g(result, "result");
            ListenNowFragment listenNowFragment = ListenNowFragment.this;
            ListenNowEpoxyController listenNowEpoxyController = listenNowFragment.f45091y;
            if (listenNowEpoxyController != null) {
                listenNowEpoxyController.removeModelBuildListener(this);
            }
            result.a(new a(listenNowFragment));
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements p073d5.b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ ListenNowFragment f45106a;

            public a(ListenNowFragment listenNowFragment) {
                this.f45106a = listenNowFragment;
            }

            @Override // p073d5.b
            public final void a(int i10, int i11) {
                if (i10 == 0 && i11 == 1) {
                    this.f45106a.scrollToTop();
                }
            }

            @Override // p073d5.b
            public final void b(int i10, int i11) {
            }

            @Override // p073d5.b
            public final void e(int i10, int i11) {
            }

            @Override // p073d5.b
            public final void d(int i10, int i11, Object obj) {
            }
        }
    }
}
