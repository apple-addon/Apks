package androidx.work.impl.utils;

import M5.C;
import N5.C1669u;
import N5.E;
import N5.Z;
import U5.A;
import U5.C2433g;
import U5.InterfaceC2448w;
import U5.z;
import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.ApplicationExitInfo;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteDiskIOException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.database.sqlite.SQLiteTableLockedException;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ForceStopRunnable implements Runnable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f34082e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f34083f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f34084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Z f34085b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f34086c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f34087d = 0;

    /* JADX INFO: compiled from: MusicApp */
    public static class BroadcastReceiver extends android.content.BroadcastReceiver {
        static {
            M5.r.b("ForceStopRunnable$Rcvr");
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if (intent == null || !"ACTION_FORCE_STOP_RESCHEDULE".equals(intent.getAction())) {
                return;
            }
            M5.r.a().getClass();
            int i10 = ForceStopRunnable.f34083f;
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            int i11 = Build.VERSION.SDK_INT >= 31 ? 167772160 : 134217728;
            Intent intent2 = new Intent();
            intent2.setComponent(new ComponentName(context, (Class<?>) BroadcastReceiver.class));
            intent2.setAction("ACTION_FORCE_STOP_RESCHEDULE");
            PendingIntent broadcast = PendingIntent.getBroadcast(context, -1, intent2, i11);
            long jCurrentTimeMillis = System.currentTimeMillis() + ForceStopRunnable.f34082e;
            if (alarmManager != null) {
                alarmManager.setExact(0, jCurrentTimeMillis, broadcast);
            }
        }
    }

    static {
        M5.r.b("ForceStopRunnable");
        f34082e = TimeUnit.DAYS.toMillis(3650L);
    }

    public ForceStopRunnable(Context context, Z z10) {
        this.f34084a = context.getApplicationContext();
        this.f34085b = z10;
        this.f34086c = z10.f13015g;
    }

    public final void a() {
        boolean z10;
        k kVar = this.f34086c;
        Z z11 = this.f34085b;
        WorkDatabase workDatabase = z11.f13011c;
        int i10 = P5.c.f15305f;
        Context context = this.f34084a;
        JobScheduler jobSchedulerA = P5.a.a(context);
        ArrayList<JobInfo> arrayListD = P5.c.d(context, jobSchedulerA);
        List<String> listD = workDatabase.d().d();
        HashSet hashSet = new HashSet(arrayListD != null ? arrayListD.size() : 0);
        if (arrayListD != null && !arrayListD.isEmpty()) {
            for (JobInfo jobInfo : arrayListD) {
                U5.r rVarF = P5.c.f(jobInfo);
                if (rVarF != null) {
                    hashSet.add(rVarF.f22155a);
                } else {
                    P5.c.c(jobSchedulerA, jobInfo.getId());
                }
            }
        }
        Iterator<String> it = listD.iterator();
        while (true) {
            if (it.hasNext()) {
                if (!hashSet.contains(it.next())) {
                    M5.r.a().getClass();
                    z10 = true;
                    break;
                }
            } else {
                z10 = false;
                break;
            }
        }
        if (z10) {
            workDatabase.beginTransaction();
            try {
                A aG = workDatabase.g();
                Iterator<String> it2 = listD.iterator();
                while (it2.hasNext()) {
                    aG.c(-1L, it2.next());
                }
                workDatabase.setTransactionSuccessful();
                workDatabase.endTransaction();
            } catch (Throwable th2) {
                workDatabase.endTransaction();
                throw th2;
            }
        }
        WorkDatabase workDatabase2 = z11.f13011c;
        A aG2 = workDatabase2.g();
        InterfaceC2448w interfaceC2448wF = workDatabase2.f();
        workDatabase2.beginTransaction();
        try {
            List<z> listW = aG2.w();
            boolean z12 = (listW == null || listW.isEmpty()) ? false : true;
            if (z12) {
                for (z zVar : listW) {
                    C.b bVar = C.b.ENQUEUED;
                    String str = zVar.f22169a;
                    aG2.o(bVar, str);
                    aG2.setStopReason(str, -512);
                    aG2.c(-1L, str);
                }
            }
            interfaceC2448wF.b();
            workDatabase2.setTransactionSuccessful();
            workDatabase2.endTransaction();
            boolean z13 = z12 || z10;
            Long lB = z11.f13015g.f34102a.c().b("reschedule_needed");
            if (lB != null && lB.longValue() == 1) {
                M5.r.a().getClass();
                z11.i();
                k kVar2 = z11.f13015g;
                kVar2.getClass();
                kVar2.f34102a.c().a(new C2433g("reschedule_needed", 0L));
                return;
            }
            try {
                int i11 = Build.VERSION.SDK_INT >= 31 ? 570425344 : 536870912;
                Intent intent = new Intent();
                intent.setComponent(new ComponentName(context, (Class<?>) BroadcastReceiver.class));
                intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
                PendingIntent broadcast = PendingIntent.getBroadcast(context, -1, intent, i11);
                if (broadcast != null) {
                    broadcast.cancel();
                }
                List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) context.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                if (historicalProcessExitReasons != null && !historicalProcessExitReasons.isEmpty()) {
                    Long lB2 = kVar.f34102a.c().b("last_force_stop_ms");
                    long jLongValue = lB2 != null ? lB2.longValue() : 0L;
                    for (int i12 = 0; i12 < historicalProcessExitReasons.size(); i12++) {
                        ApplicationExitInfo applicationExitInfo = historicalProcessExitReasons.get(i12);
                        if (applicationExitInfo.getReason() == 10 && applicationExitInfo.getTimestamp() >= jLongValue) {
                            M5.r.a().getClass();
                            z11.i();
                            z11.f13010b.f34053d.getClass();
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            kVar.getClass();
                            kVar.f34102a.c().a(new C2433g("last_force_stop_ms", Long.valueOf(jCurrentTimeMillis)));
                            return;
                        }
                    }
                }
                if (z13) {
                    M5.r.a().getClass();
                    C1669u.b(z11.f13010b, z11.f13011c, z11.f13013e);
                }
            } catch (IllegalArgumentException | SecurityException unused) {
                M5.r.a().getClass();
            }
        } catch (Throwable th3) {
            workDatabase2.endTransaction();
            throw th3;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zA;
        Z z10 = this.f34085b;
        try {
            androidx.work.a aVar = z10.f13010b;
            aVar.getClass();
            boolean zIsEmpty = TextUtils.isEmpty(null);
            Context context = this.f34084a;
            if (zIsEmpty) {
                M5.r.a().getClass();
                zA = true;
            } else {
                zA = l.a(context, aVar);
                M5.r.a().getClass();
            }
            if (!zA) {
                z10.h();
                return;
            }
            while (true) {
                try {
                    E.a(context);
                    M5.r.a().getClass();
                    try {
                        a();
                        z10.h();
                        return;
                    } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteDiskIOException | SQLiteFullException | SQLiteTableLockedException e10) {
                        int i10 = this.f34087d + 1;
                        this.f34087d = i10;
                        if (i10 >= 3) {
                            String str = p352r2.i.a(context) ? "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store." : "WorkManager can't be accessed from direct boot, because credential encrypted storage isn't accessible.\nDon't access or initialise WorkManager from directAware components. See https://developer.android.com/training/articles/direct-boot";
                            M5.r.a().getClass();
                            IllegalStateException illegalStateException = new IllegalStateException(str, e10);
                            z10.f13010b.getClass();
                            throw illegalStateException;
                        }
                        M5.r.a().getClass();
                        try {
                            Thread.sleep(((long) this.f34087d) * 300);
                        } catch (InterruptedException unused) {
                        }
                    }
                } catch (SQLiteException e11) {
                    M5.r.a().getClass();
                    IllegalStateException illegalStateException2 = new IllegalStateException("Unexpected SQLite exception during migrations", e11);
                    z10.f13010b.getClass();
                    throw illegalStateException2;
                }
            }
        } catch (Throwable th2) {
            z10.h();
            throw th2;
        }
    }
}
