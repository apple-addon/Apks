package p279N5;

import kotlin.jvm.internal.C19981l;
import p666h5.AbstractC18874a;
import p812p5.InterfaceC21518b;

/* JADX INFO: renamed from: N5.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3883g extends AbstractC18874a {

    /* JADX INFO: renamed from: c */
    public static final C3883g f13204c = new C3883g(1, 2);

    @Override // p666h5.AbstractC18874a
    /* JADX INFO: renamed from: b */
    public final void mo5969b(InterfaceC21518b db2) {
        C19981l.m26525g(db2, "db");
        db2.mo28212F("\n    CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `system_id`\n    INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`)\n    REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )\n    ");
        db2.mo28212F("\n    INSERT INTO SystemIdInfo(work_spec_id, system_id)\n    SELECT work_spec_id, alarm_id AS system_id FROM alarmInfo\n    ");
        db2.mo28212F("DROP TABLE IF EXISTS alarmInfo");
        db2.mo28212F("\n                INSERT OR IGNORE INTO worktag(tag, work_spec_id)\n                SELECT worker_class_name AS tag, id AS work_spec_id FROM workspec\n                ");
    }
}
