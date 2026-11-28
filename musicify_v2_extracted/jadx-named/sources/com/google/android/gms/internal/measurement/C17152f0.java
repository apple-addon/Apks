package com.google.android.gms.internal.measurement;

import android.annotation.TargetApi;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.os.UserHandle;
import android.util.Log;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.f0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@TargetApi(24)
public final class C17152f0 {

    /* JADX INFO: renamed from: b */
    public static final Method f55178b;

    /* JADX INFO: renamed from: c */
    public static final Method f55179c;

    /* JADX INFO: renamed from: a */
    public final JobScheduler f55180a;

    static {
        Method declaredMethod;
        Method declaredMethod2 = null;
        try {
            declaredMethod = JobScheduler.class.getDeclaredMethod("scheduleAsPackage", JobInfo.class, String.class, Integer.TYPE, String.class);
        } catch (NoSuchMethodException unused) {
            Log.isLoggable("JobSchedulerCompat", 6);
            declaredMethod = null;
        }
        f55178b = declaredMethod;
        try {
            declaredMethod2 = UserHandle.class.getDeclaredMethod("myUserId", new Class[0]);
        } catch (NoSuchMethodException unused2) {
            Log.isLoggable("JobSchedulerCompat", 6);
        }
        f55179c = declaredMethod2;
    }

    public C17152f0(JobScheduler jobScheduler) {
        this.f55180a = jobScheduler;
    }
}
