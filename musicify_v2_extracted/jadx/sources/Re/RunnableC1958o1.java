package Re;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C4580d;
import com.google.android.gms.internal.measurement.C4587e;
import com.google.android.gms.internal.measurement.C4693t1;
import com.google.firebase.messaging.Constants;
import java.util.HashMap;

/* JADX INFO: renamed from: Re.o1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1958o1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ G f18033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k4 f18034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ V0 f18035c;

    public RunnableC1958o1(V0 v9, G g10, k4 k4Var) {
        this.f18033a = g10;
        this.f18034b = k4Var;
        this.f18035c = v9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        C4693t1 c4693t1;
        boolean zB;
        F f10;
        V0 v9 = this.f18035c;
        v9.getClass();
        G g10 = this.f18033a;
        boolean zEquals = Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN.equals(g10.f17259a);
        c4 c4Var = v9.f17654f;
        if (zEquals && (f10 = g10.f17260b) != null) {
            Bundle bundle = f10.f17241a;
            if (bundle.size() != 0) {
                String string = bundle.getString("_cis");
                if ("referrer broadcast".equals(string) || "referrer API".equals(string)) {
                    c4Var.j().f17996x.a(g10.toString(), "Event has been filtered ");
                    g10 = new G("_cmpx", g10.f17260b, g10.f17261c, g10.f17262d);
                }
            }
        }
        String str = g10.f17259a;
        G0 g11 = c4Var.f17756a;
        j4 j4Var = c4Var.f17768g;
        c4.t(g11);
        k4 k4Var = this.f18034b;
        String str2 = k4Var.f17942a;
        if (TextUtils.isEmpty(str2) || (c4693t1 = (C4693t1) g11.f17268h.get(str2)) == null || c4693t1.t() == 0) {
            v9.O3(g10, k4Var);
            return;
        }
        C1957o0 c1957o0 = c4Var.j().f17987H;
        String str3 = k4Var.f17942a;
        c1957o0.a(str3, "EES config found for");
        G0 g12 = c4Var.f17756a;
        c4.t(g12);
        com.google.android.gms.internal.measurement.A aC = TextUtils.isEmpty(str3) ? null : g12.f17270k.c(str3);
        if (aC == null) {
            c4Var.j().f17987H.a(str3, "EES not loaded for");
            v9.O3(g10, k4Var);
            return;
        }
        try {
            c4.t(j4Var);
            HashMap mapC = j4.C(g10.f17260b.b0(), true);
            String strQ = P0.o.q(str, D1.f17222d, D1.f17220b);
            if (strQ == null) {
                strQ = str;
            }
            zB = aC.b(new C4587e(strQ, g10.f17262d, mapC));
        } catch (com.google.android.gms.internal.measurement.Y unused) {
            c4Var.j().f17991f.c("EES error. appId, eventName", k4Var.f17944b, str);
            zB = false;
        }
        if (!zB) {
            c4Var.j().f17987H.a(str, "EES was not applied to event");
            v9.O3(g10, k4Var);
            return;
        }
        C4580d c4580d = aC.f53381c;
        boolean zEquals2 = c4580d.f53708b.equals(c4580d.f53707a);
        C4580d c4580d2 = aC.f53381c;
        if (zEquals2) {
            v9.O3(g10, k4Var);
        } else {
            c4Var.j().f17987H.a(str, "EES edited event");
            c4.t(j4Var);
            v9.O3(j4.r(c4580d2.f53708b), k4Var);
        }
        if (aC.f53381c.f53709c.isEmpty()) {
            return;
        }
        for (C4587e c4587e : c4580d2.f53709c) {
            c4Var.j().f17987H.a(c4587e.f53717a, "EES logging created event");
            c4.t(j4Var);
            v9.O3(j4.r(c4587e), k4Var);
        }
    }
}
