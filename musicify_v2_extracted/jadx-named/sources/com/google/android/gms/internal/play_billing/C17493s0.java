package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p118F9.C1364j;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.s0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17493s0 extends C17453k0 {

    /* JADX INFO: renamed from: h */
    public InterfaceFutureC17478p0 f55610h;

    /* JADX INFO: renamed from: j */
    public ScheduledFuture f55611j;

    @Override // com.google.android.gms.internal.play_billing.AbstractC17394Y
    /* JADX INFO: renamed from: d */
    public final String mo22005d() {
        InterfaceFutureC17478p0 interfaceFutureC17478p0 = this.f55610h;
        ScheduledFuture scheduledFuture = this.f55611j;
        if (interfaceFutureC17478p0 == null) {
            return null;
        }
        String strM2297c = C1364j.m2297c("inputFuture=[", interfaceFutureC17478p0.toString(), "]");
        if (scheduledFuture != null) {
            long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
            if (delay > 0) {
                return strM2297c + ", remaining delay=[" + delay + " ms]";
            }
        }
        return strM2297c;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17394Y
    /* JADX INFO: renamed from: e */
    public final void mo22006e() {
        InterfaceFutureC17478p0 interfaceFutureC17478p0 = this.f55610h;
        if ((this.f55542a instanceof C17374T) & (interfaceFutureC17478p0 != null)) {
            Object obj = this.f55542a;
            interfaceFutureC17478p0.cancel((obj instanceof C17374T) && ((C17374T) obj).f55478a);
        }
        ScheduledFuture scheduledFuture = this.f55611j;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.f55610h = null;
        this.f55611j = null;
    }
}
