package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4812s0 extends C4781k0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public InterfaceFutureC4801p0 f54165h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ScheduledFuture f54166j;

    @Override // com.google.android.gms.internal.play_billing.Y
    public final String d() {
        InterfaceFutureC4801p0 interfaceFutureC4801p0 = this.f54165h;
        ScheduledFuture scheduledFuture = this.f54166j;
        if (interfaceFutureC4801p0 == null) {
            return null;
        }
        String strC = F9.j.c("inputFuture=[", interfaceFutureC4801p0.toString(), "]");
        if (scheduledFuture != null) {
            long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
            if (delay > 0) {
                return strC + ", remaining delay=[" + delay + " ms]";
            }
        }
        return strC;
    }

    @Override // com.google.android.gms.internal.play_billing.Y
    public final void e() {
        InterfaceFutureC4801p0 interfaceFutureC4801p0 = this.f54165h;
        if ((this.f54097a instanceof T) & (interfaceFutureC4801p0 != null)) {
            Object obj = this.f54097a;
            interfaceFutureC4801p0.cancel((obj instanceof T) && ((T) obj).f54033a);
        }
        ScheduledFuture scheduledFuture = this.f54166j;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.f54165h = null;
        this.f54166j = null;
    }
}
