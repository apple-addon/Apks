package p443vg;

/* JADX INFO: renamed from: vg.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6351f implements p443vg.N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f77811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f77812b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f77813c;

    public C6351f(byte[] r1, java.lang.String r2, java.lang.String r3) {
            r0 = this;
            r0.<init>()
            r0.f77812b = r2
            r0.f77813c = r3
            r0.f77811a = r1
            return
    }

    @Override // p443vg.N
    public final p501yg.C6927g a() {
            r4 = this;
            byte[] r0 = r4.f77811a
            if (r0 == 0) goto La
            int r1 = r0.length
            if (r1 != 0) goto L8
            goto La
        L8:
            r1 = 0
            goto Lb
        La:
            r1 = 1
        Lb:
            r2 = 0
            if (r1 == 0) goto L10
        Le:
            r0 = r2
            goto L40
        L10:
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream     // Catch: java.io.IOException -> Le
            r1.<init>()     // Catch: java.io.IOException -> Le
            java.util.zip.GZIPOutputStream r3 = new java.util.zip.GZIPOutputStream     // Catch: java.lang.Throwable -> L2b
            r3.<init>(r1)     // Catch: java.lang.Throwable -> L2b
            r3.write(r0)     // Catch: java.lang.Throwable -> L2d
            r3.finish()     // Catch: java.lang.Throwable -> L2d
            byte[] r0 = r1.toByteArray()     // Catch: java.lang.Throwable -> L2d
            r3.close()     // Catch: java.lang.Throwable -> L2b
            r1.close()     // Catch: java.io.IOException -> Le
            goto L40
        L2b:
            r0 = move-exception
            goto L37
        L2d:
            r0 = move-exception
            r3.close()     // Catch: java.lang.Throwable -> L32
            goto L36
        L32:
            r3 = move-exception
            r0.addSuppressed(r3)     // Catch: java.lang.Throwable -> L2b
        L36:
            throw r0     // Catch: java.lang.Throwable -> L2b
        L37:
            r1.close()     // Catch: java.lang.Throwable -> L3b
            goto L3f
        L3b:
            r1 = move-exception
            r0.addSuppressed(r1)     // Catch: java.io.IOException -> Le
        L3f:
            throw r0     // Catch: java.io.IOException -> Le
        L40:
            if (r0 != 0) goto L43
            goto L4a
        L43:
            java.lang.String r4 = r4.f77812b
            yg.g r2 = new yg.g
            r2.<init>(r4, r0)
        L4a:
            return r2
    }

    @Override // p443vg.N
    public final java.lang.String b() {
            r0 = this;
            java.lang.String r0 = r0.f77813c
            return r0
    }

    @Override // p443vg.N
    public final java.io.InputStream getStream() {
            r1 = this;
            byte[] r1 = r1.f77811a
            if (r1 == 0) goto Le
            int r0 = r1.length
            if (r0 != 0) goto L8
            goto Le
        L8:
            java.io.ByteArrayInputStream r0 = new java.io.ByteArrayInputStream
            r0.<init>(r1)
            return r0
        Le:
            r1 = 0
            return r1
    }
}
