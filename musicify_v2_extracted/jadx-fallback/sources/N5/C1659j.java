package N5;

/* JADX INFO: renamed from: N5.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1659j extends p157h5.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final N5.C1659j f13050c = null;

    static {
            N5.j r0 = new N5.j
            r1 = 6
            r2 = 7
            r0.<init>(r1, r2)
            N5.C1659j.f13050c = r0
            return
    }

    @Override // p157h5.a
    public final void b(p316p5.b r1) {
            r0 = this;
            java.lang.String r0 = "db"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "\n    CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress`\n    BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`)\n    REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )\n    "
            r1.F(r0)
            return
    }
}
