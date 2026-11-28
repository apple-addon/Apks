package androidx.work.impl.background.systemjob;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class SystemJobService extends android.app.job.JobService implements N5.InterfaceC1651b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f34074e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public N5.Z f34075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.HashMap f34076b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final E6.a f34077c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public N5.X f34078d;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        public static int a(android.app.job.JobParameters r1) {
                int r1 = r1.getStopReason()
                int r0 = androidx.work.impl.background.systemjob.SystemJobService.f34074e
                switch(r1) {
                    case 0: goto Lb;
                    case 1: goto Lb;
                    case 2: goto Lb;
                    case 3: goto Lb;
                    case 4: goto Lb;
                    case 5: goto Lb;
                    case 6: goto Lb;
                    case 7: goto Lb;
                    case 8: goto Lb;
                    case 9: goto Lb;
                    case 10: goto Lb;
                    case 11: goto Lb;
                    case 12: goto Lb;
                    case 13: goto Lb;
                    case 14: goto Lb;
                    case 15: goto Lb;
                    default: goto L9;
                }
            L9:
                r1 = -512(0xfffffffffffffe00, float:NaN)
            Lb:
                return r1
        }
    }

    static {
            java.lang.String r0 = "SystemJobService"
            M5.r.b(r0)
            return
    }

    public SystemJobService() {
            r1 = this;
            r1.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f34076b = r0
            E6.a r0 = new E6.a
            r0.<init>()
            r1.f34077c = r0
            return
    }

    public static void a(java.lang.String r3) {
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            java.lang.Thread r0 = r0.getThread()
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            if (r0 != r1) goto Lf
            return
        Lf:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Cannot invoke "
            java.lang.String r2 = " on a background thread"
            java.lang.String r3 = F9.j.c(r1, r3, r2)
            r0.<init>(r3)
            throw r0
    }

    public static U5.r b(android.app.job.JobParameters r3) {
            java.lang.String r0 = "EXTRA_WORK_SPEC_ID"
            android.os.PersistableBundle r3 = r3.getExtras()     // Catch: java.lang.NullPointerException -> L1e
            if (r3 == 0) goto L1e
            boolean r1 = r3.containsKey(r0)     // Catch: java.lang.NullPointerException -> L1e
            if (r1 == 0) goto L1e
            U5.r r1 = new U5.r     // Catch: java.lang.NullPointerException -> L1e
            java.lang.String r0 = r3.getString(r0)     // Catch: java.lang.NullPointerException -> L1e
            java.lang.String r2 = "EXTRA_WORK_SPEC_GENERATION"
            int r3 = r3.getInt(r2)     // Catch: java.lang.NullPointerException -> L1e
            r1.<init>(r0, r3)     // Catch: java.lang.NullPointerException -> L1e
            return r1
        L1e:
            r3 = 0
            return r3
    }

    @Override // N5.InterfaceC1651b
    public final void d(U5.r r3, boolean r4) {
            r2 = this;
            java.lang.String r0 = "onExecuted"
            a(r0)
            M5.r r0 = M5.r.a()
            java.lang.String r1 = r3.f22155a
            r0.getClass()
            java.util.HashMap r0 = r2.f34076b
            java.lang.Object r0 = r0.remove(r3)
            android.app.job.JobParameters r0 = (android.app.job.JobParameters) r0
            E6.a r1 = r2.f34077c
            r1.a(r3)
            if (r0 == 0) goto L20
            r2.jobFinished(r0, r4)
        L20:
            return
    }

    @Override // android.app.Service
    public final void onCreate() {
            r3 = this;
            super.onCreate()
            android.content.Context r0 = r3.getApplicationContext()     // Catch: java.lang.IllegalStateException -> L1c
            N5.Z r0 = N5.Z.f(r0)     // Catch: java.lang.IllegalStateException -> L1c
            r3.f34075a = r0     // Catch: java.lang.IllegalStateException -> L1c
            N5.p r1 = r0.f13014f     // Catch: java.lang.IllegalStateException -> L1c
            N5.X r2 = new N5.X     // Catch: java.lang.IllegalStateException -> L1c
            V5.b r0 = r0.f13012d     // Catch: java.lang.IllegalStateException -> L1c
            r2.<init>(r1, r0)     // Catch: java.lang.IllegalStateException -> L1c
            r3.f34078d = r2     // Catch: java.lang.IllegalStateException -> L1c
            r1.a(r3)     // Catch: java.lang.IllegalStateException -> L1c
            return
        L1c:
            r0 = move-exception
            android.app.Application r3 = r3.getApplication()
            java.lang.Class r3 = r3.getClass()
            java.lang.Class<android.app.Application> r1 = android.app.Application.class
            boolean r3 = r1.equals(r3)
            if (r3 == 0) goto L35
            M5.r r3 = M5.r.a()
            r3.getClass()
            return
        L35:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r1 = "WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate()."
            r3.<init>(r1, r0)
            throw r3
    }

    @Override // android.app.Service
    public final void onDestroy() {
            r2 = this;
            super.onDestroy()
            N5.Z r0 = r2.f34075a
            if (r0 == 0) goto L16
            N5.p r0 = r0.f13014f
            java.lang.Object r1 = r0.f13109k
            monitor-enter(r1)
            java.util.ArrayList r0 = r0.f13108j     // Catch: java.lang.Throwable -> L13
            r0.remove(r2)     // Catch: java.lang.Throwable -> L13
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L13
            return
        L13:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L13
            throw r2
        L16:
            return
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(android.app.job.JobParameters r6) {
            r5 = this;
            java.lang.String r0 = "onStartJob"
            a(r0)
            N5.Z r0 = r5.f34075a
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L16
            M5.r r0 = M5.r.a()
            r0.getClass()
            r5.jobFinished(r6, r1)
            return r2
        L16:
            U5.r r0 = b(r6)
            if (r0 != 0) goto L24
            M5.r r5 = M5.r.a()
            r5.getClass()
            return r2
        L24:
            java.util.HashMap r3 = r5.f34076b
            boolean r4 = r3.containsKey(r0)
            if (r4 == 0) goto L37
            M5.r r5 = M5.r.a()
            r0.toString()
            r5.getClass()
            return r2
        L37:
            M5.r r2 = M5.r.a()
            r0.toString()
            r2.getClass()
            r3.put(r0, r6)
            androidx.work.WorkerParameters$a r2 = new androidx.work.WorkerParameters$a
            r2.<init>()
            android.net.Uri[] r3 = r6.getTriggeredContentUris()
            if (r3 == 0) goto L59
            android.net.Uri[] r3 = r6.getTriggeredContentUris()
            java.util.List r3 = java.util.Arrays.asList(r3)
            r2.f34048b = r3
        L59:
            java.lang.String[] r3 = r6.getTriggeredContentAuthorities()
            if (r3 == 0) goto L69
            java.lang.String[] r3 = r6.getTriggeredContentAuthorities()
            java.util.List r3 = java.util.Arrays.asList(r3)
            r2.f34047a = r3
        L69:
            android.net.Network r6 = r6.getNetwork()
            r2.f34049c = r6
            N5.X r6 = r5.f34078d
            E6.a r5 = r5.f34077c
            N5.v r5 = r5.d(r0)
            r6.a(r5, r2)
            return r1
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(android.app.job.JobParameters r6) {
            r5 = this;
            java.lang.String r0 = "onStopJob"
            a(r0)
            N5.Z r0 = r5.f34075a
            r1 = 1
            if (r0 != 0) goto L12
            M5.r r5 = M5.r.a()
            r5.getClass()
            return r1
        L12:
            U5.r r0 = b(r6)
            if (r0 != 0) goto L21
            M5.r r5 = M5.r.a()
            r5.getClass()
            r5 = 0
            return r5
        L21:
            M5.r r2 = M5.r.a()
            r0.toString()
            r2.getClass()
            java.util.HashMap r2 = r5.f34076b
            r2.remove(r0)
            E6.a r2 = r5.f34077c
            N5.v r2 = r2.a(r0)
            if (r2 == 0) goto L4d
            int r3 = android.os.Build.VERSION.SDK_INT
            r4 = 31
            if (r3 < r4) goto L43
            int r6 = androidx.work.impl.background.systemjob.SystemJobService.a.a(r6)
            goto L45
        L43:
            r6 = -512(0xfffffffffffffe00, float:NaN)
        L45:
            N5.X r3 = r5.f34078d
            r3.getClass()
            r3.b(r2, r6)
        L4d:
            N5.Z r5 = r5.f34075a
            N5.p r5 = r5.f13014f
            java.lang.String r6 = r0.f22155a
            java.lang.Object r0 = r5.f13109k
            monitor-enter(r0)
            java.util.HashSet r5 = r5.f13107i     // Catch: java.lang.Throwable -> L5f
            boolean r5 = r5.contains(r6)     // Catch: java.lang.Throwable -> L5f
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5f
            r5 = r5 ^ r1
            return r5
        L5f:
            r5 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5f
            throw r5
    }
}
