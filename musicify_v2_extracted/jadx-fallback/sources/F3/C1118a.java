package F3;

/* JADX INFO: renamed from: F3.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1118a extends F3.AbstractC1119b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final android.content.res.AssetManager f3720e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public android.net.Uri f3721f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public java.io.InputStream f3722g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f3723h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3724i;

    /* JADX INFO: renamed from: F3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0046a extends F3.k {
    }

    public C1118a(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            android.content.res.AssetManager r2 = r2.getAssets()
            r1.f3720e = r2
            return
    }

    @Override // F3.f
    public final long b(F3.n r8) throws F3.C1118a.C0046a {
            r7 = this;
            android.net.Uri r0 = r8.f3759a     // Catch: java.io.IOException -> L6a F3.C1118a.C0046a -> L7a
            long r1 = r8.f3764f
            r7.f3721f = r0     // Catch: java.io.IOException -> L6a F3.C1118a.C0046a -> L7a
            java.lang.String r0 = r0.getPath()     // Catch: java.io.IOException -> L6a F3.C1118a.C0046a -> L7a
            r0.getClass()     // Catch: java.io.IOException -> L6a F3.C1118a.C0046a -> L7a
            java.lang.String r3 = "/android_asset/"
            boolean r3 = r0.startsWith(r3)     // Catch: java.io.IOException -> L6a F3.C1118a.C0046a -> L7a
            r4 = 1
            if (r3 == 0) goto L1d
            r3 = 15
            java.lang.String r0 = r0.substring(r3)     // Catch: java.io.IOException -> L6a F3.C1118a.C0046a -> L7a
            goto L29
        L1d:
            java.lang.String r3 = "/"
            boolean r3 = r0.startsWith(r3)     // Catch: java.io.IOException -> L6a F3.C1118a.C0046a -> L7a
            if (r3 == 0) goto L29
            java.lang.String r0 = r0.substring(r4)     // Catch: java.io.IOException -> L6a F3.C1118a.C0046a -> L7a
        L29:
            r7.e(r8)     // Catch: java.io.IOException -> L6a F3.C1118a.C0046a -> L7a
            android.content.res.AssetManager r3 = r7.f3720e     // Catch: java.io.IOException -> L6a F3.C1118a.C0046a -> L7a
            java.io.InputStream r0 = r3.open(r0, r4)     // Catch: java.io.IOException -> L6a F3.C1118a.C0046a -> L7a
            r7.f3722g = r0     // Catch: java.io.IOException -> L6a F3.C1118a.C0046a -> L7a
            long r5 = r0.skip(r1)     // Catch: java.io.IOException -> L6a F3.C1118a.C0046a -> L7a
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 < 0) goto L61
            long r0 = r8.f3765g     // Catch: java.io.IOException -> L6a F3.C1118a.C0046a -> L7a
            r2 = -1
            int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r5 == 0) goto L47
            r7.f3723h = r0     // Catch: java.io.IOException -> L6a F3.C1118a.C0046a -> L7a
            goto L59
        L47:
            java.io.InputStream r0 = r7.f3722g     // Catch: java.io.IOException -> L6a F3.C1118a.C0046a -> L7a
            int r0 = r0.available()     // Catch: java.io.IOException -> L6a F3.C1118a.C0046a -> L7a
            long r0 = (long) r0     // Catch: java.io.IOException -> L6a F3.C1118a.C0046a -> L7a
            r7.f3723h = r0     // Catch: java.io.IOException -> L6a F3.C1118a.C0046a -> L7a
            r5 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 != 0) goto L59
            r7.f3723h = r2     // Catch: java.io.IOException -> L6a F3.C1118a.C0046a -> L7a
        L59:
            r7.f3724i = r4
            r7.f(r8)
            long r7 = r7.f3723h
            return r7
        L61:
            F3.a$a r7 = new F3.a$a     // Catch: java.io.IOException -> L6a F3.C1118a.C0046a -> L7a
            r8 = 0
            r0 = 2008(0x7d8, float:2.814E-42)
            r7.<init>(r0, r8)     // Catch: java.io.IOException -> L6a F3.C1118a.C0046a -> L7a
            throw r7     // Catch: java.io.IOException -> L6a F3.C1118a.C0046a -> L7a
        L6a:
            r7 = move-exception
            F3.a$a r8 = new F3.a$a
            boolean r0 = r7 instanceof java.io.FileNotFoundException
            if (r0 == 0) goto L74
            r0 = 2005(0x7d5, float:2.81E-42)
            goto L76
        L74:
            r0 = 2000(0x7d0, float:2.803E-42)
        L76:
            r8.<init>(r0, r7)
            throw r8
        L7a:
            r7 = move-exception
            throw r7
    }

    @Override // F3.f
    public final void close() throws F3.C1118a.C0046a {
            r5 = this;
            r0 = 0
            r5.f3721f = r0
            r1 = 0
            java.io.InputStream r2 = r5.f3722g     // Catch: java.lang.Throwable -> Lc java.io.IOException -> Le
            if (r2 == 0) goto L10
            r2.close()     // Catch: java.lang.Throwable -> Lc java.io.IOException -> Le
            goto L10
        Lc:
            r2 = move-exception
            goto L24
        Le:
            r2 = move-exception
            goto L1c
        L10:
            r5.f3722g = r0
            boolean r0 = r5.f3724i
            if (r0 == 0) goto L1b
            r5.f3724i = r1
            r5.d()
        L1b:
            return
        L1c:
            F3.a$a r3 = new F3.a$a     // Catch: java.lang.Throwable -> Lc
            r4 = 2000(0x7d0, float:2.803E-42)
            r3.<init>(r4, r2)     // Catch: java.lang.Throwable -> Lc
            throw r3     // Catch: java.lang.Throwable -> Lc
        L24:
            r5.f3722g = r0
            boolean r0 = r5.f3724i
            if (r0 == 0) goto L2f
            r5.f3724i = r1
            r5.d()
        L2f:
            throw r2
    }

    @Override // F3.f
    public final android.net.Uri getUri() {
            r0 = this;
            android.net.Uri r0 = r0.f3721f
            return r0
    }

    @Override // p509z3.InterfaceC7050m
    public final int read(byte[] r9, int r10, int r11) throws F3.C1118a.C0046a {
            r8 = this;
            if (r11 != 0) goto L4
            r8 = 0
            return r8
        L4:
            long r0 = r8.f3723h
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
            java.io.InputStream r0 = r8.f3722g     // Catch: java.io.IOException -> L34
            int r1 = C3.d0.f1720a     // Catch: java.io.IOException -> L34
            int r9 = r0.read(r9, r10, r11)     // Catch: java.io.IOException -> L34
            if (r9 != r3) goto L26
        L25:
            return r3
        L26:
            long r10 = r8.f3723h
            int r0 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r0 == 0) goto L30
            long r0 = (long) r9
            long r10 = r10 - r0
            r8.f3723h = r10
        L30:
            r8.c(r9)
            return r9
        L34:
            r8 = move-exception
            F3.a$a r9 = new F3.a$a
            r10 = 2000(0x7d0, float:2.803E-42)
            r9.<init>(r10, r8)
            throw r9
    }
}
