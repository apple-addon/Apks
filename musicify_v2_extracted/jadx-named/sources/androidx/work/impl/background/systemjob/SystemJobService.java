package androidx.work.impl.background.systemjob;

import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.Build;
import android.os.Looper;
import android.os.PersistableBundle;
import androidx.work.WorkerParameters;
import java.util.Arrays;
import java.util.HashMap;
import p094E6.C1002a;
import p118F9.C1364j;
import p258M5.AbstractC3639r;
import p279N5.C3868X;
import p279N5.C3870Z;
import p279N5.C3901p;
import p279N5.C3908v;
import p279N5.InterfaceC3873b;
import p424U5.C6657r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class SystemJobService extends JobService implements InterfaceC3873b {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f34595e = 0;

    /* JADX INFO: renamed from: a */
    public C3870Z f34596a;

    /* JADX INFO: renamed from: b */
    public final HashMap f34597b = new HashMap();

    /* JADX INFO: renamed from: c */
    public final C1002a f34598c = new C1002a();

    /* JADX INFO: renamed from: d */
    public C3868X f34599d;

    /* JADX INFO: renamed from: androidx.work.impl.background.systemjob.SystemJobService$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class C9555a {
        /* JADX INFO: renamed from: a */
        public static int m13944a(JobParameters jobParameters) {
            int stopReason = jobParameters.getStopReason();
            int i10 = SystemJobService.f34595e;
            switch (stopReason) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                    return stopReason;
                default:
                    return -512;
            }
        }
    }

    static {
        AbstractC3639r.m5644b("SystemJobService");
    }

    /* JADX INFO: renamed from: a */
    public static void m13942a(String str) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(C1364j.m2297c("Cannot invoke ", str, " on a background thread"));
        }
    }

    /* JADX INFO: renamed from: b */
    public static C6657r m13943b(JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new C6657r(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION"));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // p279N5.InterfaceC3873b
    /* JADX INFO: renamed from: d */
    public final void mo5956d(C6657r c6657r, boolean z10) {
        m13942a("onExecuted");
        AbstractC3639r abstractC3639rM5643a = AbstractC3639r.m5643a();
        String str = c6657r.f22438a;
        abstractC3639rM5643a.getClass();
        JobParameters jobParameters = (JobParameters) this.f34597b.remove(c6657r);
        this.f34598c.m1724a(c6657r);
        if (jobParameters != null) {
            jobFinished(jobParameters, z10);
        }
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        try {
            C3870Z c3870zM5949f = C3870Z.m5949f(getApplicationContext());
            this.f34596a = c3870zM5949f;
            C3901p c3901p = c3870zM5949f.f13178f;
            this.f34599d = new C3868X(c3901p, c3870zM5949f.f13176d);
            c3901p.m5975a(this);
        } catch (IllegalStateException e10) {
            if (!Application.class.equals(getApplication().getClass())) {
                throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e10);
            }
            AbstractC3639r.m5643a().getClass();
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        C3870Z c3870z = this.f34596a;
        if (c3870z != null) {
            C3901p c3901p = c3870z.f13178f;
            synchronized (c3901p.f13274k) {
                c3901p.f13273j.remove(this);
            }
        }
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        m13942a("onStartJob");
        if (this.f34596a == null) {
            AbstractC3639r.m5643a().getClass();
            jobFinished(jobParameters, true);
            return false;
        }
        C6657r c6657rM13943b = m13943b(jobParameters);
        if (c6657rM13943b == null) {
            AbstractC3639r.m5643a().getClass();
            return false;
        }
        HashMap map = this.f34597b;
        if (map.containsKey(c6657rM13943b)) {
            AbstractC3639r abstractC3639rM5643a = AbstractC3639r.m5643a();
            c6657rM13943b.toString();
            abstractC3639rM5643a.getClass();
            return false;
        }
        AbstractC3639r abstractC3639rM5643a2 = AbstractC3639r.m5643a();
        c6657rM13943b.toString();
        abstractC3639rM5643a2.getClass();
        map.put(c6657rM13943b, jobParameters);
        WorkerParameters.C9551a c9551a = new WorkerParameters.C9551a();
        if (jobParameters.getTriggeredContentUris() != null) {
            c9551a.f34568b = Arrays.asList(jobParameters.getTriggeredContentUris());
        }
        if (jobParameters.getTriggeredContentAuthorities() != null) {
            c9551a.f34567a = Arrays.asList(jobParameters.getTriggeredContentAuthorities());
        }
        c9551a.f34569c = jobParameters.getNetwork();
        this.f34599d.m5946a(this.f34598c.m1726d(c6657rM13943b), c9551a);
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        boolean zContains;
        m13942a("onStopJob");
        if (this.f34596a == null) {
            AbstractC3639r.m5643a().getClass();
            return true;
        }
        C6657r c6657rM13943b = m13943b(jobParameters);
        if (c6657rM13943b == null) {
            AbstractC3639r.m5643a().getClass();
            return false;
        }
        AbstractC3639r abstractC3639rM5643a = AbstractC3639r.m5643a();
        c6657rM13943b.toString();
        abstractC3639rM5643a.getClass();
        this.f34597b.remove(c6657rM13943b);
        C3908v c3908vM1724a = this.f34598c.m1724a(c6657rM13943b);
        if (c3908vM1724a != null) {
            int iM13944a = Build.VERSION.SDK_INT >= 31 ? C9555a.m13944a(jobParameters) : -512;
            C3868X c3868x = this.f34599d;
            c3868x.getClass();
            c3868x.m5947b(c3908vM1724a, iM13944a);
        }
        C3901p c3901p = this.f34596a.f13178f;
        String str = c6657rM13943b.f22438a;
        synchronized (c3901p.f13274k) {
            zContains = c3901p.f13272i.contains(str);
        }
        return !zContains;
    }
}
