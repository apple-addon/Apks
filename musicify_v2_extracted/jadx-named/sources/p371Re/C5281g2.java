package p371Re;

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
import ne.C20856m;
import p118F9.C1364j;
import p135G5.C1557m;
import p195J3.C2505j;
import p451Vd.C7182a;

/* JADX INFO: renamed from: Re.g2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5281g2 extends AbstractC5368v {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C5155I1 f18074e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5281g2(C5155I1 c5155i1, InterfaceC5376w1 interfaceC5376w1) {
        super(interfaceC5376w1);
        this.f18074e = c5155i1;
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
    @Override // p371Re.AbstractC5368v
    /* JADX INFO: renamed from: c */
    public final void mo7454c() {
        Pair pair;
        NetworkInfo activeNetworkInfo;
        C5314m c5314mMo7618L0;
        Bundle bundle;
        String str;
        String str2;
        C5331o4 c5331o4;
        String string;
        URL url;
        String strConcat;
        C5155I1 c5155i1 = this.f18074e;
        C5198R0 c5198r0 = c5155i1.f18376a;
        C5184O0 c5184o0 = c5198r0.f17829k;
        C5198R0.m7584h(c5184o0);
        c5184o0.mo7517g();
        C5377w2 c5377w2 = c5198r0.f17804T;
        C5198R0.m7584h(c5377w2);
        C5198R0.m7584h(c5377w2);
        String strM7642p = c5198r0.m7594o().m7642p();
        Boolean boolM7744q = c5198r0.f17823g.m7744q("google_analytics_adid_collection_enabled");
        boolean z10 = false;
        Object[] objArr = boolM7744q == null || boolM7744q.booleanValue();
        C5315m0 c5315m0 = c5198r0.f17828j;
        if (objArr == true) {
            C5381x0 c5381x0 = c5198r0.f17825h;
            C5198R0.m7583g(c5381x0);
            c5381x0.mo7517g();
            if (c5381x0.m7991s().m8009i(C5387y1.a.AD_STORAGE)) {
                C5198R0 c5198r1 = c5381x0.f18376a;
                c5198r1.f17800H.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (c5381x0.f18438j == null || jElapsedRealtime >= c5381x0.f18440l) {
                    C5296j c5296j = c5198r1.f17823g;
                    c5296j.getClass();
                    c5381x0.f18440l = c5296j.m7741n(strM7642p, C5153I.f17572b) + jElapsedRealtime;
                    try {
                        C7182a.a aVarM9653a = C7182a.m9653a(c5198r1.f17811a);
                        c5381x0.f18438j = "";
                        String str3 = aVarM9653a.f24484a;
                        if (str3 != null) {
                            c5381x0.f18438j = str3;
                        }
                        c5381x0.f18439k = aVarM9653a.f24485b;
                    } catch (Exception e10) {
                        c5381x0.mo7589j().f18231y.m7867a(e10, "Unable to get advertising id");
                        c5381x0.f18438j = "";
                    }
                    pair = new Pair(c5381x0.f18438j, Boolean.valueOf(c5381x0.f18439k));
                } else {
                    pair = new Pair(c5381x0.f18438j, Boolean.valueOf(c5381x0.f18439k));
                }
            } else {
                pair = new Pair("", Boolean.FALSE);
            }
            Pair pair2 = pair;
            if (((Boolean) pair2.second).booleanValue() || TextUtils.isEmpty((CharSequence) pair2.first)) {
                C5198R0.m7584h(c5315m0);
                c5315m0.f18220H.m7868b("ADID unavailable to retrieve Deferred Deep Link. Skipping");
            } else {
                C5198R0.m7584h(c5377w2);
                c5377w2.m7992h();
                ConnectivityManager connectivityManager = (ConnectivityManager) c5377w2.f18376a.f17811a.getSystemService("connectivity");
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
                    C5198R0.m7584h(c5315m0);
                    c5315m0.f18227j.m7868b("Network is not available for Deferred Deep Link request. Skipping");
                } else {
                    StringBuilder sb2 = new StringBuilder();
                    C5166K2 c5166k2M3998d = C2505j.m3998d(c5198r0);
                    if (c5166k2M3998d.m7499y() && c5166k2M3998d.m7965e().m7920n0() < 234200) {
                        c5331o4 = c5198r0.f17831x;
                        C5198R0.m7583g(c5331o4);
                        c5198r0.m7594o();
                        String str4 = (String) pair2.first;
                        long jM7999a = c5381x0.f18427X.m7999a() - 1;
                        string = sb2.toString();
                        try {
                            C20856m.m27424e(str4);
                            C20856m.m27424e(strM7642p);
                            strConcat = "https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=" + ("v118003." + c5331o4.m7920n0()) + "&rdid=" + str4 + "&bundleid=" + strM7642p + "&retry=" + jM7999a;
                            if (strM7642p.equals(c5331o4.f18376a.f17823g.m7738i("debug.deferred.deeplink"))) {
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
                            c5331o4.mo7589j().f18224f.m7867a(e11.getMessage(), "Failed to create BOW URL for Deferred Deep Link. exception");
                            url = null;
                        }
                        if (url != null) {
                            C5198R0.m7584h(c5377w2);
                            C1557m c1557m = new C1557m();
                            c1557m.f5089a = c5198r0;
                            c5377w2.m7992h();
                            c5377w2.mo7590k().m7524p(new RunnableC5388y2(c5377w2, strM7642p, url, null, null, c1557m));
                        }
                    } else {
                        C5155I1 c5155i2 = c5198r0.f17802M;
                        C5198R0.m7582e(c5155i2);
                        c5155i2.mo7517g();
                        C5166K2 c5166k2M3998d2 = C2505j.m3998d(c5155i2.f18376a);
                        InterfaceC5212U interfaceC5212U = c5166k2M3998d2.f17671d;
                        if (interfaceC5212U == null) {
                            c5166k2M3998d2.m7495u();
                            c5166k2M3998d2.mo7589j().f18231y.m7868b("Failed to get consents; not connected to service yet.");
                        } else {
                            try {
                                c5314mMo7618L0 = interfaceC5212U.mo7618L0(c5166k2M3998d2.m7489B(false));
                                c5166k2M3998d2.m7488A();
                            } catch (RemoteException e12) {
                                c5166k2M3998d2.mo7589j().f18224f.m7867a(e12, "Failed to get consents; remote exception");
                                c5314mMo7618L0 = null;
                            }
                            if (c5314mMo7618L0 != null) {
                                bundle = c5314mMo7618L0.f18219a;
                            } else {
                                bundle = null;
                            }
                            if (bundle == null) {
                                int i10 = c5198r0.f17824g0;
                                c5198r0.f17824g0 = i10 + 1;
                                z10 = i10 < 10;
                                C5198R0.m7584h(c5315m0);
                                if (z10) {
                                    str2 = "Retrying.";
                                } else {
                                    str2 = "Skipping.";
                                }
                                c5315m0.f18231y.m7867a(Integer.valueOf(c5198r0.f17824g0), C1364j.m2297c("Failed to retrieve DMA consent from the service, ", str2, " retryCount"));
                            } else {
                                C5387y1 c5387y1M8002b = C5387y1.m8002b(100, bundle);
                                sb2.append("&gcs=");
                                sb2.append(c5387y1M8002b.m8011k());
                                C5385y c5385yM7994a = C5385y.m7994a(100, bundle);
                                sb2.append("&dma=");
                                sb2.append(!Objects.equals(c5385yM7994a.f18456c, Boolean.FALSE) ? 1 : 0);
                                str = c5385yM7994a.f18457d;
                                if (!TextUtils.isEmpty(str)) {
                                    sb2.append("&dma_cps=");
                                    sb2.append(str);
                                }
                                int i11 = !Objects.equals(C5385y.m7996c(bundle), Boolean.TRUE) ? 1 : 0;
                                sb2.append("&npa=");
                                sb2.append(i11);
                                C5198R0.m7584h(c5315m0);
                                c5315m0.f18220H.m7867a(sb2, "Consent query parameters to Bow");
                                c5331o4 = c5198r0.f17831x;
                                C5198R0.m7583g(c5331o4);
                                c5198r0.m7594o();
                                String str5 = (String) pair2.first;
                                long jM7999a2 = c5381x0.f18427X.m7999a() - 1;
                                string = sb2.toString();
                                C20856m.m27424e(str5);
                                C20856m.m27424e(strM7642p);
                                strConcat = "https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=" + ("v118003." + c5331o4.m7920n0()) + "&rdid=" + str5 + "&bundleid=" + strM7642p + "&retry=" + jM7999a2;
                                if (strM7642p.equals(c5331o4.f18376a.f17823g.m7738i("debug.deferred.deeplink"))) {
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
                                    C5198R0.m7584h(c5377w2);
                                    C1557m c1557m2 = new C1557m();
                                    c1557m2.f5089a = c5198r0;
                                    c5377w2.m7992h();
                                    c5377w2.mo7590k().m7524p(new RunnableC5388y2(c5377w2, strM7642p, url, null, null, c1557m2));
                                }
                            }
                        }
                        c5314mMo7618L0 = null;
                        if (c5314mMo7618L0 != null) {
                            bundle = c5314mMo7618L0.f18219a;
                        } else {
                            bundle = null;
                        }
                        if (bundle == null) {
                            int i12 = c5198r0.f17824g0;
                            c5198r0.f17824g0 = i12 + 1;
                            if (i12 < 10) {
                            }
                            C5198R0.m7584h(c5315m0);
                            if (z10) {
                                str2 = "Retrying.";
                            } else {
                                str2 = "Skipping.";
                            }
                            c5315m0.f18231y.m7867a(Integer.valueOf(c5198r0.f17824g0), C1364j.m2297c("Failed to retrieve DMA consent from the service, ", str2, " retryCount"));
                        } else {
                            C5387y1 c5387y1M8002b2 = C5387y1.m8002b(100, bundle);
                            sb2.append("&gcs=");
                            sb2.append(c5387y1M8002b2.m8011k());
                            C5385y c5385yM7994a2 = C5385y.m7994a(100, bundle);
                            sb2.append("&dma=");
                            sb2.append(!Objects.equals(c5385yM7994a2.f18456c, Boolean.FALSE) ? 1 : 0);
                            str = c5385yM7994a2.f18457d;
                            if (!TextUtils.isEmpty(str)) {
                                sb2.append("&dma_cps=");
                                sb2.append(str);
                            }
                            int i13 = !Objects.equals(C5385y.m7996c(bundle), Boolean.TRUE) ? 1 : 0;
                            sb2.append("&npa=");
                            sb2.append(i13);
                            C5198R0.m7584h(c5315m0);
                            c5315m0.f18220H.m7867a(sb2, "Consent query parameters to Bow");
                            c5331o4 = c5198r0.f17831x;
                            C5198R0.m7583g(c5331o4);
                            c5198r0.m7594o();
                            String str6 = (String) pair2.first;
                            long jM7999a3 = c5381x0.f18427X.m7999a() - 1;
                            string = sb2.toString();
                            C20856m.m27424e(str6);
                            C20856m.m27424e(strM7642p);
                            strConcat = "https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=" + ("v118003." + c5331o4.m7920n0()) + "&rdid=" + str6 + "&bundleid=" + strM7642p + "&retry=" + jM7999a3;
                            if (strM7642p.equals(c5331o4.f18376a.f17823g.m7738i("debug.deferred.deeplink"))) {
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
                                C5198R0.m7584h(c5377w2);
                                C1557m c1557m3 = new C1557m();
                                c1557m3.f5089a = c5198r0;
                                c5377w2.m7992h();
                                c5377w2.mo7590k().m7524p(new RunnableC5388y2(c5377w2, strM7642p, url, null, null, c1557m3));
                            }
                        }
                    }
                }
            }
        } else {
            C5198R0.m7584h(c5315m0);
            c5315m0.f18220H.m7868b("ADID collection is disabled from Manifest. Skipping");
        }
        if (z10) {
            c5155i1.f17644V.m7968b(AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS);
        }
    }
}
