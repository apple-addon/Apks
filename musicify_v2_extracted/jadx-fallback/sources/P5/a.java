package P5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f15300a = 0;

    static {
            java.lang.String r0 = "SystemJobScheduler"
            java.lang.String r0 = M5.r.b(r0)
            java.lang.String r1 = "tagWithPrefix(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            return
    }

    public static final android.app.job.JobScheduler a(android.content.Context r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "jobscheduler"
            java.lang.Object r2 = r2.getSystemService(r0)
            java.lang.String r0 = "null cannot be cast to non-null type android.app.job.JobScheduler"
            kotlin.jvm.internal.l.e(r2, r0)
            android.app.job.JobScheduler r2 = (android.app.job.JobScheduler) r2
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto L21
            android.app.job.JobScheduler r2 = A1.C0939c.c(r2)
            java.lang.String r0 = "forNamespace(...)"
            kotlin.jvm.internal.l.f(r2, r0)
        L21:
            return r2
    }
}
