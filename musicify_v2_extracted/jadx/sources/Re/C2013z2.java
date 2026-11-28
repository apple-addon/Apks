package Re;

import android.annotation.TargetApi;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.os.PersistableBundle;
import p283ne.C5538m;

/* JADX INFO: renamed from: Re.z2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2013z2 extends AbstractC1932j0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public JobScheduler f18244c;

    @Override // Re.AbstractC1932j0
    public final boolean m() {
        return true;
    }

    @TargetApi(24)
    public final void p(long j10) {
        n();
        g();
        JobScheduler jobScheduler = this.f18244c;
        R0 r10 = this.f18141a;
        if (jobScheduler != null) {
            if (jobScheduler.getPendingJob(("measurement-client" + r10.f17583a.getPackageName()).hashCode()) != null) {
                j().f17987H.b("[sgtm] There's an existing pending job, skip this schedule.");
                return;
            }
        }
        com.google.android.gms.internal.measurement.S1.b bVarQ = q();
        if (bVarQ != com.google.android.gms.internal.measurement.S1.b.CLIENT_UPLOAD_ELIGIBLE) {
            j().f17987H.a(bVarQ.name(), "[sgtm] Not eligible for Scion upload");
            return;
        }
        j().f17987H.a(Long.valueOf(j10), "[sgtm] Scheduling Scion upload, millis");
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("action", "com.google.android.gms.measurement.SCION_UPLOAD");
        JobInfo jobInfoBuild = new JobInfo.Builder(("measurement-client" + r10.f17583a.getPackageName()).hashCode(), new ComponentName(r10.f17583a, "com.google.android.gms.measurement.AppMeasurementJobService")).setRequiredNetworkType(1).setMinimumLatency(j10).setOverrideDeadline(j10 << 1).setExtras(persistableBundle).build();
        JobScheduler jobScheduler2 = this.f18244c;
        C5538m.h(jobScheduler2);
        j().f17987H.a(jobScheduler2.schedule(jobInfoBuild) == 1 ? "SUCCESS" : "FAILURE", "[sgtm] Scion upload job scheduled with result");
    }

    public final com.google.android.gms.internal.measurement.S1.b q() {
        n();
        g();
        R0 r10 = this.f18141a;
        if (!r10.f17595g.r(null, I.f17329Q0)) {
            return com.google.android.gms.internal.measurement.S1.b.CLIENT_FLAG_OFF;
        }
        if (this.f18244c == null) {
            return com.google.android.gms.internal.measurement.S1.b.MISSING_JOB_SCHEDULER;
        }
        C1931j c1931j = r10.f17595g;
        Boolean boolQ = c1931j.q("google_analytics_sgtm_upload_enabled");
        if (!(boolQ == null ? false : boolQ.booleanValue())) {
            return com.google.android.gms.internal.measurement.S1.b.NOT_ENABLED_IN_MANIFEST;
        }
        if (!c1931j.r(null, I.f17333S0)) {
            return com.google.android.gms.internal.measurement.S1.b.SDK_TOO_OLD;
        }
        if (o4.e0(r10.f17583a)) {
            return !r10.s().y() ? com.google.android.gms.internal.measurement.S1.b.NON_PLAY_MODE : com.google.android.gms.internal.measurement.S1.b.CLIENT_UPLOAD_ELIGIBLE;
        }
        return com.google.android.gms.internal.measurement.S1.b.MEASUREMENT_SERVICE_NOT_ENABLED;
    }
}
