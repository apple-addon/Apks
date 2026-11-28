package p371Re;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.job.JobScheduler;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.internal.measurement.C17160g0;

/* JADX INFO: renamed from: Re.Q3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5197Q3 extends AbstractC5236Y3 {

    /* JADX INFO: renamed from: d */
    public final AlarmManager f17796d;

    /* JADX INFO: renamed from: e */
    public C5192P3 f17797e;

    /* JADX INFO: renamed from: f */
    public Integer f17798f;

    public C5197Q3(C5259c4 c5259c4) {
        super(c5259c4);
        this.f17796d = (AlarmManager) this.f18376a.f17811a.getSystemService("alarm");
    }

    @Override // p371Re.AbstractC5236Y3
    /* JADX INFO: renamed from: o */
    public final boolean mo7415o() {
        C5198R0 c5198r0 = this.f18376a;
        AlarmManager alarmManager = this.f17796d;
        if (alarmManager != null) {
            Context context = c5198r0.f17811a;
            alarmManager.cancel(PendingIntent.getBroadcast(context, 0, new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD"), C17160g0.f55193a));
        }
        JobScheduler jobScheduler = (JobScheduler) c5198r0.f17811a.getSystemService("jobscheduler");
        if (jobScheduler != null) {
            jobScheduler.cancel(m7578q());
        }
        return false;
    }

    /* JADX INFO: renamed from: p */
    public final void m7577p() {
        m7639m();
        mo7589j().f18220H.m7868b("Unscheduling upload");
        C5198R0 c5198r0 = this.f18376a;
        AlarmManager alarmManager = this.f17796d;
        if (alarmManager != null) {
            Context context = c5198r0.f17811a;
            alarmManager.cancel(PendingIntent.getBroadcast(context, 0, new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD"), C17160g0.f55193a));
        }
        m7579r().m7967a();
        JobScheduler jobScheduler = (JobScheduler) c5198r0.f17811a.getSystemService("jobscheduler");
        if (jobScheduler != null) {
            jobScheduler.cancel(m7578q());
        }
    }

    /* JADX INFO: renamed from: q */
    public final int m7578q() {
        if (this.f17798f == null) {
            this.f17798f = Integer.valueOf(("measurement" + this.f18376a.f17811a.getPackageName()).hashCode());
        }
        return this.f17798f.intValue();
    }

    /* JADX INFO: renamed from: r */
    public final AbstractC5368v m7579r() {
        if (this.f17797e == null) {
            this.f17797e = new C5192P3(this, this.f17874b.f18009x);
        }
        return this.f17797e;
    }
}
