package Re;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.job.JobScheduler;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.internal.measurement.C4602g0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Q3 extends Y3 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AlarmManager f17568d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public P3 f17569e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Integer f17570f;

    public Q3(c4 c4Var) {
        super(c4Var);
        this.f17568d = (AlarmManager) this.f18141a.f17583a.getSystemService("alarm");
    }

    @Override // Re.Y3
    public final boolean o() {
        R0 r10 = this.f18141a;
        AlarmManager alarmManager = this.f17568d;
        if (alarmManager != null) {
            Context context = r10.f17583a;
            alarmManager.cancel(PendingIntent.getBroadcast(context, 0, new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD"), C4602g0.f53749a));
        }
        JobScheduler jobScheduler = (JobScheduler) r10.f17583a.getSystemService("jobscheduler");
        if (jobScheduler != null) {
            jobScheduler.cancel(q());
        }
        return false;
    }

    public final void p() {
        m();
        j().f17987H.b("Unscheduling upload");
        R0 r10 = this.f18141a;
        AlarmManager alarmManager = this.f17568d;
        if (alarmManager != null) {
            Context context = r10.f17583a;
            alarmManager.cancel(PendingIntent.getBroadcast(context, 0, new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD"), C4602g0.f53749a));
        }
        r().a();
        JobScheduler jobScheduler = (JobScheduler) r10.f17583a.getSystemService("jobscheduler");
        if (jobScheduler != null) {
            jobScheduler.cancel(q());
        }
    }

    public final int q() {
        if (this.f17570f == null) {
            this.f17570f = Integer.valueOf(("measurement" + this.f18141a.f17583a.getPackageName()).hashCode());
        }
        return this.f17570f.intValue();
    }

    public final AbstractC1990v r() {
        if (this.f17569e == null) {
            this.f17569e = new P3(this, this.f17645b.f17778x);
        }
        return this.f17569e;
    }
}
