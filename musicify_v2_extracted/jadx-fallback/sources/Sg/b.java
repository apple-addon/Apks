package Sg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.lang.String[] f20640c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.SharedPreferences f20641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f20642b;

    static {
            java.lang.String r0 = "GCM"
            java.lang.String r1 = ""
            java.lang.String r2 = "*"
            java.lang.String r3 = "FCM"
            java.lang.String[] r0 = new java.lang.String[]{r2, r3, r0, r1}
            Sg.b.f20640c = r0
            return
    }

    public b(p229kg.f r4) {
            r3 = this;
            r3.<init>()
            r4.a()
            java.lang.String r0 = "com.google.android.gms.appid"
            r1 = 0
            android.content.Context r2 = r4.f62893a
            android.content.SharedPreferences r0 = r2.getSharedPreferences(r0, r1)
            r3.f20641a = r0
            r4.a()
            kg.g r0 = r4.f62895c
            java.lang.String r1 = r0.f62910e
            if (r1 == 0) goto L1b
            goto L48
        L1b:
            r4.a()
            java.lang.String r4 = "1:"
            java.lang.String r1 = r0.f62907b
            boolean r4 = r1.startsWith(r4)
            if (r4 != 0) goto L31
            java.lang.String r4 = "2:"
            boolean r4 = r1.startsWith(r4)
            if (r4 != 0) goto L31
            goto L48
        L31:
            java.lang.String r4 = ":"
            java.lang.String[] r4 = r1.split(r4)
            int r0 = r4.length
            r1 = 4
            r2 = 0
            if (r0 == r1) goto L3e
        L3c:
            r1 = r2
            goto L48
        L3e:
            r0 = 1
            r1 = r4[r0]
            boolean r4 = r1.isEmpty()
            if (r4 == 0) goto L48
            goto L3c
        L48:
            r3.f20642b = r1
            return
    }

    public final java.lang.String a() {
            r5 = this;
            android.content.SharedPreferences r0 = r5.f20641a
            monitor-enter(r0)
            android.content.SharedPreferences r5 = r5.f20641a     // Catch: java.lang.Throwable -> L10
            java.lang.String r1 = "|S||P|"
            r2 = 0
            java.lang.String r5 = r5.getString(r1, r2)     // Catch: java.lang.Throwable -> L10
            if (r5 != 0) goto L12
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            return r2
        L10:
            r5 = move-exception
            goto L53
        L12:
            r1 = 8
            byte[] r5 = android.util.Base64.decode(r5, r1)     // Catch: java.lang.Throwable -> L10 java.lang.Throwable -> L28
            java.lang.String r3 = "RSA"
            java.security.KeyFactory r3 = java.security.KeyFactory.getInstance(r3)     // Catch: java.lang.Throwable -> L10 java.lang.Throwable -> L28
            java.security.spec.X509EncodedKeySpec r4 = new java.security.spec.X509EncodedKeySpec     // Catch: java.lang.Throwable -> L10 java.lang.Throwable -> L28
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L10 java.lang.Throwable -> L28
            java.security.PublicKey r5 = r3.generatePublic(r4)     // Catch: java.lang.Throwable -> L10 java.lang.Throwable -> L28
            goto L2d
        L28:
            r5 = move-exception
            r5.toString()     // Catch: java.lang.Throwable -> L10
            r5 = r2
        L2d:
            if (r5 != 0) goto L31
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            return r2
        L31:
            byte[] r5 = r5.getEncoded()     // Catch: java.lang.Throwable -> L10
            java.lang.String r3 = "SHA1"
            java.security.MessageDigest r3 = java.security.MessageDigest.getInstance(r3)     // Catch: java.lang.Throwable -> L10 java.security.NoSuchAlgorithmException -> L51
            byte[] r5 = r3.digest(r5)     // Catch: java.lang.Throwable -> L10 java.security.NoSuchAlgorithmException -> L51
            r3 = 0
            r4 = r5[r3]     // Catch: java.lang.Throwable -> L10 java.security.NoSuchAlgorithmException -> L51
            r4 = r4 & 15
            int r4 = r4 + 112
            r4 = r4 & 255(0xff, float:3.57E-43)
            byte r4 = (byte) r4     // Catch: java.lang.Throwable -> L10 java.security.NoSuchAlgorithmException -> L51
            r5[r3] = r4     // Catch: java.lang.Throwable -> L10 java.security.NoSuchAlgorithmException -> L51
            r4 = 11
            java.lang.String r2 = android.util.Base64.encodeToString(r5, r3, r1, r4)     // Catch: java.lang.Throwable -> L10 java.security.NoSuchAlgorithmException -> L51
        L51:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            return r2
        L53:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            throw r5
    }
}
