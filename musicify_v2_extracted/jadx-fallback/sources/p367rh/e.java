package p367rh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends p367rh.g implements p367rh.h {
    @Override // p367rh.h
    public final byte[] a(byte[] r3) {
            r2 = this;
            oh.h r0 = r2.f75146a
            java.lang.String r1 = r0.n()     // Catch: java.security.InvalidKeyException -> L14 java.security.NoSuchAlgorithmException -> L39
            javax.crypto.Mac r1 = javax.crypto.Mac.getInstance(r1)     // Catch: java.security.InvalidKeyException -> L14 java.security.NoSuchAlgorithmException -> L39
            java.security.Key r2 = r2.f75147b     // Catch: java.security.InvalidKeyException -> L14 java.security.NoSuchAlgorithmException -> L39
            r1.init(r2)     // Catch: java.security.InvalidKeyException -> L14 java.security.NoSuchAlgorithmException -> L39
            byte[] r2 = r1.doFinal(r3)
            return r2
        L14:
            r2 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r1 = "The specified signing key is not a valid "
            r3.<init>(r1)
            java.lang.String r0 = r0.name()
            r3.append(r0)
            java.lang.String r0 = " key: "
            r3.append(r0)
            java.lang.String r0 = r2.getMessage()
            r3.append(r0)
            java.lang.String r3 = r3.toString()
            wh.c r0 = new wh.c
            r0.<init>(r3, r2)
            throw r0
        L39:
            r2 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r1 = "Unable to obtain JCA MAC algorithm '"
            r3.<init>(r1)
            java.lang.String r0 = r0.n()
            r3.append(r0)
            java.lang.String r0 = "': "
            r3.append(r0)
            java.lang.String r0 = r2.getMessage()
            r3.append(r0)
            java.lang.String r3 = r3.toString()
            wh.c r0 = new wh.c
            r0.<init>(r3, r2)
            throw r0
    }
}
