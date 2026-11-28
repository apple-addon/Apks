package N5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M extends p157h5.a {
    @Override // p157h5.a
    public final void a(p295o5.a connection) {
        kotlin.jvm.internal.l.g(connection, "connection");
        H1.a.j("ALTER TABLE `WorkSpec` ADD COLUMN `required_network_request` BLOB NOT NULL DEFAULT x''", connection);
    }
}
