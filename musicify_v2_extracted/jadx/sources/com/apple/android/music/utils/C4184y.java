package com.apple.android.music.utils;

import I.C1275y0;
import I3.C1300v;
import I3.C1301w;
import I3.C1304z;
import J4.R2;
import K.C1570y0;
import Sb.RunnableC2207h5;
import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.telephony.TelephonyManager;
import androidx.fragment.app.ComponentCallbacksC2867o;
import com.apple.android.music.commerce.WebViewModel;
import com.apple.android.music.commerce.fragments.StorePageFragment;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus;
import com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus;
import com.apple.android.music.storeapi.model.responses.carrier.HeaderEnrichmentResponse;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Unit;
import org.json.JSONException;
import org.json.JSONObject;
import p202ja.C5107c;
import p206je.C5157d;
import p206je.C5158e;
import p206je.C5159f;
import p242la.C5335f0;
import p245le.AbstractC5411p;

/* JADX INFO: renamed from: com.apple.android.music.utils.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4184y {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static boolean f51462s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ComponentCallbacksC2867o f51463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WebViewModel.b.a f51464b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public WebViewModel.b.C0474b f51465c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f51466d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CarrierStatus f51467e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Handler f51468f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f51469g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f51470h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f51471i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ConnectivityManager f51472j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f51473k;
    public b l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final e f51474m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f51475n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f51476o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f51477p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f51478q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final A f51479r;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.apple.android.music.utils.y$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a FUSE_HEADER_ENRICHMENT;
        public static final a FUSE_HEADER_ENRICHMENT_RESPONSE;

        static {
            a aVar = new a("FUSE_HEADER_ENRICHMENT_RESPONSE", 0);
            FUSE_HEADER_ENRICHMENT_RESPONSE = aVar;
            a aVar2 = new a("FUSE_HEADER_ENRICHMENT", 1);
            FUSE_HEADER_ENRICHMENT = aVar2;
            a[] aVarArr = {aVar, aVar2};
            $VALUES = aVarArr;
            $ENTRIES = C4609h0.e(aVarArr);
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.y$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WebViewModel.b.C0474b f51480a;

        public b(WebViewModel.b.C0474b c0474b) {
            this.f51480a = c0474b;
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            kotlin.jvm.internal.l.g(context, "context");
            kotlin.jvm.internal.l.g(intent, "intent");
            if ("com.google.android.gms.auth.api.phone.SMS_RETRIEVED".equals(intent.getAction())) {
                Bundle extras = intent.getExtras();
                kotlin.jvm.internal.l.d(extras);
                Status status = (Status) extras.get("com.google.android.gms.auth.api.phone.EXTRA_STATUS");
                kotlin.jvm.internal.l.d(status);
                if (status.f52827a != 0) {
                    return;
                }
                String str = (String) extras.get("com.google.android.gms.auth.api.phone.EXTRA_SMS_MESSAGE");
                WebViewModel.b.C0474b c0474b = this.f51480a;
                if (str == null || str.length() == 0) {
                    if (c0474b != null) {
                        c0474b.b(null);
                    }
                } else {
                    Matcher matcher = Pattern.compile("(\\d+)").matcher(str);
                    matcher.find();
                    String strGroup = matcher.group(1);
                    if (c0474b != null) {
                        c0474b.b(strGroup);
                    }
                }
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.apple.android.music.utils.y$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ c[] $VALUES;
        public static final c STATUS_CANCEL;
        public static final c STATUS_DISABLED;
        public static final c STATUS_ELIGIBLE;
        public static final c STATUS_NEEDS_CARRIER_VERIFICATION;
        public static final c STATUS_NEEDS_MANUAL_VERIFICATION;
        public static final c STATUS_UNKNOWN;
        public static final c STATUS_UNLINKED;

        static {
            c cVar = new c("STATUS_NEEDS_MANUAL_VERIFICATION", 0);
            STATUS_NEEDS_MANUAL_VERIFICATION = cVar;
            c cVar2 = new c("STATUS_NEEDS_CARRIER_VERIFICATION", 1);
            STATUS_NEEDS_CARRIER_VERIFICATION = cVar2;
            c cVar3 = new c("STATUS_UNLINKED", 2);
            STATUS_UNLINKED = cVar3;
            c cVar4 = new c("STATUS_ELIGIBLE", 3);
            STATUS_ELIGIBLE = cVar4;
            c cVar5 = new c("STATUS_DISABLED", 4);
            STATUS_DISABLED = cVar5;
            c cVar6 = new c("STATUS_UNKNOWN", 5);
            STATUS_UNKNOWN = cVar6;
            c cVar7 = new c("STATUS_CANCEL", 6);
            STATUS_CANCEL = cVar7;
            c[] cVarArr = {cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7};
            $VALUES = cVarArr;
            $ENTRIES = C4609h0.e(cVarArr);
        }

        public c() {
            throw null;
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.y$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {
        public static String a(Context context) {
            b(context);
            if (b(context).getSimOperator() == null) {
                return null;
            }
            String simOperator = b(context).getSimOperator();
            kotlin.jvm.internal.l.f(simOperator, "getSimOperator(...)");
            if (simOperator.length() == 0) {
                return null;
            }
            b(context).getSimOperator();
            b(context).getNetworkOperator();
            return b(context).getSimOperator();
        }

        public static TelephonyManager b(Context context) {
            kotlin.jvm.internal.l.d(context);
            Object systemService = context.getSystemService("phone");
            kotlin.jvm.internal.l.e(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
            return (TelephonyManager) systemService;
        }

        public static boolean c() {
            CarrierStatus carrierStatusC = p202ja.a1.c();
            return carrierStatusC == CarrierStatus.LAUNCHED || carrierStatusC == CarrierStatus.IN_PILOT;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.y$e */
    /* JADX INFO: compiled from: MusicApp */
    public final class e extends ConnectivityManager.NetworkCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f51481a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f51482b;

        public e() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onAvailable(Network network) {
            kotlin.jvm.internal.l.g(network, "network");
            C4184y c4184y = C4184y.this;
            if (c4184y.f51475n) {
                return;
            }
            c4184y.f51475n = true;
            network.toString();
            Handler handler = c4184y.f51468f;
            handler.removeCallbacks(c4184y.f51479r);
            handler.postDelayed(new D(c4184y, this.f51481a, network), this.f51482b);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            kotlin.jvm.internal.l.g(network, "network");
            kotlin.jvm.internal.l.g(networkCapabilities, "networkCapabilities");
            super.onCapabilitiesChanged(network, networkCapabilities);
            networkCapabilities.toString();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onLost(Network network) {
            kotlin.jvm.internal.l.g(network, "network");
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onUnavailable() {
            C4184y c4184y = C4184y.this;
            c4184y.f51477p = BR.sidePadding;
            c4184y.c();
            c4184y.f51468f.removeCallbacksAndMessages(null);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.y$f */
    /* JADX INFO: compiled from: MusicApp */
    public final class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            C4184y c4184y = C4184y.this;
            try {
                Context context = c4184y.f51466d;
                kotlin.jvm.internal.l.d(context);
                Fe.a aVar = new Fe.a(context, null, Yd.a.l, ke.a.d.f62857G, ke.f.a.f62878c);
                AbstractC5411p.a aVarA = AbstractC5411p.a();
                aVarA.f64446a = new p221k8.V(aVar);
                aVarA.f64448c = new C5157d[]{Fe.b.f4398a};
                aVarA.f64449d = 1567;
                Ve.F fD = aVar.d(1, aVarA.a());
                kotlin.jvm.internal.l.f(fD, "startSmsRetriever(...)");
                fD.f(new C1304z(new C1570y0(4)));
                fD.e(Ve.m.f24188a, new R2(c4184y));
            } catch (Exception unused) {
                WebViewModel.b.C0474b c0474b = c4184y.f51465c;
                if (c0474b != null) {
                    c0474b.b(null);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.y$g */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f51485a;

        static {
            int[] iArr = new int[CarrierBundleStatus.values().length];
            try {
                iArr[CarrierBundleStatus.CONFIRMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CarrierBundleStatus.DENIED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CarrierBundleStatus.FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CarrierBundleStatus.HEADER_ENRICHEMENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CarrierBundleStatus.MANUAL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[CarrierBundleStatus.REPEAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f51485a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.y$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class h<T> implements Dh.e {
        public h() {
        }

        @Override // Dh.e
        public final void accept(Object obj) {
            HeaderEnrichmentResponse result = (HeaderEnrichmentResponse) obj;
            kotlin.jvm.internal.l.g(result, "result");
            C4184y.a(C4184y.this, result, a.FUSE_HEADER_ENRICHMENT_RESPONSE);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.y$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class i<T> implements Dh.e {
        public i() {
        }

        @Override // Dh.e
        public final void accept(Object obj) {
            HeaderEnrichmentResponse result = (HeaderEnrichmentResponse) obj;
            kotlin.jvm.internal.l.g(result, "result");
            C4184y.a(C4184y.this, result, a.FUSE_HEADER_ENRICHMENT);
        }
    }

    public C4184y(ComponentCallbacksC2867o componentCallbacksC2867o, WebViewModel.b.a aVar, WebViewModel.b.C0474b c0474b) {
        this.f51463a = componentCallbacksC2867o;
        this.f51464b = aVar;
        this.f51465c = c0474b;
        this.f51466d = componentCallbacksC2867o != null ? componentCallbacksC2867o.requireContext() : null;
        this.f51468f = new Handler(Looper.getMainLooper());
        this.f51474m = new e();
        this.f51479r = new A(this);
    }

    public static final void a(C4184y c4184y, HeaderEnrichmentResponse headerEnrichmentResponse, a aVar) {
        WebViewModel.b.C0474b c0474b;
        c4184y.getClass();
        if (headerEnrichmentResponse == null || headerEnrichmentResponse.getFuseCarrierBundleStatus() == null) {
            kotlin.jvm.internal.l.d(headerEnrichmentResponse);
            if (headerEnrichmentResponse.getErrorMessageKey() == null || !kotlin.jvm.internal.l.c(headerEnrichmentResponse.getErrorMessageKey(), "MZCommerce.FuseSmsSendingFailed")) {
                c4184y.d(c.STATUS_UNKNOWN);
                return;
            } else {
                c4184y.g();
                c4184y.d(c.STATUS_NEEDS_MANUAL_VERIFICATION);
                return;
            }
        }
        Objects.toString(headerEnrichmentResponse.getFuseCarrierBundleStatus());
        if (headerEnrichmentResponse.getFuseHeaderEnrichmentSessionId() != null) {
            c4184y.f51470h = headerEnrichmentResponse.getFuseHeaderEnrichmentSessionId();
        }
        c4184y.f51473k = headerEnrichmentResponse.isFamily();
        String msisdn = headerEnrichmentResponse.getMsisdn();
        c4184y.f51476o = msisdn;
        if (msisdn != null && msisdn.length() != 0 && (c0474b = c4184y.f51465c) != null) {
            c0474b.a(c4184y.f51476o);
        }
        int errorCode = headerEnrichmentResponse.getErrorCode();
        String strValueOf = errorCode != 0 ? String.valueOf(errorCode) : "";
        CarrierBundleStatus fuseCarrierBundleStatus = headerEnrichmentResponse.getFuseCarrierBundleStatus();
        int i10 = fuseCarrierBundleStatus == null ? -1 : g.f51485a[fuseCarrierBundleStatus.ordinal()];
        Handler handler = c4184y.f51468f;
        Context context = c4184y.f51466d;
        switch (i10) {
            case 1:
                c4184y.d(c.STATUS_UNLINKED);
                break;
            case 2:
                String fuseCarrierSubscribeUrl = headerEnrichmentResponse.getFuseCarrierSubscribeUrl();
                c state = c.STATUS_DISABLED;
                kotlin.jvm.internal.l.g(state, "state");
                state.toString();
                WebViewModel.b.a aVar2 = c4184y.f51464b;
                Objects.toString(aVar2);
                aVar2.a(state, c4184y.f51470h, c4184y.f51473k, strValueOf, fuseCarrierSubscribeUrl);
                break;
            case 3:
                if (c4184y.f51467e != CarrierStatus.LAUNCHED) {
                    c4184y.e(c.STATUS_DISABLED, strValueOf);
                } else {
                    c4184y.e(c.STATUS_UNKNOWN, strValueOf);
                }
                break;
            case 4:
                c4184y.f51475n = false;
                String fuseHeaderEnrichmentUrl = headerEnrichmentResponse.getFuseHeaderEnrichmentUrl();
                c4184y.f51478q = headerEnrichmentResponse.getFuseHeaderEnrichmentMessage();
                c4184y.f51470h = headerEnrichmentResponse.getFuseHeaderEnrichmentSessionId();
                if (fuseHeaderEnrichmentUrl != null) {
                    kotlin.jvm.internal.l.d(context);
                    Object systemService = context.getSystemService("phone");
                    kotlin.jvm.internal.l.e(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
                    int simState = ((TelephonyManager) systemService).getSimState();
                    Object systemService2 = context.getSystemService("connectivity");
                    kotlin.jvm.internal.l.e(systemService2, "null cannot be cast to non-null type android.net.ConnectivityManager");
                    NetworkInfo networkInfo = ((ConnectivityManager) systemService2).getNetworkInfo(0);
                    Objects.toString(networkInfo);
                    if (simState == 5 && networkInfo != null && networkInfo.isAvailable()) {
                        Object systemService3 = context.getSystemService("connectivity");
                        kotlin.jvm.internal.l.e(systemService3, "null cannot be cast to non-null type android.net.ConnectivityManager");
                        NetworkInfo networkInfo2 = ((ConnectivityManager) systemService3).getNetworkInfo(1);
                        Objects.toString(networkInfo2);
                        if (networkInfo2 != null && networkInfo2.isConnectedOrConnecting()) {
                            int waitTime = headerEnrichmentResponse.getWaitTime();
                            Context applicationContext = context.getApplicationContext();
                            Object systemService4 = applicationContext != null ? applicationContext.getSystemService("connectivity") : null;
                            c4184y.f51472j = systemService4 instanceof ConnectivityManager ? (ConnectivityManager) systemService4 : null;
                            NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addCapability(12).addCapability(13).addTransportType(0).build();
                            e eVar = c4184y.f51474m;
                            eVar.f51481a = fuseHeaderEnrichmentUrl;
                            eVar.f51482b = waitTime;
                            ConnectivityManager connectivityManager = c4184y.f51472j;
                            if (connectivityManager != null) {
                                connectivityManager.requestNetwork(networkRequestBuild, eVar, handler, 4000);
                            }
                        } else {
                            Object systemService5 = context.getSystemService("connectivity");
                            kotlin.jvm.internal.l.e(systemService5, "null cannot be cast to non-null type android.net.ConnectivityManager");
                            NetworkInfo networkInfo3 = ((ConnectivityManager) systemService5).getNetworkInfo(0);
                            Objects.toString(networkInfo3);
                            if (networkInfo3 != null) {
                                networkInfo3.isConnectedOrConnecting();
                            }
                            if (networkInfo3 != null && networkInfo3.isConnectedOrConnecting()) {
                                handler.postDelayed(new D(c4184y, fuseHeaderEnrichmentUrl, null), headerEnrichmentResponse.getWaitTime());
                            } else {
                                c4184y.f51477p = BR.sidePadding;
                                c4184y.c();
                            }
                        }
                    } else {
                        c4184y.f51477p = BR.sidePadding;
                        c4184y.c();
                    }
                }
                break;
            case 5:
                WebViewModel.b.C0474b c0474b2 = c4184y.f51465c;
                if (c0474b2 != null) {
                    c0474b2.f39910a.postJs("javascript:Android.carrierPhoneNumberRequestStarted();");
                    C5158e c5158e = C5158e.f61153d;
                    kotlin.jvm.internal.l.d(context);
                    if (c5158e.b(context, C5159f.f61154a) == 0) {
                        ComponentCallbacksC2867o componentCallbacksC2867o = c4184y.f51463a;
                        StorePageFragment storePageFragment = componentCallbacksC2867o instanceof StorePageFragment ? (StorePageFragment) componentCallbacksC2867o : null;
                        p152h.c<p152h.j> cVar = storePageFragment != null ? storePageFragment.f40135H : null;
                        Xd.c cVar2 = new Xd.c(0);
                        Ee.l lVar = new Ee.l(context, new Xd.s());
                        AbstractC5411p.a aVarA = AbstractC5411p.a();
                        aVarA.f64448c = new C5157d[]{Ee.n.f3381c};
                        aVarA.f64446a = new Ee.e(lVar, cVar2);
                        aVarA.f64449d = 1653;
                        Ve.F fD = lVar.d(0, aVarA.a());
                        C1300v c1300v = new C1300v(new C1275y0(cVar, 3, c4184y), 9);
                        fD.getClass();
                        Ve.E e10 = Ve.m.f24188a;
                        fD.g(e10, c1300v);
                        fD.e(e10, new C1301w(c4184y, 4));
                    } else {
                        WebViewModel.b.C0474b c0474b3 = c4184y.f51465c;
                        if (c0474b3 != null) {
                            c0474b3.a(null);
                        }
                    }
                }
                c4184y.d(c.STATUS_NEEDS_MANUAL_VERIFICATION);
                break;
            case 6:
                handler.postDelayed(new B(c4184y, aVar), headerEnrichmentResponse.getWaitTime());
                break;
            default:
                Objects.toString(headerEnrichmentResponse.getFuseCarrierBundleStatus());
                break;
        }
    }

    public final void b() {
        Context context = this.f51466d;
        kotlin.jvm.internal.l.d(context);
        Object systemService = context.getSystemService("phone");
        kotlin.jvm.internal.l.e(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        String simOperator = ((TelephonyManager) systemService).getSimOperator();
        if (simOperator == null || simOperator.length() == 0) {
            d(c.STATUS_CANCEL);
        } else {
            f();
        }
    }

    @SuppressLint({"CheckResult"})
    public final void c() {
        try {
            ConnectivityManager connectivityManager = this.f51472j;
            if (connectivityManager != null) {
                connectivityManager.unregisterNetworkCallback(this.f51474m);
                this.f51468f.removeCallbacksAndMessages(null);
            }
        } catch (Exception unused) {
        }
        new Thread(new RunnableC2207h5(this, 3)).start();
    }

    public final void d(c state) {
        kotlin.jvm.internal.l.g(state, "state");
        state.toString();
        WebViewModel.b.a aVar = this.f51464b;
        Objects.toString(aVar);
        aVar.a(state, this.f51470h, this.f51473k, "", null);
    }

    public final void e(c state, String str) {
        kotlin.jvm.internal.l.g(state, "state");
        state.toString();
        WebViewModel.b.a aVar = this.f51464b;
        Objects.toString(aVar);
        aVar.a(state, this.f51470h, this.f51473k, str, null);
    }

    @SuppressLint({"CheckResult"})
    public final void f() {
        String strSubstring;
        String str;
        WebViewModel.b.C0474b c0474b = this.f51465c;
        if (c0474b != null) {
            c0474b.f39910a.postJs("javascript:Android.carrierHeaderEnrichmentStart();");
        }
        Context context = this.f51466d;
        String strSubstring2 = null;
        if (d.a(context) != null) {
            String strA = d.a(context);
            kotlin.jvm.internal.l.d(strA);
            strSubstring = strA.substring(0, 3);
            kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
        } else {
            strSubstring = null;
        }
        Context context2 = this.f51466d;
        if (d.a(context2) != null) {
            String strA2 = d.a(context2);
            kotlin.jvm.internal.l.d(strA2);
            strSubstring2 = strA2.substring(3);
            kotlin.jvm.internal.l.f(strSubstring2, "substring(...)");
        }
        if (strSubstring == null || strSubstring2 == null) {
            d(c.STATUS_UNKNOWN);
            return;
        }
        if (this.f51467e == null) {
            this.f51467e = p202ja.a1.c();
        }
        String strA3 = C5335f0.z().a().a();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("MCC", strSubstring);
            jSONObject.put("MNC", strSubstring2);
            jSONObject.put("guid", strA3);
            if (this.f51469g) {
                jSONObject.put("deepLink", "true");
            }
            String str2 = C5107c.f60727W;
            if (str2 == null) {
                synchronized (C5107c.f60731a) {
                    str = C5107c.f60727W;
                    if (str == null) {
                        str = (String) C5107c.f().d(C5107c.f60753p, "");
                        C5107c.f60727W = str;
                    }
                }
                str2 = str;
            }
            if (str2.length() > 0) {
                jSONObject.put("highConfidence", "true");
            }
            String string = jSONObject.toString();
            kotlin.jvm.internal.l.f(string, "toString(...)");
            Mh.a aVar = new Mh.a(new H7.d(string));
            i iVar = new i();
            com.apple.android.music.common.D0 d10 = new com.apple.android.music.common.D0();
            d10.f40435a = new G8.t(this, 6);
            aVar.j(iVar, d10.a());
        } catch (JSONException unused) {
            d(c.STATUS_UNKNOWN);
        }
    }

    public final void g() {
        Context context = this.f51466d;
        if (context == null) {
            WebViewModel.b.C0474b c0474b = this.f51465c;
            if (c0474b != null) {
                c0474b.b(null);
                return;
            }
            return;
        }
        IntentFilter intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
        intentFilter.addAction("com.google.android.gms.auth.api.phone.SMS_RETRIEVED");
        b bVar = this.l;
        if (bVar == null) {
            this.l = new b(this.f51465c);
        } else {
            try {
                context.unregisterReceiver(bVar);
                Unit unit = Unit.f62964a;
            } catch (IllegalArgumentException unused) {
            }
        }
        p235l2.a.c(context, this.l, intentFilter, null, 4);
        WebViewModel.b.C0474b c0474b2 = this.f51465c;
        if (c0474b2 != null) {
            c0474b2.f39910a.postJs("javascript:Android.carrierSMSListenerStarted();");
        }
        new Thread(new f()).start();
    }
}
