package com.apple.android.music.commerce.activities;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.CookieManager;
import androidx.car.app.C8699m;
import androidx.fragment.app.C8990H;
import androidx.fragment.app.C9008a;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.InterfaceC9141K;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.C11167u;
import com.apple.android.music.commerce.events.OpenAppInternalUriEvent;
import com.apple.android.music.commerce.fragments.AbstractC11394p;
import com.apple.android.music.commerce.fragments.C11378b;
import com.apple.android.music.commerce.fragments.InterfaceC11380c;
import com.apple.android.music.common.C11497D0;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.common.activity.ConsumptionOnlyActivity;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.storeapi.model.Error;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.utils.C15502J0;
import com.apple.android.music.utils.C15504K0;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.utils.StoreListener;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p003A3.RunnableC0046a;
import p067D1.C0767v;
import p083Dh.InterfaceC0872d;
import p083Dh.InterfaceC0873e;
import p087E.C0911a;
import p1000zh.InterfaceC25928n;
import p1000zh.InterfaceC25930p;
import p137G7.C1573a;
import p149Gj.C1727r;
import p150H.C1787a;
import p174I3.C2186F;
import p178I7.C2315b;
import p262M9.C3671p;
import p270Mh.C3747a;
import p270Mh.C3759m;
import p292Nj.C4054H;
import p292Nj.C4059J0;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p298O4.C4391x;
import p307Od.C4480k;
import p347Qb.C4777a;
import p363R6.C5033b;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p603dc.C18088c;
import p609e.AbstractC18209t;
import p655g7.C18684b;
import p712ja.C19418a1;
import p753lh.C20390b;
import p803oi.InterfaceC21233l;
import p871s9.InterfaceC23132c;
import p883tb.C23313f;
import p979yh.C25431a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class StoreBaseActivity extends ActivityC11278p implements InterfaceC11380c {

    /* JADX INFO: renamed from: n0 */
    public static final /* synthetic */ int f41152n0 = 0;

    /* JADX INFO: renamed from: j0 */
    public C15502J0 f41153j0;

    /* JADX INFO: renamed from: k0 */
    public String f41154k0;

    /* JADX INFO: renamed from: l0 */
    public final InterfaceC9141K<C1573a> f41155l0 = new InterfaceC9141K<C1573a>() { // from class: com.apple.android.music.commerce.activities.StoreBaseActivity.1
        @Override // androidx.lifecycle.InterfaceC9141K
        public void onChanged(C1573a c1573a) {
            int i10 = StoreBaseActivity.f41152n0;
            toString();
            Objects.toString(c1573a);
            StoreBaseActivity storeBaseActivity = StoreBaseActivity.this;
            storeBaseActivity.toString();
            String str = c1573a.f5107c;
            if (!"tag_pipl".equalsIgnoreCase(c1573a.f5108d)) {
                if (c1573a.f5107c != null) {
                    storeBaseActivity.m15644i0(c1573a);
                }
            } else {
                C15504K0 c15504k0 = new C15504K0("pipl_required");
                c15504k0.f52523c = "";
                c15504k0.f52522b = "tag_pipl";
                storeBaseActivity.mo15651q0(c15504k0);
            }
        }
    };

    /* JADX INFO: renamed from: m0 */
    public final C11261a f41156m0 = new C11261a();

    /* JADX INFO: renamed from: com.apple.android.music.commerce.activities.StoreBaseActivity$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C11261a extends AbstractC18209t {
        public C11261a() {
            super(true);
        }

        @Override // p609e.AbstractC18209t
        /* JADX INFO: renamed from: b */
        public final void mo6725b() {
            StoreBaseActivity storeBaseActivity = StoreBaseActivity.this;
            if (storeBaseActivity.m12337M().m12166Q()) {
                int i10 = StoreBaseActivity.f41152n0;
                return;
            }
            boolean zMo15640e0 = storeBaseActivity.mo15640e0();
            m24230f(zMo15640e0);
            int i11 = StoreBaseActivity.f41152n0;
            if (zMo15640e0 || storeBaseActivity.isFinishing()) {
                return;
            }
            storeBaseActivity.onBackPressed();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.activities.StoreBaseActivity$b */
    /* JADX INFO: compiled from: MusicApp */
    public class RunnableC11262b implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f41158a;

        public RunnableC11262b(boolean z10) {
            this.f41158a = z10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Loader loaderMo15638c0 = StoreBaseActivity.this.getF50480T0();
            if (loaderMo15638c0 != null) {
                if (this.f41158a) {
                    loaderMo15638c0.m16163e(true);
                } else {
                    loaderMo15638c0.m16160b();
                }
            }
        }
    }

    /* JADX INFO: renamed from: Z */
    public final void m15635Z() {
        DialogFragment dialogFragment = (DialogFragment) m12337M().m12158E("StorePageFragment");
        if (dialogFragment != null) {
            ExtensionsKt.m19317w(dialogFragment);
        }
        ComponentCallbacksC9028o componentCallbacksC9028oM12157D = m12337M().m12157D(R.id.dialog_view);
        if (componentCallbacksC9028oM12157D == null || !(componentCallbacksC9028oM12157D instanceof AbstractC11394p) || m12337M().m12166Q()) {
            return;
        }
        componentCallbacksC9028oM12157D.toString();
        C8990H c8990hM12337M = m12337M();
        c8990hM12337M.getClass();
        C9008a c9008a = new C9008a(c8990hM12337M);
        c9008a.m12302m(componentCallbacksC9028oM12157D);
        c9008a.m12297h(false);
    }

    /* JADX INFO: renamed from: a0 */
    public final void m15636a0(final StoreBaseActivity storeBaseActivity, final InterfaceC21233l interfaceC21233l) {
        C4777a.f15977a.getClass();
        if (C4777a.m7056j()) {
            runOnUiThread(new RunnableC0046a(interfaceC21233l, 3));
        } else {
            C15564i c15564i = C15564i.f52666a;
            C0767v.m1394e().m26792d().awaitBagConfigWithTimeout(C0911a.m1575g(this), new InterfaceC21233l() { // from class: com.apple.android.music.commerce.activities.f
                @Override // p803oi.InterfaceC21233l
                public final Object invoke(Object obj) {
                    BagConfig bagConfig = (BagConfig) obj;
                    int i10 = StoreBaseActivity.f41152n0;
                    StoreBaseActivity storeBaseActivity2 = this.f41174a;
                    if (storeBaseActivity2.isFinishing() || storeBaseActivity2.isDestroyed()) {
                        return Unit.f64582a;
                    }
                    boolean consumptionOnlyMode = bagConfig != null ? bagConfig.getConsumptionOnlyMode() : false;
                    StoreBaseActivity storeBaseActivity3 = storeBaseActivity;
                    if (consumptionOnlyMode) {
                        storeBaseActivity2.startActivity(new Intent(storeBaseActivity3, (Class<?>) ConsumptionOnlyActivity.class));
                    } else if (C15564i.m19440w(storeBaseActivity3)) {
                        BagConfig bagConfigM3016b = C1787a.m3016b();
                        if (!(bagConfigM3016b != null ? bagConfigM3016b.isPanamaEnabledServerSide() : false)) {
                            C19418a1.m25772m();
                        }
                    }
                    interfaceC21233l.invoke(Boolean.valueOf(consumptionOnlyMode));
                    return Unit.f64582a;
                }
            }, new C11269g(this, interfaceC21233l));
        }
    }

    /* JADX INFO: renamed from: b0 */
    public int[] mo15637b0() {
        return new int[]{0, 0, 0, 0};
    }

    /* JADX INFO: renamed from: c0 */
    public Loader getF50480T0() {
        return null;
    }

    /* JADX INFO: renamed from: d0 */
    public final boolean m15639d0() {
        if (m12337M().m12158E("StorePageFragment") == null || !m12337M().m12158E("StorePageFragment").isVisible()) {
            return m12337M().m12158E("AccountCreationFragment") != null && m12337M().m12158E("AccountCreationFragment").isVisible();
        }
        return true;
    }

    /* JADX INFO: renamed from: e0 */
    public boolean mo15640e0() {
        toString();
        return false;
    }

    @Override // android.app.Activity
    public final void finish() {
        m15645j0(null);
        super.finish();
    }

    @Deprecated
    /* JADX INFO: renamed from: g0 */
    public void mo15642g0(Error error) {
        InterfaceC23132c mediaApiSharedPreferences = MediaApiRepositoryHolder.INSTANCE.getMediaApiSharedPreferences$SV_MediaApi_release();
        C19981l.m26525g(mediaApiSharedPreferences, "mediaApiSharedPreferences");
        C1727r.m2958h("MediaApiTokenProviderImpl");
        mediaApiSharedPreferences.mo27148b("musicAndroid", "");
        if (isFinishing()) {
            return;
        }
        C4777a.f15977a.getClass();
        C4777a.m7057k();
        m15639d0();
        boolean z10 = false;
        C5033b.m7330f("StoreBaseActivity", "Show Login Dialog: Is Account Unlinked? " + C4777a.m7057k() + " / " + m15639d0(), false);
        if (!m15639d0() && C4777a.m7057k()) {
            this.f41153j0.getClass();
            m15636a0(this, new C11267e(this, new Intent[]{C15502J0.m19361e(this, "carrierAccountLinking", "upsell", null, null, null)}, 1001, z10));
        } else {
            if (m15639d0()) {
                return;
            }
            C4101g.m6221c(C0911a.m1575g(this), null, null, new C11276n(new C4391x(5), null), 3);
        }
    }

    /* JADX INFO: renamed from: i0 */
    public final void m15644i0(C1573a c1573a) {
        c1573a.toString();
        final String url = c1573a.f5107c;
        if (c1573a.f5106b) {
            Intent intent = new Intent(this, (Class<?>) ChromeTabsActivity.class);
            intent.putExtra("original_url", url);
            intent.setFlags(536870912);
            startActivityForResult(intent, 1006);
            m15649o0(false);
            return;
        }
        if (url == null || !url.contains("manageSubscriptions")) {
            m15649o0(true);
            HashMap map = new HashMap();
            map.put("SOAPAction", "ValidateMobile");
            map.put("Content-Type", "text/xml; charset=utf-8");
            C19981l.m26525g(url, "url");
            C3759m c3759mM32294i = new C3747a(new C8699m(url, map)).m32294i(C25431a.m31570a());
            InterfaceC0873e interfaceC0873e = new InterfaceC0873e() { // from class: com.apple.android.music.commerce.activities.i
                @Override // p083Dh.InterfaceC0873e
                public final void accept(Object obj) {
                    C23313f c23313f = (C23313f) obj;
                    int i10 = StoreBaseActivity.f41152n0;
                    StoreBaseActivity storeBaseActivity = this.f41183a;
                    storeBaseActivity.getClass();
                    B b10 = c23313f.f77956b;
                    String str = b10.getHeaders().get(AppleHeaderName.ContentType);
                    if (str == null) {
                        str = b10.getHeaders().get("Content-Type");
                    }
                    if (str == null) {
                        str = "";
                    }
                    Request request = c23313f.f77955a;
                    String string = request.getUri().toString();
                    Objects.toString(request.getUri());
                    if (str.contains("text/html")) {
                        storeBaseActivity.f41153j0.getClass();
                        CookieManager cookieManager = CookieManager.getInstance();
                        HashMap map2 = new HashMap();
                        for (Pair<? extends String, ? extends Object> pair : b10.getHeaders()) {
                            String first = pair.getFirst();
                            String string2 = pair.getSecond() != null ? pair.getSecond().toString() : null;
                            if (first.equalsIgnoreCase("set-cookie")) {
                                if (string2 != null && !string2.contains("wosid-lite=;")) {
                                    cookieManager.setCookie(string, string2);
                                }
                            } else if (first.toLowerCase().startsWith("x-apple") || first.toLowerCase().startsWith("expires")) {
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(first.trim());
                                sb2.append("=");
                                sb2.append(string2 != null ? string2.trim() : "");
                                String string3 = sb2.toString();
                                cookieManager.setCookie(string, string3);
                                map2.put(AppleHeaderName.Cookie, string3);
                            }
                        }
                        map2.toString();
                        storeBaseActivity.f41153j0.getClass();
                        storeBaseActivity.m15652r0(string, false, C15502J0.m19357a(b10));
                    } else {
                        boolean zContains = str.contains(AppleHeaderName.ContentTypeTextXml);
                        final String url2 = url;
                        if (zContains) {
                            HashMap map3 = new HashMap();
                            final HashMap map4 = map3.isEmpty() ? null : map3;
                            C19981l.m26525g(url2, "url");
                            final String str2 = "GET";
                            C3759m c3759mM32294i2 = new C3747a(new InterfaceC25930p() { // from class: kb.G
                                @Override // p1000zh.InterfaceC25930p
                                public final void subscribe(InterfaceC25928n interfaceC25928n) {
                                    C7858c c7858c = C4087Y.f13770a;
                                    C3747a.a aVar = (C3747a.a) interfaceC25928n;
                                    final C4059J0 c4059j0M6221c = C4101g.m6221c(C4054H.m6142a(ExecutorC7857b.f26834b), null, null, new C19885I(str2, url2, map4, aVar, null), 3);
                                    aVar.m5759b(new InterfaceC0872d() { // from class: kb.H
                                        @Override // p083Dh.InterfaceC0872d
                                        public final void cancel() {
                                            c4059j0M6221c.mo6132a(null);
                                        }
                                    });
                                }
                            }).m32294i(C25431a.m31570a());
                            C11275m c11275m = new C11275m(storeBaseActivity, url2);
                            C11497D0 c11497d0 = new C11497D0();
                            c11497d0.f41620a = new C2186F(storeBaseActivity, 5);
                            c3759mM32294i2.m32295j(c11275m, c11497d0.m15767a());
                        } else if (str.contains(AppleHeaderName.ContentTypeApplicationJson)) {
                            String strBodyAsString = b10.bodyAsString();
                            if (strBodyAsString == null || strBodyAsString.isEmpty()) {
                                C20390b.m26863b().m26867f(new OpenAppInternalUriEvent(Uri.parse(url2)));
                                storeBaseActivity.finish();
                            } else {
                                SingleLiveEventObservable<C1573a> singleLiveEventObservable = StoreListener.f52551a;
                                C1573a.a aVar = new C1573a.a(url2, strBodyAsString);
                                SingleLiveEventObservable<C1573a.a> singleLiveEventObservable2 = StoreListener.f52555e;
                                if (singleLiveEventObservable2 != null) {
                                    singleLiveEventObservable2.hasActiveObservers();
                                }
                                aVar.toString();
                                if (singleLiveEventObservable2 != null) {
                                    singleLiveEventObservable2.postEvent(aVar);
                                }
                            }
                        } else {
                            storeBaseActivity.m15649o0(false);
                        }
                    }
                    storeBaseActivity.m15649o0(false);
                }
            };
            C11497D0 c11497d0 = new C11497D0();
            c11497d0.f41620a = new C4480k(this, c1573a, url, 2);
            c3759mM32294i.m32295j(interfaceC0873e, c11497d0.m15767a());
        }
    }

    /* JADX INFO: renamed from: j0 */
    public final void m15645j0(Intent intent) {
        int intExtra;
        int intExtra2;
        if (intent == null) {
            intent = getIntent();
        }
        if (intent.hasExtra("finishEnterTransition") && intent.hasExtra("finishExitTransition")) {
            intExtra = intent.getIntExtra("finishEnterTransition", 0);
            intExtra2 = intent.getIntExtra("finishExitTransition", 0);
        } else {
            intExtra = mo15637b0()[2];
            intExtra2 = mo15637b0()[3];
        }
        if (intExtra < 0 || intExtra2 < 0) {
            return;
        }
        overridePendingTransition(intExtra, intExtra2);
    }

    /* JADX INFO: renamed from: k0 */
    public final void m15646k0(Intent intent) {
        int intExtra;
        int intExtra2;
        if (intent.hasExtra("startEnterTransition") && intent.hasExtra("startExitTransition")) {
            intExtra = intent.getIntExtra("startEnterTransition", 0);
            intExtra2 = intent.getIntExtra("startExitTransition", 0);
        } else if (intent.getAction() != null) {
            intExtra = -1;
            intExtra2 = -1;
        } else {
            intExtra = mo15637b0()[0];
            intExtra2 = mo15637b0()[1];
        }
        if (intExtra < 0 || intExtra2 < 0) {
            return;
        }
        overridePendingTransition(intExtra, intExtra2);
    }

    /* JADX INFO: renamed from: l0 */
    public void mo15647l0(C11378b.c cVar) {
        if (isFinishing()) {
            return;
        }
        cVar.mo15725a().show(m12337M(), "b");
    }

    /* JADX INFO: renamed from: n0 */
    public final void m15648n0(String str, ArrayList arrayList, String str2) {
        C11378b.c cVar = new C11378b.c();
        cVar.f41406a = str;
        cVar.f41407b = str2;
        cVar.f41408c = arrayList;
        cVar.f41409d = true;
        mo15647l0(cVar);
    }

    /* JADX INFO: renamed from: o0 */
    public final void m15649o0(boolean z10) {
        runOnUiThread(new RunnableC11262b(z10));
    }

    @Override // androidx.fragment.app.ActivityC9033t, p609e.ActivityC18198i, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        if (intent != null && intent.hasExtra("key_terms_result")) {
            intent.getStringExtra("key_terms_result_details");
            super.onActivityResult(i10, i11, intent);
        } else if (i10 == 1003 && i11 == -1) {
            m15649o0(false);
        } else if (intent != null && intent.getBooleanExtra("navigate_to_home", false)) {
            Intent intent2 = new Intent(getBaseContext(), (Class<?>) MainActivity.class);
            Bundle bundle = new Bundle();
            bundle.putInt("intent_destination_id", R.id.top_level_home_page);
            intent2.putExtras(bundle);
            startActivity(intent2);
        }
        super.onActivityResult(i10, i11, intent);
    }

    @Override // com.apple.android.music.commerce.activities.ActivityC11278p, androidx.fragment.app.ActivityC9033t, p609e.ActivityC18198i, p725k2.ActivityC19646f, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f41153j0 = new C15502J0();
        mo12349m0().m24231a(this, this.f41156m0);
    }

    @Override // p722k.ActivityC19609d, androidx.fragment.app.ActivityC9033t, android.app.Activity
    public void onStart() {
        super.onStart();
        StoreListener.f52551a.observe(this, this.f41155l0);
        StoreListener.f52553c.observe(this, new C11272j(this, 0));
        StoreListener.f52557g.observe(this, new InterfaceC9141K() { // from class: com.apple.android.music.commerce.activities.k
            @Override // androidx.lifecycle.InterfaceC9141K
            public final void onChanged(Object obj) {
                StoreListener.C15523c c15523c = (StoreListener.C15523c) obj;
                int i10 = StoreBaseActivity.f41152n0;
                StoreBaseActivity storeBaseActivity = this.f41187a;
                Objects.toString(c15523c);
                storeBaseActivity.toString();
                boolean z10 = c15523c.f52565b;
                C5033b.m7330f("StoreBaseActivity", "onChanged: showLoginDialog getStartSignInEventLiveData: " + c15523c + ", this = " + storeBaseActivity + ", " + c15523c.f52565b, false);
                if (c15523c.f52565b) {
                    return;
                }
                c15523c.f52565b = true;
                storeBaseActivity.m15650p0(c15523c.f52564a);
            }
        });
        StoreListener.f52552b.observe(this, new C11274l(this, 0));
        StoreListener.f52558h.observe(this, new C11167u(this, 1));
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0045  */
    @Override // p722k.ActivityC19609d, androidx.fragment.app.ActivityC9033t, android.app.Activity
    public void onStop() {
        String str;
        if (m12337M() == null || m12337M().m12160H() <= 0) {
            str = null;
        } else {
            C9008a c9008a = m12337M().f31341d.get(m12337M().m12160H() - 1);
            if (c9008a != null) {
                str = c9008a.getName() + ", " + c9008a.getId();
            } else {
                str = null;
            }
        }
        try {
            super.onStop();
        } catch (IllegalStateException unused) {
            C18088c.m24077d("IllegalStateEx_OnStop", str + ": " + this, false);
        }
        StoreListener.m19377a(this);
    }

    /* JADX INFO: renamed from: p0 */
    public final void m15650p0(Bundle bundle) {
        if (isFinishing()) {
            return;
        }
        C4777a.f15977a.getClass();
        C4777a.m7057k();
        C18684b.a dialogContext = C18684b.a.ORGANIC;
        if (C4777a.m7057k()) {
            dialogContext = C18684b.a.CARRIER;
        }
        C19981l.m26525g(dialogContext, "dialogContext");
        toString();
        C4101g.m6221c(C0911a.m1575g(this), null, null, new C11277o(dialogContext, bundle, null), 3);
    }

    /* JADX INFO: renamed from: r0 */
    public final void m15652r0(String str, boolean z10, HashMap<String, String> map) {
        SingleLiveEventObservable<C1573a.b> singleLiveEventObservable = StoreListener.f52554d;
        singleLiveEventObservable.hasActiveObservers();
        if (singleLiveEventObservable.hasActiveObservers()) {
            C1573a.b bVar = new C1573a.b();
            bVar.f5111a = str;
            bVar.f5112b = map;
            singleLiveEventObservable.hasActiveObservers();
            singleLiveEventObservable.postEvent(bVar);
            return;
        }
        m15649o0(false);
        if (m12337M().m12166Q()) {
            return;
        }
        C5033b.m7330f("StoreBaseActivity", "startActivityForHtmlContent: storepage with url " + str, false);
        Bundle bundle = new Bundle();
        bundle.putString("url", str);
        if (z10) {
            bundle.putBoolean("head_error", true);
        }
        bundle.putInt("fragment_requestcode", 1003);
        C3671p.m5685b(this, R.id.store_page_fragment_dialog, bundle);
    }

    /* JADX INFO: renamed from: s0 */
    public final void m15653s0(Intent intent, int i10) {
        m15636a0(this, new C11267e(this, new Intent[]{intent}, i10, true));
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public final void startActivity(Intent intent) {
        super.startActivity(intent);
        m15646k0(intent);
    }

    @Override // p609e.ActivityC18198i, android.app.Activity
    public void startActivityForResult(Intent intent, int i10) {
        super.startActivityForResult(intent, i10);
        m15646k0(intent);
    }

    /* JADX INFO: renamed from: f0 */
    public void mo15641f0() {
    }

    /* JADX INFO: renamed from: h0 */
    public void mo15643h0(C2315b c2315b) {
    }

    /* JADX INFO: renamed from: q0 */
    public void mo15651q0(C15504K0 c15504k0) {
    }
}
