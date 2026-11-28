package com.apple.android.music.commerce.activities;

import D1.v;
import Dh.d;
import Gj.r;
import H.C1151a;
import I3.F;
import Mh.a;
import Nj.C1699g;
import Nj.Y;
import O4.C1813x;
import Xj.b;
import Xj.c;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.CookieManager;
import androidx.fragment.app.C2853a;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.H;
import androidx.lifecycle.K;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.u;
import com.apple.android.music.commerce.events.OpenAppInternalUriEvent;
import com.apple.android.music.commerce.fragments.AbstractC3382p;
import com.apple.android.music.commerce.fragments.C3368b;
import com.apple.android.music.commerce.fragments.InterfaceC3369c;
import com.apple.android.music.common.D0;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.common.activity.ConsumptionOnlyActivity;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.storeapi.model.Error;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.utils.J0;
import com.apple.android.music.utils.K0;
import com.apple.android.music.utils.StoreListener;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Unit;
import p089e.t;
import p202ja.a1;
import p522zh.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class StoreBaseActivity extends p implements InterfaceC3369c {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final /* synthetic */ int f39972n0 = 0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public J0 f39973j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public String f39974k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final K<G7.a> f39975l0 = new K<G7.a>() { // from class: com.apple.android.music.commerce.activities.StoreBaseActivity.1
        @Override // androidx.lifecycle.K
        public void onChanged(G7.a aVar) {
            int i10 = StoreBaseActivity.f39972n0;
            toString();
            Objects.toString(aVar);
            StoreBaseActivity storeBaseActivity = StoreBaseActivity.this;
            storeBaseActivity.toString();
            String str = aVar.f5069c;
            if (!"tag_pipl".equalsIgnoreCase(aVar.f5070d)) {
                if (aVar.f5069c != null) {
                    storeBaseActivity.i0(aVar);
                }
            } else {
                K0 k10 = new K0("pipl_required");
                k10.f51143c = "";
                k10.f51142b = "tag_pipl";
                storeBaseActivity.q0(k10);
            }
        }
    };

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final a f39976m0 = new a();

    /* JADX INFO: compiled from: MusicApp */
    public class a extends t {
        public a() {
            super(true);
        }

        @Override // p089e.t
        public final void b() {
            StoreBaseActivity storeBaseActivity = StoreBaseActivity.this;
            if (storeBaseActivity.M().Q()) {
                int i10 = StoreBaseActivity.f39972n0;
                return;
            }
            boolean zE0 = storeBaseActivity.e0();
            f(zE0);
            int i11 = StoreBaseActivity.f39972n0;
            if (zE0 || storeBaseActivity.isFinishing()) {
                return;
            }
            storeBaseActivity.onBackPressed();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f39978a;

        public b(boolean z10) {
            this.f39978a = z10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Loader loaderC0 = StoreBaseActivity.this.getF49113T0();
            if (loaderC0 != null) {
                if (this.f39978a) {
                    loaderC0.e(true);
                } else {
                    loaderC0.b();
                }
            }
        }
    }

    public final void Z() {
        DialogFragment dialogFragment = (DialogFragment) M().E("StorePageFragment");
        if (dialogFragment != null) {
            ExtensionsKt.w(dialogFragment);
        }
        ComponentCallbacksC2867o componentCallbacksC2867oD = M().D(R.id.dialog_view);
        if (componentCallbacksC2867oD == null || !(componentCallbacksC2867oD instanceof AbstractC3382p) || M().Q()) {
            return;
        }
        componentCallbacksC2867oD.toString();
        H hM = M();
        hM.getClass();
        C2853a c2853a = new C2853a(hM);
        c2853a.m(componentCallbacksC2867oD);
        c2853a.h(false);
    }

    public final void a0(final StoreBaseActivity storeBaseActivity, final p308oi.l lVar) {
        Qb.a.f15781a.getClass();
        if (Qb.a.j()) {
            runOnUiThread(new A3.a(lVar, 3));
        } else {
            C4153i c4153i = C4153i.f51285a;
            v.e().d().awaitBagConfigWithTimeout(E.a.g(this), new p308oi.l() { // from class: com.apple.android.music.commerce.activities.f
                @Override // p308oi.l
                public final Object invoke(Object obj) {
                    BagConfig bagConfig = (BagConfig) obj;
                    int i10 = StoreBaseActivity.f39972n0;
                    StoreBaseActivity storeBaseActivity2 = this.f39994a;
                    if (storeBaseActivity2.isFinishing() || storeBaseActivity2.isDestroyed()) {
                        return Unit.f62964a;
                    }
                    boolean consumptionOnlyMode = bagConfig != null ? bagConfig.getConsumptionOnlyMode() : false;
                    StoreBaseActivity storeBaseActivity3 = storeBaseActivity;
                    if (consumptionOnlyMode) {
                        storeBaseActivity2.startActivity(new Intent(storeBaseActivity3, (Class<?>) ConsumptionOnlyActivity.class));
                    } else if (C4153i.w(storeBaseActivity3)) {
                        BagConfig bagConfigB = C1151a.b();
                        if (!(bagConfigB != null ? bagConfigB.isPanamaEnabledServerSide() : false)) {
                            a1.m();
                        }
                    }
                    lVar.invoke(Boolean.valueOf(consumptionOnlyMode));
                    return Unit.f62964a;
                }
            }, new g(this, lVar));
        }
    }

    public int[] b0() {
        return new int[]{0, 0, 0, 0};
    }

    /* JADX INFO: renamed from: c0 */
    public Loader getF49113T0() {
        return null;
    }

    public final boolean d0() {
        if (M().E("StorePageFragment") == null || !M().E("StorePageFragment").isVisible()) {
            return M().E("AccountCreationFragment") != null && M().E("AccountCreationFragment").isVisible();
        }
        return true;
    }

    public boolean e0() {
        toString();
        return false;
    }

    @Override // android.app.Activity
    public final void finish() {
        j0(null);
        super.finish();
    }

    @Deprecated
    public void g0(Error error) {
        p380s9.c mediaApiSharedPreferences = MediaApiRepositoryHolder.INSTANCE.getMediaApiSharedPreferences$SV_MediaApi_release();
        kotlin.jvm.internal.l.g(mediaApiSharedPreferences, "mediaApiSharedPreferences");
        r.h("MediaApiTokenProviderImpl");
        mediaApiSharedPreferences.b("musicAndroid", "");
        if (isFinishing()) {
            return;
        }
        Qb.a.f15781a.getClass();
        Qb.a.k();
        d0();
        boolean z10 = false;
        R6.b.f("StoreBaseActivity", "Show Login Dialog: Is Account Unlinked? " + Qb.a.k() + " / " + d0(), false);
        if (!d0() && Qb.a.k()) {
            this.f39973j0.getClass();
            a0(this, new e(this, new Intent[]{J0.e(this, "carrierAccountLinking", "upsell", null, null, null)}, 1001, z10));
        } else {
            if (d0()) {
                return;
            }
            C1699g.c(E.a.g(this), null, null, new n(new C1813x(5), null), 3);
        }
    }

    public final void i0(G7.a aVar) {
        aVar.toString();
        final String url = aVar.f5069c;
        if (aVar.f5068b) {
            Intent intent = new Intent(this, (Class<?>) ChromeTabsActivity.class);
            intent.putExtra("original_url", url);
            intent.setFlags(536870912);
            startActivityForResult(intent, 1006);
            o0(false);
            return;
        }
        if (url == null || !url.contains("manageSubscriptions")) {
            o0(true);
            HashMap map = new HashMap();
            map.put("SOAPAction", "ValidateMobile");
            map.put("Content-Type", "text/xml; charset=utf-8");
            kotlin.jvm.internal.l.g(url, "url");
            Mh.m mVarI = new Mh.a(new androidx.car.app.m(url, map)).i(p502yh.a.a());
            Dh.e eVar = new Dh.e() { // from class: com.apple.android.music.commerce.activities.i
                @Override // Dh.e
                public final void accept(Object obj) {
                    p400tb.f fVar = (p400tb.f) obj;
                    int i10 = StoreBaseActivity.f39972n0;
                    StoreBaseActivity storeBaseActivity = this.f40003a;
                    storeBaseActivity.getClass();
                    B b10 = fVar.f76211b;
                    String str = b10.getHeaders().get(AppleHeaderName.ContentType);
                    if (str == null) {
                        str = b10.getHeaders().get("Content-Type");
                    }
                    if (str == null) {
                        str = "";
                    }
                    Request request = fVar.f76210a;
                    String string = request.getUri().toString();
                    Objects.toString(request.getUri());
                    if (str.contains("text/html")) {
                        storeBaseActivity.f39973j0.getClass();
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
                        storeBaseActivity.f39973j0.getClass();
                        storeBaseActivity.r0(string, false, J0.a(b10));
                    } else {
                        boolean zContains = str.contains(AppleHeaderName.ContentTypeTextXml);
                        final String url2 = url;
                        if (zContains) {
                            HashMap map3 = new HashMap();
                            final HashMap map4 = map3.isEmpty() ? null : map3;
                            kotlin.jvm.internal.l.g(url2, "url");
                            final String str2 = "GET";
                            Mh.m mVarI2 = new Mh.a(new p522zh.p() { // from class: kb.G
                                @Override // p522zh.p
                                public final void subscribe(n nVar) {
                                    c cVar = Y.f13596a;
                                    a.C0120a c0120a = (a.C0120a) nVar;
                                    final Nj.J0 j0C = C1699g.c(Nj.H.a(b.f26480b), null, null, new I(str2, url2, map4, c0120a, null), 3);
                                    c0120a.b(new d() { // from class: kb.H
                                        @Override // Dh.d
                                        public final void cancel() {
                                            j0C.a(null);
                                        }
                                    });
                                }
                            }).i(p502yh.a.a());
                            m mVar = new m(storeBaseActivity, url2);
                            D0 d10 = new D0();
                            d10.f40435a = new F(storeBaseActivity, 5);
                            mVarI2.j(mVar, d10.a());
                        } else if (str.contains(AppleHeaderName.ContentTypeApplicationJson)) {
                            String strBodyAsString = b10.bodyAsString();
                            if (strBodyAsString == null || strBodyAsString.isEmpty()) {
                                p248lh.b.b().f(new OpenAppInternalUriEvent(Uri.parse(url2)));
                                storeBaseActivity.finish();
                            } else {
                                SingleLiveEventObservable<G7.a> singleLiveEventObservable = StoreListener.f51171a;
                                G7.a.C0056a c0056a = new G7.a.C0056a(url2, strBodyAsString);
                                SingleLiveEventObservable<G7.a.C0056a> singleLiveEventObservable2 = StoreListener.f51175e;
                                if (singleLiveEventObservable2 != null) {
                                    singleLiveEventObservable2.hasActiveObservers();
                                }
                                c0056a.toString();
                                if (singleLiveEventObservable2 != null) {
                                    singleLiveEventObservable2.postEvent(c0056a);
                                }
                            }
                        } else {
                            storeBaseActivity.o0(false);
                        }
                    }
                    storeBaseActivity.o0(false);
                }
            };
            D0 d10 = new D0();
            d10.f40435a = new Od.k(this, aVar, url, 2);
            mVarI.j(eVar, d10.a());
        }
    }

    public final void j0(Intent intent) {
        int intExtra;
        int intExtra2;
        if (intent == null) {
            intent = getIntent();
        }
        if (intent.hasExtra("finishEnterTransition") && intent.hasExtra("finishExitTransition")) {
            intExtra = intent.getIntExtra("finishEnterTransition", 0);
            intExtra2 = intent.getIntExtra("finishExitTransition", 0);
        } else {
            intExtra = b0()[2];
            intExtra2 = b0()[3];
        }
        if (intExtra < 0 || intExtra2 < 0) {
            return;
        }
        overridePendingTransition(intExtra, intExtra2);
    }

    public final void k0(Intent intent) {
        int intExtra;
        int intExtra2;
        if (intent.hasExtra("startEnterTransition") && intent.hasExtra("startExitTransition")) {
            intExtra = intent.getIntExtra("startEnterTransition", 0);
            intExtra2 = intent.getIntExtra("startExitTransition", 0);
        } else if (intent.getAction() != null) {
            intExtra = -1;
            intExtra2 = -1;
        } else {
            intExtra = b0()[0];
            intExtra2 = b0()[1];
        }
        if (intExtra < 0 || intExtra2 < 0) {
            return;
        }
        overridePendingTransition(intExtra, intExtra2);
    }

    public void l0(C3368b.c cVar) {
        if (isFinishing()) {
            return;
        }
        cVar.a().show(M(), "b");
    }

    public final void n0(String str, ArrayList arrayList, String str2) {
        C3368b.c cVar = new C3368b.c();
        cVar.f40223a = str;
        cVar.f40224b = str2;
        cVar.f40225c = arrayList;
        cVar.f40226d = true;
        l0(cVar);
    }

    public final void o0(boolean z10) {
        runOnUiThread(new b(z10));
    }

    @Override // androidx.fragment.app.ActivityC2871t, p089e.i, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        if (intent != null && intent.hasExtra("key_terms_result")) {
            intent.getStringExtra("key_terms_result_details");
            super.onActivityResult(i10, i11, intent);
        } else if (i10 == 1003 && i11 == -1) {
            o0(false);
        } else if (intent != null && intent.getBooleanExtra("navigate_to_home", false)) {
            Intent intent2 = new Intent(getBaseContext(), (Class<?>) MainActivity.class);
            Bundle bundle = new Bundle();
            bundle.putInt("intent_destination_id", R.id.top_level_home_page);
            intent2.putExtras(bundle);
            startActivity(intent2);
        }
        super.onActivityResult(i10, i11, intent);
    }

    @Override // com.apple.android.music.commerce.activities.p, androidx.fragment.app.ActivityC2871t, p089e.i, p215k2.f, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f39973j0 = new J0();
        m0().a(this, this.f39976m0);
    }

    @Override // p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public void onStart() {
        super.onStart();
        StoreListener.f51171a.observe(this, this.f39975l0);
        StoreListener.f51173c.observe(this, new j(this, 0));
        StoreListener.f51177g.observe(this, new K() { // from class: com.apple.android.music.commerce.activities.k
            @Override // androidx.lifecycle.K
            public final void onChanged(Object obj) {
                StoreListener.c cVar = (StoreListener.c) obj;
                int i10 = StoreBaseActivity.f39972n0;
                StoreBaseActivity storeBaseActivity = this.f40007a;
                Objects.toString(cVar);
                storeBaseActivity.toString();
                boolean z10 = cVar.f51184b;
                R6.b.f("StoreBaseActivity", "onChanged: showLoginDialog getStartSignInEventLiveData: " + cVar + ", this = " + storeBaseActivity + ", " + cVar.f51184b, false);
                if (cVar.f51184b) {
                    return;
                }
                cVar.f51184b = true;
                storeBaseActivity.p0(cVar.f51183a);
            }
        });
        StoreListener.f51172b.observe(this, new l(this, 0));
        StoreListener.f51178h.observe(this, new u(this, 1));
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0045  */
    @Override // p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public void onStop() {
        String str;
        if (M() == null || M().H() <= 0) {
            str = null;
        } else {
            C2853a c2853a = M().f30884d.get(M().H() - 1);
            if (c2853a != null) {
                str = c2853a.getName() + ", " + c2853a.getId();
            } else {
                str = null;
            }
        }
        try {
            super.onStop();
        } catch (IllegalStateException unused) {
            p080dc.c.d("IllegalStateEx_OnStop", str + ": " + this, false);
        }
        StoreListener.a(this);
    }

    public final void p0(Bundle bundle) {
        if (isFinishing()) {
            return;
        }
        Qb.a.f15781a.getClass();
        Qb.a.k();
        g7.b.a dialogContext = g7.b.a.ORGANIC;
        if (Qb.a.k()) {
            dialogContext = g7.b.a.CARRIER;
        }
        kotlin.jvm.internal.l.g(dialogContext, "dialogContext");
        toString();
        C1699g.c(E.a.g(this), null, null, new o(dialogContext, bundle, null), 3);
    }

    public final void r0(String str, boolean z10, HashMap<String, String> map) {
        SingleLiveEventObservable<G7.a.b> singleLiveEventObservable = StoreListener.f51174d;
        singleLiveEventObservable.hasActiveObservers();
        if (singleLiveEventObservable.hasActiveObservers()) {
            G7.a.b bVar = new G7.a.b();
            bVar.f5073a = str;
            bVar.f5074b = map;
            singleLiveEventObservable.hasActiveObservers();
            singleLiveEventObservable.postEvent(bVar);
            return;
        }
        o0(false);
        if (M().Q()) {
            return;
        }
        R6.b.f("StoreBaseActivity", "startActivityForHtmlContent: storepage with url " + str, false);
        Bundle bundle = new Bundle();
        bundle.putString("url", str);
        if (z10) {
            bundle.putBoolean("head_error", true);
        }
        bundle.putInt("fragment_requestcode", 1003);
        M9.p.b(this, R.id.store_page_fragment_dialog, bundle);
    }

    public final void s0(Intent intent, int i10) {
        a0(this, new e(this, new Intent[]{intent}, i10, true));
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public final void startActivity(Intent intent) {
        super.startActivity(intent);
        k0(intent);
    }

    @Override // p089e.i, android.app.Activity
    public void startActivityForResult(Intent intent, int i10) {
        super.startActivityForResult(intent, i10);
        k0(intent);
    }

    public void f0() {
    }

    public void h0(I7.b bVar) {
    }

    public void q0(K0 k10) {
    }
}
