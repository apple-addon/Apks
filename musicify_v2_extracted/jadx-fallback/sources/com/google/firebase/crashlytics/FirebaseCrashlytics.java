package com.google.firebase.crashlytics;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class FirebaseCrashlytics {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p443vg.z f55554a;

    public FirebaseCrashlytics(p443vg.z r1) {
            r0 = this;
            r0.<init>()
            r0.f55554a = r1
            return
    }

    public static com.google.firebase.crashlytics.FirebaseCrashlytics getInstance() {
            kg.f r0 = p229kg.f.c()
            java.lang.Class<com.google.firebase.crashlytics.FirebaseCrashlytics> r1 = com.google.firebase.crashlytics.FirebaseCrashlytics.class
            java.lang.Object r0 = r0.b(r1)
            com.google.firebase.crashlytics.FirebaseCrashlytics r0 = (com.google.firebase.crashlytics.FirebaseCrashlytics) r0
            if (r0 == 0) goto Lf
            return r0
        Lf:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "FirebaseCrashlytics component is not present."
            r0.<init>(r1)
            throw r0
    }

    public Ve.k<java.lang.Boolean> checkForUnsentReports() {
            r3 = this;
            vg.z r3 = r3.f55554a
            vg.u r3 = r3.f77872h
            java.util.concurrent.atomic.AtomicBoolean r0 = r3.f77854r
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r1, r2)
            if (r0 != 0) goto L15
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            Ve.F r3 = Ve.n.e(r3)
            return r3
        L15:
            Ve.l<java.lang.Boolean> r3 = r3.f77851o
            Ve.F r3 = r3.f24187a
            return r3
    }

    public void deleteUnsentReports() {
            r2 = this;
            vg.z r2 = r2.f55554a
            vg.u r2 = r2.f77872h
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            Ve.l<java.lang.Boolean> r1 = r2.f77852p
            r1.d(r0)
            Ve.l<java.lang.Void> r2 = r2.f77853q
            Ve.F r2 = r2.f24187a
            return
    }

    public boolean didCrashOnPreviousExecution() {
            r0 = this;
            vg.z r0 = r0.f55554a
            boolean r0 = r0.f77871g
            return r0
    }

    public boolean isCrashlyticsCollectionEnabled() {
            r0 = this;
            vg.z r0 = r0.f55554a
            vg.E r0 = r0.f77866b
            boolean r0 = r0.b()
            return r0
    }

    public void log(java.lang.String r5) {
            r4 = this;
            vg.z r4 = r4.f55554a
            long r0 = java.lang.System.currentTimeMillis()
            long r2 = r4.f77868d
            long r0 = r0 - r2
            wg.i r2 = r4.f77879p
            wg.b r2 = r2.f82338a
            vg.x r3 = new vg.x
            r3.<init>(r4, r0, r5)
            r2.a(r3)
            return
    }

    public void recordException(java.lang.Throwable r4) {
            r3 = this;
            if (r4 != 0) goto L3
            return
        L3:
            vg.z r3 = r3.f55554a
            java.util.Map r0 = java.util.Collections.EMPTY_MAP
            wg.i r1 = r3.f77879p
            wg.b r1 = r1.f82338a
            vg.w r2 = new vg.w
            r2.<init>(r3, r4, r0)
            r1.a(r2)
            return
    }

    public void recordException(java.lang.Throwable r3, p366rg.b r4) {
            r2 = this;
            if (r3 != 0) goto L3
            return
        L3:
            java.util.HashMap r4 = r4.f75138a
            vg.z r2 = r2.f55554a
            wg.i r0 = r2.f77879p
            wg.b r0 = r0.f82338a
            vg.w r1 = new vg.w
            r1.<init>(r2, r3, r4)
            r0.a(r1)
            return
    }

    public void sendUnsentReports() {
            r2 = this;
            vg.z r2 = r2.f55554a
            vg.u r2 = r2.f77872h
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            Ve.l<java.lang.Boolean> r1 = r2.f77852p
            r1.d(r0)
            Ve.l<java.lang.Void> r2 = r2.f77853q
            Ve.F r2 = r2.f24187a
            return
    }

    public void setCrashlyticsCollectionEnabled(java.lang.Boolean r1) {
            r0 = this;
            vg.z r0 = r0.f55554a
            r0.b(r1)
            return
    }

    public void setCrashlyticsCollectionEnabled(boolean r1) {
            r0 = this;
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            vg.z r0 = r0.f55554a
            r0.b(r1)
            return
    }

    public void setCustomKey(java.lang.String r1, double r2) {
            r0 = this;
            vg.z r0 = r0.f55554a
            java.lang.String r2 = java.lang.Double.toString(r2)
            r0.c(r1, r2)
            return
    }

    public void setCustomKey(java.lang.String r1, float r2) {
            r0 = this;
            vg.z r0 = r0.f55554a
            java.lang.String r2 = java.lang.Float.toString(r2)
            r0.c(r1, r2)
            return
    }

    public void setCustomKey(java.lang.String r1, int r2) {
            r0 = this;
            vg.z r0 = r0.f55554a
            java.lang.String r2 = java.lang.Integer.toString(r2)
            r0.c(r1, r2)
            return
    }

    public void setCustomKey(java.lang.String r1, long r2) {
            r0 = this;
            vg.z r0 = r0.f55554a
            java.lang.String r2 = java.lang.Long.toString(r2)
            r0.c(r1, r2)
            return
    }

    public void setCustomKey(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            vg.z r0 = r0.f55554a
            r0.c(r1, r2)
            return
    }

    public void setCustomKey(java.lang.String r1, boolean r2) {
            r0 = this;
            vg.z r0 = r0.f55554a
            java.lang.String r2 = java.lang.Boolean.toString(r2)
            r0.c(r1, r2)
            return
    }

    public void setCustomKeys(p366rg.b r4) {
            r3 = this;
            java.util.HashMap r4 = r4.f75138a
            vg.z r3 = r3.f55554a
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L17
            wg.i r0 = r3.f77879p
            wg.b r0 = r0.f82338a
            J3.N0 r1 = new J3.N0
            r2 = 1
            r1.<init>(r3, r2, r4)
            r0.a(r1)
        L17:
            return
    }

    public void setUserId(java.lang.String r4) {
            r3 = this;
            vg.z r3 = r3.f55554a
            wg.i r0 = r3.f77879p
            wg.b r0 = r0.f82338a
            J4.g1 r1 = new J4.g1
            r2 = 3
            r1.<init>(r3, r2, r4)
            r0.a(r1)
            return
    }
}
