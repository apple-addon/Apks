package com.apple.android.music.commerce.fragments;

import ai.C8535l;
import ai.C8537n;
import ai.C8541r;
import ai.EnumC8536m;
import ai.InterfaceC8527d;
import ai.InterfaceC8534k;
import android.accounts.NetworkErrorException;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.webkit.CookieManager;
import android.webkit.WebBackForwardList;
import android.webkit.WebHistoryItem;
import android.widget.FrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C8990H;
import androidx.fragment.app.C9008a;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9170h;
import androidx.lifecycle.InterfaceC9183q;
import bi.C10076o;
import bi.C10086y;
import com.apple.android.music.R;
import com.apple.android.music.account.DialogConnectorViewModel;
import com.apple.android.music.collection.mediaapi.fragment.ViewOnClickListenerC10937U;
import com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel;
import com.apple.android.music.commerce.WebViewModel;
import com.apple.android.music.commerce.events.CreateAccountEvent;
import com.apple.android.music.commerce.events.InitiateSubscriptionPurchaseEvent;
import com.apple.android.music.commerce.events.LogoutEvent;
import com.apple.android.music.commerce.jsinterface.ITunes;
import com.apple.android.music.commerce.jsinterface.listener.StoreEventsListener;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.figarometrics.events.BuyConfirmedEvent;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.subscription.MusicReason;
import com.apple.android.music.storeapi.model.Error;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatus;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.apple.android.music.utils.C15516Q;
import com.apple.android.music.utils.C15532W;
import com.apple.android.music.utils.C15557f1;
import com.apple.android.music.utils.C15597y;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.utils.StoreListener;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import com.google.android.exoplayer2.C16311C;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Stack;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import org.json.JSONException;
import org.json.JSONObject;
import p006A6.C0087m;
import p064Ck.C0701l0;
import p066D0.C0732b;
import p067D1.C0767v;
import p084Di.C0896s;
import p087E.C0911a;
import p089E1.C0953M;
import p118F9.C1364j;
import p128Fj.C1465n;
import p137G7.C1573a;
import p137G7.C1577e;
import p138G8.C1584e;
import p149Gj.C1708A;
import p149Gj.C1732w;
import p195J3.C2495e;
import p195J3.C2505j;
import p212K.C2971P;
import p262M9.C3671p;
import p282N8.C3938j;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p334Pj.C4677c;
import p347Qb.C4777a;
import p347Qb.EnumC4783g;
import p368Rb.C5063i;
import p424U5.C6644e;
import p449Vb.C7087B;
import p567b9.C9874a;
import p609e.AbstractC18209t;
import p609e.DialogC18202m;
import p661h.AbstractC18834c;
import p661h.C18841j;
import p681i.C19027g;
import p712ja.C19418a1;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p865s3.AbstractC23015a;
import p943x2.InterfaceC24886h;
import p952xb.C25083c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC8527d
@Metadata(m26486d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\f\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\f\u0010\u000f¨\u0006\u0010"}, m26487d2 = {"Lcom/apple/android/music/commerce/fragments/StorePageFragment;", "Lcom/apple/android/music/commerce/fragments/F;", "", "Lcom/apple/android/music/commerce/jsinterface/listener/StoreEventsListener;", "<init>", "()V", "Lcom/apple/android/music/commerce/events/InitiateSubscriptionPurchaseEvent;", "event", "", "onEvent", "(Lcom/apple/android/music/commerce/events/InitiateSubscriptionPurchaseEvent;)V", "Lcom/apple/android/music/commerce/events/CreateAccountEvent;", "onEventMainThread", "(Lcom/apple/android/music/commerce/events/CreateAccountEvent;)V", "Lcom/apple/android/music/commerce/events/LogoutEvent;", "(Lcom/apple/android/music/commerce/events/LogoutEvent;)V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public class StorePageFragment extends C11320F implements StoreEventsListener {

    /* JADX INFO: renamed from: L */
    public static final /* synthetic */ int f41315L = 0;

    /* JADX INFO: renamed from: H */
    public AbstractC18834c<C18841j> f41316H;

    /* JADX INFO: renamed from: b */
    public FrameLayout f41317b;

    /* JADX INFO: renamed from: c */
    public C1577e f41318c;

    /* JADX INFO: renamed from: d */
    public Intent f41319d;

    /* JADX INFO: renamed from: e */
    public Loader f41320e;

    /* JADX INFO: renamed from: f */
    public C11318D f41321f;

    /* JADX INFO: renamed from: g */
    public boolean f41322g;

    /* JADX INFO: renamed from: h */
    public Toolbar f41323h;

    /* JADX INFO: renamed from: j */
    public CustomTextView f41324j;

    /* JADX INFO: renamed from: k */
    public final C9163d0 f41325k;

    /* JADX INFO: renamed from: l */
    public String f41326l;

    /* JADX INFO: renamed from: x */
    public final C9163d0 f41327x;

    /* JADX INFO: renamed from: y */
    public final C9163d0 f41328y;

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.StorePageFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C11348a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f41329a;

        static {
            int[] iArr = new int[EnumC4783g.values().length];
            try {
                iArr[EnumC4783g.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC4783g.CANCELLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC4783g.FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f41329a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.StorePageFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.fragments.StorePageFragment$initiateSubscriptionPurchase$1$1", m24904f = "StorePageFragment.kt", m24905l = {624}, m24906m = "invokeSuspend")
    public static final class C11349b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f41330a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f41331b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ StorePageFragment f41332c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11349b(String str, StorePageFragment storePageFragment, Continuation<? super C11349b> continuation) {
            super(2, continuation);
            this.f41331b = str;
            this.f41332c = storePageFragment;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11349b(this.f41331b, this.f41332c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11349b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f41330a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C4777a c4777a = C4777a.f15977a;
                this.f41330a = 1;
                c4777a.getClass();
                obj = C4777a.m7058l(this.f41331b, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            StorePageFragment.m15698l1(this.f41332c, (EnumC4783g) obj);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.StorePageFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11350c implements InterfaceC9170h {
        public C11350c() {
        }

        @Override // androidx.lifecycle.InterfaceC9170h
        public final void onStart(InterfaceC9131C owner) {
            C19981l.m26525g(owner, "owner");
            ((OffersOrStorePageVisibilityViewModel) StorePageFragment.this.f41328y.getValue()).onStorePageStarted();
        }

        @Override // androidx.lifecycle.InterfaceC9170h
        public final void onStop(InterfaceC9131C interfaceC9131C) {
            ((OffersOrStorePageVisibilityViewModel) StorePageFragment.this.f41328y.getValue()).onStorePageStopped();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.StorePageFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11351d extends AbstractC18209t {
        public C11351d() {
            super(true);
        }

        @Override // p609e.AbstractC18209t
        /* JADX INFO: renamed from: b */
        public final void mo6725b() {
            StorePageFragment storePageFragment = StorePageFragment.this;
            Objects.toString(storePageFragment.mo15664A1().getCurrentUpButton());
            ITunes.JSButtons currentUpButton = storePageFragment.mo15664A1().getCurrentUpButton();
            if (currentUpButton != null) {
                storePageFragment.m15704J1(currentUpButton);
            } else {
                if (storePageFragment.requireActivity().m12337M().m12166Q()) {
                    return;
                }
                storePageFragment.m15709O1(0, null);
                m24230f(false);
                storePageFragment.dismiss();
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.StorePageFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11352e extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C11352e() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return StorePageFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.StorePageFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11353f extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C11353f() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return StorePageFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.StorePageFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11354g extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C11354g() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = StorePageFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.StorePageFragment$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11355h extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C11355h() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return StorePageFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.StorePageFragment$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11356i extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C11356i() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return StorePageFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.StorePageFragment$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11357j extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C11357j() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = StorePageFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.StorePageFragment$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11358k extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C11358k() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return StorePageFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.StorePageFragment$l */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11359l extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C11358k f41342a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11359l(C11358k c11358k) {
            super(0);
            this.f41342a = c11358k;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f41342a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.StorePageFragment$m */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11360m extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f41343a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11360m(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f41343a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f41343a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.StorePageFragment$n */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11361n extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f41344a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11361n(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f41344a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f41344a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.StorePageFragment$o */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11362o extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f41346b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11362o(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f41346b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f41346b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = StorePageFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public StorePageFragment() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C11359l(new C11358k()));
        C19966H c19966h = C19965G.f64588a;
        this.f41325k = C9009a0.m12306a(this, c19966h.mo26494b(WebViewModel.class), new C11360m(interfaceC8534kM11030a), new C11361n(interfaceC8534kM11030a), new C11362o(interfaceC8534kM11030a));
        this.f41327x = C9009a0.m12306a(this, c19966h.mo26494b(DialogConnectorViewModel.class), new C11352e(), new C11353f(), new C11354g());
        this.f41328y = C9009a0.m12306a(this, c19966h.mo26494b(OffersOrStorePageVisibilityViewModel.class), new C11355h(), new C11356i(), new C11357j());
    }

    /* JADX INFO: renamed from: l1 */
    public static final void m15698l1(StorePageFragment storePageFragment, EnumC4783g enumC4783g) {
        storePageFragment.getClass();
        C4777a.f15977a.getClass();
        Objects.toString(enumC4783g);
        int i10 = C11348a.f41329a[enumC4783g.ordinal()];
        if (i10 == 1) {
            storePageFragment.mo15664A1().setSubscriptionStatus(C4777a.f15984h);
            String buyCallback = storePageFragment.mo15664A1().getBuyCallback();
            storePageFragment.showLoader(false);
            storePageFragment.mo15664A1().setSubscriptionWasSuccess(true);
            if (buyCallback != null) {
                storePageFragment.m15707M1(C2505j.m3999e("javascript:", buyCallback, "('success', '", storePageFragment.mo15664A1().getBuyParams(), "');"));
            }
            SubscriptionStatus subscriptionStatus = storePageFragment.mo15664A1().getSubscriptionStatus();
            if (subscriptionStatus != null) {
                storePageFragment.m15710P1(subscriptionStatus);
                return;
            }
            return;
        }
        if (i10 == 2) {
            storePageFragment.m15705K1();
            return;
        }
        if (i10 != 3) {
            throw new C8537n();
        }
        long j10 = C4777a.f15983g;
        Long lValueOf = Long.valueOf(j10);
        if (j10 == 0) {
            lValueOf = null;
        }
        int iLongValue = lValueOf != null ? (int) lValueOf.longValue() : C4777a.f15982f;
        storePageFragment.showLoader(false);
        storePageFragment.mo15664A1().getBuyCallback();
        StringBuilder sbM226b = C0087m.m226b("javascript:", storePageFragment.mo15664A1().getBuyCallback(), "('error', '", storePageFragment.mo15664A1().getBuyParams(), "','");
        sbM226b.append(iLongValue);
        sbM226b.append("');");
        storePageFragment.m15707M1(sbM226b.toString());
        storePageFragment.mo15664A1().setPurchaseWasInProcess(false);
    }

    /* JADX INFO: renamed from: A1 */
    public WebViewModel mo15664A1() {
        return (WebViewModel) this.f41325k.getValue();
    }

    /* JADX INFO: renamed from: B1 */
    public final void m15699B1(String str) {
        toString();
        if (str == null || str.length() == 0) {
            return;
        }
        C25083c.m31179b(C0767v.m1394e(), C10086y.f36820a, C1732w.m2970B(str, "<key>kind</key><string>authorization</string>", "<key>kind</key><string>default</string>"), new C11327J(this, 0));
    }

    /* JADX INFO: renamed from: C1 */
    public void mo15665C1(Throwable th2) {
        if (th2 instanceof NetworkErrorException) {
            showLoader(false);
        }
        Objects.toString(th2);
        m15709O1(0, null);
        ExtensionsKt.m19317w(this);
    }

    /* JADX INFO: renamed from: D1 */
    public void mo15666D1(Response response) {
        if (response == null) {
            m15709O1(0, null);
            return;
        }
        mo15664A1().setUrl(response.getRequestUrl());
        m15702H1(response);
    }

    /* JADX INFO: renamed from: E1 */
    public final void m15700E1(Dialog dialog) {
        if (dialog == null || dialog.getCurrentFocus() == null) {
            return;
        }
        Object systemService = requireActivity().getSystemService("input_method");
        C19981l.m26523e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        View currentFocus = dialog.getCurrentFocus();
        inputMethodManager.hideSoftInputFromWindow(currentFocus != null ? currentFocus.getWindowToken() : null, 0);
    }

    /* JADX INFO: renamed from: F1 */
    public final void m15701F1(String str, String str2) {
        mo15664A1().getIsPurchaseWasInProcess();
        toString();
        mo15664A1().setBuyParams(str);
        if (str2 != null) {
            mo15664A1().setBuyCallback(str2);
        }
        if (mo15664A1().getIsPurchaseWasInProcess()) {
            m15706L1();
        } else {
            mo15664A1().setPurchaseWasInProcess(true);
            if (str != null) {
                C4101g.m6221c(C0911a.m1575g(this), null, null, new C11349b(str, this, null), 3);
            }
        }
        showLoader(true);
    }

    /* JADX INFO: renamed from: G1 */
    public boolean mo15667G1() {
        return mo15664A1().getIsPurchaseWasInProcess();
    }

    /* JADX INFO: renamed from: H1 */
    public final void m15702H1(Response response) {
        C1577e c1577e;
        C19981l.m26525g(response, "response");
        String url = mo15664A1().getUrl();
        if (url != null) {
            ActivityC9033t activity = getActivity();
            mo15664A1().getReason();
            Objects.toString(activity);
            ActivityC9033t activity2 = getActivity();
            if (activity2 == null || activity2.isFinishing() || (c1577e = this.f41318c) == null) {
                return;
            }
            c1577e.clearCache(false);
            mo15664A1().initITunes(url, this);
            List<Pair<String, Object>> entries = response.getHeaders().getEntries();
            CookieManager cookieManager = CookieManager.getInstance();
            HashMap<String, String> map = new HashMap<>();
            for (Pair<String, Object> pair : entries) {
                if (pair.getSecond() instanceof String) {
                    Object second = pair.getSecond();
                    C19981l.m26523e(second, "null cannot be cast to non-null type kotlin.String");
                    String str = (String) second;
                    if (!C1732w.m2980y(pair.getFirst(), "set-cookie", true)) {
                        String first = pair.getFirst();
                        Locale locale = Locale.getDefault();
                        C19981l.m26524f(locale, "getDefault(...)");
                        String lowerCase = first.toLowerCase(locale);
                        C19981l.m26524f(lowerCase, "toLowerCase(...)");
                        if (!C1732w.m2973E(lowerCase, "x-apple", false)) {
                            String first2 = pair.getFirst();
                            Locale locale2 = Locale.getDefault();
                            C19981l.m26524f(locale2, "getDefault(...)");
                            String lowerCase2 = first2.toLowerCase(locale2);
                            C19981l.m26524f(lowerCase2, "toLowerCase(...)");
                            if (C1732w.m2973E(lowerCase2, "expires", false)) {
                            }
                        }
                        String first3 = pair.getFirst();
                        int length = first3.length() - 1;
                        int i10 = 0;
                        boolean z10 = false;
                        while (i10 <= length) {
                            boolean z11 = C19981l.m26526h(first3.charAt(!z10 ? i10 : length), 32) <= 0;
                            if (z10) {
                                if (!z11) {
                                    break;
                                } else {
                                    length--;
                                }
                            } else if (z11) {
                                i10++;
                            } else {
                                z10 = true;
                            }
                        }
                        String string = first3.subSequence(i10, length + 1).toString();
                        int length2 = str.length() - 1;
                        int i11 = 0;
                        boolean z12 = false;
                        while (i11 <= length2) {
                            boolean z13 = C19981l.m26526h(str.charAt(!z12 ? i11 : length2), 32) <= 0;
                            if (z12) {
                                if (!z13) {
                                    break;
                                } else {
                                    length2--;
                                }
                            } else if (z13) {
                                i11++;
                            } else {
                                z12 = true;
                            }
                        }
                        String str2 = string + "=" + str.subSequence(i11, length2 + 1).toString();
                        cookieManager.setCookie(url, str2);
                        map.put(AppleHeaderName.Cookie, str2);
                    } else if (!C1708A.m2849F(str, "wosid-lite=;", false)) {
                        cookieManager.setCookie(url, str);
                    }
                }
            }
            mo15664A1().setCookies(map);
            String strM2970B = C1732w.m2970B(url, url, "");
            C1577e c1577e2 = this.f41318c;
            if (c1577e2 != null) {
                c1577e2.loadDataWithBaseURL(url.concat(strM2970B), response.bodyAsString(), "text/html", C16311C.UTF8_NAME, "about:blank");
            }
            cookieManager.flush();
        }
    }

    /* JADX INFO: renamed from: I1 */
    public final void m15703I1(String url, Map map, HashMap map2) {
        C19981l.m26525g(url, "url");
        Objects.toString(map2);
        Objects.toString(map);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                int length = str.length() - 1;
                int i10 = 0;
                boolean z10 = false;
                while (i10 <= length) {
                    boolean z11 = C19981l.m26526h(str.charAt(!z10 ? i10 : length), 32) <= 0;
                    if (z10) {
                        if (!z11) {
                            break;
                        } else {
                            length--;
                        }
                    } else if (z11) {
                        i10++;
                    } else {
                        z10 = true;
                    }
                }
                String string = str.subSequence(i10, length + 1).toString();
                int length2 = str2.length() - 1;
                int i11 = 0;
                boolean z12 = false;
                while (i11 <= length2) {
                    boolean z13 = C19981l.m26526h(str2.charAt(!z12 ? i11 : length2), 32) <= 0;
                    if (z12) {
                        if (!z13) {
                            break;
                        } else {
                            length2--;
                        }
                    } else if (z13) {
                        i11++;
                    } else {
                        z12 = true;
                    }
                }
                CookieManager.getInstance().setCookie(url, C2495e.m3980a(string, "=", str2.subSequence(i11, length2 + 1).toString()));
            }
        } else if (map2 != null && map2.containsKey(AppleHeaderName.Cookie)) {
            Objects.toString(map2.get(AppleHeaderName.Cookie));
            String str3 = (String) map2.get(AppleHeaderName.Cookie);
            if (str3 != null) {
                Iterator it = C1708A.m2870a0(str3, new String[]{";"}, 6).iterator();
                while (it.hasNext()) {
                    CookieManager.getInstance().setCookie(url, (String) it.next());
                }
            }
        }
        C1577e c1577e = this.f41318c;
        if (c1577e != null) {
            if (map2 == null) {
                c1577e.loadUrl(url);
            } else {
                c1577e.loadUrl(url, map2);
            }
        }
    }

    /* JADX INFO: renamed from: J1 */
    public final void m15704J1(ITunes.JSButtons jSButtons) {
        String protocolString;
        String url = C1364j.m2297c("javascript:iTunes.clickFunction('", jSButtons.getActionOnClick(), "');");
        ITunes iTunes = mo15664A1().getITunes();
        if (iTunes == null || (protocolString = iTunes.getProtocolString()) == null) {
            protocolString = "";
        }
        Map<String, String> cookies = mo15664A1().getCookies(true, protocolString);
        C19981l.m26525g(url, "url");
        m15703I1(url, cookies, null);
    }

    /* JADX INFO: renamed from: K1 */
    public final void m15705K1() {
        showLoader(false);
        String buyCallback = mo15664A1().getBuyCallback();
        if (buyCallback != null) {
            m15707M1(C2505j.m3999e("javascript:", buyCallback, "('canceled', '", mo15664A1().getBuyParams(), "');"));
        }
        mo15664A1().setPurchaseWasInProcess(false);
    }

    /* JADX INFO: renamed from: L1 */
    public final void m15706L1() {
        toString();
        showLoader(false);
        String buyCallback = mo15664A1().getBuyCallback();
        Objects.toString(getActivity());
        if (buyCallback != null) {
            m15707M1(C2505j.m3999e("javascript:", buyCallback, "('reinitiated', '", mo15664A1().getBuyParams(), "');"));
        }
    }

    /* JADX INFO: renamed from: M1 */
    public final void m15707M1(final String js) {
        C19981l.m26525g(js, "js");
        if (C19981l.m26521c(Looper.myLooper(), Looper.getMainLooper())) {
            C1577e c1577e = this.f41318c;
            if (c1577e != null) {
                c1577e.evaluateJavascript(js, null);
                return;
            }
            return;
        }
        getActivity();
        ActivityC9033t activity = getActivity();
        if (activity != null) {
            activity.runOnUiThread(new Runnable() { // from class: com.apple.android.music.commerce.fragments.G
                @Override // java.lang.Runnable
                public final void run() {
                    C1577e c1577e2 = this.f41318c;
                    if (c1577e2 != null) {
                        c1577e2.evaluateJavascript(js, null);
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: N1 */
    public final void m15708N1(String str, boolean z10, boolean z11, String str2, String str3) {
        Bundle extras;
        Bundle extras2;
        Intent intentM15718z1 = m15718z1(str, z10, false, str2, str3);
        if (intentM15718z1 != null && (extras2 = intentM15718z1.getExtras()) != null) {
            extras2.size();
        }
        Intent intentM15718z2 = m15718z1(str, z10, z11, str2, str3);
        Objects.toString(intentM15718z2);
        if (intentM15718z2 == null || (extras = intentM15718z2.getExtras()) == null || extras.size() <= 0) {
            m15709O1(0, null);
        } else {
            intentM15718z2.putExtra("page_context", str);
            m15709O1(-1, intentM15718z2);
        }
        mo15664A1().onPageClosed();
        dismissAllowingStateLoss();
    }

    /* JADX INFO: renamed from: O1 */
    public final void m15709O1(final int i10, final Intent intent) {
        ComponentCallbacksC9028o targetFragment = mo15664A1().getTargetFragment();
        ActivityC9033t activity = getActivity();
        mo15664A1().getRequestCode();
        Objects.toString(targetFragment);
        Objects.toString(activity);
        toString();
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.apple.android.music.commerce.fragments.K
            @Override // java.lang.Runnable
            public final void run() {
                StorePageFragment storePageFragment = this.f41264a;
                ComponentCallbacksC9028o targetFragment2 = storePageFragment.mo15664A1().getTargetFragment();
                int requestCode = storePageFragment.mo15664A1().getRequestCode();
                int i11 = i10;
                Intent intent2 = intent;
                if (targetFragment2 != null) {
                    targetFragment2.onActivityResult(storePageFragment.getTargetRequestCode(), i11, intent2);
                    return;
                }
                if (storePageFragment.getActivity() == null || requestCode < 0) {
                    return;
                }
                storePageFragment.mo15664A1().getCipAccountType();
                Objects.toString(intent2);
                InterfaceC24886h activity2 = storePageFragment.getActivity();
                InterfaceC11380c interfaceC11380c = activity2 instanceof InterfaceC11380c ? (InterfaceC11380c) activity2 : null;
                if (interfaceC11380c != null) {
                    interfaceC11380c.m15726f(requestCode, i11, intent2);
                }
            }
        });
    }

    /* JADX INFO: renamed from: P1 */
    public final void m15710P1(SubscriptionStatus subscriptionStatus) {
        m15707M1("javascript:Android.subscriptionStatusChange( '" + ITunes.getSubscriptionResponseWrapped(subscriptionStatus) + "');");
    }

    @Override // com.apple.android.music.commerce.fragments.C11320F
    /* JADX INFO: renamed from: f1 */
    public void mo15669f1() {
        if (this.f41322g) {
            super.mo15669f1();
        }
    }

    @Override // com.apple.android.music.commerce.fragments.C11320F
    /* JADX INFO: renamed from: g1 */
    public void mo15670g1(Error error) {
        Bundle httpRequestResumeBundle = mo15664A1().getHttpRequestResumeBundle();
        mo15664A1().getPageType();
        Objects.toString(httpRequestResumeBundle);
        if (httpRequestResumeBundle != null) {
            SingleLiveEventObservable<C1573a> singleLiveEventObservable = StoreListener.f52551a;
            StoreListener.EnumC15521a value = StoreListener.EnumC15521a.DISMISS_SIGNIN_DIALOG;
            C19981l.m26525g(value, "value");
            value.toString();
            SingleLiveEventObservable<StoreListener.EnumC15521a> singleLiveEventObservable2 = StoreListener.f52556f;
            if (singleLiveEventObservable2 != null) {
                singleLiveEventObservable2.postEvent(value);
            }
            WebViewModel webViewModelMo15664A1 = mo15664A1();
            Bundle httpRequestResumeBundle2 = mo15664A1().getHttpRequestResumeBundle();
            if (httpRequestResumeBundle2 == null) {
                httpRequestResumeBundle2 = new Bundle();
            }
            webViewModelMo15664A1.makeHttpRequest(httpRequestResumeBundle2);
            mo15664A1().setHttpRequestResumeBundle(null);
        } else {
            mo15664A1().getPageType();
            Objects.toString(C19418a1.m25768i());
            Objects.toString(error);
            String authenticationCallback = mo15664A1().getAuthenticationCallback();
            if (authenticationCallback != null) {
                showLoader(false);
                m15707M1("javascript:" + authenticationCallback + "('success');");
            } else {
                C4101g.m6221c(C0911a.m1575g(this), null, null, new C11365V(2, null), 3);
                m15707M1("javascript:Android.accountChanged()");
            }
            C0767v.m1394e().m26799k();
            mo15664A1().getIsPurchaseWasInProcess();
            mo15664A1().getIsPurchaseWasInProcess();
            if (mo15664A1().getIsPurchaseWasInProcess()) {
                m15706L1();
                showLoader(false);
                C4101g.m6221c(C0911a.m1575g(this), null, null, new C11332O(this, null), 3);
            }
        }
        super.mo15670g1(error);
    }

    @Override // com.apple.android.music.commerce.jsinterface.listener.StoreEventsListener
    public final Context getAppContext() {
        ActivityC9033t activityC9033tRequireActivity = requireActivity();
        C19981l.m26524f(activityC9033tRequireActivity, "requireActivity(...)");
        return activityC9033tRequireActivity;
    }

    @Override // com.apple.android.music.commerce.fragments.C11320F
    public final Loader getLoader() {
        return m15717y1(null);
    }

    public void handleMessage(int i10, Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (isAdded()) {
            mo15664A1().getCurrentlyLoadedUrl();
            isAdded();
            toString();
            Bundle bundle2 = null;
            switch (i10) {
                case 0:
                    if (mo15664A1().getCipAccountType() == null) {
                        m15714r1(bundle);
                    } else {
                        mo15664A1().getCipAccountType();
                        mo15664A1().setWaitForLatestSubStatusToCloseBundle(bundle);
                        mo15664A1().checkSubscriptionStatus(true, null);
                    }
                    break;
                case 1:
                    String string = bundle.getString("key_button_label");
                    String string2 = bundle.getString("key_button_actiononclick");
                    bundle.getString("key_button_position");
                    mo15664A1().mapOriginalUrlToCreateBtn(mo15664A1().getCurrentlyLoadedUrl(), bundle);
                    mo15673v1(ITunes.JSButtonsAction.CREATE, string, string2);
                    break;
                case 2:
                    mo15664A1().mapOriginalUrlToRemoveBtn(mo15664A1().getCurrentlyLoadedUrl(), bundle);
                    ITunes.JSButtonsAction jSButtonsAction = ITunes.JSButtonsAction.REMOVE;
                    bundle.getString("key_button_position");
                    mo15673v1(jSButtonsAction, "back", "");
                    break;
                case 3:
                    m15701F1(bundle.getString("key_buy_params"), bundle.getString("key_string_callback"));
                    break;
                case 4:
                    String string3 = bundle.getString("key_message");
                    String string4 = bundle.getString("key_title");
                    ArrayList<C11378b.d> arrayList = new ArrayList<>(3);
                    m15711m1(arrayList, bundle, "key_negativebuttontitle", "key_negativebuttoncallback");
                    m15711m1(arrayList, bundle, "key_neutralbuttontitle", "key_neutralbuttoncallback");
                    m15711m1(arrayList, bundle, "key_positivebuttontitle", "key_positivebuttoncallback");
                    if (getActivity() != null) {
                        if (arrayList.isEmpty()) {
                            C11378b.d dVar = new C11378b.d(getString(R.string.ok), null);
                            dVar.f41415d = false;
                            arrayList = C10076o.m14386p(dVar);
                        }
                        m15682k1(string4, string3, arrayList, false);
                        break;
                    }
                    break;
                case 5:
                    m15699B1(bundle.getString("key_protocolstring"));
                    break;
                case 6:
                    C11318D c11318d = (C11318D) requireActivity().m12337M().m12158E(C11318D.class.getSimpleName());
                    this.f41321f = c11318d;
                    if (c11318d == null) {
                        Bundle bundle3 = new Bundle();
                        C11318D c11318d2 = new C11318D();
                        c11318d2.setArguments(bundle3);
                        this.f41321f = c11318d2;
                    }
                    C11318D c11318d3 = this.f41321f;
                    if (c11318d3 != null) {
                        c11318d3.f41241a = new C0896s(this, 4);
                    }
                    if (c11318d3 != null) {
                        c11318d3.show(requireActivity().m12337M(), C11318D.class.getSimpleName());
                    }
                    break;
                case 7:
                    String string5 = bundle.getString("key_externalurl");
                    if (string5 != null) {
                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(string5));
                        if (intent.resolveActivity(requireActivity().getPackageManager()) != null) {
                            startActivity(intent);
                        }
                    }
                    break;
                case 8:
                    bundle.getString("key_string_callback");
                    C4101g.m6221c(C0911a.m1575g(this), null, null, new C11331N(bundle.getBoolean("key_forcecheck_subscriptionstatus"), bundle.getString("key_string_callback"), this, null), 3);
                    break;
                case 9:
                    mo15664A1().checkCarrierStatus(this, bundle.getString("key_string_callback"), bundle.getBoolean("key_isdeeplink"), bundle.getBoolean("key_isinternallink"));
                    break;
                case 10:
                    mo15664A1().setAuthenticationCallback(bundle.getString("key_string_callback"));
                    if (mo15664A1().getCipAccountType() != null) {
                        bundle2 = new Bundle();
                        mo15664A1().getCipAccountType();
                        bundle2.putString("intent_key_auth_context", mo15664A1().getCipAccountType());
                        bundle2.putString("url", mo15664A1().getUrl());
                    }
                    StoreListener.m19379c(new StoreListener.C15523c(bundle2));
                    break;
                case 12:
                    String string6 = bundle.getString("key_carrierbundlestatus");
                    if (string6 != null) {
                        C15597y.c cVarValueOf = C15597y.c.valueOf(string6);
                        if ((mo15664A1().getCarrierStatus() == C15597y.c.STATUS_UNLINKED || mo15664A1().getCarrierStatus() == null) && cVarValueOf == C15597y.c.STATUS_ELIGIBLE) {
                            mo15664A1().setCarrierLinked(true);
                            C19418a1.f62237a.getClass();
                            C19418a1.m25769j().m25683h(C19418a1.f62243g, null);
                            EnumC13331b.m16920s(new BuyConfirmedEvent(BuyConfirmedEvent.Type.CARRIER_LINK, (Map<String, Object>) null));
                        }
                        C15597y.c carrierStatus = mo15664A1().getCarrierStatus();
                        mo15664A1().getIsCarrierLinked();
                        Objects.toString(carrierStatus);
                        Objects.toString(cVarValueOf);
                        mo15664A1().setCarrierStatus(cVarValueOf);
                        C4101g.m6221c(C0911a.m1575g(this), null, null, new C11331N(true, null, this, null), 3);
                    }
                    break;
                case 13:
                    m15715t1(bundle);
                    break;
                case 15:
                    mo15664A1().makeHttpRequest(bundle);
                    break;
                case 16:
                    String string7 = bundle.getString("key_stringJs");
                    if (string7 != null) {
                        m15707M1(string7);
                    }
                    break;
                case 17:
                    WebViewModel webViewModelMo15664A1 = mo15664A1();
                    String string8 = bundle.getString("key_id");
                    if (string8 == null) {
                        string8 = "";
                    }
                    String string9 = bundle.getString("key_string_callback");
                    webViewModelMo15664A1.getStorePlatformData(string8, string9 != null ? string9 : "");
                    break;
                case 18:
                    mo15664A1().signOut(new C5063i(5));
                    break;
                case 19:
                    bundle.toString();
                    bundle.putInt("key_page_icon", 0);
                    bundle.putInt("content_description", R.string.ax_close_button);
                    bundle.putBoolean("toolbar_visible", true);
                    mo15664A1().setToolbarBundle(bundle);
                    m15713q1(bundle);
                    break;
                case 20:
                    mo15664A1().startListeningForSMS();
                    break;
                case 21:
                    Event event = new Event(bundle.getString("key_json_string_metric_event"));
                    HashMap<String, Object> eventData = event.getEventData();
                    if (eventData != null && !eventData.isEmpty()) {
                        EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
                        C3938j.m6044c().m6046d(event);
                        break;
                    }
                    break;
                case 22:
                    mo15664A1().setIsNativeBuyFlow(true);
                    try {
                        C3671p.m5699p(C0953M.m1666g(this), R.id.offers_dialog_fragment, null, null, null, 14);
                        break;
                    } catch (IllegalArgumentException | IllegalStateException unused) {
                    }
                    mo15664A1().onPageClosed();
                    dismissAllowingStateLoss();
                    break;
            }
        }
    }

    @Override // com.apple.android.music.commerce.jsinterface.listener.StoreEventsListener
    public final void handleMessageInMainThread(final int i10, final Bundle bundle) {
        mo15664A1().getCurrentlyLoadedUrl();
        requireActivity().runOnUiThread(new Runnable() { // from class: com.apple.android.music.commerce.fragments.M
            @Override // java.lang.Runnable
            public final void run() {
                this.f41269a.handleMessage(i10, bundle);
            }
        });
    }

    /* JADX INFO: renamed from: m1 */
    public final void m15711m1(ArrayList<C11378b.d> arrayList, Bundle bundle, String str, String str2) {
        String string = bundle.getString(str);
        if (string == null) {
            return;
        }
        final String string2 = bundle.getString(str2);
        C11378b.d dVar = new C11378b.d(string, new View.OnClickListener() { // from class: com.apple.android.music.commerce.fragments.I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str3 = string2;
                if (str3 != null) {
                    this.m15707M1("javascript:" + str3 + "()");
                }
            }
        });
        dVar.f41415d = false;
        arrayList.add(dVar);
    }

    /* JADX INFO: renamed from: n1 */
    public void mo15671n1(String str, String str2, boolean z10) {
        m15712o1(str, true, z10, str2, null);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x005c  */
    /* JADX INFO: renamed from: o1 */
    public final void m15712o1(String str, boolean z10, boolean z11, String str2, String str3) {
        boolean z12;
        this.f41326l = str2;
        mo15664A1().getPageType();
        mo15664A1().getUrl();
        toString();
        toString();
        C1577e c1577e = this.f41318c;
        if (c1577e != null) {
            Objects.toString(c1577e.f5120d);
            Stack<android.util.Pair<String, Integer>> stack = c1577e.f5120d;
            if (stack == null || stack.isEmpty()) {
                z12 = false;
            } else {
                c1577e.f5120d.size();
                Stack<android.util.Pair<String, Integer>> stack2 = c1577e.f5120d;
                Stack<android.util.Pair<String, Integer>> stack3 = c1577e.f5120d;
                if (((String) stack3.get(stack3.size() - 1).first).startsWith("http")) {
                    z12 = true;
                } else {
                    z12 = false;
                }
            }
        } else {
            z12 = false;
        }
        mo15664A1().getIsSubscriptionWasSuccess();
        if (!z12 || mo15664A1().getIsSubscriptionWasSuccess()) {
            m15708N1(str, z10, z11, str2, str3);
            return;
        }
        C1577e c1577e2 = this.f41318c;
        if (c1577e2 != null) {
            synchronized (c1577e2) {
                try {
                    WebBackForwardList webBackForwardListCopyBackForwardList = c1577e2.copyBackForwardList();
                    WebHistoryItem currentItem = webBackForwardListCopyBackForwardList.getCurrentItem();
                    Stack<android.util.Pair<String, Integer>> stack4 = c1577e2.f5120d;
                    android.util.Pair<String, Integer> pair = stack4.get(stack4.size() - 1);
                    String str4 = (String) pair.first;
                    int iIntValue = ((Integer) pair.second).intValue();
                    if (currentItem == null) {
                        c1577e2.goBack();
                    } else {
                        int i10 = 1;
                        for (int currentIndex = webBackForwardListCopyBackForwardList.getCurrentIndex(); currentIndex >= 0; currentIndex--) {
                            android.util.Pair<String, Integer> pairPop = !c1577e2.f5120d.isEmpty() ? c1577e2.f5120d.pop() : null;
                            c1577e2.f5120d.size();
                            WebHistoryItem itemAtIndex = webBackForwardListCopyBackForwardList.getItemAtIndex(currentIndex);
                            itemAtIndex.getOriginalUrl();
                            itemAtIndex.getUrl();
                            if (itemAtIndex.getOriginalUrl().equals(str4)) {
                                if (!itemAtIndex.getOriginalUrl().equals(itemAtIndex.getUrl())) {
                                    i10 += iIntValue;
                                    if (pairPop == null) {
                                        break;
                                    }
                                    break;
                                }
                            } else {
                                i10++;
                                if (pairPop != null) {
                                    c1577e2.f5120d.add(pairPop);
                                }
                            }
                        }
                        for (int i11 = 0; i11 < i10; i11++) {
                            c1577e2.goBack();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        mo15664A1().updateButtonsOnPageFinished(true);
        m15707M1("javascript:Android.didDisappear()");
        m15707M1("javascript:Android.didDisappear()");
        mo15664A1().getIsAccountCreated();
        mo15664A1().getIsPurchaseWasInProcess();
        toString();
        if (!mo15664A1().getIsAccountCreated() || mo15664A1().getIsPurchaseWasInProcess()) {
            return;
        }
        m15708N1(str, z10, false, str2, str3);
    }

    @Override // com.apple.android.music.commerce.fragments.C11320F, androidx.fragment.app.ComponentCallbacksC9028o
    public void onActivityResult(int i10, int i11, Intent intent) {
        Objects.toString(getActivity());
        toString();
        if (i10 != 1003) {
            if (i10 != 1007) {
                super.onActivityResult(i10, i11, intent);
                return;
            }
            C4777a.f15977a.getClass();
            if (C4777a.m7054h()) {
                mo15664A1().onPageClosed();
                dismissAllowingStateLoss();
                return;
            }
            return;
        }
        if (i11 != -1) {
            m15705K1();
            return;
        }
        Objects.toString(intent);
        if (intent != null) {
            showLoader(true);
            this.f41319d = new Intent(intent);
            mo15664A1().getUrl();
            Intent intent2 = this.f41319d;
            toString();
            Objects.toString(intent2);
            Intent intent3 = this.f41319d;
            if (intent3 != null) {
                String stringExtra = intent3.getStringExtra("key_protocol_string");
                if (stringExtra != null && stringExtra.length() != 0) {
                    m15699B1(stringExtra);
                    return;
                }
                Objects.toString(getActivity());
                Intent intent4 = this.f41319d;
                if (intent4 == null || !intent4.hasExtra("key_carrier_linked")) {
                    showLoader(false);
                    return;
                }
                WebViewModel webViewModelMo15664A1 = mo15664A1();
                Intent intent5 = this.f41319d;
                webViewModelMo15664A1.setCarrierLinked(intent5 != null ? intent5.getBooleanExtra("key_carrier_linked", false) : false);
                Intent intent6 = this.f41319d;
                if (intent6 == null || !intent6.hasExtra("key_carrier_status")) {
                    showLoader(false);
                    return;
                }
                Loader loader = this.f41320e;
                if (loader != null) {
                    loader.setBackgroundColor(-1);
                }
                showLoader(true);
                Intent intent7 = this.f41319d;
                if (intent7 != null) {
                    intent7.getStringExtra("key_carrier_status");
                }
                Intent intent8 = this.f41319d;
                m15707M1("javascript:Android.carrierStatusChange( '" + (intent8 != null ? intent8.getStringExtra("key_carrier_status") : null) + "');");
            }
        }
    }

    @Override // com.apple.android.music.commerce.fragments.C11320F, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setHasOptionsMenu(false);
        getLifecycle().mo12769a(new C11350c());
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        DialogC18202m dialogC18202m;
        int iMo15674w1;
        Window window;
        mo15672p1();
        boolean z10 = (getArguments() == null || !requireArguments().containsKey("display_as_sheet")) ? getResources().getBoolean(R.bool.is_tablet) : requireArguments().getBoolean("display_as_sheet");
        this.f41322g = z10;
        if (z10) {
            Context contextRequireContext = requireContext();
            C19981l.m26524f(contextRequireContext, "requireContext(...)");
            dialogC18202m = new DialogC18202m(contextRequireContext, R.style.StorePageSheet);
            Context context = getContext();
            int i10 = C15557f1.f52645a;
            if (!(context == null ? false : context.getPackageManager().hasSystemFeature("org.chromium.arc.device_management")) && (iMo15674w1 = mo15674w1()) > 0 && (window = dialogC18202m.getWindow()) != null) {
                window.setWindowAnimations(iMo15674w1);
            }
            Window window2 = dialogC18202m.getWindow();
            if (window2 != null) {
                window2.setBackgroundDrawableResource(android.R.drawable.dialog_holo_light_frame);
            }
        } else {
            ActivityC9033t activityC9033tRequireActivity = requireActivity();
            C19981l.m26524f(activityC9033tRequireActivity, "requireActivity(...)");
            dialogC18202m = new DialogC18202m(activityC9033tRequireActivity, R.style.StorePageFullSheet);
        }
        Window window3 = dialogC18202m.getWindow();
        if (window3 != null) {
            window3.setSoftInputMode(16);
        }
        Bundle arguments = getArguments();
        if (arguments != null && arguments.containsKey("fragment_cancelable")) {
            setCancelable(arguments.getBoolean("fragment_cancelable"));
        }
        dialogC18202m.setCancelable(isCancelable());
        dialogC18202m.f58548c.m24231a(this, new C11351d());
        m15700E1(dialogC18202m);
        if (window3 != null) {
            window3.setNavigationBarColor(getResources().getColor(R.color.background_color_layer1));
        }
        this.f41316H = registerForActivityResult(new C19027g(), new C1584e(this, 1));
        return dialogC18202m;
    }

    @Override // com.apple.android.music.commerce.fragments.C11320F, androidx.fragment.app.ComponentCallbacksC9028o
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C19981l.m26525g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        View viewInflate = inflater.inflate(mo15675x1(), viewGroup, false);
        Toolbar toolbar = (Toolbar) viewInflate.findViewById(R.id.toolbar_actionbar);
        this.f41323h = toolbar;
        if (toolbar != null) {
            toolbar.getVisibility();
        }
        toString();
        Toolbar toolbar2 = this.f41323h;
        this.f41324j = toolbar2 != null ? (CustomTextView) toolbar2.findViewById(R.id.title) : null;
        SingleLiveEventObservable<StoreListener.C15522b> singleLiveEventObservable = StoreListener.f52552b;
        if (singleLiveEventObservable != null) {
            singleLiveEventObservable.observe(getViewLifecycleOwner(), new StorePageFragment$sam$androidx_lifecycle_Observer$0(new C0701l0(this, 4)));
        }
        SingleLiveEventObservable<StoreListener.EnumC15521a> singleLiveEventObservable2 = StoreListener.f52556f;
        if (singleLiveEventObservable2 != null) {
            singleLiveEventObservable2.observe(getViewLifecycleOwner(), new StorePageFragment$sam$androidx_lifecycle_Observer$0(new C2971P(this, 6)));
        }
        SingleLiveEventObservable<C1573a.b> singleLiveEventObservable3 = StoreListener.f52554d;
        if (singleLiveEventObservable3 != null) {
            singleLiveEventObservable3.observe(getViewLifecycleOwner(), new StorePageFragment$sam$androidx_lifecycle_Observer$0(new C9874a(this, 3)));
        }
        WebViewModel webViewModelMo15664A1 = mo15664A1();
        Context contextRequireContext = requireContext();
        C19981l.m26524f(contextRequireContext, "requireContext(...)");
        webViewModelMo15664A1.createWebView(contextRequireContext);
        mo15634s1(viewInflate);
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner), null, null, new C11363T(this, null), 3);
        mo15664A1().getPostJsLiveData().observe(getViewLifecycleOwner(), new StorePageFragment$sam$androidx_lifecycle_Observer$0(new C6644e(this, 4)));
        mo15664A1().getUrlRequestLiveData().observe(getViewLifecycleOwner(), new StorePageFragment$sam$androidx_lifecycle_Observer$0(new C7087B(this, 5)));
        mo15664A1().getLoaderLiveData().observe(getViewLifecycleOwner(), new StorePageFragment$sam$androidx_lifecycle_Observer$0(new C1465n(this, 4)));
        mo15664A1().getCipEligibleLiveResult().observe(getViewLifecycleOwner(), new StorePageFragment$sam$androidx_lifecycle_Observer$0(new C0732b(this, 4)));
        return viewInflate;
    }

    @Override // com.apple.android.music.commerce.fragments.C11320F, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroyView() {
        super.onDestroyView();
        C1577e c1577e = this.f41318c;
        if (c1577e != null) {
            c1577e.setCustomWebChromeClient(null);
        }
        C1577e c1577e2 = this.f41318c;
        if (c1577e2 != null) {
            c1577e2.setCustomWebViewClient(null);
        }
        C1577e c1577e3 = this.f41318c;
        if (c1577e3 != null) {
            c1577e3.removeJavascriptInterface("iTunes");
        }
        FrameLayout frameLayout = this.f41317b;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        mo15664A1().updateITunesListener(null);
        mo15664A1().clear();
        this.f41320e = null;
        this.f41323h = null;
        this.f41324j = null;
        this.f41317b = null;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialog) {
        C19981l.m26525g(dialog, "dialog");
        toString();
        C4677c c4677c = C15532W.f52575a;
        C15532W.m19381a(C15516Q.f52544a);
        m15707M1("javascript:Android.didDisappear()");
        if (getParentFragmentManager().m12166Q()) {
            return;
        }
        super.onDismiss(dialog);
    }

    public final void onEvent(InitiateSubscriptionPurchaseEvent event) {
        C19981l.m26525g(event, "event");
        isVisible();
        isVisible();
        m15701F1(null, null);
    }

    public final void onEventMainThread(CreateAccountEvent event) {
        isVisible();
        m15715t1(null);
    }

    @Override // com.apple.android.music.commerce.fragments.C11320F, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onPause() {
        super.onPause();
        m15707M1("javascript:Android.didDisappear()");
    }

    @Override // com.apple.android.music.commerce.fragments.C11320F
    public void onSignInCancelled() {
        String authenticationCallback = mo15664A1().getAuthenticationCallback();
        if (authenticationCallback != null) {
            m15707M1("javascript:" + authenticationCallback + "('cancel');");
        }
    }

    @Override // com.apple.android.music.commerce.fragments.C11320F, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStop() {
        super.onStop();
        m15700E1(getDialog());
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.getBoolean("dismiss_fragment_onstop", false)) {
            return;
        }
        dismissAllowingStateLoss();
    }

    /* JADX INFO: renamed from: p1 */
    public void mo15672p1() {
        toString();
        if ("korAgeVerificationUrl".equals(null)) {
            Bundle bundle = new Bundle();
            bundle.putString("key_page_title", null);
            bundle.putInt("key_page_icon", R.drawable.ic_close);
            bundle.putInt("content_description", R.string.ax_close_button);
            m15713q1(bundle);
        }
    }

    /* JADX INFO: renamed from: q1 */
    public final void m15713q1(Bundle bundle) {
        String string;
        int i10;
        int i11;
        boolean z10;
        Toolbar toolbar;
        CustomTextView customTextView;
        Toolbar toolbar2;
        if (bundle != null) {
            string = bundle.getString("key_page_title");
            i10 = bundle.getInt("key_page_icon");
            i11 = bundle.getInt("content_description");
            z10 = bundle.getBoolean("toolbar_visible", true);
        } else {
            string = null;
            i10 = 0;
            i11 = 0;
            z10 = false;
        }
        if (z10 && (toolbar = this.f41323h) != null) {
            if (toolbar != null && toolbar.getVisibility() == 8 && (toolbar2 = this.f41323h) != null) {
                toolbar2.setVisibility(0);
            }
            if (i10 > 0) {
                Toolbar toolbar3 = this.f41323h;
                if (toolbar3 != null) {
                    toolbar3.setNavigationIcon(i10);
                }
                Toolbar toolbar4 = this.f41323h;
                if (toolbar4 != null) {
                    toolbar4.setNavigationContentDescription(i11);
                }
            }
            if (string != null && (customTextView = this.f41324j) != null) {
                customTextView.setText(string);
            }
        }
        mo15664A1().setToolbarBundle(bundle);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x009a  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00aa  */
    /* JADX INFO: renamed from: r1 */
    public final void m15714r1(Bundle bundle) {
        StorePageFragment storePageFragment;
        String string;
        if (bundle != null) {
            if (bundle.containsKey("key_close_action_type")) {
                try {
                    String string2 = bundle.getString("key_close_action_type");
                    String string3 = bundle.getString("key_close_action_details");
                    if (string3 != null) {
                        JSONObject jSONObject = new JSONObject(string3);
                        try {
                            if (string2 != null) {
                                Locale locale = Locale.getDefault();
                                C19981l.m26524f(locale, "getDefault(...)");
                                String lowerCase = string2.toLowerCase(locale);
                                C19981l.m26524f(lowerCase, "toLowerCase(...)");
                                if (lowerCase.equals("openurl")) {
                                    String string4 = jSONObject.getString("url");
                                    boolean z10 = jSONObject.has("isInternal") ? jSONObject.getBoolean("isInternal") : true;
                                    String string5 = bundle.getString("key_contextstring");
                                    C19981l.m26522d(string4);
                                    m15712o1(string5, z10, false, null, string4);
                                    return;
                                }
                            }
                            storePageFragment = this;
                            if (string2 != null && string2.equals("PIPLTerms")) {
                                jSONObject.getString("action");
                                String string6 = bundle.getString("key_close_action_details");
                                try {
                                    try {
                                        Intent intent = new Intent();
                                        intent.putExtra("key_terms_result", string2);
                                        intent.putExtra("key_terms_result_details", string6);
                                        storePageFragment.m15709O1(-1, intent);
                                        storePageFragment.mo15664A1().onPageClosed();
                                        storePageFragment.dismissAllowingStateLoss();
                                        return;
                                    } catch (JSONException e10) {
                                        e = e10;
                                        e.printStackTrace();
                                        if (bundle != null) {
                                            string = bundle.getString("key_contextstring");
                                        } else {
                                            string = null;
                                        }
                                        storePageFragment.mo15671n1(string, bundle != null ? bundle.getString("key_protocolstring") : null, false);
                                    }
                                } catch (JSONException e11) {
                                    e = e11;
                                }
                            }
                        } catch (JSONException e12) {
                            e = e12;
                        }
                    } else {
                        storePageFragment = this;
                    }
                } catch (JSONException e13) {
                    e = e13;
                    storePageFragment = this;
                }
            } else {
                storePageFragment = this;
            }
        } else {
            storePageFragment = this;
        }
        if (bundle != null) {
            string = bundle.getString("key_contextstring");
        } else {
            string = null;
        }
        storePageFragment.mo15671n1(string, bundle != null ? bundle.getString("key_protocolstring") : null, false);
    }

    /* JADX INFO: renamed from: s1 */
    public void mo15634s1(View view) {
        this.f41317b = (FrameLayout) view.findViewById(R.id.account_creation_webview_container);
        this.f41320e = m15717y1(view);
        Bundle arguments = getArguments();
        if (arguments != null) {
            mo15664A1().populateParamsFromBundle(arguments);
        }
        mo15664A1().setTargetFragment(getTargetFragment());
        C1577e webView = mo15664A1().getWebView();
        this.f41318c = webView;
        if (webView != null) {
            webView.setCustomWebViewClient(new C11339P(this));
        }
        FrameLayout frameLayout = this.f41317b;
        if (frameLayout != null) {
            frameLayout.addView(this.f41318c, new FrameLayout.LayoutParams(-1, -1));
        }
        Loader loader = this.f41320e;
        if (loader != null) {
            loader.setBackgroundColor(0);
        }
        C1577e c1577e = this.f41318c;
        if (c1577e != null) {
            c1577e.getUrl();
        }
        C1577e c1577e2 = this.f41318c;
        if ((c1577e2 != null ? c1577e2.getUrl() : null) == null) {
            mo15664A1().doRequestAfterInitData();
            showLoader(true);
        } else {
            m15713q1(mo15664A1().getToolbarBundle());
            new Handler(Looper.getMainLooper()).post(new RunnableC11329L(this, 0));
        }
        mo15664A1().updateITunesListener(this);
    }

    /* JADX INFO: renamed from: t1 */
    public final void m15715t1(Bundle bundle) {
        String pageType = mo15664A1().getPageType();
        AccountCreationFragment accountCreationFragment = new AccountCreationFragment();
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        if (bundle != null) {
            arguments.putString("key_create_account_type", bundle.getString("key_create_account_type"));
        }
        if (pageType != null && (pageType.equals("carrier") || pageType.equals("carrierAccountLinking"))) {
            arguments.putBoolean("intent_key_allow_signup_no_cc", true);
        }
        if (mo15664A1().getCipAccountType() != null) {
            mo15664A1().getCipAccountType();
            arguments.putString("cip_account_type", mo15664A1().getCipAccountType());
        }
        arguments.putInt("fragment_requestcode", 1003);
        accountCreationFragment.setArguments(arguments);
        accountCreationFragment.setTargetFragment(this, 1003);
        C8990H c8990hM12337M = requireActivity().m12337M();
        c8990hM12337M.getClass();
        accountCreationFragment.show(new C9008a(c8990hM12337M), "AccountCreationFragment");
        accountCreationFragment.toString();
        String string = arguments.getString("key_create_account_type");
        if (string == null || !string.equals("carrier")) {
            return;
        }
        Objects.toString(this.f41320e);
        Loader loaderM15717y1 = m15717y1(null);
        if (loaderM15717y1 != null) {
            loaderM15717y1.setBackgroundColor(-1);
        }
        Loader loaderM15717y2 = m15717y1(null);
        if (loaderM15717y2 != null) {
            loaderM15717y2.m16163e(true);
        }
    }

    /* JADX INFO: renamed from: u1 */
    public final void m15716u1(int i10, Bundle bundle) {
        if (i10 != 1) {
            if (i10 != 2) {
                return;
            }
            ITunes.JSButtonsAction jSButtonsAction = ITunes.JSButtonsAction.REMOVE;
            bundle.getString("key_button_position");
            mo15673v1(jSButtonsAction, "back", "");
            return;
        }
        String string = bundle.getString("key_button_label");
        String string2 = bundle.getString("key_button_actiononclick");
        bundle.getString("key_button_position");
        mo15664A1().mapOriginalUrlToCreateBtn(mo15664A1().getCurrentlyLoadedUrl(), bundle);
        mo15673v1(ITunes.JSButtonsAction.CREATE, string, string2);
    }

    /* JADX INFO: renamed from: v1 */
    public void mo15673v1(ITunes.JSButtonsAction action, String str, String str2) {
        C19981l.m26525g(action, "action");
        Toolbar toolbar = this.f41323h;
        action.toString();
        Objects.toString(toolbar);
        if (this.f41323h != null) {
            final ITunes.JSButtons byLabel = ITunes.JSButtons.getByLabel(str);
            byLabel.setActionOnClick(str2);
            if (action == ITunes.JSButtonsAction.REMOVE) {
                mo15664A1().setCurrentUpButton(null);
                Toolbar toolbar2 = this.f41323h;
                if (toolbar2 != null) {
                    toolbar2.setVisibility(8);
                    return;
                }
                return;
            }
            Toolbar toolbar3 = this.f41323h;
            if (toolbar3 != null) {
                toolbar3.setVisibility(0);
            }
            mo15664A1().setCurrentUpButton(byLabel);
            if (byLabel == ITunes.JSButtons.SYSTEM_BUTTON_CANCEL) {
                Toolbar toolbar4 = this.f41323h;
                if (toolbar4 != null) {
                    toolbar4.setNavigationIcon(R.drawable.ic_close);
                }
                Toolbar toolbar5 = this.f41323h;
                if (toolbar5 != null) {
                    toolbar5.setNavigationOnClickListener(new ViewOnClickListenerC10937U(this, 1));
                }
                Toolbar toolbar6 = this.f41323h;
                if (toolbar6 != null) {
                    toolbar6.setNavigationContentDescription(getResources().getString(R.string.cancel));
                    return;
                }
                return;
            }
            if (byLabel == ITunes.JSButtons.SYSTEM_BUTTON_UP) {
                Toolbar toolbar7 = this.f41323h;
                if (toolbar7 != null) {
                    toolbar7.setNavigationIcon(requireActivity().getDrawable(R.drawable.abc_ic_ab_back_material));
                }
                Toolbar toolbar8 = this.f41323h;
                if (toolbar8 != null) {
                    toolbar8.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.commerce.fragments.H
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ITunes.JSButtons jSButtons = byLabel;
                            C19981l.m26522d(jSButtons);
                            this.f41258a.m15704J1(jSButtons);
                        }
                    });
                }
                Toolbar toolbar9 = this.f41323h;
                if (toolbar9 != null) {
                    toolbar9.setNavigationContentDescription(getResources().getString(R.string.back));
                }
            }
        }
    }

    /* JADX INFO: renamed from: w1 */
    public int mo15674w1() {
        return R.style.UpsellEntryAnimation;
    }

    /* JADX INFO: renamed from: x1 */
    public int mo15675x1() {
        return R.layout.store_page_layout;
    }

    /* JADX INFO: renamed from: y1 */
    public final Loader m15717y1(View view) {
        Loader loader = this.f41320e;
        if (loader != null) {
            return loader;
        }
        if (view == null) {
            view = getView();
        }
        Loader loader2 = view != null ? (Loader) view.findViewById(R.id.store_loader) : null;
        this.f41320e = loader2;
        if (loader2 != null) {
            loader2.setEnableFadeOutAnimation(false);
        }
        return this.f41320e;
    }

    /* JADX INFO: renamed from: z1 */
    public final Intent m15718z1(String str, boolean z10, boolean z11, String str2, String str3) {
        String pageType = mo15664A1().getPageType();
        boolean isSubscriptionWasSuccess = mo15664A1().getIsSubscriptionWasSuccess();
        Intent intent = null;
        intent = null;
        if (pageType != null && (pageType.equals("carrier") || pageType.equals("carrierAccountLinking"))) {
            mo15664A1().setPageType(null);
            str = "carrier";
        }
        if (str != null && !str.equals("welcome")) {
            mo15664A1().getIsCarrierDoubled();
            mo15664A1().getIsCarrierDoubledExternal();
            mo15664A1().getIsCarrierLinked();
            Objects.toString(mo15664A1().getSubscriptionStatus());
            if (isSubscriptionWasSuccess || mo15664A1().getIsCarrierLinked() || mo15664A1().getIsCarrierDoubled() || mo15664A1().getIsCarrierDoubledExternal()) {
                Intent intent2 = new Intent();
                intent2.putExtra("PURCHASE_SUCCESS_SUBSCRIPTION_STATUS", ITunes.getSubscriptionResponseWrapped(mo15664A1().getSubscriptionStatus()));
                Objects.toString(getActivity());
                C4777a.f15977a.getClass();
                if (C19418a1.m25767h() == MusicReason.FAMILY) {
                    intent2.putExtra("key_needs_family_setup", true);
                    mo15664A1().getUserName();
                    mo15664A1().getPassword();
                    Objects.toString(getActivity());
                    intent2.putExtra("username", mo15664A1().getUserName());
                    intent2.putExtra("password", mo15664A1().getPassword());
                }
                if (!mo15664A1().getIsCarrierDoubled() && !mo15664A1().getIsCarrierDoubledExternal()) {
                    mo15664A1().getIsCarrierLinked();
                    Objects.toString(mo15664A1().getCarrierStatus());
                    if (mo15664A1().getIsCarrierLinked()) {
                        toString();
                        intent2.putExtra("key_carrier_linked", true);
                        if (mo15664A1().getCarrierStatus() != null) {
                            C15597y.c carrierStatus = mo15664A1().getCarrierStatus();
                            intent2.putExtra("key_carrier_status", carrierStatus != null ? carrierStatus.name() : null);
                        }
                    }
                } else if (mo15664A1().getIsCarrierDoubled()) {
                    intent2.putExtra("key_needs_subscription_management", true);
                } else if (mo15664A1().getIsCarrierDoubledExternal() && mo15664A1().getExternalUrl() != null) {
                    mo15664A1().getExternalUrl();
                    intent2.putExtra("key_cancel_url", mo15664A1().getExternalUrl());
                }
                intent = intent2;
            } else {
                Objects.toString(mo15664A1().getCarrierStatus());
                Intent intent3 = new Intent();
                if (mo15664A1().getCarrierStatus() != null) {
                    C15597y.c carrierStatus2 = mo15664A1().getCarrierStatus();
                    intent3.putExtra("key_carrier_status", carrierStatus2 != null ? carrierStatus2.name() : null);
                }
                if (str2 != null) {
                    intent3.putExtra("key_protocol_string", str2);
                }
                intent = intent3;
            }
            if (str3 != null) {
                intent.putExtra("key_close_goto_url", str3);
                intent.putExtra("key_close_goto_url_internal", z10);
            }
            intent.toString();
        }
        if (intent != null || !z11) {
            return intent;
        }
        Intent intent4 = new Intent();
        intent4.putExtra("navigate_to_home", z11);
        return intent4;
    }

    public final void onEventMainThread(LogoutEvent event) {
        isVisible();
        handleMessage(18, new Bundle());
    }
}
