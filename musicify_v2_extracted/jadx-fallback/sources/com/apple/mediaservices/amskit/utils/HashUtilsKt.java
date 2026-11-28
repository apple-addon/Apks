package com.apple.mediaservices.amskit.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0006\u001a \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0000\u001a\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"AES_KEY_SIZE", "", "AES_IV_SIZE", "ase256cbc", "", "encryptedData", "key", "iv", "hmacSha256", "data", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class HashUtilsKt {
    private static final int AES_IV_SIZE = 16;
    private static final int AES_KEY_SIZE = 32;

    public static final byte[] ase256cbc(byte[] r3, byte[] r4, byte[] r5) {
            java.lang.String r0 = "encryptedData"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "iv"
            kotlin.jvm.internal.l.g(r5, r0)
            int r0 = r4.length
            r1 = 32
            if (r0 != r1) goto L4d
            int r0 = r5.length
            r1 = 16
            if (r0 != r1) goto L39
            java.lang.String r0 = "AES/CBC/PKCS5Padding"
            javax.crypto.Cipher r0 = javax.crypto.Cipher.getInstance(r0)
            javax.crypto.spec.SecretKeySpec r1 = new javax.crypto.spec.SecretKeySpec
            java.lang.String r2 = "AES"
            r1.<init>(r4, r2)
            javax.crypto.spec.IvParameterSpec r4 = new javax.crypto.spec.IvParameterSpec
            r4.<init>(r5)
            r5 = 2
            r0.init(r5, r1, r4)
            byte[] r3 = r0.doFinal(r3)
            java.lang.String r4 = "doFinal(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            return r3
        L39:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "Invalid IV length: "
            r4.<init>(r0)
            int r5 = r5.length
            java.lang.String r0 = " (expected 16 bytes)"
            java.lang.String r4 = G8.m.b(r5, r0, r4)
            r3.<init>(r4)
            throw r3
        L4d:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "Invalid key length: "
            r5.<init>(r0)
            int r4 = r4.length
            java.lang.String r0 = " (expected 32 bytes)"
            java.lang.String r4 = G8.m.b(r4, r0, r5)
            r3.<init>(r4)
            throw r3
    }

    public static final byte[] hmacSha256(byte[] r3, byte[] r4) {
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "data"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "HmacSHA256"
            javax.crypto.Mac r1 = javax.crypto.Mac.getInstance(r0)
            javax.crypto.spec.SecretKeySpec r2 = new javax.crypto.spec.SecretKeySpec
            r2.<init>(r3, r0)
            r1.init(r2)
            byte[] r3 = r1.doFinal(r4)
            java.lang.String r4 = "doFinal(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            return r3
    }
}
