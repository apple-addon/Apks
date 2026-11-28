package Bi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Bi.a f1447a = null;

    static {
            Bi.a r0 = new Bi.a
            r0.<init>()
            Bi.a.f1447a = r0
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r1 = this;
            Bi.b$a r1 = Bi.b.a.f1449a
            java.lang.Class<Bi.b> r1 = Bi.b.class
            java.lang.ClassLoader r0 = r1.getClassLoader()
            java.util.ServiceLoader r1 = java.util.ServiceLoader.load(r1, r0)
            kotlin.jvm.internal.l.d(r1)
            java.lang.Object r1 = p042bi.v.c0(r1)
            Bi.b r1 = (Bi.b) r1
            if (r1 == 0) goto L18
            return r1
        L18:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "No BuiltInsLoader implementation was found. Please ensure that the META-INF/services/ is not stripped from your application and that the Java virtual machine is not running under a security manager"
            r1.<init>(r0)
            throw r1
    }
}
