package Re;

import J3.C1344j;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Objects;
import p283ne.C5538m;

/* JADX INFO: renamed from: Re.g2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1919g2 extends AbstractC1990v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ I1 f17843e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1919g2(I1 i10, InterfaceC1997w1 interfaceC1997w1) {
        super(interfaceC1997w1);
        this.f17843e = i10;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x0158  */
    /* JADX WARN: Code duplicated, block: B:60:0x015b  */
    /* JADX WARN: Code duplicated, block: B:62:0x015e  */
    /* JADX WARN: Code duplicated, block: B:64:0x0168  */
    /* JADX WARN: Code duplicated, block: B:67:0x016e  */
    /* JADX WARN: Code duplicated, block: B:68:0x0171  */
    /* JADX WARN: Code duplicated, block: B:70:0x0188  */
    /* JADX WARN: Code duplicated, block: B:72:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:77:0x0241 A[Catch: IllegalArgumentException | MalformedURLException -> 0x0248, TryCatch #1 {IllegalArgumentException | MalformedURLException -> 0x0248, blocks: (B:75:0x01f7, B:77:0x0241, B:80:0x024a, B:82:0x0250, B:84:0x0258, B:85:0x025e, B:86:0x0262), top: B:99:0x01f7 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0250 A[Catch: IllegalArgumentException | MalformedURLException -> 0x0248, TryCatch #1 {IllegalArgumentException | MalformedURLException -> 0x0248, blocks: (B:75:0x01f7, B:77:0x0241, B:80:0x024a, B:82:0x0250, B:84:0x0258, B:85:0x025e, B:86:0x0262), top: B:99:0x01f7 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0258 A[Catch: IllegalArgumentException | MalformedURLException -> 0x0248, TryCatch #1 {IllegalArgumentException | MalformedURLException -> 0x0248, blocks: (B:75:0x01f7, B:77:0x0241, B:80:0x024a, B:82:0x0250, B:84:0x0258, B:85:0x025e, B:86:0x0262), top: B:99:0x01f7 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x027b  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // Re.AbstractC1990v
    public final void c() {
        Pair pair;
        NetworkInfo activeNetworkInfo;
        C1946m c1946mL0;
        Bundle bundle;
        String str;
        String str2;
        o4 o4Var;
        String string;
        URL url;
        String strConcat;
        I1 i10 = this.f17843e;
        R0 r10 = i10.f18141a;
        O0 o10 = r10.f17601k;
        R0.h(o10);
        o10.g();
        C1998w2 c1998w2 = r10.f17576T;
        R0.h(c1998w2);
        R0.h(c1998w2);
        String strP = r10.o().p();
        Boolean boolQ = r10.f17595g.q("google_analytics_adid_collection_enabled");
        boolean z10 = false;
        Object[] objArr = boolQ == null || boolQ.booleanValue();
        C1947m0 c1947m0 = r10.f17600j;
        if (objArr == true) {
            C2001x0 c2001x0 = r10.f17597h;
            R0.g(c2001x0);
            c2001x0.g();
            if (c2001x0.s().i(C2007y1.a.AD_STORAGE)) {
                R0 r11 = c2001x0.f18141a;
                r11.f17572H.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (c2001x0.f18203j == null || jElapsedRealtime >= c2001x0.l) {
                    C1931j c1931j = r11.f17595g;
                    c1931j.getClass();
                    c2001x0.l = c1931j.n(strP, I.f17351b) + jElapsedRealtime;
                    try {
                        Vd.a.C0251a c0251aA = Vd.a.a(r11.f17583a);
                        c2001x0.f18203j = "";
                        String str3 = c0251aA.f24165a;
                        if (str3 != null) {
                            c2001x0.f18203j = str3;
                        }
                        c2001x0.f18204k = c0251aA.f24166b;
                    } catch (Exception e10) {
                        c2001x0.j().f17997y.a(e10, "Unable to get advertising id");
                        c2001x0.f18203j = "";
                    }
                    pair = new Pair(c2001x0.f18203j, Boolean.valueOf(c2001x0.f18204k));
                } else {
                    pair = new Pair(c2001x0.f18203j, Boolean.valueOf(c2001x0.f18204k));
                }
            } else {
                pair = new Pair("", Boolean.FALSE);
            }
            Pair pair2 = pair;
            if (((Boolean) pair2.second).booleanValue() || TextUtils.isEmpty((CharSequence) pair2.first)) {
                R0.h(c1947m0);
                c1947m0.f17987H.b("ADID unavailable to retrieve Deferred Deep Link. Skipping");
            } else {
                R0.h(c1998w2);
                c1998w2.h();
                ConnectivityManager connectivityManager = (ConnectivityManager) c1998w2.f18141a.f17583a.getSystemService("connectivity");
                if (connectivityManager != null) {
                    try {
                        activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                    } catch (SecurityException unused) {
                        activeNetworkInfo = null;
                    }
                } else {
                    activeNetworkInfo = null;
                }
                if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                    R0.h(c1947m0);
                    c1947m0.f17994j.b("Network is not available for Deferred Deep Link request. Skipping");
                } else {
                    StringBuilder sb2 = new StringBuilder();
                    K2 k2D = C1344j.d(r10);
                    if (k2D.y() && k2D.e().n0() < 234200) {
                        o4Var = r10.f17602x;
                        R0.g(o4Var);
                        r10.o();
                        String str4 = (String) pair2.first;
                        long jA = c2001x0.f18192X.a() - 1;
                        string = sb2.toString();
                        try {
                            C5538m.e(str4);
                            C5538m.e(strP);
                            strConcat = "https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=" + ("v118003." + o4Var.n0()) + "&rdid=" + str4 + "&bundleid=" + strP + "&retry=" + jA;
                            if (strP.equals(o4Var.f18141a.f17595g.i("debug.deferred.deeplink"))) {
                                strConcat = strConcat.concat("&ddl_test=1");
                            }
                            if (!string.isEmpty()) {
                                if (string.charAt(0) != '&') {
                                    strConcat = strConcat.concat("&");
                                }
                                strConcat = strConcat.concat(string);
                            }
                            url = new URL(strConcat);
                        } catch (IllegalArgumentException | MalformedURLException e11) {
                            o4Var.j().f17991f.a(e11.getMessage(), "Failed to create BOW URL for Deferred Deep Link. exception");
                            url = null;
                        }
                        if (url != null) {
                            R0.h(c1998w2);
                            G5.m mVar = new G5.m();
                            mVar.f5051a = r10;
                            c1998w2.h();
                            c1998w2.k().p(new RunnableC2008y2(c1998w2, strP, url, null, null, mVar));
                        }
                    } else {
                        I1 i11 = r10.f17574M;
                        R0.e(i11);
                        i11.g();
                        K2 k2D2 = C1344j.d(i11.f18141a);
                        U u9 = k2D2.f17447d;
                        if (u9 == null) {
                            k2D2.u();
                            k2D2.j().f17997y.b("Failed to get consents; not connected to service yet.");
                        } else {
                            try {
                                c1946mL0 = u9.L0(k2D2.B(false));
                                k2D2.A();
                            } catch (RemoteException e12) {
                                k2D2.j().f17991f.a(e12, "Failed to get consents; remote exception");
                                c1946mL0 = null;
                            }
                            if (c1946mL0 != null) {
                                bundle = c1946mL0.f17986a;
                            } else {
                                bundle = null;
                            }
                            if (bundle == null) {
                                int i12 = r10.f17596g0;
                                r10.f17596g0 = i12 + 1;
                                z10 = i12 < 10;
                                R0.h(c1947m0);
                                if (z10) {
                                    str2 = "Retrying.";
                                } else {
                                    str2 = "Skipping.";
                                }
                                c1947m0.f17997y.a(Integer.valueOf(r10.f17596g0), F9.j.c("Failed to retrieve DMA consent from the service, ", str2, " retryCount"));
                            } else {
                                C2007y1 c2007y1B = C2007y1.b(100, bundle);
                                sb2.append("&gcs=");
                                sb2.append(c2007y1B.k());
                                C2005y c2005yA = C2005y.a(100, bundle);
                                sb2.append("&dma=");
                                sb2.append(!Objects.equals(c2005yA.f18220c, Boolean.FALSE) ? 1 : 0);
                                str = c2005yA.f18221d;
                                if (!TextUtils.isEmpty(str)) {
                                    sb2.append("&dma_cps=");
                                    sb2.append(str);
                                }
                                int i13 = !Objects.equals(C2005y.c(bundle), Boolean.TRUE) ? 1 : 0;
                                sb2.append("&npa=");
                                sb2.append(i13);
                                R0.h(c1947m0);
                                c1947m0.f17987H.a(sb2, "Consent query parameters to Bow");
                                o4Var = r10.f17602x;
                                R0.g(o4Var);
                                r10.o();
                                String str5 = (String) pair2.first;
                                long jA2 = c2001x0.f18192X.a() - 1;
                                string = sb2.toString();
                                C5538m.e(str5);
                                C5538m.e(strP);
                                strConcat = "https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=" + ("v118003." + o4Var.n0()) + "&rdid=" + str5 + "&bundleid=" + strP + "&retry=" + jA2;
                                if (strP.equals(o4Var.f18141a.f17595g.i("debug.deferred.deeplink"))) {
                                    strConcat = strConcat.concat("&ddl_test=1");
                                }
                                if (!string.isEmpty()) {
                                    if (string.charAt(0) != '&') {
                                        strConcat = strConcat.concat("&");
                                    }
                                    strConcat = strConcat.concat(string);
                                }
                                url = new URL(strConcat);
                                if (url != null) {
                                    R0.h(c1998w2);
                                    G5.m mVar2 = new G5.m();
                                    mVar2.f5051a = r10;
                                    c1998w2.h();
                                    c1998w2.k().p(new RunnableC2008y2(c1998w2, strP, url, null, null, mVar2));
                                }
                            }
                        }
                        c1946mL0 = null;
                        if (c1946mL0 != null) {
                            bundle = c1946mL0.f17986a;
                        } else {
                            bundle = null;
                        }
                        if (bundle == null) {
                            int i14 = r10.f17596g0;
                            r10.f17596g0 = i14 + 1;
                            if (i14 < 10) {
                            }
                            R0.h(c1947m0);
                            if (z10) {
                                str2 = "Retrying.";
                            } else {
                                str2 = "Skipping.";
                            }
                            c1947m0.f17997y.a(Integer.valueOf(r10.f17596g0), F9.j.c("Failed to retrieve DMA consent from the service, ", str2, " retryCount"));
                        } else {
                            C2007y1 c2007y1B2 = C2007y1.b(100, bundle);
                            sb2.append("&gcs=");
                            sb2.append(c2007y1B2.k());
                            C2005y c2005yA2 = C2005y.a(100, bundle);
                            sb2.append("&dma=");
                            sb2.append(!Objects.equals(c2005yA2.f18220c, Boolean.FALSE) ? 1 : 0);
                            str = c2005yA2.f18221d;
                            if (!TextUtils.isEmpty(str)) {
                                sb2.append("&dma_cps=");
                                sb2.append(str);
                            }
                            int i15 = !Objects.equals(C2005y.c(bundle), Boolean.TRUE) ? 1 : 0;
                            sb2.append("&npa=");
                            sb2.append(i15);
                            R0.h(c1947m0);
                            c1947m0.f17987H.a(sb2, "Consent query parameters to Bow");
                            o4Var = r10.f17602x;
                            R0.g(o4Var);
                            r10.o();
                            String str6 = (String) pair2.first;
                            long jA3 = c2001x0.f18192X.a() - 1;
                            string = sb2.toString();
                            C5538m.e(str6);
                            C5538m.e(strP);
                            strConcat = "https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=" + ("v118003." + o4Var.n0()) + "&rdid=" + str6 + "&bundleid=" + strP + "&retry=" + jA3;
                            if (strP.equals(o4Var.f18141a.f17595g.i("debug.deferred.deeplink"))) {
                                strConcat = strConcat.concat("&ddl_test=1");
                            }
                            if (!string.isEmpty()) {
                                if (string.charAt(0) != '&') {
                                    strConcat = strConcat.concat("&");
                                }
                                strConcat = strConcat.concat(string);
                            }
                            url = new URL(strConcat);
                            if (url != null) {
                                R0.h(c1998w2);
                                G5.m mVar3 = new G5.m();
                                mVar3.f5051a = r10;
                                c1998w2.h();
                                c1998w2.k().p(new RunnableC2008y2(c1998w2, strP, url, null, null, mVar3));
                            }
                        }
                    }
                }
            }
        } else {
            R0.h(c1947m0);
            c1947m0.f17987H.b("ADID collection is disabled from Manifest. Skipping");
        }
        if (z10) {
            i10.f17421V.b(AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS);
        }
    }
}
