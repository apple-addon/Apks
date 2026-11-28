package p320P5;

import android.app.job.JobScheduler;
import android.content.Context;
import android.os.Build;
import kotlin.jvm.internal.C19981l;
import p258M5.AbstractC3639r;

/* JADX INFO: renamed from: P5.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4580a {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f15489a = 0;

    static {
        C19981l.m26524f(AbstractC3639r.m5644b("SystemJobScheduler"), "tagWithPrefix(...)");
    }

    /* JADX INFO: renamed from: a */
    public static final JobScheduler m6889a(Context context) {
        C19981l.m26525g(context, "<this>");
        Object systemService = context.getSystemService("jobscheduler");
        C19981l.m26523e(systemService, "null cannot be cast to non-null type android.app.job.JobScheduler");
        JobScheduler jobScheduler = (JobScheduler) systemService;
        if (Build.VERSION.SDK_INT < 34) {
            return jobScheduler;
        }
        JobScheduler jobSchedulerForNamespace = jobScheduler.forNamespace("androidx.work.systemjobscheduler");
        C19981l.m26524f(jobSchedulerForNamespace, "forNamespace(...)");
        return jobSchedulerForNamespace;
    }
}
