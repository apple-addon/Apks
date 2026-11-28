package N5;

/* JADX INFO: renamed from: N5.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1653d extends p157h5.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final N5.C1653d f13025c = null;

    static {
            N5.d r0 = new N5.d
            r1 = 12
            r2 = 13
            r0.<init>(r1, r2)
            N5.C1653d.f13025c = r0
            return
    }

    @Override // p157h5.a
    public final void b(p316p5.b r1) {
            r0 = this;
            java.lang.String r0 = "db"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "UPDATE workspec SET required_network_type = 0 WHERE required_network_type IS NULL "
            r1.F(r0)
            java.lang.String r0 = "UPDATE workspec SET content_uri_triggers = x'' WHERE content_uri_triggers is NULL"
            r1.F(r0)
            return
    }
}
