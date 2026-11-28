package Nd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d implements Nd.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f13387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Od.d f13388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Nd.e f13389c;

    public d(android.content.Context r1, Od.d r2, Nd.e r3) {
            r0 = this;
            r0.<init>()
            r0.f13387a = r1
            r0.f13388b = r2
            r0.f13389c = r3
            return
    }

    @Override // Nd.q
    public final void a(Hd.u r10, int r11, boolean r12) {
            r9 = this;
            android.content.ComponentName r0 = new android.content.ComponentName
            android.content.Context r1 = r9.f13387a
            java.lang.Class<com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService> r2 = com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService.class
            r0.<init>(r1, r2)
            java.lang.String r2 = "jobscheduler"
            java.lang.Object r2 = r1.getSystemService(r2)
            android.app.job.JobScheduler r2 = (android.app.job.JobScheduler) r2
            java.util.zip.Adler32 r3 = new java.util.zip.Adler32
            r3.<init>()
            java.lang.String r1 = r1.getPackageName()
            java.lang.String r4 = "UTF-8"
            java.nio.charset.Charset r5 = java.nio.charset.Charset.forName(r4)
            byte[] r1 = r1.getBytes(r5)
            r3.update(r1)
            java.lang.String r1 = r10.b()
            java.nio.charset.Charset r4 = java.nio.charset.Charset.forName(r4)
            byte[] r1 = r1.getBytes(r4)
            r3.update(r1)
            r1 = 4
            java.nio.ByteBuffer r1 = java.nio.ByteBuffer.allocate(r1)
            Ed.e r4 = r10.d()
            int r4 = Rd.a.a(r4)
            java.nio.ByteBuffer r1 = r1.putInt(r4)
            byte[] r1 = r1.array()
            r3.update(r1)
            byte[] r1 = r10.c()
            if (r1 == 0) goto L5b
            byte[] r1 = r10.c()
            r3.update(r1)
        L5b:
            long r3 = r3.getValue()
            int r1 = (int) r3
            java.lang.String r3 = "JobInfoScheduler"
            java.lang.String r4 = "attemptNumber"
            if (r12 != 0) goto L90
            java.util.List r12 = r2.getAllPendingJobs()
            java.util.Iterator r12 = r12.iterator()
        L6e:
            boolean r5 = r12.hasNext()
            if (r5 == 0) goto L90
            java.lang.Object r5 = r12.next()
            android.app.job.JobInfo r5 = (android.app.job.JobInfo) r5
            android.os.PersistableBundle r6 = r5.getExtras()
            int r6 = r6.getInt(r4)
            int r5 = r5.getId()
            if (r5 != r1) goto L6e
            if (r6 < r11) goto L90
            java.lang.String r9 = "Upload for context %s is already scheduled. Returning..."
            Ld.a.a(r3, r9, r10)
            return
        L90:
            Od.d r12 = r9.f13388b
            long r5 = r12.G0(r10)
            android.app.job.JobInfo$Builder r12 = new android.app.job.JobInfo$Builder
            r12.<init>(r1, r0)
            Ed.e r0 = r10.d()
            Nd.e r9 = r9.f13389c
            long r7 = r9.b(r0, r5, r11)
            r12.setMinimumLatency(r7)
            java.util.Map r7 = r9.c()
            java.lang.Object r0 = r7.get(r0)
            Nd.e$a r0 = (Nd.e.a) r0
            java.util.Set r0 = r0.b()
            Nd.e$b r7 = Nd.e.b.NETWORK_UNMETERED
            boolean r7 = r0.contains(r7)
            r8 = 1
            if (r7 == 0) goto Lc4
            r7 = 2
            r12.setRequiredNetworkType(r7)
            goto Lc7
        Lc4:
            r12.setRequiredNetworkType(r8)
        Lc7:
            Nd.e$b r7 = Nd.e.b.DEVICE_CHARGING
            boolean r7 = r0.contains(r7)
            if (r7 == 0) goto Ld2
            r12.setRequiresCharging(r8)
        Ld2:
            Nd.e$b r7 = Nd.e.b.DEVICE_IDLE
            boolean r0 = r0.contains(r7)
            if (r0 == 0) goto Ldd
            r12.setRequiresDeviceIdle(r8)
        Ldd:
            android.os.PersistableBundle r0 = new android.os.PersistableBundle
            r0.<init>()
            r0.putInt(r4, r11)
            java.lang.String r4 = "backendName"
            java.lang.String r7 = r10.b()
            r0.putString(r4, r7)
            Ed.e r4 = r10.d()
            int r4 = Rd.a.a(r4)
            java.lang.String r7 = "priority"
            r0.putInt(r7, r4)
            byte[] r4 = r10.c()
            if (r4 == 0) goto L10f
            byte[] r4 = r10.c()
            r7 = 0
            java.lang.String r4 = android.util.Base64.encodeToString(r4, r7)
            java.lang.String r7 = "extras"
            r0.putString(r7, r4)
        L10f:
            r12.setExtras(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            Ed.e r1 = r10.d()
            long r7 = r9.b(r1, r5, r11)
            java.lang.Long r9 = java.lang.Long.valueOf(r7)
            java.lang.Long r1 = java.lang.Long.valueOf(r5)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            java.lang.Object[] r9 = new java.lang.Object[]{r10, r0, r9, r1, r11}
            java.lang.String r10 = "TRuntime."
            java.lang.String r10 = r10.concat(r3)
            r11 = 3
            boolean r10 = android.util.Log.isLoggable(r10, r11)
            if (r10 == 0) goto L140
            java.lang.String r10 = "Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d"
            java.lang.String.format(r10, r9)
        L140:
            android.app.job.JobInfo r9 = r12.build()
            r2.schedule(r9)
            return
    }

    @Override // Nd.q
    public final void b(Hd.u r2, int r3) {
            r1 = this;
            r0 = 0
            r1.a(r2, r3, r0)
            return
    }
}
