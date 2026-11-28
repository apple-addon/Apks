package p369rj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d {
    public d() {
            r0 = this;
            r0.<init>()
            return
    }

    public static java.io.InputStream a(java.lang.String r1) {
            java.lang.String r0 = "path"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.Class<rj.d> r0 = p369rj.d.class
            java.lang.ClassLoader r0 = r0.getClassLoader()
            if (r0 != 0) goto L12
            java.io.InputStream r1 = java.lang.ClassLoader.getSystemResourceAsStream(r1)
            return r1
        L12:
            java.net.URL r1 = r0.getResource(r1)
            if (r1 != 0) goto L1a
            r1 = 0
            return r1
        L1a:
            java.net.URLConnection r1 = r1.openConnection()
            r0 = 0
            r1.setUseCaches(r0)
            java.io.InputStream r1 = r1.getInputStream()
            return r1
    }
}
