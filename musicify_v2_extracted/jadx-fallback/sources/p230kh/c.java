package p230kh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.nio.charset.Charset f62946a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.nio.charset.Charset f62947b = null;

    static {
            java.lang.String r0 = "US-ASCII"
            java.nio.charset.Charset r0 = java.nio.charset.Charset.forName(r0)
            p230kh.c.f62946a = r0
            java.lang.String r0 = "UTF-8"
            java.nio.charset.Charset r0 = java.nio.charset.Charset.forName(r0)
            p230kh.c.f62947b = r0
            return
    }

    public static void a(java.io.Closeable r0) {
            if (r0 == 0) goto L8
            r0.close()     // Catch: java.lang.RuntimeException -> L6 java.lang.Exception -> L8
            return
        L6:
            r0 = move-exception
            throw r0
        L8:
            return
    }

    public static void b(java.io.File r4) throws java.io.IOException {
            java.io.File[] r0 = r4.listFiles()
            if (r0 == 0) goto L2b
            int r4 = r0.length
            r1 = 0
        L8:
            if (r1 >= r4) goto L2a
            r2 = r0[r1]
            boolean r3 = r2.isDirectory()
            if (r3 == 0) goto L15
            b(r2)
        L15:
            boolean r3 = r2.delete()
            if (r3 == 0) goto L1e
            int r1 = r1 + 1
            goto L8
        L1e:
            java.io.IOException r4 = new java.io.IOException
            java.lang.String r0 = "failed to delete file: "
            java.lang.String r0 = J3.G.b(r2, r0)
            r4.<init>(r0)
            throw r4
        L2a:
            return
        L2b:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "not a readable directory: "
            java.lang.String r4 = J3.G.b(r4, r1)
            r0.<init>(r4)
            throw r0
    }
}
