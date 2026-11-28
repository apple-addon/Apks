package p367rh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p307oh.h f75146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.security.Key f75147b;

    static {
            java.security.SecureRandom r0 = new java.security.SecureRandom
            r0.<init>()
            r1 = 64
            byte[] r1 = new byte[r1]
            r0.nextBytes(r1)
            return
    }

    public g(java.security.Key r2, p307oh.h r3) {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "SignatureAlgorithm cannot be null."
            E1.M.n(r3, r0)
            java.lang.String r0 = "Key cannot be null."
            E1.M.n(r2, r0)
            r1.f75146a = r3
            r1.f75147b = r2
            return
    }

    public java.security.Signature b() {
            r3 = this;
            oh.h r3 = r3.f75146a
            java.lang.String r0 = r3.n()     // Catch: java.security.NoSuchAlgorithmException -> Lb
            java.security.Signature r3 = java.security.Signature.getInstance(r0)     // Catch: java.security.NoSuchAlgorithmException -> Lb
            return r3
        Lb:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unavailable "
            r1.<init>(r2)
            java.lang.String r2 = r3.g()
            r1.append(r2)
            java.lang.String r2 = " Signature algorithm '"
            r1.append(r2)
            java.lang.String r2 = r3.n()
            r1.append(r2)
            java.lang.String r2 = "'."
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            boolean r3 = r3.r()
            if (r3 != 0) goto L3f
            boolean r3 = p444vh.b.f77884b
            if (r3 != 0) goto L3f
            java.lang.String r3 = " This is not a standard JDK algorithm. Try including BouncyCastle in the runtime classpath."
            java.lang.String r1 = A.c.d(r1, r3)
        L3f:
            wh.c r3 = new wh.c
            r3.<init>(r1, r0)
            throw r3
    }
}
