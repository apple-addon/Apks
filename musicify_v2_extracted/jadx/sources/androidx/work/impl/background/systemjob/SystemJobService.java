package androidx.work.impl.background.systemjob;

import F9.j;
import M5.r;
import N5.C1665p;
import N5.C1670v;
import N5.InterfaceC1651b;
import N5.X;
import N5.Z;
import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.Build;
import android.os.Looper;
import android.os.PersistableBundle;
import androidx.work.WorkerParameters;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class SystemJobService extends JobService implements InterfaceC1651b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f34074e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Z f34075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f34076b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final E6.a f34077c = new E6.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public X f34078d;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        public static int a(JobParameters jobParameters) {
            int stopReason = jobParameters.getStopReason();
            int i10 = SystemJobService.f34074e;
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
        r.b("SystemJobService");
    }

    public static void a(String str) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(j.c("Cannot invoke ", str, " on a background thread"));
        }
    }

    public static U5.r b(JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new U5.r(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION"));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // N5.InterfaceC1651b
    public final void d(U5.r rVar, boolean z10) {
        a("onExecuted");
        r rVarA = r.a();
        String str = rVar.f22155a;
        rVarA.getClass();
        JobParameters jobParameters = (JobParameters) this.f34076b.remove(rVar);
        this.f34077c.a(rVar);
        if (jobParameters != null) {
            jobFinished(jobParameters, z10);
        }
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        try {
            Z zF = Z.f(getApplicationContext());
            this.f34075a = zF;
            C1665p c1665p = zF.f13014f;
            this.f34078d = new X(c1665p, zF.f13012d);
            c1665p.a(this);
        } catch (IllegalStateException e10) {
            if (!Application.class.equals(getApplication().getClass())) {
                throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e10);
            }
            r.a().getClass();
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        Z z10 = this.f34075a;
        if (z10 != null) {
            C1665p c1665p = z10.f13014f;
            synchronized (c1665p.f13109k) {
                c1665p.f13108j.remove(this);
            }
        }
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        a("onStartJob");
        if (this.f34075a == null) {
            r.a().getClass();
            jobFinished(jobParameters, true);
            return false;
        }
        U5.r rVarB = b(jobParameters);
        if (rVarB == null) {
            r.a().getClass();
            return false;
        }
        HashMap map = this.f34076b;
        if (map.containsKey(rVarB)) {
            r rVarA = r.a();
            rVarB.toString();
            rVarA.getClass();
            return false;
        }
        r rVarA2 = r.a();
        rVarB.toString();
        rVarA2.getClass();
        map.put(rVarB, jobParameters);
        WorkerParameters.a aVar = new WorkerParameters.a();
        if (jobParameters.getTriggeredContentUris() != null) {
            aVar.f34048b = Arrays.asList(jobParameters.getTriggeredContentUris());
        }
        if (jobParameters.getTriggeredContentAuthorities() != null) {
            aVar.f34047a = Arrays.asList(jobParameters.getTriggeredContentAuthorities());
        }
        aVar.f34049c = jobParameters.getNetwork();
        this.f34078d.a(this.f34077c.d(rVarB), aVar);
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        boolean zContains;
        a("onStopJob");
        if (this.f34075a == null) {
            r.a().getClass();
            return true;
        }
        U5.r rVarB = b(jobParameters);
        if (rVarB == null) {
            r.a().getClass();
            return false;
        }
        r rVarA = r.a();
        rVarB.toString();
        rVarA.getClass();
        this.f34076b.remove(rVarB);
        C1670v c1670vA = this.f34077c.a(rVarB);
        if (c1670vA != null) {
            int iA = Build.VERSION.SDK_INT >= 31 ? a.a(jobParameters) : -512;
            X x10 = this.f34078d;
            x10.getClass();
            x10.b(c1670vA, iA);
        }
        C1665p c1665p = this.f34075a.f13014f;
        String str = rVarB.f22155a;
        synchronized (c1665p.f13109k) {
            zContains = c1665p.f13107i.contains(str);
        }
        return !zContains;
    }
}
