package p868s6;

import com.android.billingclient.api.C10476d;
import com.google.android.gms.internal.play_billing.C17306B2;
import com.google.android.gms.internal.play_billing.C17307C;
import com.google.android.gms.internal.play_billing.C17499t2;
import com.google.android.gms.internal.play_billing.C17503u2;
import com.google.android.gms.internal.play_billing.C17511w2;
import com.google.android.gms.internal.play_billing.C17515x2;
import com.google.android.gms.internal.play_billing.C17519y2;
import com.google.android.gms.internal.play_billing.EnumC17302A2;
import com.google.android.gms.internal.play_billing.EnumC17322F2;

/* JADX INFO: renamed from: s6.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C23045O {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f76990a = 0;

    static {
        int i10 = InterfaceC23046P.f76991a;
    }

    /* JADX INFO: renamed from: a */
    public static String m29369a(Exception exc) {
        if (exc == null) {
            return null;
        }
        try {
            String simpleName = exc.getClass().getSimpleName();
            String message = exc.getMessage();
            if (message == null) {
                message = "";
            }
            String str = simpleName + ":" + message;
            int i10 = C17307C.f55387a;
            return str.length() > 40 ? str.substring(0, 40) : str;
        } catch (Throwable unused) {
            C17307C.m21795h("BillingLogger");
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static C17503u2 m29370b(EnumC17302A2 enumC17302A2, int i10, C10476d c10476d, String str, EnumC17322F2 enumC17322F2) {
        try {
            C17519y2 c17519y2M21782u = C17306B2.m21782u();
            c17519y2M21782u.m22181h(c10476d.f38263a);
            String str2 = c10476d.f38265c;
            c17519y2M21782u.m22112e();
            C17306B2.m21784w((C17306B2) c17519y2M21782u.f55572b, str2);
            int i11 = c10476d.f38264b;
            if (i11 != 0) {
                c17519y2M21782u.m22112e();
                C17306B2.m21786y((C17306B2) c17519y2M21782u.f55572b, i11);
            }
            if (enumC17302A2 != null) {
                c17519y2M21782u.m22180g(enumC17302A2);
            }
            if (str != null) {
                c17519y2M21782u.m22112e();
                C17306B2.m21783v((C17306B2) c17519y2M21782u.f55572b, str);
            }
            C17499t2 c17499t2M22164w = C17503u2.m22164w();
            c17499t2M22164w.m22154g(c17519y2M21782u);
            c17499t2M22164w.m22156i(i10);
            if (!enumC17322F2.equals(EnumC17322F2.BROADCAST_ACTION_UNSPECIFIED)) {
                c17499t2M22164w.m22112e();
                C17503u2.m22166z((C17503u2) c17499t2M22164w.f55572b, enumC17322F2);
            }
            return (C17503u2) c17499t2M22164w.m22110b();
        } catch (Throwable unused) {
            C17307C.m21795h("BillingLogger");
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static C17515x2 m29371c(int i10, EnumC17322F2 enumC17322F2) {
        try {
            C17511w2 c17511w2M22172u = C17515x2.m22172u();
            c17511w2M22172u.m22112e();
            C17515x2.m22171t((C17515x2) c17511w2M22172u.f55572b, i10);
            if (!enumC17322F2.equals(EnumC17322F2.BROADCAST_ACTION_UNSPECIFIED)) {
                c17511w2M22172u.m22112e();
                C17515x2.m22173w((C17515x2) c17511w2M22172u.f55572b, enumC17322F2);
            }
            return (C17515x2) c17511w2M22172u.m22110b();
        } catch (Exception unused) {
            C17307C.m21795h("BillingLogger");
            return null;
        }
    }
}
