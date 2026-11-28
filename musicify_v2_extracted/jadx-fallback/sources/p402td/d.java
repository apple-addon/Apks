package p402td;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements java.io.Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.lang.Class<?> f76244a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p402td.a f76245b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p402td.d f76246c = null;
    private static final long serialVersionUID = 1;

    static {
            r0 = 0
            java.lang.Class<org.w3c.dom.Node> r1 = org.w3c.dom.Node.class
            goto L16
        L4:
            java.lang.Class<td.d> r1 = p402td.d.class
            java.lang.String r1 = r1.getName()
            java.util.logging.Logger r1 = java.util.logging.Logger.getLogger(r1)
            java.util.logging.Level r2 = java.util.logging.Level.INFO
            java.lang.String r3 = "Could not load DOM `Node` and/or `Document` classes: no DOM support"
            r1.log(r2, r3)
            r1 = r0
        L16:
            p402td.d.f76244a = r1
            td.a r0 = p402td.a.f76243a     // Catch: java.lang.Throwable -> L1a
        L1a:
            p402td.d.f76245b = r0
            td.d r0 = new td.d
            r0.<init>()
            p402td.d.f76246c = r0
            return
    }

    public d() {
            r0 = this;
            r0.<init>()
            return
    }
}
