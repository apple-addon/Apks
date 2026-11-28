package androidx.work.impl.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ForceStopRunnable implements java.lang.Runnable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f34082e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f34083f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f34084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final N5.Z f34085b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.work.impl.utils.k f34086c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f34087d;

    /* JADX INFO: compiled from: MusicApp */
    public static class BroadcastReceiver extends android.content.BroadcastReceiver {
        static {
                java.lang.String r0 = "ForceStopRunnable$Rcvr"
                M5.r.b(r0)
                return
        }

        public BroadcastReceiver() {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(android.content.Context r5, android.content.Intent r6) {
                r4 = this;
                if (r6 == 0) goto L4e
                java.lang.String r4 = r6.getAction()
                java.lang.String r6 = "ACTION_FORCE_STOP_RESCHEDULE"
                boolean r4 = r6.equals(r4)
                if (r4 == 0) goto L4e
                M5.r r4 = M5.r.a()
                r4.getClass()
                int r4 = androidx.work.impl.utils.ForceStopRunnable.f34083f
                java.lang.String r4 = "alarm"
                java.lang.Object r4 = r5.getSystemService(r4)
                android.app.AlarmManager r4 = (android.app.AlarmManager) r4
                int r0 = android.os.Build.VERSION.SDK_INT
                r1 = 31
                if (r0 < r1) goto L28
                r0 = 167772160(0xa000000, float:6.162976E-33)
                goto L2a
            L28:
                r0 = 134217728(0x8000000, float:3.85186E-34)
            L2a:
                android.content.Intent r1 = new android.content.Intent
                r1.<init>()
                android.content.ComponentName r2 = new android.content.ComponentName
                java.lang.Class<androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver> r3 = androidx.work.impl.utils.ForceStopRunnable.BroadcastReceiver.class
                r2.<init>(r5, r3)
                r1.setComponent(r2)
                r1.setAction(r6)
                r6 = -1
                android.app.PendingIntent r5 = android.app.PendingIntent.getBroadcast(r5, r6, r1, r0)
                long r0 = java.lang.System.currentTimeMillis()
                long r2 = androidx.work.impl.utils.ForceStopRunnable.f34082e
                long r0 = r0 + r2
                if (r4 == 0) goto L4e
                r6 = 0
                r4.setExact(r6, r0, r5)
            L4e:
                return
        }
    }

    static {
            java.lang.String r0 = "ForceStopRunnable"
            M5.r.b(r0)
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.DAYS
            r1 = 3650(0xe42, double:1.8033E-320)
            long r0 = r0.toMillis(r1)
            androidx.work.impl.utils.ForceStopRunnable.f34082e = r0
            return
    }

    public ForceStopRunnable(android.content.Context r1, N5.Z r2) {
            r0 = this;
            r0.<init>()
            android.content.Context r1 = r1.getApplicationContext()
            r0.f34084a = r1
            r0.f34085b = r2
            androidx.work.impl.utils.k r1 = r2.f13015g
            r0.f34086c = r1
            r1 = 0
            r0.f34087d = r1
            return
    }

    public final void a() {
            r15 = this;
            r0 = 1
            java.lang.String r1 = "last_force_stop_ms"
            androidx.work.impl.utils.k r2 = r15.f34086c
            N5.Z r3 = r15.f34085b
            androidx.work.impl.WorkDatabase r4 = r3.f13011c
            int r5 = P5.c.f15305f
            android.content.Context r15 = r15.f34084a
            android.app.job.JobScheduler r5 = P5.a.a(r15)
            java.util.ArrayList r6 = P5.c.d(r15, r5)
            U5.n r7 = r4.d()
            java.util.List r7 = r7.d()
            r8 = 0
            if (r6 == 0) goto L25
            int r9 = r6.size()
            goto L26
        L25:
            r9 = r8
        L26:
            java.util.HashSet r10 = new java.util.HashSet
            r10.<init>(r9)
            if (r6 == 0) goto L57
            boolean r9 = r6.isEmpty()
            if (r9 != 0) goto L57
            java.util.Iterator r6 = r6.iterator()
        L37:
            boolean r9 = r6.hasNext()
            if (r9 == 0) goto L57
            java.lang.Object r9 = r6.next()
            android.app.job.JobInfo r9 = (android.app.job.JobInfo) r9
            U5.r r11 = P5.c.f(r9)
            if (r11 == 0) goto L4f
            java.lang.String r9 = r11.f22155a
            r10.add(r9)
            goto L37
        L4f:
            int r9 = r9.getId()
            P5.c.c(r5, r9)
            goto L37
        L57:
            java.util.Iterator r5 = r7.iterator()
        L5b:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L76
            java.lang.Object r6 = r5.next()
            java.lang.String r6 = (java.lang.String) r6
            boolean r6 = r10.contains(r6)
            if (r6 != 0) goto L5b
            M5.r r5 = M5.r.a()
            r5.getClass()
            r5 = r0
            goto L77
        L76:
            r5 = r8
        L77:
            r9 = -1
            if (r5 == 0) goto La3
            r4.beginTransaction()
            U5.A r6 = r4.g()     // Catch: java.lang.Throwable -> L96
            java.util.Iterator r7 = r7.iterator()     // Catch: java.lang.Throwable -> L96
        L86:
            boolean r11 = r7.hasNext()     // Catch: java.lang.Throwable -> L96
            if (r11 == 0) goto L98
            java.lang.Object r11 = r7.next()     // Catch: java.lang.Throwable -> L96
            java.lang.String r11 = (java.lang.String) r11     // Catch: java.lang.Throwable -> L96
            r6.c(r9, r11)     // Catch: java.lang.Throwable -> L96
            goto L86
        L96:
            r15 = move-exception
            goto L9f
        L98:
            r4.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L96
            r4.endTransaction()
            goto La3
        L9f:
            r4.endTransaction()
            throw r15
        La3:
            androidx.work.impl.WorkDatabase r4 = r3.f13011c
            U5.A r6 = r4.g()
            U5.w r7 = r4.f()
            r4.beginTransaction()
            java.util.List r11 = r6.w()     // Catch: java.lang.Throwable -> Lbe
            if (r11 == 0) goto Lc1
            boolean r12 = r11.isEmpty()     // Catch: java.lang.Throwable -> Lbe
            if (r12 != 0) goto Lc1
            r12 = r0
            goto Lc2
        Lbe:
            r15 = move-exception
            goto L1e5
        Lc1:
            r12 = r8
        Lc2:
            if (r12 == 0) goto Le4
            java.util.Iterator r11 = r11.iterator()     // Catch: java.lang.Throwable -> Lbe
        Lc8:
            boolean r13 = r11.hasNext()     // Catch: java.lang.Throwable -> Lbe
            if (r13 == 0) goto Le4
            java.lang.Object r13 = r11.next()     // Catch: java.lang.Throwable -> Lbe
            U5.z r13 = (U5.z) r13     // Catch: java.lang.Throwable -> Lbe
            M5.C$b r14 = M5.C.b.ENQUEUED     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r13 = r13.f22169a     // Catch: java.lang.Throwable -> Lbe
            r6.o(r14, r13)     // Catch: java.lang.Throwable -> Lbe
            r14 = -512(0xfffffffffffffe00, float:NaN)
            r6.setStopReason(r13, r14)     // Catch: java.lang.Throwable -> Lbe
            r6.c(r9, r13)     // Catch: java.lang.Throwable -> Lbe
            goto Lc8
        Le4:
            r7.b()     // Catch: java.lang.Throwable -> Lbe
            r4.setTransactionSuccessful()     // Catch: java.lang.Throwable -> Lbe
            r4.endTransaction()
            if (r12 != 0) goto Lf4
            if (r5 == 0) goto Lf2
            goto Lf4
        Lf2:
            r4 = r8
            goto Lf5
        Lf4:
            r4 = r0
        Lf5:
            androidx.work.impl.utils.k r5 = r3.f13015g
            androidx.work.impl.WorkDatabase r5 = r5.f34102a
            U5.h r5 = r5.c()
            java.lang.String r6 = "reschedule_needed"
            java.lang.Long r5 = r5.b(r6)
            r9 = 0
            if (r5 == 0) goto L133
            long r11 = r5.longValue()
            r13 = 1
            int r5 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r5 != 0) goto L133
            M5.r r15 = M5.r.a()
            r15.getClass()
            r3.i()
            androidx.work.impl.utils.k r15 = r3.f13015g
            r15.getClass()
            U5.g r0 = new U5.g
            java.lang.Long r1 = java.lang.Long.valueOf(r9)
            r0.<init>(r6, r1)
            androidx.work.impl.WorkDatabase r15 = r15.f34102a
            U5.h r15 = r15.c()
            r15.a(r0)
            return
        L133:
            int r5 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L1b3
            r6 = 31
            if (r5 < r6) goto L13c
            r5 = 570425344(0x22000000, float:1.7347235E-18)
            goto L13e
        L13c:
            r5 = 536870912(0x20000000, float:1.0842022E-19)
        L13e:
            android.content.Intent r6 = new android.content.Intent     // Catch: java.lang.Throwable -> L1b3
            r6.<init>()     // Catch: java.lang.Throwable -> L1b3
            android.content.ComponentName r7 = new android.content.ComponentName     // Catch: java.lang.Throwable -> L1b3
            java.lang.Class<androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver> r11 = androidx.work.impl.utils.ForceStopRunnable.BroadcastReceiver.class
            r7.<init>(r15, r11)     // Catch: java.lang.Throwable -> L1b3
            r6.setComponent(r7)     // Catch: java.lang.Throwable -> L1b3
            java.lang.String r7 = "ACTION_FORCE_STOP_RESCHEDULE"
            r6.setAction(r7)     // Catch: java.lang.Throwable -> L1b3
            r7 = -1
            android.app.PendingIntent r5 = android.app.PendingIntent.getBroadcast(r15, r7, r6, r5)     // Catch: java.lang.Throwable -> L1b3
            if (r5 == 0) goto L15c
            r5.cancel()     // Catch: java.lang.Throwable -> L1b3
        L15c:
            java.lang.String r5 = "activity"
            java.lang.Object r15 = r15.getSystemService(r5)     // Catch: java.lang.Throwable -> L1b3
            android.app.ActivityManager r15 = (android.app.ActivityManager) r15     // Catch: java.lang.Throwable -> L1b3
            r5 = 0
            java.util.List r15 = r15.getHistoricalProcessExitReasons(r5, r8, r8)     // Catch: java.lang.Throwable -> L1b3
            if (r15 == 0) goto L1a0
            boolean r5 = r15.isEmpty()     // Catch: java.lang.Throwable -> L1b3
            if (r5 != 0) goto L1a0
            androidx.work.impl.WorkDatabase r5 = r2.f34102a     // Catch: java.lang.Throwable -> L1b3
            U5.h r5 = r5.c()     // Catch: java.lang.Throwable -> L1b3
            java.lang.Long r5 = r5.b(r1)     // Catch: java.lang.Throwable -> L1b3
            if (r5 == 0) goto L181
            long r9 = r5.longValue()     // Catch: java.lang.Throwable -> L1b3
        L181:
            int r5 = r15.size()     // Catch: java.lang.Throwable -> L1b3
            if (r8 >= r5) goto L1a0
            java.lang.Object r5 = r15.get(r8)     // Catch: java.lang.Throwable -> L1b3
            android.app.ApplicationExitInfo r5 = (android.app.ApplicationExitInfo) r5     // Catch: java.lang.Throwable -> L1b3
            int r6 = r5.getReason()     // Catch: java.lang.Throwable -> L1b3
            r7 = 10
            if (r6 != r7) goto L19e
            long r5 = r5.getTimestamp()     // Catch: java.lang.Throwable -> L1b3
            int r5 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r5 < 0) goto L19e
            goto L1ba
        L19e:
            int r8 = r8 + r0
            goto L181
        L1a0:
            if (r4 == 0) goto L1e4
            M5.r r15 = M5.r.a()
            r15.getClass()
            androidx.work.a r15 = r3.f13010b
            androidx.work.impl.WorkDatabase r0 = r3.f13011c
            java.util.List<N5.r> r1 = r3.f13013e
            N5.C1669u.b(r15, r0, r1)
            return
        L1b3:
            M5.r r15 = M5.r.a()
            r15.getClass()
        L1ba:
            M5.r r15 = M5.r.a()
            r15.getClass()
            r3.i()
            androidx.work.a r15 = r3.f13010b
            C4.f r15 = r15.f34053d
            r15.getClass()
            long r3 = java.lang.System.currentTimeMillis()
            r2.getClass()
            U5.g r15 = new U5.g
            java.lang.Long r0 = java.lang.Long.valueOf(r3)
            r15.<init>(r1, r0)
            androidx.work.impl.WorkDatabase r0 = r2.f34102a
            U5.h r0 = r0.c()
            r0.a(r15)
        L1e4:
            return
        L1e5:
            r4.endTransaction()
            throw r15
    }

    @Override // java.lang.Runnable
    public final void run() {
            r7 = this;
            N5.Z r0 = r7.f34085b
            androidx.work.a r1 = r0.f13010b     // Catch: java.lang.Throwable -> L3c
            r1.getClass()     // Catch: java.lang.Throwable -> L3c
            r2 = 0
            boolean r2 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L3c
            r3 = 1
            android.content.Context r4 = r7.f34084a
            if (r2 == 0) goto L1a
            M5.r r1 = M5.r.a()     // Catch: java.lang.Throwable -> L3c
            r1.getClass()     // Catch: java.lang.Throwable -> L3c
            r1 = r3
            goto L25
        L1a:
            boolean r1 = androidx.work.impl.utils.l.a(r4, r1)     // Catch: java.lang.Throwable -> L3c
            M5.r r2 = M5.r.a()     // Catch: java.lang.Throwable -> L3c
            r2.getClass()     // Catch: java.lang.Throwable -> L3c
        L25:
            if (r1 != 0) goto L2b
            r0.h()
            return
        L2b:
            N5.E.a(r4)     // Catch: java.lang.Throwable -> L3c android.database.sqlite.SQLiteException -> L75
            M5.r r1 = M5.r.a()     // Catch: java.lang.Throwable -> L3c
            r1.getClass()     // Catch: java.lang.Throwable -> L3c
            r7.a()     // Catch: java.lang.Throwable -> L3c java.lang.Throwable -> L3e
            r0.h()
            return
        L3c:
            r7 = move-exception
            goto L8a
        L3e:
            r1 = move-exception
            int r2 = r7.f34087d     // Catch: java.lang.Throwable -> L3c
            int r2 = r2 + r3
            r7.f34087d = r2     // Catch: java.lang.Throwable -> L3c
            r5 = 3
            if (r2 < r5) goto L64
            boolean r7 = p352r2.i.a(r4)     // Catch: java.lang.Throwable -> L3c
            if (r7 == 0) goto L50
            java.lang.String r7 = "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store."
            goto L52
        L50:
            java.lang.String r7 = "WorkManager can't be accessed from direct boot, because credential encrypted storage isn't accessible.\nDon't access or initialise WorkManager from directAware components. See https://developer.android.com/training/articles/direct-boot"
        L52:
            M5.r r2 = M5.r.a()     // Catch: java.lang.Throwable -> L3c
            r2.getClass()     // Catch: java.lang.Throwable -> L3c
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L3c
            r2.<init>(r7, r1)     // Catch: java.lang.Throwable -> L3c
            androidx.work.a r7 = r0.f13010b     // Catch: java.lang.Throwable -> L3c
            r7.getClass()     // Catch: java.lang.Throwable -> L3c
            throw r2     // Catch: java.lang.Throwable -> L3c
        L64:
            M5.r r1 = M5.r.a()     // Catch: java.lang.Throwable -> L3c
            r1.getClass()     // Catch: java.lang.Throwable -> L3c
            int r1 = r7.f34087d     // Catch: java.lang.Throwable -> L3c
            long r1 = (long) r1
            r5 = 300(0x12c, double:1.48E-321)
            long r1 = r1 * r5
            java.lang.Thread.sleep(r1)     // Catch: java.lang.InterruptedException -> L2b java.lang.Throwable -> L3c
            goto L2b
        L75:
            r7 = move-exception
            java.lang.String r1 = "Unexpected SQLite exception during migrations"
            M5.r r2 = M5.r.a()     // Catch: java.lang.Throwable -> L3c
            r2.getClass()     // Catch: java.lang.Throwable -> L3c
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L3c
            r2.<init>(r1, r7)     // Catch: java.lang.Throwable -> L3c
            androidx.work.a r7 = r0.f13010b     // Catch: java.lang.Throwable -> L3c
            r7.getClass()     // Catch: java.lang.Throwable -> L3c
            throw r2     // Catch: java.lang.Throwable -> L3c
        L8a:
            r0.h()
            throw r7
    }
}
