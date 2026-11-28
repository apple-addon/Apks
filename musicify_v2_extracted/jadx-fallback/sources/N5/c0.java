package N5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c0 extends p157h5.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.content.Context f13024c;

    public c0(android.content.Context r3) {
            r2 = this;
            r0 = 9
            r1 = 10
            r2.<init>(r0, r1)
            r2.f13024c = r3
            return
    }

    @Override // p157h5.a
    public final void b(p316p5.b r10) {
            r9 = this;
            java.lang.String r0 = "db"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))"
            r10.F(r0)
            android.content.Context r9 = r9.f13024c
            java.lang.String r0 = "androidx.work.util.preferences"
            r1 = 0
            android.content.SharedPreferences r0 = r9.getSharedPreferences(r0, r1)
            java.lang.String r2 = "reschedule_needed"
            boolean r3 = r0.contains(r2)
            java.lang.String r4 = "last_cancel_all_time_ms"
            if (r3 != 0) goto L23
            boolean r3 = r0.contains(r4)
            if (r3 == 0) goto L5b
        L23:
            r5 = 0
            long r7 = r0.getLong(r4, r5)
            boolean r3 = r0.getBoolean(r2, r1)
            if (r3 == 0) goto L31
            r5 = 1
        L31:
            r10.D()
            java.lang.Long r3 = java.lang.Long.valueOf(r7)     // Catch: java.lang.Throwable -> Lab
            java.lang.Object[] r3 = new java.lang.Object[]{r4, r3}     // Catch: java.lang.Throwable -> Lab
            r10.q0(r3)     // Catch: java.lang.Throwable -> Lab
            java.lang.Long r3 = java.lang.Long.valueOf(r5)     // Catch: java.lang.Throwable -> Lab
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3}     // Catch: java.lang.Throwable -> Lab
            r10.q0(r2)     // Catch: java.lang.Throwable -> Lab
            android.content.SharedPreferences$Editor r0 = r0.edit()     // Catch: java.lang.Throwable -> Lab
            android.content.SharedPreferences$Editor r0 = r0.clear()     // Catch: java.lang.Throwable -> Lab
            r0.apply()     // Catch: java.lang.Throwable -> Lab
            r10.K()     // Catch: java.lang.Throwable -> Lab
            r10.Q()
        L5b:
            java.lang.String r0 = "androidx.work.util.id"
            android.content.SharedPreferences r9 = r9.getSharedPreferences(r0, r1)
            java.lang.String r0 = "next_job_scheduler_id"
            boolean r2 = r9.contains(r0)
            if (r2 != 0) goto L71
            boolean r2 = r9.contains(r0)
            if (r2 == 0) goto L70
            goto L71
        L70:
            return
        L71:
            int r2 = r9.getInt(r0, r1)
            java.lang.String r3 = "next_alarm_manager_id"
            int r1 = r9.getInt(r3, r1)
            r10.D()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> La6
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r2}     // Catch: java.lang.Throwable -> La6
            r10.q0(r0)     // Catch: java.lang.Throwable -> La6
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> La6
            java.lang.Object[] r0 = new java.lang.Object[]{r3, r0}     // Catch: java.lang.Throwable -> La6
            r10.q0(r0)     // Catch: java.lang.Throwable -> La6
            android.content.SharedPreferences$Editor r9 = r9.edit()     // Catch: java.lang.Throwable -> La6
            android.content.SharedPreferences$Editor r9 = r9.clear()     // Catch: java.lang.Throwable -> La6
            r9.apply()     // Catch: java.lang.Throwable -> La6
            r10.K()     // Catch: java.lang.Throwable -> La6
            r10.Q()
            return
        La6:
            r9 = move-exception
            r10.Q()
            throw r9
        Lab:
            r9 = move-exception
            r10.Q()
            throw r9
    }
}
