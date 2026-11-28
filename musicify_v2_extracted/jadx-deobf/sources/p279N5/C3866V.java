package p279N5;

import androidx.room.AbstractC9505x;
import androidx.work.impl.WorkDatabase_Impl;
import com.google.android.exoplayer2.offline.DownloadService;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p152H1.C1865a;
import p707j5.C19311j;
import p790o5.InterfaceC21050a;
import p899ue.C23512a;

/* JADX INFO: renamed from: N5.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3866V extends AbstractC9505x {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WorkDatabase_Impl f13161a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3866V(WorkDatabase_Impl workDatabase_Impl) {
        super(24, "08b926448d86528e697981ddd30459f7", "149fd8ad55885d3fe3549a37a0163243");
        this.f13161a = workDatabase_Impl;
    }

    @Override // androidx.room.AbstractC9505x
    public final void createAllTables(InterfaceC21050a connection) {
        C19981l.m26525g(connection, "connection");
        C1865a.m3094j("CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )", connection);
        C1865a.m3094j("CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)", connection);
        C1865a.m3094j("CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)", connection);
        C1865a.m3094j("CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT NOT NULL, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `last_enqueue_time` INTEGER NOT NULL DEFAULT -1, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `period_count` INTEGER NOT NULL DEFAULT 0, `generation` INTEGER NOT NULL DEFAULT 0, `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807, `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0, `stop_reason` INTEGER NOT NULL DEFAULT -256, `trace_tag` TEXT, `backoff_on_system_interruptions` INTEGER, `required_network_type` INTEGER NOT NULL, `required_network_request` BLOB NOT NULL DEFAULT x'', `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB NOT NULL, PRIMARY KEY(`id`))", connection);
        C1865a.m3094j("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)", connection);
        C1865a.m3094j("CREATE INDEX IF NOT EXISTS `index_WorkSpec_last_enqueue_time` ON `WorkSpec` (`last_enqueue_time`)", connection);
        C1865a.m3094j("CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )", connection);
        C1865a.m3094j("CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)", connection);
        C1865a.m3094j("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `generation` INTEGER NOT NULL DEFAULT 0, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`, `generation`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )", connection);
        C1865a.m3094j("CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )", connection);
        C1865a.m3094j("CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)", connection);
        C1865a.m3094j("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )", connection);
        C1865a.m3094j("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))", connection);
        C1865a.m3094j("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)", connection);
        C1865a.m3094j("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '08b926448d86528e697981ddd30459f7')", connection);
    }

    @Override // androidx.room.AbstractC9505x
    public final void dropAllTables(InterfaceC21050a connection) {
        C19981l.m26525g(connection, "connection");
        C1865a.m3094j("DROP TABLE IF EXISTS `Dependency`", connection);
        C1865a.m3094j("DROP TABLE IF EXISTS `WorkSpec`", connection);
        C1865a.m3094j("DROP TABLE IF EXISTS `WorkTag`", connection);
        C1865a.m3094j("DROP TABLE IF EXISTS `SystemIdInfo`", connection);
        C1865a.m3094j("DROP TABLE IF EXISTS `WorkName`", connection);
        C1865a.m3094j("DROP TABLE IF EXISTS `WorkProgress`", connection);
        C1865a.m3094j("DROP TABLE IF EXISTS `Preference`", connection);
    }

    @Override // androidx.room.AbstractC9505x
    public final void onCreate(InterfaceC21050a connection) {
        C19981l.m26525g(connection, "connection");
    }

    @Override // androidx.room.AbstractC9505x
    public final void onOpen(InterfaceC21050a connection) throws Exception {
        C19981l.m26525g(connection, "connection");
        C1865a.m3094j("PRAGMA foreign_keys = ON", connection);
        this.f13161a.internalInitInvalidationTracker(connection);
    }

    @Override // androidx.room.AbstractC9505x
    public final void onPostMigrate(InterfaceC21050a connection) {
        C19981l.m26525g(connection, "connection");
    }

    @Override // androidx.room.AbstractC9505x
    public final void onPreMigrate(InterfaceC21050a connection) throws Exception {
        C19981l.m26525g(connection, "connection");
        C23512a.m29827g(connection);
    }

    @Override // androidx.room.AbstractC9505x
    public final AbstractC9505x.a onValidateSchema(InterfaceC21050a connection) throws Exception {
        C19981l.m26525g(connection, "connection");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("work_spec_id", new C19311j.a(1, "work_spec_id", "TEXT", null, true, 1));
        linkedHashMap.put("prerequisite_id", new C19311j.a(2, "prerequisite_id", "TEXT", null, true, 1));
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(new C19311j.c("WorkSpec", "CASCADE", "CASCADE", C0354c.m568l("work_spec_id"), C0354c.m568l("id")));
        linkedHashSet.add(new C19311j.c("WorkSpec", "CASCADE", "CASCADE", C0354c.m568l("prerequisite_id"), C0354c.m568l("id")));
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        linkedHashSet2.add(new C19311j.d("index_Dependency_work_spec_id", false, C0354c.m568l("work_spec_id"), C0354c.m568l("ASC")));
        linkedHashSet2.add(new C19311j.d("index_Dependency_prerequisite_id", false, C0354c.m568l("prerequisite_id"), C0354c.m568l("ASC")));
        C19311j c19311j = new C19311j("Dependency", linkedHashMap, linkedHashSet, linkedHashSet2);
        C19311j c19311jM25641a = C19311j.b.m25641a("Dependency", connection);
        if (!c19311j.equals(c19311jM25641a)) {
            return new AbstractC9505x.a(false, "Dependency(androidx.work.impl.model.Dependency).\n Expected:\n" + c19311j + "\n Found:\n" + c19311jM25641a);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("id", new C19311j.a(1, "id", "TEXT", null, true, 1));
        linkedHashMap2.put("state", new C19311j.a(0, "state", "INTEGER", null, true, 1));
        linkedHashMap2.put("worker_class_name", new C19311j.a(0, "worker_class_name", "TEXT", null, true, 1));
        linkedHashMap2.put("input_merger_class_name", new C19311j.a(0, "input_merger_class_name", "TEXT", null, true, 1));
        linkedHashMap2.put("input", new C19311j.a(0, "input", "BLOB", null, true, 1));
        linkedHashMap2.put("output", new C19311j.a(0, "output", "BLOB", null, true, 1));
        linkedHashMap2.put("initial_delay", new C19311j.a(0, "initial_delay", "INTEGER", null, true, 1));
        linkedHashMap2.put("interval_duration", new C19311j.a(0, "interval_duration", "INTEGER", null, true, 1));
        linkedHashMap2.put("flex_duration", new C19311j.a(0, "flex_duration", "INTEGER", null, true, 1));
        linkedHashMap2.put("run_attempt_count", new C19311j.a(0, "run_attempt_count", "INTEGER", null, true, 1));
        linkedHashMap2.put("backoff_policy", new C19311j.a(0, "backoff_policy", "INTEGER", null, true, 1));
        linkedHashMap2.put("backoff_delay_duration", new C19311j.a(0, "backoff_delay_duration", "INTEGER", null, true, 1));
        linkedHashMap2.put("last_enqueue_time", new C19311j.a(0, "last_enqueue_time", "INTEGER", "-1", true, 1));
        linkedHashMap2.put("minimum_retention_duration", new C19311j.a(0, "minimum_retention_duration", "INTEGER", null, true, 1));
        linkedHashMap2.put("schedule_requested_at", new C19311j.a(0, "schedule_requested_at", "INTEGER", null, true, 1));
        linkedHashMap2.put("run_in_foreground", new C19311j.a(0, "run_in_foreground", "INTEGER", null, true, 1));
        linkedHashMap2.put("out_of_quota_policy", new C19311j.a(0, "out_of_quota_policy", "INTEGER", null, true, 1));
        linkedHashMap2.put("period_count", new C19311j.a(0, "period_count", "INTEGER", "0", true, 1));
        linkedHashMap2.put("generation", new C19311j.a(0, "generation", "INTEGER", "0", true, 1));
        linkedHashMap2.put("next_schedule_time_override", new C19311j.a(0, "next_schedule_time_override", "INTEGER", "9223372036854775807", true, 1));
        linkedHashMap2.put("next_schedule_time_override_generation", new C19311j.a(0, "next_schedule_time_override_generation", "INTEGER", "0", true, 1));
        linkedHashMap2.put(DownloadService.KEY_STOP_REASON, new C19311j.a(0, DownloadService.KEY_STOP_REASON, "INTEGER", "-256", true, 1));
        linkedHashMap2.put("trace_tag", new C19311j.a(0, "trace_tag", "TEXT", null, false, 1));
        linkedHashMap2.put("backoff_on_system_interruptions", new C19311j.a(0, "backoff_on_system_interruptions", "INTEGER", null, false, 1));
        linkedHashMap2.put("required_network_type", new C19311j.a(0, "required_network_type", "INTEGER", null, true, 1));
        linkedHashMap2.put("required_network_request", new C19311j.a(0, "required_network_request", "BLOB", "x''", true, 1));
        linkedHashMap2.put("requires_charging", new C19311j.a(0, "requires_charging", "INTEGER", null, true, 1));
        linkedHashMap2.put("requires_device_idle", new C19311j.a(0, "requires_device_idle", "INTEGER", null, true, 1));
        linkedHashMap2.put("requires_battery_not_low", new C19311j.a(0, "requires_battery_not_low", "INTEGER", null, true, 1));
        linkedHashMap2.put("requires_storage_not_low", new C19311j.a(0, "requires_storage_not_low", "INTEGER", null, true, 1));
        linkedHashMap2.put("trigger_content_update_delay", new C19311j.a(0, "trigger_content_update_delay", "INTEGER", null, true, 1));
        linkedHashMap2.put("trigger_max_content_delay", new C19311j.a(0, "trigger_max_content_delay", "INTEGER", null, true, 1));
        linkedHashMap2.put("content_uri_triggers", new C19311j.a(0, "content_uri_triggers", "BLOB", null, true, 1));
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        LinkedHashSet linkedHashSet4 = new LinkedHashSet();
        linkedHashSet4.add(new C19311j.d("index_WorkSpec_schedule_requested_at", false, C0354c.m568l("schedule_requested_at"), C0354c.m568l("ASC")));
        linkedHashSet4.add(new C19311j.d("index_WorkSpec_last_enqueue_time", false, C0354c.m568l("last_enqueue_time"), C0354c.m568l("ASC")));
        C19311j c19311j2 = new C19311j("WorkSpec", linkedHashMap2, linkedHashSet3, linkedHashSet4);
        C19311j c19311jM25641a2 = C19311j.b.m25641a("WorkSpec", connection);
        if (!c19311j2.equals(c19311jM25641a2)) {
            return new AbstractC9505x.a(false, "WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n" + c19311j2 + "\n Found:\n" + c19311jM25641a2);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap3.put("tag", new C19311j.a(1, "tag", "TEXT", null, true, 1));
        linkedHashMap3.put("work_spec_id", new C19311j.a(2, "work_spec_id", "TEXT", null, true, 1));
        LinkedHashSet linkedHashSet5 = new LinkedHashSet();
        linkedHashSet5.add(new C19311j.c("WorkSpec", "CASCADE", "CASCADE", C0354c.m568l("work_spec_id"), C0354c.m568l("id")));
        LinkedHashSet linkedHashSet6 = new LinkedHashSet();
        linkedHashSet6.add(new C19311j.d("index_WorkTag_work_spec_id", false, C0354c.m568l("work_spec_id"), C0354c.m568l("ASC")));
        C19311j c19311j3 = new C19311j("WorkTag", linkedHashMap3, linkedHashSet5, linkedHashSet6);
        C19311j c19311jM25641a3 = C19311j.b.m25641a("WorkTag", connection);
        if (!c19311j3.equals(c19311jM25641a3)) {
            return new AbstractC9505x.a(false, "WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n" + c19311j3 + "\n Found:\n" + c19311jM25641a3);
        }
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        linkedHashMap4.put("work_spec_id", new C19311j.a(1, "work_spec_id", "TEXT", null, true, 1));
        linkedHashMap4.put("generation", new C19311j.a(2, "generation", "INTEGER", "0", true, 1));
        linkedHashMap4.put("system_id", new C19311j.a(0, "system_id", "INTEGER", null, true, 1));
        LinkedHashSet linkedHashSet7 = new LinkedHashSet();
        linkedHashSet7.add(new C19311j.c("WorkSpec", "CASCADE", "CASCADE", C0354c.m568l("work_spec_id"), C0354c.m568l("id")));
        C19311j c19311j4 = new C19311j("SystemIdInfo", linkedHashMap4, linkedHashSet7, new LinkedHashSet());
        C19311j c19311jM25641a4 = C19311j.b.m25641a("SystemIdInfo", connection);
        if (!c19311j4.equals(c19311jM25641a4)) {
            return new AbstractC9505x.a(false, "SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n" + c19311j4 + "\n Found:\n" + c19311jM25641a4);
        }
        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
        linkedHashMap5.put("name", new C19311j.a(1, "name", "TEXT", null, true, 1));
        linkedHashMap5.put("work_spec_id", new C19311j.a(2, "work_spec_id", "TEXT", null, true, 1));
        LinkedHashSet linkedHashSet8 = new LinkedHashSet();
        linkedHashSet8.add(new C19311j.c("WorkSpec", "CASCADE", "CASCADE", C0354c.m568l("work_spec_id"), C0354c.m568l("id")));
        LinkedHashSet linkedHashSet9 = new LinkedHashSet();
        linkedHashSet9.add(new C19311j.d("index_WorkName_work_spec_id", false, C0354c.m568l("work_spec_id"), C0354c.m568l("ASC")));
        C19311j c19311j5 = new C19311j("WorkName", linkedHashMap5, linkedHashSet8, linkedHashSet9);
        C19311j c19311jM25641a5 = C19311j.b.m25641a("WorkName", connection);
        if (!c19311j5.equals(c19311jM25641a5)) {
            return new AbstractC9505x.a(false, "WorkName(androidx.work.impl.model.WorkName).\n Expected:\n" + c19311j5 + "\n Found:\n" + c19311jM25641a5);
        }
        LinkedHashMap linkedHashMap6 = new LinkedHashMap();
        linkedHashMap6.put("work_spec_id", new C19311j.a(1, "work_spec_id", "TEXT", null, true, 1));
        linkedHashMap6.put("progress", new C19311j.a(0, "progress", "BLOB", null, true, 1));
        LinkedHashSet linkedHashSet10 = new LinkedHashSet();
        linkedHashSet10.add(new C19311j.c("WorkSpec", "CASCADE", "CASCADE", C0354c.m568l("work_spec_id"), C0354c.m568l("id")));
        C19311j c19311j6 = new C19311j("WorkProgress", linkedHashMap6, linkedHashSet10, new LinkedHashSet());
        C19311j c19311jM25641a6 = C19311j.b.m25641a("WorkProgress", connection);
        if (!c19311j6.equals(c19311jM25641a6)) {
            return new AbstractC9505x.a(false, "WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n" + c19311j6 + "\n Found:\n" + c19311jM25641a6);
        }
        LinkedHashMap linkedHashMap7 = new LinkedHashMap();
        linkedHashMap7.put("key", new C19311j.a(1, "key", "TEXT", null, true, 1));
        linkedHashMap7.put("long_value", new C19311j.a(0, "long_value", "INTEGER", null, false, 1));
        C19311j c19311j7 = new C19311j("Preference", linkedHashMap7, new LinkedHashSet(), new LinkedHashSet());
        C19311j c19311jM25641a7 = C19311j.b.m25641a("Preference", connection);
        if (c19311j7.equals(c19311jM25641a7)) {
            return new AbstractC9505x.a(true, null);
        }
        return new AbstractC9505x.a(false, "Preference(androidx.work.impl.model.Preference).\n Expected:\n" + c19311j7 + "\n Found:\n" + c19311jM25641a7);
    }
}
