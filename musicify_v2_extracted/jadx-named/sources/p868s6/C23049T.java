package p868s6;

import android.content.Context;
import com.android.billingclient.api.C10476d;
import com.google.android.gms.internal.play_billing.C17306B2;
import com.google.android.gms.internal.play_billing.C17307C;
import com.google.android.gms.internal.play_billing.C17330H2;
import com.google.android.gms.internal.play_billing.C17338J2;
import com.google.android.gms.internal.play_billing.C17342K2;
import com.google.android.gms.internal.play_billing.C17346L2;
import com.google.android.gms.internal.play_billing.C17369R2;
import com.google.android.gms.internal.play_billing.C17385V2;
import com.google.android.gms.internal.play_billing.C17389W2;
import com.google.android.gms.internal.play_billing.C17393X2;
import com.google.android.gms.internal.play_billing.C17421d3;
import com.google.android.gms.internal.play_billing.C17431f3;
import com.google.android.gms.internal.play_billing.C17499t2;
import com.google.android.gms.internal.play_billing.C17503u2;
import com.google.android.gms.internal.play_billing.C17515x2;
import com.google.android.gms.internal.play_billing.C17519y2;
import com.google.android.gms.internal.play_billing.EnumC17322F2;
import p101Ed.C1061c;
import p122Fd.C1414a;
import p163Hd.C1962y;
import p169Hj.C2038d;

/* JADX INFO: renamed from: s6.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23049T implements InterfaceC23046P {

    /* JADX INFO: renamed from: b */
    public C17346L2 f76992b;

    /* JADX INFO: renamed from: c */
    public final C23050U f76993c;

    public C23049T(Context context, C17346L2 c17346l2) {
        C23050U c23050u = new C23050U();
        try {
            C1962y.m3270b(context);
            c23050u.f76995b = C1962y.m3269a().m3271c(C1414a.f4395e).mo1788a("PLAY_BILLING_LIBRARY", new C1061c("proto"), new C2038d(5));
        } catch (Throwable unused) {
            c23050u.f76994a = true;
        }
        this.f76993c = c23050u;
        this.f76992b = c17346l2;
    }

    /* JADX INFO: renamed from: a */
    public final void m29376a(C17503u2 c17503u2) {
        try {
            m29384i(c17503u2, this.f76992b);
        } catch (Throwable unused) {
            C17307C.m21795h("BillingLogger");
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m29377b(C17503u2 c17503u2, int i10) {
        try {
            C17342K2 c17342k2 = (C17342K2) this.f76992b.m22136l();
            c17342k2.m22112e();
            C17346L2.m21856G((C17346L2) c17342k2.f55572b, i10);
            this.f76992b = (C17346L2) c17342k2.m22110b();
            m29376a(c17503u2);
        } catch (Throwable unused) {
            C17307C.m21795h("BillingLogger");
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m29378c(C17503u2 c17503u2, int i10, long j10) {
        try {
            C17342K2 c17342k2 = (C17342K2) this.f76992b.m22136l();
            c17342k2.m22112e();
            C17346L2.m21856G((C17346L2) c17342k2.f55572b, i10);
            C17346L2 c17346l2 = (C17346L2) c17342k2.m22110b();
            this.f76992b = c17346l2;
            if (j10 != 0) {
                C17342K2 c17342k3 = (C17342K2) c17346l2.m22136l();
                c17342k3.m21840i(j10);
                c17346l2 = (C17346L2) c17342k3.m22110b();
            }
            m29384i(c17503u2, c17346l2);
        } catch (Throwable unused) {
            C17307C.m21795h("BillingLogger");
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m29379d(C17503u2 c17503u2, long j10, boolean z10) {
        C17346L2 c17346l2;
        try {
            C17499t2 c17499t2 = (C17499t2) c17503u2.m22136l();
            C17369R2 c17369r2 = (C17369R2) c17503u2.m22167y().m22136l();
            c17369r2.m22112e();
            C17385V2.m21964u((C17385V2) c17369r2.f55572b, z10);
            c17499t2.m22112e();
            C17503u2.m22161t((C17503u2) c17499t2.f55572b, (C17385V2) c17369r2.m22110b());
            C17503u2 c17503u3 = (C17503u2) c17499t2.m22110b();
            if (j10 == 0) {
                c17346l2 = this.f76992b;
            } else {
                C17342K2 c17342k2 = (C17342K2) this.f76992b.m22136l();
                c17342k2.m21840i(j10);
                c17346l2 = (C17346L2) c17342k2.m22110b();
            }
            m29384i(c17503u3, c17346l2);
        } catch (Throwable unused) {
            C17307C.m21795h("BillingLogger");
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m29380e(C17503u2 c17503u2, int i10, long j10, boolean z10) {
        C17346L2 c17346l2;
        try {
            C17342K2 c17342k2 = (C17342K2) this.f76992b.m22136l();
            c17342k2.m22112e();
            C17346L2.m21856G((C17346L2) c17342k2.f55572b, i10);
            this.f76992b = (C17346L2) c17342k2.m22110b();
            C17499t2 c17499t2 = (C17499t2) c17503u2.m22136l();
            C17369R2 c17369r2 = (C17369R2) c17503u2.m22167y().m22136l();
            c17369r2.m22112e();
            C17385V2.m21964u((C17385V2) c17369r2.f55572b, z10);
            c17499t2.m22112e();
            C17503u2.m22161t((C17503u2) c17499t2.f55572b, (C17385V2) c17369r2.m22110b());
            C17503u2 c17503u3 = (C17503u2) c17499t2.m22110b();
            if (j10 == 0) {
                c17346l2 = this.f76992b;
            } else {
                C17342K2 c17342k3 = (C17342K2) this.f76992b.m22136l();
                c17342k3.m21840i(j10);
                c17346l2 = (C17346L2) c17342k3.m22110b();
            }
            m29384i(c17503u3, c17346l2);
        } catch (Throwable unused) {
            C17307C.m21795h("BillingLogger");
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m29381f(C10476d c10476d, long j10) {
        C17346L2 c17346l2;
        try {
            C17330H2 c17330h2M21827t = C17338J2.m21827t();
            c17330h2M21827t.m22112e();
            C17338J2.m21832y((C17338J2) c17330h2M21827t.f55572b, 4);
            EnumC17322F2 enumC17322F2 = EnumC17322F2.IN_APP_BILLING_RESULT_UPDATE_ACTION;
            c17330h2M21827t.m22112e();
            C17338J2.m21828u((C17338J2) c17330h2M21827t.f55572b, enumC17322F2);
            if (c10476d != null) {
                C17519y2 c17519y2M21782u = C17306B2.m21782u();
                c17519y2M21782u.m22181h(c10476d.f38263a);
                String str = c10476d.f38265c;
                c17519y2M21782u.m22112e();
                C17306B2.m21784w((C17306B2) c17519y2M21782u.f55572b, str);
                c17330h2M21827t.m22112e();
                C17338J2.m21829v((C17338J2) c17330h2M21827t.f55572b, (C17306B2) c17519y2M21782u.m22110b());
            }
            C17389W2 c17389w2M21993v = C17393X2.m21993v();
            if (j10 == 0) {
                c17346l2 = this.f76992b;
            } else {
                C17342K2 c17342k2 = (C17342K2) this.f76992b.m22136l();
                c17342k2.m21840i(j10);
                c17346l2 = (C17346L2) c17342k2.m22110b();
            }
            c17389w2M21993v.m21988g(c17346l2);
            c17389w2M21993v.m22112e();
            C17393X2.m21997z((C17393X2) c17389w2M21993v.f55572b, (C17338J2) c17330h2M21827t.m22110b());
            this.f76993c.m29386a((C17393X2) c17389w2M21993v.m22110b());
        } catch (Throwable unused) {
            C17307C.m21795h("BillingLogger");
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m29382g(C17421d3 c17421d3) {
        try {
            C17389W2 c17389w2M21993v = C17393X2.m21993v();
            c17389w2M21993v.m21988g(this.f76992b);
            C17330H2 c17330h2M21827t = C17338J2.m21827t();
            c17330h2M21827t.m22112e();
            C17338J2.m21830w((C17338J2) c17330h2M21827t.f55572b);
            c17330h2M21827t.m22112e();
            C17338J2.m21832y((C17338J2) c17330h2M21827t.f55572b, 2);
            c17330h2M21827t.m22112e();
            C17338J2.m21831x((C17338J2) c17330h2M21827t.f55572b, c17421d3);
            c17389w2M21993v.m22112e();
            C17393X2.m21997z((C17393X2) c17389w2M21993v.f55572b, (C17338J2) c17330h2M21827t.m22110b());
            this.f76993c.m29386a((C17393X2) c17389w2M21993v.m22110b());
        } catch (Throwable unused) {
            C17307C.m21795h("BillingLogger");
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m29383h(C17431f3 c17431f3) {
        try {
            C23050U c23050u = this.f76993c;
            C17389W2 c17389w2M21993v = C17393X2.m21993v();
            c17389w2M21993v.m21988g(this.f76992b);
            c17389w2M21993v.m22112e();
            C17393X2.m21991t((C17393X2) c17389w2M21993v.f55572b, c17431f3);
            c23050u.m29386a((C17393X2) c17389w2M21993v.m22110b());
        } catch (Throwable unused) {
            C17307C.m21795h("BillingLogger");
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m29384i(C17503u2 c17503u2, C17346L2 c17346l2) {
        if (c17503u2 == null) {
            return;
        }
        try {
            C17389W2 c17389w2M21993v = C17393X2.m21993v();
            c17389w2M21993v.m21988g(c17346l2);
            c17389w2M21993v.m22112e();
            C17393X2.m21994w((C17393X2) c17389w2M21993v.f55572b, c17503u2);
            this.f76993c.m29386a((C17393X2) c17389w2M21993v.m22110b());
        } catch (Throwable unused) {
            C17307C.m21795h("BillingLogger");
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m29385j(C17515x2 c17515x2, C17346L2 c17346l2) {
        if (c17515x2 == null) {
            return;
        }
        try {
            C17389W2 c17389w2M21993v = C17393X2.m21993v();
            c17389w2M21993v.m21988g(c17346l2);
            c17389w2M21993v.m22112e();
            C17393X2.m21995x((C17393X2) c17389w2M21993v.f55572b, c17515x2);
            this.f76993c.m29386a((C17393X2) c17389w2M21993v.m22110b());
        } catch (Throwable unused) {
            C17307C.m21795h("BillingLogger");
        }
    }
}
