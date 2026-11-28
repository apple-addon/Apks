package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC4805q0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C4812s0 f54157a;

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceFutureC4801p0 interfaceFutureC4801p0;
        V v9;
        C4812s0 c4812s0 = this.f54157a;
        if (c4812s0 == null || (interfaceFutureC4801p0 = c4812s0.f54165h) == null) {
            return;
        }
        this.f54157a = null;
        if (interfaceFutureC4801p0.isDone()) {
            Object obj = c4812s0.f54097a;
            if (obj == null) {
                if (interfaceFutureC4801p0.isDone()) {
                    if (AbstractC4757e0.f54096g.f(c4812s0, null, Y.g(interfaceFutureC4801p0))) {
                        Y.j(c4812s0);
                        return;
                    }
                    return;
                }
                U u9 = new U(c4812s0, interfaceFutureC4801p0);
                if (AbstractC4757e0.f54096g.f(c4812s0, null, u9)) {
                    try {
                        interfaceFutureC4801p0.p(u9, EnumC4777j0.zza);
                        return;
                    } catch (Throwable th2) {
                        try {
                            v9 = new V(th2);
                        } catch (Error | Exception unused) {
                            v9 = V.f54042b;
                        }
                        AbstractC4757e0.f54096g.f(c4812s0, u9, v9);
                        return;
                    }
                }
                obj = c4812s0.f54097a;
            }
            if (obj instanceof T) {
                interfaceFutureC4801p0.cancel(((T) obj).f54033a);
                return;
            }
            return;
        }
        try {
            ScheduledFuture scheduledFuture = c4812s0.f54166j;
            c4812s0.f54166j = null;
            String str = "Timed out";
            if (scheduledFuture != null) {
                try {
                    long jAbs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                    if (jAbs > 10) {
                        str = "Timed out (timeout delayed by " + jAbs + " ms after scheduled time)";
                    }
                } catch (Throwable th3) {
                    if (AbstractC4757e0.f54096g.f(c4812s0, null, new V(new C4808r0(str)))) {
                        Y.j(c4812s0);
                    }
                    throw th3;
                }
            }
            if (AbstractC4757e0.f54096g.f(c4812s0, null, new V(new C4808r0(str + ": " + interfaceFutureC4801p0.toString())))) {
                Y.j(c4812s0);
            }
            interfaceFutureC4801p0.cancel(true);
        } catch (Throwable th4) {
            interfaceFutureC4801p0.cancel(true);
            throw th4;
        }
    }
}
