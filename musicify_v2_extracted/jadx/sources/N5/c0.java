package N5;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c0 extends p157h5.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f13024c;

    public c0(Context context) {
        super(9, 10);
        this.f13024c = context;
    }

    @Override // p157h5.a
    public final void b(p316p5.b db2) {
        kotlin.jvm.internal.l.g(db2, "db");
        db2.F("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
        Context context = this.f13024c;
        SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.preferences", 0);
        if (sharedPreferences.contains("reschedule_needed") || sharedPreferences.contains("last_cancel_all_time_ms")) {
            long j10 = sharedPreferences.getLong("last_cancel_all_time_ms", 0L);
            long j11 = sharedPreferences.getBoolean("reschedule_needed", false) ? 1L : 0L;
            db2.D();
            try {
                db2.q0(new Object[]{"last_cancel_all_time_ms", Long.valueOf(j10)});
                db2.q0(new Object[]{"reschedule_needed", Long.valueOf(j11)});
                sharedPreferences.edit().clear().apply();
                db2.K();
                db2.Q();
            } catch (Throwable th2) {
                db2.Q();
                throw th2;
            }
        }
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("androidx.work.util.id", 0);
        if (sharedPreferences2.contains("next_job_scheduler_id") || sharedPreferences2.contains("next_job_scheduler_id")) {
            int i10 = sharedPreferences2.getInt("next_job_scheduler_id", 0);
            int i11 = sharedPreferences2.getInt("next_alarm_manager_id", 0);
            db2.D();
            try {
                db2.q0(new Object[]{"next_job_scheduler_id", Integer.valueOf(i10)});
                db2.q0(new Object[]{"next_alarm_manager_id", Integer.valueOf(i11)});
                sharedPreferences2.edit().clear().apply();
                db2.K();
            } finally {
                db2.Q();
            }
        }
    }
}
