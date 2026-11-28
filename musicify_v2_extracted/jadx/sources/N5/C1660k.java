package N5;

/* JADX INFO: renamed from: N5.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1660k extends p157h5.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C1660k f13074c = new C1660k(7, 8);

    @Override // p157h5.a
    public final void b(p316p5.b db2) {
        kotlin.jvm.internal.l.g(db2, "db");
        db2.F("\n    CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `workspec`(`period_start_time`)\n    ");
    }
}
