package N5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J extends p157h5.a {
    @Override // p157h5.a
    public final void a(p295o5.a r1) {
            r0 = this;
            java.lang.String r0 = "connection"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "ALTER TABLE `WorkSpec` ADD COLUMN `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807"
            H1.a.j(r0, r1)
            java.lang.String r0 = "ALTER TABLE `WorkSpec` ADD COLUMN `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0"
            H1.a.j(r0, r1)
            return
    }
}
