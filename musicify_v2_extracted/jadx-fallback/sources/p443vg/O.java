package p443vg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class O {
    public static void a(java.io.InputStream r4, java.io.File r5) throws java.io.IOException {
            r0 = 8192(0x2000, float:1.148E-41)
            byte[] r0 = new byte[r0]
            r1 = 0
            java.util.zip.GZIPOutputStream r2 = new java.util.zip.GZIPOutputStream     // Catch: java.lang.Throwable -> L24
            java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L24
            r3.<init>(r5)     // Catch: java.lang.Throwable -> L24
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L24
        Lf:
            int r5 = r4.read(r0)     // Catch: java.lang.Throwable -> L1a
            if (r5 <= 0) goto L1d
            r1 = 0
            r2.write(r0, r1, r5)     // Catch: java.lang.Throwable -> L1a
            goto Lf
        L1a:
            r4 = move-exception
            r1 = r2
            goto L25
        L1d:
            r2.finish()     // Catch: java.lang.Throwable -> L1a
            p443vg.C6353h.c(r2)
            return
        L24:
            r4 = move-exception
        L25:
            p443vg.C6353h.c(r1)
            throw r4
    }
}
