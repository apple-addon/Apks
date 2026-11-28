package A1;

/* JADX INFO: renamed from: A1.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0939c {
    public static /* bridge */ /* synthetic */ int a() {
            int r0 = android.view.WindowInsets.Type.systemOverlays()
            return r0
    }

    public static /* bridge */ /* synthetic */ int b(android.view.ViewConfiguration r0) {
            int r0 = r0.getScaledHandwritingGestureLineMargin()
            return r0
    }

    public static /* bridge */ /* synthetic */ android.app.job.JobScheduler c(android.app.job.JobScheduler r1) {
            java.lang.String r0 = "androidx.work.systemjobscheduler"
            android.app.job.JobScheduler r1 = r1.forNamespace(r0)
            return r1
    }

    public static /* synthetic */ android.text.GraphemeClusterSegmentFinder d(java.lang.CharSequence r1, android.text.TextPaint r2) {
            android.text.GraphemeClusterSegmentFinder r0 = new android.text.GraphemeClusterSegmentFinder
            r0.<init>(r1, r2)
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Class e() {
            java.lang.Class<android.adservices.measurement.MeasurementManager> r0 = android.adservices.measurement.MeasurementManager.class
            return r0
    }
}
