package com.google.android.datatransport.runtime.scheduling.jobscheduling;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class JobInfoSchedulerService extends android.app.job.JobService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f52479a = 0;

    public JobInfoSchedulerService() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(android.app.job.JobParameters r6) {
            r5 = this;
            android.os.PersistableBundle r0 = r6.getExtras()
            java.lang.String r1 = "backendName"
            java.lang.String r0 = r0.getString(r1)
            android.os.PersistableBundle r1 = r6.getExtras()
            java.lang.String r2 = "extras"
            java.lang.String r1 = r1.getString(r2)
            android.os.PersistableBundle r2 = r6.getExtras()
            java.lang.String r3 = "priority"
            int r2 = r2.getInt(r3)
            android.os.PersistableBundle r3 = r6.getExtras()
            java.lang.String r4 = "attemptNumber"
            int r3 = r3.getInt(r4)
            android.content.Context r4 = r5.getApplicationContext()
            Hd.y.b(r4)
            Hd.l$a r4 = Hd.u.a()
            r4.b(r0)
            Ed.e r0 = Rd.a.b(r2)
            r4.f6278c = r0
            if (r1 == 0) goto L45
            r0 = 0
            byte[] r0 = android.util.Base64.decode(r1, r0)
            r4.f6277b = r0
        L45:
            Hd.y r0 = Hd.y.a()
            Nd.l r0 = r0.f6305d
            Hd.l r1 = r4.a()
            J4.w r2 = new J4.w
            r4 = 3
            r2.<init>(r5, r4, r6)
            r0.getClass()
            Nd.f r5 = new Nd.f
            r5.<init>(r0, r1, r3, r2)
            java.util.concurrent.Executor r6 = r0.f13412e
            r6.execute(r5)
            r5 = 1
            return r5
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(android.app.job.JobParameters r1) {
            r0 = this;
            r0 = 1
            return r0
    }
}
