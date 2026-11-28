package Re;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.firebase.messaging.Constants;

/* JADX INFO: renamed from: Re.t2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1983t2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f18125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Uri f18126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f18127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f18128d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C1973r2 f18129e;

    public RunnableC1983t2(C1973r2 c1973r2, boolean z10, Uri uri, String str, String str2) {
        this.f18125a = z10;
        this.f18126b = uri;
        this.f18127c = str;
        this.f18128d = str2;
        this.f18129e = c1973r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        I1 i10;
        Bundle bundleS;
        Bundle bundleS2;
        Uri uri = this.f18126b;
        String str = this.f18128d;
        I1 i11 = this.f18129e.f18088a;
        R0 r10 = i11.f18141a;
        i11.g();
        try {
            o4 o4VarE = i11.e();
            String str2 = "Activity created with data 'referrer' without required params";
            if (TextUtils.isEmpty(str)) {
                bundleS = null;
            } else if (str.contains("gclid") || str.contains("gbraid") || str.contains("utm_campaign") || str.contains("utm_source") || str.contains("utm_medium") || str.contains("utm_id") || str.contains("dclid") || str.contains("srsltid") || str.contains("sfmc_id")) {
                bundleS = o4VarE.s(Uri.parse("https://google.com/search?".concat(str)));
                if (bundleS != null) {
                    bundleS.putString("_cis", "referrer");
                }
            } else {
                o4VarE.j().f17997y.b("Activity created with data 'referrer' without required params");
                bundleS = null;
            }
            String str3 = this.f18127c;
            boolean z10 = this.f18125a;
            t4 t4Var = i11.f17419T;
            if (!z10 || (bundleS2 = i11.e().s(uri)) == null) {
                str2 = "Activity created with data 'referrer' without required params";
            } else {
                bundleS2.putString("_cis", "intent");
                if (!bundleS2.containsKey("gclid") && bundleS != null && bundleS.containsKey("gclid")) {
                    bundleS2.putString("_cer", "gclid=" + bundleS.getString("gclid"));
                }
                i11.K(str3, Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, bundleS2);
                t4Var.a(str3, bundleS2);
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            i11.j().f17997y.a(str, "Activity created with referrer");
            if (r10.f17595g.r(null, I.f17305E0)) {
                if (bundleS != null) {
                    i11.K(str3, Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, bundleS);
                    t4Var.a(str3, bundleS);
                } else {
                    i11.j().f17997y.a(str, "Referrer does not contain valid parameters");
                }
                r10.f17572H.getClass();
                i11.B("auto", "_ldl", null, true, System.currentTimeMillis());
                return;
            }
            i10 = i11;
            try {
                if (!str.contains("gclid") || (!str.contains("utm_campaign") && !str.contains("utm_source") && !str.contains("utm_medium") && !str.contains("utm_term") && !str.contains("utm_content"))) {
                    i10.j().f17997y.b(str2);
                    return;
                }
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                r10.f17572H.getClass();
                i10.B("auto", "_ldl", str, true, System.currentTimeMillis());
                return;
            } catch (RuntimeException e10) {
                e = e10;
            }
        } catch (RuntimeException e11) {
            e = e11;
            i10 = i11;
        }
        i10.j().f17991f.a(e, "Throwable caught in handleReferrerForOnActivityCreated");
    }
}
