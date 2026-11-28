package Mf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends Rf.C {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f12494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Mf.p f12495c;

    public i(Mf.p r1, Ve.l r2, android.content.Context r3) {
            r0 = this;
            r0.f12494b = r3
            java.util.Objects.requireNonNull(r1)
            r0.f12495c = r1
            r0.<init>(r2)
            return
    }

    @Override // Rf.C
    public final void b() {
            r12 = this;
            android.content.Context r0 = r12.f12494b
            Mf.p r12 = r12.f12495c
            Ve.l r12 = r12.f12513c
            Rf.B r1 = Rf.C2020f.f18272a
            r1 = 0
            android.content.pm.PackageManager r0 = r0.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lcd
            java.lang.String r2 = "com.android.vending"
            r3 = 64
            android.content.pm.PackageInfo r0 = r0.getPackageInfo(r2, r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lcd
            android.content.pm.ApplicationInfo r2 = r0.applicationInfo
            if (r2 == 0) goto Lcd
            boolean r2 = r2.enabled
            if (r2 == 0) goto Lcd
            android.content.pm.Signature[] r2 = r0.signatures
            Rf.B r3 = Rf.C2020f.f18272a
            java.lang.String r4 = "PlayCore"
            r5 = 5
            if (r2 == 0) goto Lbb
            int r6 = r2.length
            if (r6 != 0) goto L2b
            goto Lbb
        L2b:
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            r8 = r1
        L31:
            if (r8 >= r6) goto L7a
            r9 = r2[r8]
            byte[] r9 = r9.toByteArray()
            java.lang.String r10 = "SHA-256"
            java.security.MessageDigest r10 = java.security.MessageDigest.getInstance(r10)     // Catch: java.security.NoSuchAlgorithmException -> L4d
            r10.update(r9)
            byte[] r9 = r10.digest()
            r10 = 11
            java.lang.String r9 = android.util.Base64.encodeToString(r9, r10)
            goto L4f
        L4d:
            java.lang.String r9 = ""
        L4f:
            r7.add(r9)
            java.lang.String r10 = "8P1sW0EPJcslw7UzRsiXL64w-O50Ed-RBICtay1g24M"
            boolean r10 = r10.equals(r9)
            if (r10 != 0) goto L77
            java.lang.String r10 = android.os.Build.TAGS
            java.lang.String r11 = "dev-keys"
            boolean r11 = r10.contains(r11)
            if (r11 != 0) goto L6c
            java.lang.String r11 = "test-keys"
            boolean r10 = r10.contains(r11)
            if (r10 == 0) goto L74
        L6c:
            java.lang.String r10 = "GXWy8XF3vIml3_MfnmSmyuKBpT3B0dWbHRR_4cgq-gA"
            boolean r9 = r10.equals(r9)
            if (r9 != 0) goto L77
        L74:
            int r8 = r8 + 1
            goto L31
        L77:
            int r1 = r0.versionCode
            goto Lcd
        L7a:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.util.Iterator r2 = r7.iterator()
            boolean r6 = r2.hasNext()
            if (r6 == 0) goto L9e
        L89:
            java.lang.Object r6 = r2.next()
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            r0.append(r6)
            boolean r6 = r2.hasNext()
            if (r6 == 0) goto L9e
            java.lang.String r6 = ", "
            r0.append(r6)
            goto L89
        L9e:
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "Play Store package certs are not valid. Found these sha256 certs: ["
            java.lang.String r6 = "]."
            java.lang.String r0 = F9.j.c(r2, r0, r6)
            java.lang.Object[] r2 = new java.lang.Object[r1]
            r3.getClass()
            boolean r4 = android.util.Log.isLoggable(r4, r5)
            if (r4 == 0) goto Lcd
            java.lang.String r3 = r3.f18247a
            Rf.B.c(r3, r0, r2)
            goto Lcd
        Lbb:
            java.lang.Object[] r0 = new java.lang.Object[r1]
            r3.getClass()
            boolean r2 = android.util.Log.isLoggable(r4, r5)
            if (r2 == 0) goto Lcd
            java.lang.String r2 = r3.f18247a
            java.lang.String r3 = "Play Store package is not signed -- possibly self-built package. Could not verify."
            Rf.B.c(r2, r3, r0)
        Lcd:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            r12.d(r0)
            return
    }
}
