package p371Re;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C16930A;
import com.google.android.gms.internal.measurement.C17097Y;
import com.google.android.gms.internal.measurement.C17135d;
import com.google.android.gms.internal.measurement.C17143e;
import com.google.android.gms.internal.measurement.C17252t1;
import com.google.firebase.messaging.Constants;
import java.util.HashMap;
import p315P0.C4569o;

/* JADX INFO: renamed from: Re.o1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5328o1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5143G f18268a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C5307k4 f18269b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ BinderC5218V0 f18270c;

    public RunnableC5328o1(BinderC5218V0 binderC5218V0, C5143G c5143g, C5307k4 c5307k4) {
        this.f18268a = c5143g;
        this.f18269b = c5307k4;
        this.f18270c = binderC5218V0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        C17252t1 c17252t1;
        boolean zM20730b;
        C5138F c5138f;
        BinderC5218V0 binderC5218V0 = this.f18270c;
        binderC5218V0.getClass();
        C5143G c5143g = this.f18268a;
        boolean zEquals = Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN.equals(c5143g.f17479a);
        C5259c4 c5259c4 = binderC5218V0.f17883f;
        if (zEquals && (c5138f = c5143g.f17480b) != null) {
            Bundle bundle = c5138f.f17460a;
            if (bundle.size() != 0) {
                String string = bundle.getString("_cis");
                if ("referrer broadcast".equals(string) || "referrer API".equals(string)) {
                    c5259c4.mo7589j().f18230x.m7867a(c5143g.toString(), "Event has been filtered ");
                    c5143g = new C5143G("_cmpx", c5143g.f17480b, c5143g.f17481c, c5143g.f17482d);
                }
            }
        }
        String str = c5143g.f17479a;
        C5144G0 c5144g0 = c5259c4.f17986a;
        C5301j4 c5301j4 = c5259c4.f17998g;
        C5259c4.m7656t(c5144g0);
        C5307k4 c5307k4 = this.f18269b;
        String str2 = c5307k4.f18174a;
        if (TextUtils.isEmpty(str2) || (c17252t1 = (C17252t1) c5144g0.f17488h.get(str2)) == null || c17252t1.m21710t() == 0) {
            binderC5218V0.m7635O3(c5143g, c5307k4);
            return;
        }
        C5327o0 c5327o0 = c5259c4.mo7589j().f18220H;
        String str3 = c5307k4.f18174a;
        c5327o0.m7867a(str3, "EES config found for");
        C5144G0 c5144g1 = c5259c4.f17986a;
        C5259c4.m7656t(c5144g1);
        C16930A c16930aM2135c = TextUtils.isEmpty(str3) ? null : c5144g1.f17490k.m2135c(str3);
        if (c16930aM2135c == null) {
            c5259c4.mo7589j().f18220H.m7867a(str3, "EES not loaded for");
            binderC5218V0.m7635O3(c5143g, c5307k4);
            return;
        }
        try {
            C5259c4.m7656t(c5301j4);
            HashMap mapM7753C = C5301j4.m7753C(c5143g.f17480b.m7426b0(), true);
            String strM6876q = C4569o.m6876q(str, C5130D1.f17441d, C5130D1.f17439b);
            if (strM6876q == null) {
                strM6876q = str;
            }
            zM20730b = c16930aM2135c.m20730b(new C17143e(strM6876q, c5143g.f17482d, mapM7753C));
        } catch (C17097Y unused) {
            c5259c4.mo7589j().f18224f.m7869c("EES error. appId, eventName", c5307k4.f18176b, str);
            zM20730b = false;
        }
        if (!zM20730b) {
            c5259c4.mo7589j().f18220H.m7867a(str, "EES was not applied to event");
            binderC5218V0.m7635O3(c5143g, c5307k4);
            return;
        }
        C17135d c17135d = c16930aM2135c.f54822c;
        boolean zEquals2 = c17135d.f55152b.equals(c17135d.f55151a);
        C17135d c17135d2 = c16930aM2135c.f54822c;
        if (zEquals2) {
            binderC5218V0.m7635O3(c5143g, c5307k4);
        } else {
            c5259c4.mo7589j().f18220H.m7867a(str, "EES edited event");
            C5259c4.m7656t(c5301j4);
            binderC5218V0.m7635O3(C5301j4.m7766r(c17135d2.f55152b), c5307k4);
        }
        if (c16930aM2135c.f54822c.f55153c.isEmpty()) {
            return;
        }
        for (C17143e c17143e : c17135d2.f55153c) {
            c5259c4.mo7589j().f18220H.m7867a(c17143e.f55161a, "EES logging created event");
            C5259c4.m7656t(c5301j4);
            binderC5218V0.m7635O3(C5301j4.m7766r(c17143e), c5307k4);
        }
    }
}
