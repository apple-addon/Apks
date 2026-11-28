package N5;

/* JADX INFO: renamed from: N5.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1654e extends p157h5.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final N5.C1654e f13027c = null;

    static {
            N5.e r0 = new N5.e
            r1 = 15
            r2 = 16
            r0.<init>(r1, r2)
            N5.C1654e.f13027c = r0
            return
    }

    @Override // p157h5.a
    public final void b(p316p5.b r1) {
            r0 = this;
            java.lang.String r0 = "db"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "DELETE FROM SystemIdInfo WHERE work_spec_id IN (SELECT work_spec_id FROM SystemIdInfo LEFT JOIN WorkSpec ON work_spec_id = id WHERE WorkSpec.id IS NULL)"
            r1.F(r0)
            java.lang.String r0 = "ALTER TABLE `WorkSpec` ADD COLUMN `generation` INTEGER NOT NULL DEFAULT 0"
            r1.F(r0)
            java.lang.String r0 = "CREATE TABLE IF NOT EXISTS `_new_SystemIdInfo` (\n            `work_spec_id` TEXT NOT NULL, \n            `generation` INTEGER NOT NULL DEFAULT 0, \n            `system_id` INTEGER NOT NULL, \n            PRIMARY KEY(`work_spec_id`, `generation`), \n            FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) \n                ON UPDATE CASCADE ON DELETE CASCADE )"
            r1.F(r0)
            java.lang.String r0 = "INSERT INTO `_new_SystemIdInfo` (`work_spec_id`,`system_id`) SELECT `work_spec_id`,`system_id` FROM `SystemIdInfo`"
            r1.F(r0)
            java.lang.String r0 = "DROP TABLE `SystemIdInfo`"
            r1.F(r0)
            java.lang.String r0 = "ALTER TABLE `_new_SystemIdInfo` RENAME TO `SystemIdInfo`"
            r1.F(r0)
            return
    }
}
