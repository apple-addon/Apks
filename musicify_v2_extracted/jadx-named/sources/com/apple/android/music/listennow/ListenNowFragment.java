package com.apple.android.music.listennow;

import ai.C8535l;
import ai.C8541r;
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
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.C9180n;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9141K;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import bi.C10083v;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.C10438o;
import com.airbnb.epoxy.C10451s;
import com.airbnb.epoxy.InterfaceC10413c0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.C10813E1;
import com.apple.android.music.collection.mediaapi.viewmodel.C11160n;
import com.apple.android.music.common.C11562Q0;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.C11954v0;
import com.apple.android.music.common.C12174w0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.common.InterfaceC11509J0;
import com.apple.android.music.common.fragment.TopNavigationEpoxyFragment;
import com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView;
import com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.C11934a;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.library.fragments.C12762s;
import com.apple.android.music.library3.C12986h;
import com.apple.android.music.listennow.ListenNowFragment.C13126e;
import com.apple.android.music.mediaapi.models.MarketingItems;
import com.apple.android.music.mediaapi.models.Recommendation;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.mediaapi.models.internals.InflectionPoints;
import com.apple.android.music.model.BaseCollectionItemView;
import com.apple.android.music.model.notifications.BannerTargetLocation;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.C15588t0;
import com.apple.android.music.utils.EnumC15595x;
import com.apple.android.music.utils.StoreListener;
import com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver;
import com.apple.android.music.viewmodel.InterfaceC15617d;
import com.apple.android.music.viewmodel.SocialBadgingViewModel;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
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
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p047C3.C0532k;
import p087E.C0911a;
import p089E1.C0953M;
import p151H0.C1852h;
import p151H0.C1853i;
import p178I7.C2315b;
import p195J3.C2460I;
import p262M9.C3669n;
import p262M9.C3671p;
import p279N5.C3861P;
import p279N5.C3862Q;
import p279N5.C3863S;
import p282N8.InterfaceC3946r;
import p292Nj.C4059J0;
import p292Nj.C4101g;
import p292Nj.InterfaceC4124r0;
import p343Q7.C4755n;
import p345Q9.C4762f;
import p347Qb.C4777a;
import p364R7.C5034a;
import p368Rb.C5059e;
import p368Rb.C5064j;
import p485X8.C7746v;
import p487Xa.C7753b;
import p568bc.C9920e;
import p596d5.InterfaceC18051b;
import p669h8.C18884a;
import p710j8.C19328B;
import p712ja.C19465u0;
import p777n8.C20766a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p808p1.InterfaceC21454i1;
import p829q8.AbstractC22061L4;
import p865s3.AbstractC23015a;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, m26487d2 = {"Lcom/apple/android/music/listennow/ListenNowFragment;", "Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;", "LN8/r;", "Lcom/apple/android/music/common/J0;", "<init>", "()V", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ListenNowFragment extends TopNavigationEpoxyFragment implements InterfaceC3946r, InterfaceC11509J0 {

    /* JADX INFO: renamed from: d0 */
    public static final BannerTargetLocation f46303d0 = BannerTargetLocation.ForYou;

    /* JADX INFO: renamed from: H */
    public ListenNowUnsubscribedEpoxyController f46304H;

    /* JADX INFO: renamed from: L */
    public C7746v f46305L;

    /* JADX INFO: renamed from: M */
    public C12762s f46306M;

    /* JADX INFO: renamed from: Q */
    public C10813E1 f46307Q;

    /* JADX INFO: renamed from: T */
    public C11160n f46308T;

    /* JADX INFO: renamed from: U */
    public C12986h f46309U;

    /* JADX INFO: renamed from: V */
    public C13057J f46310V;

    /* JADX INFO: renamed from: W */
    public C13055H f46311W;

    /* JADX INFO: renamed from: X */
    public String f46312X;

    /* JADX INFO: renamed from: Y */
    public AbstractC10449r f46313Y;

    /* JADX INFO: renamed from: Z */
    public final C8543t f46314Z;

    /* JADX INFO: renamed from: a0 */
    public C4059J0 f46315a0;

    /* JADX INFO: renamed from: b0 */
    public final C8543t f46316b0;

    /* JADX INFO: renamed from: c0 */
    public C4059J0 f46317c0;

    /* JADX INFO: renamed from: f */
    public final C8543t f46318f = C8535l.m11031b(new C5059e(3));

    /* JADX INFO: renamed from: g */
    public C13122a f46319g;

    /* JADX INFO: renamed from: h */
    public final C9163d0 f46320h;

    /* JADX INFO: renamed from: j */
    public final C9163d0 f46321j;

    /* JADX INFO: renamed from: k */
    public final C9163d0 f46322k;

    /* JADX INFO: renamed from: l */
    public final C8543t f46323l;

    /* JADX INFO: renamed from: x */
    public AbstractC22061L4 f46324x;

    /* JADX INFO: renamed from: y */
    public ListenNowEpoxyController f46325y;

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13122a implements InterfaceC9131C {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ActivityC9033t f46326a;

        public C13122a(ActivityC9033t activityC9033t) {
            this.f46326a = activityC9033t;
        }

        @Override // androidx.lifecycle.InterfaceC9131C
        public final AbstractC9187u getLifecycle() {
            return this.f46326a.f63366a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C13123b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f46327a;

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
            try {
                iArr[EnumC11592U0.NONE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f46327a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13124c extends C20766a<C19328B> {

        /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowFragment$c$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.listennow.ListenNowFragment$concertLocationCollectorDelegate$1$1", m24904f = "ListenNowFragment.kt", m24905l = {144}, m24906m = "emit")
        public static final class a extends AbstractC18775c {

            /* JADX INFO: renamed from: a */
            public C13124c f46329a;

            /* JADX INFO: renamed from: b */
            public /* synthetic */ Object f46330b;

            /* JADX INFO: renamed from: d */
            public int f46332d;

            public a(Continuation<? super a> continuation) {
                super(continuation);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                this.f46330b = obj;
                this.f46332d |= Integer.MIN_VALUE;
                return C13124c.this.emit(null, this);
            }
        }

        public C13124c() {
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // p355Qj.InterfaceC4866h
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object emit(C19328B c19328b, Continuation<? super Unit> continuation) {
            a aVar;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i10 = aVar.f46332d;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f46332d = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(continuation);
                }
            } else {
                aVar = new a(continuation);
            }
            Object obj = aVar.f46330b;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = aVar.f46332d;
            if (i11 == 0) {
                C8541r.m11034b(obj);
                aVar.f46329a = this;
                aVar.f46332d = 1;
                this.f67433a.set((T) c19328b);
                if (Unit.f64582a == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = aVar.f46329a;
                C8541r.m11034b(obj);
            }
            ListenNowFragment listenNowFragment = ListenNowFragment.this;
            BannerTargetLocation bannerTargetLocation = ListenNowFragment.f46303d0;
            listenNowFragment.m16829D1().loadRecommendations(true);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13125d extends C20766a<Boolean> {

        /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowFragment$d$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.listennow.ListenNowFragment$isMotionEnabledCollectorDelegate$1$1", m24904f = "ListenNowFragment.kt", m24905l = {C13449BR.drawableResId}, m24906m = "emit")
        public static final class a extends AbstractC18775c {

            /* JADX INFO: renamed from: a */
            public C13125d f46334a;

            /* JADX INFO: renamed from: b */
            public boolean f46335b;

            /* JADX INFO: renamed from: c */
            public /* synthetic */ Object f46336c;

            /* JADX INFO: renamed from: e */
            public int f46338e;

            public a(Continuation<? super a> continuation) {
                super(continuation);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                this.f46336c = obj;
                this.f46338e |= Integer.MIN_VALUE;
                return C13125d.this.m16834c(false, this);
            }
        }

        public C13125d() {
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /* JADX INFO: renamed from: c */
        public final Object m16834c(boolean z10, Continuation<? super Unit> continuation) {
            a aVar;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i10 = aVar.f46338e;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f46338e = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(continuation);
                }
            } else {
                aVar = new a(continuation);
            }
            Object obj = aVar.f46336c;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = aVar.f46338e;
            if (i11 == 0) {
                C8541r.m11034b(obj);
                Object objValueOf = Boolean.valueOf(z10);
                aVar.f46334a = this;
                aVar.f46335b = z10;
                aVar.f46338e = 1;
                this.f67433a.set((T) objValueOf);
                if (Unit.f64582a == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z10 = aVar.f46335b;
                this = aVar.f46334a;
                C8541r.m11034b(obj);
            }
            ListenNowFragment listenNowFragment = ListenNowFragment.this;
            BannerTargetLocation bannerTargetLocation = ListenNowFragment.f46303d0;
            C11590T0<List<Recommendation>> value = listenNowFragment.m16829D1().getRecommendationsLiveResult().getValue();
            if (value != null) {
                if (value.f41890a != EnumC11592U0.SUCCESS) {
                    value = null;
                }
                if (value != null) {
                    List<Recommendation> list = value.f41892c;
                    ListenNowFragment listenNowFragment2 = ListenNowFragment.this;
                    C11590T0<SocialProfile> value2 = listenNowFragment2.m16829D1().getUserSocialProfileLiveResult().getValue();
                    SocialProfile socialProfile = value2 != null ? value2.f41892c : null;
                    C11590T0<Map<String, List<C15588t0<String, SocialProfile>>>> value3 = listenNowFragment2.m16827B1().getSocialBadgingLiveResult().getValue();
                    Map<String, List<C15588t0<String, SocialProfile>>> map = value3 != null ? value3.f41892c : null;
                    C11590T0<Map<String, InflectionPoints>> value4 = listenNowFragment2.m16829D1().getLiveEventInflectionPointsLiveResult().getValue();
                    Map<String, InflectionPoints> map2 = value4 != null ? value4.f41892c : null;
                    C4755n.a aVar2 = C4755n.f15926a;
                    C11590T0<C5034a<C12174w0>> value5 = listenNowFragment2.m16829D1().getUpsellBannerLiveResult().getValue();
                    C5034a<C12174w0> c5034a = value5 != null ? value5.f41892c : null;
                    aVar2.getClass();
                    BaseCollectionItemView baseCollectionItemViewM7038e = C4755n.a.m7038e(c5034a);
                    C8543t c8543t = listenNowFragment2.f46316b0;
                    listenNowFragment2.m16831F1(list, socialProfile, map, map2, baseCollectionItemViewM7038e, new C13181b(z10, c8543t.isInitialized() ? (C19328B) ((C13124c) c8543t.getValue()).f67433a.get() : null));
                }
            }
            return Unit.f64582a;
        }

        @Override // p355Qj.InterfaceC4866h
        public final /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return m16834c(((Boolean) obj).booleanValue(), continuation);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13127f implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AbstractC22061L4 f46342b;

        public C13127f(AbstractC22061L4 abstractC22061L4) {
            this.f46342b = abstractC22061L4;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C9920e.m14195b(false, C1853i.m3073c(-26683887, true, new C13167M(ListenNowFragment.this, this.f46342b), interfaceC25604n2), interfaceC25604n2, 48, 1);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C13128g extends C19980k implements InterfaceC21222a<Unit> {
        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            ListenNowFragment listenNowFragment = (ListenNowFragment) this.receiver;
            BannerTargetLocation bannerTargetLocation = ListenNowFragment.f46303d0;
            listenNowFragment.getClass();
            C3671p.m5699p(C0953M.m1666g(listenNowFragment), R.id.concert_hub_location_picker_fragment, null, null, new C3669n.a(C3669n.b.ADD), 6);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowFragment$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13129h extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C13129h() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ListenNowFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowFragment$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13130i extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C13130i() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return ListenNowFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowFragment$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13131j extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C13131j() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = ListenNowFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowFragment$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13132k extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f46347b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13132k(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f46347b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f46347b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = ListenNowFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowFragment$l */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13133l extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C13133l() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return ListenNowFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowFragment$m */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13134m extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C13133l f46349a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13134m(C13133l c13133l) {
            super(0);
            this.f46349a = c13133l;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f46349a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowFragment$n */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13135n extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f46350a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13135n(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f46350a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f46350a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowFragment$o */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13136o extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f46351a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13136o(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f46351a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f46351a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowFragment$p */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13137p extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f46353b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13137p(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f46353b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f46353b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = ListenNowFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowFragment$q */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13138q extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C13138q() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return ListenNowFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowFragment$r */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13139r extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C13138q f46355a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13139r(C13138q c13138q) {
            super(0);
            this.f46355a = c13138q;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f46355a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowFragment$s */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13140s extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f46356a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13140s(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f46356a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f46356a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowFragment$t */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13141t extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f46357a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13141t(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f46357a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f46357a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    public ListenNowFragment() {
        C13133l c13133l = new C13133l();
        EnumC8536m enumC8536m = EnumC8536m.NONE;
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(enumC8536m, new C13134m(c13133l));
        C19966H c19966h = C19965G.f64588a;
        this.f46320h = C9009a0.m12306a(this, c19966h.mo26494b(ListenNowViewModel.class), new C13135n(interfaceC8534kM11030a), new C13136o(interfaceC8534kM11030a), new C13137p(interfaceC8534kM11030a));
        InterfaceC8534k interfaceC8534kM11030a2 = C8535l.m11030a(enumC8536m, new C13139r(new C13138q()));
        this.f46321j = C9009a0.m12306a(this, c19966h.mo26494b(ListenNowUnsubscribedViewModel.class), new C13140s(interfaceC8534kM11030a2), new C13141t(interfaceC8534kM11030a2), new C13132k(interfaceC8534kM11030a2));
        this.f46322k = C9009a0.m12306a(this, c19966h.mo26494b(SocialBadgingViewModel.class), new C13129h(), new C13130i(), new C13131j());
        this.f46323l = C8535l.m11031b(new C5064j(7));
        this.f46314Z = C8535l.m11031b(new C3861P(this, 6));
        this.f46316b0 = C8535l.m11031b(new C3862Q(this, 4));
    }

    /* JADX INFO: renamed from: v1 */
    public static Unit m16822v1(ListenNowFragment listenNowFragment) {
        C12762s c12762s = listenNowFragment.f46306M;
        if (c12762s != null) {
            listenNowFragment.m16828C1().getIsCarrier();
            listenNowFragment.m16828C1().loadUnsubscribedMarketingItems().observe(listenNowFragment.getViewLifecycleOwner(), c12762s);
        } else {
            super.showLoader(false);
        }
        return Unit.f64582a;
    }

    /* JADX INFO: renamed from: w1 */
    public static Unit m16823w1(ListenNowFragment listenNowFragment) {
        C7746v c7746v = listenNowFragment.f46305L;
        if (c7746v != null) {
            listenNowFragment.m16829D1().loadRecommendations(false).observe(listenNowFragment.getViewLifecycleOwner(), c7746v);
        } else {
            super.showLoader(false);
        }
        C10813E1 c10813e1 = listenNowFragment.f46307Q;
        if (c10813e1 != null) {
            C8543t c8543t = RecommendationHelper.f46428c;
            RecommendationHelper.C13173b.m16859a().m16856a().observe(listenNowFragment.getViewLifecycleOwner(), c10813e1);
        }
        C11160n c11160n = listenNowFragment.f46308T;
        if (c11160n != null) {
            listenNowFragment.m16829D1().getUserSocialProfileLiveResult().observe(listenNowFragment.getViewLifecycleOwner(), c11160n);
        }
        C12986h c12986h = listenNowFragment.f46309U;
        if (c12986h != null) {
            listenNowFragment.m16827B1().getSocialBadgingLiveResult().observe(listenNowFragment.getViewLifecycleOwner(), c12986h);
        }
        C13057J c13057j = listenNowFragment.f46310V;
        if (c13057j != null) {
            listenNowFragment.m16829D1().getLiveEventInflectionPointsLiveResult().observe(listenNowFragment.getViewLifecycleOwner(), c13057j);
        }
        C13055H c13055h = listenNowFragment.f46311W;
        if (c13055h != null) {
            listenNowFragment.m16829D1().getUpsellBannerLiveResult().observe(listenNowFragment.getViewLifecycleOwner(), c13055h);
        }
        C4059J0 c4059j0 = listenNowFragment.f46315a0;
        if (c4059j0 == null || !c4059j0.isActive()) {
            InterfaceC9131C viewLifecycleOwner = listenNowFragment.getViewLifecycleOwner();
            C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            listenNowFragment.f46315a0 = C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner), null, null, new C13058K(listenNowFragment, null), 3);
        }
        C4059J0 c4059j1 = listenNowFragment.f46317c0;
        if (c4059j1 == null || !c4059j1.isActive()) {
            InterfaceC9131C viewLifecycleOwner2 = listenNowFragment.getViewLifecycleOwner();
            C19981l.m26524f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
            listenNowFragment.f46317c0 = C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner2), null, null, new C13059L(listenNowFragment, null), 3);
        }
        return Unit.f64582a;
    }

    /* JADX INFO: renamed from: x1 */
    public static void m16824x1(ListenNowFragment listenNowFragment, C11590T0 itemsResult) {
        C19981l.m26525g(itemsResult, "itemsResult");
        super.showLoader(false);
        AbstractC22061L4 abstractC22061L4 = listenNowFragment.f46324x;
        if (abstractC22061L4 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        abstractC22061L4.f72127b0.setRefreshing(false);
        EnumC11592U0 enumC11592U0 = itemsResult.f41890a;
        int i10 = enumC11592U0 == null ? -1 : C13123b.f46327a[enumC11592U0.ordinal()];
        if (i10 == 1) {
            C11590T0<List<MarketingItems>> value = listenNowFragment.m16828C1().getMarketingItemsLiveResult().getValue();
            if (value != null) {
                List<MarketingItems> list = value.f41892c;
                Objects.toString(list);
                List<MarketingItems> list2 = list;
                ListenNowUnsubscribedEpoxyController listenNowUnsubscribedEpoxyController = listenNowFragment.f46304H;
                if (listenNowUnsubscribedEpoxyController != null) {
                    listenNowUnsubscribedEpoxyController.setData(list2, Boolean.valueOf(listenNowFragment.m16828C1().getIsCarrier()));
                }
                listenNowFragment.onPageContentReady(listenNowFragment.pageUrl);
                return;
            }
            return;
        }
        if (i10 == 2) {
            if (listenNowFragment.m16041r1()) {
                C0532k.m1028e();
                return;
            } else {
                listenNowFragment.showNetworkErrorPage();
                return;
            }
        }
        if (i10 == 3) {
            if (listenNowFragment.m16041r1()) {
                C0532k.m1028e();
                return;
            } else {
                listenNowFragment.showResponseErrorPage(false);
                return;
            }
        }
        if (i10 != 4) {
            if (i10 != 5) {
                Objects.toString(enumC11592U0);
                return;
            } else {
                listenNowFragment.showResponseErrorPage(true);
                return;
            }
        }
        if (listenNowFragment.m16041r1()) {
            C0532k.m1028e();
        } else {
            listenNowFragment.showResponseErrorPage(true);
        }
    }

    /* JADX INFO: renamed from: y1 */
    public static void m16825y1(ListenNowFragment listenNowFragment, C11590T0 recommendationsResult) {
        C19981l.m26525g(recommendationsResult, "recommendationsResult");
        super.showLoader(false);
        AbstractC22061L4 abstractC22061L4 = listenNowFragment.f46324x;
        if (abstractC22061L4 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        abstractC22061L4.f72127b0.setRefreshing(false);
        EnumC11592U0 enumC11592U0 = recommendationsResult.f41890a;
        int i10 = enumC11592U0 == null ? -1 : C13123b.f46327a[enumC11592U0.ordinal()];
        if (i10 == 1) {
            List<? extends Recommendation> list = (List) recommendationsResult.f41892c;
            C11590T0<SocialProfile> value = listenNowFragment.m16829D1().getUserSocialProfileLiveResult().getValue();
            SocialProfile socialProfile = value != null ? value.f41892c : null;
            C11590T0<Map<String, List<C15588t0<String, SocialProfile>>>> value2 = listenNowFragment.m16827B1().getSocialBadgingLiveResult().getValue();
            Map<String, List<C15588t0<String, SocialProfile>>> map = value2 != null ? value2.f41892c : null;
            C11590T0<Map<String, InflectionPoints>> value3 = listenNowFragment.m16829D1().getLiveEventInflectionPointsLiveResult().getValue();
            Map<String, InflectionPoints> map2 = value3 != null ? value3.f41892c : null;
            C4755n.a aVar = C4755n.f15926a;
            C11590T0<C5034a<C12174w0>> value4 = listenNowFragment.m16829D1().getUpsellBannerLiveResult().getValue();
            C5034a<C12174w0> c5034a = value4 != null ? value4.f41892c : null;
            aVar.getClass();
            listenNowFragment.m16831F1(list, socialProfile, map, map2, C4755n.a.m7038e(c5034a), listenNowFragment.m16826A1());
            return;
        }
        if (i10 == 2) {
            if (listenNowFragment.m16041r1()) {
                C0532k.m1028e();
                return;
            } else {
                listenNowFragment.showNetworkErrorPage();
                return;
            }
        }
        if (i10 == 3) {
            if (listenNowFragment.m16041r1()) {
                C0532k.m1028e();
                return;
            } else {
                listenNowFragment.showResponseErrorPage(false);
                return;
            }
        }
        if (i10 == 4) {
            if (listenNowFragment.m16041r1()) {
                C0532k.m1028e();
                return;
            } else {
                listenNowFragment.showResponseErrorPage(true);
                return;
            }
        }
        if (i10 != 5) {
            Objects.toString(enumC11592U0);
        } else {
            new Throwable().fillInStackTrace();
            listenNowFragment.showResponseErrorPage(true);
        }
    }

    /* JADX INFO: renamed from: A1 */
    public final C13181b m16826A1() {
        Boolean bool;
        C8543t c8543t = this.f46314Z;
        boolean zBooleanValue = true;
        if (c8543t.isInitialized() && (bool = (Boolean) ((C13125d) c8543t.getValue()).f67433a.get()) != null) {
            zBooleanValue = bool.booleanValue();
        }
        C8543t c8543t2 = this.f46316b0;
        return new C13181b(zBooleanValue, c8543t2.isInitialized() ? (C19328B) ((C13124c) c8543t2.getValue()).f67433a.get() : null);
    }

    /* JADX INFO: renamed from: B1 */
    public final SocialBadgingViewModel m16827B1() {
        return (SocialBadgingViewModel) this.f46322k.getValue();
    }

    /* JADX INFO: renamed from: C1 */
    public final ListenNowUnsubscribedViewModel m16828C1() {
        return (ListenNowUnsubscribedViewModel) this.f46321j.getValue();
    }

    /* JADX INFO: renamed from: D1 */
    public final ListenNowViewModel m16829D1() {
        return (ListenNowViewModel) this.f46320h.getValue();
    }

    /* JADX INFO: renamed from: E1 */
    public final void m16830E1() {
        AbstractC10449r abstractC10449r = this.f46313Y;
        if (abstractC10449r == null || abstractC10449r != this.f46325y) {
            ListenNowEpoxyController listenNowEpoxyController = this.f46325y;
            if (listenNowEpoxyController != null) {
                AbstractC22061L4 abstractC22061L4 = this.f46324x;
                if (abstractC22061L4 == null) {
                    C19981l.m26531m("mBinding");
                    throw null;
                }
                abstractC22061L4.f72126a0.setController(listenNowEpoxyController);
            }
            this.f46313Y = this.f46325y;
            this.f46304H = null;
        }
        AbstractC22061L4 abstractC22061L5 = this.f46324x;
        if (abstractC22061L5 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        SwipeRefreshLayout listenNowRefreshLayout = abstractC22061L5.f72127b0;
        C19981l.m26524f(listenNowRefreshLayout, "listenNowRefreshLayout");
        ActivityC9033t activity = getActivity();
        if (activity == null || !C15564i.m19440w(activity)) {
            listenNowRefreshLayout.setEnabled(true);
        }
        AbstractC22061L4 abstractC22061L6 = this.f46324x;
        if (abstractC22061L6 != null) {
            abstractC22061L6.f72126a0.setOverScrollMode(1);
        } else {
            C19981l.m26531m("mBinding");
            throw null;
        }
    }

    @Override // p282N8.InterfaceC3946r
    /* JADX INFO: renamed from: F0, reason: from getter */
    public final String getF46312X() {
        return this.f46312X;
    }

    /* JADX INFO: renamed from: F1 */
    public final void m16831F1(final List<? extends Recommendation> list, final SocialProfile socialProfile, final Map<String, ? extends List<C15588t0<String, SocialProfile>>> map, final Map<String, InflectionPoints> map2, final BaseCollectionItemView baseCollectionItemView, final C13181b c13181b) {
        m16043t1(new InterfaceC21222a() { // from class: com.apple.android.music.listennow.I
            @Override // p803oi.InterfaceC21222a
            public final Object invoke() {
                Recommendation recommendation;
                BannerTargetLocation bannerTargetLocation = ListenNowFragment.f46303d0;
                ListenNowFragment listenNowFragment = this.f46081a;
                listenNowFragment.removeErrorPage();
                List list2 = list;
                listenNowFragment.f46312X = (list2 == null || (recommendation = (Recommendation) C10083v.m14448d0(list2)) == null) ? null : recommendation.getParentRecommendationId();
                ListenNowEpoxyController listenNowEpoxyController = listenNowFragment.f46325y;
                if (listenNowEpoxyController != null) {
                    listenNowEpoxyController.setData(list2, socialProfile, map, map2, baseCollectionItemView, c13181b);
                }
                return Unit.f64582a;
            }
        });
    }

    @Override // com.apple.android.music.common.InterfaceC11509J0
    /* JADX INFO: renamed from: P */
    public final void mo15785P() {
        toString();
        ListenNowViewModel listenNowViewModelM16829D1 = m16829D1();
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        listenNowViewModelM16829D1.refreshForUpsellBanner(viewLifecycleOwner);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageContext() {
        return "Home";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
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

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageId() {
        return "HomeLanding";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageType() {
        return "Home";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p669h8.InterfaceC18885b
    public final RecyclerView getRecyclerView() {
        AbstractC22061L4 abstractC22061L4 = this.f46324x;
        if (abstractC22061L4 != null) {
            return abstractC22061L4.f72126a0;
        }
        C19981l.m26531m("mBinding");
        throw null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p669h8.InterfaceC18885b
    public final List<C18884a> getTitleScrollListenerViewBundles() {
        return (List) this.f46323l.getValue();
    }

    @Override // com.apple.android.music.common.InterfaceC11509J0
    /* JADX INFO: renamed from: h0 */
    public final boolean mo15786h0(String bannerSetId) {
        C5034a<C12174w0> c5034a;
        C19981l.m26525g(bannerSetId, "bannerSetId");
        C11590T0<C5034a<C12174w0>> value = m16829D1().getUpsellBannerLiveResult().getValue();
        return C19981l.m26521c((value == null || (c5034a = value.f41892c) == null) ? null : c5034a.mo7340b(), bannerSetId);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void observeChangesForNavigationFragment() {
        super.observeChangesForNavigationFragment();
        final C13122a c13122a = this.f46319g;
        if (c13122a != null) {
            InterfaceC15617d interfaceC15617d = this.observeChangesFromActivity;
            if (interfaceC15617d != null) {
                interfaceC15617d.clearAllObservers(c13122a);
            }
            InterfaceC15617d interfaceC15617d2 = this.observeChangesFromActivity;
            if (interfaceC15617d2 != null) {
                interfaceC15617d2.observeEvent(72, new BasePropertiesChangeViewModelObserver<Object>(c13122a) { // from class: com.apple.android.music.listennow.ListenNowFragment$observeChangesForNavigationFragment$1$1
                    @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                    public void onUpdate(Object payload) {
                        BannerTargetLocation bannerTargetLocation = ListenNowFragment.f46303d0;
                        this.m16829D1().reload(false);
                    }
                });
            }
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (bundle == null || !bundle.containsKey("saved_state_view_holders")) {
            m16829D1().onRestoreInstanceState(this.f46325y);
            return;
        }
        ListenNowEpoxyController listenNowEpoxyController = this.f46325y;
        if (listenNowEpoxyController != null) {
            listenNowEpoxyController.onRestoreInstanceState(bundle);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onBottomSheetCollapsed() {
        super.onBottomSheetCollapsed();
        ListenNowEpoxyController listenNowEpoxyController = this.f46325y;
        if (listenNowEpoxyController != null) {
            listenNowEpoxyController.restartMotion();
        }
    }

    @Override // com.apple.android.music.common.fragment.TopNavigationEpoxyFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onBottomSheetExpanded() {
        super.onBottomSheetExpanded();
        ListenNowEpoxyController listenNowEpoxyController = this.f46325y;
        if (listenNowEpoxyController != null) {
            listenNowEpoxyController.pauseMotion();
        }
    }

    /* JADX WARN: Type inference failed for: r3v7, types: [com.apple.android.music.listennow.J] */
    /* JADX WARN: Type inference failed for: r3v8, types: [com.apple.android.music.listennow.H] */
    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityC9033t activityC9033tRequireActivity = requireActivity();
        C19981l.m26524f(activityC9033tRequireActivity, "requireActivity(...)");
        this.f46319g = new C13122a(activityC9033tRequireActivity);
        this.metricsPageRenderEvent = new PageRenderEvent(this);
        this.f46305L = new C7746v(this, 2);
        int i10 = 1;
        this.f46307Q = new C10813E1(this, i10);
        this.f46308T = new C11160n(this, i10);
        this.f46309U = new C12986h(this, i10);
        this.f46310V = new InterfaceC9141K() { // from class: com.apple.android.music.listennow.J
            @Override // androidx.lifecycle.InterfaceC9141K
            public final void onChanged(Object obj) {
                C11590T0 inflectionResult = (C11590T0) obj;
                BannerTargetLocation bannerTargetLocation = ListenNowFragment.f46303d0;
                C19981l.m26525g(inflectionResult, "inflectionResult");
                EnumC11592U0 enumC11592U0 = inflectionResult.f41890a;
                if ((enumC11592U0 == null ? -1 : ListenNowFragment.C13123b.f46327a[enumC11592U0.ordinal()]) != 1) {
                    Objects.toString(enumC11592U0);
                    return;
                }
                ListenNowFragment listenNowFragment = this.f46088a;
                C11590T0<List<Recommendation>> value = listenNowFragment.m16829D1().getRecommendationsLiveResult().getValue();
                if (value != null) {
                    List<Recommendation> list = value.f41892c;
                    C11590T0<SocialProfile> value2 = listenNowFragment.m16829D1().getUserSocialProfileLiveResult().getValue();
                    SocialProfile socialProfile = value2 != null ? value2.f41892c : null;
                    C11590T0<Map<String, List<C15588t0<String, SocialProfile>>>> value3 = listenNowFragment.m16827B1().getSocialBadgingLiveResult().getValue();
                    Map<String, List<C15588t0<String, SocialProfile>>> map = value3 != null ? value3.f41892c : null;
                    Map<String, InflectionPoints> map2 = (Map) inflectionResult.f41892c;
                    C4755n.a aVar = C4755n.f15926a;
                    C11590T0<C5034a<C12174w0>> value4 = listenNowFragment.m16829D1().getUpsellBannerLiveResult().getValue();
                    C5034a<C12174w0> c5034a = value4 != null ? value4.f41892c : null;
                    aVar.getClass();
                    listenNowFragment.m16831F1(list, socialProfile, map, map2, C4755n.a.m7038e(c5034a), listenNowFragment.m16826A1());
                }
            }
        };
        this.f46311W = new InterfaceC9141K() { // from class: com.apple.android.music.listennow.H
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.InterfaceC9141K
            public final void onChanged(Object obj) {
                ListenNowEpoxyController listenNowEpoxyController;
                C11590T0 bannerResult = (C11590T0) obj;
                BannerTargetLocation bannerTargetLocation = ListenNowFragment.f46303d0;
                C19981l.m26525g(bannerResult, "bannerResult");
                EnumC11592U0 enumC11592U0 = bannerResult.f41890a;
                if ((enumC11592U0 == null ? -1 : ListenNowFragment.C13123b.f46327a[enumC11592U0.ordinal()]) != 1) {
                    Objects.toString(enumC11592U0);
                    return;
                }
                ListenNowFragment listenNowFragment = this.f46080a;
                C11590T0<List<Recommendation>> value = listenNowFragment.m16829D1().getRecommendationsLiveResult().getValue();
                if (value != null) {
                    C4755n.a aVar = C4755n.f15926a;
                    C12174w0 c12174w0 = (C12174w0) bannerResult.f41892c;
                    aVar.getClass();
                    BaseCollectionItemView baseCollectionItemViewM7038e = C4755n.a.m7038e(c12174w0);
                    List<Recommendation> list = value.f41892c;
                    C11590T0<SocialProfile> value2 = listenNowFragment.m16829D1().getUserSocialProfileLiveResult().getValue();
                    SocialProfile socialProfile = value2 != null ? value2.f41892c : null;
                    C11590T0<Map<String, List<C15588t0<String, SocialProfile>>>> value3 = listenNowFragment.m16827B1().getSocialBadgingLiveResult().getValue();
                    Map<String, List<C15588t0<String, SocialProfile>>> map = value3 != null ? value3.f41892c : null;
                    C11590T0<Map<String, InflectionPoints>> value4 = listenNowFragment.m16829D1().getLiveEventInflectionPointsLiveResult().getValue();
                    listenNowFragment.m16831F1(list, socialProfile, map, value4 != null ? value4.f41892c : null, baseCollectionItemViewM7038e, listenNowFragment.m16826A1());
                    if (baseCollectionItemViewM7038e == null || (listenNowEpoxyController = listenNowFragment.f46325y) == null) {
                        return;
                    }
                    listenNowEpoxyController.addModelBuildListener(listenNowFragment.new C13126e());
                }
            }
        };
        this.f46306M = new C12762s(this, 1);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C19981l.m26525g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        setPlayActivityFeatureName("home");
        AbstractC22061L4 abstractC22061L4 = (AbstractC22061L4) C8878g.m11715d(inflater, R.layout.fragment_listen_now, viewGroup, false, C8878g.f31039b);
        ComposeView composeView = abstractC22061L4.f72124Y;
        composeView.setViewCompositionStrategy(InterfaceC21454i1.c.f69620a);
        composeView.setContent(new C1852h(239807103, new C13127f(abstractC22061L4), true));
        abstractC22061L4.f72127b0.setEnabled(!C15564i.m19440w(getActivity()));
        ScrollInterceptingEpoxyRecyclerView listenNowRecycler = abstractC22061L4.f72126a0;
        C19981l.m26524f(listenNowRecycler, "listenNowRecycler");
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C11934a.m16097d(listenNowRecycler, viewLifecycleOwner, getFloatingElementsViewModel().getContainerBottomGradientOverlayColor(), false);
        this.f46324x = abstractC22061L4;
        ActivityC9033t activityC9033tRequireActivity = requireActivity();
        C19981l.m26524f(activityC9033tRequireActivity, "requireActivity(...)");
        ListenNowViewModel listenNowViewModelM16829D1 = m16829D1();
        C13128g c13128g = new C13128g(0, this, ListenNowFragment.class, "showConcertLocationPicker", "showConcertLocationPicker()V", 0);
        InterfaceC9131C viewLifecycleOwner2 = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C7753b c7753b = new C7753b(viewLifecycleOwner2, m16827B1());
        InterfaceC9131C viewLifecycleOwner3 = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        ListenNowEpoxyController listenNowEpoxyController = new ListenNowEpoxyController(activityC9033tRequireActivity, listenNowViewModelM16829D1, c13128g, c7753b, viewLifecycleOwner3);
        AbstractC22061L4 abstractC22061L5 = this.f46324x;
        if (abstractC22061L5 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        abstractC22061L5.f72126a0.setController(listenNowEpoxyController);
        this.f46325y = listenNowEpoxyController;
        AbstractC22061L4 abstractC22061L6 = this.f46324x;
        if (abstractC22061L6 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        abstractC22061L6.f72127b0.setOnRefreshListener(new C13168N(this));
        MutableLiveData mutableLiveData = StoreListener.f52559i;
        if (mutableLiveData != null) {
            mutableLiveData.observe(getViewLifecycleOwner(), new InterfaceC9141K<C2315b>() { // from class: com.apple.android.music.listennow.ListenNowFragment$setupListeners$2
                @Override // androidx.lifecycle.InterfaceC9141K
                public void onChanged(C2315b e10) {
                    if (e10 != null) {
                        ListenNowFragment listenNowFragment = this.this$0;
                        BannerTargetLocation bannerTargetLocation = ListenNowFragment.f46303d0;
                        listenNowFragment.onSubscriptionStatusUpdateEvent(e10);
                    }
                }
            });
        }
        C19465u0.f62547a.getClass();
        C9180n.m12819b(C19465u0.m25830l(), null, 3).observe(getViewLifecycleOwner(), new InterfaceC9141K<Boolean>() { // from class: com.apple.android.music.listennow.ListenNowFragment$setupListeners$3
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(Boolean t9) {
                BannerTargetLocation bannerTargetLocation = ListenNowFragment.f46303d0;
                this.this$0.reload();
            }
        });
        AbstractC22061L4 abstractC22061L7 = this.f46324x;
        if (abstractC22061L7 != null) {
            return abstractC22061L7.f31017d;
        }
        C19981l.m26531m("mBinding");
        throw null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroy() {
        InterfaceC15617d interfaceC15617d;
        super.onDestroy();
        C13122a c13122a = this.f46319g;
        if (c13122a == null || (interfaceC15617d = this.observeChangesFromActivity) == null) {
            return;
        }
        interfaceC15617d.clearAllObservers(c13122a);
    }

    @Override // com.apple.android.music.common.fragment.TopNavigationEpoxyFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroyView() {
        super.onDestroyView();
        AbstractC22061L4 abstractC22061L4 = this.f46324x;
        if (abstractC22061L4 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        abstractC22061L4.f72126a0.m14892z0();
        this.f46325y = null;
        this.f46313Y = null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onFragmentChange(boolean z10) {
        super.onFragmentChange(z10);
        ((C11562Q0) this.f46318f.getValue()).getClass();
        C4777a.f15977a.getClass();
        boolean zM7054h = C4777a.m7054h();
        if (z10) {
            boolean z11 = this.f46313Y == this.f46325y;
            boolean isCarrier = m16828C1().getIsCarrier();
            if (zM7054h && z11) {
                reload();
                ListenNowEpoxyController listenNowEpoxyController = this.f46325y;
                if (listenNowEpoxyController != null) {
                    listenNowEpoxyController.onListenNowTabShown();
                }
            } else if (z11 ^ zM7054h) {
                m16832z1();
            } else if (!zM7054h && isCarrier) {
                m16832z1();
            }
            RecyclerView recyclerView = getRecyclerView();
            RecyclerView.AbstractC9413n layoutManager = recyclerView != null ? recyclerView.getLayoutManager() : null;
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            if (linearLayoutManager != null) {
                C11590T0<C5034a<C12174w0>> value = m16829D1().getUpsellBannerLiveResult().getValue();
                C5034a<C12174w0> c5034a = value != null ? value.f41892c : null;
                C5034a<C12174w0> c5034a2 = c5034a != null ? c5034a : null;
                if (c5034a2 != null) {
                    C4755n.a aVar = C4755n.f15926a;
                    int iM13398e1 = linearLayoutManager.m13398e1();
                    aVar.getClass();
                    C4755n.a.m7039f(c5034a2, iM13398e1);
                }
            }
        }
        if (getContext() == null || MediaPlaybackPreferences.getInstance().areMusicVideosAllowed() == this.areMusicVideosAllowed) {
            return;
        }
        this.areMusicVideosAllowed = MediaPlaybackPreferences.getInstance().areMusicVideosAllowed();
        if (zM7054h) {
            m16829D1().reload(true);
        }
    }

    @Override // com.apple.android.music.common.fragment.TopNavigationEpoxyFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onFragmentHidden(boolean z10) {
        super.onFragmentHidden(z10);
        if (z10) {
            ListenNowEpoxyController listenNowEpoxyController = this.f46325y;
            if (listenNowEpoxyController != null) {
                listenNowEpoxyController.pauseMotion();
                return;
            }
            return;
        }
        ListenNowEpoxyController listenNowEpoxyController2 = this.f46325y;
        if (listenNowEpoxyController2 != null) {
            listenNowEpoxyController2.restartMotion();
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onPause() {
        super.onPause();
        m16829D1().onSaveInstanceState(this.f46325y);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onSaveInstanceState(Bundle outState) {
        ListenNowEpoxyController listenNowEpoxyController;
        C19981l.m26525g(outState, "outState");
        super.onSaveInstanceState(outState);
        if (!isCurrentNavigationDestination() || (listenNowEpoxyController = this.f46325y) == null) {
            return;
        }
        listenNowEpoxyController.onSaveInstanceState(outState);
    }

    @Override // com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStart() {
        super.onStart();
        ListenNowEpoxyController listenNowEpoxyController = this.f46325y;
        if (listenNowEpoxyController != null) {
            listenNowEpoxyController.setImpressionLogger(getF27290a());
        }
        if (m16828C1() != null) {
            m16828C1().setShowTasteProfileUpsell(false);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onSubscriptionStatusUpdateEvent(C2315b e10) {
        C19981l.m26525g(e10, "e");
        e10.m3646c();
        e10.m3644a();
        e10.m3647d();
        if (e10.m3646c() && e10.m3644a()) {
            if (e10.m3645b()) {
                Iterator it = this.f42709d.iterator();
                while (it.hasNext()) {
                    C2460I.m3873a((InterfaceC4124r0) it.next(), null);
                }
            }
            m16832z1();
            return;
        }
        if (e10.m3647d()) {
            m16828C1().setCarrier(true);
            m16832z1();
        } else if (!e10.m3646c()) {
            m16832z1();
        } else if (e10.m3645b()) {
            m16832z1();
        }
    }

    @Override // com.apple.android.music.common.fragment.TopNavigationEpoxyFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        ((C11562Q0) this.f46318f.getValue()).getClass();
        C4777a.f15977a.getClass();
        if (C4777a.m7054h()) {
            m16832z1();
        }
        onPageContentReady(this.pageUrl);
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void reload() {
        removeErrorPage();
        m16832z1();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadFromFavoriteUpdateEvent(C11954v0 newFavoriteStateItem) {
        C19981l.m26525g(newFavoriteStateItem, "newFavoriteStateItem");
        m16829D1().reload(false);
    }

    @Override // com.apple.android.music.common.fragment.TopNavigationEpoxyFragment, com.apple.android.music.common.fragment.C11883a
    public final void showLoader(boolean z10) {
        ListenNowEpoxyController listenNowEpoxyController;
        C10451s adapter;
        if (!z10 || !C19981l.m26521c(this.f46313Y, this.f46325y) || (listenNowEpoxyController = this.f46325y) == null || (adapter = listenNowEpoxyController.getAdapter()) == null || adapter.f38124l <= 0) {
            super.showLoader(z10);
        }
    }

    @Override // com.apple.android.music.common.fragment.TopNavigationEpoxyFragment
    /* JADX INFO: renamed from: u1 */
    public final void mo16044u1() {
        m16829D1().reload(false);
        m16827B1().reload(true);
    }

    @Override // com.apple.android.music.common.InterfaceC11509J0
    /* JADX INFO: renamed from: z */
    public final boolean mo15787z(String bannerId) {
        C5034a<C12174w0> c5034a;
        C19981l.m26525g(bannerId, "bannerId");
        C11590T0<C5034a<C12174w0>> value = m16829D1().getUpsellBannerLiveResult().getValue();
        return C19981l.m26521c((value == null || (c5034a = value.f41892c) == null) ? null : c5034a.mo7341j(), bannerId);
    }

    /* JADX INFO: renamed from: z1 */
    public final void m16832z1() {
        if (initLoadContent()) {
            C8543t c8543t = this.f46318f;
            ((C11562Q0) c8543t.getValue()).getClass();
            C4777a.f15977a.getClass();
            boolean zM7054h = C4777a.m7054h();
            LinkedHashSet linkedHashSet = this.f42709d;
            if (zM7054h && !m16828C1().getShowTasteProfileUpsell()) {
                m16830E1();
                if (linkedHashSet.isEmpty()) {
                    showLoader(true);
                    m16042s1(null, new C3863S(this, 4));
                    return;
                }
                return;
            }
            if (C15564i.m19436s() == EnumC15595x.HAS_CIP_LINKED_INDICATOR) {
                m16830E1();
                return;
            }
            AbstractC10449r abstractC10449r = this.f46313Y;
            if (abstractC10449r == null || abstractC10449r != this.f46304H) {
                ListenNowUnsubscribedEpoxyController listenNowUnsubscribedEpoxyController = new ListenNowUnsubscribedEpoxyController(new WeakReference(requireActivity()));
                AbstractC22061L4 abstractC22061L4 = this.f46324x;
                if (abstractC22061L4 == null) {
                    C19981l.m26531m("mBinding");
                    throw null;
                }
                abstractC22061L4.f72126a0.setController(listenNowUnsubscribedEpoxyController);
                this.f46304H = listenNowUnsubscribedEpoxyController;
                this.f46313Y = listenNowUnsubscribedEpoxyController;
            }
            ((C11562Q0) c8543t.getValue()).getClass();
            if (C4777a.m7054h()) {
                ListenNowUnsubscribedEpoxyController listenNowUnsubscribedEpoxyController2 = this.f46304H;
                if (listenNowUnsubscribedEpoxyController2 != null) {
                    listenNowUnsubscribedEpoxyController2.setData(null, Boolean.valueOf(m16828C1().getIsCarrier()));
                }
                onPageContentReady(this.pageUrl);
                return;
            }
            if (linkedHashSet.isEmpty()) {
                showLoader(true);
                m16042s1(null, new C4762f(this, 5));
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13126e implements InterfaceC10413c0 {
        public C13126e() {
        }

        @Override // com.airbnb.epoxy.InterfaceC10413c0
        /* JADX INFO: renamed from: a */
        public final void mo14940a(C10438o result) {
            C19981l.m26525g(result, "result");
            ListenNowFragment listenNowFragment = ListenNowFragment.this;
            ListenNowEpoxyController listenNowEpoxyController = listenNowFragment.f46325y;
            if (listenNowEpoxyController != null) {
                listenNowEpoxyController.removeModelBuildListener(this);
            }
            result.m14962a(new a(listenNowFragment));
        }

        /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowFragment$e$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements InterfaceC18051b {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ListenNowFragment f46340a;

            public a(ListenNowFragment listenNowFragment) {
                this.f46340a = listenNowFragment;
            }

            @Override // p596d5.InterfaceC18051b
            /* JADX INFO: renamed from: a */
            public final void mo8623a(int i10, int i11) {
                if (i10 == 0 && i11 == 1) {
                    this.f46340a.scrollToTop();
                }
            }

            @Override // p596d5.InterfaceC18051b
            /* JADX INFO: renamed from: b */
            public final void mo8624b(int i10, int i11) {
            }

            @Override // p596d5.InterfaceC18051b
            /* JADX INFO: renamed from: e */
            public final void mo8626e(int i10, int i11) {
            }

            @Override // p596d5.InterfaceC18051b
            /* JADX INFO: renamed from: d */
            public final void mo8625d(int i10, int i11, Object obj) {
            }
        }
    }
}
