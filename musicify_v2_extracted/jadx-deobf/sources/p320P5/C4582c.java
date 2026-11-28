package p320P5;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.C9552a;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import bi.C10075n;
import bi.C10083v;
import com.apple.android.music.playback.C13449BR;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.C19981l;
import p027B5.C0242c;
import p149Gj.C1715f;
import p195J3.C2533x;
import p258M5.AbstractC3639r;
import p258M5.C3615C;
import p258M5.C3626e;
import p258M5.EnumC3613A;
import p258M5.EnumC3622a;
import p258M5.EnumC3640s;
import p279N5.InterfaceC3904r;
import p424U5.C6646g;
import p424U5.C6652m;
import p424U5.C6657r;
import p424U5.C6665z;

/* JADX INFO: renamed from: P5.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4582c implements InterfaceC3904r {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f15494f = 0;

    /* JADX INFO: renamed from: a */
    public final Context f15495a;

    /* JADX INFO: renamed from: b */
    public final JobScheduler f15496b;

    /* JADX INFO: renamed from: c */
    public final C4581b f15497c;

    /* JADX INFO: renamed from: d */
    public final WorkDatabase f15498d;

    /* JADX INFO: renamed from: e */
    public final C9552a f15499e;

    static {
        AbstractC3639r.m5644b("SystemJobScheduler");
    }

    public C4582c(Context context, WorkDatabase workDatabase, C9552a c9552a) {
        JobScheduler jobSchedulerM6889a = C4580a.m6889a(context);
        C4581b c4581b = new C4581b(context, c9552a.f34573d, c9552a.f34581l);
        this.f15495a = context;
        this.f15496b = jobSchedulerM6889a;
        this.f15497c = c4581b;
        this.f15498d = workDatabase;
        this.f15499e = c9552a;
    }

    /* JADX INFO: renamed from: c */
    public static void m6890c(JobScheduler jobScheduler, int i10) {
        try {
            jobScheduler.cancel(i10);
        } catch (Throwable unused) {
            AbstractC3639r abstractC3639rM5643a = AbstractC3639r.m5643a();
            String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i10));
            abstractC3639rM5643a.getClass();
        }
    }

    /* JADX INFO: renamed from: d */
    public static ArrayList m6891d(Context context, JobScheduler jobScheduler) {
        List<JobInfo> allPendingJobs;
        int i10 = C4580a.f15489a;
        C19981l.m26525g(jobScheduler, "<this>");
        try {
            allPendingJobs = jobScheduler.getAllPendingJobs();
            C19981l.m26524f(allPendingJobs, "getAllPendingJobs(...)");
        } catch (Throwable unused) {
            AbstractC3639r.m5643a().getClass();
            allPendingJobs = null;
        }
        if (allPendingJobs == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(allPendingJobs.size());
        ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : allPendingJobs) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public static C6657r m6892f(JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (!extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new C6657r(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION", 0));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // p279N5.InterfaceC3904r
    /* JADX INFO: renamed from: a */
    public final void mo5980a(String str) {
        ArrayList arrayList;
        Context context = this.f15495a;
        JobScheduler jobScheduler = this.f15496b;
        ArrayList<JobInfo> arrayListM6891d = m6891d(context, jobScheduler);
        if (arrayListM6891d == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(2);
            for (JobInfo jobInfo : arrayListM6891d) {
                C6657r c6657rM6892f = m6892f(jobInfo);
                if (c6657rM6892f != null && str.equals(c6657rM6892f.f22438a)) {
                    arrayList2.add(Integer.valueOf(jobInfo.getId()));
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            m6890c(jobScheduler, ((Integer) it.next()).intValue());
        }
        this.f15498d.mo13937d().mo9016e(str);
    }

    @Override // p279N5.InterfaceC3904r
    /* JADX INFO: renamed from: b */
    public final void mo5981b(C6665z... c6665zArr) {
        int iIntValue;
        C9552a c9552a = this.f15499e;
        WorkDatabase workDatabase = this.f15498d;
        final C0242c c0242c = new C0242c(workDatabase);
        for (C6665z c6665z : c6665zArr) {
            workDatabase.beginTransaction();
            try {
                C6665z c6665zMo8972i = workDatabase.mo13940g().mo8972i(c6665z.f22452a);
                if (c6665zMo8972i != null && c6665zMo8972i.f22453b == C3615C.b.ENQUEUED) {
                    C6657r c6657rM2924j = C1715f.m2924j(c6665z);
                    C6652m c6652mM9013b = workDatabase.mo13937d().m9013b(c6657rM2924j);
                    if (c6652mM9013b != null) {
                        iIntValue = c6652mM9013b.f22430c;
                    } else {
                        c9552a.getClass();
                        final int i10 = c9552a.f34578i;
                        Object objRunInTransaction = ((WorkDatabase) c0242c.f879b).runInTransaction((Callable<Object>) new Callable() { // from class: androidx.work.impl.utils.f
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                C0242c c0242c2 = c0242c;
                                WorkDatabase workDatabase2 = (WorkDatabase) c0242c2.f879b;
                                Long lMo9011b = workDatabase2.mo13936c().mo9011b("next_job_scheduler_id");
                                int i11 = 0;
                                int iLongValue = lMo9011b != null ? (int) lMo9011b.longValue() : 0;
                                workDatabase2.mo13936c().mo9010a(new C6646g("next_job_scheduler_id", Long.valueOf(iLongValue == Integer.MAX_VALUE ? 0 : iLongValue + 1)));
                                if (iLongValue < 0 || iLongValue > i10) {
                                    ((WorkDatabase) c0242c2.f879b).mo13936c().mo9010a(new C6646g("next_job_scheduler_id", Long.valueOf(1)));
                                } else {
                                    i11 = iLongValue;
                                }
                                return Integer.valueOf(i11);
                            }
                        });
                        C19981l.m26524f(objRunInTransaction, "runInTransaction(...)");
                        iIntValue = ((Number) objRunInTransaction).intValue();
                    }
                    if (c6652mM9013b == null) {
                        workDatabase.mo13937d().mo9014c(new C6652m(c6657rM2924j.f22438a, c6657rM2924j.f22439b, iIntValue));
                    }
                    m6893g(c6665z, iIntValue);
                    workDatabase.setTransactionSuccessful();
                } else {
                    AbstractC3639r.m5643a().getClass();
                    workDatabase.setTransactionSuccessful();
                }
                workDatabase.endTransaction();
            } catch (Throwable th2) {
                workDatabase.endTransaction();
                throw th2;
            }
        }
    }

    @Override // p279N5.InterfaceC3904r
    /* JADX INFO: renamed from: e */
    public final boolean mo5982e() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public final void m6893g(C6665z c6665z, int i10) {
        int i11;
        List<JobInfo> allPendingJobs;
        String str;
        C4581b c4581b = this.f15497c;
        c4581b.getClass();
        C3626e c3626e = c6665z.f22461j;
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", c6665z.f22452a);
        persistableBundle.putInt("EXTRA_WORK_SPEC_GENERATION", c6665z.f22471t);
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", c6665z.m9024c());
        JobInfo.Builder requiresCharging = new JobInfo.Builder(i10, c4581b.f15490a).setRequiresCharging(c3626e.f12409c);
        boolean z10 = c3626e.f12410d;
        JobInfo.Builder builder = requiresCharging.setRequiresDeviceIdle(z10).setExtras(persistableBundle);
        NetworkRequest networkRequest = c3626e.f12408b.f34621a;
        if (networkRequest != null) {
            C19981l.m26525g(builder, "builder");
            builder.setRequiredNetwork(networkRequest);
        } else {
            EnumC3640s enumC3640s = EnumC3640s.TEMPORARILY_UNMETERED;
            EnumC3640s enumC3640s2 = c3626e.f12407a;
            if (enumC3640s2 == enumC3640s) {
                builder.setRequiredNetwork(new NetworkRequest.Builder().addCapability(25).build());
            } else {
                int i12 = C4581b.a.f15493a[enumC3640s2.ordinal()];
                if (i12 != 1) {
                    i11 = 2;
                    if (i12 == 2) {
                        i11 = 1;
                    } else if (i12 != 3) {
                        i11 = 4;
                        if (i12 == 4) {
                            i11 = 3;
                        } else if (i12 != 5) {
                            AbstractC3639r abstractC3639rM5643a = AbstractC3639r.m5643a();
                            enumC3640s2.toString();
                            abstractC3639rM5643a.getClass();
                            i11 = 1;
                        }
                    }
                } else {
                    i11 = 0;
                }
                builder.setRequiredNetworkType(i11);
            }
        }
        if (!z10) {
            builder.setBackoffCriteria(c6665z.f22464m, c6665z.f22463l == EnumC3622a.LINEAR ? 0 : 1);
        }
        long jM9023a = c6665z.m9023a();
        c4581b.f15491b.getClass();
        long jMax = Math.max(jM9023a - System.currentTimeMillis(), 0L);
        if (jMax > 0) {
            builder.setMinimumLatency(jMax);
        } else if (!c6665z.f22468q && c4581b.f15492c) {
            builder.setImportantWhileForeground(true);
        }
        if (c3626e.m5639a()) {
            for (C3626e.a aVar : c3626e.f12415i) {
                builder.addTriggerContentUri(new JobInfo.TriggerContentUri(aVar.f12416a, aVar.f12417b ? 1 : 0));
            }
            builder.setTriggerContentUpdateDelay(c3626e.f12413g);
            builder.setTriggerContentMaxDelay(c3626e.f12414h);
        }
        builder.setPersisted(false);
        int i13 = Build.VERSION.SDK_INT;
        builder.setRequiresBatteryNotLow(c3626e.f12411e);
        builder.setRequiresStorageNotLow(c3626e.f12412f);
        Object[] objArr = c6665z.f22462k > 0;
        boolean z11 = jMax > 0;
        if (i13 >= 31 && c6665z.f22468q && objArr == false && !z11) {
            builder.setExpedited(true);
        }
        if (i13 >= 35 && (str = c6665z.f22475x) != null) {
            builder.setTraceTag(str);
        }
        JobInfo jobInfoBuild = builder.build();
        AbstractC3639r.m5643a().getClass();
        try {
            if (this.f15496b.schedule(jobInfoBuild) == 0) {
                AbstractC3639r.m5643a().getClass();
                if (c6665z.f22468q && c6665z.f22469r == EnumC3613A.RUN_AS_NON_EXPEDITED_WORK_REQUEST) {
                    c6665z.f22468q = false;
                    AbstractC3639r.m5643a().getClass();
                    m6893g(c6665z, i10);
                }
            }
        } catch (IllegalStateException e10) {
            int i14 = C4580a.f15489a;
            Context context = this.f15495a;
            C19981l.m26525g(context, "context");
            WorkDatabase workDatabase = this.f15498d;
            C19981l.m26525g(workDatabase, "workDatabase");
            C9552a configuration = this.f15499e;
            C19981l.m26525g(configuration, "configuration");
            int i15 = Build.VERSION.SDK_INT;
            int i16 = i15 >= 31 ? C13449BR.friendsSetting : 100;
            int size = workDatabase.mo13940g().mo8969f().size();
            String strM14454j0 = "<faulty JobScheduler failed to getPendingJobs>";
            if (i15 >= 34) {
                JobScheduler jobSchedulerM6889a = C4580a.m6889a(context);
                try {
                    allPendingJobs = jobSchedulerM6889a.getAllPendingJobs();
                    C19981l.m26524f(allPendingJobs, "getAllPendingJobs(...)");
                } catch (Throwable unused) {
                    AbstractC3639r.m5643a().getClass();
                    allPendingJobs = null;
                }
                if (allPendingJobs != null) {
                    ArrayList arrayListM6891d = m6891d(context, jobSchedulerM6889a);
                    int size2 = arrayListM6891d != null ? allPendingJobs.size() - arrayListM6891d.size() : 0;
                    String str2 = size2 == 0 ? null : size2 + " of which are not owned by WorkManager";
                    Object systemService = context.getSystemService("jobscheduler");
                    C19981l.m26523e(systemService, "null cannot be cast to non-null type android.app.job.JobScheduler");
                    ArrayList arrayListM6891d2 = m6891d(context, (JobScheduler) systemService);
                    int size3 = arrayListM6891d2 != null ? arrayListM6891d2.size() : 0;
                    strM14454j0 = C10083v.m14454j0(C10075n.m14356P(new String[]{allPendingJobs.size() + " jobs in \"androidx.work.systemjobscheduler\" namespace", str2, size3 != 0 ? size3 + " from WorkManager in the default namespace" : null}), ",\n", null, null, null, 62);
                }
            } else {
                ArrayList arrayListM6891d3 = m6891d(context, C4580a.m6889a(context));
                if (arrayListM6891d3 != null) {
                    strM14454j0 = arrayListM6891d3.size() + " jobs from WorkManager";
                }
            }
            StringBuilder sb2 = new StringBuilder("JobScheduler ");
            sb2.append(i16);
            sb2.append(" job limit exceeded.\nIn JobScheduler there are ");
            sb2.append(strM14454j0);
            sb2.append(".\nThere are ");
            sb2.append(size);
            sb2.append(" jobs tracked by WorkManager's database;\nthe Configuration limit is ");
            String strM4043d = C2533x.m4043d(sb2, configuration.f34580k, '.');
            AbstractC3639r.m5643a().getClass();
            throw new IllegalStateException(strM4043d, e10);
        } catch (Throwable unused2) {
            AbstractC3639r abstractC3639rM5643a2 = AbstractC3639r.m5643a();
            c6665z.toString();
            abstractC3639rM5643a2.getClass();
        }
    }
}
