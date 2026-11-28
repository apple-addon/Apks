package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.measurement.internal.AppMeasurementDynamiteService.b f54218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.measurement.internal.AppMeasurementDynamiteService f54219b;

    public a(com.google.android.gms.measurement.internal.AppMeasurementDynamiteService r1, com.google.android.gms.measurement.internal.AppMeasurementDynamiteService.b r2) {
            r0 = this;
            r0.<init>()
            r0.f54218a = r2
            r0.f54219b = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r3 = this;
            com.google.android.gms.measurement.internal.AppMeasurementDynamiteService r0 = r3.f54219b
            Re.R0 r0 = r0.f54212f
            Re.I1 r0 = r0.f17574M
            Re.R0.e(r0)
            com.google.android.gms.measurement.internal.AppMeasurementDynamiteService$b r3 = r3.f54218a
            r0.g()
            r0.n()
            Re.E1 r1 = r0.f17426d
            if (r3 == r1) goto L1f
            if (r1 != 0) goto L19
            r1 = 1
            goto L1a
        L19:
            r1 = 0
        L1a:
            java.lang.String r2 = "EventInterceptor already set."
            p283ne.C5538m.j(r2, r1)
        L1f:
            r0.f17426d = r3
            return
    }
}
