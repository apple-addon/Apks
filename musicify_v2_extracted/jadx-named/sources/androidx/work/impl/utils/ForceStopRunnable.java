package androidx.work.impl.utils;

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
import androidx.work.C9552a;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p258M5.AbstractC3639r;
import p258M5.C3615C;
import p279N5.C3850E;
import p279N5.C3870Z;
import p279N5.C3907u;
import p320P5.C4580a;
import p320P5.C4582c;
import p424U5.C6646g;
import p424U5.C6657r;
import p424U5.C6665z;
import p424U5.InterfaceC6617A;
import p424U5.InterfaceC6662w;
import p843r2.C22908i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ForceStopRunnable implements Runnable {

    /* JADX INFO: renamed from: e */
    public static final long f34603e;

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f34604f = 0;

    /* JADX INFO: renamed from: a */
    public final Context f34605a;

    /* JADX INFO: renamed from: b */
    public final C3870Z f34606b;

    /* JADX INFO: renamed from: c */
    public final C9567k f34607c;

    /* JADX INFO: renamed from: d */
    public int f34608d = 0;

    /* JADX INFO: compiled from: MusicApp */
    public static class BroadcastReceiver extends android.content.BroadcastReceiver {
        static {
            AbstractC3639r.m5644b("ForceStopRunnable$Rcvr");
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if (intent == null || !"ACTION_FORCE_STOP_RESCHEDULE".equals(intent.getAction())) {
                return;
            }
            AbstractC3639r.m5643a().getClass();
            int i10 = ForceStopRunnable.f34604f;
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            int i11 = Build.VERSION.SDK_INT >= 31 ? 167772160 : 134217728;
            Intent intent2 = new Intent();
            intent2.setComponent(new ComponentName(context, (Class<?>) BroadcastReceiver.class));
            intent2.setAction("ACTION_FORCE_STOP_RESCHEDULE");
            PendingIntent broadcast = PendingIntent.getBroadcast(context, -1, intent2, i11);
            long jCurrentTimeMillis = System.currentTimeMillis() + ForceStopRunnable.f34603e;
            if (alarmManager != null) {
                alarmManager.setExact(0, jCurrentTimeMillis, broadcast);
            }
        }
    }

    static {
        AbstractC3639r.m5644b("ForceStopRunnable");
        f34603e = TimeUnit.DAYS.toMillis(3650L);
    }

    public ForceStopRunnable(Context context, C3870Z c3870z) {
        this.f34605a = context.getApplicationContext();
        this.f34606b = c3870z;
        this.f34607c = c3870z.f13179g;
    }

    /* JADX INFO: renamed from: a */
    public final void m13947a() {
        boolean z10;
        C9567k c9567k = this.f34607c;
        C3870Z c3870z = this.f34606b;
        WorkDatabase workDatabase = c3870z.f13175c;
        int i10 = C4582c.f15494f;
        Context context = this.f34605a;
        JobScheduler jobSchedulerM6889a = C4580a.m6889a(context);
        ArrayList<JobInfo> arrayListM6891d = C4582c.m6891d(context, jobSchedulerM6889a);
        List<String> listMo9015d = workDatabase.mo13937d().mo9015d();
        HashSet hashSet = new HashSet(arrayListM6891d != null ? arrayListM6891d.size() : 0);
        if (arrayListM6891d != null && !arrayListM6891d.isEmpty()) {
            for (JobInfo jobInfo : arrayListM6891d) {
                C6657r c6657rM6892f = C4582c.m6892f(jobInfo);
                if (c6657rM6892f != null) {
                    hashSet.add(c6657rM6892f.f22438a);
                } else {
                    C4582c.m6890c(jobSchedulerM6889a, jobInfo.getId());
                }
            }
        }
        Iterator<String> it = listMo9015d.iterator();
        while (true) {
            if (it.hasNext()) {
                if (!hashSet.contains(it.next())) {
                    AbstractC3639r.m5643a().getClass();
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
                InterfaceC6617A interfaceC6617AMo13940g = workDatabase.mo13940g();
                Iterator<String> it2 = listMo9015d.iterator();
                while (it2.hasNext()) {
                    interfaceC6617AMo13940g.mo8966c(-1L, it2.next());
                }
                workDatabase.setTransactionSuccessful();
                workDatabase.endTransaction();
            } catch (Throwable th2) {
                workDatabase.endTransaction();
                throw th2;
            }
        }
        WorkDatabase workDatabase2 = c3870z.f13175c;
        InterfaceC6617A interfaceC6617AMo13940g2 = workDatabase2.mo13940g();
        InterfaceC6662w interfaceC6662wMo13939f = workDatabase2.mo13939f();
        workDatabase2.beginTransaction();
        try {
            List<C6665z> listMo8986w = interfaceC6617AMo13940g2.mo8986w();
            boolean z11 = (listMo8986w == null || listMo8986w.isEmpty()) ? false : true;
            if (z11) {
                for (C6665z c6665z : listMo8986w) {
                    C3615C.b bVar = C3615C.b.ENQUEUED;
                    String str = c6665z.f22452a;
                    interfaceC6617AMo13940g2.mo8978o(bVar, str);
                    interfaceC6617AMo13940g2.setStopReason(str, -512);
                    interfaceC6617AMo13940g2.mo8966c(-1L, str);
                }
            }
            interfaceC6662wMo13939f.mo9020b();
            workDatabase2.setTransactionSuccessful();
            workDatabase2.endTransaction();
            boolean z12 = z11 || z10;
            Long lMo9011b = c3870z.f13179g.f34623a.mo13936c().mo9011b("reschedule_needed");
            if (lMo9011b != null && lMo9011b.longValue() == 1) {
                AbstractC3639r.m5643a().getClass();
                c3870z.m5954i();
                C9567k c9567k2 = c3870z.f13179g;
                c9567k2.getClass();
                c9567k2.f34623a.mo13936c().mo9010a(new C6646g("reschedule_needed", 0L));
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
                    Long lMo9011b2 = c9567k.f34623a.mo13936c().mo9011b("last_force_stop_ms");
                    long jLongValue = lMo9011b2 != null ? lMo9011b2.longValue() : 0L;
                    for (int i12 = 0; i12 < historicalProcessExitReasons.size(); i12++) {
                        ApplicationExitInfo applicationExitInfo = historicalProcessExitReasons.get(i12);
                        if (applicationExitInfo.getReason() == 10 && applicationExitInfo.getTimestamp() >= jLongValue) {
                            AbstractC3639r.m5643a().getClass();
                            c3870z.m5954i();
                            c3870z.f13174b.f34573d.getClass();
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            c9567k.getClass();
                            c9567k.f34623a.mo13936c().mo9010a(new C6646g("last_force_stop_ms", Long.valueOf(jCurrentTimeMillis)));
                            return;
                        }
                    }
                }
                if (z12) {
                    AbstractC3639r.m5643a().getClass();
                    C3907u.m5984b(c3870z.f13174b, c3870z.f13175c, c3870z.f13177e);
                }
            } catch (IllegalArgumentException | SecurityException unused) {
                AbstractC3639r.m5643a().getClass();
            }
        } catch (Throwable th3) {
            workDatabase2.endTransaction();
            throw th3;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zM13955a;
        C3870Z c3870z = this.f34606b;
        try {
            C9552a c9552a = c3870z.f13174b;
            c9552a.getClass();
            boolean zIsEmpty = TextUtils.isEmpty(null);
            Context context = this.f34605a;
            if (zIsEmpty) {
                AbstractC3639r.m5643a().getClass();
                zM13955a = true;
            } else {
                zM13955a = C9568l.m13955a(context, c9552a);
                AbstractC3639r.m5643a().getClass();
            }
            if (!zM13955a) {
                c3870z.m5953h();
                return;
            }
            while (true) {
                try {
                    C3850E.m5944a(context);
                    AbstractC3639r.m5643a().getClass();
                    try {
                        m13947a();
                        c3870z.m5953h();
                        return;
                    } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteDiskIOException | SQLiteFullException | SQLiteTableLockedException e10) {
                        int i10 = this.f34608d + 1;
                        this.f34608d = i10;
                        if (i10 >= 3) {
                            String str = C22908i.m29234a(context) ? "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store." : "WorkManager can't be accessed from direct boot, because credential encrypted storage isn't accessible.\nDon't access or initialise WorkManager from directAware components. See https://developer.android.com/training/articles/direct-boot";
                            AbstractC3639r.m5643a().getClass();
                            IllegalStateException illegalStateException = new IllegalStateException(str, e10);
                            c3870z.f13174b.getClass();
                            throw illegalStateException;
                        }
                        AbstractC3639r.m5643a().getClass();
                        try {
                            Thread.sleep(((long) this.f34608d) * 300);
                        } catch (InterruptedException unused) {
                        }
                    }
                } catch (SQLiteException e11) {
                    AbstractC3639r.m5643a().getClass();
                    IllegalStateException illegalStateException2 = new IllegalStateException("Unexpected SQLite exception during migrations", e11);
                    c3870z.f13174b.getClass();
                    throw illegalStateException2;
                }
            }
        } catch (Throwable th2) {
            c3870z.m5953h();
            throw th2;
        }
    }
}
