package p206je;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static p206je.j f61161c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f61162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile java.lang.String f61163b;

    public j(android.content.Context r1) {
            r0 = this;
            r0.<init>()
            android.content.Context r1 = r1.getApplicationContext()
            r0.f61162a = r1
            return
    }

    public static p206je.j a(android.content.Context r3) {
            p283ne.C5538m.h(r3)
            java.lang.Class<je.j> r0 = p206je.j.class
            monitor-enter(r0)
            je.j r1 = p206je.j.f61161c     // Catch: java.lang.Throwable -> L26
            if (r1 != 0) goto L2a
            je.s r1 = p206je.z.f61180a     // Catch: java.lang.Throwable -> L26
            java.lang.Class<je.z> r1 = p206je.z.class
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L26
            android.content.Context r2 = p206je.z.f61184e     // Catch: java.lang.Throwable -> L1b
            if (r2 != 0) goto L1d
            android.content.Context r2 = r3.getApplicationContext()     // Catch: java.lang.Throwable -> L1b
            p206je.z.f61184e = r2     // Catch: java.lang.Throwable -> L1b
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L26
            goto L1e
        L1b:
            r3 = move-exception
            goto L28
        L1d:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L26
        L1e:
            je.j r1 = new je.j     // Catch: java.lang.Throwable -> L26
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L26
            p206je.j.f61161c = r1     // Catch: java.lang.Throwable -> L26
            goto L2a
        L26:
            r3 = move-exception
            goto L2e
        L28:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1b
            throw r3     // Catch: java.lang.Throwable -> L26
        L2a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L26
            je.j r3 = p206je.j.f61161c
            return r3
        L2e:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L26
            throw r3
    }

    @java.lang.Deprecated
    public static final boolean c(android.content.pm.PackageInfo r12, boolean r13) {
            r0 = 1
            r1 = 0
            if (r12 != 0) goto L6
            goto Le6
        L6:
            if (r13 == 0) goto L29
            java.lang.String r2 = r12.packageName
            java.lang.String r3 = "com.android.vending"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L1c
            java.lang.String r2 = r12.packageName
            java.lang.String r3 = "com.google.android.gms"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L29
        L1c:
            android.content.pm.ApplicationInfo r13 = r12.applicationInfo
            if (r13 != 0) goto L22
        L20:
            r13 = r1
            goto L29
        L22:
            int r13 = r13.flags
            r13 = r13 & 129(0x81, float:1.81E-43)
            if (r13 == 0) goto L20
            r13 = r0
        L29:
            if (r13 == 0) goto L2e
            Ie.h r2 = p206je.y.f61179c     // Catch: java.lang.IllegalArgumentException -> Lce
            goto L30
        L2e:
            Ie.h r2 = p206je.y.f61178b     // Catch: java.lang.IllegalArgumentException -> Lce
        L30:
            android.content.pm.SigningInfo r3 = r12.signingInfo     // Catch: java.lang.IllegalArgumentException -> Lce
            if (r3 == 0) goto L90
            boolean r4 = r3.hasMultipleSigners()     // Catch: java.lang.IllegalArgumentException -> Lce
            if (r4 != 0) goto L90
            android.content.pm.Signature[] r4 = r3.getSigningCertificateHistory()     // Catch: java.lang.IllegalArgumentException -> Lce
            if (r4 != 0) goto L41
            goto L90
        L41:
            Ie.c r4 = Ie.f.f7624b     // Catch: java.lang.IllegalArgumentException -> Lce
            r4 = 4
            java.lang.Object[] r4 = new java.lang.Object[r4]     // Catch: java.lang.IllegalArgumentException -> Lce
            android.content.pm.Signature[] r3 = r3.getSigningCertificateHistory()     // Catch: java.lang.IllegalArgumentException -> Lce
            int r5 = r3.length     // Catch: java.lang.IllegalArgumentException -> Lce
            r6 = r1
            r7 = r6
        L4d:
            if (r6 >= r5) goto L85
            r8 = r3[r6]     // Catch: java.lang.IllegalArgumentException -> Lce
            byte[] r8 = r8.toByteArray()     // Catch: java.lang.IllegalArgumentException -> Lce
            r8.getClass()     // Catch: java.lang.IllegalArgumentException -> Lce
            int r9 = r4.length     // Catch: java.lang.IllegalArgumentException -> Lce
            int r10 = r7 + 1
            if (r10 < 0) goto L7d
            if (r10 > r9) goto L61
            r11 = r9
            goto L71
        L61:
            int r11 = r9 >> 1
            int r11 = r11 + r9
            int r11 = r11 + r0
            if (r11 >= r10) goto L6c
            int r11 = java.lang.Integer.highestOneBit(r7)     // Catch: java.lang.IllegalArgumentException -> Lce
            int r11 = r11 + r11
        L6c:
            if (r11 >= 0) goto L71
            r11 = 2147483647(0x7fffffff, float:NaN)
        L71:
            if (r11 > r9) goto L74
            goto L78
        L74:
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r4, r11)     // Catch: java.lang.IllegalArgumentException -> Lce
        L78:
            r4[r7] = r8     // Catch: java.lang.IllegalArgumentException -> Lce
            int r6 = r6 + r0
            r7 = r10
            goto L4d
        L7d:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException     // Catch: java.lang.IllegalArgumentException -> Lce
            java.lang.String r3 = "cannot store more than Integer.MAX_VALUE elements"
            r2.<init>(r3)     // Catch: java.lang.IllegalArgumentException -> Lce
            throw r2     // Catch: java.lang.IllegalArgumentException -> Lce
        L85:
            if (r7 != 0) goto L8a
            Ie.h r3 = Ie.h.f7625e     // Catch: java.lang.IllegalArgumentException -> Lce
            goto L94
        L8a:
            Ie.h r3 = new Ie.h     // Catch: java.lang.IllegalArgumentException -> Lce
            r3.<init>(r7, r4)     // Catch: java.lang.IllegalArgumentException -> Lce
            goto L94
        L90:
            Ie.c r3 = Ie.f.f7624b     // Catch: java.lang.IllegalArgumentException -> Lce
            Ie.h r3 = Ie.h.f7625e     // Catch: java.lang.IllegalArgumentException -> Lce
        L94:
            boolean r4 = r3.isEmpty()     // Catch: java.lang.IllegalArgumentException -> Lce
            if (r4 != 0) goto Lc6
            Ie.f r3 = r3.n()     // Catch: java.lang.IllegalArgumentException -> Lce
            int r4 = r3.size()     // Catch: java.lang.IllegalArgumentException -> Lce
            r5 = r1
        La3:
            if (r5 >= r4) goto Le6
            java.lang.Object r6 = r3.get(r5)     // Catch: java.lang.IllegalArgumentException -> Lce
            byte[] r6 = (byte[]) r6     // Catch: java.lang.IllegalArgumentException -> Lce
            Ie.c r7 = r2.r(r1)     // Catch: java.lang.IllegalArgumentException -> Lce
        Laf:
            boolean r8 = r7.hasNext()     // Catch: java.lang.IllegalArgumentException -> Lce
            int r9 = r5 + 1
            if (r8 == 0) goto Lc4
            java.lang.Object r8 = r7.next()     // Catch: java.lang.IllegalArgumentException -> Lce
            byte[] r8 = (byte[]) r8     // Catch: java.lang.IllegalArgumentException -> Lce
            boolean r8 = java.util.Arrays.equals(r6, r8)     // Catch: java.lang.IllegalArgumentException -> Lce
            if (r8 == 0) goto Laf
            goto Le5
        Lc4:
            r5 = r9
            goto La3
        Lc6:
            java.lang.String r2 = "Unable to obtain package certificate history."
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException     // Catch: java.lang.IllegalArgumentException -> Lce
            r3.<init>(r2)     // Catch: java.lang.IllegalArgumentException -> Lce
            throw r3     // Catch: java.lang.IllegalArgumentException -> Lce
        Lce:
            if (r13 == 0) goto Ld7
            je.u[] r13 = p206je.y.f61177a
            je.u r12 = d(r12, r13)
            goto Le3
        Ld7:
            je.u[] r13 = p206je.y.f61177a
            r13 = r13[r1]
            je.u[] r13 = new p206je.u[]{r13}
            je.u r12 = d(r12, r13)
        Le3:
            if (r12 == 0) goto Le6
        Le5:
            return r0
        Le6:
            return r1
    }

    public static p206je.u d(android.content.pm.PackageInfo r3, p206je.u... r4) {
            android.content.pm.Signature[] r0 = r3.signatures
            r1 = 0
            if (r0 != 0) goto L6
            goto L2a
        L6:
            int r0 = r0.length
            r2 = 1
            if (r0 == r2) goto Lb
            return r1
        Lb:
            je.v r0 = new je.v
            android.content.pm.Signature[] r3 = r3.signatures
            r2 = 0
            r3 = r3[r2]
            byte[] r3 = r3.toByteArray()
            r0.<init>(r3)
        L19:
            int r3 = r4.length
            if (r2 >= r3) goto L2a
            r3 = r4[r2]
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L27
            r3 = r4[r2]
            return r3
        L27:
            int r2 = r2 + 1
            goto L19
        L2a:
            return r1
    }

    public final boolean b(int r18) {
            r17 = this;
            r1 = r17
            r2 = 1
            android.content.Context r0 = r1.f61162a
            android.content.pm.PackageManager r0 = r0.getPackageManager()
            r3 = r18
            java.lang.String[] r3 = r0.getPackagesForUid(r3)
            if (r3 == 0) goto L168
            int r4 = r3.length
            if (r4 != 0) goto L16
            goto L168
        L16:
            r5 = 0
            r6 = 0
            r7 = r5
            r0 = r6
        L1a:
            if (r7 >= r4) goto L164
            r9 = r3[r7]
            java.lang.String r0 = "null pkg"
            if (r9 != 0) goto L28
            je.H r0 = p206je.H.b(r0)
            goto L15c
        L28:
            java.lang.String r8 = r1.f61163b
            boolean r8 = r9.equals(r8)
            if (r8 != 0) goto L15a
            je.s r8 = p206je.z.f61180a
            android.os.StrictMode$ThreadPolicy r8 = android.os.StrictMode.allowThreadDiskReads()
            p206je.z.a()     // Catch: java.lang.Throwable -> Lcd java.lang.Throwable -> Ld2
            ne.L r10 = p206je.z.f61182c     // Catch: java.lang.Throwable -> Lcd java.lang.Throwable -> Ld2
            boolean r10 = r10.h()     // Catch: java.lang.Throwable -> Lcd java.lang.Throwable -> Ld2
            android.os.StrictMode.setThreadPolicy(r8)
            if (r10 == 0) goto Ld5
            android.content.Context r0 = r1.f61162a
            boolean r10 = p206je.i.a(r0)
            android.os.StrictMode$ThreadPolicy r16 = android.os.StrictMode.allowThreadDiskReads()
            java.lang.String r8 = "module init: "
            android.content.Context r0 = p206je.z.f61184e     // Catch: java.lang.Throwable -> L93
            p283ne.C5538m.h(r0)     // Catch: java.lang.Throwable -> L93
            p206je.z.a()     // Catch: java.lang.Throwable -> L93 com.google.android.gms.dynamite.DynamiteModule.a -> Lb3
            android.content.Context r0 = p206je.z.f61184e     // Catch: java.lang.Throwable -> L93
            p283ne.C5538m.h(r0)     // Catch: java.lang.Throwable -> L93
            android.content.Context r0 = p206je.z.f61184e     // Catch: java.lang.Throwable -> L93
            je.A r8 = new je.A     // Catch: java.lang.Throwable -> L93
            ve.b r12 = new ve.b     // Catch: java.lang.Throwable -> L93
            r12.<init>(r0)     // Catch: java.lang.Throwable -> L93
            r14 = 1
            r15 = 0
            r11 = 0
            r13 = 0
            r8.<init>(r9, r10, r11, r12, r13, r14, r15)     // Catch: java.lang.Throwable -> L93
            ne.L r0 = p206je.z.f61182c     // Catch: java.lang.Throwable -> L93 android.os.RemoteException -> Lab
            je.C r0 = r0.F0(r8)     // Catch: java.lang.Throwable -> L93 android.os.RemoteException -> Lab
            boolean r8 = r0.f61124a     // Catch: java.lang.Throwable -> L93
            if (r8 == 0) goto L82
            int r0 = r0.f61127d     // Catch: java.lang.Throwable -> L93
            D1.c.z(r0)     // Catch: java.lang.Throwable -> L93
            je.H r0 = new je.H     // Catch: java.lang.Throwable -> L93
            r0.<init>(r2, r6, r6)     // Catch: java.lang.Throwable -> L93
            goto Lc4
        L82:
            java.lang.String r8 = r0.f61125b     // Catch: java.lang.Throwable -> L93
            int r10 = r0.f61126c     // Catch: java.lang.Throwable -> L93
            int r10 = Re.C1906e.f(r10)     // Catch: java.lang.Throwable -> L93
            r11 = 4
            if (r10 != r11) goto L95
            android.content.pm.PackageManager$NameNotFoundException r10 = new android.content.pm.PackageManager$NameNotFoundException     // Catch: java.lang.Throwable -> L93
            r10.<init>()     // Catch: java.lang.Throwable -> L93
            goto L96
        L93:
            r0 = move-exception
            goto Lc9
        L95:
            r10 = r6
        L96:
            java.lang.String r11 = "error checking package certificate"
            if (r8 != 0) goto L9b
            r8 = r11
        L9b:
            int r11 = r0.f61127d     // Catch: java.lang.Throwable -> L93
            D1.c.z(r11)     // Catch: java.lang.Throwable -> L93
            int r0 = r0.f61126c     // Catch: java.lang.Throwable -> L93
            Re.C1906e.f(r0)     // Catch: java.lang.Throwable -> L93
            je.H r0 = new je.H     // Catch: java.lang.Throwable -> L93
            r0.<init>(r5, r8, r10)     // Catch: java.lang.Throwable -> L93
            goto Lc4
        Lab:
            r0 = move-exception
            java.lang.String r8 = "module call"
            je.H r0 = p206je.H.c(r8, r0)     // Catch: java.lang.Throwable -> L93
            goto Lc4
        Lb3:
            r0 = move-exception
            java.lang.String r10 = r0.getMessage()     // Catch: java.lang.Throwable -> L93
            java.lang.String r10 = java.lang.String.valueOf(r10)     // Catch: java.lang.Throwable -> L93
            java.lang.String r8 = r8.concat(r10)     // Catch: java.lang.Throwable -> L93
            je.H r0 = p206je.H.c(r8, r0)     // Catch: java.lang.Throwable -> L93
        Lc4:
            android.os.StrictMode.setThreadPolicy(r16)
            goto L147
        Lc9:
            android.os.StrictMode.setThreadPolicy(r16)
            throw r0
        Lcd:
            r0 = move-exception
            android.os.StrictMode.setThreadPolicy(r8)
            throw r0
        Ld2:
            android.os.StrictMode.setThreadPolicy(r8)
        Ld5:
            android.content.Context r8 = r1.f61162a     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L14e
            android.content.pm.PackageManager r8 = r8.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L14e
            r10 = 134217792(0x8000040, float:3.8518893E-34)
            android.content.pm.PackageInfo r8 = r8.getPackageInfo(r9, r10)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L14e
            android.content.Context r10 = r1.f61162a
            boolean r10 = p206je.i.a(r10)
            if (r8 != 0) goto Lef
            je.H r0 = p206je.H.b(r0)
            goto L147
        Lef:
            android.content.pm.Signature[] r0 = r8.signatures
            if (r0 == 0) goto L141
            int r0 = r0.length
            if (r0 == r2) goto Lf7
            goto L141
        Lf7:
            je.v r0 = new je.v
            android.content.pm.Signature[] r11 = r8.signatures
            r11 = r11[r5]
            byte[] r11 = r11.toByteArray()
            r0.<init>(r11)
            java.lang.String r11 = r8.packageName
            android.os.StrictMode$ThreadPolicy r12 = android.os.StrictMode.allowThreadDiskReads()
            je.H r10 = p206je.z.b(r11, r0, r10, r5)     // Catch: java.lang.Throwable -> L13c
            android.os.StrictMode.setThreadPolicy(r12)
            boolean r12 = r10.f61135a
            if (r12 == 0) goto L13a
            android.content.pm.ApplicationInfo r8 = r8.applicationInfo
            if (r8 == 0) goto L13a
            int r8 = r8.flags
            r8 = r8 & 2
            if (r8 == 0) goto L13a
            android.os.StrictMode$ThreadPolicy r8 = android.os.StrictMode.allowThreadDiskReads()
            je.H r0 = p206je.z.b(r11, r0, r5, r2)     // Catch: java.lang.Throwable -> L135
            android.os.StrictMode.setThreadPolicy(r8)
            boolean r0 = r0.f61135a
            if (r0 == 0) goto L13a
            java.lang.String r0 = "debuggable release cert app rejected"
            je.H r0 = p206je.H.b(r0)
            goto L147
        L135:
            r0 = move-exception
            android.os.StrictMode.setThreadPolicy(r8)
            throw r0
        L13a:
            r0 = r10
            goto L147
        L13c:
            r0 = move-exception
            android.os.StrictMode.setThreadPolicy(r12)
            throw r0
        L141:
            java.lang.String r0 = "single cert required"
            je.H r0 = p206je.H.b(r0)
        L147:
            boolean r8 = r0.f61135a
            if (r8 == 0) goto L15c
            r1.f61163b = r9
            goto L15c
        L14e:
            r0 = move-exception
            java.lang.String r8 = "no pkg "
            java.lang.String r8 = r8.concat(r9)
            je.H r0 = p206je.H.c(r8, r0)
            goto L15c
        L15a:
            je.H r0 = p206je.H.f61134c
        L15c:
            boolean r8 = r0.f61135a
            if (r8 == 0) goto L161
            goto L16e
        L161:
            int r7 = r7 + r2
            goto L1a
        L164:
            p283ne.C5538m.h(r0)
            goto L16e
        L168:
            java.lang.String r0 = "no pkgs"
            je.H r0 = p206je.H.b(r0)
        L16e:
            boolean r1 = r0.f61135a
            if (r1 != 0) goto L186
            java.lang.String r1 = "GoogleCertificatesRslt"
            r2 = 3
            boolean r1 = android.util.Log.isLoggable(r1, r2)
            if (r1 == 0) goto L186
            java.lang.Exception r1 = r0.f61136b
            if (r1 == 0) goto L183
            r0.a()
            goto L186
        L183:
            r0.a()
        L186:
            boolean r0 = r0.f61135a
            return r0
    }
}
