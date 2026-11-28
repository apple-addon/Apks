package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC4789m0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceFutureC4801p0 f54131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p377s6.L f54132b;

    public RunnableC4789m0(InterfaceFutureC4801p0 interfaceFutureC4801p0, p377s6.L l) {
        this.f54131a = interfaceFutureC4801p0;
        this.f54132b = l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        Throwable thA;
        InterfaceFutureC4801p0 interfaceFutureC4801p0 = this.f54131a;
        boolean z10 = interfaceFutureC4801p0 instanceof AbstractC4816t0;
        p377s6.L l = this.f54132b;
        if (z10 && (thA = ((AbstractC4816t0) interfaceFutureC4801p0).a()) != null) {
            l.a(thA);
            return;
        }
        try {
            if (!interfaceFutureC4801p0.isDone()) {
                throw new IllegalStateException(C4819u.a("Future was expected to be done: %s", interfaceFutureC4801p0));
            }
            boolean z11 = false;
            Future future = interfaceFutureC4801p0;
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
                l.f75257b.run();
                return;
            }
            int iIntValue = num.intValue();
            com.android.billingclient.api.h hVar = l.f75258c;
            hVar.getClass();
            com.android.billingclient.api.d dVarA = com.android.billingclient.api.i.a(iIntValue, "Billing override value was set by a license tester.");
            hVar.P(l.f75259d, dVarA, A2.LICENSE_TESTER_BILLING_OVERRIDE);
            l.f75256a.accept(dVarA);
        } catch (ExecutionException e10) {
            l.a(e10.getCause());
        } catch (Throwable th3) {
            l.a(th3);
        }
    }

    public final String toString() {
        G1.a aVar = new G1.a(RunnableC4789m0.class.getSimpleName());
        O.A0 a10 = new O.A0();
        ((O.A0) aVar.f4535d).f13693b = a10;
        aVar.f4535d = a10;
        a10.f13692a = this.f54132b;
        return aVar.toString();
    }
}
