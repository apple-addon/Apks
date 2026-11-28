package Re;

/* JADX INFO: renamed from: Re.w2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1998w2 extends Re.AbstractC2002x1 {
    public static byte[] m(java.net.HttpURLConnection r4) {
            r0 = 0
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L19
            r1.<init>()     // Catch: java.lang.Throwable -> L19
            java.io.InputStream r0 = r4.getInputStream()     // Catch: java.lang.Throwable -> L19
            r4 = 1024(0x400, float:1.435E-42)
            byte[] r4 = new byte[r4]     // Catch: java.lang.Throwable -> L19
        Le:
            int r2 = r0.read(r4)     // Catch: java.lang.Throwable -> L19
            if (r2 <= 0) goto L1b
            r3 = 0
            r1.write(r4, r3, r2)     // Catch: java.lang.Throwable -> L19
            goto Le
        L19:
            r4 = move-exception
            goto L23
        L1b:
            byte[] r4 = r1.toByteArray()     // Catch: java.lang.Throwable -> L19
            r0.close()
            return r4
        L23:
            if (r0 == 0) goto L28
            r0.close()
        L28:
            throw r4
    }

    @Override // Re.AbstractC2002x1
    public final boolean l() {
            r0 = this;
            r0 = 0
            return r0
    }
}
