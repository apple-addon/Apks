package p279N5;

import kotlin.jvm.internal.C19981l;
import p666h5.AbstractC18874a;
import p812p5.InterfaceC21518b;

/* JADX INFO: renamed from: N5.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3879e extends AbstractC18874a {

    /* JADX INFO: renamed from: c */
    public static final C3879e f13191c = new C3879e(15, 16);

    @Override // p666h5.AbstractC18874a
    /* JADX INFO: renamed from: b */
    public final void mo5969b(InterfaceC21518b db2) {
        C19981l.m26525g(db2, "db");
        db2.mo28212F("DELETE FROM SystemIdInfo WHERE work_spec_id IN (SELECT work_spec_id FROM SystemIdInfo LEFT JOIN WorkSpec ON work_spec_id = id WHERE WorkSpec.id IS NULL)");
        db2.mo28212F("ALTER TABLE `WorkSpec` ADD COLUMN `generation` INTEGER NOT NULL DEFAULT 0");
        db2.mo28212F("CREATE TABLE IF NOT EXISTS `_new_SystemIdInfo` (\n            `work_spec_id` TEXT NOT NULL, \n            `generation` INTEGER NOT NULL DEFAULT 0, \n            `system_id` INTEGER NOT NULL, \n            PRIMARY KEY(`work_spec_id`, `generation`), \n            FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) \n                ON UPDATE CASCADE ON DELETE CASCADE )");
        db2.mo28212F("INSERT INTO `_new_SystemIdInfo` (`work_spec_id`,`system_id`) SELECT `work_spec_id`,`system_id` FROM `SystemIdInfo`");
        db2.mo28212F("DROP TABLE `SystemIdInfo`");
        db2.mo28212F("ALTER TABLE `_new_SystemIdInfo` RENAME TO `SystemIdInfo`");
    }
}
