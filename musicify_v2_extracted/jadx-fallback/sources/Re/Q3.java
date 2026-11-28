package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Q3 extends Re.Y3 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.app.AlarmManager f17568d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Re.P3 f17569e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.lang.Integer f17570f;

    public Q3(Re.c4 r2) {
            r1 = this;
            r1.<init>(r2)
            Re.R0 r2 = r1.f18141a
            android.content.Context r2 = r2.f17583a
            java.lang.String r0 = "alarm"
            java.lang.Object r2 = r2.getSystemService(r0)
            android.app.AlarmManager r2 = (android.app.AlarmManager) r2
            r1.f17568d = r2
            return
    }

    @Override // Re.Y3
    public final boolean o() {
            r6 = this;
            r0 = 0
            Re.R0 r1 = r6.f18141a
            android.app.AlarmManager r2 = r6.f17568d
            if (r2 == 0) goto L23
            android.content.Context r3 = r1.f17583a
            android.content.Intent r4 = new android.content.Intent
            r4.<init>()
            java.lang.String r5 = "com.google.android.gms.measurement.AppMeasurementReceiver"
            android.content.Intent r4 = r4.setClassName(r3, r5)
            java.lang.String r5 = "com.google.android.gms.measurement.UPLOAD"
            android.content.Intent r4 = r4.setAction(r5)
            int r5 = com.google.android.gms.internal.measurement.C4602g0.f53749a
            android.app.PendingIntent r3 = android.app.PendingIntent.getBroadcast(r3, r0, r4, r5)
            r2.cancel(r3)
        L23:
            android.content.Context r1 = r1.f17583a
            java.lang.String r2 = "jobscheduler"
            java.lang.Object r1 = r1.getSystemService(r2)
            android.app.job.JobScheduler r1 = (android.app.job.JobScheduler) r1
            if (r1 == 0) goto L36
            int r6 = r6.q()
            r1.cancel(r6)
        L36:
            return r0
    }

    public final void p() {
            r6 = this;
            r6.m()
            Re.m0 r0 = r6.j()
            java.lang.String r1 = "Unscheduling upload"
            Re.o0 r0 = r0.f17987H
            r0.b(r1)
            Re.R0 r0 = r6.f18141a
            android.app.AlarmManager r1 = r6.f17568d
            if (r1 == 0) goto L31
            android.content.Context r2 = r0.f17583a
            android.content.Intent r3 = new android.content.Intent
            r3.<init>()
            java.lang.String r4 = "com.google.android.gms.measurement.AppMeasurementReceiver"
            android.content.Intent r3 = r3.setClassName(r2, r4)
            java.lang.String r4 = "com.google.android.gms.measurement.UPLOAD"
            android.content.Intent r3 = r3.setAction(r4)
            int r4 = com.google.android.gms.internal.measurement.C4602g0.f53749a
            r5 = 0
            android.app.PendingIntent r2 = android.app.PendingIntent.getBroadcast(r2, r5, r3, r4)
            r1.cancel(r2)
        L31:
            Re.v r1 = r6.r()
            r1.a()
            android.content.Context r0 = r0.f17583a
            java.lang.String r1 = "jobscheduler"
            java.lang.Object r0 = r0.getSystemService(r1)
            android.app.job.JobScheduler r0 = (android.app.job.JobScheduler) r0
            if (r0 == 0) goto L4b
            int r6 = r6.q()
            r0.cancel(r6)
        L4b:
            return
    }

    public final int q() {
            r3 = this;
            java.lang.Integer r0 = r3.f17570f
            if (r0 != 0) goto L24
            Re.R0 r0 = r3.f18141a
            android.content.Context r0 = r0.f17583a
            java.lang.String r0 = r0.getPackageName()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "measurement"
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            int r0 = r0.hashCode()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r3.f17570f = r0
        L24:
            java.lang.Integer r3 = r3.f17570f
            int r3 = r3.intValue()
            return r3
    }

    public final Re.AbstractC1990v r() {
            r2 = this;
            Re.P3 r0 = r2.f17569e
            if (r0 != 0) goto Lf
            Re.P3 r0 = new Re.P3
            Re.c4 r1 = r2.f17645b
            Re.R0 r1 = r1.f17778x
            r0.<init>(r2, r1)
            r2.f17569e = r0
        Lf:
            Re.P3 r2 = r2.f17569e
            return r2
    }
}
