package p473x8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {
    public static java.lang.String a(java.lang.String r6, java.lang.String r7) throws javax.crypto.IllegalBlockSizeException, javax.crypto.BadPaddingException, java.security.NoSuchAlgorithmException, java.lang.IllegalArgumentException {
            java.lang.String r0 = "input"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r7, r0)
            r0 = 2
            byte[] r6 = android.util.Base64.decode(r6, r0)
            kotlin.jvm.internal.l.d(r6)
            int r1 = r6.length
            r2 = 16
            byte[] r1 = p242la.C5335f0.m(r6, r2, r1)
            r3 = 0
            byte[] r6 = p242la.C5335f0.m(r6, r3, r2)
            java.lang.String r3 = "AES/CBC/PKCS5Padding"
            javax.crypto.Cipher r3 = javax.crypto.Cipher.getInstance(r3)
            java.nio.charset.Charset r4 = Gj.C1150b.f5517b
            byte[] r7 = r7.getBytes(r4)
            java.lang.String r5 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r7, r5)
            byte[] r7 = java.util.Arrays.copyOf(r7, r2)
            java.lang.String r2 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r7, r2)
            javax.crypto.spec.SecretKeySpec r2 = new javax.crypto.spec.SecretKeySpec
            java.lang.String r5 = "AES"
            r2.<init>(r7, r5)
            javax.crypto.spec.IvParameterSpec r7 = new javax.crypto.spec.IvParameterSpec
            r7.<init>(r6)
            r3.init(r0, r2, r7)
            byte[] r6 = r3.doFinal(r1)
            java.lang.String r7 = new java.lang.String
            kotlin.jvm.internal.l.d(r6)
            r7.<init>(r6, r4)
            return r7
    }

    public static java.lang.String b(java.lang.String r5, java.lang.String r6) throws javax.crypto.IllegalBlockSizeException, javax.crypto.BadPaddingException, java.security.NoSuchAlgorithmException {
            java.lang.String r0 = "input"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "AES/CBC/PKCS5Padding"
            javax.crypto.Cipher r0 = javax.crypto.Cipher.getInstance(r0)
            java.nio.charset.Charset r1 = Gj.C1150b.f5517b
            byte[] r6 = r6.getBytes(r1)
            java.lang.String r2 = "getBytes(...)"
            kotlin.jvm.internal.l.f(r6, r2)
            r3 = 16
            byte[] r6 = java.util.Arrays.copyOf(r6, r3)
            java.lang.String r3 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r6, r3)
            javax.crypto.spec.SecretKeySpec r3 = new javax.crypto.spec.SecretKeySpec
            java.lang.String r4 = "AES"
            r3.<init>(r6, r4)
            r6 = 1
            r0.init(r6, r3)
            byte[] r5 = r5.getBytes(r1)
            kotlin.jvm.internal.l.f(r5, r2)
            byte[] r5 = r0.doFinal(r5)
            byte[] r6 = r0.getIV()
            java.lang.String r0 = "getIV(...)"
            kotlin.jvm.internal.l.f(r6, r0)
            kotlin.jvm.internal.l.d(r5)
            int r0 = r6.length
            int r1 = r5.length
            int r2 = r0 + r1
            byte[] r6 = java.util.Arrays.copyOf(r6, r2)
            r2 = 0
            java.lang.System.arraycopy(r5, r2, r6, r0, r1)
            kotlin.jvm.internal.l.d(r6)
            r5 = 2
            java.lang.String r5 = android.util.Base64.encodeToString(r6, r5)
            java.lang.String r6 = "encodeToString(...)"
            kotlin.jvm.internal.l.f(r5, r6)
            return r5
    }
}
