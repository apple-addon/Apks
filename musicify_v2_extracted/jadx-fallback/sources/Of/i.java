package Of;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@android.annotation.SuppressLint({"RestrictedApi"})
public final class i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pf.g f15062c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Pf.p f15063a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f15064b;

    static {
            Pf.g r0 = new Pf.g
            java.lang.String r1 = "ReviewService"
            r0.<init>(r1)
            Of.i.f15062c = r0
            return
    }

    public i(android.content.Context r8) {
            r7 = this;
            java.lang.String r0 = "com.android.vending"
            r7.<init>()
            java.lang.String r1 = r8.getPackageName()
            r7.f15064b = r1
            Pf.g r1 = Pf.r.f15458a
            android.content.pm.PackageManager r1 = r8.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9b
            r2 = 0
            android.content.pm.ApplicationInfo r1 = r1.getApplicationInfo(r0, r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9b
            boolean r1 = r1.enabled     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9b
            if (r1 == 0) goto L9b
            android.content.pm.PackageManager r1 = r8.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9b
            r3 = 64
            android.content.pm.PackageInfo r1 = r1.getPackageInfo(r0, r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9b
            android.content.pm.Signature[] r1 = r1.signatures     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9b
            if (r1 == 0) goto L84
            int r3 = r1.length
            if (r3 != 0) goto L2c
            goto L84
        L2c:
            if (r2 >= r3) goto L9b
            r4 = r1[r2]
            byte[] r4 = r4.toByteArray()
            java.lang.String r5 = "SHA-256"
            java.security.MessageDigest r5 = java.security.MessageDigest.getInstance(r5)     // Catch: java.security.NoSuchAlgorithmException -> L48
            r5.update(r4)
            byte[] r4 = r5.digest()
            r5 = 11
            java.lang.String r4 = android.util.Base64.encodeToString(r4, r5)
            goto L4a
        L48:
            java.lang.String r4 = ""
        L4a:
            java.lang.String r5 = "8P1sW0EPJcslw7UzRsiXL64w-O50Ed-RBICtay1g24M"
            boolean r5 = r5.equals(r4)
            if (r5 != 0) goto L6f
            java.lang.String r5 = android.os.Build.TAGS
            java.lang.String r6 = "dev-keys"
            boolean r6 = r5.contains(r6)
            if (r6 != 0) goto L64
            java.lang.String r6 = "test-keys"
            boolean r5 = r5.contains(r6)
            if (r5 == 0) goto L6c
        L64:
            java.lang.String r5 = "GXWy8XF3vIml3_MfnmSmyuKBpT3B0dWbHRR_4cgq-gA"
            boolean r4 = r5.equals(r4)
            if (r4 != 0) goto L6f
        L6c:
            int r2 = r2 + 1
            goto L2c
        L6f:
            android.content.Intent r1 = new android.content.Intent
            java.lang.String r2 = "com.google.android.finsky.BIND_IN_APP_REVIEW_SERVICE"
            r1.<init>(r2)
            android.content.Intent r0 = r1.setPackage(r0)
            Pf.p r1 = new Pf.p
            Pf.g r2 = Of.i.f15062c
            r1.<init>(r8, r2, r0)
            r7.f15063a = r1
            return
        L84:
            java.lang.Object[] r7 = new java.lang.Object[r2]
            Pf.g r8 = Pf.r.f15458a
            r8.getClass()
            r0 = 5
            java.lang.String r1 = "PlayCore"
            boolean r0 = android.util.Log.isLoggable(r1, r0)
            if (r0 == 0) goto L9b
            java.lang.String r8 = r8.f15435a
            java.lang.String r0 = "Phonesky package is not signed -- possibly self-built package. Could not verify."
            Pf.g.b(r8, r0, r7)
        L9b:
            return
    }
}
