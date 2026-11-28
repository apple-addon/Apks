package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.q0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC17483q0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public C17493s0 f55602a;

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceFutureC17478p0 interfaceFutureC17478p0;
        C17382V c17382v;
        C17493s0 c17493s0 = this.f55602a;
        if (c17493s0 == null || (interfaceFutureC17478p0 = c17493s0.f55610h) == null) {
            return;
        }
        this.f55602a = null;
        if (interfaceFutureC17478p0.isDone()) {
            Object obj = c17493s0.f55542a;
            if (obj == null) {
                if (interfaceFutureC17478p0.isDone()) {
                    if (AbstractC17423e0.f55541g.mo22015f(c17493s0, null, AbstractC17394Y.m22000g(interfaceFutureC17478p0))) {
                        AbstractC17394Y.m22002j(c17493s0);
                        return;
                    }
                    return;
                }
                RunnableC17378U runnableC17378U = new RunnableC17378U(c17493s0, interfaceFutureC17478p0);
                if (AbstractC17423e0.f55541g.mo22015f(c17493s0, null, runnableC17378U)) {
                    try {
                        interfaceFutureC17478p0.mo22008p(runnableC17378U, EnumC17448j0.zza);
                        return;
                    } catch (Throwable th2) {
                        try {
                            c17382v = new C17382V(th2);
                        } catch (Error | Exception unused) {
                            c17382v = C17382V.f55487b;
                        }
                        AbstractC17423e0.f55541g.mo22015f(c17493s0, runnableC17378U, c17382v);
                        return;
                    }
                }
                obj = c17493s0.f55542a;
            }
            if (obj instanceof C17374T) {
                interfaceFutureC17478p0.cancel(((C17374T) obj).f55478a);
                return;
            }
            return;
        }
        try {
            ScheduledFuture scheduledFuture = c17493s0.f55611j;
            c17493s0.f55611j = null;
            String str = "Timed out";
            if (scheduledFuture != null) {
                try {
                    long jAbs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                    if (jAbs > 10) {
                        str = "Timed out (timeout delayed by " + jAbs + " ms after scheduled time)";
                    }
                } catch (Throwable th3) {
                    if (AbstractC17423e0.f55541g.mo22015f(c17493s0, null, new C17382V(new C17488r0(str)))) {
                        AbstractC17394Y.m22002j(c17493s0);
                    }
                    throw th3;
                }
            }
            if (AbstractC17423e0.f55541g.mo22015f(c17493s0, null, new C17382V(new C17488r0(str + ": " + interfaceFutureC17478p0.toString())))) {
                AbstractC17394Y.m22002j(c17493s0);
            }
            interfaceFutureC17478p0.cancel(true);
        } catch (Throwable th4) {
            interfaceFutureC17478p0.cancel(true);
            throw th4;
        }
    }
}
