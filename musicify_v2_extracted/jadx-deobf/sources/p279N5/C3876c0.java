package p279N5;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.jvm.internal.C19981l;
import p666h5.AbstractC18874a;
import p812p5.InterfaceC21518b;

/* JADX INFO: renamed from: N5.c0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3876c0 extends AbstractC18874a {

    /* JADX INFO: renamed from: c */
    public final Context f13188c;

    public C3876c0(Context context) {
        super(9, 10);
        this.f13188c = context;
    }

    @Override // p666h5.AbstractC18874a
    /* JADX INFO: renamed from: b */
    public final void mo5969b(InterfaceC21518b db2) {
        C19981l.m26525g(db2, "db");
        db2.mo28212F("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
        Context context = this.f13188c;
        SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.preferences", 0);
        if (sharedPreferences.contains("reschedule_needed") || sharedPreferences.contains("last_cancel_all_time_ms")) {
            long j10 = sharedPreferences.getLong("last_cancel_all_time_ms", 0L);
            long j11 = sharedPreferences.getBoolean("reschedule_needed", false) ? 1L : 0L;
            db2.mo28210D();
            try {
                db2.mo28220q0(new Object[]{"last_cancel_all_time_ms", Long.valueOf(j10)});
                db2.mo28220q0(new Object[]{"reschedule_needed", Long.valueOf(j11)});
                sharedPreferences.edit().clear().apply();
                db2.mo28214K();
                db2.mo28217Q();
            } catch (Throwable th2) {
                db2.mo28217Q();
                throw th2;
            }
        }
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("androidx.work.util.id", 0);
        if (sharedPreferences2.contains("next_job_scheduler_id") || sharedPreferences2.contains("next_job_scheduler_id")) {
            int i10 = sharedPreferences2.getInt("next_job_scheduler_id", 0);
            int i11 = sharedPreferences2.getInt("next_alarm_manager_id", 0);
            db2.mo28210D();
            try {
                db2.mo28220q0(new Object[]{"next_job_scheduler_id", Integer.valueOf(i10)});
                db2.mo28220q0(new Object[]{"next_alarm_manager_id", Integer.valueOf(i11)});
                sharedPreferences2.edit().clear().apply();
                db2.mo28214K();
            } finally {
                db2.mo28217Q();
            }
        }
    }
}
