package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import Hd.l;
import Hd.u;
import Hd.y;
import J4.RunnableC1478w;
import Nd.f;
import Rd.a;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class JobInfoSchedulerService extends JobService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f52479a = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i10 = jobParameters.getExtras().getInt("priority");
        int i11 = jobParameters.getExtras().getInt("attemptNumber");
        y.b(getApplicationContext());
        l.a aVarA = u.a();
        aVarA.b(string);
        aVarA.f6278c = a.b(i10);
        if (string2 != null) {
            aVarA.f6277b = Base64.decode(string2, 0);
        }
        Nd.l lVar = y.a().f6305d;
        l lVarA = aVarA.a();
        RunnableC1478w runnableC1478w = new RunnableC1478w(this, 3, jobParameters);
        lVar.getClass();
        lVar.f13412e.execute(new f(lVar, lVarA, i11, runnableC1478w));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
