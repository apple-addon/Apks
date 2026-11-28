package N5;

import androidx.work.impl.WorkDatabase_Impl;
import com.google.android.exoplayer2.offline.DownloadService;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V extends androidx.room.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WorkDatabase_Impl f12998a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V(WorkDatabase_Impl workDatabase_Impl) {
        super(24, "08b926448d86528e697981ddd30459f7", "149fd8ad55885d3fe3549a37a0163243");
        this.f12998a = workDatabase_Impl;
    }

    @Override // androidx.room.x
    public final void createAllTables(p295o5.a connection) {
        kotlin.jvm.internal.l.g(connection, "connection");
        H1.a.j("CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )", connection);
        H1.a.j("CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)", connection);
        H1.a.j("CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)", connection);
        H1.a.j("CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT NOT NULL, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `last_enqueue_time` INTEGER NOT NULL DEFAULT -1, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `period_count` INTEGER NOT NULL DEFAULT 0, `generation` INTEGER NOT NULL DEFAULT 0, `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807, `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0, `stop_reason` INTEGER NOT NULL DEFAULT -256, `trace_tag` TEXT, `backoff_on_system_interruptions` INTEGER, `required_network_type` INTEGER NOT NULL, `required_network_request` BLOB NOT NULL DEFAULT x'', `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB NOT NULL, PRIMARY KEY(`id`))", connection);
        H1.a.j("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)", connection);
        H1.a.j("CREATE INDEX IF NOT EXISTS `index_WorkSpec_last_enqueue_time` ON `WorkSpec` (`last_enqueue_time`)", connection);
        H1.a.j("CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )", connection);
        H1.a.j("CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)", connection);
        H1.a.j("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `generation` INTEGER NOT NULL DEFAULT 0, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`, `generation`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )", connection);
        H1.a.j("CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )", connection);
        H1.a.j("CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)", connection);
        H1.a.j("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )", connection);
        H1.a.j("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))", connection);
        H1.a.j("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)", connection);
        H1.a.j("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '08b926448d86528e697981ddd30459f7')", connection);
    }

    @Override // androidx.room.x
    public final void dropAllTables(p295o5.a connection) {
        kotlin.jvm.internal.l.g(connection, "connection");
        H1.a.j("DROP TABLE IF EXISTS `Dependency`", connection);
        H1.a.j("DROP TABLE IF EXISTS `WorkSpec`", connection);
        H1.a.j("DROP TABLE IF EXISTS `WorkTag`", connection);
        H1.a.j("DROP TABLE IF EXISTS `SystemIdInfo`", connection);
        H1.a.j("DROP TABLE IF EXISTS `WorkName`", connection);
        H1.a.j("DROP TABLE IF EXISTS `WorkProgress`", connection);
        H1.a.j("DROP TABLE IF EXISTS `Preference`", connection);
    }

    @Override // androidx.room.x
    public final void onCreate(p295o5.a connection) {
        kotlin.jvm.internal.l.g(connection, "connection");
    }

    @Override // androidx.room.x
    public final void onOpen(p295o5.a connection) throws Exception {
        kotlin.jvm.internal.l.g(connection, "connection");
        H1.a.j("PRAGMA foreign_keys = ON", connection);
        this.f12998a.internalInitInvalidationTracker(connection);
    }

    @Override // androidx.room.x
    public final void onPostMigrate(p295o5.a connection) {
        kotlin.jvm.internal.l.g(connection, "connection");
    }

    @Override // androidx.room.x
    public final void onPreMigrate(p295o5.a connection) throws Exception {
        kotlin.jvm.internal.l.g(connection, "connection");
        p423ue.a.g(connection);
    }

    @Override // androidx.room.x
    public final androidx.room.x.a onValidateSchema(p295o5.a connection) throws Exception {
        kotlin.jvm.internal.l.g(connection, "connection");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("work_spec_id", new j5.j.a(1, "work_spec_id", "TEXT", null, true, 1));
        linkedHashMap.put("prerequisite_id", new j5.j.a(2, "prerequisite_id", "TEXT", null, true, 1));
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(new j5.j.c("WorkSpec", "CASCADE", "CASCADE", Bd.c.l("work_spec_id"), Bd.c.l("id")));
        linkedHashSet.add(new j5.j.c("WorkSpec", "CASCADE", "CASCADE", Bd.c.l("prerequisite_id"), Bd.c.l("id")));
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        linkedHashSet2.add(new j5.j.d("index_Dependency_work_spec_id", false, Bd.c.l("work_spec_id"), Bd.c.l("ASC")));
        linkedHashSet2.add(new j5.j.d("index_Dependency_prerequisite_id", false, Bd.c.l("prerequisite_id"), Bd.c.l("ASC")));
        p197j5.j jVar = new p197j5.j("Dependency", linkedHashMap, linkedHashSet, linkedHashSet2);
        p197j5.j jVarA = j5.j.b.a("Dependency", connection);
        if (!jVar.equals(jVarA)) {
            return new androidx.room.x.a(false, "Dependency(androidx.work.impl.model.Dependency).\n Expected:\n" + jVar + "\n Found:\n" + jVarA);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("id", new j5.j.a(1, "id", "TEXT", null, true, 1));
        linkedHashMap2.put("state", new j5.j.a(0, "state", "INTEGER", null, true, 1));
        linkedHashMap2.put("worker_class_name", new j5.j.a(0, "worker_class_name", "TEXT", null, true, 1));
        linkedHashMap2.put("input_merger_class_name", new j5.j.a(0, "input_merger_class_name", "TEXT", null, true, 1));
        linkedHashMap2.put("input", new j5.j.a(0, "input", "BLOB", null, true, 1));
        linkedHashMap2.put("output", new j5.j.a(0, "output", "BLOB", null, true, 1));
        linkedHashMap2.put("initial_delay", new j5.j.a(0, "initial_delay", "INTEGER", null, true, 1));
        linkedHashMap2.put("interval_duration", new j5.j.a(0, "interval_duration", "INTEGER", null, true, 1));
        linkedHashMap2.put("flex_duration", new j5.j.a(0, "flex_duration", "INTEGER", null, true, 1));
        linkedHashMap2.put("run_attempt_count", new j5.j.a(0, "run_attempt_count", "INTEGER", null, true, 1));
        linkedHashMap2.put("backoff_policy", new j5.j.a(0, "backoff_policy", "INTEGER", null, true, 1));
        linkedHashMap2.put("backoff_delay_duration", new j5.j.a(0, "backoff_delay_duration", "INTEGER", null, true, 1));
        linkedHashMap2.put("last_enqueue_time", new j5.j.a(0, "last_enqueue_time", "INTEGER", "-1", true, 1));
        linkedHashMap2.put("minimum_retention_duration", new j5.j.a(0, "minimum_retention_duration", "INTEGER", null, true, 1));
        linkedHashMap2.put("schedule_requested_at", new j5.j.a(0, "schedule_requested_at", "INTEGER", null, true, 1));
        linkedHashMap2.put("run_in_foreground", new j5.j.a(0, "run_in_foreground", "INTEGER", null, true, 1));
        linkedHashMap2.put("out_of_quota_policy", new j5.j.a(0, "out_of_quota_policy", "INTEGER", null, true, 1));
        linkedHashMap2.put("period_count", new j5.j.a(0, "period_count", "INTEGER", "0", true, 1));
        linkedHashMap2.put("generation", new j5.j.a(0, "generation", "INTEGER", "0", true, 1));
        linkedHashMap2.put("next_schedule_time_override", new j5.j.a(0, "next_schedule_time_override", "INTEGER", "9223372036854775807", true, 1));
        linkedHashMap2.put("next_schedule_time_override_generation", new j5.j.a(0, "next_schedule_time_override_generation", "INTEGER", "0", true, 1));
        linkedHashMap2.put(DownloadService.KEY_STOP_REASON, new j5.j.a(0, DownloadService.KEY_STOP_REASON, "INTEGER", "-256", true, 1));
        linkedHashMap2.put("trace_tag", new j5.j.a(0, "trace_tag", "TEXT", null, false, 1));
        linkedHashMap2.put("backoff_on_system_interruptions", new j5.j.a(0, "backoff_on_system_interruptions", "INTEGER", null, false, 1));
        linkedHashMap2.put("required_network_type", new j5.j.a(0, "required_network_type", "INTEGER", null, true, 1));
        linkedHashMap2.put("required_network_request", new j5.j.a(0, "required_network_request", "BLOB", "x''", true, 1));
        linkedHashMap2.put("requires_charging", new j5.j.a(0, "requires_charging", "INTEGER", null, true, 1));
        linkedHashMap2.put("requires_device_idle", new j5.j.a(0, "requires_device_idle", "INTEGER", null, true, 1));
        linkedHashMap2.put("requires_battery_not_low", new j5.j.a(0, "requires_battery_not_low", "INTEGER", null, true, 1));
        linkedHashMap2.put("requires_storage_not_low", new j5.j.a(0, "requires_storage_not_low", "INTEGER", null, true, 1));
        linkedHashMap2.put("trigger_content_update_delay", new j5.j.a(0, "trigger_content_update_delay", "INTEGER", null, true, 1));
        linkedHashMap2.put("trigger_max_content_delay", new j5.j.a(0, "trigger_max_content_delay", "INTEGER", null, true, 1));
        linkedHashMap2.put("content_uri_triggers", new j5.j.a(0, "content_uri_triggers", "BLOB", null, true, 1));
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        LinkedHashSet linkedHashSet4 = new LinkedHashSet();
        linkedHashSet4.add(new j5.j.d("index_WorkSpec_schedule_requested_at", false, Bd.c.l("schedule_requested_at"), Bd.c.l("ASC")));
        linkedHashSet4.add(new j5.j.d("index_WorkSpec_last_enqueue_time", false, Bd.c.l("last_enqueue_time"), Bd.c.l("ASC")));
        p197j5.j jVar2 = new p197j5.j("WorkSpec", linkedHashMap2, linkedHashSet3, linkedHashSet4);
        p197j5.j jVarA2 = j5.j.b.a("WorkSpec", connection);
        if (!jVar2.equals(jVarA2)) {
            return new androidx.room.x.a(false, "WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n" + jVar2 + "\n Found:\n" + jVarA2);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap3.put("tag", new j5.j.a(1, "tag", "TEXT", null, true, 1));
        linkedHashMap3.put("work_spec_id", new j5.j.a(2, "work_spec_id", "TEXT", null, true, 1));
        LinkedHashSet linkedHashSet5 = new LinkedHashSet();
        linkedHashSet5.add(new j5.j.c("WorkSpec", "CASCADE", "CASCADE", Bd.c.l("work_spec_id"), Bd.c.l("id")));
        LinkedHashSet linkedHashSet6 = new LinkedHashSet();
        linkedHashSet6.add(new j5.j.d("index_WorkTag_work_spec_id", false, Bd.c.l("work_spec_id"), Bd.c.l("ASC")));
        p197j5.j jVar3 = new p197j5.j("WorkTag", linkedHashMap3, linkedHashSet5, linkedHashSet6);
        p197j5.j jVarA3 = j5.j.b.a("WorkTag", connection);
        if (!jVar3.equals(jVarA3)) {
            return new androidx.room.x.a(false, "WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n" + jVar3 + "\n Found:\n" + jVarA3);
        }
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        linkedHashMap4.put("work_spec_id", new j5.j.a(1, "work_spec_id", "TEXT", null, true, 1));
        linkedHashMap4.put("generation", new j5.j.a(2, "generation", "INTEGER", "0", true, 1));
        linkedHashMap4.put("system_id", new j5.j.a(0, "system_id", "INTEGER", null, true, 1));
        LinkedHashSet linkedHashSet7 = new LinkedHashSet();
        linkedHashSet7.add(new j5.j.c("WorkSpec", "CASCADE", "CASCADE", Bd.c.l("work_spec_id"), Bd.c.l("id")));
        p197j5.j jVar4 = new p197j5.j("SystemIdInfo", linkedHashMap4, linkedHashSet7, new LinkedHashSet());
        p197j5.j jVarA4 = j5.j.b.a("SystemIdInfo", connection);
        if (!jVar4.equals(jVarA4)) {
            return new androidx.room.x.a(false, "SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n" + jVar4 + "\n Found:\n" + jVarA4);
        }
        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
        linkedHashMap5.put("name", new j5.j.a(1, "name", "TEXT", null, true, 1));
        linkedHashMap5.put("work_spec_id", new j5.j.a(2, "work_spec_id", "TEXT", null, true, 1));
        LinkedHashSet linkedHashSet8 = new LinkedHashSet();
        linkedHashSet8.add(new j5.j.c("WorkSpec", "CASCADE", "CASCADE", Bd.c.l("work_spec_id"), Bd.c.l("id")));
        LinkedHashSet linkedHashSet9 = new LinkedHashSet();
        linkedHashSet9.add(new j5.j.d("index_WorkName_work_spec_id", false, Bd.c.l("work_spec_id"), Bd.c.l("ASC")));
        p197j5.j jVar5 = new p197j5.j("WorkName", linkedHashMap5, linkedHashSet8, linkedHashSet9);
        p197j5.j jVarA5 = j5.j.b.a("WorkName", connection);
        if (!jVar5.equals(jVarA5)) {
            return new androidx.room.x.a(false, "WorkName(androidx.work.impl.model.WorkName).\n Expected:\n" + jVar5 + "\n Found:\n" + jVarA5);
        }
        LinkedHashMap linkedHashMap6 = new LinkedHashMap();
        linkedHashMap6.put("work_spec_id", new j5.j.a(1, "work_spec_id", "TEXT", null, true, 1));
        linkedHashMap6.put("progress", new j5.j.a(0, "progress", "BLOB", null, true, 1));
        LinkedHashSet linkedHashSet10 = new LinkedHashSet();
        linkedHashSet10.add(new j5.j.c("WorkSpec", "CASCADE", "CASCADE", Bd.c.l("work_spec_id"), Bd.c.l("id")));
        p197j5.j jVar6 = new p197j5.j("WorkProgress", linkedHashMap6, linkedHashSet10, new LinkedHashSet());
        p197j5.j jVarA6 = j5.j.b.a("WorkProgress", connection);
        if (!jVar6.equals(jVarA6)) {
            return new androidx.room.x.a(false, "WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n" + jVar6 + "\n Found:\n" + jVarA6);
        }
        LinkedHashMap linkedHashMap7 = new LinkedHashMap();
        linkedHashMap7.put("key", new j5.j.a(1, "key", "TEXT", null, true, 1));
        linkedHashMap7.put("long_value", new j5.j.a(0, "long_value", "INTEGER", null, false, 1));
        p197j5.j jVar7 = new p197j5.j("Preference", linkedHashMap7, new LinkedHashSet(), new LinkedHashSet());
        p197j5.j jVarA7 = j5.j.b.a("Preference", connection);
        if (jVar7.equals(jVarA7)) {
            return new androidx.room.x.a(true, null);
        }
        return new androidx.room.x.a(false, "Preference(androidx.work.impl.model.Preference).\n Expected:\n" + jVar7 + "\n Found:\n" + jVarA7);
    }
}
