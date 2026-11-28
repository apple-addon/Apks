package F3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class s extends F3.AbstractC1119b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.io.RandomAccessFile f3806e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public android.net.Uri f3807f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f3808g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3809h;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements F3.f.a {
        @Override // F3.f.a
        public final F3.f createDataSource() {
                r1 = this;
                F3.s r1 = new F3.s
                r0 = 0
                r1.<init>(r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends F3.k {
    }

    @Override // F3.f
    public final long b(F3.n r9) throws F3.s.b {
            r8 = this;
            android.net.Uri r0 = r9.f3759a
            long r1 = r9.f3764f
            r8.f3807f = r0
            r8.e(r9)
            r3 = 2000(0x7d0, float:2.803E-42)
            r4 = 2006(0x7d6, float:2.811E-42)
            java.io.RandomAccessFile r5 = new java.io.RandomAccessFile     // Catch: java.lang.RuntimeException -> L52 java.lang.SecurityException -> L54 java.io.FileNotFoundException -> L56
            java.lang.String r6 = r0.getPath()     // Catch: java.lang.RuntimeException -> L52 java.lang.SecurityException -> L54 java.io.FileNotFoundException -> L56
            r6.getClass()     // Catch: java.lang.RuntimeException -> L52 java.lang.SecurityException -> L54 java.io.FileNotFoundException -> L56
            java.lang.String r7 = "r"
            r5.<init>(r6, r7)     // Catch: java.lang.RuntimeException -> L52 java.lang.SecurityException -> L54 java.io.FileNotFoundException -> L56
            r8.f3806e = r5
            r5.seek(r1)     // Catch: java.io.IOException -> L30
            long r4 = r9.f3765g     // Catch: java.io.IOException -> L30
            r6 = -1
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 != 0) goto L32
            java.io.RandomAccessFile r0 = r8.f3806e     // Catch: java.io.IOException -> L30
            long r4 = r0.length()     // Catch: java.io.IOException -> L30
            long r4 = r4 - r1
            goto L32
        L30:
            r8 = move-exception
            goto L4c
        L32:
            r8.f3808g = r4     // Catch: java.io.IOException -> L30
            r0 = 0
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 < 0) goto L43
            r0 = 1
            r8.f3809h = r0
            r8.f(r9)
            long r8 = r8.f3808g
            return r8
        L43:
            F3.s$b r8 = new F3.s$b
            r9 = 0
            r0 = 2008(0x7d8, float:2.814E-42)
            r8.<init>(r9, r9, r0)
            throw r8
        L4c:
            F3.s$b r9 = new F3.s$b
            r9.<init>(r3, r8)
            throw r9
        L52:
            r8 = move-exception
            goto L58
        L54:
            r8 = move-exception
            goto L5e
        L56:
            r8 = move-exception
            goto L64
        L58:
            F3.s$b r9 = new F3.s$b
            r9.<init>(r3, r8)
            throw r9
        L5e:
            F3.s$b r9 = new F3.s$b
            r9.<init>(r4, r8)
            throw r9
        L64:
            java.lang.String r9 = r0.getQuery()
            boolean r9 = android.text.TextUtils.isEmpty(r9)
            if (r9 == 0) goto L95
            java.lang.String r9 = r0.getFragment()
            boolean r9 = android.text.TextUtils.isEmpty(r9)
            if (r9 == 0) goto L95
            F3.s$b r9 = new F3.s$b
            java.lang.Throwable r0 = r8.getCause()
            boolean r0 = r0 instanceof android.system.ErrnoException
            if (r0 == 0) goto L8f
            java.lang.Throwable r0 = r8.getCause()
            android.system.ErrnoException r0 = (android.system.ErrnoException) r0
            int r0 = r0.errno
            int r1 = android.system.OsConstants.EACCES
            if (r0 != r1) goto L8f
            goto L91
        L8f:
            r4 = 2005(0x7d5, float:2.81E-42)
        L91:
            r9.<init>(r4, r8)
            throw r9
        L95:
            F3.s$b r9 = new F3.s$b
            java.lang.String r1 = r0.getPath()
            java.lang.String r2 = r0.getQuery()
            java.lang.String r0 = r0.getFragment()
            java.lang.String r3 = "uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path="
            java.lang.String r4 = ",query="
            java.lang.String r5 = ",fragment="
            java.lang.StringBuilder r1 = A6.m.b(r3, r1, r4, r2, r5)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r1 = 1004(0x3ec, float:1.407E-42)
            r9.<init>(r0, r8, r1)
            throw r9
    }

    @Override // F3.f
    public final void close() throws F3.s.b {
            r5 = this;
            r0 = 0
            r5.f3807f = r0
            r1 = 0
            java.io.RandomAccessFile r2 = r5.f3806e     // Catch: java.lang.Throwable -> Lc java.io.IOException -> Le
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
            r5.f3806e = r0
            boolean r0 = r5.f3809h
            if (r0 == 0) goto L1b
            r5.f3809h = r1
            r5.d()
        L1b:
            return
        L1c:
            F3.s$b r3 = new F3.s$b     // Catch: java.lang.Throwable -> Lc
            r4 = 2000(0x7d0, float:2.803E-42)
            r3.<init>(r4, r2)     // Catch: java.lang.Throwable -> Lc
            throw r3     // Catch: java.lang.Throwable -> Lc
        L24:
            r5.f3806e = r0
            boolean r0 = r5.f3809h
            if (r0 == 0) goto L2f
            r5.f3809h = r1
            r5.d()
        L2f:
            throw r2
    }

    @Override // F3.f
    public final android.net.Uri getUri() {
            r0 = this;
            android.net.Uri r0 = r0.f3807f
            return r0
    }

    @Override // p509z3.InterfaceC7050m
    public final int read(byte[] r6, int r7, int r8) throws F3.s.b {
            r5 = this;
            if (r8 != 0) goto L4
            r5 = 0
            return r5
        L4:
            long r0 = r5.f3808g
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto Le
            r5 = -1
            return r5
        Le:
            java.io.RandomAccessFile r2 = r5.f3806e     // Catch: java.io.IOException -> L28
            int r3 = C3.d0.f1720a     // Catch: java.io.IOException -> L28
            long r3 = (long) r8     // Catch: java.io.IOException -> L28
            long r0 = java.lang.Math.min(r0, r3)     // Catch: java.io.IOException -> L28
            int r8 = (int) r0     // Catch: java.io.IOException -> L28
            int r6 = r2.read(r6, r7, r8)     // Catch: java.io.IOException -> L28
            if (r6 <= 0) goto L27
            long r7 = r5.f3808g
            long r0 = (long) r6
            long r7 = r7 - r0
            r5.f3808g = r7
            r5.c(r6)
        L27:
            return r6
        L28:
            r5 = move-exception
            F3.s$b r6 = new F3.s$b
            r7 = 2000(0x7d0, float:2.803E-42)
            r6.<init>(r7, r5)
            throw r6
    }
}
