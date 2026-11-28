package p367rh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.nio.charset.Charset f75140c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p367rh.g f75141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p406th.g<byte[], java.lang.String> f75142b;

    static {
            java.lang.String r0 = "US-ASCII"
            java.nio.charset.Charset r0 = java.nio.charset.Charset.forName(r0)
            p367rh.a.f75140c = r0
            return
    }

    public a(p307oh.h r3, java.security.Key r4, p406th.g<byte[], java.lang.String> r5) {
            r2 = this;
            r2.<init>()
            java.lang.String r0 = "Base64Url Encoder cannot be null."
            E1.M.n(r5, r0)
            r2.f75142b = r5
            java.lang.String r5 = "SignatureAlgorithm cannot be null."
            E1.M.n(r3, r5)
            java.lang.String r5 = "Signing Key cannot be null."
            E1.M.n(r4, r5)
            int[] r5 = p367rh.b.f75143a
            int r0 = r3.ordinal()
            r5 = r5[r0]
            switch(r5) {
                case 1: goto Lac;
                case 2: goto Lac;
                case 3: goto Lac;
                case 4: goto L74;
                case 5: goto L74;
                case 6: goto L74;
                case 7: goto L74;
                case 8: goto L74;
                case 9: goto L74;
                case 10: goto L3c;
                case 11: goto L3c;
                case 12: goto L3c;
                default: goto L1f;
            }
        L1f:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "The '"
            r4.<init>(r5)
            java.lang.String r3 = r3.name()
            r4.append(r3)
            java.lang.String r3 = "' algorithm cannot be used for signing."
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r2.<init>(r3)
            throw r2
        L3c:
            rh.d r5 = new rh.d
            r5.<init>(r4, r3)
            boolean r3 = r3.p()
            java.lang.String r0 = "SignatureAlgorithm must be an Elliptic Curve algorithm."
            E1.M.m(r0, r3)
            boolean r3 = r4 instanceof java.security.PrivateKey
            if (r3 == 0) goto L53
            boolean r3 = r4 instanceof java.security.interfaces.ECKey
            if (r3 == 0) goto L53
            goto Lc7
        L53:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Elliptic Curve signatures must be computed using an EC PrivateKey.  The specified key of type "
            r2.<init>(r3)
            java.lang.Class r3 = r4.getClass()
            java.lang.String r3 = r3.getName()
            r2.append(r3)
            java.lang.String r3 = " is not an EC PrivateKey."
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            r3.<init>(r2)
            throw r3
        L74:
            rh.f r5 = new rh.f
            r5.<init>(r4, r3)
            boolean r3 = r3.s()
            java.lang.String r0 = "SignatureAlgorithm must be an RSASSA or RSASSA-PSS algorithm."
            E1.M.m(r0, r3)
            boolean r3 = r4 instanceof java.security.PrivateKey
            if (r3 == 0) goto L8b
            boolean r3 = r4 instanceof java.security.interfaces.RSAKey
            if (r3 == 0) goto L8b
            goto Lc7
        L8b:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "RSA signatures must be computed using an RSA PrivateKey.  The specified key of type "
            r2.<init>(r3)
            java.lang.Class r3 = r4.getClass()
            java.lang.String r3 = r3.getName()
            r2.append(r3)
            java.lang.String r3 = " is not an RSA PrivateKey."
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            r3.<init>(r2)
            throw r3
        Lac:
            rh.e r5 = new rh.e
            r5.<init>(r4, r3)
            boolean r0 = r3.q()
            java.lang.String r1 = "SignatureAlgorithm must be a HMAC SHA algorithm."
            E1.M.m(r1, r0)
            boolean r3 = r3.q()
            java.lang.String r0 = "The MacSigner only supports HMAC signature algorithms."
            E1.M.m(r0, r3)
            boolean r3 = r4 instanceof javax.crypto.SecretKey
            if (r3 == 0) goto Lca
        Lc7:
            r2.f75141a = r5
            return
        Lca:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "MAC signatures must be computed and verified using a SecretKey.  The specified key of type "
            r2.<init>(r3)
            java.lang.Class r3 = r4.getClass()
            java.lang.String r3 = r3.getName()
            r2.append(r3)
            java.lang.String r3 = " is not a SecretKey."
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            r3.<init>(r2)
            throw r3
    }
}
