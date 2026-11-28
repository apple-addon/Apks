package N5;

/* JADX INFO: renamed from: N5.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1652c extends p157h5.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final N5.C1652c f13023c = null;

    static {
            N5.c r0 = new N5.c
            r1 = 11
            r2 = 12
            r0.<init>(r1, r2)
            N5.C1652c.f13023c = r0
            return
    }

    @Override // p157h5.a
    public final void b(p316p5.b r1) {
            r0 = this;
            java.lang.String r0 = "db"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "ALTER TABLE workspec ADD COLUMN `out_of_quota_policy` INTEGER NOT NULL DEFAULT 0"
            r1.F(r0)
            return
    }
}
