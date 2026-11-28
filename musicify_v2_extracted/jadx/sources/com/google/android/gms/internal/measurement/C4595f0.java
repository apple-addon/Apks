package com.google.android.gms.internal.measurement;

import android.annotation.TargetApi;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.os.UserHandle;
import android.util.Log;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@TargetApi(24)
public final class C4595f0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Method f53734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Method f53735c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JobScheduler f53736a;

    static {
        Method declaredMethod;
        Method declaredMethod2 = null;
        try {
            declaredMethod = JobScheduler.class.getDeclaredMethod("scheduleAsPackage", JobInfo.class, String.class, Integer.TYPE, String.class);
        } catch (NoSuchMethodException unused) {
            Log.isLoggable("JobSchedulerCompat", 6);
            declaredMethod = null;
        }
        f53734b = declaredMethod;
        try {
            declaredMethod2 = UserHandle.class.getDeclaredMethod("myUserId", new Class[0]);
        } catch (NoSuchMethodException unused2) {
            Log.isLoggable("JobSchedulerCompat", 6);
        }
        f53735c = declaredMethod2;
    }

    public C4595f0(JobScheduler jobScheduler) {
        this.f53736a = jobScheduler;
    }
}
