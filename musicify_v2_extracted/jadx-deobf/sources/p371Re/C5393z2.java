package p371Re;

import android.annotation.TargetApi;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.os.PersistableBundle;
import com.google.android.gms.internal.measurement.C17057S1;
import ne.C20856m;

/* JADX INFO: renamed from: Re.z2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5393z2 extends AbstractC5297j0 {

    /* JADX INFO: renamed from: c */
    public JobScheduler f18480c;

    @Override // p371Re.AbstractC5297j0
    /* JADX INFO: renamed from: m */
    public final boolean mo7418m() {
        return true;
    }

    @TargetApi(24)
    /* JADX INFO: renamed from: p */
    public final void m8022p(long j10) {
        m7749n();
        mo7517g();
        JobScheduler jobScheduler = this.f18480c;
        C5198R0 c5198r0 = this.f18376a;
        if (jobScheduler != null) {
            if (jobScheduler.getPendingJob(("measurement-client" + c5198r0.f17811a.getPackageName()).hashCode()) != null) {
                mo7589j().f18220H.m7868b("[sgtm] There's an existing pending job, skip this schedule.");
                return;
            }
        }
        C17057S1.b bVarM8023q = m8023q();
        if (bVarM8023q != C17057S1.b.CLIENT_UPLOAD_ELIGIBLE) {
            mo7589j().f18220H.m7867a(bVarM8023q.name(), "[sgtm] Not eligible for Scion upload");
            return;
        }
        mo7589j().f18220H.m7867a(Long.valueOf(j10), "[sgtm] Scheduling Scion upload, millis");
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("action", "com.google.android.gms.measurement.SCION_UPLOAD");
        JobInfo jobInfoBuild = new JobInfo.Builder(("measurement-client" + c5198r0.f17811a.getPackageName()).hashCode(), new ComponentName(c5198r0.f17811a, "com.google.android.gms.measurement.AppMeasurementJobService")).setRequiredNetworkType(1).setMinimumLatency(j10).setOverrideDeadline(j10 << 1).setExtras(persistableBundle).build();
        JobScheduler jobScheduler2 = this.f18480c;
        C20856m.m27427h(jobScheduler2);
        mo7589j().f18220H.m7867a(jobScheduler2.schedule(jobInfoBuild) == 1 ? "SUCCESS" : "FAILURE", "[sgtm] Scion upload job scheduled with result");
    }

    /* JADX INFO: renamed from: q */
    public final C17057S1.b m8023q() {
        m7749n();
        mo7517g();
        C5198R0 c5198r0 = this.f18376a;
        if (!c5198r0.f17823g.m7745r(null, C5153I.f17550Q0)) {
            return C17057S1.b.CLIENT_FLAG_OFF;
        }
        if (this.f18480c == null) {
            return C17057S1.b.MISSING_JOB_SCHEDULER;
        }
        C5296j c5296j = c5198r0.f17823g;
        Boolean boolM7744q = c5296j.m7744q("google_analytics_sgtm_upload_enabled");
        if (!(boolM7744q == null ? false : boolM7744q.booleanValue())) {
            return C17057S1.b.NOT_ENABLED_IN_MANIFEST;
        }
        if (!c5296j.m7745r(null, C5153I.f17554S0)) {
            return C17057S1.b.SDK_TOO_OLD;
        }
        if (C5331o4.m7881e0(c5198r0.f17811a)) {
            return !c5198r0.m7598s().m7499y() ? C17057S1.b.NON_PLAY_MODE : C17057S1.b.CLIENT_UPLOAD_ELIGIBLE;
        }
        return C17057S1.b.MEASUREMENT_SERVICE_NOT_ENABLED;
    }
}
