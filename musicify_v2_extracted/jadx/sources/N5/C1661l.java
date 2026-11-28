package N5;

/* JADX INFO: renamed from: N5.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1661l extends p157h5.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C1661l f13077c = new C1661l(8, 9);

    @Override // p157h5.a
    public final void b(p316p5.b db2) {
        kotlin.jvm.internal.l.g(db2, "db");
        db2.F("ALTER TABLE workspec ADD COLUMN `run_in_foreground` INTEGER NOT NULL DEFAULT 0");
    }
}
