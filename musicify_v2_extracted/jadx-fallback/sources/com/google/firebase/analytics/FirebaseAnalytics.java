package com.google.firebase.analytics;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class FirebaseAnalytics {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile com.google.firebase.analytics.FirebaseAnalytics f55544b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.internal.measurement.C0 f55545a;

    public FirebaseAnalytics(com.google.android.gms.internal.measurement.C0 r1) {
            r0 = this;
            r0.<init>()
            p283ne.C5538m.h(r1)
            r0.f55545a = r1
            return
    }

    @androidx.annotation.Keep
    public static com.google.firebase.analytics.FirebaseAnalytics getInstance(android.content.Context r2) {
            com.google.firebase.analytics.FirebaseAnalytics r0 = com.google.firebase.analytics.FirebaseAnalytics.f55544b
            if (r0 != 0) goto L1e
            java.lang.Class<com.google.firebase.analytics.FirebaseAnalytics> r0 = com.google.firebase.analytics.FirebaseAnalytics.class
            monitor-enter(r0)
            com.google.firebase.analytics.FirebaseAnalytics r1 = com.google.firebase.analytics.FirebaseAnalytics.f55544b     // Catch: java.lang.Throwable -> L18
            if (r1 != 0) goto L1a
            r1 = 0
            com.google.android.gms.internal.measurement.C0 r2 = com.google.android.gms.internal.measurement.C0.a(r2, r1)     // Catch: java.lang.Throwable -> L18
            com.google.firebase.analytics.FirebaseAnalytics r1 = new com.google.firebase.analytics.FirebaseAnalytics     // Catch: java.lang.Throwable -> L18
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L18
            com.google.firebase.analytics.FirebaseAnalytics.f55544b = r1     // Catch: java.lang.Throwable -> L18
            goto L1a
        L18:
            r2 = move-exception
            goto L1c
        L1a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L18
            goto L1e
        L1c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L18
            throw r2
        L1e:
            com.google.firebase.analytics.FirebaseAnalytics r2 = com.google.firebase.analytics.FirebaseAnalytics.f55544b
            return r2
    }

    @androidx.annotation.Keep
    public static Re.InterfaceC1978s2 getScionFrontendApiImplementation(android.content.Context r0, android.os.Bundle r1) {
            com.google.android.gms.internal.measurement.C0 r0 = com.google.android.gms.internal.measurement.C0.a(r0, r1)
            if (r0 != 0) goto L8
            r0 = 0
            return r0
        L8:
            lg.a r1 = new lg.a
            r1.<init>(r0)
            return r1
    }

    @androidx.annotation.Keep
    public final java.lang.String getFirebaseInstanceId() {
            r3 = this;
            java.lang.Object r3 = Qg.f.f15835m     // Catch: java.lang.InterruptedException -> L1d java.util.concurrent.ExecutionException -> L1f java.util.concurrent.TimeoutException -> L27
            kg.f r3 = p229kg.f.c()     // Catch: java.lang.InterruptedException -> L1d java.util.concurrent.ExecutionException -> L1f java.util.concurrent.TimeoutException -> L27
            java.lang.Class<Qg.g> r0 = Qg.g.class
            java.lang.Object r3 = r3.b(r0)     // Catch: java.lang.InterruptedException -> L1d java.util.concurrent.ExecutionException -> L1f java.util.concurrent.TimeoutException -> L27
            Qg.f r3 = (Qg.f) r3     // Catch: java.lang.InterruptedException -> L1d java.util.concurrent.ExecutionException -> L1f java.util.concurrent.TimeoutException -> L27
            Ve.F r3 = r3.getId()     // Catch: java.lang.InterruptedException -> L1d java.util.concurrent.ExecutionException -> L1f java.util.concurrent.TimeoutException -> L27
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.InterruptedException -> L1d java.util.concurrent.ExecutionException -> L1f java.util.concurrent.TimeoutException -> L27
            r1 = 30000(0x7530, double:1.4822E-319)
            java.lang.Object r3 = Ve.n.b(r3, r1, r0)     // Catch: java.lang.InterruptedException -> L1d java.util.concurrent.ExecutionException -> L1f java.util.concurrent.TimeoutException -> L27
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.InterruptedException -> L1d java.util.concurrent.ExecutionException -> L1f java.util.concurrent.TimeoutException -> L27
            return r3
        L1d:
            r3 = move-exception
            goto L21
        L1f:
            r3 = move-exception
            goto L2f
        L21:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r3)
            throw r0
        L27:
            java.lang.IllegalThreadStateException r3 = new java.lang.IllegalThreadStateException
            java.lang.String r0 = "Firebase Installations getId Task has timed out."
            r3.<init>(r0)
            throw r3
        L2f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.Throwable r3 = r3.getCause()
            r0.<init>(r3)
            throw r0
    }

    @androidx.annotation.Keep
    @java.lang.Deprecated
    public final void setCurrentScreen(android.app.Activity r2, java.lang.String r3, java.lang.String r4) {
            r1 = this;
            com.google.android.gms.internal.measurement.C0 r1 = r1.f55545a
            r1.getClass()
            com.google.android.gms.internal.measurement.A0 r2 = com.google.android.gms.internal.measurement.A0.a0(r2)
            com.google.android.gms.internal.measurement.J0 r0 = new com.google.android.gms.internal.measurement.J0
            r0.<init>(r1, r2, r3, r4)
            r1.b(r0)
            return
    }
}
