package p402td;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p402td.a f76243a = null;

    static {
            java.lang.Class<td.b> r0 = p402td.b.class
            r1 = 0
            java.lang.Object r0 = Bd.g.e(r0, r1)     // Catch: java.lang.Throwable -> La
            td.a r0 = (p402td.a) r0     // Catch: java.lang.Throwable -> La
            goto L1a
        La:
            java.lang.Class<td.a> r0 = p402td.a.class
            java.lang.String r0 = r0.getName()
            java.util.logging.Logger r0 = java.util.logging.Logger.getLogger(r0)
            java.lang.String r1 = "Unable to load JDK7 types (annotations, java.nio.file.Path): no Java7 support added"
            r0.warning(r1)
            r0 = 0
        L1a:
            p402td.a.f76243a = r0
            return
    }

    public a() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract p303od.r a(p422ud.k r1);

    public abstract java.lang.Boolean b(p422ud.g r1);

    public abstract p402td.c c(java.lang.Class r1);

    public abstract java.lang.Boolean d(p082de.AbstractC4927f r1);
}
