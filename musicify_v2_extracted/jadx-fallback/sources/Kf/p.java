package Kf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Me.d f10998d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.os.Handler f10999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.content.Context f11000b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Me.n f11001c;

    static {
            Me.d r0 = new Me.d
            java.lang.String r1 = "AgeSignalsService"
            r0.<init>(r1)
            Kf.p.f10998d = r0
            return
    }

    public p(android.content.Context r10) {
            r9 = this;
            r9.<init>()
            android.os.Handler r0 = new android.os.Handler
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r1)
            r9.f10999a = r0
            r9.f11000b = r10
            java.lang.String r0 = "Play Store package is not found."
            java.lang.String r1 = "com.android.vending"
            Me.d r2 = Me.p.f12484a
            r3 = 0
            android.content.pm.PackageManager r4 = r10.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ldc
            android.content.pm.ApplicationInfo r4 = r4.getApplicationInfo(r1, r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ldc
            boolean r4 = r4.enabled     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ldc
            if (r4 != 0) goto L2c
            java.lang.Object[] r10 = new java.lang.Object[r3]
            java.lang.String r0 = "Play Store package is disabled."
            r2.d(r0, r10)
            goto Le1
        L2c:
            android.content.pm.PackageManager r4 = r10.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld6
            r5 = 64
            android.content.pm.PackageInfo r1 = r4.getPackageInfo(r1, r5)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld6
            android.content.pm.Signature[] r0 = r1.signatures     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Ld6
            if (r0 == 0) goto Lce
            int r1 = r0.length
            if (r1 != 0) goto L3f
            goto Lce
        L3f:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r5 = r3
        L45:
            if (r5 >= r1) goto L98
            r6 = r0[r5]
            byte[] r6 = r6.toByteArray()
            java.lang.String r7 = "SHA-256"
            java.security.MessageDigest r7 = java.security.MessageDigest.getInstance(r7)     // Catch: java.security.NoSuchAlgorithmException -> L61
            r7.update(r6)
            byte[] r6 = r7.digest()
            r7 = 11
            java.lang.String r6 = android.util.Base64.encodeToString(r6, r7)
            goto L63
        L61:
            java.lang.String r6 = ""
        L63:
            r4.add(r6)
            java.lang.String r7 = "8P1sW0EPJcslw7UzRsiXL64w-O50Ed-RBICtay1g24M"
            boolean r7 = r7.equals(r6)
            if (r7 != 0) goto L8c
            java.lang.String r7 = android.os.Build.TAGS
            java.lang.String r8 = "dev-keys"
            boolean r8 = r7.contains(r8)
            if (r8 != 0) goto L80
            java.lang.String r8 = "test-keys"
            boolean r7 = r7.contains(r8)
            if (r7 == 0) goto L89
        L80:
            java.lang.String r7 = "GXWy8XF3vIml3_MfnmSmyuKBpT3B0dWbHRR_4cgq-gA"
            boolean r6 = r7.equals(r6)
            if (r6 == 0) goto L89
            goto L8c
        L89:
            int r5 = r5 + 1
            goto L45
        L8c:
            Me.n r0 = new Me.n
            android.content.Intent r1 = Kf.h.f10982a
            Me.d r2 = Kf.p.f10998d
            r0.<init>(r10, r2, r1)
            r9.f11001c = r0
            return
        L98:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.util.Iterator r0 = r4.iterator()
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Lbc
        La7:
            java.lang.Object r1 = r0.next()
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r10.append(r1)
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Lbc
            java.lang.String r1 = ", "
            r10.append(r1)
            goto La7
        Lbc:
            java.lang.String r10 = r10.toString()
            java.lang.String r0 = "Play Store package certs are not valid. Found these sha256 certs: ["
            java.lang.String r1 = "]."
            java.lang.String r10 = F9.j.c(r0, r10, r1)
            java.lang.Object[] r0 = new java.lang.Object[r3]
            r2.d(r10, r0)
            goto Le1
        Lce:
            java.lang.Object[] r10 = new java.lang.Object[r3]
            java.lang.String r0 = "Play Store package is not signed -- possibly self-built package. Could not verify."
            r2.d(r0, r10)
            goto Le1
        Ld6:
            java.lang.Object[] r10 = new java.lang.Object[r3]
            r2.d(r0, r10)
            goto Le1
        Ldc:
            java.lang.Object[] r10 = new java.lang.Object[r3]
            r2.d(r0, r10)
        Le1:
            r10 = 0
            r9.f11001c = r10
            return
    }

    public static Ve.F a(int r2) {
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            Me.d r1 = Kf.p.f10998d
            r1.a(r0)
            Kf.c r0 = new Kf.c
            r0.<init>(r2)
            Ve.F r2 = Ve.n.d(r0)
            return r2
    }

    public final boolean b() {
            r5 = this;
            r0 = 0
            android.content.Context r5 = r5.f11000b     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L1a
            android.content.pm.PackageManager r5 = r5.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L1a
            java.lang.String r1 = "com.android.vending"
            android.content.pm.PackageInfo r5 = r5.getPackageInfo(r1, r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L1a
            int r5 = r5.versionCode     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L1a
            long r1 = (long) r5
            r3 = 85222500(0x5146464, double:4.21055095E-316)
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 < 0) goto L19
            r5 = 1
            return r5
        L19:
            return r0
        L1a:
            r5 = move-exception
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.String r2 = "Phonesky not found."
            Me.d r3 = Kf.p.f10998d
            r3.b(r5, r2, r1)
            return r0
    }
}
