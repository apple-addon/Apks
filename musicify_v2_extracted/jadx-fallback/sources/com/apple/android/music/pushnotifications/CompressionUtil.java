package com.apple.android.music.pushnotifications;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class CompressionUtil {
    public CompressionUtil() {
            r0 = this;
            r0.<init>()
            return
    }

    public static java.lang.String compressGzipBase64(java.lang.String r1) throws java.io.IOException {
            byte[] r1 = compressToByteArray(r1)
            r0 = 0
            java.lang.String r1 = android.util.Base64.encodeToString(r1, r0)
            return r1
    }

    public static byte[] compressToByteArray(java.lang.String r3) throws java.io.IOException {
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
            int r1 = r3.length()
            r0.<init>(r1)
            java.util.zip.GZIPOutputStream r1 = new java.util.zip.GZIPOutputStream
            r1.<init>(r0)
            java.lang.String r2 = "UTF-8"
            byte[] r3 = r3.getBytes(r2)
            r1.write(r3)
            r1.flush()
            r1.close()
            byte[] r3 = r0.toByteArray()
            r0.close()
            return r3
    }

    public static java.lang.String decompressGzipBase64(java.lang.String r4) throws java.lang.Exception {
            r0 = 0
            byte[] r4 = android.util.Base64.decode(r4, r0)
            java.io.ByteArrayInputStream r0 = new java.io.ByteArrayInputStream
            r0.<init>(r4)
            java.util.zip.GZIPInputStream r4 = new java.util.zip.GZIPInputStream
            r4.<init>(r0)
            java.io.BufferedReader r1 = new java.io.BufferedReader
            java.io.InputStreamReader r2 = new java.io.InputStreamReader
            java.lang.String r3 = "UTF-8"
            r2.<init>(r4, r3)
            r1.<init>(r2)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
        L20:
            java.lang.String r3 = r1.readLine()
            if (r3 == 0) goto L2a
            r2.append(r3)
            goto L20
        L2a:
            r1.close()
            r4.close()
            r0.close()
            java.lang.String r4 = r2.toString()
            return r4
    }
}
