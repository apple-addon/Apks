package com.apple.android.music.commerce.fragments;

import Ck.l0;
import J3.C1334e;
import J3.C1344j;
import Nj.C1699g;
import Rb.C1880i;
import U5.C2431e;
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
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.C2853a;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.lifecycle.InterfaceC2910h;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.apple.android.music.R;
import com.apple.android.music.account.DialogConnectorViewModel;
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
import com.apple.android.music.model.subscription.MusicReason;
import com.apple.android.music.storeapi.model.Error;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatus;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.apple.android.music.utils.C4184y;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.utils.StoreListener;
import com.apple.android.music.utils.f1;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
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
import org.json.JSONException;
import org.json.JSONObject;
import p020ai.InterfaceC2824d;
import p033b9.C3087a;
import p202ja.a1;
import p468x2.InterfaceC6764h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC2824d
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\f\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\f\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/apple/android/music/commerce/fragments/StorePageFragment;", "Lcom/apple/android/music/commerce/fragments/F;", "", "Lcom/apple/android/music/commerce/jsinterface/listener/StoreEventsListener;", "<init>", "()V", "Lcom/apple/android/music/commerce/events/InitiateSubscriptionPurchaseEvent;", "event", "", "onEvent", "(Lcom/apple/android/music/commerce/events/InitiateSubscriptionPurchaseEvent;)V", "Lcom/apple/android/music/commerce/events/CreateAccountEvent;", "onEventMainThread", "(Lcom/apple/android/music/commerce/events/CreateAccountEvent;)V", "Lcom/apple/android/music/commerce/events/LogoutEvent;", "(Lcom/apple/android/music/commerce/events/LogoutEvent;)V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class StorePageFragment extends F implements StoreEventsListener {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final /* synthetic */ int f40134L = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public p152h.c<p152h.j> f40135H;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public FrameLayout f40136b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public G7.e f40137c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Intent f40138d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Loader f40139e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public D f40140f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f40141g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Toolbar f40142h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CustomTextView f40143j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final d0 f40144k;
    public String l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final d0 f40145x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final d0 f40146y;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f40147a;

        static {
            int[] iArr = new int[Qb.g.values().length];
            try {
                iArr[Qb.g.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Qb.g.CANCELLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Qb.g.FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f40147a = iArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.fragments.StorePageFragment$initiateSubscriptionPurchase$1$1", f = "StorePageFragment.kt", l = {624}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f40148a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f40149b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ StorePageFragment f40150c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, StorePageFragment storePageFragment, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f40149b = str;
            this.f40150c = storePageFragment;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f40149b, this.f40150c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f40148a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                Qb.a aVar2 = Qb.a.f15781a;
                this.f40148a = 1;
                aVar2.getClass();
                obj = Qb.a.l(this.f40149b, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            StorePageFragment.l1(this.f40150c, (Qb.g) obj);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC2910h {
        public c() {
        }

        @Override // androidx.lifecycle.InterfaceC2910h
        public final void onStart(androidx.lifecycle.C owner) {
            kotlin.jvm.internal.l.g(owner, "owner");
            ((OffersOrStorePageVisibilityViewModel) StorePageFragment.this.f40146y.getValue()).onStorePageStarted();
        }

        @Override // androidx.lifecycle.InterfaceC2910h
        public final void onStop(androidx.lifecycle.C c10) {
            ((OffersOrStorePageVisibilityViewModel) StorePageFragment.this.f40146y.getValue()).onStorePageStopped();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends p089e.t {
        public d() {
            super(true);
        }

        @Override // p089e.t
        public final void b() {
            StorePageFragment storePageFragment = StorePageFragment.this;
            Objects.toString(storePageFragment.A1().getCurrentUpButton());
            ITunes.JSButtons currentUpButton = storePageFragment.A1().getCurrentUpButton();
            if (currentUpButton != null) {
                storePageFragment.J1(currentUpButton);
            } else {
                if (storePageFragment.requireActivity().M().Q()) {
                    return;
                }
                storePageFragment.O1(0, null);
                f(false);
                storePageFragment.dismiss();
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<f0> {
        public e() {
            super(0);
        }

        @Override // p308oi.a
        public final f0 invoke() {
            return StorePageFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public f() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return StorePageFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {
        public g() {
            super(0);
        }

        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory = StorePageFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<f0> {
        public h() {
            super(0);
        }

        @Override // p308oi.a
        public final f0 invoke() {
            return StorePageFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public i() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return StorePageFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {
        public j() {
            super(0);
        }

        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory = StorePageFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public k() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return StorePageFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ k f40160a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(k kVar) {
            super(0);
            this.f40160a = kVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f40160a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f40161a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(p020ai.k kVar) {
            super(0);
            this.f40161a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f40161a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f40162a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(p020ai.k kVar) {
            super(0);
            this.f40162a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f40162a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class o extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f40164b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(p020ai.k kVar) {
            super(0);
            this.f40164b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f40164b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = StorePageFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public StorePageFragment() {
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new l(new k()));
        kotlin.jvm.internal.H h3 = kotlin.jvm.internal.G.f62970a;
        this.f40144k = androidx.fragment.app.a0.a(this, h3.b(WebViewModel.class), new m(kVarA), new n(kVarA), new o(kVarA));
        this.f40145x = androidx.fragment.app.a0.a(this, h3.b(DialogConnectorViewModel.class), new e(), new f(), new g());
        this.f40146y = androidx.fragment.app.a0.a(this, h3.b(OffersOrStorePageVisibilityViewModel.class), new h(), new i(), new j());
    }

    public static final void l1(StorePageFragment storePageFragment, Qb.g gVar) {
        storePageFragment.getClass();
        Qb.a.f15781a.getClass();
        Objects.toString(gVar);
        int i10 = a.f40147a[gVar.ordinal()];
        if (i10 == 1) {
            storePageFragment.A1().setSubscriptionStatus(Qb.a.f15788h);
            String buyCallback = storePageFragment.A1().getBuyCallback();
            storePageFragment.showLoader(false);
            storePageFragment.A1().setSubscriptionWasSuccess(true);
            if (buyCallback != null) {
                storePageFragment.M1(C1344j.e("javascript:", buyCallback, "('success', '", storePageFragment.A1().getBuyParams(), "');"));
            }
            SubscriptionStatus subscriptionStatus = storePageFragment.A1().getSubscriptionStatus();
            if (subscriptionStatus != null) {
                storePageFragment.P1(subscriptionStatus);
                return;
            }
            return;
        }
        if (i10 == 2) {
            storePageFragment.K1();
            return;
        }
        if (i10 != 3) {
            throw new p020ai.n();
        }
        long j10 = Qb.a.f15787g;
        Long lValueOf = Long.valueOf(j10);
        if (j10 == 0) {
            lValueOf = null;
        }
        int iLongValue = lValueOf != null ? (int) lValueOf.longValue() : Qb.a.f15786f;
        storePageFragment.showLoader(false);
        storePageFragment.A1().getBuyCallback();
        StringBuilder sbB = A6.m.b("javascript:", storePageFragment.A1().getBuyCallback(), "('error', '", storePageFragment.A1().getBuyParams(), "','");
        sbB.append(iLongValue);
        sbB.append("');");
        storePageFragment.M1(sbB.toString());
        storePageFragment.A1().setPurchaseWasInProcess(false);
    }

    public WebViewModel A1() {
        return (WebViewModel) this.f40144k.getValue();
    }

    public final void B1(String str) {
        toString();
        if (str == null || str.length() == 0) {
            return;
        }
        p476xb.c.b(D1.v.e(), p042bi.y.f36259a, Gj.w.B(str, "<key>kind</key><string>authorization</string>", "<key>kind</key><string>default</string>"), new J(this, 0));
    }

    public void C1(Throwable th2) {
        if (th2 instanceof NetworkErrorException) {
            showLoader(false);
        }
        Objects.toString(th2);
        O1(0, null);
        ExtensionsKt.w(this);
    }

    public void D1(Response response) {
        if (response == null) {
            O1(0, null);
            return;
        }
        A1().setUrl(response.getRequestUrl());
        H1(response);
    }

    public final void E1(Dialog dialog) {
        if (dialog == null || dialog.getCurrentFocus() == null) {
            return;
        }
        Object systemService = requireActivity().getSystemService("input_method");
        kotlin.jvm.internal.l.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        View currentFocus = dialog.getCurrentFocus();
        inputMethodManager.hideSoftInputFromWindow(currentFocus != null ? currentFocus.getWindowToken() : null, 0);
    }

    public final void F1(String str, String str2) {
        A1().getIsPurchaseWasInProcess();
        toString();
        A1().setBuyParams(str);
        if (str2 != null) {
            A1().setBuyCallback(str2);
        }
        if (A1().getIsPurchaseWasInProcess()) {
            L1();
        } else {
            A1().setPurchaseWasInProcess(true);
            if (str != null) {
                C1699g.c(E.a.g(this), null, null, new b(str, this, null), 3);
            }
        }
        showLoader(true);
    }

    public boolean G1() {
        return A1().getIsPurchaseWasInProcess();
    }

    public final void H1(Response response) {
        G7.e eVar;
        kotlin.jvm.internal.l.g(response, "response");
        String url = A1().getUrl();
        if (url != null) {
            ActivityC2871t activity = getActivity();
            A1().getReason();
            Objects.toString(activity);
            ActivityC2871t activity2 = getActivity();
            if (activity2 == null || activity2.isFinishing() || (eVar = this.f40137c) == null) {
                return;
            }
            eVar.clearCache(false);
            A1().initITunes(url, this);
            List<Pair<String, Object>> entries = response.getHeaders().getEntries();
            CookieManager cookieManager = CookieManager.getInstance();
            HashMap<String, String> map = new HashMap<>();
            for (Pair<String, Object> pair : entries) {
                if (pair.getSecond() instanceof String) {
                    Object second = pair.getSecond();
                    kotlin.jvm.internal.l.e(second, "null cannot be cast to non-null type kotlin.String");
                    String str = (String) second;
                    if (!Gj.w.y(pair.getFirst(), "set-cookie", true)) {
                        String first = pair.getFirst();
                        Locale locale = Locale.getDefault();
                        kotlin.jvm.internal.l.f(locale, "getDefault(...)");
                        String lowerCase = first.toLowerCase(locale);
                        kotlin.jvm.internal.l.f(lowerCase, "toLowerCase(...)");
                        if (!Gj.w.E(lowerCase, "x-apple", false)) {
                            String first2 = pair.getFirst();
                            Locale locale2 = Locale.getDefault();
                            kotlin.jvm.internal.l.f(locale2, "getDefault(...)");
                            String lowerCase2 = first2.toLowerCase(locale2);
                            kotlin.jvm.internal.l.f(lowerCase2, "toLowerCase(...)");
                            if (Gj.w.E(lowerCase2, "expires", false)) {
                            }
                        }
                        String first3 = pair.getFirst();
                        int length = first3.length() - 1;
                        int i10 = 0;
                        boolean z10 = false;
                        while (i10 <= length) {
                            boolean z11 = kotlin.jvm.internal.l.h(first3.charAt(!z10 ? i10 : length), 32) <= 0;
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
                            boolean z13 = kotlin.jvm.internal.l.h(str.charAt(!z12 ? i11 : length2), 32) <= 0;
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
                    } else if (!Gj.A.F(str, "wosid-lite=;", false)) {
                        cookieManager.setCookie(url, str);
                    }
                }
            }
            A1().setCookies(map);
            String strB = Gj.w.B(url, url, "");
            G7.e eVar2 = this.f40137c;
            if (eVar2 != null) {
                eVar2.loadDataWithBaseURL(url.concat(strB), response.bodyAsString(), "text/html", com.google.android.exoplayer2.C.UTF8_NAME, "about:blank");
            }
            cookieManager.flush();
        }
    }

    public final void I1(String url, Map map, HashMap map2) {
        kotlin.jvm.internal.l.g(url, "url");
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
                    boolean z11 = kotlin.jvm.internal.l.h(str.charAt(!z10 ? i10 : length), 32) <= 0;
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
                    boolean z13 = kotlin.jvm.internal.l.h(str2.charAt(!z12 ? i11 : length2), 32) <= 0;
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
                CookieManager.getInstance().setCookie(url, C1334e.a(string, "=", str2.subSequence(i11, length2 + 1).toString()));
            }
        } else if (map2 != null && map2.containsKey(AppleHeaderName.Cookie)) {
            Objects.toString(map2.get(AppleHeaderName.Cookie));
            String str3 = (String) map2.get(AppleHeaderName.Cookie);
            if (str3 != null) {
                Iterator it = Gj.A.a0(str3, new String[]{";"}, 6).iterator();
                while (it.hasNext()) {
                    CookieManager.getInstance().setCookie(url, (String) it.next());
                }
            }
        }
        G7.e eVar = this.f40137c;
        if (eVar != null) {
            if (map2 == null) {
                eVar.loadUrl(url);
            } else {
                eVar.loadUrl(url, map2);
            }
        }
    }

    public final void J1(ITunes.JSButtons jSButtons) {
        String protocolString;
        String url = F9.j.c("javascript:iTunes.clickFunction('", jSButtons.getActionOnClick(), "');");
        ITunes iTunes = A1().getITunes();
        if (iTunes == null || (protocolString = iTunes.getProtocolString()) == null) {
            protocolString = "";
        }
        Map<String, String> cookies = A1().getCookies(true, protocolString);
        kotlin.jvm.internal.l.g(url, "url");
        I1(url, cookies, null);
    }

    public final void K1() {
        showLoader(false);
        String buyCallback = A1().getBuyCallback();
        if (buyCallback != null) {
            M1(C1344j.e("javascript:", buyCallback, "('canceled', '", A1().getBuyParams(), "');"));
        }
        A1().setPurchaseWasInProcess(false);
    }

    public final void L1() {
        toString();
        showLoader(false);
        String buyCallback = A1().getBuyCallback();
        Objects.toString(getActivity());
        if (buyCallback != null) {
            M1(C1344j.e("javascript:", buyCallback, "('reinitiated', '", A1().getBuyParams(), "');"));
        }
    }

    public final void M1(final String js) {
        kotlin.jvm.internal.l.g(js, "js");
        if (kotlin.jvm.internal.l.c(Looper.myLooper(), Looper.getMainLooper())) {
            G7.e eVar = this.f40137c;
            if (eVar != null) {
                eVar.evaluateJavascript(js, null);
                return;
            }
            return;
        }
        getActivity();
        ActivityC2871t activity = getActivity();
        if (activity != null) {
            activity.runOnUiThread(new Runnable() { // from class: com.apple.android.music.commerce.fragments.G
                @Override // java.lang.Runnable
                public final void run() {
                    G7.e eVar2 = this.f40137c;
                    if (eVar2 != null) {
                        eVar2.evaluateJavascript(js, null);
                    }
                }
            });
        }
    }

    public final void N1(String str, boolean z10, boolean z11, String str2, String str3) {
        Bundle extras;
        Bundle extras2;
        Intent intentZ1 = z1(str, z10, false, str2, str3);
        if (intentZ1 != null && (extras2 = intentZ1.getExtras()) != null) {
            extras2.size();
        }
        Intent intentZ2 = z1(str, z10, z11, str2, str3);
        Objects.toString(intentZ2);
        if (intentZ2 == null || (extras = intentZ2.getExtras()) == null || extras.size() <= 0) {
            O1(0, null);
        } else {
            intentZ2.putExtra("page_context", str);
            O1(-1, intentZ2);
        }
        A1().onPageClosed();
        dismissAllowingStateLoss();
    }

    public final void O1(final int i10, final Intent intent) {
        ComponentCallbacksC2867o targetFragment = A1().getTargetFragment();
        ActivityC2871t activity = getActivity();
        A1().getRequestCode();
        Objects.toString(targetFragment);
        Objects.toString(activity);
        toString();
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.apple.android.music.commerce.fragments.K
            @Override // java.lang.Runnable
            public final void run() {
                StorePageFragment storePageFragment = this.f40084a;
                ComponentCallbacksC2867o targetFragment2 = storePageFragment.A1().getTargetFragment();
                int requestCode = storePageFragment.A1().getRequestCode();
                int i11 = i10;
                Intent intent2 = intent;
                if (targetFragment2 != null) {
                    targetFragment2.onActivityResult(storePageFragment.getTargetRequestCode(), i11, intent2);
                    return;
                }
                if (storePageFragment.getActivity() == null || requestCode < 0) {
                    return;
                }
                storePageFragment.A1().getCipAccountType();
                Objects.toString(intent2);
                InterfaceC6764h activity2 = storePageFragment.getActivity();
                InterfaceC3369c interfaceC3369c = activity2 instanceof InterfaceC3369c ? (InterfaceC3369c) activity2 : null;
                if (interfaceC3369c != null) {
                    interfaceC3369c.f(requestCode, i11, intent2);
                }
            }
        });
    }

    public final void P1(SubscriptionStatus subscriptionStatus) {
        M1("javascript:Android.subscriptionStatusChange( '" + ITunes.getSubscriptionResponseWrapped(subscriptionStatus) + "');");
    }

    @Override // com.apple.android.music.commerce.fragments.F
    public void f1() {
        if (this.f40141g) {
            super.f1();
        }
    }

    @Override // com.apple.android.music.commerce.fragments.F
    public void g1(Error error) {
        Bundle httpRequestResumeBundle = A1().getHttpRequestResumeBundle();
        A1().getPageType();
        Objects.toString(httpRequestResumeBundle);
        if (httpRequestResumeBundle != null) {
            SingleLiveEventObservable<G7.a> singleLiveEventObservable = StoreListener.f51171a;
            StoreListener.a value = StoreListener.a.DISMISS_SIGNIN_DIALOG;
            kotlin.jvm.internal.l.g(value, "value");
            value.toString();
            SingleLiveEventObservable<StoreListener.a> singleLiveEventObservable2 = StoreListener.f51176f;
            if (singleLiveEventObservable2 != null) {
                singleLiveEventObservable2.postEvent(value);
            }
            WebViewModel webViewModelA1 = A1();
            Bundle httpRequestResumeBundle2 = A1().getHttpRequestResumeBundle();
            if (httpRequestResumeBundle2 == null) {
                httpRequestResumeBundle2 = new Bundle();
            }
            webViewModelA1.makeHttpRequest(httpRequestResumeBundle2);
            A1().setHttpRequestResumeBundle(null);
        } else {
            A1().getPageType();
            Objects.toString(a1.i());
            Objects.toString(error);
            String authenticationCallback = A1().getAuthenticationCallback();
            if (authenticationCallback != null) {
                showLoader(false);
                M1("javascript:" + authenticationCallback + "('success');");
            } else {
                C1699g.c(E.a.g(this), null, null, new V(2, null), 3);
                M1("javascript:Android.accountChanged()");
            }
            D1.v.e().k();
            A1().getIsPurchaseWasInProcess();
            A1().getIsPurchaseWasInProcess();
            if (A1().getIsPurchaseWasInProcess()) {
                L1();
                showLoader(false);
                C1699g.c(E.a.g(this), null, null, new O(this, null), 3);
            }
        }
        super.g1(error);
    }

    @Override // com.apple.android.music.commerce.jsinterface.listener.StoreEventsListener
    public final Context getAppContext() {
        ActivityC2871t activityC2871tRequireActivity = requireActivity();
        kotlin.jvm.internal.l.f(activityC2871tRequireActivity, "requireActivity(...)");
        return activityC2871tRequireActivity;
    }

    @Override // com.apple.android.music.commerce.fragments.F
    public final Loader getLoader() {
        return y1(null);
    }

    public void handleMessage(int i10, Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (isAdded()) {
            A1().getCurrentlyLoadedUrl();
            isAdded();
            toString();
            Bundle bundle2 = null;
            switch (i10) {
                case 0:
                    if (A1().getCipAccountType() == null) {
                        r1(bundle);
                    } else {
                        A1().getCipAccountType();
                        A1().setWaitForLatestSubStatusToCloseBundle(bundle);
                        A1().checkSubscriptionStatus(true, null);
                    }
                    break;
                case 1:
                    String string = bundle.getString("key_button_label");
                    String string2 = bundle.getString("key_button_actiononclick");
                    bundle.getString("key_button_position");
                    A1().mapOriginalUrlToCreateBtn(A1().getCurrentlyLoadedUrl(), bundle);
                    v1(ITunes.JSButtonsAction.CREATE, string, string2);
                    break;
                case 2:
                    A1().mapOriginalUrlToRemoveBtn(A1().getCurrentlyLoadedUrl(), bundle);
                    ITunes.JSButtonsAction jSButtonsAction = ITunes.JSButtonsAction.REMOVE;
                    bundle.getString("key_button_position");
                    v1(jSButtonsAction, "back", "");
                    break;
                case 3:
                    F1(bundle.getString("key_buy_params"), bundle.getString("key_string_callback"));
                    break;
                case 4:
                    String string3 = bundle.getString("key_message");
                    String string4 = bundle.getString("key_title");
                    ArrayList<C3368b.d> arrayList = new ArrayList<>(3);
                    m1(arrayList, bundle, "key_negativebuttontitle", "key_negativebuttoncallback");
                    m1(arrayList, bundle, "key_neutralbuttontitle", "key_neutralbuttoncallback");
                    m1(arrayList, bundle, "key_positivebuttontitle", "key_positivebuttoncallback");
                    if (getActivity() != null) {
                        if (arrayList.isEmpty()) {
                            C3368b.d dVar = new C3368b.d(getString(R.string.ok), null);
                            dVar.f40232d = false;
                            arrayList = p042bi.o.p(dVar);
                        }
                        k1(string4, string3, arrayList, false);
                        break;
                    }
                    break;
                case 5:
                    B1(bundle.getString("key_protocolstring"));
                    break;
                case 6:
                    D d10 = (D) requireActivity().M().E(D.class.getSimpleName());
                    this.f40140f = d10;
                    if (d10 == null) {
                        Bundle bundle3 = new Bundle();
                        D d11 = new D();
                        d11.setArguments(bundle3);
                        this.f40140f = d11;
                    }
                    D d12 = this.f40140f;
                    if (d12 != null) {
                        d12.f40061a = new Di.s(this, 4);
                    }
                    if (d12 != null) {
                        d12.show(requireActivity().M(), D.class.getSimpleName());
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
                    C1699g.c(E.a.g(this), null, null, new N(bundle.getBoolean("key_forcecheck_subscriptionstatus"), bundle.getString("key_string_callback"), this, null), 3);
                    break;
                case 9:
                    A1().checkCarrierStatus(this, bundle.getString("key_string_callback"), bundle.getBoolean("key_isdeeplink"), bundle.getBoolean("key_isinternallink"));
                    break;
                case 10:
                    A1().setAuthenticationCallback(bundle.getString("key_string_callback"));
                    if (A1().getCipAccountType() != null) {
                        bundle2 = new Bundle();
                        A1().getCipAccountType();
                        bundle2.putString("intent_key_auth_context", A1().getCipAccountType());
                        bundle2.putString("url", A1().getUrl());
                    }
                    StoreListener.c(new StoreListener.c(bundle2));
                    break;
                case 12:
                    String string6 = bundle.getString("key_carrierbundlestatus");
                    if (string6 != null) {
                        C4184y.c cVarValueOf = C4184y.c.valueOf(string6);
                        if ((A1().getCarrierStatus() == C4184y.c.STATUS_UNLINKED || A1().getCarrierStatus() == null) && cVarValueOf == C4184y.c.STATUS_ELIGIBLE) {
                            A1().setCarrierLinked(true);
                            a1.f60659a.getClass();
                            a1.j().h(a1.f60665g, null);
                            com.apple.android.music.metrics.b.s(new BuyConfirmedEvent(BuyConfirmedEvent.Type.CARRIER_LINK, (Map<String, Object>) null));
                        }
                        C4184y.c carrierStatus = A1().getCarrierStatus();
                        A1().getIsCarrierLinked();
                        Objects.toString(carrierStatus);
                        Objects.toString(cVarValueOf);
                        A1().setCarrierStatus(cVarValueOf);
                        C1699g.c(E.a.g(this), null, null, new N(true, null, this, null), 3);
                    }
                    break;
                case 13:
                    t1(bundle);
                    break;
                case 15:
                    A1().makeHttpRequest(bundle);
                    break;
                case 16:
                    String string7 = bundle.getString("key_stringJs");
                    if (string7 != null) {
                        M1(string7);
                    }
                    break;
                case 17:
                    WebViewModel webViewModelA1 = A1();
                    String string8 = bundle.getString("key_id");
                    if (string8 == null) {
                        string8 = "";
                    }
                    String string9 = bundle.getString("key_string_callback");
                    webViewModelA1.getStorePlatformData(string8, string9 != null ? string9 : "");
                    break;
                case 18:
                    A1().signOut(new C1880i(5));
                    break;
                case 19:
                    bundle.toString();
                    bundle.putInt("key_page_icon", 0);
                    bundle.putInt("content_description", R.string.ax_close_button);
                    bundle.putBoolean("toolbar_visible", true);
                    A1().setToolbarBundle(bundle);
                    q1(bundle);
                    break;
                case 20:
                    A1().startListeningForSMS();
                    break;
                case 21:
                    Event event = new Event(bundle.getString("key_json_string_metric_event"));
                    HashMap<String, Object> eventData = event.getEventData();
                    if (eventData != null && !eventData.isEmpty()) {
                        com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
                        N8.j.c().d(event);
                        break;
                    }
                    break;
                case 22:
                    A1().setIsNativeBuyFlow(true);
                    try {
                        M9.p.p(E1.M.g(this), R.id.offers_dialog_fragment, null, null, null, 14);
                        break;
                    } catch (IllegalArgumentException | IllegalStateException unused) {
                    }
                    A1().onPageClosed();
                    dismissAllowingStateLoss();
                    break;
            }
        }
    }

    @Override // com.apple.android.music.commerce.jsinterface.listener.StoreEventsListener
    public final void handleMessageInMainThread(final int i10, final Bundle bundle) {
        A1().getCurrentlyLoadedUrl();
        requireActivity().runOnUiThread(new Runnable() { // from class: com.apple.android.music.commerce.fragments.M
            @Override // java.lang.Runnable
            public final void run() {
                this.f40089a.handleMessage(i10, bundle);
            }
        });
    }

    public final void m1(ArrayList<C3368b.d> arrayList, Bundle bundle, String str, String str2) {
        String string = bundle.getString(str);
        if (string == null) {
            return;
        }
        final String string2 = bundle.getString(str2);
        C3368b.d dVar = new C3368b.d(string, new View.OnClickListener() { // from class: com.apple.android.music.commerce.fragments.I
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str3 = string2;
                if (str3 != null) {
                    this.M1("javascript:" + str3 + "()");
                }
            }
        });
        dVar.f40232d = false;
        arrayList.add(dVar);
    }

    public void n1(String str, String str2, boolean z10) {
        o1(str, true, z10, str2, null);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x005c  */
    public final void o1(String str, boolean z10, boolean z11, String str2, String str3) {
        boolean z12;
        this.l = str2;
        A1().getPageType();
        A1().getUrl();
        toString();
        toString();
        G7.e eVar = this.f40137c;
        if (eVar != null) {
            Objects.toString(eVar.f5082d);
            Stack<android.util.Pair<String, Integer>> stack = eVar.f5082d;
            if (stack == null || stack.isEmpty()) {
                z12 = false;
            } else {
                eVar.f5082d.size();
                Stack<android.util.Pair<String, Integer>> stack2 = eVar.f5082d;
                Stack<android.util.Pair<String, Integer>> stack3 = eVar.f5082d;
                if (((String) stack3.get(stack3.size() - 1).first).startsWith("http")) {
                    z12 = true;
                } else {
                    z12 = false;
                }
            }
        } else {
            z12 = false;
        }
        A1().getIsSubscriptionWasSuccess();
        if (!z12 || A1().getIsSubscriptionWasSuccess()) {
            N1(str, z10, z11, str2, str3);
            return;
        }
        G7.e eVar2 = this.f40137c;
        if (eVar2 != null) {
            synchronized (eVar2) {
                try {
                    WebBackForwardList webBackForwardListCopyBackForwardList = eVar2.copyBackForwardList();
                    WebHistoryItem currentItem = webBackForwardListCopyBackForwardList.getCurrentItem();
                    Stack<android.util.Pair<String, Integer>> stack4 = eVar2.f5082d;
                    android.util.Pair<String, Integer> pair = stack4.get(stack4.size() - 1);
                    String str4 = (String) pair.first;
                    int iIntValue = ((Integer) pair.second).intValue();
                    if (currentItem == null) {
                        eVar2.goBack();
                    } else {
                        int i10 = 1;
                        for (int currentIndex = webBackForwardListCopyBackForwardList.getCurrentIndex(); currentIndex >= 0; currentIndex--) {
                            android.util.Pair<String, Integer> pairPop = !eVar2.f5082d.isEmpty() ? eVar2.f5082d.pop() : null;
                            eVar2.f5082d.size();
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
                                    eVar2.f5082d.add(pairPop);
                                }
                            }
                        }
                        for (int i11 = 0; i11 < i10; i11++) {
                            eVar2.goBack();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        A1().updateButtonsOnPageFinished(true);
        M1("javascript:Android.didDisappear()");
        M1("javascript:Android.didDisappear()");
        A1().getIsAccountCreated();
        A1().getIsPurchaseWasInProcess();
        toString();
        if (!A1().getIsAccountCreated() || A1().getIsPurchaseWasInProcess()) {
            return;
        }
        N1(str, z10, false, str2, str3);
    }

    @Override // com.apple.android.music.commerce.fragments.F, androidx.fragment.app.ComponentCallbacksC2867o
    public void onActivityResult(int i10, int i11, Intent intent) {
        Objects.toString(getActivity());
        toString();
        if (i10 != 1003) {
            if (i10 != 1007) {
                super.onActivityResult(i10, i11, intent);
                return;
            }
            Qb.a.f15781a.getClass();
            if (Qb.a.h()) {
                A1().onPageClosed();
                dismissAllowingStateLoss();
                return;
            }
            return;
        }
        if (i11 != -1) {
            K1();
            return;
        }
        Objects.toString(intent);
        if (intent != null) {
            showLoader(true);
            this.f40138d = new Intent(intent);
            A1().getUrl();
            Intent intent2 = this.f40138d;
            toString();
            Objects.toString(intent2);
            Intent intent3 = this.f40138d;
            if (intent3 != null) {
                String stringExtra = intent3.getStringExtra("key_protocol_string");
                if (stringExtra != null && stringExtra.length() != 0) {
                    B1(stringExtra);
                    return;
                }
                Objects.toString(getActivity());
                Intent intent4 = this.f40138d;
                if (intent4 == null || !intent4.hasExtra("key_carrier_linked")) {
                    showLoader(false);
                    return;
                }
                WebViewModel webViewModelA1 = A1();
                Intent intent5 = this.f40138d;
                webViewModelA1.setCarrierLinked(intent5 != null ? intent5.getBooleanExtra("key_carrier_linked", false) : false);
                Intent intent6 = this.f40138d;
                if (intent6 == null || !intent6.hasExtra("key_carrier_status")) {
                    showLoader(false);
                    return;
                }
                Loader loader = this.f40139e;
                if (loader != null) {
                    loader.setBackgroundColor(-1);
                }
                showLoader(true);
                Intent intent7 = this.f40138d;
                if (intent7 != null) {
                    intent7.getStringExtra("key_carrier_status");
                }
                Intent intent8 = this.f40138d;
                M1("javascript:Android.carrierStatusChange( '" + (intent8 != null ? intent8.getStringExtra("key_carrier_status") : null) + "');");
            }
        }
    }

    @Override // com.apple.android.music.commerce.fragments.F, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setHasOptionsMenu(false);
        getLifecycle().a(new c());
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        p089e.m mVar;
        int iW1;
        Window window;
        p1();
        boolean z10 = (getArguments() == null || !requireArguments().containsKey("display_as_sheet")) ? getResources().getBoolean(R.bool.is_tablet) : requireArguments().getBoolean("display_as_sheet");
        this.f40141g = z10;
        if (z10) {
            Context contextRequireContext = requireContext();
            kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
            mVar = new p089e.m(contextRequireContext, R.style.StorePageSheet);
            Context context = getContext();
            int i10 = f1.f51264a;
            if (!(context == null ? false : context.getPackageManager().hasSystemFeature("org.chromium.arc.device_management")) && (iW1 = w1()) > 0 && (window = mVar.getWindow()) != null) {
                window.setWindowAnimations(iW1);
            }
            Window window2 = mVar.getWindow();
            if (window2 != null) {
                window2.setBackgroundDrawableResource(android.R.drawable.dialog_holo_light_frame);
            }
        } else {
            ActivityC2871t activityC2871tRequireActivity = requireActivity();
            kotlin.jvm.internal.l.f(activityC2871tRequireActivity, "requireActivity(...)");
            mVar = new p089e.m(activityC2871tRequireActivity, R.style.StorePageFullSheet);
        }
        Window window3 = mVar.getWindow();
        if (window3 != null) {
            window3.setSoftInputMode(16);
        }
        Bundle arguments = getArguments();
        if (arguments != null && arguments.containsKey("fragment_cancelable")) {
            setCancelable(arguments.getBoolean("fragment_cancelable"));
        }
        mVar.setCancelable(isCancelable());
        mVar.f57035c.a(this, new d());
        E1(mVar);
        if (window3 != null) {
            window3.setNavigationBarColor(getResources().getColor(R.color.background_color_layer1));
        }
        this.f40135H = registerForActivityResult(new p171i.g(), new G8.e(this, 1));
        return mVar;
    }

    @Override // com.apple.android.music.commerce.fragments.F, androidx.fragment.app.ComponentCallbacksC2867o
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.l.g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        View viewInflate = inflater.inflate(x1(), viewGroup, false);
        Toolbar toolbar = (Toolbar) viewInflate.findViewById(R.id.toolbar_actionbar);
        this.f40142h = toolbar;
        if (toolbar != null) {
            toolbar.getVisibility();
        }
        toString();
        Toolbar toolbar2 = this.f40142h;
        this.f40143j = toolbar2 != null ? (CustomTextView) toolbar2.findViewById(R.id.title) : null;
        SingleLiveEventObservable<StoreListener.b> singleLiveEventObservable = StoreListener.f51172b;
        if (singleLiveEventObservable != null) {
            singleLiveEventObservable.observe(getViewLifecycleOwner(), new StorePageFragment$sam$androidx_lifecycle_Observer$0(new l0(this, 4)));
        }
        SingleLiveEventObservable<StoreListener.a> singleLiveEventObservable2 = StoreListener.f51176f;
        if (singleLiveEventObservable2 != null) {
            singleLiveEventObservable2.observe(getViewLifecycleOwner(), new StorePageFragment$sam$androidx_lifecycle_Observer$0(new K.P(this, 6)));
        }
        SingleLiveEventObservable<G7.a.b> singleLiveEventObservable3 = StoreListener.f51174d;
        if (singleLiveEventObservable3 != null) {
            singleLiveEventObservable3.observe(getViewLifecycleOwner(), new StorePageFragment$sam$androidx_lifecycle_Observer$0(new C3087a(this, 3)));
        }
        WebViewModel webViewModelA1 = A1();
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
        webViewModelA1.createWebView(contextRequireContext);
        s1(viewInflate);
        androidx.lifecycle.C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1699g.c(E.a.g(viewLifecycleOwner), null, null, new T(this, null), 3);
        A1().getPostJsLiveData().observe(getViewLifecycleOwner(), new StorePageFragment$sam$androidx_lifecycle_Observer$0(new C2431e(this, 4)));
        A1().getUrlRequestLiveData().observe(getViewLifecycleOwner(), new StorePageFragment$sam$androidx_lifecycle_Observer$0(new Vb.B(this, 5)));
        A1().getLoaderLiveData().observe(getViewLifecycleOwner(), new StorePageFragment$sam$androidx_lifecycle_Observer$0(new Fj.n(this, 4)));
        A1().getCipEligibleLiveResult().observe(getViewLifecycleOwner(), new StorePageFragment$sam$androidx_lifecycle_Observer$0(new D0.b(this, 4)));
        return viewInflate;
    }

    @Override // com.apple.android.music.commerce.fragments.F, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
        super.onDestroyView();
        G7.e eVar = this.f40137c;
        if (eVar != null) {
            eVar.setCustomWebChromeClient(null);
        }
        G7.e eVar2 = this.f40137c;
        if (eVar2 != null) {
            eVar2.setCustomWebViewClient(null);
        }
        G7.e eVar3 = this.f40137c;
        if (eVar3 != null) {
            eVar3.removeJavascriptInterface("iTunes");
        }
        FrameLayout frameLayout = this.f40136b;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        A1().updateITunesListener(null);
        A1().clear();
        this.f40139e = null;
        this.f40142h = null;
        this.f40143j = null;
        this.f40136b = null;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialog) {
        kotlin.jvm.internal.l.g(dialog, "dialog");
        toString();
        Pj.c cVar = com.apple.android.music.utils.W.f51194a;
        com.apple.android.music.utils.W.a(com.apple.android.music.utils.Q.f51164a);
        M1("javascript:Android.didDisappear()");
        if (getParentFragmentManager().Q()) {
            return;
        }
        super.onDismiss(dialog);
    }

    public final void onEvent(InitiateSubscriptionPurchaseEvent event) {
        kotlin.jvm.internal.l.g(event, "event");
        isVisible();
        isVisible();
        F1(null, null);
    }

    public final void onEventMainThread(CreateAccountEvent event) {
        isVisible();
        t1(null);
    }

    @Override // com.apple.android.music.commerce.fragments.F, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPause() {
        super.onPause();
        M1("javascript:Android.didDisappear()");
    }

    @Override // com.apple.android.music.commerce.fragments.F
    public void onSignInCancelled() {
        String authenticationCallback = A1().getAuthenticationCallback();
        if (authenticationCallback != null) {
            M1("javascript:" + authenticationCallback + "('cancel');");
        }
    }

    @Override // com.apple.android.music.commerce.fragments.F, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStop() {
        super.onStop();
        E1(getDialog());
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.getBoolean("dismiss_fragment_onstop", false)) {
            return;
        }
        dismissAllowingStateLoss();
    }

    public void p1() {
        toString();
        if ("korAgeVerificationUrl".equals(null)) {
            Bundle bundle = new Bundle();
            bundle.putString("key_page_title", null);
            bundle.putInt("key_page_icon", R.drawable.ic_close);
            bundle.putInt("content_description", R.string.ax_close_button);
            q1(bundle);
        }
    }

    public final void q1(Bundle bundle) {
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
        if (z10 && (toolbar = this.f40142h) != null) {
            if (toolbar != null && toolbar.getVisibility() == 8 && (toolbar2 = this.f40142h) != null) {
                toolbar2.setVisibility(0);
            }
            if (i10 > 0) {
                Toolbar toolbar3 = this.f40142h;
                if (toolbar3 != null) {
                    toolbar3.setNavigationIcon(i10);
                }
                Toolbar toolbar4 = this.f40142h;
                if (toolbar4 != null) {
                    toolbar4.setNavigationContentDescription(i11);
                }
            }
            if (string != null && (customTextView = this.f40143j) != null) {
                customTextView.setText(string);
            }
        }
        A1().setToolbarBundle(bundle);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x009a  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00aa  */
    public final void r1(Bundle bundle) {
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
                                kotlin.jvm.internal.l.f(locale, "getDefault(...)");
                                String lowerCase = string2.toLowerCase(locale);
                                kotlin.jvm.internal.l.f(lowerCase, "toLowerCase(...)");
                                if (lowerCase.equals("openurl")) {
                                    String string4 = jSONObject.getString("url");
                                    boolean z10 = jSONObject.has("isInternal") ? jSONObject.getBoolean("isInternal") : true;
                                    String string5 = bundle.getString("key_contextstring");
                                    kotlin.jvm.internal.l.d(string4);
                                    o1(string5, z10, false, null, string4);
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
                                        storePageFragment.O1(-1, intent);
                                        storePageFragment.A1().onPageClosed();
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
                                        storePageFragment.n1(string, bundle != null ? bundle.getString("key_protocolstring") : null, false);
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
        storePageFragment.n1(string, bundle != null ? bundle.getString("key_protocolstring") : null, false);
    }

    public void s1(View view) {
        this.f40136b = (FrameLayout) view.findViewById(R.id.account_creation_webview_container);
        this.f40139e = y1(view);
        Bundle arguments = getArguments();
        if (arguments != null) {
            A1().populateParamsFromBundle(arguments);
        }
        A1().setTargetFragment(getTargetFragment());
        G7.e webView = A1().getWebView();
        this.f40137c = webView;
        if (webView != null) {
            webView.setCustomWebViewClient(new P(this));
        }
        FrameLayout frameLayout = this.f40136b;
        if (frameLayout != null) {
            frameLayout.addView(this.f40137c, new FrameLayout.LayoutParams(-1, -1));
        }
        Loader loader = this.f40139e;
        if (loader != null) {
            loader.setBackgroundColor(0);
        }
        G7.e eVar = this.f40137c;
        if (eVar != null) {
            eVar.getUrl();
        }
        G7.e eVar2 = this.f40137c;
        if ((eVar2 != null ? eVar2.getUrl() : null) == null) {
            A1().doRequestAfterInitData();
            showLoader(true);
        } else {
            q1(A1().getToolbarBundle());
            new Handler(Looper.getMainLooper()).post(new L(this, 0));
        }
        A1().updateITunesListener(this);
    }

    public final void t1(Bundle bundle) {
        String pageType = A1().getPageType();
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
        if (A1().getCipAccountType() != null) {
            A1().getCipAccountType();
            arguments.putString("cip_account_type", A1().getCipAccountType());
        }
        arguments.putInt("fragment_requestcode", 1003);
        accountCreationFragment.setArguments(arguments);
        accountCreationFragment.setTargetFragment(this, 1003);
        androidx.fragment.app.H hM = requireActivity().M();
        hM.getClass();
        accountCreationFragment.show(new C2853a(hM), "AccountCreationFragment");
        accountCreationFragment.toString();
        String string = arguments.getString("key_create_account_type");
        if (string == null || !string.equals("carrier")) {
            return;
        }
        Objects.toString(this.f40139e);
        Loader loaderY1 = y1(null);
        if (loaderY1 != null) {
            loaderY1.setBackgroundColor(-1);
        }
        Loader loaderY2 = y1(null);
        if (loaderY2 != null) {
            loaderY2.e(true);
        }
    }

    public final void u1(int i10, Bundle bundle) {
        if (i10 != 1) {
            if (i10 != 2) {
                return;
            }
            ITunes.JSButtonsAction jSButtonsAction = ITunes.JSButtonsAction.REMOVE;
            bundle.getString("key_button_position");
            v1(jSButtonsAction, "back", "");
            return;
        }
        String string = bundle.getString("key_button_label");
        String string2 = bundle.getString("key_button_actiononclick");
        bundle.getString("key_button_position");
        A1().mapOriginalUrlToCreateBtn(A1().getCurrentlyLoadedUrl(), bundle);
        v1(ITunes.JSButtonsAction.CREATE, string, string2);
    }

    public void v1(ITunes.JSButtonsAction action, String str, String str2) {
        kotlin.jvm.internal.l.g(action, "action");
        Toolbar toolbar = this.f40142h;
        action.toString();
        Objects.toString(toolbar);
        if (this.f40142h != null) {
            final ITunes.JSButtons byLabel = ITunes.JSButtons.getByLabel(str);
            byLabel.setActionOnClick(str2);
            if (action == ITunes.JSButtonsAction.REMOVE) {
                A1().setCurrentUpButton(null);
                Toolbar toolbar2 = this.f40142h;
                if (toolbar2 != null) {
                    toolbar2.setVisibility(8);
                    return;
                }
                return;
            }
            Toolbar toolbar3 = this.f40142h;
            if (toolbar3 != null) {
                toolbar3.setVisibility(0);
            }
            A1().setCurrentUpButton(byLabel);
            if (byLabel == ITunes.JSButtons.SYSTEM_BUTTON_CANCEL) {
                Toolbar toolbar4 = this.f40142h;
                if (toolbar4 != null) {
                    toolbar4.setNavigationIcon(R.drawable.ic_close);
                }
                Toolbar toolbar5 = this.f40142h;
                if (toolbar5 != null) {
                    toolbar5.setNavigationOnClickListener(new com.apple.android.music.collection.mediaapi.fragment.U(this, 1));
                }
                Toolbar toolbar6 = this.f40142h;
                if (toolbar6 != null) {
                    toolbar6.setNavigationContentDescription(getResources().getString(R.string.cancel));
                    return;
                }
                return;
            }
            if (byLabel == ITunes.JSButtons.SYSTEM_BUTTON_UP) {
                Toolbar toolbar7 = this.f40142h;
                if (toolbar7 != null) {
                    toolbar7.setNavigationIcon(requireActivity().getDrawable(R.drawable.abc_ic_ab_back_material));
                }
                Toolbar toolbar8 = this.f40142h;
                if (toolbar8 != null) {
                    toolbar8.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.commerce.fragments.H
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ITunes.JSButtons jSButtons = byLabel;
                            kotlin.jvm.internal.l.d(jSButtons);
                            this.f40078a.J1(jSButtons);
                        }
                    });
                }
                Toolbar toolbar9 = this.f40142h;
                if (toolbar9 != null) {
                    toolbar9.setNavigationContentDescription(getResources().getString(R.string.back));
                }
            }
        }
    }

    public int w1() {
        return R.style.UpsellEntryAnimation;
    }

    public int x1() {
        return R.layout.store_page_layout;
    }

    public final Loader y1(View view) {
        Loader loader = this.f40139e;
        if (loader != null) {
            return loader;
        }
        if (view == null) {
            view = getView();
        }
        Loader loader2 = view != null ? (Loader) view.findViewById(R.id.store_loader) : null;
        this.f40139e = loader2;
        if (loader2 != null) {
            loader2.setEnableFadeOutAnimation(false);
        }
        return this.f40139e;
    }

    public final Intent z1(String str, boolean z10, boolean z11, String str2, String str3) {
        String pageType = A1().getPageType();
        boolean isSubscriptionWasSuccess = A1().getIsSubscriptionWasSuccess();
        Intent intent = null;
        intent = null;
        if (pageType != null && (pageType.equals("carrier") || pageType.equals("carrierAccountLinking"))) {
            A1().setPageType(null);
            str = "carrier";
        }
        if (str != null && !str.equals("welcome")) {
            A1().getIsCarrierDoubled();
            A1().getIsCarrierDoubledExternal();
            A1().getIsCarrierLinked();
            Objects.toString(A1().getSubscriptionStatus());
            if (isSubscriptionWasSuccess || A1().getIsCarrierLinked() || A1().getIsCarrierDoubled() || A1().getIsCarrierDoubledExternal()) {
                Intent intent2 = new Intent();
                intent2.putExtra("PURCHASE_SUCCESS_SUBSCRIPTION_STATUS", ITunes.getSubscriptionResponseWrapped(A1().getSubscriptionStatus()));
                Objects.toString(getActivity());
                Qb.a.f15781a.getClass();
                if (a1.h() == MusicReason.FAMILY) {
                    intent2.putExtra("key_needs_family_setup", true);
                    A1().getUserName();
                    A1().getPassword();
                    Objects.toString(getActivity());
                    intent2.putExtra("username", A1().getUserName());
                    intent2.putExtra("password", A1().getPassword());
                }
                if (!A1().getIsCarrierDoubled() && !A1().getIsCarrierDoubledExternal()) {
                    A1().getIsCarrierLinked();
                    Objects.toString(A1().getCarrierStatus());
                    if (A1().getIsCarrierLinked()) {
                        toString();
                        intent2.putExtra("key_carrier_linked", true);
                        if (A1().getCarrierStatus() != null) {
                            C4184y.c carrierStatus = A1().getCarrierStatus();
                            intent2.putExtra("key_carrier_status", carrierStatus != null ? carrierStatus.name() : null);
                        }
                    }
                } else if (A1().getIsCarrierDoubled()) {
                    intent2.putExtra("key_needs_subscription_management", true);
                } else if (A1().getIsCarrierDoubledExternal() && A1().getExternalUrl() != null) {
                    A1().getExternalUrl();
                    intent2.putExtra("key_cancel_url", A1().getExternalUrl());
                }
                intent = intent2;
            } else {
                Objects.toString(A1().getCarrierStatus());
                Intent intent3 = new Intent();
                if (A1().getCarrierStatus() != null) {
                    C4184y.c carrierStatus2 = A1().getCarrierStatus();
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
