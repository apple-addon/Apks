package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import p163Hd.AbstractC1958u;
import p163Hd.C1949l;
import p163Hd.C1962y;
import p196J4.RunnableC2800w;
import p286Nd.C3982l;
import p286Nd.RunnableC3976f;
import p370Rd.C5112a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class JobInfoSchedulerService extends JobService {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f53895a = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i10 = jobParameters.getExtras().getInt("priority");
        int i11 = jobParameters.getExtras().getInt("attemptNumber");
        C1962y.m3270b(getApplicationContext());
        C1949l.a aVarM3265a = AbstractC1958u.m3265a();
        aVarM3265a.m3258b(string);
        aVarM3265a.f6332c = C5112a.m7409b(i10);
        if (string2 != null) {
            aVarM3265a.f6331b = Base64.decode(string2, 0);
        }
        C3982l c3982l = C1962y.m3269a().f6359d;
        C1949l c1949lM3257a = aVarM3265a.m3257a();
        RunnableC2800w runnableC2800w = new RunnableC2800w(this, 3, jobParameters);
        c3982l.getClass();
        c3982l.f13582e.execute(new RunnableC3976f(c3982l, c1949lM3257a, i11, runnableC2800w));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
