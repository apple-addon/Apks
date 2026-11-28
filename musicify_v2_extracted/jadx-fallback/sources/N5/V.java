package N5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V extends androidx.room.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.work.impl.WorkDatabase_Impl f12998a;

    public V(androidx.work.impl.WorkDatabase_Impl r3) {
            r2 = this;
            r2.f12998a = r3
            java.lang.String r3 = "149fd8ad55885d3fe3549a37a0163243"
            r0 = 24
            java.lang.String r1 = "08b926448d86528e697981ddd30459f7"
            r2.<init>(r0, r1, r3)
            return
    }

    @Override // androidx.room.x
    public final void createAllTables(p295o5.a r1) {
            r0 = this;
            java.lang.String r0 = "connection"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )"
            H1.a.j(r0, r1)
            java.lang.String r0 = "CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)"
            H1.a.j(r0, r1)
            java.lang.String r0 = "CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)"
            H1.a.j(r0, r1)
            java.lang.String r0 = "CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT NOT NULL, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `last_enqueue_time` INTEGER NOT NULL DEFAULT -1, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `period_count` INTEGER NOT NULL DEFAULT 0, `generation` INTEGER NOT NULL DEFAULT 0, `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807, `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0, `stop_reason` INTEGER NOT NULL DEFAULT -256, `trace_tag` TEXT, `backoff_on_system_interruptions` INTEGER, `required_network_type` INTEGER NOT NULL, `required_network_request` BLOB NOT NULL DEFAULT x'', `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB NOT NULL, PRIMARY KEY(`id`))"
            H1.a.j(r0, r1)
            java.lang.String r0 = "CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)"
            H1.a.j(r0, r1)
            java.lang.String r0 = "CREATE INDEX IF NOT EXISTS `index_WorkSpec_last_enqueue_time` ON `WorkSpec` (`last_enqueue_time`)"
            H1.a.j(r0, r1)
            java.lang.String r0 = "CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )"
            H1.a.j(r0, r1)
            java.lang.String r0 = "CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)"
            H1.a.j(r0, r1)
            java.lang.String r0 = "CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `generation` INTEGER NOT NULL DEFAULT 0, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`, `generation`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )"
            H1.a.j(r0, r1)
            java.lang.String r0 = "CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )"
            H1.a.j(r0, r1)
            java.lang.String r0 = "CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)"
            H1.a.j(r0, r1)
            java.lang.String r0 = "CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )"
            H1.a.j(r0, r1)
            java.lang.String r0 = "CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))"
            H1.a.j(r0, r1)
            java.lang.String r0 = "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)"
            H1.a.j(r0, r1)
            java.lang.String r0 = "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '08b926448d86528e697981ddd30459f7')"
            H1.a.j(r0, r1)
            return
    }

    @Override // androidx.room.x
    public final void dropAllTables(p295o5.a r1) {
            r0 = this;
            java.lang.String r0 = "connection"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "DROP TABLE IF EXISTS `Dependency`"
            H1.a.j(r0, r1)
            java.lang.String r0 = "DROP TABLE IF EXISTS `WorkSpec`"
            H1.a.j(r0, r1)
            java.lang.String r0 = "DROP TABLE IF EXISTS `WorkTag`"
            H1.a.j(r0, r1)
            java.lang.String r0 = "DROP TABLE IF EXISTS `SystemIdInfo`"
            H1.a.j(r0, r1)
            java.lang.String r0 = "DROP TABLE IF EXISTS `WorkName`"
            H1.a.j(r0, r1)
            java.lang.String r0 = "DROP TABLE IF EXISTS `WorkProgress`"
            H1.a.j(r0, r1)
            java.lang.String r0 = "DROP TABLE IF EXISTS `Preference`"
            H1.a.j(r0, r1)
            return
    }

    @Override // androidx.room.x
    public final void onCreate(p295o5.a r1) {
            r0 = this;
            java.lang.String r0 = "connection"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // androidx.room.x
    public final void onOpen(p295o5.a r2) {
            r1 = this;
            java.lang.String r0 = "connection"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "PRAGMA foreign_keys = ON"
            H1.a.j(r0, r2)
            androidx.work.impl.WorkDatabase_Impl r1 = r1.f12998a
            r1.internalInitInvalidationTracker(r2)
            return
    }

    @Override // androidx.room.x
    public final void onPostMigrate(p295o5.a r1) {
            r0 = this;
            java.lang.String r0 = "connection"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // androidx.room.x
    public final void onPreMigrate(p295o5.a r1) {
            r0 = this;
            java.lang.String r0 = "connection"
            kotlin.jvm.internal.l.g(r1, r0)
            p423ue.a.g(r1)
            return
    }

    @Override // androidx.room.x
    public final androidx.room.x.a onValidateSchema(p295o5.a r24) {
            r23 = this;
            r0 = r24
            java.lang.String r1 = "connection"
            kotlin.jvm.internal.l.g(r0, r1)
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            j5.j$a r2 = new j5.j$a
            r7 = 1
            r3 = 1
            java.lang.String r4 = "work_spec_id"
            java.lang.String r5 = "TEXT"
            r6 = 0
            r8 = 1
            r2.<init>(r3, r4, r5, r6, r7, r8)
            java.lang.String r3 = "work_spec_id"
            r1.put(r3, r2)
            j5.j$a r4 = new j5.j$a
            r9 = 1
            r5 = 2
            java.lang.String r6 = "prerequisite_id"
            java.lang.String r7 = "TEXT"
            r8 = 0
            r10 = 1
            r4.<init>(r5, r6, r7, r8, r9, r10)
            java.lang.String r2 = "prerequisite_id"
            r1.put(r2, r4)
            java.util.LinkedHashSet r4 = new java.util.LinkedHashSet
            r4.<init>()
            j5.j$c r5 = new j5.j$c
            java.util.List r9 = Bd.c.l(r3)
            java.lang.String r11 = "id"
            java.util.List r10 = Bd.c.l(r11)
            java.lang.String r7 = "CASCADE"
            java.lang.String r8 = "CASCADE"
            java.lang.String r6 = "WorkSpec"
            r5.<init>(r6, r7, r8, r9, r10)
            r4.add(r5)
            j5.j$c r12 = new j5.j$c
            java.util.List r16 = Bd.c.l(r2)
            java.util.List r17 = Bd.c.l(r11)
            java.lang.String r14 = "CASCADE"
            java.lang.String r15 = "CASCADE"
            java.lang.String r13 = "WorkSpec"
            r12.<init>(r13, r14, r15, r16, r17)
            r4.add(r12)
            java.util.LinkedHashSet r5 = new java.util.LinkedHashSet
            r5.<init>()
            j5.j$d r6 = new j5.j$d
            java.util.List r7 = Bd.c.l(r3)
            java.lang.String r8 = "ASC"
            java.util.List r9 = Bd.c.l(r8)
            java.lang.String r10 = "index_Dependency_work_spec_id"
            r12 = 0
            r6.<init>(r10, r12, r7, r9)
            r5.add(r6)
            j5.j$d r6 = new j5.j$d
            java.util.List r2 = Bd.c.l(r2)
            java.util.List r7 = Bd.c.l(r8)
            java.lang.String r9 = "index_Dependency_prerequisite_id"
            r6.<init>(r9, r12, r2, r7)
            r5.add(r6)
            j5.j r2 = new j5.j
            java.lang.String r6 = "Dependency"
            r2.<init>(r6, r1, r4, r5)
            j5.j r1 = j5.j.b.a(r6, r0)
            boolean r4 = r2.equals(r1)
            java.lang.String r5 = "\n Found:\n"
            if (r4 != 0) goto Lbc
            androidx.room.x$a r0 = new androidx.room.x$a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Dependency(androidx.work.impl.model.Dependency).\n Expected:\n"
            r3.<init>(r4)
            r3.append(r2)
            r3.append(r5)
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r0.<init>(r12, r1)
            return r0
        Lbc:
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            j5.j$a r13 = new j5.j$a
            java.lang.String r15 = "id"
            java.lang.String r16 = "TEXT"
            r17 = 0
            r19 = 1
            r18 = 1
            r14 = 1
            r13.<init>(r14, r15, r16, r17, r18, r19)
            r1.put(r11, r13)
            j5.j$a r14 = new j5.j$a
            java.lang.String r16 = "state"
            java.lang.String r17 = "INTEGER"
            r18 = 0
            r20 = 1
            r15 = 0
            r14.<init>(r15, r16, r17, r18, r19, r20)
            java.lang.String r2 = "state"
            r1.put(r2, r14)
            j5.j$a r15 = new j5.j$a
            java.lang.String r17 = "worker_class_name"
            java.lang.String r18 = "TEXT"
            r19 = 0
            r21 = 1
            r16 = 0
            r15.<init>(r16, r17, r18, r19, r20, r21)
            java.lang.String r2 = "worker_class_name"
            r1.put(r2, r15)
            j5.j$a r16 = new j5.j$a
            java.lang.String r18 = "input_merger_class_name"
            java.lang.String r19 = "TEXT"
            r20 = 0
            r22 = 1
            r17 = 0
            r16.<init>(r17, r18, r19, r20, r21, r22)
            r2 = r16
            java.lang.String r4 = "input_merger_class_name"
            r1.put(r4, r2)
            j5.j$a r13 = new j5.j$a
            java.lang.String r15 = "input"
            java.lang.String r16 = "BLOB"
            r17 = 0
            r19 = 1
            r18 = 1
            r14 = 0
            r13.<init>(r14, r15, r16, r17, r18, r19)
            java.lang.String r2 = "input"
            r1.put(r2, r13)
            j5.j$a r14 = new j5.j$a
            java.lang.String r16 = "output"
            java.lang.String r17 = "BLOB"
            r18 = 0
            r20 = 1
            r15 = 0
            r14.<init>(r15, r16, r17, r18, r19, r20)
            java.lang.String r2 = "output"
            r1.put(r2, r14)
            j5.j$a r15 = new j5.j$a
            java.lang.String r17 = "initial_delay"
            java.lang.String r18 = "INTEGER"
            r19 = 0
            r16 = 0
            r15.<init>(r16, r17, r18, r19, r20, r21)
            java.lang.String r2 = "initial_delay"
            r1.put(r2, r15)
            j5.j$a r16 = new j5.j$a
            java.lang.String r18 = "interval_duration"
            java.lang.String r19 = "INTEGER"
            r20 = 0
            r17 = 0
            r16.<init>(r17, r18, r19, r20, r21, r22)
            r2 = r16
            java.lang.String r4 = "interval_duration"
            r1.put(r4, r2)
            j5.j$a r13 = new j5.j$a
            java.lang.String r15 = "flex_duration"
            java.lang.String r16 = "INTEGER"
            r17 = 0
            r19 = 1
            r18 = 1
            r14 = 0
            r13.<init>(r14, r15, r16, r17, r18, r19)
            java.lang.String r2 = "flex_duration"
            r1.put(r2, r13)
            j5.j$a r14 = new j5.j$a
            java.lang.String r16 = "run_attempt_count"
            java.lang.String r17 = "INTEGER"
            r18 = 0
            r20 = 1
            r15 = 0
            r14.<init>(r15, r16, r17, r18, r19, r20)
            java.lang.String r2 = "run_attempt_count"
            r1.put(r2, r14)
            j5.j$a r15 = new j5.j$a
            java.lang.String r17 = "backoff_policy"
            java.lang.String r18 = "INTEGER"
            r19 = 0
            r16 = 0
            r15.<init>(r16, r17, r18, r19, r20, r21)
            java.lang.String r2 = "backoff_policy"
            r1.put(r2, r15)
            j5.j$a r16 = new j5.j$a
            java.lang.String r18 = "backoff_delay_duration"
            java.lang.String r19 = "INTEGER"
            r20 = 0
            r17 = 0
            r16.<init>(r17, r18, r19, r20, r21, r22)
            r2 = r16
            java.lang.String r4 = "backoff_delay_duration"
            r1.put(r4, r2)
            j5.j$a r13 = new j5.j$a
            java.lang.String r15 = "last_enqueue_time"
            java.lang.String r16 = "INTEGER"
            r19 = 1
            r18 = 1
            r14 = 0
            java.lang.String r17 = "-1"
            r13.<init>(r14, r15, r16, r17, r18, r19)
            java.lang.String r2 = "last_enqueue_time"
            r1.put(r2, r13)
            j5.j$a r14 = new j5.j$a
            java.lang.String r16 = "minimum_retention_duration"
            java.lang.String r17 = "INTEGER"
            r18 = 0
            r20 = 1
            r15 = 0
            r14.<init>(r15, r16, r17, r18, r19, r20)
            java.lang.String r4 = "minimum_retention_duration"
            r1.put(r4, r14)
            j5.j$a r15 = new j5.j$a
            java.lang.String r17 = "schedule_requested_at"
            java.lang.String r18 = "INTEGER"
            r19 = 0
            r16 = 0
            r15.<init>(r16, r17, r18, r19, r20, r21)
            java.lang.String r4 = "schedule_requested_at"
            r1.put(r4, r15)
            j5.j$a r16 = new j5.j$a
            java.lang.String r18 = "run_in_foreground"
            java.lang.String r19 = "INTEGER"
            r20 = 0
            r17 = 0
            r16.<init>(r17, r18, r19, r20, r21, r22)
            r6 = r16
            java.lang.String r7 = "run_in_foreground"
            r1.put(r7, r6)
            j5.j$a r13 = new j5.j$a
            java.lang.String r15 = "out_of_quota_policy"
            java.lang.String r16 = "INTEGER"
            r17 = 0
            r19 = 1
            r18 = 1
            r14 = 0
            r13.<init>(r14, r15, r16, r17, r18, r19)
            java.lang.String r6 = "out_of_quota_policy"
            r1.put(r6, r13)
            j5.j$a r14 = new j5.j$a
            java.lang.String r16 = "period_count"
            java.lang.String r17 = "INTEGER"
            r20 = 1
            r15 = 0
            java.lang.String r18 = "0"
            r14.<init>(r15, r16, r17, r18, r19, r20)
            java.lang.String r6 = "period_count"
            r1.put(r6, r14)
            j5.j$a r15 = new j5.j$a
            java.lang.String r17 = "generation"
            java.lang.String r18 = "INTEGER"
            r16 = 0
            java.lang.String r19 = "0"
            r15.<init>(r16, r17, r18, r19, r20, r21)
            java.lang.String r6 = "generation"
            r1.put(r6, r15)
            j5.j$a r16 = new j5.j$a
            java.lang.String r18 = "next_schedule_time_override"
            java.lang.String r19 = "INTEGER"
            r17 = 0
            java.lang.String r20 = "9223372036854775807"
            r16.<init>(r17, r18, r19, r20, r21, r22)
            r7 = r16
            java.lang.String r9 = "next_schedule_time_override"
            r1.put(r9, r7)
            j5.j$a r13 = new j5.j$a
            java.lang.String r15 = "next_schedule_time_override_generation"
            java.lang.String r16 = "INTEGER"
            r19 = 1
            r18 = 1
            r14 = 0
            java.lang.String r17 = "0"
            r13.<init>(r14, r15, r16, r17, r18, r19)
            java.lang.String r7 = "next_schedule_time_override_generation"
            r1.put(r7, r13)
            j5.j$a r14 = new j5.j$a
            java.lang.String r16 = "stop_reason"
            java.lang.String r17 = "INTEGER"
            r20 = 1
            r15 = 0
            java.lang.String r18 = "-256"
            r14.<init>(r15, r16, r17, r18, r19, r20)
            java.lang.String r7 = "stop_reason"
            r1.put(r7, r14)
            j5.j$a r15 = new j5.j$a
            java.lang.String r17 = "trace_tag"
            java.lang.String r18 = "TEXT"
            r19 = 0
            r20 = 0
            r16 = 0
            r15.<init>(r16, r17, r18, r19, r20, r21)
            java.lang.String r7 = "trace_tag"
            r1.put(r7, r15)
            j5.j$a r16 = new j5.j$a
            java.lang.String r18 = "backoff_on_system_interruptions"
            java.lang.String r19 = "INTEGER"
            r20 = 0
            r21 = 0
            r17 = 0
            r16.<init>(r17, r18, r19, r20, r21, r22)
            r7 = r16
            java.lang.String r9 = "backoff_on_system_interruptions"
            r1.put(r9, r7)
            j5.j$a r13 = new j5.j$a
            java.lang.String r15 = "required_network_type"
            java.lang.String r16 = "INTEGER"
            r17 = 0
            r19 = 1
            r18 = 1
            r14 = 0
            r13.<init>(r14, r15, r16, r17, r18, r19)
            java.lang.String r7 = "required_network_type"
            r1.put(r7, r13)
            j5.j$a r14 = new j5.j$a
            java.lang.String r16 = "required_network_request"
            java.lang.String r17 = "BLOB"
            r20 = 1
            r15 = 0
            java.lang.String r18 = "x''"
            r14.<init>(r15, r16, r17, r18, r19, r20)
            java.lang.String r7 = "required_network_request"
            r1.put(r7, r14)
            j5.j$a r15 = new j5.j$a
            java.lang.String r17 = "requires_charging"
            java.lang.String r18 = "INTEGER"
            r19 = 0
            r21 = 1
            r16 = 0
            r15.<init>(r16, r17, r18, r19, r20, r21)
            java.lang.String r7 = "requires_charging"
            r1.put(r7, r15)
            j5.j$a r16 = new j5.j$a
            java.lang.String r18 = "requires_device_idle"
            java.lang.String r19 = "INTEGER"
            r20 = 0
            r17 = 0
            r16.<init>(r17, r18, r19, r20, r21, r22)
            r7 = r16
            java.lang.String r9 = "requires_device_idle"
            r1.put(r9, r7)
            j5.j$a r13 = new j5.j$a
            java.lang.String r15 = "requires_battery_not_low"
            java.lang.String r16 = "INTEGER"
            r17 = 0
            r19 = 1
            r18 = 1
            r14 = 0
            r13.<init>(r14, r15, r16, r17, r18, r19)
            java.lang.String r7 = "requires_battery_not_low"
            r1.put(r7, r13)
            j5.j$a r14 = new j5.j$a
            java.lang.String r16 = "requires_storage_not_low"
            java.lang.String r17 = "INTEGER"
            r18 = 0
            r20 = 1
            r15 = 0
            r14.<init>(r15, r16, r17, r18, r19, r20)
            java.lang.String r7 = "requires_storage_not_low"
            r1.put(r7, r14)
            j5.j$a r15 = new j5.j$a
            java.lang.String r17 = "trigger_content_update_delay"
            java.lang.String r18 = "INTEGER"
            r19 = 0
            r16 = 0
            r15.<init>(r16, r17, r18, r19, r20, r21)
            java.lang.String r7 = "trigger_content_update_delay"
            r1.put(r7, r15)
            j5.j$a r16 = new j5.j$a
            java.lang.String r18 = "trigger_max_content_delay"
            java.lang.String r19 = "INTEGER"
            r20 = 0
            r17 = 0
            r16.<init>(r17, r18, r19, r20, r21, r22)
            r7 = r16
            java.lang.String r9 = "trigger_max_content_delay"
            r1.put(r9, r7)
            j5.j$a r13 = new j5.j$a
            java.lang.String r15 = "content_uri_triggers"
            java.lang.String r16 = "BLOB"
            r17 = 0
            r19 = 1
            r18 = 1
            r14 = 0
            r13.<init>(r14, r15, r16, r17, r18, r19)
            java.lang.String r7 = "content_uri_triggers"
            r1.put(r7, r13)
            java.util.LinkedHashSet r7 = new java.util.LinkedHashSet
            r7.<init>()
            java.util.LinkedHashSet r9 = new java.util.LinkedHashSet
            r9.<init>()
            j5.j$d r10 = new j5.j$d
            java.util.List r4 = Bd.c.l(r4)
            java.util.List r13 = Bd.c.l(r8)
            java.lang.String r14 = "index_WorkSpec_schedule_requested_at"
            r10.<init>(r14, r12, r4, r13)
            r9.add(r10)
            j5.j$d r4 = new j5.j$d
            java.util.List r2 = Bd.c.l(r2)
            java.util.List r10 = Bd.c.l(r8)
            java.lang.String r13 = "index_WorkSpec_last_enqueue_time"
            r4.<init>(r13, r12, r2, r10)
            r9.add(r4)
            j5.j r2 = new j5.j
            java.lang.String r4 = "WorkSpec"
            r2.<init>(r4, r1, r7, r9)
            j5.j r1 = j5.j.b.a(r4, r0)
            boolean r4 = r2.equals(r1)
            if (r4 != 0) goto L3a7
            androidx.room.x$a r0 = new androidx.room.x$a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n"
            r3.<init>(r4)
            r3.append(r2)
            r3.append(r5)
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r0.<init>(r12, r1)
            return r0
        L3a7:
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            j5.j$a r13 = new j5.j$a
            r18 = 1
            r14 = 1
            java.lang.String r15 = "tag"
            java.lang.String r16 = "TEXT"
            r17 = 0
            r19 = 1
            r13.<init>(r14, r15, r16, r17, r18, r19)
            java.lang.String r2 = "tag"
            r1.put(r2, r13)
            j5.j$a r14 = new j5.j$a
            r15 = 2
            java.lang.String r16 = "work_spec_id"
            java.lang.String r17 = "TEXT"
            r18 = 0
            r20 = 1
            r14.<init>(r15, r16, r17, r18, r19, r20)
            r1.put(r3, r14)
            java.util.LinkedHashSet r2 = new java.util.LinkedHashSet
            r2.<init>()
            j5.j$c r13 = new j5.j$c
            java.util.List r17 = Bd.c.l(r3)
            java.util.List r18 = Bd.c.l(r11)
            java.lang.String r15 = "CASCADE"
            java.lang.String r16 = "CASCADE"
            java.lang.String r14 = "WorkSpec"
            r13.<init>(r14, r15, r16, r17, r18)
            r2.add(r13)
            java.util.LinkedHashSet r4 = new java.util.LinkedHashSet
            r4.<init>()
            j5.j$d r7 = new j5.j$d
            java.util.List r9 = Bd.c.l(r3)
            java.util.List r10 = Bd.c.l(r8)
            java.lang.String r13 = "index_WorkTag_work_spec_id"
            r7.<init>(r13, r12, r9, r10)
            r4.add(r7)
            j5.j r7 = new j5.j
            java.lang.String r9 = "WorkTag"
            r7.<init>(r9, r1, r2, r4)
            j5.j r1 = j5.j.b.a(r9, r0)
            boolean r2 = r7.equals(r1)
            if (r2 != 0) goto L42f
            androidx.room.x$a r0 = new androidx.room.x$a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n"
            r2.<init>(r3)
            r2.append(r7)
            r2.append(r5)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r0.<init>(r12, r1)
            return r0
        L42f:
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            j5.j$a r13 = new j5.j$a
            r18 = 1
            r14 = 1
            java.lang.String r15 = "work_spec_id"
            java.lang.String r16 = "TEXT"
            r17 = 0
            r19 = 1
            r13.<init>(r14, r15, r16, r17, r18, r19)
            r1.put(r3, r13)
            j5.j$a r14 = new j5.j$a
            r15 = 2
            java.lang.String r16 = "generation"
            java.lang.String r17 = "INTEGER"
            java.lang.String r18 = "0"
            r20 = 1
            r14.<init>(r15, r16, r17, r18, r19, r20)
            r1.put(r6, r14)
            j5.j$a r15 = new j5.j$a
            r16 = 0
            java.lang.String r17 = "system_id"
            java.lang.String r18 = "INTEGER"
            r19 = 0
            r21 = 1
            r15.<init>(r16, r17, r18, r19, r20, r21)
            java.lang.String r2 = "system_id"
            r1.put(r2, r15)
            java.util.LinkedHashSet r2 = new java.util.LinkedHashSet
            r2.<init>()
            j5.j$c r13 = new j5.j$c
            java.util.List r17 = Bd.c.l(r3)
            java.util.List r18 = Bd.c.l(r11)
            java.lang.String r15 = "CASCADE"
            java.lang.String r16 = "CASCADE"
            java.lang.String r14 = "WorkSpec"
            r13.<init>(r14, r15, r16, r17, r18)
            r2.add(r13)
            java.util.LinkedHashSet r4 = new java.util.LinkedHashSet
            r4.<init>()
            j5.j r6 = new j5.j
            java.lang.String r7 = "SystemIdInfo"
            r6.<init>(r7, r1, r2, r4)
            j5.j r1 = j5.j.b.a(r7, r0)
            boolean r2 = r6.equals(r1)
            if (r2 != 0) goto L4b7
            androidx.room.x$a r0 = new androidx.room.x$a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n"
            r2.<init>(r3)
            r2.append(r6)
            r2.append(r5)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r0.<init>(r12, r1)
            return r0
        L4b7:
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            j5.j$a r13 = new j5.j$a
            r18 = 1
            r14 = 1
            java.lang.String r15 = "name"
            java.lang.String r16 = "TEXT"
            r17 = 0
            r19 = 1
            r13.<init>(r14, r15, r16, r17, r18, r19)
            java.lang.String r2 = "name"
            r1.put(r2, r13)
            j5.j$a r14 = new j5.j$a
            r15 = 2
            java.lang.String r16 = "work_spec_id"
            java.lang.String r17 = "TEXT"
            r18 = 0
            r20 = 1
            r14.<init>(r15, r16, r17, r18, r19, r20)
            r1.put(r3, r14)
            java.util.LinkedHashSet r2 = new java.util.LinkedHashSet
            r2.<init>()
            j5.j$c r13 = new j5.j$c
            java.util.List r17 = Bd.c.l(r3)
            java.util.List r18 = Bd.c.l(r11)
            java.lang.String r15 = "CASCADE"
            java.lang.String r16 = "CASCADE"
            java.lang.String r14 = "WorkSpec"
            r13.<init>(r14, r15, r16, r17, r18)
            r2.add(r13)
            java.util.LinkedHashSet r4 = new java.util.LinkedHashSet
            r4.<init>()
            j5.j$d r6 = new j5.j$d
            java.util.List r7 = Bd.c.l(r3)
            java.util.List r8 = Bd.c.l(r8)
            java.lang.String r9 = "index_WorkName_work_spec_id"
            r6.<init>(r9, r12, r7, r8)
            r4.add(r6)
            j5.j r6 = new j5.j
            java.lang.String r7 = "WorkName"
            r6.<init>(r7, r1, r2, r4)
            j5.j r1 = j5.j.b.a(r7, r0)
            boolean r2 = r6.equals(r1)
            if (r2 != 0) goto L53f
            androidx.room.x$a r0 = new androidx.room.x$a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "WorkName(androidx.work.impl.model.WorkName).\n Expected:\n"
            r2.<init>(r3)
            r2.append(r6)
            r2.append(r5)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r0.<init>(r12, r1)
            return r0
        L53f:
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            j5.j$a r13 = new j5.j$a
            r18 = 1
            r14 = 1
            java.lang.String r15 = "work_spec_id"
            java.lang.String r16 = "TEXT"
            r17 = 0
            r19 = 1
            r13.<init>(r14, r15, r16, r17, r18, r19)
            r1.put(r3, r13)
            j5.j$a r14 = new j5.j$a
            r15 = 0
            java.lang.String r16 = "progress"
            java.lang.String r17 = "BLOB"
            r18 = 0
            r20 = 1
            r14.<init>(r15, r16, r17, r18, r19, r20)
            java.lang.String r2 = "progress"
            r1.put(r2, r14)
            java.util.LinkedHashSet r2 = new java.util.LinkedHashSet
            r2.<init>()
            j5.j$c r13 = new j5.j$c
            java.util.List r17 = Bd.c.l(r3)
            java.util.List r18 = Bd.c.l(r11)
            java.lang.String r15 = "CASCADE"
            java.lang.String r16 = "CASCADE"
            java.lang.String r14 = "WorkSpec"
            r13.<init>(r14, r15, r16, r17, r18)
            r2.add(r13)
            java.util.LinkedHashSet r3 = new java.util.LinkedHashSet
            r3.<init>()
            j5.j r4 = new j5.j
            java.lang.String r6 = "WorkProgress"
            r4.<init>(r6, r1, r2, r3)
            j5.j r1 = j5.j.b.a(r6, r0)
            boolean r2 = r4.equals(r1)
            if (r2 != 0) goto L5b5
            androidx.room.x$a r0 = new androidx.room.x$a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n"
            r2.<init>(r3)
            r2.append(r4)
            r2.append(r5)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r0.<init>(r12, r1)
            return r0
        L5b5:
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            j5.j$a r13 = new j5.j$a
            r18 = 1
            r14 = 1
            java.lang.String r15 = "key"
            java.lang.String r16 = "TEXT"
            r17 = 0
            r19 = 1
            r13.<init>(r14, r15, r16, r17, r18, r19)
            java.lang.String r2 = "key"
            r1.put(r2, r13)
            j5.j$a r14 = new j5.j$a
            r19 = 0
            r15 = 0
            java.lang.String r16 = "long_value"
            java.lang.String r17 = "INTEGER"
            r18 = 0
            r20 = 1
            r14.<init>(r15, r16, r17, r18, r19, r20)
            java.lang.String r2 = "long_value"
            r1.put(r2, r14)
            java.util.LinkedHashSet r2 = new java.util.LinkedHashSet
            r2.<init>()
            java.util.LinkedHashSet r3 = new java.util.LinkedHashSet
            r3.<init>()
            j5.j r4 = new j5.j
            java.lang.String r6 = "Preference"
            r4.<init>(r6, r1, r2, r3)
            j5.j r0 = j5.j.b.a(r6, r0)
            boolean r1 = r4.equals(r0)
            if (r1 != 0) goto L619
            androidx.room.x$a r1 = new androidx.room.x$a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Preference(androidx.work.impl.model.Preference).\n Expected:\n"
            r2.<init>(r3)
            r2.append(r4)
            r2.append(r5)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r12, r0)
            return r1
        L619:
            androidx.room.x$a r0 = new androidx.room.x$a
            r1 = 1
            r2 = 0
            r0.<init>(r1, r2)
            return r0
    }
}
