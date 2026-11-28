package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@android.annotation.TargetApi(24)
public final class C4595f0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.lang.reflect.Method f53734b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.lang.reflect.Method f53735c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.app.job.JobScheduler f53736a;

    static {
            java.lang.String r0 = "JobSchedulerCompat"
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            r2 = 0
            r3 = 6
            java.lang.Class<android.app.job.JobScheduler> r4 = android.app.job.JobScheduler.class
            java.lang.String r5 = "scheduleAsPackage"
            java.lang.Class<android.app.job.JobInfo> r6 = android.app.job.JobInfo.class
            java.lang.Class r7 = java.lang.Integer.TYPE     // Catch: java.lang.NoSuchMethodException -> L17
            java.lang.Class[] r1 = new java.lang.Class[]{r6, r1, r7, r1}     // Catch: java.lang.NoSuchMethodException -> L17
            java.lang.reflect.Method r1 = r4.getDeclaredMethod(r5, r1)     // Catch: java.lang.NoSuchMethodException -> L17
            goto L1b
        L17:
            android.util.Log.isLoggable(r0, r3)
            r1 = r2
        L1b:
            com.google.android.gms.internal.measurement.C4595f0.f53734b = r1
            java.lang.Class<android.os.UserHandle> r1 = android.os.UserHandle.class
            java.lang.String r4 = "myUserId"
            r5 = 0
            java.lang.Class[] r5 = new java.lang.Class[r5]     // Catch: java.lang.NoSuchMethodException -> L29
            java.lang.reflect.Method r2 = r1.getDeclaredMethod(r4, r5)     // Catch: java.lang.NoSuchMethodException -> L29
            goto L2c
        L29:
            android.util.Log.isLoggable(r0, r3)
        L2c:
            com.google.android.gms.internal.measurement.C4595f0.f53735c = r2
            return
    }

    public C4595f0(android.app.job.JobScheduler r1) {
            r0 = this;
            r0.<init>()
            r0.f53736a = r1
            return
    }
}
