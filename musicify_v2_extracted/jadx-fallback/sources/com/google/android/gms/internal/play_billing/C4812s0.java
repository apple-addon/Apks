package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4812s0 extends com.google.android.gms.internal.play_billing.C4781k0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.google.android.gms.internal.play_billing.InterfaceFutureC4801p0 f54165h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public java.util.concurrent.ScheduledFuture f54166j;

    @Override // com.google.android.gms.internal.play_billing.Y
    public final java.lang.String d() {
            r5 = this;
            com.google.android.gms.internal.play_billing.p0 r0 = r5.f54165h
            java.util.concurrent.ScheduledFuture r5 = r5.f54166j
            if (r0 == 0) goto L3b
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "inputFuture=["
            java.lang.String r2 = "]"
            java.lang.String r0 = F9.j.c(r1, r0, r2)
            if (r5 == 0) goto L3a
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.MILLISECONDS
            long r1 = r5.getDelay(r1)
            r3 = 0
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 <= 0) goto L3a
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r0)
            java.lang.String r0 = ", remaining delay=["
            r5.append(r0)
            r5.append(r1)
            java.lang.String r0 = " ms]"
            r5.append(r0)
            java.lang.String r5 = r5.toString()
            return r5
        L3a:
            return r0
        L3b:
            r5 = 0
            return r5
    }

    @Override // com.google.android.gms.internal.play_billing.Y
    public final void e() {
            r5 = this;
            com.google.android.gms.internal.play_billing.p0 r0 = r5.f54165h
            java.lang.Object r1 = r5.f54097a
            boolean r1 = r1 instanceof com.google.android.gms.internal.play_billing.T
            r2 = 1
            r3 = 0
            if (r0 == 0) goto Lc
            r4 = r2
            goto Ld
        Lc:
            r4 = r3
        Ld:
            r1 = r1 & r4
            if (r1 == 0) goto L21
            java.lang.Object r1 = r5.f54097a
            boolean r4 = r1 instanceof com.google.android.gms.internal.play_billing.T
            if (r4 == 0) goto L1d
            com.google.android.gms.internal.play_billing.T r1 = (com.google.android.gms.internal.play_billing.T) r1
            boolean r1 = r1.f54033a
            if (r1 == 0) goto L1d
            goto L1e
        L1d:
            r2 = r3
        L1e:
            r0.cancel(r2)
        L21:
            java.util.concurrent.ScheduledFuture r0 = r5.f54166j
            if (r0 == 0) goto L28
            r0.cancel(r3)
        L28:
            r0 = 0
            r5.f54165h = r0
            r5.f54166j = r0
            return
    }
}
