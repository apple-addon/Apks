package P5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements N5.r {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f15305f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f15306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.app.job.JobScheduler f15307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final P5.b f15308c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.work.impl.WorkDatabase f15309d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.work.a f15310e;

    static {
            java.lang.String r0 = "SystemJobScheduler"
            M5.r.b(r0)
            return
    }

    public c(android.content.Context r5, androidx.work.impl.WorkDatabase r6, androidx.work.a r7) {
            r4 = this;
            android.app.job.JobScheduler r0 = P5.a.a(r5)
            P5.b r1 = new P5.b
            C4.f r2 = r7.f34053d
            boolean r3 = r7.l
            r1.<init>(r5, r2, r3)
            r4.<init>()
            r4.f15306a = r5
            r4.f15307b = r0
            r4.f15308c = r1
            r4.f15309d = r6
            r4.f15310e = r7
            return
    }

    public static void c(android.app.job.JobScheduler r2, int r3) {
            r2.cancel(r3)     // Catch: java.lang.Throwable -> L4
            return
        L4:
            M5.r r2 = M5.r.a()
            java.util.Locale r0 = java.util.Locale.getDefault()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r1 = "Exception while trying to cancel job (%d)"
            java.lang.String.format(r0, r1, r3)
            r2.getClass()
            return
    }

    public static java.util.ArrayList d(android.content.Context r3, android.app.job.JobScheduler r4) {
            int r0 = P5.a.f15300a
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            r0 = 0
            java.util.List r4 = r4.getAllPendingJobs()     // Catch: java.lang.Throwable -> L12
            java.lang.String r1 = "getAllPendingJobs(...)"
            kotlin.jvm.internal.l.f(r4, r1)     // Catch: java.lang.Throwable -> L12
            goto L1a
        L12:
            M5.r r4 = M5.r.a()
            r4.getClass()
            r4 = r0
        L1a:
            if (r4 != 0) goto L1d
            return r0
        L1d:
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r4.size()
            r0.<init>(r1)
            android.content.ComponentName r1 = new android.content.ComponentName
            java.lang.Class<androidx.work.impl.background.systemjob.SystemJobService> r2 = androidx.work.impl.background.systemjob.SystemJobService.class
            r1.<init>(r3, r2)
            java.util.Iterator r3 = r4.iterator()
        L31:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L4b
            java.lang.Object r4 = r3.next()
            android.app.job.JobInfo r4 = (android.app.job.JobInfo) r4
            android.content.ComponentName r2 = r4.getService()
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L31
            r0.add(r4)
            goto L31
        L4b:
            return r0
    }

    public static U5.r f(android.app.job.JobInfo r3) {
            java.lang.String r0 = "EXTRA_WORK_SPEC_ID"
            android.os.PersistableBundle r3 = r3.getExtras()
            if (r3 == 0) goto L1f
            boolean r1 = r3.containsKey(r0)     // Catch: java.lang.NullPointerException -> L1f
            if (r1 == 0) goto L1f
            java.lang.String r1 = "EXTRA_WORK_SPEC_GENERATION"
            r2 = 0
            int r1 = r3.getInt(r1, r2)     // Catch: java.lang.NullPointerException -> L1f
            U5.r r2 = new U5.r     // Catch: java.lang.NullPointerException -> L1f
            java.lang.String r3 = r3.getString(r0)     // Catch: java.lang.NullPointerException -> L1f
            r2.<init>(r3, r1)     // Catch: java.lang.NullPointerException -> L1f
            return r2
        L1f:
            r3 = 0
            return r3
    }

    @Override // N5.r
    public final void a(java.lang.String r6) {
            r5 = this;
            android.content.Context r0 = r5.f15306a
            android.app.job.JobScheduler r1 = r5.f15307b
            java.util.ArrayList r0 = d(r0, r1)
            if (r0 != 0) goto Lc
            r0 = 0
            goto L3d
        Lc:
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 2
            r2.<init>(r3)
            java.util.Iterator r0 = r0.iterator()
        L16:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L3c
            java.lang.Object r3 = r0.next()
            android.app.job.JobInfo r3 = (android.app.job.JobInfo) r3
            U5.r r4 = f(r3)
            if (r4 == 0) goto L16
            java.lang.String r4 = r4.f22155a
            boolean r4 = r6.equals(r4)
            if (r4 == 0) goto L16
            int r3 = r3.getId()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r2.add(r3)
            goto L16
        L3c:
            r0 = r2
        L3d:
            if (r0 == 0) goto L66
            boolean r2 = r0.isEmpty()
            if (r2 != 0) goto L66
            java.util.Iterator r0 = r0.iterator()
        L49:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L5d
            java.lang.Object r2 = r0.next()
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            c(r1, r2)
            goto L49
        L5d:
            androidx.work.impl.WorkDatabase r5 = r5.f15309d
            U5.n r5 = r5.d()
            r5.e(r6)
        L66:
            return
    }

    @Override // N5.r
    public final void b(U5.z... r11) {
            r10 = this;
            androidx.work.a r0 = r10.f15310e
            B5.c r1 = new B5.c
            androidx.work.impl.WorkDatabase r2 = r10.f15309d
            r1.<init>(r2)
            int r3 = r11.length
            r4 = 0
        Lb:
            if (r4 >= r3) goto L8d
            r5 = r11[r4]
            r2.beginTransaction()
            U5.A r6 = r2.g()     // Catch: java.lang.Throwable -> L2c
            java.lang.String r7 = r5.f22169a     // Catch: java.lang.Throwable -> L2c
            U5.z r6 = r6.i(r7)     // Catch: java.lang.Throwable -> L2c
            if (r6 != 0) goto L2e
            M5.r r5 = M5.r.a()     // Catch: java.lang.Throwable -> L2c
            r5.getClass()     // Catch: java.lang.Throwable -> L2c
            r2.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L2c
        L28:
            r2.endTransaction()
            goto L86
        L2c:
            r10 = move-exception
            goto L89
        L2e:
            M5.C$b r6 = r6.f22170b     // Catch: java.lang.Throwable -> L2c
            M5.C$b r7 = M5.C.b.ENQUEUED     // Catch: java.lang.Throwable -> L2c
            if (r6 == r7) goto L3f
            M5.r r5 = M5.r.a()     // Catch: java.lang.Throwable -> L2c
            r5.getClass()     // Catch: java.lang.Throwable -> L2c
            r2.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L2c
            goto L28
        L3f:
            U5.r r6 = Gj.f.j(r5)     // Catch: java.lang.Throwable -> L2c
            U5.n r7 = r2.d()     // Catch: java.lang.Throwable -> L2c
            U5.m r7 = r7.b(r6)     // Catch: java.lang.Throwable -> L2c
            if (r7 == 0) goto L50
            int r8 = r7.f22147c     // Catch: java.lang.Throwable -> L2c
            goto L6d
        L50:
            r0.getClass()     // Catch: java.lang.Throwable -> L2c
            int r8 = r0.f34058i     // Catch: java.lang.Throwable -> L2c
            androidx.work.impl.utils.f r9 = new androidx.work.impl.utils.f     // Catch: java.lang.Throwable -> L2c
            r9.<init>(r1, r8)     // Catch: java.lang.Throwable -> L2c
            java.lang.Object r8 = r1.f898b     // Catch: java.lang.Throwable -> L2c
            androidx.work.impl.WorkDatabase r8 = (androidx.work.impl.WorkDatabase) r8     // Catch: java.lang.Throwable -> L2c
            java.lang.Object r8 = r8.runInTransaction(r9)     // Catch: java.lang.Throwable -> L2c
            java.lang.String r9 = "runInTransaction(...)"
            kotlin.jvm.internal.l.f(r8, r9)     // Catch: java.lang.Throwable -> L2c
            java.lang.Number r8 = (java.lang.Number) r8     // Catch: java.lang.Throwable -> L2c
            int r8 = r8.intValue()     // Catch: java.lang.Throwable -> L2c
        L6d:
            if (r7 != 0) goto L7f
            U5.m r7 = new U5.m     // Catch: java.lang.Throwable -> L2c
            java.lang.String r9 = r6.f22155a     // Catch: java.lang.Throwable -> L2c
            int r6 = r6.f22156b     // Catch: java.lang.Throwable -> L2c
            r7.<init>(r9, r6, r8)     // Catch: java.lang.Throwable -> L2c
            U5.n r6 = r2.d()     // Catch: java.lang.Throwable -> L2c
            r6.c(r7)     // Catch: java.lang.Throwable -> L2c
        L7f:
            r10.g(r5, r8)     // Catch: java.lang.Throwable -> L2c
            r2.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L2c
            goto L28
        L86:
            int r4 = r4 + 1
            goto Lb
        L89:
            r2.endTransaction()
            throw r10
        L8d:
            return
    }

    @Override // N5.r
    public final boolean e() {
            r0 = this;
            r0 = 1
            return r0
    }

    public final void g(U5.z r11, int r12) {
            r10 = this;
            P5.b r0 = r10.f15308c
            r0.getClass()
            M5.e r1 = r11.f22178j
            android.os.PersistableBundle r2 = new android.os.PersistableBundle
            r2.<init>()
            java.lang.String r3 = "EXTRA_WORK_SPEC_ID"
            java.lang.String r4 = r11.f22169a
            r2.putString(r3, r4)
            java.lang.String r3 = "EXTRA_WORK_SPEC_GENERATION"
            int r4 = r11.f22187t
            r2.putInt(r3, r4)
            java.lang.String r3 = "EXTRA_IS_PERIODIC"
            boolean r4 = r11.c()
            r2.putBoolean(r3, r4)
            android.app.job.JobInfo$Builder r3 = new android.app.job.JobInfo$Builder
            android.content.ComponentName r4 = r0.f15301a
            r3.<init>(r12, r4)
            boolean r4 = r1.f12257c
            android.app.job.JobInfo$Builder r3 = r3.setRequiresCharging(r4)
            boolean r4 = r1.f12258d
            android.app.job.JobInfo$Builder r3 = r3.setRequiresDeviceIdle(r4)
            android.app.job.JobInfo$Builder r2 = r3.setExtras(r2)
            androidx.work.impl.utils.h r3 = r1.f12256b
            android.net.NetworkRequest r3 = r3.f34100a
            r5 = 0
            r6 = 1
            if (r3 == 0) goto L4b
            java.lang.String r7 = "builder"
            kotlin.jvm.internal.l.g(r2, r7)
            r2.setRequiredNetwork(r3)
            goto L8c
        L4b:
            M5.s r3 = M5.s.TEMPORARILY_UNMETERED
            M5.s r7 = r1.f12255a
            if (r7 != r3) goto L64
            android.net.NetworkRequest$Builder r3 = new android.net.NetworkRequest$Builder
            r3.<init>()
            r7 = 25
            android.net.NetworkRequest$Builder r3 = r3.addCapability(r7)
            android.net.NetworkRequest r3 = r3.build()
            r2.setRequiredNetwork(r3)
            goto L8c
        L64:
            int[] r3 = P5.b.a.f15304a
            int r8 = r7.ordinal()
            r3 = r3[r8]
            if (r3 == r6) goto L88
            r8 = 2
            if (r3 == r8) goto L84
            r9 = 3
            if (r3 == r9) goto L89
            r8 = 4
            if (r3 == r8) goto L86
            r9 = 5
            if (r3 == r9) goto L89
            M5.r r3 = M5.r.a()
            r7.toString()
            r3.getClass()
        L84:
            r8 = r6
            goto L89
        L86:
            r8 = r9
            goto L89
        L88:
            r8 = r5
        L89:
            r2.setRequiredNetworkType(r8)
        L8c:
            if (r4 != 0) goto L9c
            M5.a r3 = r11.l
            M5.a r4 = M5.EnumC1641a.LINEAR
            if (r3 != r4) goto L96
            r3 = r5
            goto L97
        L96:
            r3 = r6
        L97:
            long r7 = r11.f22180m
            r2.setBackoffCriteria(r7, r3)
        L9c:
            long r3 = r11.a()
            C4.f r7 = r0.f15302b
            r7.getClass()
            long r7 = java.lang.System.currentTimeMillis()
            long r3 = r3 - r7
            r7 = 0
            long r3 = java.lang.Math.max(r3, r7)
            int r7 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r7 <= 0) goto Lb8
            r2.setMinimumLatency(r3)
            goto Lc3
        Lb8:
            boolean r3 = r11.f22184q
            if (r3 != 0) goto Lc3
            boolean r0 = r0.f15303c
            if (r0 == 0) goto Lc3
            r2.setImportantWhileForeground(r6)
        Lc3:
            boolean r0 = r1.a()
            if (r0 == 0) goto Lf2
            java.util.Set<M5.e$a> r0 = r1.f12263i
            java.util.Iterator r0 = r0.iterator()
        Lcf:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto Le8
            java.lang.Object r3 = r0.next()
            M5.e$a r3 = (M5.C1645e.a) r3
            boolean r4 = r3.f12265b
            android.app.job.JobInfo$TriggerContentUri r8 = new android.app.job.JobInfo$TriggerContentUri
            android.net.Uri r3 = r3.f12264a
            r8.<init>(r3, r4)
            r2.addTriggerContentUri(r8)
            goto Lcf
        Le8:
            long r3 = r1.f12261g
            r2.setTriggerContentUpdateDelay(r3)
            long r3 = r1.f12262h
            r2.setTriggerContentMaxDelay(r3)
        Lf2:
            r2.setPersisted(r5)
            int r0 = android.os.Build.VERSION.SDK_INT
            boolean r3 = r1.f12259e
            r2.setRequiresBatteryNotLow(r3)
            boolean r1 = r1.f12260f
            r2.setRequiresStorageNotLow(r1)
            int r1 = r11.f22179k
            if (r1 <= 0) goto L107
            r1 = r6
            goto L108
        L107:
            r1 = r5
        L108:
            if (r7 <= 0) goto L10b
            goto L10c
        L10b:
            r6 = r5
        L10c:
            r3 = 31
            if (r0 < r3) goto L11b
            boolean r4 = r11.f22184q
            if (r4 == 0) goto L11b
            if (r1 != 0) goto L11b
            if (r6 != 0) goto L11b
            C3.D.d(r2)
        L11b:
            r1 = 35
            if (r0 < r1) goto L126
            java.lang.String r0 = r11.f22190x
            if (r0 == 0) goto L126
            O3.j.a(r2, r0)
        L126:
            android.app.job.JobInfo r0 = r2.build()
            M5.r r1 = M5.r.a()
            r1.getClass()
            android.app.job.JobScheduler r1 = r10.f15307b     // Catch: java.lang.IllegalStateException -> L157 java.lang.Throwable -> L15a
            int r0 = r1.schedule(r0)     // Catch: java.lang.IllegalStateException -> L157 java.lang.Throwable -> L15a
            if (r0 != 0) goto L164
            M5.r r0 = M5.r.a()     // Catch: java.lang.IllegalStateException -> L157 java.lang.Throwable -> L15a
            r0.getClass()     // Catch: java.lang.IllegalStateException -> L157 java.lang.Throwable -> L15a
            boolean r0 = r11.f22184q     // Catch: java.lang.IllegalStateException -> L157 java.lang.Throwable -> L15a
            if (r0 == 0) goto L164
            M5.A r0 = r11.f22185r     // Catch: java.lang.IllegalStateException -> L157 java.lang.Throwable -> L15a
            M5.A r1 = M5.A.RUN_AS_NON_EXPEDITED_WORK_REQUEST     // Catch: java.lang.IllegalStateException -> L157 java.lang.Throwable -> L15a
            if (r0 != r1) goto L164
            r11.f22184q = r5     // Catch: java.lang.IllegalStateException -> L157 java.lang.Throwable -> L15a
            M5.r r0 = M5.r.a()     // Catch: java.lang.IllegalStateException -> L157 java.lang.Throwable -> L15a
            r0.getClass()     // Catch: java.lang.IllegalStateException -> L157 java.lang.Throwable -> L15a
            r10.g(r11, r12)     // Catch: java.lang.IllegalStateException -> L157 java.lang.Throwable -> L15a
            return
        L157:
            r0 = move-exception
            r11 = r0
            goto L165
        L15a:
            M5.r r10 = M5.r.a()
            r11.toString()
            r10.getClass()
        L164:
            return
        L165:
            int r12 = P5.a.f15300a
            android.content.Context r12 = r10.f15306a
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r12, r0)
            androidx.work.impl.WorkDatabase r0 = r10.f15309d
            java.lang.String r1 = "workDatabase"
            kotlin.jvm.internal.l.g(r0, r1)
            androidx.work.a r10 = r10.f15310e
            java.lang.String r1 = "configuration"
            kotlin.jvm.internal.l.g(r10, r1)
            int r1 = android.os.Build.VERSION.SDK_INT
            if (r1 < r3) goto L183
            r2 = 150(0x96, float:2.1E-43)
            goto L185
        L183:
            r2 = 100
        L185:
            U5.A r0 = r0.g()
            java.util.List r0 = r0.f()
            int r0 = r0.size()
            r3 = 34
            java.lang.String r4 = "<faulty JobScheduler failed to getPendingJobs>"
            if (r1 < r3) goto L22a
            android.app.job.JobScheduler r1 = P5.a.a(r12)
            r3 = 0
            java.util.List r6 = r1.getAllPendingJobs()     // Catch: java.lang.Throwable -> L1a6
            java.lang.String r7 = "getAllPendingJobs(...)"
            kotlin.jvm.internal.l.f(r6, r7)     // Catch: java.lang.Throwable -> L1a6
            goto L1ae
        L1a6:
            M5.r r6 = M5.r.a()
            r6.getClass()
            r6 = r3
        L1ae:
            if (r6 == 0) goto L24a
            java.util.ArrayList r1 = d(r12, r1)
            if (r1 == 0) goto L1c0
            int r4 = r6.size()
            int r1 = r1.size()
            int r4 = r4 - r1
            goto L1c1
        L1c0:
            r4 = r5
        L1c1:
            if (r4 != 0) goto L1c5
            r1 = r3
            goto L1d6
        L1c5:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r4)
            java.lang.String r4 = " of which are not owned by WorkManager"
            r1.append(r4)
            java.lang.String r1 = r1.toString()
        L1d6:
            java.lang.String r4 = "jobscheduler"
            java.lang.Object r4 = r12.getSystemService(r4)
            java.lang.String r7 = "null cannot be cast to non-null type android.app.job.JobScheduler"
            kotlin.jvm.internal.l.e(r4, r7)
            android.app.job.JobScheduler r4 = (android.app.job.JobScheduler) r4
            java.util.ArrayList r12 = d(r12, r4)
            if (r12 == 0) goto L1ed
            int r5 = r12.size()
        L1ed:
            if (r5 != 0) goto L1f0
            goto L201
        L1f0:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            r12.append(r5)
            java.lang.String r3 = " from WorkManager in the default namespace"
            r12.append(r3)
            java.lang.String r3 = r12.toString()
        L201:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            int r4 = r6.size()
            r12.append(r4)
            java.lang.String r4 = " jobs in \"androidx.work.systemjobscheduler\" namespace"
            r12.append(r4)
            java.lang.String r12 = r12.toString()
            java.lang.String[] r12 = new java.lang.String[]{r12, r1, r3}
            java.util.List r3 = p042bi.n.P(r12)
            r6 = 0
            r8 = 62
            java.lang.String r4 = ",\n"
            r5 = 0
            r7 = 0
            java.lang.String r4 = p042bi.v.j0(r3, r4, r5, r6, r7, r8)
            goto L24a
        L22a:
            android.app.job.JobScheduler r1 = P5.a.a(r12)
            java.util.ArrayList r12 = d(r12, r1)
            if (r12 != 0) goto L235
            goto L24a
        L235:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            int r12 = r12.size()
            r1.append(r12)
            java.lang.String r12 = " jobs from WorkManager"
            r1.append(r12)
            java.lang.String r4 = r1.toString()
        L24a:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r1 = "JobScheduler "
            r12.<init>(r1)
            r12.append(r2)
            java.lang.String r1 = " job limit exceeded.\nIn JobScheduler there are "
            r12.append(r1)
            r12.append(r4)
            java.lang.String r1 = ".\nThere are "
            r12.append(r1)
            r12.append(r0)
            java.lang.String r0 = " jobs tracked by WorkManager's database;\nthe Configuration limit is "
            r12.append(r0)
            int r10 = r10.f34060k
            r0 = 46
            java.lang.String r10 = J3.C1366x.d(r12, r10, r0)
            M5.r r12 = M5.r.a()
            r12.getClass()
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            r12.<init>(r10, r11)
            throw r12
    }
}
