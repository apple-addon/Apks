package Fc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.nio.charset.Charset f4372a = null;

    static {
            java.lang.String r0 = "US-ASCII"
            java.nio.charset.Charset r0 = java.nio.charset.Charset.forName(r0)
            Fc.c.f4372a = r0
            java.lang.String r0 = "UTF-8"
            java.nio.charset.Charset.forName(r0)
            return
    }

    public static void a(java.io.File r4) throws java.io.IOException {
            java.io.File[] r0 = r4.listFiles()
            if (r0 == 0) goto L2b
            int r4 = r0.length
            r1 = 0
        L8:
            if (r1 >= r4) goto L2a
            r2 = r0[r1]
            boolean r3 = r2.isDirectory()
            if (r3 == 0) goto L15
            a(r2)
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
