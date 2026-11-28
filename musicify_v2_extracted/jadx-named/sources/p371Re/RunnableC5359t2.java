package p371Re;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.firebase.messaging.Constants;

/* JADX INFO: renamed from: Re.t2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5359t2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f18360a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Uri f18361b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f18362c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f18363d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C5347r2 f18364e;

    public RunnableC5359t2(C5347r2 c5347r2, boolean z10, Uri uri, String str, String str2) {
        this.f18360a = z10;
        this.f18361b = uri;
        this.f18362c = str;
        this.f18363d = str2;
        this.f18364e = c5347r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5155I1 c5155i1;
        Bundle bundleM7925s;
        Bundle bundleM7925s2;
        Uri uri = this.f18361b;
        String str = this.f18363d;
        C5155I1 c5155i2 = this.f18364e.f18323a;
        C5198R0 c5198r0 = c5155i2.f18376a;
        c5155i2.mo7517g();
        try {
            C5331o4 c5331o4M7965e = c5155i2.m7965e();
            String str2 = "Activity created with data 'referrer' without required params";
            if (TextUtils.isEmpty(str)) {
                bundleM7925s = null;
            } else if (str.contains("gclid") || str.contains("gbraid") || str.contains("utm_campaign") || str.contains("utm_source") || str.contains("utm_medium") || str.contains("utm_id") || str.contains("dclid") || str.contains("srsltid") || str.contains("sfmc_id")) {
                bundleM7925s = c5331o4M7965e.m7925s(Uri.parse("https://google.com/search?".concat(str)));
                if (bundleM7925s != null) {
                    bundleM7925s.putString("_cis", "referrer");
                }
            } else {
                c5331o4M7965e.mo7589j().f18231y.m7868b("Activity created with data 'referrer' without required params");
                bundleM7925s = null;
            }
            String str3 = this.f18362c;
            boolean z10 = this.f18360a;
            C5361t4 c5361t4 = c5155i2.f17642T;
            if (!z10 || (bundleM7925s2 = c5155i2.m7965e().m7925s(uri)) == null) {
                str2 = "Activity created with data 'referrer' without required params";
            } else {
                bundleM7925s2.putString("_cis", "intent");
                if (!bundleM7925s2.containsKey("gclid") && bundleM7925s != null && bundleM7925s.containsKey("gclid")) {
                    bundleM7925s2.putString("_cer", "gclid=" + bundleM7925s.getString("gclid"));
                }
                c5155i2.m7469K(str3, Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, bundleM7925s2);
                c5361t4.m7961a(str3, bundleM7925s2);
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            c5155i2.mo7589j().f18231y.m7867a(str, "Activity created with referrer");
            if (c5198r0.f17823g.m7745r(null, C5153I.f17526E0)) {
                if (bundleM7925s != null) {
                    c5155i2.m7469K(str3, Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, bundleM7925s);
                    c5361t4.m7961a(str3, bundleM7925s);
                } else {
                    c5155i2.mo7589j().f18231y.m7867a(str, "Referrer does not contain valid parameters");
                }
                c5198r0.f17800H.getClass();
                c5155i2.m7460B("auto", "_ldl", null, true, System.currentTimeMillis());
                return;
            }
            c5155i1 = c5155i2;
            try {
                if (!str.contains("gclid") || (!str.contains("utm_campaign") && !str.contains("utm_source") && !str.contains("utm_medium") && !str.contains("utm_term") && !str.contains("utm_content"))) {
                    c5155i1.mo7589j().f18231y.m7868b(str2);
                    return;
                }
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                c5198r0.f17800H.getClass();
                c5155i1.m7460B("auto", "_ldl", str, true, System.currentTimeMillis());
                return;
            } catch (RuntimeException e10) {
                e = e10;
            }
        } catch (RuntimeException e11) {
            e = e11;
            c5155i1 = c5155i2;
        }
        c5155i1.mo7589j().f18224f.m7867a(e, "Throwable caught in handleReferrerForOnActivityCreated");
    }
}
