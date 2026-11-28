package N5;

/* JADX INFO: renamed from: N5.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1653d extends p157h5.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C1653d f13025c = new C1653d(12, 13);

    @Override // p157h5.a
    public final void b(p316p5.b db2) {
        kotlin.jvm.internal.l.g(db2, "db");
        db2.F("UPDATE workspec SET required_network_type = 0 WHERE required_network_type IS NULL ");
        db2.F("UPDATE workspec SET content_uri_triggers = x'' WHERE content_uri_triggers is NULL");
    }
}
