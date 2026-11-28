package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static volatile com.google.android.gms.internal.measurement.C0 f53395i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f53396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p384se.a f53397b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.concurrent.ExecutorService f53398c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Qe.a f53399d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.ArrayList f53400e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f53401f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f53402g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile com.google.android.gms.internal.measurement.InterfaceC4630k0 f53403h;

    /* JADX INFO: compiled from: MusicApp */
    public abstract class a implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f53404a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f53405b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f53406c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.google.android.gms.internal.measurement.C0 f53407d;

        public a(com.google.android.gms.internal.measurement.C0 r3, boolean r4) {
                r2 = this;
                r2.<init>()
                r2.f53407d = r3
                se.a r0 = r3.f53397b
                r0.getClass()
                long r0 = java.lang.System.currentTimeMillis()
                r2.f53404a = r0
                se.a r3 = r3.f53397b
                r3.getClass()
                long r0 = android.os.SystemClock.elapsedRealtime()
                r2.f53405b = r0
                r2.f53406c = r4
                return
        }

        public abstract void a() throws android.os.RemoteException;

        public void b() {
                r0 = this;
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r4 = this;
                com.google.android.gms.internal.measurement.C0 r0 = r4.f53407d
                boolean r1 = r0.f53402g
                if (r1 == 0) goto La
                r4.b()
                return
            La:
                r4.a()     // Catch: java.lang.Exception -> Le
                return
            Le:
                r1 = move-exception
                r2 = 0
                boolean r3 = r4.f53406c
                r0.c(r1, r2, r3)
                r4.b()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends com.google.android.gms.internal.measurement.AbstractBinderC4692t0 {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Qe.a.InterfaceC0171a f53408f;

        public b(Qe.a.InterfaceC0171a r2) {
                r1 = this;
                java.lang.String r0 = "com.google.android.gms.measurement.api.internal.IEventHandlerProxy"
                r1.<init>(r0)
                r1.f53408f = r2
                return
        }

        @Override // com.google.android.gms.internal.measurement.InterfaceC4699u0
        public final int a() {
                r0 = this;
                Qe.a$a r0 = r0.f53408f
                int r0 = java.lang.System.identityHashCode(r0)
                return r0
        }

        @Override // com.google.android.gms.internal.measurement.InterfaceC4699u0
        public final void m1(long r1, android.os.Bundle r3, java.lang.String r4, java.lang.String r5) {
                r0 = this;
                Qe.a$a r0 = r0.f53408f
                r0.a(r1, r3, r4, r5)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements android.app.Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.google.android.gms.internal.measurement.C0 f53409a;

        public c(com.google.android.gms.internal.measurement.C0 r1) {
                r0 = this;
                r0.<init>()
                r0.f53409a = r1
                return
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(android.app.Activity r2, android.os.Bundle r3) {
                r1 = this;
                com.google.android.gms.internal.measurement.a1 r0 = new com.google.android.gms.internal.measurement.a1
                r0.<init>(r1, r3, r2)
                com.google.android.gms.internal.measurement.C0 r1 = r1.f53409a
                r1.b(r0)
                return
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(android.app.Activity r2) {
                r1 = this;
                com.google.android.gms.internal.measurement.f1 r0 = new com.google.android.gms.internal.measurement.f1
                r0.<init>(r1, r2)
                com.google.android.gms.internal.measurement.C0 r1 = r1.f53409a
                r1.b(r0)
                return
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(android.app.Activity r2) {
                r1 = this;
                com.google.android.gms.internal.measurement.e1 r0 = new com.google.android.gms.internal.measurement.e1
                r0.<init>(r1, r2)
                com.google.android.gms.internal.measurement.C0 r1 = r1.f53409a
                r1.b(r0)
                return
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(android.app.Activity r2) {
                r1 = this;
                com.google.android.gms.internal.measurement.b1 r0 = new com.google.android.gms.internal.measurement.b1
                r0.<init>(r1, r2)
                com.google.android.gms.internal.measurement.C0 r1 = r1.f53409a
                r1.b(r0)
                return
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(android.app.Activity r3, android.os.Bundle r4) {
                r2 = this;
                com.google.android.gms.internal.measurement.l0 r0 = new com.google.android.gms.internal.measurement.l0
                r0.<init>()
                com.google.android.gms.internal.measurement.g1 r1 = new com.google.android.gms.internal.measurement.g1
                r1.<init>(r2, r3, r0)
                com.google.android.gms.internal.measurement.C0 r2 = r2.f53409a
                r2.b(r1)
                r2 = 50
                android.os.Bundle r2 = r0.A(r2)
                if (r2 == 0) goto L1a
                r4.putAll(r2)
            L1a:
                return
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(android.app.Activity r2) {
                r1 = this;
                com.google.android.gms.internal.measurement.c1 r0 = new com.google.android.gms.internal.measurement.c1
                r0.<init>(r1, r2)
                com.google.android.gms.internal.measurement.C0 r1 = r1.f53409a
                r1.b(r0)
                return
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(android.app.Activity r2) {
                r1 = this;
                com.google.android.gms.internal.measurement.d1 r0 = new com.google.android.gms.internal.measurement.d1
                r0.<init>(r1, r2)
                com.google.android.gms.internal.measurement.C0 r1 = r1.f53409a
                r1.b(r0)
                return
        }
    }

    public C0(android.content.Context r10, android.os.Bundle r11) {
            r9 = this;
            r9.<init>()
            java.lang.String r0 = "FA"
            r9.f53396a = r0
            se.a r0 = p384se.a.f75675a
            r9.f53397b = r0
            com.google.android.gms.internal.measurement.K0 r8 = new com.google.android.gms.internal.measurement.K0
            r8.<init>()
            java.util.concurrent.ThreadFactory r0 = java.util.concurrent.Executors.defaultThreadFactory()
            r8.f53468a = r0
            java.util.concurrent.ThreadPoolExecutor r1 = new java.util.concurrent.ThreadPoolExecutor
            java.util.concurrent.TimeUnit r6 = java.util.concurrent.TimeUnit.SECONDS
            java.util.concurrent.LinkedBlockingQueue r7 = new java.util.concurrent.LinkedBlockingQueue
            r7.<init>()
            r4 = 60
            r2 = 1
            r3 = 1
            r1.<init>(r2, r3, r4, r6, r7, r8)
            r0 = 1
            r1.allowCoreThreadTimeOut(r0)
            java.util.concurrent.ExecutorService r1 = java.util.concurrent.Executors.unconfigurableExecutorService(r1)
            r9.f53398c = r1
            Qe.a r1 = new Qe.a
            r1.<init>(r9)
            r9.f53399d = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r9.f53400e = r1
            java.lang.String r1 = Re.M0.a(r10)     // Catch: java.lang.IllegalStateException -> L73
            java.lang.String r2 = "google_app_id"
            android.content.res.Resources r3 = r10.getResources()     // Catch: java.lang.IllegalStateException -> L73
            boolean r4 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.IllegalStateException -> L73
            if (r4 != 0) goto L4f
            goto L53
        L4f:
            java.lang.String r1 = Re.M0.a(r10)     // Catch: java.lang.IllegalStateException -> L73
        L53:
            java.lang.String r4 = "string"
            int r1 = r3.getIdentifier(r2, r4, r1)     // Catch: java.lang.IllegalStateException -> L73
            r2 = 0
            if (r1 != 0) goto L5d
            goto L61
        L5d:
            java.lang.String r2 = r3.getString(r1)     // Catch: android.content.res.Resources.NotFoundException -> L61 java.lang.IllegalStateException -> L73
        L61:
            if (r2 == 0) goto L73
            java.lang.String r1 = "com.google.firebase.analytics.FirebaseAnalytics"
            java.lang.Class<com.google.android.gms.internal.measurement.C0> r2 = com.google.android.gms.internal.measurement.C0.class
            java.lang.ClassLoader r2 = r2.getClassLoader()     // Catch: java.lang.ClassNotFoundException -> L70
            r3 = 0
            java.lang.Class.forName(r1, r3, r2)     // Catch: java.lang.ClassNotFoundException -> L70
            goto L73
        L70:
            r9.f53402g = r0
            return
        L73:
            com.google.android.gms.internal.measurement.F0 r0 = new com.google.android.gms.internal.measurement.F0
            r0.<init>(r9, r10, r11)
            r9.b(r0)
            android.content.Context r10 = r10.getApplicationContext()
            android.app.Application r10 = (android.app.Application) r10
            if (r10 != 0) goto L84
            return
        L84:
            com.google.android.gms.internal.measurement.C0$c r11 = new com.google.android.gms.internal.measurement.C0$c
            r11.<init>(r9)
            r10.registerActivityLifecycleCallbacks(r11)
            return
    }

    public static com.google.android.gms.internal.measurement.C0 a(android.content.Context r2, android.os.Bundle r3) {
            p283ne.C5538m.h(r2)
            com.google.android.gms.internal.measurement.C0 r0 = com.google.android.gms.internal.measurement.C0.f53395i
            if (r0 != 0) goto L1c
            java.lang.Class<com.google.android.gms.internal.measurement.C0> r0 = com.google.android.gms.internal.measurement.C0.class
            monitor-enter(r0)
            com.google.android.gms.internal.measurement.C0 r1 = com.google.android.gms.internal.measurement.C0.f53395i     // Catch: java.lang.Throwable -> L16
            if (r1 != 0) goto L18
            com.google.android.gms.internal.measurement.C0 r1 = new com.google.android.gms.internal.measurement.C0     // Catch: java.lang.Throwable -> L16
            r1.<init>(r2, r3)     // Catch: java.lang.Throwable -> L16
            com.google.android.gms.internal.measurement.C0.f53395i = r1     // Catch: java.lang.Throwable -> L16
            goto L18
        L16:
            r2 = move-exception
            goto L1a
        L18:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L16
            goto L1c
        L1a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L16
            throw r2
        L1c:
            com.google.android.gms.internal.measurement.C0 r2 = com.google.android.gms.internal.measurement.C0.f53395i
            return r2
    }

    public final void b(com.google.android.gms.internal.measurement.C0.a r1) {
            r0 = this;
            java.util.concurrent.ExecutorService r0 = r0.f53398c
            r0.execute(r1)
            return
    }

    public final void c(java.lang.Exception r2, boolean r3, boolean r4) {
            r1 = this;
            boolean r0 = r1.f53402g
            r0 = r0 | r3
            r1.f53402g = r0
            if (r3 == 0) goto L8
            goto L12
        L8:
            if (r4 == 0) goto L12
            com.google.android.gms.internal.measurement.W0 r3 = new com.google.android.gms.internal.measurement.W0
            r3.<init>(r1, r2)
            r1.b(r3)
        L12:
            return
    }
}
