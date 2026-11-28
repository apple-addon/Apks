package N5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H extends p157h5.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.gms.internal.measurement.C4625j2 f12987c;

    public H() {
            r2 = this;
            r0 = 14
            r1 = 15
            r2.<init>(r0, r1)
            com.google.android.gms.internal.measurement.j2 r0 = new com.google.android.gms.internal.measurement.j2
            r1 = 1
            r0.<init>(r1)
            r2.f12987c = r0
            return
    }

    @Override // p157h5.a
    public final void a(p295o5.a r3) {
            r2 = this;
            java.lang.String r0 = "connection"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "CREATE TABLE IF NOT EXISTS `_new_WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `last_enqueue_time` INTEGER NOT NULL, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `period_count` INTEGER NOT NULL DEFAULT 0, `required_network_type` INTEGER NOT NULL, `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB NOT NULL, PRIMARY KEY(`id`))"
            H1.a.j(r0, r3)
            java.lang.String r0 = "INSERT INTO `_new_WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) SELECT `id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`period_start_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers` FROM `WorkSpec`"
            H1.a.j(r0, r3)
            java.lang.String r0 = "DROP TABLE `WorkSpec`"
            H1.a.j(r0, r3)
            java.lang.String r0 = "ALTER TABLE `_new_WorkSpec` RENAME TO `WorkSpec`"
            H1.a.j(r0, r3)
            java.lang.String r0 = "CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)"
            H1.a.j(r0, r3)
            java.lang.String r0 = "CREATE INDEX IF NOT EXISTS `index_WorkSpec_last_enqueue_time` ON `WorkSpec` (`last_enqueue_time`)"
            H1.a.j(r0, r3)
            com.google.android.gms.internal.measurement.j2 r2 = r2.f12987c
            boolean r0 = r3 instanceof p137g5.a
            if (r0 == 0) goto L53
            g5.a r3 = (p137g5.a) r3
            p5.b r3 = r3.f58609a
            r2.getClass()
            java.lang.String r2 = "db"
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.String r2 = "UPDATE workspec SET period_count = 1 WHERE last_enqueue_time <> 0 AND interval_duration <> 0"
            r3.F(r2)
            android.content.ContentValues r2 = new android.content.ContentValues
            r0 = 1
            r2.<init>(r0)
            long r0 = java.lang.System.currentTimeMillis()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.String r1 = "last_enqueue_time"
            r2.put(r1, r0)
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r3.I0(r2, r0)
        L53:
            return
    }
}
