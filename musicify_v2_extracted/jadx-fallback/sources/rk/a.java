package rk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final rk.a f75151a = null;

    static {
            rk.a r0 = new rk.a
            r0.<init>()
            rk.a.f75151a = r0
            return
    }

    public final void a(java.io.File r2) throws java.io.IOException {
            r1 = this;
            java.lang.String r1 = "file"
            kotlin.jvm.internal.l.g(r2, r1)
            boolean r1 = r2.delete()
            if (r1 != 0) goto L1e
            boolean r1 = r2.exists()
            if (r1 != 0) goto L12
            goto L1e
        L12:
            java.io.IOException r1 = new java.io.IOException
            java.lang.String r0 = "failed to delete "
            java.lang.String r2 = J3.G.b(r2, r0)
            r1.<init>(r2)
            throw r1
        L1e:
            return
    }

    public final void b(java.io.File r5) throws java.io.IOException {
            r4 = this;
            java.io.File[] r0 = r5.listFiles()
            if (r0 == 0) goto L2b
            int r5 = r0.length
            r1 = 0
        L8:
            if (r1 >= r5) goto L2a
            r2 = r0[r1]
            boolean r3 = r2.isDirectory()
            if (r3 == 0) goto L15
            r4.b(r2)
        L15:
            boolean r3 = r2.delete()
            if (r3 == 0) goto L1e
            int r1 = r1 + 1
            goto L8
        L1e:
            java.io.IOException r4 = new java.io.IOException
            java.lang.String r5 = "failed to delete "
            java.lang.String r5 = J3.G.b(r2, r5)
            r4.<init>(r5)
            throw r4
        L2a:
            return
        L2b:
            java.io.IOException r4 = new java.io.IOException
            java.lang.String r0 = "not a readable directory: "
            java.lang.String r5 = J3.G.b(r5, r0)
            r4.<init>(r5)
            throw r4
    }

    public final boolean c(java.io.File r1) {
            r0 = this;
            java.lang.String r0 = "file"
            kotlin.jvm.internal.l.g(r1, r0)
            boolean r0 = r1.exists()
            return r0
    }

    public final void d(java.io.File r3, java.io.File r4) throws java.io.IOException {
            r2 = this;
            java.lang.String r0 = "from"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "to"
            kotlin.jvm.internal.l.g(r4, r0)
            r2.a(r4)
            boolean r2 = r3.renameTo(r4)
            if (r2 == 0) goto L14
            return
        L14:
            java.io.IOException r2 = new java.io.IOException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "failed to rename "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = " to "
            r0.append(r3)
            r0.append(r4)
            java.lang.String r3 = r0.toString()
            r2.<init>(r3)
            throw r2
    }

    public final wk.y e(java.io.File r4) throws java.io.FileNotFoundException {
            r3 = this;
            java.lang.String r3 = "file"
            kotlin.jvm.internal.l.g(r4, r3)
            r3 = 0
            java.util.logging.Logger r0 = wk.w.f82450a     // Catch: java.io.FileNotFoundException -> L18
            java.io.FileOutputStream r0 = new java.io.FileOutputStream     // Catch: java.io.FileNotFoundException -> L18
            r0.<init>(r4, r3)     // Catch: java.io.FileNotFoundException -> L18
            wk.y r1 = new wk.y     // Catch: java.io.FileNotFoundException -> L18
            wk.J r2 = new wk.J     // Catch: java.io.FileNotFoundException -> L18
            r2.<init>()     // Catch: java.io.FileNotFoundException -> L18
            r1.<init>(r0, r2)     // Catch: java.io.FileNotFoundException -> L18
            return r1
        L18:
            java.io.File r0 = r4.getParentFile()
            r0.mkdirs()
            java.util.logging.Logger r0 = wk.w.f82450a
            java.io.FileOutputStream r0 = new java.io.FileOutputStream
            r0.<init>(r4, r3)
            wk.y r3 = new wk.y
            wk.J r4 = new wk.J
            r4.<init>()
            r3.<init>(r0, r4)
            return r3
    }

    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = "FileSystem.SYSTEM"
            return r0
    }
}
