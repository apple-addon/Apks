package p377s6;

import com.android.billingclient.api.d;
import com.google.android.gms.internal.play_billing.A2;
import com.google.android.gms.internal.play_billing.B2;
import com.google.android.gms.internal.play_billing.C;
import com.google.android.gms.internal.play_billing.C4818t2;
import com.google.android.gms.internal.play_billing.C4822u2;
import com.google.android.gms.internal.play_billing.C4830w2;
import com.google.android.gms.internal.play_billing.C4834x2;
import com.google.android.gms.internal.play_billing.C4838y2;
import com.google.android.gms.internal.play_billing.F2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f75262a = 0;

    static {
        int i10 = P.f75263a;
    }

    public static String a(Exception exc) {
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
            int i10 = C.f53942a;
            return str.length() > 40 ? str.substring(0, 40) : str;
        } catch (Throwable unused) {
            C.h("BillingLogger");
            return null;
        }
    }

    public static C4822u2 b(A2 a10, int i10, d dVar, String str, F2 f10) {
        try {
            C4838y2 c4838y2U = B2.u();
            c4838y2U.h(dVar.f37672a);
            String str2 = dVar.f37674c;
            c4838y2U.e();
            B2.w((B2) c4838y2U.f54127b, str2);
            int i11 = dVar.f37673b;
            if (i11 != 0) {
                c4838y2U.e();
                B2.y((B2) c4838y2U.f54127b, i11);
            }
            if (a10 != null) {
                c4838y2U.g(a10);
            }
            if (str != null) {
                c4838y2U.e();
                B2.v((B2) c4838y2U.f54127b, str);
            }
            C4818t2 c4818t2W = C4822u2.w();
            c4818t2W.g(c4838y2U);
            c4818t2W.i(i10);
            if (!f10.equals(F2.BROADCAST_ACTION_UNSPECIFIED)) {
                c4818t2W.e();
                C4822u2.z((C4822u2) c4818t2W.f54127b, f10);
            }
            return (C4822u2) c4818t2W.b();
        } catch (Throwable unused) {
            C.h("BillingLogger");
            return null;
        }
    }

    public static C4834x2 c(int i10, F2 f10) {
        try {
            C4830w2 c4830w2U = C4834x2.u();
            c4830w2U.e();
            C4834x2.t((C4834x2) c4830w2U.f54127b, i10);
            if (!f10.equals(F2.BROADCAST_ACTION_UNSPECIFIED)) {
                c4830w2U.e();
                C4834x2.w((C4834x2) c4830w2U.f54127b, f10);
            }
            return (C4834x2) c4830w2U.b();
        } catch (Exception unused) {
            C.h("BillingLogger");
            return null;
        }
    }
}
