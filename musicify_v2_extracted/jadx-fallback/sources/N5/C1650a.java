package N5;

/* JADX INFO: renamed from: N5.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1650a extends androidx.room.w.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4.f f13019a;

    public C1650a(C4.f r2) {
            r1 = this;
            java.lang.String r0 = "clock"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f13019a = r2
            return
    }

    @Override // androidx.room.w.b
    public final void a(p316p5.b r6) {
            r5 = this;
            java.lang.String r0 = "db"
            kotlin.jvm.internal.l.g(r6, r0)
            r6.D()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L31
            java.lang.String r1 = "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (last_enqueue_time + minimum_retention_duration) < "
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L31
            C4.f r5 = r5.f13019a     // Catch: java.lang.Throwable -> L31
            r5.getClass()     // Catch: java.lang.Throwable -> L31
            long r1 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L31
            long r3 = N5.D.f12985a     // Catch: java.lang.Throwable -> L31
            long r1 = r1 - r3
            r0.append(r1)     // Catch: java.lang.Throwable -> L31
            java.lang.String r5 = " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))"
            r0.append(r5)     // Catch: java.lang.Throwable -> L31
            java.lang.String r5 = r0.toString()     // Catch: java.lang.Throwable -> L31
            r6.F(r5)     // Catch: java.lang.Throwable -> L31
            r6.K()     // Catch: java.lang.Throwable -> L31
            r6.Q()
            return
        L31:
            r5 = move-exception
            r6.Q()
            throw r5
    }
}
