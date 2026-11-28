package N5;

/* JADX INFO: renamed from: N5.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1652c extends p157h5.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C1652c f13023c = new C1652c(11, 12);

    @Override // p157h5.a
    public final void b(p316p5.b db2) {
        kotlin.jvm.internal.l.g(db2, "db");
        db2.F("ALTER TABLE workspec ADD COLUMN `out_of_quota_policy` INTEGER NOT NULL DEFAULT 0");
    }
}
