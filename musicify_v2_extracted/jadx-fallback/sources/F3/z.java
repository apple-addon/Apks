package F3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class z extends F3.AbstractC1119b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final android.content.Context f3816e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public F3.n f3817f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public android.content.res.AssetFileDescriptor f3818g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public java.io.FileInputStream f3819h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f3820i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f3821j;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends F3.k {
    }

    public z(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            android.content.Context r2 = r2.getApplicationContext()
            r1.f3816e = r2
            return
    }

    @java.lang.Deprecated
    public static android.net.Uri buildRawResourceUri(int r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "rawresource:///"
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            android.net.Uri r2 = android.net.Uri.parse(r2)
            return r2
    }

    @Override // F3.f
    public final long b(F3.n r17) throws F3.z.a {
            r16 = this;
            r0 = r16
            r1 = r17
            r0.f3817f = r1
            r16.e(r17)
            android.net.Uri r2 = r1.f3759a
            android.net.Uri r2 = r2.normalizeScheme()
            java.lang.String r3 = r2.getScheme()
            java.lang.String r4 = "rawresource"
            boolean r3 = android.text.TextUtils.equals(r4, r3)
            java.lang.String r4 = "Resource identifier must be an integer."
            r5 = 1004(0x3ec, float:1.407E-42)
            r6 = 0
            r7 = 1
            r8 = 2000(0x7d0, float:2.803E-42)
            android.content.Context r9 = r0.f3816e
            r10 = 2005(0x7d5, float:2.81E-42)
            if (r3 == 0) goto L60
            android.content.res.Resources r3 = r9.getResources()
            java.util.List r9 = r2.getPathSegments()
            int r11 = r9.size()
            if (r11 != r7) goto L48
            r11 = 0
            java.lang.Object r9 = r9.get(r11)
            java.lang.String r9 = (java.lang.String) r9
            int r4 = java.lang.Integer.parseInt(r9)     // Catch: java.lang.NumberFormatException -> L42
            goto Lcd
        L42:
            F3.z$a r0 = new F3.z$a
            r0.<init>(r4, r6, r5)
            throw r0
        L48:
            F3.z$a r0 = new F3.z$a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "rawresource:// URI must have exactly one path element, found "
            r1.<init>(r2)
            int r2 = r9.size()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1, r6, r8)
            throw r0
        L60:
            java.lang.String r3 = "android.resource"
            java.lang.String r11 = r2.getScheme()
            boolean r3 = android.text.TextUtils.equals(r3, r11)
            if (r3 == 0) goto L19a
            java.lang.String r3 = r2.getPath()
            r3.getClass()
            java.lang.String r11 = "/"
            boolean r11 = r3.startsWith(r11)
            if (r11 == 0) goto L7f
            java.lang.String r3 = r3.substring(r7)
        L7f:
            java.lang.String r11 = r2.getHost()
            boolean r11 = android.text.TextUtils.isEmpty(r11)
            if (r11 == 0) goto L8e
            java.lang.String r11 = r9.getPackageName()
            goto L92
        L8e:
            java.lang.String r11 = r2.getHost()
        L92:
            java.lang.String r12 = r9.getPackageName()
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto La1
            android.content.res.Resources r9 = r9.getResources()
            goto La9
        La1:
            android.content.pm.PackageManager r9 = r9.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L191
            android.content.res.Resources r9 = r9.getResourcesForApplication(r11)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L191
        La9:
            java.lang.String r12 = "\\d+"
            boolean r12 = r3.matches(r12)
            if (r12 == 0) goto Lbd
            int r3 = java.lang.Integer.parseInt(r3)     // Catch: java.lang.NumberFormatException -> Lb7
        Lb5:
            r4 = r3
            goto Lcc
        Lb7:
            F3.z$a r0 = new F3.z$a
            r0.<init>(r4, r6, r5)
            throw r0
        Lbd:
            java.lang.String r4 = ":"
            java.lang.String r3 = J3.C1334e.a(r11, r4, r3)
            java.lang.String r4 = "raw"
            int r3 = r9.getIdentifier(r3, r4, r6)
            if (r3 == 0) goto L189
            goto Lb5
        Lcc:
            r3 = r9
        Lcd:
            android.content.res.AssetFileDescriptor r3 = r3.openRawResourceFd(r4)     // Catch: android.content.res.Resources.NotFoundException -> L182
            if (r3 == 0) goto L175
            r0.f3818g = r3
            long r2 = r3.getLength()
            java.io.FileInputStream r4 = new java.io.FileInputStream
            android.content.res.AssetFileDescriptor r5 = r0.f3818g
            java.io.FileDescriptor r5 = r5.getFileDescriptor()
            r4.<init>(r5)
            r0.f3819h = r4
            r9 = -1
            int r5 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            r11 = 2008(0x7d8, float:2.814E-42)
            long r12 = r1.f3764f
            if (r5 == 0) goto Lfe
            int r14 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r14 > 0) goto Lf5
            goto Lfe
        Lf5:
            F3.z$a r0 = new F3.z$a     // Catch: java.io.IOException -> Lfb F3.z.a -> L173
            r0.<init>(r6, r6, r11)     // Catch: java.io.IOException -> Lfb F3.z.a -> L173
            throw r0     // Catch: java.io.IOException -> Lfb F3.z.a -> L173
        Lfb:
            r0 = move-exception
            goto L16b
        Lfe:
            android.content.res.AssetFileDescriptor r14 = r0.f3818g     // Catch: java.io.IOException -> Lfb F3.z.a -> L173
            long r14 = r14.getStartOffset()     // Catch: java.io.IOException -> Lfb F3.z.a -> L173
            long r7 = r14 + r12
            long r7 = r4.skip(r7)     // Catch: java.io.IOException -> Lfb F3.z.a -> L173
            long r7 = r7 - r14
            int r12 = (r7 > r12 ? 1 : (r7 == r12 ? 0 : -1))
            if (r12 != 0) goto L165
            r12 = 0
            if (r5 != 0) goto L138
            java.nio.channels.FileChannel r2 = r4.getChannel()     // Catch: java.io.IOException -> Lfb F3.z.a -> L173
            long r3 = r2.size()     // Catch: java.io.IOException -> Lfb F3.z.a -> L173
            int r3 = (r3 > r12 ? 1 : (r3 == r12 ? 0 : -1))
            if (r3 != 0) goto L122
            r0.f3820i = r9     // Catch: java.io.IOException -> Lfb F3.z.a -> L173
            goto L13f
        L122:
            long r3 = r2.size()     // Catch: java.io.IOException -> Lfb F3.z.a -> L173
            long r7 = r2.position()     // Catch: java.io.IOException -> Lfb F3.z.a -> L173
            long r3 = r3 - r7
            r0.f3820i = r3     // Catch: java.io.IOException -> Lfb F3.z.a -> L173
            int r2 = (r3 > r12 ? 1 : (r3 == r12 ? 0 : -1))
            if (r2 < 0) goto L132
            goto L13f
        L132:
            F3.z$a r0 = new F3.z$a     // Catch: java.io.IOException -> Lfb F3.z.a -> L173
            r0.<init>(r6, r6, r11)     // Catch: java.io.IOException -> Lfb F3.z.a -> L173
            throw r0     // Catch: java.io.IOException -> Lfb F3.z.a -> L173
        L138:
            long r2 = r2 - r7
            r0.f3820i = r2     // Catch: java.io.IOException -> Lfb F3.z.a -> L173
            int r2 = (r2 > r12 ? 1 : (r2 == r12 ? 0 : -1))
            if (r2 < 0) goto L15f
        L13f:
            long r2 = r1.f3765g
            int r4 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r4 == 0) goto L153
            long r5 = r0.f3820i
            int r7 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r7 != 0) goto L14d
            r5 = r2
            goto L151
        L14d:
            long r5 = java.lang.Math.min(r5, r2)
        L151:
            r0.f3820i = r5
        L153:
            r5 = 1
            r0.f3821j = r5
            r16.f(r17)
            if (r4 == 0) goto L15c
            return r2
        L15c:
            long r0 = r0.f3820i
            return r0
        L15f:
            F3.k r0 = new F3.k     // Catch: java.io.IOException -> Lfb F3.z.a -> L173
            r0.<init>(r11)     // Catch: java.io.IOException -> Lfb F3.z.a -> L173
            throw r0     // Catch: java.io.IOException -> Lfb F3.z.a -> L173
        L165:
            F3.z$a r0 = new F3.z$a     // Catch: java.io.IOException -> Lfb F3.z.a -> L173
            r0.<init>(r6, r6, r11)     // Catch: java.io.IOException -> Lfb F3.z.a -> L173
            throw r0     // Catch: java.io.IOException -> Lfb F3.z.a -> L173
        L16b:
            F3.z$a r1 = new F3.z$a
            r3 = 2000(0x7d0, float:2.803E-42)
            r1.<init>(r6, r0, r3)
            throw r1
        L173:
            r0 = move-exception
            throw r0
        L175:
            r3 = r8
            F3.z$a r0 = new F3.z$a
            java.lang.String r1 = "Resource is compressed: "
            java.lang.String r1 = J3.C.e(r2, r1)
            r0.<init>(r1, r6, r3)
            throw r0
        L182:
            r0 = move-exception
            F3.z$a r1 = new F3.z$a
            r1.<init>(r6, r0, r10)
            throw r1
        L189:
            F3.z$a r0 = new F3.z$a
            java.lang.String r1 = "Resource not found."
            r0.<init>(r1, r6, r10)
            throw r0
        L191:
            r0 = move-exception
            F3.z$a r1 = new F3.z$a
            java.lang.String r2 = "Package in android.resource:// URI not found. Check http://g.co/dev/packagevisibility."
            r1.<init>(r2, r0, r10)
            throw r1
        L19a:
            F3.z$a r0 = new F3.z$a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Unsupported URI scheme ("
            r1.<init>(r3)
            java.lang.String r2 = r2.getScheme()
            r1.append(r2)
            java.lang.String r2 = "). Only android.resource is supported."
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1, r6, r5)
            throw r0
    }

    @Override // F3.f
    public final void close() throws F3.z.a {
            r5 = this;
            r0 = 0
            r5.f3817f = r0
            r1 = 2000(0x7d0, float:2.803E-42)
            r2 = 0
            java.io.FileInputStream r3 = r5.f3819h     // Catch: java.lang.Throwable -> Le java.io.IOException -> L10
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
            r5.f3819h = r0
            android.content.res.AssetFileDescriptor r3 = r5.f3818g     // Catch: java.lang.Throwable -> L1c java.io.IOException -> L1e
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
            r5.f3818g = r0
            boolean r0 = r5.f3821j
            if (r0 == 0) goto L2b
            r5.f3821j = r2
            r5.d()
        L2b:
            return
        L2c:
            F3.z$a r4 = new F3.z$a     // Catch: java.lang.Throwable -> L1c
            r4.<init>(r0, r3, r1)     // Catch: java.lang.Throwable -> L1c
            throw r4     // Catch: java.lang.Throwable -> L1c
        L32:
            r5.f3818g = r0
            boolean r0 = r5.f3821j
            if (r0 == 0) goto L3d
            r5.f3821j = r2
            r5.d()
        L3d:
            throw r1
        L3e:
            F3.z$a r4 = new F3.z$a     // Catch: java.lang.Throwable -> Le
            r4.<init>(r0, r3, r1)     // Catch: java.lang.Throwable -> Le
            throw r4     // Catch: java.lang.Throwable -> Le
        L44:
            r5.f3819h = r0
            android.content.res.AssetFileDescriptor r4 = r5.f3818g     // Catch: java.lang.Throwable -> L4e java.io.IOException -> L50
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
            r5.f3818g = r0
            boolean r0 = r5.f3821j
            if (r0 == 0) goto L5d
            r5.f3821j = r2
            r5.d()
        L5d:
            throw r3
        L5e:
            F3.z$a r4 = new F3.z$a     // Catch: java.lang.Throwable -> L4e
            r4.<init>(r0, r3, r1)     // Catch: java.lang.Throwable -> L4e
            throw r4     // Catch: java.lang.Throwable -> L4e
        L64:
            r5.f3818g = r0
            boolean r0 = r5.f3821j
            if (r0 == 0) goto L6f
            r5.f3821j = r2
            r5.d()
        L6f:
            throw r1
    }

    @Override // F3.f
    public final android.net.Uri getUri() {
            r0 = this;
            F3.n r0 = r0.f3817f
            if (r0 == 0) goto L7
            android.net.Uri r0 = r0.f3759a
            return r0
        L7:
            r0 = 0
            return r0
    }

    @Override // p509z3.InterfaceC7050m
    public final int read(byte[] r10, int r11, int r12) throws F3.z.a {
            r9 = this;
            if (r12 != 0) goto L4
            r9 = 0
            return r9
        L4:
            long r0 = r9.f3820i
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r3 = -1
            if (r2 != 0) goto Le
            goto L2d
        Le:
            r4 = -1
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            r6 = 2000(0x7d0, float:2.803E-42)
            if (r2 != 0) goto L17
            goto L1d
        L17:
            long r7 = (long) r12
            long r0 = java.lang.Math.min(r0, r7)     // Catch: java.io.IOException -> L49
            int r12 = (int) r0     // Catch: java.io.IOException -> L49
        L1d:
            java.io.FileInputStream r0 = r9.f3819h     // Catch: java.io.IOException -> L49
            int r1 = C3.d0.f1720a     // Catch: java.io.IOException -> L49
            int r10 = r0.read(r10, r11, r12)     // Catch: java.io.IOException -> L49
            if (r10 != r3) goto L3b
            long r9 = r9.f3820i
            int r9 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r9 != 0) goto L2e
        L2d:
            return r3
        L2e:
            F3.z$a r9 = new F3.z$a
            java.io.EOFException r10 = new java.io.EOFException
            r10.<init>()
            java.lang.String r11 = "End of stream reached having not read sufficient data."
            r9.<init>(r11, r10, r6)
            throw r9
        L3b:
            long r11 = r9.f3820i
            int r0 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r0 == 0) goto L45
            long r0 = (long) r10
            long r11 = r11 - r0
            r9.f3820i = r11
        L45:
            r9.c(r10)
            return r10
        L49:
            r9 = move-exception
            F3.z$a r10 = new F3.z$a
            r11 = 0
            r10.<init>(r11, r9, r6)
            throw r10
    }
}
