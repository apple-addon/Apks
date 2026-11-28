package p095e5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f57120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.nio.channels.FileChannel f57121b;

    public c(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "filename"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            java.lang.String r0 = ".lck"
            java.lang.String r2 = r2.concat(r0)
            r1.f57120a = r2
            return
    }

    public final void a() {
            r4 = this;
            java.lang.String r0 = r4.f57120a
            java.nio.channels.FileChannel r1 = r4.f57121b
            if (r1 == 0) goto L7
            goto L28
        L7:
            java.io.File r1 = new java.io.File     // Catch: java.lang.Throwable -> L16
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L16
            java.io.File r2 = r1.getParentFile()     // Catch: java.lang.Throwable -> L16
            if (r2 == 0) goto L18
            r2.mkdirs()     // Catch: java.lang.Throwable -> L16
            goto L18
        L16:
            r1 = move-exception
            goto L29
        L18:
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L16
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L16
            java.nio.channels.FileChannel r1 = r2.getChannel()     // Catch: java.lang.Throwable -> L16
            r4.f57121b = r1     // Catch: java.lang.Throwable -> L16
            if (r1 == 0) goto L28
            r1.lock()     // Catch: java.lang.Throwable -> L16
        L28:
            return
        L29:
            java.nio.channels.FileChannel r2 = r4.f57121b
            if (r2 == 0) goto L30
            r2.close()
        L30:
            r2 = 0
            r4.f57121b = r2
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r2 = "Unable to lock file: '"
            java.lang.String r3 = "'."
            java.lang.String r0 = F9.j.c(r2, r0, r3)
            r4.<init>(r0, r1)
            throw r4
    }
}
