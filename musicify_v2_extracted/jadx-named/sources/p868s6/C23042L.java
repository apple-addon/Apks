package p868s6;

import com.android.billingclient.api.C10480h;
import com.android.billingclient.api.C10481i;
import com.google.android.gms.internal.play_billing.C17307C;
import com.google.android.gms.internal.play_billing.EnumC17302A2;
import java.util.Objects;
import java.util.concurrent.TimeoutException;
import p922w2.InterfaceC24286a;

/* JADX INFO: renamed from: s6.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23042L {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC24286a f76984a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Runnable f76985b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C10480h f76986c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f76987d;

    public C23042L(C10480h c10480h, int i10, InterfaceC24286a interfaceC24286a, Runnable runnable) {
        this.f76987d = i10;
        this.f76984a = interfaceC24286a;
        this.f76985b = runnable;
        Objects.requireNonNull(c10480h);
        this.f76986c = c10480h;
    }

    /* JADX INFO: renamed from: a */
    public final void m29368a(Throwable th2) {
        boolean z10 = th2 instanceof TimeoutException;
        C10480h c10480h = this.f76986c;
        if (z10) {
            c10480h.m15047P(28, C10481i.f38318F, EnumC17302A2.BILLING_OVERRIDE_SERVICE_CALL_TIMEOUT);
            C17307C.m21795h("BillingClientTesting");
        } else {
            c10480h.m15047P(28, C10481i.f38318F, EnumC17302A2.BILLING_OVERRIDE_SERVICE_CALL_EXCEPTION);
            C17307C.m21795h("BillingClientTesting");
        }
        this.f76985b.run();
    }
}
