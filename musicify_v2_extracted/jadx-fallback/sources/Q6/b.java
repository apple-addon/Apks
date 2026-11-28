package Q6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements java.io.FileFilter {
    @Override // java.io.FileFilter
    public final boolean accept(java.io.File r2) {
            r1 = this;
            java.lang.String r1 = "file"
            kotlin.jvm.internal.l.g(r2, r1)
            boolean r1 = r2.isFile()
            r0 = 0
            if (r1 == 0) goto L1a
            java.lang.String r1 = r2.getName()
            kotlin.jvm.internal.l.d(r1)
            java.lang.String r2 = ".daap"
            boolean r1 = Gj.w.x(r1, r2, r0)
            return r1
        L1a:
            boolean r1 = r2.isDirectory()
            if (r1 == 0) goto L30
            java.lang.String r1 = r2.getName()
            java.lang.String r2 = "getName(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            java.lang.String r2 = "CloudDaap_"
            boolean r1 = Gj.A.F(r1, r2, r0)
            return r1
        L30:
            return r0
    }
}
