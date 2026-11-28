package com.google.android.gms.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class AppMeasurementService extends android.app.Service implements Re.InterfaceC2009y3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Re.C1994v3<com.google.android.gms.measurement.AppMeasurementService> f54208a;

    public AppMeasurementService() {
            r0 = this;
            r0.<init>()
            return
    }

    public final Re.C1994v3<com.google.android.gms.measurement.AppMeasurementService> a() {
            r1 = this;
            Re.v3<com.google.android.gms.measurement.AppMeasurementService> r0 = r1.f54208a
            if (r0 != 0) goto Lb
            Re.v3 r0 = new Re.v3
            r0.<init>(r1)
            r1.f54208a = r0
        Lb:
            Re.v3<com.google.android.gms.measurement.AppMeasurementService> r1 = r1.f54208a
            return r1
    }

    @Override // Re.InterfaceC2009y3
    public final boolean l(int r1) {
            r0 = this;
            boolean r0 = r0.stopSelfResult(r1)
            return r0
    }

    @Override // Re.InterfaceC2009y3
    public final void m(android.content.Intent r2) {
            r1 = this;
            android.util.SparseArray<android.os.PowerManager$WakeLock> r1 = p314p3.a.f68081a
            java.lang.String r1 = "androidx.contentpager.content.wakelockid"
            r0 = 0
            int r1 = r2.getIntExtra(r1, r0)
            if (r1 != 0) goto Lc
            return
        Lc:
            android.util.SparseArray<android.os.PowerManager$WakeLock> r2 = p314p3.a.f68081a
            monitor-enter(r2)
            java.lang.Object r0 = r2.get(r1)     // Catch: java.lang.Throwable -> L1f
            android.os.PowerManager$WakeLock r0 = (android.os.PowerManager.WakeLock) r0     // Catch: java.lang.Throwable -> L1f
            if (r0 == 0) goto L21
            r0.release()     // Catch: java.lang.Throwable -> L1f
            r2.remove(r1)     // Catch: java.lang.Throwable -> L1f
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1f
            return
        L1f:
            r1 = move-exception
            goto L23
        L21:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1f
            return
        L23:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1f
            throw r1
    }

    @Override // Re.InterfaceC2009y3
    public final void n(android.app.job.JobParameters r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // android.app.Service
    public final android.os.IBinder onBind(android.content.Intent r3) {
            r2 = this;
            Re.v3 r2 = r2.a()
            r0 = 0
            if (r3 != 0) goto L13
            Re.m0 r2 = r2.a()
            java.lang.String r3 = "onBind called with null intent"
            Re.o0 r2 = r2.f17991f
            r2.b(r3)
            return r0
        L13:
            r2.getClass()
            java.lang.String r3 = r3.getAction()
            java.lang.String r1 = "com.google.android.gms.measurement.START"
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L2e
            Re.V0 r3 = new Re.V0
            android.app.Service r2 = r2.f18167a
            Re.c4 r2 = Re.c4.g(r2)
            r3.<init>(r2)
            return r3
        L2e:
            Re.m0 r2 = r2.a()
            java.lang.String r1 = "onBind received unknown action"
            Re.o0 r2 = r2.f17994j
            r2.a(r3, r1)
            return r0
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

    @Override // android.app.Service
    public final int onStartCommand(android.content.Intent r6, int r7, int r8) {
            r5 = this;
            Re.v3 r5 = r5.a()
            android.app.Service r7 = r5.f18167a
            r0 = 0
            Re.R0 r0 = Re.R0.c(r7, r0, r0)
            Re.m0 r0 = r0.f17600j
            Re.R0.h(r0)
            if (r6 != 0) goto L1a
            java.lang.String r5 = "AppMeasurementService started with null intent"
            Re.o0 r6 = r0.f17994j
            r6.b(r5)
            goto L4e
        L1a:
            java.lang.String r1 = r6.getAction()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r8)
            Re.o0 r3 = r0.f17987H
            java.lang.String r4 = "Local AppMeasurementService called. startId, action"
            r3.c(r4, r2, r1)
            java.lang.String r2 = "com.google.android.gms.measurement.UPLOAD"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L4e
            Re.x3 r1 = new Re.x3
            r1.<init>()
            r1.f18213a = r5
            r1.f18214b = r8
            r1.f18215c = r0
            r1.f18216d = r6
            Re.c4 r5 = Re.c4.g(r7)
            Re.O0 r6 = r5.k()
            Re.z3 r7 = new Re.z3
            r7.<init>(r5, r1)
            r6.r(r7)
        L4e:
            r5 = 2
            return r5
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
