package com.apple.android.music.utils;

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
import androidx.fragment.app.ComponentCallbacksC9028o;
import com.apple.android.music.commerce.WebViewModel;
import com.apple.android.music.commerce.fragments.StorePageFragment;
import com.apple.android.music.common.C11497D0;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus;
import com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus;
import com.apple.android.music.storeapi.model.responses.carrier.HeaderEnrichmentResponse;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import je.C19514d;
import je.C19515e;
import je.C19516f;
import ke.AbstractC19925f;
import ke.C19920a;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import org.json.JSONException;
import org.json.JSONObject;
import p083Dh.InterfaceC0873e;
import p102Ee.C1073e;
import p102Ee.C1080l;
import p102Ee.C1082n;
import p123Fe.C1418a;
import p123Fe.C1419b;
import p138G8.C1599t;
import p158H7.C1907d;
import p170I.C2165y0;
import p174I3.C2248v;
import p174I3.C2250w;
import p174I3.C2256z;
import p196J4.C2626R2;
import p212K.C3065y0;
import p270Mh.C3747a;
import p389Sb.RunnableC6065h5;
import p452Ve.C7190F;
import p452Ve.C7203m;
import p452Ve.ExecutorC7189E;
import p490Xd.C7810c;
import p490Xd.C7826s;
import p510Yd.AbstractC7981a;
import p661h.AbstractC18834c;
import p661h.C18841j;
import p679hi.InterfaceC18961a;
import p712ja.C19418a1;
import p712ja.C19422c;
import p731k8.C19754V;
import p742l2.C20117a;
import p750le.AbstractC20376p;

/* JADX INFO: renamed from: com.apple.android.music.utils.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15597y {

    /* JADX INFO: renamed from: s */
    public static boolean f52845s;

    /* JADX INFO: renamed from: a */
    public final ComponentCallbacksC9028o f52846a;

    /* JADX INFO: renamed from: b */
    public final WebViewModel.C11241b.a f52847b;

    /* JADX INFO: renamed from: c */
    public WebViewModel.C11241b.b f52848c;

    /* JADX INFO: renamed from: d */
    public final Context f52849d;

    /* JADX INFO: renamed from: e */
    public CarrierStatus f52850e;

    /* JADX INFO: renamed from: f */
    public final Handler f52851f;

    /* JADX INFO: renamed from: g */
    public boolean f52852g;

    /* JADX INFO: renamed from: h */
    public String f52853h;

    /* JADX INFO: renamed from: i */
    public int f52854i;

    /* JADX INFO: renamed from: j */
    public ConnectivityManager f52855j;

    /* JADX INFO: renamed from: k */
    public boolean f52856k;

    /* JADX INFO: renamed from: l */
    public b f52857l;

    /* JADX INFO: renamed from: m */
    public final e f52858m;

    /* JADX INFO: renamed from: n */
    public boolean f52859n;

    /* JADX INFO: renamed from: o */
    public String f52860o;

    /* JADX INFO: renamed from: p */
    public int f52861p;

    /* JADX INFO: renamed from: q */
    public String f52862q;

    /* JADX INFO: renamed from: r */
    public final RunnableC15480A f52863r;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.apple.android.music.utils.y$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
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
            $ENTRIES = C17167h0.m21477e(aVarArr);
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

        /* JADX INFO: renamed from: a */
        public final WebViewModel.C11241b.b f52864a;

        public b(WebViewModel.C11241b.b bVar) {
            this.f52864a = bVar;
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            C19981l.m26525g(context, "context");
            C19981l.m26525g(intent, "intent");
            if ("com.google.android.gms.auth.api.phone.SMS_RETRIEVED".equals(intent.getAction())) {
                Bundle extras = intent.getExtras();
                C19981l.m26522d(extras);
                Status status = (Status) extras.get("com.google.android.gms.auth.api.phone.EXTRA_STATUS");
                C19981l.m26522d(status);
                if (status.f54261a != 0) {
                    return;
                }
                String str = (String) extras.get("com.google.android.gms.auth.api.phone.EXTRA_SMS_MESSAGE");
                WebViewModel.C11241b.b bVar = this.f52864a;
                if (str == null || str.length() == 0) {
                    if (bVar != null) {
                        bVar.m15629b(null);
                    }
                } else {
                    Matcher matcher = Pattern.compile("(\\d+)").matcher(str);
                    matcher.find();
                    String strGroup = matcher.group(1);
                    if (bVar != null) {
                        bVar.m15629b(strGroup);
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
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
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
            $ENTRIES = C17167h0.m21477e(cVarArr);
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
        /* JADX INFO: renamed from: a */
        public static String m19494a(Context context) {
            m19495b(context);
            if (m19495b(context).getSimOperator() == null) {
                return null;
            }
            String simOperator = m19495b(context).getSimOperator();
            C19981l.m26524f(simOperator, "getSimOperator(...)");
            if (simOperator.length() == 0) {
                return null;
            }
            m19495b(context).getSimOperator();
            m19495b(context).getNetworkOperator();
            return m19495b(context).getSimOperator();
        }

        /* JADX INFO: renamed from: b */
        public static TelephonyManager m19495b(Context context) {
            C19981l.m26522d(context);
            Object systemService = context.getSystemService("phone");
            C19981l.m26523e(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
            return (TelephonyManager) systemService;
        }

        /* JADX INFO: renamed from: c */
        public static boolean m19496c() {
            CarrierStatus carrierStatusM25762c = C19418a1.m25762c();
            return carrierStatusM25762c == CarrierStatus.LAUNCHED || carrierStatusM25762c == CarrierStatus.IN_PILOT;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.y$e */
    /* JADX INFO: compiled from: MusicApp */
    public final class e extends ConnectivityManager.NetworkCallback {

        /* JADX INFO: renamed from: a */
        public String f52865a;

        /* JADX INFO: renamed from: b */
        public int f52866b;

        public e() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onAvailable(Network network) {
            C19981l.m26525g(network, "network");
            C15597y c15597y = C15597y.this;
            if (c15597y.f52859n) {
                return;
            }
            c15597y.f52859n = true;
            network.toString();
            Handler handler = c15597y.f52851f;
            handler.removeCallbacks(c15597y.f52863r);
            handler.postDelayed(new RunnableC15486D(c15597y, this.f52865a, network), this.f52866b);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            C19981l.m26525g(network, "network");
            C19981l.m26525g(networkCapabilities, "networkCapabilities");
            super.onCapabilitiesChanged(network, networkCapabilities);
            networkCapabilities.toString();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onLost(Network network) {
            C19981l.m26525g(network, "network");
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onUnavailable() {
            C15597y c15597y = C15597y.this;
            c15597y.f52861p = C13449BR.sidePadding;
            c15597y.m19489c();
            c15597y.f52851f.removeCallbacksAndMessages(null);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.y$f */
    /* JADX INFO: compiled from: MusicApp */
    public final class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            C15597y c15597y = C15597y.this;
            try {
                Context context = c15597y.f52849d;
                C19981l.m26522d(context);
                C1418a c1418a = new C1418a(context, null, AbstractC7981a.f27312l, C19920a.d.f64473G, AbstractC19925f.a.f64494c);
                AbstractC20376p.a aVarM26842a = AbstractC20376p.m26842a();
                aVarM26842a.f66090a = new C19754V(c1418a);
                aVarM26842a.f66092c = new C19514d[]{C1419b.f4418a};
                aVarM26842a.f66093d = 1567;
                C7190F c7190fM26404d = c1418a.m26404d(1, aVarM26842a.m26843a());
                C19981l.m26524f(c7190fM26404d, "startSmsRetriever(...)");
                c7190fM26404d.mo9666f(new C2256z(new C3065y0(4)));
                c7190fM26404d.mo9665e(C7203m.f24507a, new C2626R2(c15597y));
            } catch (Exception unused) {
                WebViewModel.C11241b.b bVar = c15597y.f52848c;
                if (bVar != null) {
                    bVar.m15629b(null);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.y$g */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class g {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f52869a;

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
            f52869a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.y$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class h<T> implements InterfaceC0873e {
        public h() {
        }

        @Override // p083Dh.InterfaceC0873e
        public final void accept(Object obj) {
            HeaderEnrichmentResponse result = (HeaderEnrichmentResponse) obj;
            C19981l.m26525g(result, "result");
            C15597y.m19487a(C15597y.this, result, a.FUSE_HEADER_ENRICHMENT_RESPONSE);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.y$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class i<T> implements InterfaceC0873e {
        public i() {
        }

        @Override // p083Dh.InterfaceC0873e
        public final void accept(Object obj) {
            HeaderEnrichmentResponse result = (HeaderEnrichmentResponse) obj;
            C19981l.m26525g(result, "result");
            C15597y.m19487a(C15597y.this, result, a.FUSE_HEADER_ENRICHMENT);
        }
    }

    public C15597y(ComponentCallbacksC9028o componentCallbacksC9028o, WebViewModel.C11241b.a aVar, WebViewModel.C11241b.b bVar) {
        this.f52846a = componentCallbacksC9028o;
        this.f52847b = aVar;
        this.f52848c = bVar;
        this.f52849d = componentCallbacksC9028o != null ? componentCallbacksC9028o.requireContext() : null;
        this.f52851f = new Handler(Looper.getMainLooper());
        this.f52858m = new e();
        this.f52863r = new RunnableC15480A(this);
    }

    /* JADX INFO: renamed from: a */
    public static final void m19487a(C15597y c15597y, HeaderEnrichmentResponse headerEnrichmentResponse, a aVar) {
        WebViewModel.C11241b.b bVar;
        c15597y.getClass();
        if (headerEnrichmentResponse == null || headerEnrichmentResponse.getFuseCarrierBundleStatus() == null) {
            C19981l.m26522d(headerEnrichmentResponse);
            if (headerEnrichmentResponse.getErrorMessageKey() == null || !C19981l.m26521c(headerEnrichmentResponse.getErrorMessageKey(), "MZCommerce.FuseSmsSendingFailed")) {
                c15597y.m19490d(c.STATUS_UNKNOWN);
                return;
            } else {
                c15597y.m19493g();
                c15597y.m19490d(c.STATUS_NEEDS_MANUAL_VERIFICATION);
                return;
            }
        }
        Objects.toString(headerEnrichmentResponse.getFuseCarrierBundleStatus());
        if (headerEnrichmentResponse.getFuseHeaderEnrichmentSessionId() != null) {
            c15597y.f52853h = headerEnrichmentResponse.getFuseHeaderEnrichmentSessionId();
        }
        c15597y.f52856k = headerEnrichmentResponse.isFamily();
        String msisdn = headerEnrichmentResponse.getMsisdn();
        c15597y.f52860o = msisdn;
        if (msisdn != null && msisdn.length() != 0 && (bVar = c15597y.f52848c) != null) {
            bVar.m15628a(c15597y.f52860o);
        }
        int errorCode = headerEnrichmentResponse.getErrorCode();
        String strValueOf = errorCode != 0 ? String.valueOf(errorCode) : "";
        CarrierBundleStatus fuseCarrierBundleStatus = headerEnrichmentResponse.getFuseCarrierBundleStatus();
        int i10 = fuseCarrierBundleStatus == null ? -1 : g.f52869a[fuseCarrierBundleStatus.ordinal()];
        Handler handler = c15597y.f52851f;
        Context context = c15597y.f52849d;
        switch (i10) {
            case 1:
                c15597y.m19490d(c.STATUS_UNLINKED);
                break;
            case 2:
                String fuseCarrierSubscribeUrl = headerEnrichmentResponse.getFuseCarrierSubscribeUrl();
                c state = c.STATUS_DISABLED;
                C19981l.m26525g(state, "state");
                state.toString();
                WebViewModel.C11241b.a aVar2 = c15597y.f52847b;
                Objects.toString(aVar2);
                aVar2.m15627a(state, c15597y.f52853h, c15597y.f52856k, strValueOf, fuseCarrierSubscribeUrl);
                break;
            case 3:
                if (c15597y.f52850e != CarrierStatus.LAUNCHED) {
                    c15597y.m19491e(c.STATUS_DISABLED, strValueOf);
                } else {
                    c15597y.m19491e(c.STATUS_UNKNOWN, strValueOf);
                }
                break;
            case 4:
                c15597y.f52859n = false;
                String fuseHeaderEnrichmentUrl = headerEnrichmentResponse.getFuseHeaderEnrichmentUrl();
                c15597y.f52862q = headerEnrichmentResponse.getFuseHeaderEnrichmentMessage();
                c15597y.f52853h = headerEnrichmentResponse.getFuseHeaderEnrichmentSessionId();
                if (fuseHeaderEnrichmentUrl != null) {
                    C19981l.m26522d(context);
                    Object systemService = context.getSystemService("phone");
                    C19981l.m26523e(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
                    int simState = ((TelephonyManager) systemService).getSimState();
                    Object systemService2 = context.getSystemService("connectivity");
                    C19981l.m26523e(systemService2, "null cannot be cast to non-null type android.net.ConnectivityManager");
                    NetworkInfo networkInfo = ((ConnectivityManager) systemService2).getNetworkInfo(0);
                    Objects.toString(networkInfo);
                    if (simState == 5 && networkInfo != null && networkInfo.isAvailable()) {
                        Object systemService3 = context.getSystemService("connectivity");
                        C19981l.m26523e(systemService3, "null cannot be cast to non-null type android.net.ConnectivityManager");
                        NetworkInfo networkInfo2 = ((ConnectivityManager) systemService3).getNetworkInfo(1);
                        Objects.toString(networkInfo2);
                        if (networkInfo2 != null && networkInfo2.isConnectedOrConnecting()) {
                            int waitTime = headerEnrichmentResponse.getWaitTime();
                            Context applicationContext = context.getApplicationContext();
                            Object systemService4 = applicationContext != null ? applicationContext.getSystemService("connectivity") : null;
                            c15597y.f52855j = systemService4 instanceof ConnectivityManager ? (ConnectivityManager) systemService4 : null;
                            NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addCapability(12).addCapability(13).addTransportType(0).build();
                            e eVar = c15597y.f52858m;
                            eVar.f52865a = fuseHeaderEnrichmentUrl;
                            eVar.f52866b = waitTime;
                            ConnectivityManager connectivityManager = c15597y.f52855j;
                            if (connectivityManager != null) {
                                connectivityManager.requestNetwork(networkRequestBuild, eVar, handler, 4000);
                            }
                        } else {
                            Object systemService5 = context.getSystemService("connectivity");
                            C19981l.m26523e(systemService5, "null cannot be cast to non-null type android.net.ConnectivityManager");
                            NetworkInfo networkInfo3 = ((ConnectivityManager) systemService5).getNetworkInfo(0);
                            Objects.toString(networkInfo3);
                            if (networkInfo3 != null) {
                                networkInfo3.isConnectedOrConnecting();
                            }
                            if (networkInfo3 != null && networkInfo3.isConnectedOrConnecting()) {
                                handler.postDelayed(new RunnableC15486D(c15597y, fuseHeaderEnrichmentUrl, null), headerEnrichmentResponse.getWaitTime());
                            } else {
                                c15597y.f52861p = C13449BR.sidePadding;
                                c15597y.m19489c();
                            }
                        }
                    } else {
                        c15597y.f52861p = C13449BR.sidePadding;
                        c15597y.m19489c();
                    }
                }
                break;
            case 5:
                WebViewModel.C11241b.b bVar2 = c15597y.f52848c;
                if (bVar2 != null) {
                    bVar2.f41090a.postJs("javascript:Android.carrierPhoneNumberRequestStarted();");
                    C19515e c19515e = C19515e.f62742d;
                    C19981l.m26522d(context);
                    if (c19515e.m25890b(context, C19516f.f62743a) == 0) {
                        ComponentCallbacksC9028o componentCallbacksC9028o = c15597y.f52846a;
                        StorePageFragment storePageFragment = componentCallbacksC9028o instanceof StorePageFragment ? (StorePageFragment) componentCallbacksC9028o : null;
                        AbstractC18834c<C18841j> abstractC18834c = storePageFragment != null ? storePageFragment.f41316H : null;
                        C7810c c7810c = new C7810c(0);
                        C1080l c1080l = new C1080l(context, new C7826s());
                        AbstractC20376p.a aVarM26842a = AbstractC20376p.m26842a();
                        aVarM26842a.f66092c = new C19514d[]{C1082n.f3389c};
                        aVarM26842a.f66090a = new C1073e(c1080l, c7810c);
                        aVarM26842a.f66093d = 1653;
                        C7190F c7190fM26404d = c1080l.m26404d(0, aVarM26842a.m26843a());
                        C2248v c2248v = new C2248v(new C2165y0(abstractC18834c, 3, c15597y), 9);
                        c7190fM26404d.getClass();
                        ExecutorC7189E executorC7189E = C7203m.f24507a;
                        c7190fM26404d.mo9667g(executorC7189E, c2248v);
                        c7190fM26404d.mo9665e(executorC7189E, new C2250w(c15597y, 4));
                    } else {
                        WebViewModel.C11241b.b bVar3 = c15597y.f52848c;
                        if (bVar3 != null) {
                            bVar3.m15628a(null);
                        }
                    }
                }
                c15597y.m19490d(c.STATUS_NEEDS_MANUAL_VERIFICATION);
                break;
            case 6:
                handler.postDelayed(new RunnableC15482B(c15597y, aVar), headerEnrichmentResponse.getWaitTime());
                break;
            default:
                Objects.toString(headerEnrichmentResponse.getFuseCarrierBundleStatus());
                break;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m19488b() {
        Context context = this.f52849d;
        C19981l.m26522d(context);
        Object systemService = context.getSystemService("phone");
        C19981l.m26523e(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        String simOperator = ((TelephonyManager) systemService).getSimOperator();
        if (simOperator == null || simOperator.length() == 0) {
            m19490d(c.STATUS_CANCEL);
        } else {
            m19492f();
        }
    }

    @SuppressLint({"CheckResult"})
    /* JADX INFO: renamed from: c */
    public final void m19489c() {
        try {
            ConnectivityManager connectivityManager = this.f52855j;
            if (connectivityManager != null) {
                connectivityManager.unregisterNetworkCallback(this.f52858m);
                this.f52851f.removeCallbacksAndMessages(null);
            }
        } catch (Exception unused) {
        }
        new Thread(new RunnableC6065h5(this, 3)).start();
    }

    /* JADX INFO: renamed from: d */
    public final void m19490d(c state) {
        C19981l.m26525g(state, "state");
        state.toString();
        WebViewModel.C11241b.a aVar = this.f52847b;
        Objects.toString(aVar);
        aVar.m15627a(state, this.f52853h, this.f52856k, "", null);
    }

    /* JADX INFO: renamed from: e */
    public final void m19491e(c state, String str) {
        C19981l.m26525g(state, "state");
        state.toString();
        WebViewModel.C11241b.a aVar = this.f52847b;
        Objects.toString(aVar);
        aVar.m15627a(state, this.f52853h, this.f52856k, str, null);
    }

    @SuppressLint({"CheckResult"})
    /* JADX INFO: renamed from: f */
    public final void m19492f() {
        String strSubstring;
        String str;
        WebViewModel.C11241b.b bVar = this.f52848c;
        if (bVar != null) {
            bVar.f41090a.postJs("javascript:Android.carrierHeaderEnrichmentStart();");
        }
        Context context = this.f52849d;
        String strSubstring2 = null;
        if (d.m19494a(context) != null) {
            String strM19494a = d.m19494a(context);
            C19981l.m26522d(strM19494a);
            strSubstring = strM19494a.substring(0, 3);
            C19981l.m26524f(strSubstring, "substring(...)");
        } else {
            strSubstring = null;
        }
        Context context2 = this.f52849d;
        if (d.m19494a(context2) != null) {
            String strM19494a2 = d.m19494a(context2);
            C19981l.m26522d(strM19494a2);
            strSubstring2 = strM19494a2.substring(3);
            C19981l.m26524f(strSubstring2, "substring(...)");
        }
        if (strSubstring == null || strSubstring2 == null) {
            m19490d(c.STATUS_UNKNOWN);
            return;
        }
        if (this.f52850e == null) {
            this.f52850e = C19418a1.m25762c();
        }
        String strM16345a = C20236f0.m26744z().m6894a().m16345a();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("MCC", strSubstring);
            jSONObject.put("MNC", strSubstring2);
            jSONObject.put("guid", strM16345a);
            if (this.f52852g) {
                jSONObject.put("deepLink", "true");
            }
            String str2 = C19422c.f62307W;
            if (str2 == null) {
                synchronized (C19422c.f62311a) {
                    str = C19422c.f62307W;
                    if (str == null) {
                        str = (String) C19422c.m25780f().m25679d(C19422c.f62334p, "");
                        C19422c.f62307W = str;
                    }
                }
                str2 = str;
            }
            if (str2.length() > 0) {
                jSONObject.put("highConfidence", "true");
            }
            String string = jSONObject.toString();
            C19981l.m26524f(string, "toString(...)");
            C3747a c3747a = new C3747a(new C1907d(string));
            i iVar = new i();
            C11497D0 c11497d0 = new C11497D0();
            c11497d0.f41620a = new C1599t(this, 6);
            c3747a.m32295j(iVar, c11497d0.m15767a());
        } catch (JSONException unused) {
            m19490d(c.STATUS_UNKNOWN);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m19493g() {
        Context context = this.f52849d;
        if (context == null) {
            WebViewModel.C11241b.b bVar = this.f52848c;
            if (bVar != null) {
                bVar.m15629b(null);
                return;
            }
            return;
        }
        IntentFilter intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
        intentFilter.addAction("com.google.android.gms.auth.api.phone.SMS_RETRIEVED");
        b bVar2 = this.f52857l;
        if (bVar2 == null) {
            this.f52857l = new b(this.f52848c);
        } else {
            try {
                context.unregisterReceiver(bVar2);
                Unit unit = Unit.f64582a;
            } catch (IllegalArgumentException unused) {
            }
        }
        C20117a.m26663c(context, this.f52857l, intentFilter, null, 4);
        WebViewModel.C11241b.b bVar3 = this.f52848c;
        if (bVar3 != null) {
            bVar3.f41090a.postJs("javascript:Android.carrierSMSListenerStarted();");
        }
        new Thread(new f()).start();
    }
}
