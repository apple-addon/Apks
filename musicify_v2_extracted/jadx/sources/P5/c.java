package P5;

import Gj.f;
import J3.C1366x;
import M5.A;
import M5.C;
import M5.C1645e;
import M5.EnumC1641a;
import M5.s;
import N5.r;
import U5.C2433g;
import U5.C2439m;
import U5.z;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import com.apple.android.music.playback.BR;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.l;
import p042bi.n;
import p042bi.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements r {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f15305f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f15306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final JobScheduler f15307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f15308c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final WorkDatabase f15309d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.work.a f15310e;

    static {
        M5.r.b("SystemJobScheduler");
    }

    public c(Context context, WorkDatabase workDatabase, androidx.work.a aVar) {
        JobScheduler jobSchedulerA = a.a(context);
        b bVar = new b(context, aVar.f34053d, aVar.l);
        this.f15306a = context;
        this.f15307b = jobSchedulerA;
        this.f15308c = bVar;
        this.f15309d = workDatabase;
        this.f15310e = aVar;
    }

    public static void c(JobScheduler jobScheduler, int i10) {
        try {
            jobScheduler.cancel(i10);
        } catch (Throwable unused) {
            M5.r rVarA = M5.r.a();
            String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i10));
            rVarA.getClass();
        }
    }

    public static ArrayList d(Context context, JobScheduler jobScheduler) {
        List<JobInfo> allPendingJobs;
        int i10 = a.f15300a;
        l.g(jobScheduler, "<this>");
        try {
            allPendingJobs = jobScheduler.getAllPendingJobs();
            l.f(allPendingJobs, "getAllPendingJobs(...)");
        } catch (Throwable unused) {
            M5.r.a().getClass();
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

    public static U5.r f(JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (!extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new U5.r(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION", 0));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // N5.r
    public final void a(String str) {
        ArrayList arrayList;
        Context context = this.f15306a;
        JobScheduler jobScheduler = this.f15307b;
        ArrayList<JobInfo> arrayListD = d(context, jobScheduler);
        if (arrayListD == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(2);
            for (JobInfo jobInfo : arrayListD) {
                U5.r rVarF = f(jobInfo);
                if (rVarF != null && str.equals(rVarF.f22155a)) {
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
            c(jobScheduler, ((Integer) it.next()).intValue());
        }
        this.f15309d.d().e(str);
    }

    @Override // N5.r
    public final void b(z... zVarArr) {
        int iIntValue;
        androidx.work.a aVar = this.f15310e;
        WorkDatabase workDatabase = this.f15309d;
        final B5.c cVar = new B5.c(workDatabase);
        for (z zVar : zVarArr) {
            workDatabase.beginTransaction();
            try {
                z zVarI = workDatabase.g().i(zVar.f22169a);
                if (zVarI != null && zVarI.f22170b == C.b.ENQUEUED) {
                    U5.r rVarJ = f.j(zVar);
                    C2439m c2439mB = workDatabase.d().b(rVarJ);
                    if (c2439mB != null) {
                        iIntValue = c2439mB.f22147c;
                    } else {
                        aVar.getClass();
                        final int i10 = aVar.f34058i;
                        Object objRunInTransaction = ((WorkDatabase) cVar.f898b).runInTransaction((Callable<Object>) new Callable() { // from class: androidx.work.impl.utils.f
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                B5.c cVar2 = cVar;
                                WorkDatabase workDatabase2 = (WorkDatabase) cVar2.f898b;
                                Long lB = workDatabase2.c().b("next_job_scheduler_id");
                                int i11 = 0;
                                int iLongValue = lB != null ? (int) lB.longValue() : 0;
                                workDatabase2.c().a(new C2433g("next_job_scheduler_id", Long.valueOf(iLongValue == Integer.MAX_VALUE ? 0 : iLongValue + 1)));
                                if (iLongValue < 0 || iLongValue > i10) {
                                    ((WorkDatabase) cVar2.f898b).c().a(new C2433g("next_job_scheduler_id", Long.valueOf(1)));
                                } else {
                                    i11 = iLongValue;
                                }
                                return Integer.valueOf(i11);
                            }
                        });
                        l.f(objRunInTransaction, "runInTransaction(...)");
                        iIntValue = ((Number) objRunInTransaction).intValue();
                    }
                    if (c2439mB == null) {
                        workDatabase.d().c(new C2439m(rVarJ.f22155a, rVarJ.f22156b, iIntValue));
                    }
                    g(zVar, iIntValue);
                    workDatabase.setTransactionSuccessful();
                } else {
                    M5.r.a().getClass();
                    workDatabase.setTransactionSuccessful();
                }
                workDatabase.endTransaction();
            } catch (Throwable th2) {
                workDatabase.endTransaction();
                throw th2;
            }
        }
    }

    @Override // N5.r
    public final boolean e() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(z zVar, int i10) {
        int i11;
        List<JobInfo> allPendingJobs;
        String str;
        b bVar = this.f15308c;
        bVar.getClass();
        C1645e c1645e = zVar.f22178j;
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", zVar.f22169a);
        persistableBundle.putInt("EXTRA_WORK_SPEC_GENERATION", zVar.f22187t);
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", zVar.c());
        JobInfo.Builder requiresCharging = new JobInfo.Builder(i10, bVar.f15301a).setRequiresCharging(c1645e.f12257c);
        boolean z10 = c1645e.f12258d;
        JobInfo.Builder builder = requiresCharging.setRequiresDeviceIdle(z10).setExtras(persistableBundle);
        NetworkRequest networkRequest = c1645e.f12256b.f34100a;
        if (networkRequest != null) {
            l.g(builder, "builder");
            builder.setRequiredNetwork(networkRequest);
        } else {
            s sVar = s.TEMPORARILY_UNMETERED;
            s sVar2 = c1645e.f12255a;
            if (sVar2 == sVar) {
                builder.setRequiredNetwork(new NetworkRequest.Builder().addCapability(25).build());
            } else {
                int i12 = b.a.f15304a[sVar2.ordinal()];
                if (i12 != 1) {
                    i11 = 2;
                    if (i12 == 2) {
                        i11 = 1;
                    } else if (i12 != 3) {
                        i11 = 4;
                        if (i12 == 4) {
                            i11 = 3;
                        } else if (i12 != 5) {
                            M5.r rVarA = M5.r.a();
                            sVar2.toString();
                            rVarA.getClass();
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
            builder.setBackoffCriteria(zVar.f22180m, zVar.l == EnumC1641a.LINEAR ? 0 : 1);
        }
        long jA = zVar.a();
        bVar.f15302b.getClass();
        long jMax = Math.max(jA - System.currentTimeMillis(), 0L);
        if (jMax > 0) {
            builder.setMinimumLatency(jMax);
        } else if (!zVar.f22184q && bVar.f15303c) {
            builder.setImportantWhileForeground(true);
        }
        if (c1645e.a()) {
            for (C1645e.a aVar : c1645e.f12263i) {
                builder.addTriggerContentUri(new JobInfo.TriggerContentUri(aVar.f12264a, aVar.f12265b ? 1 : 0));
            }
            builder.setTriggerContentUpdateDelay(c1645e.f12261g);
            builder.setTriggerContentMaxDelay(c1645e.f12262h);
        }
        builder.setPersisted(false);
        int i13 = Build.VERSION.SDK_INT;
        builder.setRequiresBatteryNotLow(c1645e.f12259e);
        builder.setRequiresStorageNotLow(c1645e.f12260f);
        Object[] objArr = zVar.f22179k > 0;
        boolean z11 = jMax > 0;
        if (i13 >= 31 && zVar.f22184q && objArr == false && !z11) {
            builder.setExpedited(true);
        }
        if (i13 >= 35 && (str = zVar.f22190x) != null) {
            builder.setTraceTag(str);
        }
        JobInfo jobInfoBuild = builder.build();
        M5.r.a().getClass();
        try {
            if (this.f15307b.schedule(jobInfoBuild) == 0) {
                M5.r.a().getClass();
                if (zVar.f22184q && zVar.f22185r == A.RUN_AS_NON_EXPEDITED_WORK_REQUEST) {
                    zVar.f22184q = false;
                    M5.r.a().getClass();
                    g(zVar, i10);
                }
            }
        } catch (IllegalStateException e10) {
            int i14 = a.f15300a;
            Context context = this.f15306a;
            l.g(context, "context");
            WorkDatabase workDatabase = this.f15309d;
            l.g(workDatabase, "workDatabase");
            androidx.work.a configuration = this.f15310e;
            l.g(configuration, "configuration");
            int i15 = Build.VERSION.SDK_INT;
            int i16 = i15 >= 31 ? BR.friendsSetting : 100;
            int size = workDatabase.g().f().size();
            String strJ0 = "<faulty JobScheduler failed to getPendingJobs>";
            if (i15 >= 34) {
                JobScheduler jobSchedulerA = a.a(context);
                try {
                    allPendingJobs = jobSchedulerA.getAllPendingJobs();
                    l.f(allPendingJobs, "getAllPendingJobs(...)");
                } catch (Throwable unused) {
                    M5.r.a().getClass();
                    allPendingJobs = null;
                }
                if (allPendingJobs != null) {
                    ArrayList arrayListD = d(context, jobSchedulerA);
                    int size2 = arrayListD != null ? allPendingJobs.size() - arrayListD.size() : 0;
                    String str2 = size2 == 0 ? null : size2 + " of which are not owned by WorkManager";
                    Object systemService = context.getSystemService("jobscheduler");
                    l.e(systemService, "null cannot be cast to non-null type android.app.job.JobScheduler");
                    ArrayList arrayListD2 = d(context, (JobScheduler) systemService);
                    int size3 = arrayListD2 != null ? arrayListD2.size() : 0;
                    strJ0 = v.j0(n.P(new String[]{allPendingJobs.size() + " jobs in \"androidx.work.systemjobscheduler\" namespace", str2, size3 != 0 ? size3 + " from WorkManager in the default namespace" : null}), ",\n", null, null, null, 62);
                }
            } else {
                ArrayList arrayListD3 = d(context, a.a(context));
                if (arrayListD3 != null) {
                    strJ0 = arrayListD3.size() + " jobs from WorkManager";
                }
            }
            StringBuilder sb2 = new StringBuilder("JobScheduler ");
            sb2.append(i16);
            sb2.append(" job limit exceeded.\nIn JobScheduler there are ");
            sb2.append(strJ0);
            sb2.append(".\nThere are ");
            sb2.append(size);
            sb2.append(" jobs tracked by WorkManager's database;\nthe Configuration limit is ");
            String strD = C1366x.d(sb2, configuration.f34060k, '.');
            M5.r.a().getClass();
            throw new IllegalStateException(strD, e10);
        } catch (Throwable unused2) {
            M5.r rVarA2 = M5.r.a();
            zVar.toString();
            rVarA2.getClass();
        }
    }
}
