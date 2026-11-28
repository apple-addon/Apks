package p377s6;

import Ed.c;
import Fd.a;
import Hd.y;
import Hj.d;
import android.content.Context;
import com.google.android.gms.internal.play_billing.B2;
import com.google.android.gms.internal.play_billing.C;
import com.google.android.gms.internal.play_billing.C4818t2;
import com.google.android.gms.internal.play_billing.C4822u2;
import com.google.android.gms.internal.play_billing.C4834x2;
import com.google.android.gms.internal.play_billing.C4838y2;
import com.google.android.gms.internal.play_billing.F2;
import com.google.android.gms.internal.play_billing.H2;
import com.google.android.gms.internal.play_billing.J2;
import com.google.android.gms.internal.play_billing.K2;
import com.google.android.gms.internal.play_billing.L2;
import com.google.android.gms.internal.play_billing.R2;
import com.google.android.gms.internal.play_billing.V2;
import com.google.android.gms.internal.play_billing.W2;
import com.google.android.gms.internal.play_billing.X2;
import com.google.android.gms.internal.play_billing.d3;
import com.google.android.gms.internal.play_billing.f3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T implements P {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public L2 f75264b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final U f75265c;

    public T(Context context, L2 l10) {
        U u9 = new U();
        try {
            y.b(context);
            u9.f75267b = y.a().c(a.f4375e).a("PLAY_BILLING_LIBRARY", new c("proto"), new d(5));
        } catch (Throwable unused) {
            u9.f75266a = true;
        }
        this.f75265c = u9;
        this.f75264b = l10;
    }

    public final void a(C4822u2 c4822u2) {
        try {
            i(c4822u2, this.f75264b);
        } catch (Throwable unused) {
            C.h("BillingLogger");
        }
    }

    public final void b(C4822u2 c4822u2, int i10) {
        try {
            K2 k10 = (K2) this.f75264b.l();
            k10.e();
            L2.G((L2) k10.f54127b, i10);
            this.f75264b = (L2) k10.b();
            a(c4822u2);
        } catch (Throwable unused) {
            C.h("BillingLogger");
        }
    }

    public final void c(C4822u2 c4822u2, int i10, long j10) {
        try {
            K2 k10 = (K2) this.f75264b.l();
            k10.e();
            L2.G((L2) k10.f54127b, i10);
            L2 l10 = (L2) k10.b();
            this.f75264b = l10;
            if (j10 != 0) {
                K2 k11 = (K2) l10.l();
                k11.i(j10);
                l10 = (L2) k11.b();
            }
            i(c4822u2, l10);
        } catch (Throwable unused) {
            C.h("BillingLogger");
        }
    }

    public final void d(C4822u2 c4822u2, long j10, boolean z10) {
        L2 l10;
        try {
            C4818t2 c4818t2 = (C4818t2) c4822u2.l();
            R2 r10 = (R2) c4822u2.y().l();
            r10.e();
            V2.u((V2) r10.f54127b, z10);
            c4818t2.e();
            C4822u2.t((C4822u2) c4818t2.f54127b, (V2) r10.b());
            C4822u2 c4822u3 = (C4822u2) c4818t2.b();
            if (j10 == 0) {
                l10 = this.f75264b;
            } else {
                K2 k10 = (K2) this.f75264b.l();
                k10.i(j10);
                l10 = (L2) k10.b();
            }
            i(c4822u3, l10);
        } catch (Throwable unused) {
            C.h("BillingLogger");
        }
    }

    public final void e(C4822u2 c4822u2, int i10, long j10, boolean z10) {
        L2 l10;
        try {
            K2 k10 = (K2) this.f75264b.l();
            k10.e();
            L2.G((L2) k10.f54127b, i10);
            this.f75264b = (L2) k10.b();
            C4818t2 c4818t2 = (C4818t2) c4822u2.l();
            R2 r10 = (R2) c4822u2.y().l();
            r10.e();
            V2.u((V2) r10.f54127b, z10);
            c4818t2.e();
            C4822u2.t((C4822u2) c4818t2.f54127b, (V2) r10.b());
            C4822u2 c4822u3 = (C4822u2) c4818t2.b();
            if (j10 == 0) {
                l10 = this.f75264b;
            } else {
                K2 k11 = (K2) this.f75264b.l();
                k11.i(j10);
                l10 = (L2) k11.b();
            }
            i(c4822u3, l10);
        } catch (Throwable unused) {
            C.h("BillingLogger");
        }
    }

    public final void f(com.android.billingclient.api.d dVar, long j10) {
        L2 l10;
        try {
            H2 h2T = J2.t();
            h2T.e();
            J2.y((J2) h2T.f54127b, 4);
            F2 f10 = F2.IN_APP_BILLING_RESULT_UPDATE_ACTION;
            h2T.e();
            J2.u((J2) h2T.f54127b, f10);
            if (dVar != null) {
                C4838y2 c4838y2U = B2.u();
                c4838y2U.h(dVar.f37672a);
                String str = dVar.f37674c;
                c4838y2U.e();
                B2.w((B2) c4838y2U.f54127b, str);
                h2T.e();
                J2.v((J2) h2T.f54127b, (B2) c4838y2U.b());
            }
            W2 w2V = X2.v();
            if (j10 == 0) {
                l10 = this.f75264b;
            } else {
                K2 k10 = (K2) this.f75264b.l();
                k10.i(j10);
                l10 = (L2) k10.b();
            }
            w2V.g(l10);
            w2V.e();
            X2.z((X2) w2V.f54127b, (J2) h2T.b());
            this.f75265c.a((X2) w2V.b());
        } catch (Throwable unused) {
            C.h("BillingLogger");
        }
    }

    public final void g(d3 d3Var) {
        try {
            W2 w2V = X2.v();
            w2V.g(this.f75264b);
            H2 h2T = J2.t();
            h2T.e();
            J2.w((J2) h2T.f54127b);
            h2T.e();
            J2.y((J2) h2T.f54127b, 2);
            h2T.e();
            J2.x((J2) h2T.f54127b, d3Var);
            w2V.e();
            X2.z((X2) w2V.f54127b, (J2) h2T.b());
            this.f75265c.a((X2) w2V.b());
        } catch (Throwable unused) {
            C.h("BillingLogger");
        }
    }

    public final void h(f3 f3Var) {
        try {
            U u9 = this.f75265c;
            W2 w2V = X2.v();
            w2V.g(this.f75264b);
            w2V.e();
            X2.t((X2) w2V.f54127b, f3Var);
            u9.a((X2) w2V.b());
        } catch (Throwable unused) {
            C.h("BillingLogger");
        }
    }

    public final void i(C4822u2 c4822u2, L2 l10) {
        if (c4822u2 == null) {
            return;
        }
        try {
            W2 w2V = X2.v();
            w2V.g(l10);
            w2V.e();
            X2.w((X2) w2V.f54127b, c4822u2);
            this.f75265c.a((X2) w2V.b());
        } catch (Throwable unused) {
            C.h("BillingLogger");
        }
    }

    public final void j(C4834x2 c4834x2, L2 l10) {
        if (c4834x2 == null) {
            return;
        }
        try {
            W2 w2V = X2.v();
            w2V.g(l10);
            w2V.e();
            X2.x((X2) w2V.f54127b, c4834x2);
            this.f75265c.a((X2) w2V.b());
        } catch (Throwable unused) {
            C.h("BillingLogger");
        }
    }
}
