package F3;

/* JADX INFO: renamed from: F3.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1121d extends F3.AbstractC1119b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final android.content.ContentResolver f3729e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public android.net.Uri f3730f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public android.content.res.AssetFileDescriptor f3731g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public java.io.FileInputStream f3732h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f3733i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f3734j;

    /* JADX INFO: renamed from: F3.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends F3.k {
    }

    public C1121d(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            android.content.ContentResolver r2 = r2.getContentResolver()
            r1.f3729e = r2
            return
    }

    @Override // F3.f
    public final long b(F3.n r18) throws F3.C1121d.a {
            r17 = this;
            r0 = r17
            r1 = r18
            java.lang.String r2 = "Could not open file descriptor for: "
            android.net.Uri r4 = r1.f3759a     // Catch: java.io.IOException -> L31 F3.C1121d.a -> Lf4
            android.net.Uri r4 = r4.normalizeScheme()     // Catch: java.io.IOException -> L31 F3.C1121d.a -> Lf4
            r0.f3730f = r4     // Catch: java.io.IOException -> L31 F3.C1121d.a -> Lf4
            r17.e(r18)     // Catch: java.io.IOException -> L31 F3.C1121d.a -> Lf4
            java.lang.String r5 = r4.getScheme()     // Catch: java.io.IOException -> L31 F3.C1121d.a -> Lf4
            java.lang.String r6 = "content"
            boolean r5 = java.util.Objects.equals(r5, r6)     // Catch: java.io.IOException -> L31 F3.C1121d.a -> Lf4
            android.content.ContentResolver r6 = r0.f3729e
            r7 = 1
            if (r5 == 0) goto L36
            android.os.Bundle r5 = new android.os.Bundle     // Catch: java.io.IOException -> L31 F3.C1121d.a -> Lf4
            r5.<init>()     // Catch: java.io.IOException -> L31 F3.C1121d.a -> Lf4
            java.lang.String r8 = "android.provider.extra.ACCEPT_ORIGINAL_MEDIA_FORMAT"
            r5.putBoolean(r8, r7)     // Catch: java.io.IOException -> L31 F3.C1121d.a -> Lf4
            java.lang.String r8 = "*/*"
            android.content.res.AssetFileDescriptor r5 = r6.openTypedAssetFileDescriptor(r4, r8, r5)     // Catch: java.io.IOException -> L31 F3.C1121d.a -> Lf4
            goto L3c
        L31:
            r0 = move-exception
            r2 = 2000(0x7d0, float:2.803E-42)
            goto Le6
        L36:
            java.lang.String r5 = "r"
            android.content.res.AssetFileDescriptor r5 = r6.openAssetFileDescriptor(r4, r5)     // Catch: java.io.IOException -> L31 F3.C1121d.a -> Lf4
        L3c:
            r0.f3731g = r5     // Catch: java.io.IOException -> L31 F3.C1121d.a -> Lf4
            if (r5 == 0) goto Lcc
            long r8 = r5.getLength()     // Catch: java.io.IOException -> L31 F3.C1121d.a -> Lf4
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.io.IOException -> L31 F3.C1121d.a -> Lf4
            java.io.FileDescriptor r4 = r5.getFileDescriptor()     // Catch: java.io.IOException -> L31 F3.C1121d.a -> Lf4
            r2.<init>(r4)     // Catch: java.io.IOException -> L31 F3.C1121d.a -> Lf4
            r0.f3732h = r2     // Catch: java.io.IOException -> L31 F3.C1121d.a -> Lf4
            r10 = -1
            int r4 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            r6 = 2008(0x7d8, float:2.814E-42)
            r12 = 0
            long r13 = r1.f3764f
            if (r4 == 0) goto L65
            int r15 = (r13 > r8 ? 1 : (r13 == r8 ? 0 : -1))
            if (r15 > 0) goto L5f
            goto L65
        L5f:
            F3.d$a r0 = new F3.d$a     // Catch: java.io.IOException -> L31 F3.C1121d.a -> Lf4
            r0.<init>(r6, r12)     // Catch: java.io.IOException -> L31 F3.C1121d.a -> Lf4
            throw r0     // Catch: java.io.IOException -> L31 F3.C1121d.a -> Lf4
        L65:
            long r15 = r5.getStartOffset()     // Catch: java.io.IOException -> L31 F3.C1121d.a -> Lf4
            r5 = r4
            long r3 = r15 + r13
            long r3 = r2.skip(r3)     // Catch: java.io.IOException -> L31 F3.C1121d.a -> Lf4
            long r3 = r3 - r15
            int r13 = (r3 > r13 ? 1 : (r3 == r13 ? 0 : -1))
            if (r13 != 0) goto Lc6
            r13 = 0
            if (r5 != 0) goto L9a
            java.nio.channels.FileChannel r2 = r2.getChannel()     // Catch: java.io.IOException -> L31 F3.C1121d.a -> Lf4
            long r3 = r2.size()     // Catch: java.io.IOException -> L31 F3.C1121d.a -> Lf4
            int r5 = (r3 > r13 ? 1 : (r3 == r13 ? 0 : -1))
            if (r5 != 0) goto L88
            r0.f3733i = r10     // Catch: java.io.IOException -> L31 F3.C1121d.a -> Lf4
            goto La1
        L88:
            long r8 = r2.position()     // Catch: java.io.IOException -> L31 F3.C1121d.a -> Lf4
            long r3 = r3 - r8
            r0.f3733i = r3     // Catch: java.io.IOException -> L31 F3.C1121d.a -> Lf4
            int r2 = (r3 > r13 ? 1 : (r3 == r13 ? 0 : -1))
            if (r2 < 0) goto L94
            goto La1
        L94:
            F3.d$a r0 = new F3.d$a     // Catch: java.io.IOException -> L31 F3.C1121d.a -> Lf4
            r0.<init>(r6, r12)     // Catch: java.io.IOException -> L31 F3.C1121d.a -> Lf4
            throw r0     // Catch: java.io.IOException -> L31 F3.C1121d.a -> Lf4
        L9a:
            long r8 = r8 - r3
            r0.f3733i = r8     // Catch: java.io.IOException -> L31 F3.C1121d.a -> Lf4
            int r2 = (r8 > r13 ? 1 : (r8 == r13 ? 0 : -1))
            if (r2 < 0) goto Lc0
        La1:
            long r2 = r1.f3765g
            int r4 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r4 == 0) goto Lb5
            long r5 = r0.f3733i
            int r8 = (r5 > r10 ? 1 : (r5 == r10 ? 0 : -1))
            if (r8 != 0) goto Laf
            r5 = r2
            goto Lb3
        Laf:
            long r5 = java.lang.Math.min(r5, r2)
        Lb3:
            r0.f3733i = r5
        Lb5:
            r0.f3734j = r7
            r17.f(r18)
            if (r4 == 0) goto Lbd
            return r2
        Lbd:
            long r0 = r0.f3733i
            return r0
        Lc0:
            F3.d$a r0 = new F3.d$a     // Catch: java.io.IOException -> L31 F3.C1121d.a -> Lf4
            r0.<init>(r6, r12)     // Catch: java.io.IOException -> L31 F3.C1121d.a -> Lf4
            throw r0     // Catch: java.io.IOException -> L31 F3.C1121d.a -> Lf4
        Lc6:
            F3.d$a r0 = new F3.d$a     // Catch: java.io.IOException -> L31 F3.C1121d.a -> Lf4
            r0.<init>(r6, r12)     // Catch: java.io.IOException -> L31 F3.C1121d.a -> Lf4
            throw r0     // Catch: java.io.IOException -> L31 F3.C1121d.a -> Lf4
        Lcc:
            F3.d$a r0 = new F3.d$a     // Catch: java.io.IOException -> L31 F3.C1121d.a -> Lf4
            java.io.IOException r1 = new java.io.IOException     // Catch: java.io.IOException -> L31 F3.C1121d.a -> Lf4
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L31 F3.C1121d.a -> Lf4
            r3.<init>(r2)     // Catch: java.io.IOException -> L31 F3.C1121d.a -> Lf4
            r3.append(r4)     // Catch: java.io.IOException -> L31 F3.C1121d.a -> Lf4
            java.lang.String r2 = r3.toString()     // Catch: java.io.IOException -> L31 F3.C1121d.a -> Lf4
            r1.<init>(r2)     // Catch: java.io.IOException -> L31 F3.C1121d.a -> Lf4
            r2 = 2000(0x7d0, float:2.803E-42)
            r0.<init>(r2, r1)     // Catch: java.io.IOException -> Le5 F3.C1121d.a -> Lf4
            throw r0     // Catch: java.io.IOException -> Le5 F3.C1121d.a -> Lf4
        Le5:
            r0 = move-exception
        Le6:
            F3.d$a r1 = new F3.d$a
            boolean r3 = r0 instanceof java.io.FileNotFoundException
            if (r3 == 0) goto Lef
            r3 = 2005(0x7d5, float:2.81E-42)
            goto Lf0
        Lef:
            r3 = r2
        Lf0:
            r1.<init>(r3, r0)
            throw r1
        Lf4:
            r0 = move-exception
            throw r0
    }

    @Override // F3.f
    public final void close() throws F3.C1121d.a {
            r5 = this;
            r0 = 0
            r5.f3730f = r0
            r1 = 2000(0x7d0, float:2.803E-42)
            r2 = 0
            java.io.FileInputStream r3 = r5.f3732h     // Catch: java.lang.Throwable -> Le java.io.IOException -> L10
            if (r3 == 0) goto L12
            r3.close()     // Catch: java.lang.Throwable -> Le java.io.IOException -> L10
            goto L12
        Le:
            r3 = move-exception
            goto L44
        L10:
            r3 = move-exception
            goto L3e
        L12:
            r5.f3732h = r0
            android.content.res.AssetFileDescriptor r3 = r5.f3731g     // Catch: java.lang.Throwable -> L1c java.io.IOException -> L1e
            if (r3 == 0) goto L20
            r3.close()     // Catch: java.lang.Throwable -> L1c java.io.IOException -> L1e
            goto L20
        L1c:
            r1 = move-exception
            goto L32
        L1e:
            r3 = move-exception
            goto L2c
        L20:
            r5.f3731g = r0
            boolean r0 = r5.f3734j
            if (r0 == 0) goto L2b
            r5.f3734j = r2
            r5.d()
        L2b:
            return
        L2c:
            F3.d$a r4 = new F3.d$a     // Catch: java.lang.Throwable -> L1c
            r4.<init>(r1, r3)     // Catch: java.lang.Throwable -> L1c
            throw r4     // Catch: java.lang.Throwable -> L1c
        L32:
            r5.f3731g = r0
            boolean r0 = r5.f3734j
            if (r0 == 0) goto L3d
            r5.f3734j = r2
            r5.d()
        L3d:
            throw r1
        L3e:
            F3.d$a r4 = new F3.d$a     // Catch: java.lang.Throwable -> Le
            r4.<init>(r1, r3)     // Catch: java.lang.Throwable -> Le
            throw r4     // Catch: java.lang.Throwable -> Le
        L44:
            r5.f3732h = r0
            android.content.res.AssetFileDescriptor r4 = r5.f3731g     // Catch: java.lang.Throwable -> L4e java.io.IOException -> L50
            if (r4 == 0) goto L52
            r4.close()     // Catch: java.lang.Throwable -> L4e java.io.IOException -> L50
            goto L52
        L4e:
            r1 = move-exception
            goto L64
        L50:
            r3 = move-exception
            goto L5e
        L52:
            r5.f3731g = r0
            boolean r0 = r5.f3734j
            if (r0 == 0) goto L5d
            r5.f3734j = r2
            r5.d()
        L5d:
            throw r3
        L5e:
            F3.d$a r4 = new F3.d$a     // Catch: java.lang.Throwable -> L4e
            r4.<init>(r1, r3)     // Catch: java.lang.Throwable -> L4e
            throw r4     // Catch: java.lang.Throwable -> L4e
        L64:
            r5.f3731g = r0
            boolean r0 = r5.f3734j
            if (r0 == 0) goto L6f
            r5.f3734j = r2
            r5.d()
        L6f:
            throw r1
    }

    @Override // F3.f
    public final android.net.Uri getUri() {
            r0 = this;
            android.net.Uri r0 = r0.f3730f
            return r0
    }

    @Override // p509z3.InterfaceC7050m
    public final int read(byte[] r9, int r10, int r11) throws F3.C1121d.a {
            r8 = this;
            if (r11 != 0) goto L4
            r8 = 0
            return r8
        L4:
            long r0 = r8.f3733i
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r3 = -1
            if (r2 != 0) goto Le
            goto L25
        Le:
            r4 = -1
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 != 0) goto L15
            goto L1b
        L15:
            long r6 = (long) r11
            long r0 = java.lang.Math.min(r0, r6)     // Catch: java.io.IOException -> L34
            int r11 = (int) r0     // Catch: java.io.IOException -> L34
        L1b:
            java.io.FileInputStream r0 = r8.f3732h     // Catch: java.io.IOException -> L34
            int r1 = C3.d0.f1720a     // Catch: java.io.IOException -> L34
            int r9 = r0.read(r9, r10, r11)     // Catch: java.io.IOException -> L34
            if (r9 != r3) goto L26
        L25:
            return r3
        L26:
            long r10 = r8.f3733i
            int r0 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r0 == 0) goto L30
            long r0 = (long) r9
            long r10 = r10 - r0
            r8.f3733i = r10
        L30:
            r8.c(r9)
            return r9
        L34:
            r8 = move-exception
            F3.d$a r9 = new F3.d$a
            r10 = 2000(0x7d0, float:2.803E-42)
            r9.<init>(r10, r8)
            throw r9
    }
}
