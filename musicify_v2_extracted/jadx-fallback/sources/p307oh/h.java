package p307oh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum h extends java.lang.Enum<p307oh.h> {
    private static final /* synthetic */ p307oh.h[] $VALUES = null;
    public static final p307oh.h ES256 = null;
    public static final p307oh.h ES384 = null;
    public static final p307oh.h ES512 = null;
    public static final p307oh.h HS256 = null;
    public static final p307oh.h HS384 = null;
    public static final p307oh.h HS512 = null;
    public static final p307oh.h NONE = null;
    private static final java.util.List<p307oh.h> PREFERRED_EC_ALGS = null;
    private static final java.util.List<p307oh.h> PREFERRED_HMAC_ALGS = null;
    public static final p307oh.h PS256 = null;
    public static final p307oh.h PS384 = null;
    public static final p307oh.h PS512 = null;
    public static final p307oh.h RS256 = null;
    public static final p307oh.h RS384 = null;
    public static final p307oh.h RS512 = null;
    private final java.lang.String description;
    private final int digestLength;
    private final java.lang.String familyName;
    private final java.lang.String jcaName;
    private final boolean jdkStandard;
    private final int minKeyLength;

    @java.lang.Deprecated
    private final java.lang.String pkcs12Name;
    private final java.lang.String value;

    static {
            oh.h r0 = new oh.h
            java.lang.String r1 = "NONE"
            r2 = 0
            java.lang.String r3 = "none"
            java.lang.String r4 = "No digital signature or MAC performed"
            java.lang.String r5 = "None"
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = r6
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            p307oh.h.NONE = r0
            oh.h r1 = new oh.h
            r10 = 256(0x100, float:3.59E-43)
            java.lang.String r11 = "1.2.840.113549.2.9"
            java.lang.String r2 = "HS256"
            r3 = 1
            java.lang.String r4 = "HS256"
            java.lang.String r5 = "HMAC using SHA-256"
            java.lang.String r6 = "HMAC"
            java.lang.String r7 = "HmacSHA256"
            r8 = 1
            r9 = 256(0x100, float:3.59E-43)
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            p307oh.h.HS256 = r1
            oh.h r2 = new oh.h
            r11 = 384(0x180, float:5.38E-43)
            java.lang.String r12 = "1.2.840.113549.2.10"
            java.lang.String r3 = "HS384"
            r4 = 2
            java.lang.String r5 = "HS384"
            java.lang.String r6 = "HMAC using SHA-384"
            java.lang.String r7 = "HMAC"
            java.lang.String r8 = "HmacSHA384"
            r9 = 1
            r10 = 384(0x180, float:5.38E-43)
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            p307oh.h.HS384 = r2
            oh.h r3 = new oh.h
            r12 = 512(0x200, float:7.17E-43)
            java.lang.String r13 = "1.2.840.113549.2.11"
            java.lang.String r4 = "HS512"
            r5 = 3
            java.lang.String r6 = "HS512"
            java.lang.String r7 = "HMAC using SHA-512"
            java.lang.String r8 = "HMAC"
            java.lang.String r9 = "HmacSHA512"
            r10 = 1
            r11 = 512(0x200, float:7.17E-43)
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            p307oh.h.HS512 = r3
            oh.h r4 = new oh.h
            java.lang.String r5 = "RS256"
            r6 = 4
            java.lang.String r7 = "RS256"
            java.lang.String r8 = "RSASSA-PKCS-v1_5 using SHA-256"
            java.lang.String r9 = "RSA"
            java.lang.String r10 = "SHA256withRSA"
            r11 = 1
            r12 = 256(0x100, float:3.59E-43)
            r13 = 2048(0x800, float:2.87E-42)
            r14 = r10
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            p307oh.h.RS256 = r4
            oh.h r5 = new oh.h
            java.lang.String r6 = "RS384"
            r7 = 5
            java.lang.String r8 = "RS384"
            java.lang.String r9 = "RSASSA-PKCS-v1_5 using SHA-384"
            java.lang.String r10 = "RSA"
            java.lang.String r11 = "SHA384withRSA"
            r12 = 1
            r13 = 384(0x180, float:5.38E-43)
            r14 = 2048(0x800, float:2.87E-42)
            r15 = r11
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            p307oh.h.RS384 = r5
            oh.h r6 = new oh.h
            java.lang.String r7 = "RS512"
            r8 = 6
            java.lang.String r9 = "RS512"
            java.lang.String r10 = "RSASSA-PKCS-v1_5 using SHA-512"
            java.lang.String r11 = "RSA"
            java.lang.String r12 = "SHA512withRSA"
            r13 = 1
            r14 = 512(0x200, float:7.17E-43)
            r15 = 2048(0x800, float:2.87E-42)
            r16 = r12
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            p307oh.h.RS512 = r6
            oh.h r7 = new oh.h
            java.lang.String r8 = "ES256"
            r9 = 7
            java.lang.String r10 = "ES256"
            java.lang.String r11 = "ECDSA using P-256 and SHA-256"
            java.lang.String r12 = "ECDSA"
            java.lang.String r13 = "SHA256withECDSA"
            r14 = 1
            r15 = 256(0x100, float:3.59E-43)
            r16 = 256(0x100, float:3.59E-43)
            r17 = r13
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            p307oh.h.ES256 = r7
            oh.h r8 = new oh.h
            java.lang.String r9 = "ES384"
            r10 = 8
            java.lang.String r11 = "ES384"
            java.lang.String r12 = "ECDSA using P-384 and SHA-384"
            java.lang.String r13 = "ECDSA"
            java.lang.String r14 = "SHA384withECDSA"
            r15 = 1
            r16 = 384(0x180, float:5.38E-43)
            r17 = 384(0x180, float:5.38E-43)
            r18 = r14
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            p307oh.h.ES384 = r8
            oh.h r9 = new oh.h
            java.lang.String r10 = "ES512"
            r11 = 9
            java.lang.String r12 = "ES512"
            java.lang.String r13 = "ECDSA using P-521 and SHA-512"
            java.lang.String r14 = "ECDSA"
            java.lang.String r15 = "SHA512withECDSA"
            r16 = 1
            r17 = 512(0x200, float:7.17E-43)
            r18 = 521(0x209, float:7.3E-43)
            r19 = r15
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            p307oh.h.ES512 = r9
            oh.h r10 = new oh.h
            java.lang.String r11 = "PS256"
            r12 = 10
            java.lang.String r13 = "PS256"
            java.lang.String r14 = "RSASSA-PSS using SHA-256 and MGF1 with SHA-256"
            java.lang.String r15 = "RSA"
            java.lang.String r16 = "RSASSA-PSS"
            r17 = 0
            r18 = 256(0x100, float:3.59E-43)
            r19 = 2048(0x800, float:2.87E-42)
            r20 = r16
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            p307oh.h.PS256 = r10
            oh.h r11 = new oh.h
            java.lang.String r12 = "PS384"
            r13 = 11
            java.lang.String r14 = "PS384"
            java.lang.String r15 = "RSASSA-PSS using SHA-384 and MGF1 with SHA-384"
            java.lang.String r16 = "RSA"
            java.lang.String r17 = "RSASSA-PSS"
            r18 = 0
            r19 = 384(0x180, float:5.38E-43)
            r20 = 2048(0x800, float:2.87E-42)
            r21 = r17
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            p307oh.h.PS384 = r11
            oh.h r12 = new oh.h
            java.lang.String r13 = "PS512"
            r14 = 12
            java.lang.String r15 = "PS512"
            java.lang.String r16 = "RSASSA-PSS using SHA-512 and MGF1 with SHA-512"
            java.lang.String r17 = "RSA"
            java.lang.String r18 = "RSASSA-PSS"
            r19 = 0
            r20 = 512(0x200, float:7.17E-43)
            r21 = 2048(0x800, float:2.87E-42)
            r22 = r18
            r12.<init>(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            p307oh.h.PS512 = r12
            oh.h[] r0 = new p307oh.h[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12}
            p307oh.h.$VALUES = r0
            oh.h[] r0 = new p307oh.h[]{r3, r2, r1}
            java.util.List r0 = java.util.Arrays.asList(r0)
            java.util.List r0 = java.util.Collections.unmodifiableList(r0)
            p307oh.h.PREFERRED_HMAC_ALGS = r0
            oh.h[] r0 = new p307oh.h[]{r9, r8, r7}
            java.util.List r0 = java.util.Arrays.asList(r0)
            java.util.List r0 = java.util.Collections.unmodifiableList(r0)
            p307oh.h.PREFERRED_EC_ALGS = r0
            return
    }

    public h() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public h(java.lang.String r1, int r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, boolean r7, int r8, int r9, java.lang.String r10) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.value = r3
            r0.description = r4
            r0.familyName = r5
            r0.jcaName = r6
            r0.jdkStandard = r7
            r0.digestLength = r8
            r0.minKeyLength = r9
            r0.pkcs12Name = r10
            return
    }

    public static p307oh.h e(java.security.Key r4) throws p463wh.a {
            boolean r0 = r4 instanceof javax.crypto.SecretKey
            if (r0 != 0) goto L25
            boolean r1 = r4 instanceof java.security.PrivateKey
            if (r1 == 0) goto L11
            boolean r1 = r4 instanceof java.security.interfaces.ECKey
            if (r1 != 0) goto L25
            boolean r1 = r4 instanceof java.security.interfaces.RSAKey
            if (r1 == 0) goto L11
            goto L25
        L11:
            java.lang.Class r4 = r4.getClass()
            java.lang.String r4 = r4.getName()
            java.lang.String r0 = "JWT standard signing algorithms require either 1) a SecretKey for HMAC-SHA algorithms or 2) a private RSAKey for RSA algorithms or 3) a private ECKey for Elliptic Curve algorithms.  The specified key is of type "
            java.lang.String r4 = r0.concat(r4)
            wh.a r0 = new wh.a
            r0.<init>(r4)
            throw r0
        L25:
            if (r0 == 0) goto L59
            javax.crypto.SecretKey r4 = (javax.crypto.SecretKey) r4
            byte[] r4 = r4.getEncoded()
            if (r4 == 0) goto L31
            int r4 = r4.length
            goto L32
        L31:
            r4 = 0
        L32:
            int r4 = r4 * 8
            java.util.List<oh.h> r0 = p307oh.h.PREFERRED_HMAC_ALGS
            java.util.Iterator r0 = r0.iterator()
        L3a:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L4b
            java.lang.Object r1 = r0.next()
            oh.h r1 = (p307oh.h) r1
            int r2 = r1.minKeyLength
            if (r4 < r2) goto L3a
            return r1
        L4b:
            java.lang.String r0 = "The specified SecretKey is not strong enough to be used with JWT HMAC signature algorithms.  The JWT specification requires HMAC keys to be >= 256 bits long.  The specified key is "
            java.lang.String r1 = " bits.  See https://tools.ietf.org/html/rfc7518#section-3.2 for more information."
            java.lang.String r4 = J3.C1358q.d(r4, r0, r1)
            wh.d r0 = new wh.d
            r0.<init>(r4)
            throw r0
        L59:
            boolean r0 = r4 instanceof java.security.interfaces.RSAKey
            if (r0 == 0) goto L94
            r0 = r4
            java.security.interfaces.RSAKey r0 = (java.security.interfaces.RSAKey) r0
            java.math.BigInteger r0 = r0.getModulus()
            int r0 = r0.bitLength()
            r1 = 4096(0x1000, float:5.74E-42)
            if (r0 < r1) goto L72
            oh.h r0 = p307oh.h.RS512
            r0.a(r4)
            return r0
        L72:
            r1 = 3072(0xc00, float:4.305E-42)
            if (r0 < r1) goto L7c
            oh.h r0 = p307oh.h.RS384
            r0.a(r4)
            return r0
        L7c:
            oh.h r1 = p307oh.h.RS256
            int r2 = r1.minKeyLength
            if (r0 < r2) goto L86
            r1.a(r4)
            return r1
        L86:
            java.lang.String r4 = "The specified RSA signing key is not strong enough to be used with JWT RSA signature algorithms.  The JWT specification requires RSA keys to be >= 2048 bits long.  The specified RSA key is "
            java.lang.String r1 = " bits.  See https://tools.ietf.org/html/rfc7518#section-3.3 for more information."
            java.lang.String r4 = J3.C1358q.d(r0, r4, r1)
            wh.d r0 = new wh.d
            r0.<init>(r4)
            throw r0
        L94:
            r0 = r4
            java.security.interfaces.ECKey r0 = (java.security.interfaces.ECKey) r0
            java.security.spec.ECParameterSpec r0 = r0.getParams()
            java.math.BigInteger r0 = r0.getOrder()
            int r0 = r0.bitLength()
            java.util.List<oh.h> r1 = p307oh.h.PREFERRED_EC_ALGS
            java.util.Iterator r1 = r1.iterator()
        La9:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto Lbd
            java.lang.Object r2 = r1.next()
            oh.h r2 = (p307oh.h) r2
            int r3 = r2.minKeyLength
            if (r0 < r3) goto La9
            r2.a(r4)
            return r2
        Lbd:
            java.lang.String r4 = "The specified Elliptic Curve signing key is not strong enough to be used with JWT ECDSA signature algorithms.  The JWT specification requires ECDSA keys to be >= 256 bits long.  The specified ECDSA key is "
            java.lang.String r1 = " bits.  See https://tools.ietf.org/html/rfc7518#section-3.4 for more information."
            java.lang.String r4 = J3.C1358q.d(r0, r4, r1)
            wh.d r0 = new wh.d
            r0.<init>(r4)
            throw r0
    }

    public static p307oh.h valueOf(java.lang.String r1) {
            java.lang.Class<oh.h> r0 = p307oh.h.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            oh.h r1 = (p307oh.h) r1
            return r1
    }

    public static p307oh.h[] values() {
            oh.h[] r0 = p307oh.h.$VALUES
            java.lang.Object r0 = r0.clone()
            oh.h[] r0 = (p307oh.h[]) r0
            return r0
    }

    public final void a(java.security.Key r10) throws p463wh.a {
            r9 = this;
            oh.h r0 = p307oh.h.NONE
            if (r9 == r0) goto L226
            boolean r0 = r9.q()
            java.lang.String r1 = "The signing key's size is "
            java.lang.Class<wh.b> r2 = p463wh.b.class
            java.lang.String r3 = " MUST have a size >= "
            java.lang.String r4 = " bits which is not secure enough for the "
            if (r0 == 0) goto Lf7
            boolean r0 = r10 instanceof javax.crypto.SecretKey
            if (r0 == 0) goto Le4
            javax.crypto.SecretKey r10 = (javax.crypto.SecretKey) r10
            byte[] r0 = r10.getEncoded()
            if (r0 == 0) goto Ldc
            java.lang.String r10 = r10.getAlgorithm()
            if (r10 == 0) goto Ld4
            oh.h r5 = p307oh.h.HS256
            java.lang.String r6 = r5.jcaName
            boolean r6 = r6.equalsIgnoreCase(r10)
            if (r6 != 0) goto L79
            oh.h r6 = p307oh.h.HS384
            java.lang.String r7 = r6.jcaName
            boolean r7 = r7.equalsIgnoreCase(r10)
            if (r7 != 0) goto L79
            oh.h r7 = p307oh.h.HS512
            java.lang.String r8 = r7.jcaName
            boolean r8 = r8.equalsIgnoreCase(r10)
            if (r8 != 0) goto L79
            java.lang.String r5 = r5.pkcs12Name
            boolean r5 = r5.equals(r10)
            if (r5 != 0) goto L79
            java.lang.String r5 = r6.pkcs12Name
            boolean r5 = r5.equals(r10)
            if (r5 != 0) goto L79
            java.lang.String r5 = r7.pkcs12Name
            boolean r5 = r5.equals(r10)
            if (r5 == 0) goto L5b
            goto L79
        L5b:
            wh.a r0 = new wh.a
            java.lang.String r1 = "The signing key's algorithm '"
            java.lang.String r2 = "' does not equal a valid HmacSHA* algorithm name and cannot be used with "
            java.lang.StringBuilder r10 = H.C1151a.h(r1, r10, r2)
            java.lang.String r9 = r9.name()
            r10.append(r9)
            java.lang.String r9 = "."
            r10.append(r9)
            java.lang.String r9 = r10.toString()
            r0.<init>(r9)
            throw r0
        L79:
            int r10 = r0.length
            int r10 = r10 * 8
            int r0 = r9.minKeyLength
            if (r10 < r0) goto L82
            goto L1ff
        L82:
            java.lang.StringBuilder r10 = J3.C1334e.c(r10, r1, r4)
            java.lang.String r0 = r9.name()
            r10.append(r0)
            java.lang.String r0 = " algorithm.  The JWT JWA Specification (RFC 7518, Section 3.2) states that keys used with "
            r10.append(r0)
            java.lang.String r0 = r9.name()
            r10.append(r0)
            r10.append(r3)
            int r0 = r9.minKeyLength
            r10.append(r0)
            java.lang.String r0 = " bits (the key size must be greater than or equal to the hash output size).  Consider using the "
            r10.append(r0)
            java.lang.String r0 = r2.getName()
            r10.append(r0)
            java.lang.String r0 = " class's 'secretKeyFor(SignatureAlgorithm."
            r10.append(r0)
            java.lang.String r0 = r9.name()
            r10.append(r0)
            java.lang.String r0 = ")' method to create a key guaranteed to be secure enough for "
            r10.append(r0)
            java.lang.String r9 = r9.name()
            r10.append(r9)
            java.lang.String r9 = ".  See https://tools.ietf.org/html/rfc7518#section-3.2 for more information."
            r10.append(r9)
            java.lang.String r9 = r10.toString()
            wh.d r10 = new wh.d
            r10.<init>(r9)
            throw r10
        Ld4:
            wh.a r9 = new wh.a
            java.lang.String r10 = "The signing key's algorithm cannot be null."
            r9.<init>(r10)
            throw r9
        Ldc:
            wh.a r9 = new wh.a
            java.lang.String r10 = "The signing key's encoded bytes cannot be null."
            r9.<init>(r10)
            throw r9
        Le4:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r9 = r9.familyName
            java.lang.String r0 = " signing keys must be SecretKey instances."
            java.lang.String r9 = J3.B.a(r10, r9, r0)
            wh.a r10 = new wh.a
            r10.<init>(r9)
            throw r10
        Lf7:
            boolean r0 = r10 instanceof java.security.PrivateKey
            if (r0 == 0) goto L213
            boolean r0 = r9.p()
            java.lang.String r5 = ")' method to create a key pair guaranteed to be secure enough for "
            java.lang.String r6 = " class's 'keyPairFor(SignatureAlgorithm."
            java.lang.String r7 = " bits.  Consider using the "
            if (r0 == 0) goto L180
            boolean r0 = r10 instanceof java.security.interfaces.ECKey
            if (r0 == 0) goto L16d
            java.security.interfaces.ECKey r10 = (java.security.interfaces.ECKey) r10
            java.security.spec.ECParameterSpec r10 = r10.getParams()
            java.math.BigInteger r10 = r10.getOrder()
            int r10 = r10.bitLength()
            int r0 = r9.minKeyLength
            if (r10 < r0) goto L11f
            goto L1ff
        L11f:
            java.lang.String r0 = "The signing key's size (ECParameterSpec order) is "
            java.lang.StringBuilder r10 = J3.C1334e.c(r10, r0, r4)
            java.lang.String r0 = r9.name()
            r10.append(r0)
            java.lang.String r0 = " algorithm.  The JWT JWA Specification (RFC 7518, Section 3.4) states that keys used with "
            r10.append(r0)
            java.lang.String r0 = r9.name()
            r10.append(r0)
            r10.append(r3)
            int r0 = r9.minKeyLength
            r10.append(r0)
            r10.append(r7)
            java.lang.String r0 = r2.getName()
            r10.append(r0)
            r10.append(r6)
            java.lang.String r0 = r9.name()
            r10.append(r0)
            r10.append(r5)
            java.lang.String r9 = r9.name()
            r10.append(r9)
            java.lang.String r9 = ".  See https://tools.ietf.org/html/rfc7518#section-3.4 for more information."
            r10.append(r9)
            java.lang.String r9 = r10.toString()
            wh.d r10 = new wh.d
            r10.<init>(r9)
            throw r10
        L16d:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r9 = r9.familyName
            java.lang.String r0 = " signing keys must be ECKey instances."
            java.lang.String r9 = J3.B.a(r10, r9, r0)
            wh.a r10 = new wh.a
            r10.<init>(r9)
            throw r10
        L180:
            boolean r0 = r10 instanceof java.security.interfaces.RSAKey
            if (r0 == 0) goto L200
            java.security.interfaces.RSAKey r10 = (java.security.interfaces.RSAKey) r10
            java.math.BigInteger r10 = r10.getModulus()
            int r10 = r10.bitLength()
            int r0 = r9.minKeyLength
            if (r10 >= r0) goto L1ff
            java.lang.String r0 = r9.name()
            java.lang.String r8 = "P"
            boolean r0 = r0.startsWith(r8)
            if (r0 == 0) goto L1a1
            java.lang.String r0 = "3.5"
            goto L1a3
        L1a1:
            java.lang.String r0 = "3.3"
        L1a3:
            java.lang.StringBuilder r10 = J3.C1334e.c(r10, r1, r4)
            java.lang.String r1 = r9.name()
            r10.append(r1)
            java.lang.String r1 = " algorithm.  The JWT JWA Specification (RFC 7518, Section "
            r10.append(r1)
            r10.append(r0)
            java.lang.String r1 = ") states that keys used with "
            r10.append(r1)
            java.lang.String r1 = r9.name()
            r10.append(r1)
            r10.append(r3)
            int r1 = r9.minKeyLength
            r10.append(r1)
            r10.append(r7)
            java.lang.String r1 = r2.getName()
            r10.append(r1)
            r10.append(r6)
            java.lang.String r1 = r9.name()
            r10.append(r1)
            r10.append(r5)
            java.lang.String r9 = r9.name()
            r10.append(r9)
            java.lang.String r9 = ".  See https://tools.ietf.org/html/rfc7518#section-"
            r10.append(r9)
            r10.append(r0)
            java.lang.String r9 = " for more information."
            r10.append(r9)
            java.lang.String r9 = r10.toString()
            wh.d r10 = new wh.d
            r10.<init>(r9)
            throw r10
        L1ff:
            return
        L200:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r9 = r9.familyName
            java.lang.String r0 = " signing keys must be RSAKey instances."
            java.lang.String r9 = J3.B.a(r10, r9, r0)
            wh.a r10 = new wh.a
            r10.<init>(r9)
            throw r10
        L213:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r9 = r9.familyName
            java.lang.String r0 = " signing keys must be PrivateKey instances."
            java.lang.String r9 = J3.B.a(r10, r9, r0)
            wh.a r10 = new wh.a
            r10.<init>(r9)
            throw r10
        L226:
            wh.a r9 = new wh.a
            java.lang.String r10 = "The 'NONE' signature algorithm does not support cryptographic keys."
            r9.<init>(r10)
            throw r9
    }

    public final java.lang.String g() {
            r0 = this;
            java.lang.String r0 = r0.familyName
            return r0
    }

    public final java.lang.String n() {
            r0 = this;
            java.lang.String r0 = r0.jcaName
            return r0
    }

    public final java.lang.String o() {
            r0 = this;
            java.lang.String r0 = r0.value
            return r0
    }

    public final boolean p() {
            r1 = this;
            java.lang.String r1 = r1.familyName
            java.lang.String r0 = "ECDSA"
            boolean r1 = r1.equals(r0)
            return r1
    }

    public final boolean q() {
            r1 = this;
            java.lang.String r1 = r1.familyName
            java.lang.String r0 = "HMAC"
            boolean r1 = r1.equals(r0)
            return r1
    }

    public final boolean r() {
            r0 = this;
            boolean r0 = r0.jdkStandard
            return r0
    }

    public final boolean s() {
            r1 = this;
            java.lang.String r1 = r1.familyName
            java.lang.String r0 = "RSA"
            boolean r1 = r1.equals(r0)
            return r1
    }
}
