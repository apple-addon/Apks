package K2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class N extends kotlin.jvm.internal.n implements p308oi.l<java.io.File, K2.Y> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final K2.N f9937a = null;

    static {
            K2.N r0 = new K2.N
            r1 = 1
            r0.<init>(r1)
            K2.N.f9937a = r0
            return
    }

    @Override // p308oi.l
    public final K2.Y invoke(java.io.File r1) {
            r0 = this;
            java.io.File r1 = (java.io.File) r1
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r1, r0)
            java.io.File r0 = r1.getCanonicalFile()
            java.lang.String r0 = r0.getAbsolutePath()
            java.lang.String r1 = "file.canonicalFile.absolutePath"
            kotlin.jvm.internal.l.f(r0, r1)
            K2.j0 r1 = new K2.j0
            r1.<init>(r0)
            return r1
    }
}
