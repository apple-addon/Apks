package p443vg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class I implements p443vg.N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.io.File f77768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f77769b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f77770c;

    public I(java.io.File r1, java.lang.String r2, java.lang.String r3) {
            r0 = this;
            r0.<init>()
            r0.f77769b = r2
            r0.f77770c = r3
            r0.f77768a = r1
            return
    }

    @Override // p443vg.N
    public final p501yg.C6927g a() {
            r7 = this;
            r0 = 8192(0x2000, float:1.148E-41)
            byte[] r0 = new byte[r0]
            r1 = 0
            java.io.InputStream r2 = r7.getStream()     // Catch: java.io.IOException -> L20
            java.io.ByteArrayOutputStream r3 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L22
            r3.<init>()     // Catch: java.lang.Throwable -> L22
            java.util.zip.GZIPOutputStream r4 = new java.util.zip.GZIPOutputStream     // Catch: java.lang.Throwable -> L24
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L24
            if (r2 != 0) goto L26
            r4.close()     // Catch: java.lang.Throwable -> L24
            r3.close()     // Catch: java.lang.Throwable -> L22
            if (r2 == 0) goto L20
            r2.close()     // Catch: java.io.IOException -> L20
        L20:
            r0 = r1
            goto L61
        L22:
            r0 = move-exception
            goto L56
        L24:
            r0 = move-exception
            goto L4d
        L26:
            int r5 = r2.read(r0)     // Catch: java.lang.Throwable -> L31
            if (r5 <= 0) goto L33
            r6 = 0
            r4.write(r0, r6, r5)     // Catch: java.lang.Throwable -> L31
            goto L26
        L31:
            r0 = move-exception
            goto L44
        L33:
            r4.finish()     // Catch: java.lang.Throwable -> L31
            byte[] r0 = r3.toByteArray()     // Catch: java.lang.Throwable -> L31
            r4.close()     // Catch: java.lang.Throwable -> L24
            r3.close()     // Catch: java.lang.Throwable -> L22
            r2.close()     // Catch: java.io.IOException -> L20
            goto L61
        L44:
            r4.close()     // Catch: java.lang.Throwable -> L48
            goto L4c
        L48:
            r4 = move-exception
            r0.addSuppressed(r4)     // Catch: java.lang.Throwable -> L24
        L4c:
            throw r0     // Catch: java.lang.Throwable -> L24
        L4d:
            r3.close()     // Catch: java.lang.Throwable -> L51
            goto L55
        L51:
            r3 = move-exception
            r0.addSuppressed(r3)     // Catch: java.lang.Throwable -> L22
        L55:
            throw r0     // Catch: java.lang.Throwable -> L22
        L56:
            if (r2 == 0) goto L60
            r2.close()     // Catch: java.lang.Throwable -> L5c
            goto L60
        L5c:
            r2 = move-exception
            r0.addSuppressed(r2)     // Catch: java.io.IOException -> L20
        L60:
            throw r0     // Catch: java.io.IOException -> L20
        L61:
            if (r0 == 0) goto L6a
            java.lang.String r7 = r7.f77769b
            yg.g r1 = new yg.g
            r1.<init>(r7, r0)
        L6a:
            return r1
    }

    @Override // p443vg.N
    public final java.lang.String b() {
            r0 = this;
            java.lang.String r0 = r0.f77770c
            return r0
    }

    @Override // p443vg.N
    public final java.io.InputStream getStream() {
            r2 = this;
            java.io.File r2 = r2.f77768a
            boolean r0 = r2.exists()
            r1 = 0
            if (r0 == 0) goto L16
            boolean r0 = r2.isFile()
            if (r0 != 0) goto L10
            goto L16
        L10:
            java.io.FileInputStream r0 = new java.io.FileInputStream     // Catch: java.io.FileNotFoundException -> L16
            r0.<init>(r2)     // Catch: java.io.FileNotFoundException -> L16
            return r0
        L16:
            return r1
    }
}
