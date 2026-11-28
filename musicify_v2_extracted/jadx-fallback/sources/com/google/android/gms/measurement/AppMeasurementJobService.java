package com.google.android.gms.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@android.annotation.TargetApi(24)
public final class AppMeasurementJobService extends android.app.job.JobService implements Re.InterfaceC2009y3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Re.C1994v3<com.google.android.gms.measurement.AppMeasurementJobService> f54206a;

    public AppMeasurementJobService() {
            r0 = this;
            r0.<init>()
            return
    }

    public final Re.C1994v3<com.google.android.gms.measurement.AppMeasurementJobService> a() {
            r1 = this;
            Re.v3<com.google.android.gms.measurement.AppMeasurementJobService> r0 = r1.f54206a
            if (r0 != 0) goto Lb
            Re.v3 r0 = new Re.v3
            r0.<init>(r1)
            r1.f54206a = r0
        Lb:
            Re.v3<com.google.android.gms.measurement.AppMeasurementJobService> r1 = r1.f54206a
            return r1
    }

    @Override // Re.InterfaceC2009y3
    public final boolean l(int r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // Re.InterfaceC2009y3
    public final void m(android.content.Intent r1) {
            r0 = this;
            return
    }

    @Override // Re.InterfaceC2009y3
    @android.annotation.TargetApi(24)
    public final void n(android.app.job.JobParameters r2) {
            r1 = this;
            r0 = 0
            r1.jobFinished(r2, r0)
            return
    }

    @Override // android.app.Service
    public final void onCreate() {
            r1 = this;
            super.onCreate()
            Re.v3 r1 = r1.a()
            android.app.Service r1 = r1.f18167a
            r0 = 0
            Re.R0 r1 = Re.R0.c(r1, r0, r0)
            Re.m0 r1 = r1.f17600j
            Re.R0.h(r1)
            java.lang.String r0 = "Local AppMeasurementService is starting up"
            Re.o0 r1 = r1.f17987H
            r1.b(r0)
            return
    }

    @Override // android.app.Service
    public final void onDestroy() {
            r2 = this;
            Re.v3 r0 = r2.a()
            android.app.Service r0 = r0.f18167a
            r1 = 0
            Re.R0 r0 = Re.R0.c(r0, r1, r1)
            Re.m0 r0 = r0.f17600j
            Re.R0.h(r0)
            java.lang.String r1 = "Local AppMeasurementService is shutting down"
            Re.o0 r0 = r0.f17987H
            r0.b(r1)
            super.onDestroy()
            return
    }

    @Override // android.app.Service
    public final void onRebind(android.content.Intent r2) {
            r1 = this;
            Re.v3 r1 = r1.a()
            if (r2 != 0) goto L12
            Re.m0 r1 = r1.a()
            java.lang.String r2 = "onRebind called with null intent"
            Re.o0 r1 = r1.f17991f
            r1.b(r2)
            return
        L12:
            r1.getClass()
            java.lang.String r2 = r2.getAction()
            Re.m0 r1 = r1.a()
            java.lang.String r0 = "onRebind called. action"
            Re.o0 r1 = r1.f17987H
            r1.a(r2, r0)
            return
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(android.app.job.JobParameters r7) {
            r6 = this;
            Re.v3 r6 = r6.a()
            r6.getClass()
            android.os.PersistableBundle r0 = r7.getExtras()
            java.lang.String r1 = "action"
            java.lang.String r0 = r0.getString(r1)
            java.lang.String r1 = "com.google.android.gms.measurement.UPLOAD"
            boolean r1 = java.util.Objects.equals(r0, r1)
            android.app.Service r2 = r6.f18167a
            if (r1 == 0) goto L44
            p283ne.C5538m.h(r0)
            Re.c4 r1 = Re.c4.g(r2)
            Re.m0 r3 = r1.j()
            java.lang.String r4 = "Local AppMeasurementJobService called. action"
            Re.o0 r5 = r3.f17987H
            r5.a(r0, r4)
            Re.w3 r4 = new Re.w3
            r4.<init>()
            r4.f18178a = r6
            r4.f18179b = r3
            r4.f18180c = r7
            Re.O0 r3 = r1.k()
            Re.z3 r5 = new Re.z3
            r5.<init>(r1, r4)
            r3.r(r5)
        L44:
            java.lang.String r1 = "com.google.android.gms.measurement.SCION_UPLOAD"
            boolean r1 = java.util.Objects.equals(r0, r1)
            if (r1 == 0) goto L76
            p283ne.C5538m.h(r0)
            r0 = 0
            com.google.android.gms.internal.measurement.C0 r1 = com.google.android.gms.internal.measurement.C0.a(r2, r0)
            Re.S<java.lang.Boolean> r2 = Re.I.f17333S0
            java.lang.Object r0 = r2.a(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L76
            Re.u3 r0 = new Re.u3
            r0.<init>()
            r0.f18142a = r6
            r0.f18143b = r7
            r1.getClass()
            com.google.android.gms.internal.measurement.O0 r6 = new com.google.android.gms.internal.measurement.O0
            r6.<init>(r1, r0)
            r1.b(r6)
        L76:
            r6 = 1
            return r6
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(android.app.job.JobParameters r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // android.app.Service
    public final boolean onUnbind(android.content.Intent r2) {
            r1 = this;
            Re.v3 r1 = r1.a()
            if (r2 != 0) goto L12
            Re.m0 r1 = r1.a()
            java.lang.String r2 = "onUnbind called with null intent"
            Re.o0 r1 = r1.f17991f
            r1.b(r2)
            goto L24
        L12:
            r1.getClass()
            java.lang.String r2 = r2.getAction()
            Re.m0 r1 = r1.a()
            java.lang.String r0 = "onUnbind called for intent. action"
            Re.o0 r1 = r1.f17987H
            r1.a(r2, r0)
        L24:
            r1 = 1
            return r1
    }
}
