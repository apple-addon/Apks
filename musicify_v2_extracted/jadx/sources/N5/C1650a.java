package N5;

/* JADX INFO: renamed from: N5.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1650a extends androidx.room.w.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4.f f13019a;

    public C1650a(C4.f clock) {
        kotlin.jvm.internal.l.g(clock, "clock");
        this.f13019a = clock;
    }

    @Override // androidx.room.w.b
    public final void a(p316p5.b db2) {
        kotlin.jvm.internal.l.g(db2, "db");
        db2.D();
        try {
            StringBuilder sb2 = new StringBuilder("DELETE FROM workspec WHERE state IN (2, 3, 5) AND (last_enqueue_time + minimum_retention_duration) < ");
            this.f13019a.getClass();
            sb2.append(System.currentTimeMillis() - D.f12985a);
            sb2.append(" AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))");
            db2.F(sb2.toString());
            db2.K();
        } finally {
            db2.Q();
        }
    }
}
