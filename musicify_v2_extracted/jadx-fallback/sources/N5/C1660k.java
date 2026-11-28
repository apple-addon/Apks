package N5;

/* JADX INFO: renamed from: N5.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1660k extends p157h5.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final N5.C1660k f13074c = null;

    static {
            N5.k r0 = new N5.k
            r1 = 7
            r2 = 8
            r0.<init>(r1, r2)
            N5.C1660k.f13074c = r0
            return
    }

    @Override // p157h5.a
    public final void b(p316p5.b r1) {
            r0 = this;
            java.lang.String r0 = "db"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "\n    CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `workspec`(`period_start_time`)\n    "
            r1.F(r0)
            return
    }
}
