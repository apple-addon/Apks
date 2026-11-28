package p208jg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s {
    static {
            java.lang.String r0 = "^projects/([0-9a-zA-Z\\-\\.\\_~])+/locations/([0-9a-zA-Z\\-\\.\\_~])+/keyRings/([0-9a-zA-Z\\-\\.\\_~])+/cryptoKeys/([0-9a-zA-Z\\-\\.\\_~])+$"
            r1 = 2
            java.util.regex.Pattern.compile(r0, r1)
            java.lang.String r0 = "^projects/([0-9a-zA-Z\\-\\.\\_~])+/locations/([0-9a-zA-Z\\-\\.\\_~])+/keyRings/([0-9a-zA-Z\\-\\.\\_~])+/cryptoKeys/([0-9a-zA-Z\\-\\.\\_~])+/cryptoKeyVersions/([0-9a-zA-Z\\-\\.\\_~])+$"
            java.util.regex.Pattern.compile(r0, r1)
            return
    }

    public static void a(int r2) throws java.security.InvalidAlgorithmParameterException {
            r0 = 16
            if (r2 == r0) goto L1f
            r0 = 32
            if (r2 != r0) goto L9
            goto L1f
        L9:
            java.security.InvalidAlgorithmParameterException r0 = new java.security.InvalidAlgorithmParameterException
            int r2 = r2 * 8
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r1 = "invalid key size %d; only 128-bit and 256-bit AES keys are supported"
            java.lang.String r2 = java.lang.String.format(r1, r2)
            r0.<init>(r2)
            throw r0
        L1f:
            return
    }

    public static java.lang.String b(java.lang.String r2) {
            java.util.Locale r0 = java.util.Locale.US
            java.lang.String r0 = r2.toLowerCase(r0)
            java.lang.String r1 = "android-keystore://"
            boolean r0 = r0.startsWith(r1)
            if (r0 == 0) goto L15
            r0 = 19
            java.lang.String r2 = r2.substring(r0)
            return r2
        L15:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "key URI must start with android-keystore://"
            r2.<init>(r0)
            throw r2
    }

    public static void c(int r2) throws java.security.GeneralSecurityException {
            if (r2 < 0) goto L5
            if (r2 > 0) goto L5
            return
        L5:
            java.security.GeneralSecurityException r0 = new java.security.GeneralSecurityException
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r1 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r1}
            java.lang.String r1 = "key has version %d; only keys with version in range [0..%d] are supported"
            java.lang.String r2 = java.lang.String.format(r1, r2)
            r0.<init>(r2)
            throw r0
    }
}
