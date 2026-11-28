package p367rh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends p367rh.g implements p367rh.h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.util.HashMap f75145c = null;

    static {
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.security.spec.MGF1ParameterSpec r4 = java.security.spec.MGF1ParameterSpec.SHA256
            java.security.spec.PSSParameterSpec r1 = new java.security.spec.PSSParameterSpec
            java.lang.String r2 = r4.getDigestAlgorithm()
            java.lang.String r3 = "MGF1"
            r5 = 32
            r6 = 1
            r1.<init>(r2, r3, r4, r5, r6)
            oh.h r2 = p307oh.h.PS256
            r0.put(r2, r1)
            java.security.spec.MGF1ParameterSpec r6 = java.security.spec.MGF1ParameterSpec.SHA384
            java.security.spec.PSSParameterSpec r3 = new java.security.spec.PSSParameterSpec
            java.lang.String r4 = r6.getDigestAlgorithm()
            java.lang.String r5 = "MGF1"
            r7 = 48
            r8 = 1
            r3.<init>(r4, r5, r6, r7, r8)
            oh.h r1 = p307oh.h.PS384
            r0.put(r1, r3)
            java.security.spec.MGF1ParameterSpec r7 = java.security.spec.MGF1ParameterSpec.SHA512
            java.security.spec.PSSParameterSpec r4 = new java.security.spec.PSSParameterSpec
            java.lang.String r5 = r7.getDigestAlgorithm()
            java.lang.String r6 = "MGF1"
            r8 = 64
            r9 = 1
            r4.<init>(r5, r6, r7, r8, r9)
            oh.h r1 = p307oh.h.PS512
            r0.put(r1, r4)
            p367rh.f.f75145c = r0
            p444vh.b.a()
            return
    }

    @Override // p367rh.h
    public final byte[] a(byte[] r3) {
            r2 = this;
            java.security.Key r0 = r2.f75147b     // Catch: java.security.SignatureException -> L13 java.security.InvalidKeyException -> L2c
            java.security.PrivateKey r0 = (java.security.PrivateKey) r0     // Catch: java.security.SignatureException -> L13 java.security.InvalidKeyException -> L2c
            java.security.Signature r2 = r2.b()     // Catch: java.security.SignatureException -> L13 java.security.InvalidKeyException -> L2c
            r2.initSign(r0)     // Catch: java.security.SignatureException -> L13 java.security.InvalidKeyException -> L2c
            r2.update(r3)     // Catch: java.security.SignatureException -> L13 java.security.InvalidKeyException -> L2c
            byte[] r2 = r2.sign()     // Catch: java.security.SignatureException -> L13 java.security.InvalidKeyException -> L2c
            return r2
        L13:
            r2 = move-exception
            wh.c r3 = new wh.c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unable to calculate signature using RSA PrivateKey. "
            r0.<init>(r1)
            java.lang.String r1 = r2.getMessage()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r3.<init>(r0, r2)
            throw r3
        L2c:
            r2 = move-exception
            wh.c r3 = new wh.c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Invalid RSA PrivateKey. "
            r0.<init>(r1)
            java.lang.String r1 = r2.getMessage()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r3.<init>(r0, r2)
            throw r3
    }

    @Override // p367rh.g
    public final java.security.Signature b() {
            r3 = this;
            java.security.Signature r0 = super.b()
            java.util.HashMap r1 = p367rh.f.f75145c
            oh.h r3 = r3.f75146a
            java.lang.Object r3 = r1.get(r3)
            java.security.spec.PSSParameterSpec r3 = (java.security.spec.PSSParameterSpec) r3
            if (r3 == 0) goto L35
            r0.setParameter(r3)     // Catch: java.security.InvalidAlgorithmParameterException -> L14
            return r0
        L14:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unsupported RSASSA-PSS parameter '"
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = "': "
            r1.append(r3)
            java.lang.String r3 = r0.getMessage()
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            wh.c r1 = new wh.c
            r1.<init>(r3, r0)
            throw r1
        L35:
            return r0
    }
}
