package com.google.android.gms.internal.play_billing;

import com.android.billingclient.api.C10476d;
import com.android.billingclient.api.C10480h;
import com.android.billingclient.api.C10481i;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import p131G1.C1481a;
import p293O.C4142A0;
import p868s6.C23042L;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.m0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC17463m0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final InterfaceFutureC17478p0 f55576a;

    /* JADX INFO: renamed from: b */
    public final C23042L f55577b;

    public RunnableC17463m0(InterfaceFutureC17478p0 interfaceFutureC17478p0, C23042L c23042l) {
        this.f55576a = interfaceFutureC17478p0;
        this.f55577b = c23042l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        Throwable thMo22004a;
        InterfaceFutureC17478p0 interfaceFutureC17478p0 = this.f55576a;
        boolean z10 = interfaceFutureC17478p0 instanceof AbstractC17497t0;
        C23042L c23042l = this.f55577b;
        if (z10 && (thMo22004a = ((AbstractC17497t0) interfaceFutureC17478p0).mo22004a()) != null) {
            c23042l.m29368a(thMo22004a);
            return;
        }
        try {
            if (!interfaceFutureC17478p0.isDone()) {
                throw new IllegalStateException(C17500u.m22157a("Future was expected to be done: %s", interfaceFutureC17478p0));
            }
            boolean z11 = false;
            Future future = interfaceFutureC17478p0;
            while (true) {
                try {
                    obj = future.get();
                    break;
                } catch (InterruptedException unused) {
                    z11 = true;
                    future = future;
                } catch (Throwable th2) {
                    if (z11) {
                        Thread.currentThread().interrupt();
                    }
                    throw th2;
                }
            }
            if (z11) {
                Thread.currentThread().interrupt();
            }
            Integer num = (Integer) obj;
            if (num.intValue() <= 0) {
                c23042l.f76985b.run();
                return;
            }
            int iIntValue = num.intValue();
            C10480h c10480h = c23042l.f76986c;
            c10480h.getClass();
            C10476d c10476dM15050a = C10481i.m15050a(iIntValue, "Billing override value was set by a license tester.");
            c10480h.m15047P(c23042l.f76987d, c10476dM15050a, EnumC17302A2.LICENSE_TESTER_BILLING_OVERRIDE);
            c23042l.f76984a.accept(c10476dM15050a);
        } catch (ExecutionException e10) {
            c23042l.m29368a(e10.getCause());
        } catch (Throwable th3) {
            c23042l.m29368a(th3);
        }
    }

    public final String toString() {
        C1481a c1481a = new C1481a(RunnableC17463m0.class.getSimpleName());
        C4142A0 c4142a0 = new C4142A0();
        ((C4142A0) c1481a.f4555d).f13867b = c4142a0;
        c1481a.f4555d = c4142a0;
        c4142a0.f13866a = this.f55577b;
        return c1481a.toString();
    }
}
