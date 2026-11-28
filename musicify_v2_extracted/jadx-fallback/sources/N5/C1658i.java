package N5;

/* JADX INFO: renamed from: N5.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1658i extends p157h5.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final N5.C1658i f13048c = null;

    static {
            N5.i r0 = new N5.i
            r1 = 4
            r2 = 5
            r0.<init>(r1, r2)
            N5.C1658i.f13048c = r0
            return
    }

    @Override // p157h5.a
    public final void b(p316p5.b r1) {
            r0 = this;
            java.lang.String r0 = "db"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "ALTER TABLE workspec ADD COLUMN `trigger_content_update_delay` INTEGER NOT NULL DEFAULT -1"
            r1.F(r0)
            java.lang.String r0 = "ALTER TABLE workspec ADD COLUMN `trigger_max_content_delay` INTEGER NOT NULL DEFAULT -1"
            r1.F(r0)
            return
    }
}
