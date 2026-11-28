package p307oh;

import H.C1151a;
import J3.B;
import J3.C1334e;
import J3.C1358q;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import java.security.Key;
import java.security.PrivateKey;
import java.security.interfaces.ECKey;
import java.security.interfaces.RSAKey;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.crypto.SecretKey;
import p463wh.a;
import p463wh.b;
import p463wh.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public enum h {
    NONE("none", "No digital signature or MAC performed", "None", null, false, 0, 0, null),
    HS256("HS256", "HMAC using SHA-256", "HMAC", "HmacSHA256", true, 256, 256, "1.2.840.113549.2.9"),
    HS384("HS384", "HMAC using SHA-384", "HMAC", "HmacSHA384", true, BR.showDescription, BR.showDescription, "1.2.840.113549.2.10"),
    HS512("HS512", "HMAC using SHA-512", "HMAC", "HmacSHA512", true, 512, 512, "1.2.840.113549.2.11"),
    RS256("RS256", "RSASSA-PKCS-v1_5 using SHA-256", "RSA", "SHA256withRSA", true, 256, C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, "SHA256withRSA"),
    RS384("RS384", "RSASSA-PKCS-v1_5 using SHA-384", "RSA", "SHA384withRSA", true, BR.showDescription, C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, "SHA384withRSA"),
    RS512("RS512", "RSASSA-PKCS-v1_5 using SHA-512", "RSA", "SHA512withRSA", true, 512, C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, "SHA512withRSA"),
    ES256("ES256", "ECDSA using P-256 and SHA-256", "ECDSA", "SHA256withECDSA", true, 256, 256, "SHA256withECDSA"),
    ES384("ES384", "ECDSA using P-384 and SHA-384", "ECDSA", "SHA384withECDSA", true, BR.showDescription, BR.showDescription, "SHA384withECDSA"),
    ES512("ES512", "ECDSA using P-521 and SHA-512", "ECDSA", "SHA512withECDSA", true, 512, 521, "SHA512withECDSA"),
    PS256("PS256", "RSASSA-PSS using SHA-256 and MGF1 with SHA-256", "RSA", "RSASSA-PSS", false, 256, C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, "RSASSA-PSS"),
    PS384("PS384", "RSASSA-PSS using SHA-384 and MGF1 with SHA-384", "RSA", "RSASSA-PSS", false, BR.showDescription, C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, "RSASSA-PSS"),
    PS512("PS512", "RSASSA-PSS using SHA-512 and MGF1 with SHA-512", "RSA", "RSASSA-PSS", false, 512, C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, "RSASSA-PSS");

    private static final List<h> PREFERRED_EC_ALGS;
    private static final List<h> PREFERRED_HMAC_ALGS;
    private final String description;
    private final int digestLength;
    private final String familyName;
    private final String jcaName;
    private final boolean jdkStandard;
    private final int minKeyLength;

    @Deprecated
    private final String pkcs12Name;
    private final String value;

    static {
        h hVar = HS256;
        h hVar2 = HS384;
        h hVar3 = HS512;
        h hVar4 = ES256;
        h hVar5 = ES384;
        h hVar6 = ES512;
        PREFERRED_HMAC_ALGS = Collections.unmodifiableList(Arrays.asList(hVar3, hVar2, hVar));
        PREFERRED_EC_ALGS = Collections.unmodifiableList(Arrays.asList(hVar6, hVar5, hVar4));
    }

    h() {
        throw null;
    }

    h(String str, String str2, String str3, String str4, boolean z10, int i10, int i11, String str5) {
        this.value = str;
        this.description = str2;
        this.familyName = str3;
        this.jcaName = str4;
        this.jdkStandard = z10;
        this.digestLength = i10;
        this.minKeyLength = i11;
        this.pkcs12Name = str5;
    }

    public static h e(Key key) throws a {
        boolean z10 = key instanceof SecretKey;
        if (!z10 && (!(key instanceof PrivateKey) || (!(key instanceof ECKey) && !(key instanceof RSAKey)))) {
            throw new a("JWT standard signing algorithms require either 1) a SecretKey for HMAC-SHA algorithms or 2) a private RSAKey for RSA algorithms or 3) a private ECKey for Elliptic Curve algorithms.  The specified key is of type ".concat(key.getClass().getName()));
        }
        if (z10) {
            byte[] encoded = ((SecretKey) key).getEncoded();
            int length = (encoded != null ? encoded.length : 0) * 8;
            for (h hVar : PREFERRED_HMAC_ALGS) {
                if (length >= hVar.minKeyLength) {
                    return hVar;
                }
            }
            throw new d(C1358q.d(length, "The specified SecretKey is not strong enough to be used with JWT HMAC signature algorithms.  The JWT specification requires HMAC keys to be >= 256 bits long.  The specified key is ", " bits.  See https://tools.ietf.org/html/rfc7518#section-3.2 for more information."));
        }
        if (!(key instanceof RSAKey)) {
            int iBitLength = ((ECKey) key).getParams().getOrder().bitLength();
            for (h hVar2 : PREFERRED_EC_ALGS) {
                if (iBitLength >= hVar2.minKeyLength) {
                    hVar2.a(key);
                    return hVar2;
                }
            }
            throw new d(C1358q.d(iBitLength, "The specified Elliptic Curve signing key is not strong enough to be used with JWT ECDSA signature algorithms.  The JWT specification requires ECDSA keys to be >= 256 bits long.  The specified ECDSA key is ", " bits.  See https://tools.ietf.org/html/rfc7518#section-3.4 for more information."));
        }
        int iBitLength2 = ((RSAKey) key).getModulus().bitLength();
        if (iBitLength2 >= 4096) {
            h hVar3 = RS512;
            hVar3.a(key);
            return hVar3;
        }
        if (iBitLength2 >= 3072) {
            h hVar4 = RS384;
            hVar4.a(key);
            return hVar4;
        }
        h hVar5 = RS256;
        if (iBitLength2 < hVar5.minKeyLength) {
            throw new d(C1358q.d(iBitLength2, "The specified RSA signing key is not strong enough to be used with JWT RSA signature algorithms.  The JWT specification requires RSA keys to be >= 2048 bits long.  The specified RSA key is ", " bits.  See https://tools.ietf.org/html/rfc7518#section-3.3 for more information."));
        }
        hVar5.a(key);
        return hVar5;
    }

    public final void a(Key key) throws a {
        if (this == NONE) {
            throw new a("The 'NONE' signature algorithm does not support cryptographic keys.");
        }
        if (q()) {
            if (!(key instanceof SecretKey)) {
                throw new a(B.a(new StringBuilder(), this.familyName, " signing keys must be SecretKey instances."));
            }
            SecretKey secretKey = (SecretKey) key;
            byte[] encoded = secretKey.getEncoded();
            if (encoded == null) {
                throw new a("The signing key's encoded bytes cannot be null.");
            }
            String algorithm = secretKey.getAlgorithm();
            if (algorithm == null) {
                throw new a("The signing key's algorithm cannot be null.");
            }
            h hVar = HS256;
            if (!hVar.jcaName.equalsIgnoreCase(algorithm)) {
                h hVar2 = HS384;
                if (!hVar2.jcaName.equalsIgnoreCase(algorithm)) {
                    h hVar3 = HS512;
                    if (!hVar3.jcaName.equalsIgnoreCase(algorithm) && !hVar.pkcs12Name.equals(algorithm) && !hVar2.pkcs12Name.equals(algorithm) && !hVar3.pkcs12Name.equals(algorithm)) {
                        StringBuilder sbH = C1151a.h("The signing key's algorithm '", algorithm, "' does not equal a valid HmacSHA* algorithm name and cannot be used with ");
                        sbH.append(name());
                        sbH.append(".");
                        throw new a(sbH.toString());
                    }
                }
            }
            int length = encoded.length * 8;
            if (length >= this.minKeyLength) {
                return;
            }
            StringBuilder sbC = C1334e.c(length, "The signing key's size is ", " bits which is not secure enough for the ");
            sbC.append(name());
            sbC.append(" algorithm.  The JWT JWA Specification (RFC 7518, Section 3.2) states that keys used with ");
            sbC.append(name());
            sbC.append(" MUST have a size >= ");
            sbC.append(this.minKeyLength);
            sbC.append(" bits (the key size must be greater than or equal to the hash output size).  Consider using the ");
            sbC.append(b.class.getName());
            sbC.append(" class's 'secretKeyFor(SignatureAlgorithm.");
            sbC.append(name());
            sbC.append(")' method to create a key guaranteed to be secure enough for ");
            sbC.append(name());
            sbC.append(".  See https://tools.ietf.org/html/rfc7518#section-3.2 for more information.");
            throw new d(sbC.toString());
        }
        if (!(key instanceof PrivateKey)) {
            throw new a(B.a(new StringBuilder(), this.familyName, " signing keys must be PrivateKey instances."));
        }
        if (p()) {
            if (!(key instanceof ECKey)) {
                throw new a(B.a(new StringBuilder(), this.familyName, " signing keys must be ECKey instances."));
            }
            int iBitLength = ((ECKey) key).getParams().getOrder().bitLength();
            if (iBitLength >= this.minKeyLength) {
                return;
            }
            StringBuilder sbC2 = C1334e.c(iBitLength, "The signing key's size (ECParameterSpec order) is ", " bits which is not secure enough for the ");
            sbC2.append(name());
            sbC2.append(" algorithm.  The JWT JWA Specification (RFC 7518, Section 3.4) states that keys used with ");
            sbC2.append(name());
            sbC2.append(" MUST have a size >= ");
            sbC2.append(this.minKeyLength);
            sbC2.append(" bits.  Consider using the ");
            sbC2.append(b.class.getName());
            sbC2.append(" class's 'keyPairFor(SignatureAlgorithm.");
            sbC2.append(name());
            sbC2.append(")' method to create a key pair guaranteed to be secure enough for ");
            sbC2.append(name());
            sbC2.append(".  See https://tools.ietf.org/html/rfc7518#section-3.4 for more information.");
            throw new d(sbC2.toString());
        }
        if (!(key instanceof RSAKey)) {
            throw new a(B.a(new StringBuilder(), this.familyName, " signing keys must be RSAKey instances."));
        }
        int iBitLength2 = ((RSAKey) key).getModulus().bitLength();
        if (iBitLength2 < this.minKeyLength) {
            String str = name().startsWith("P") ? "3.5" : "3.3";
            StringBuilder sbC3 = C1334e.c(iBitLength2, "The signing key's size is ", " bits which is not secure enough for the ");
            sbC3.append(name());
            sbC3.append(" algorithm.  The JWT JWA Specification (RFC 7518, Section ");
            sbC3.append(str);
            sbC3.append(") states that keys used with ");
            sbC3.append(name());
            sbC3.append(" MUST have a size >= ");
            sbC3.append(this.minKeyLength);
            sbC3.append(" bits.  Consider using the ");
            sbC3.append(b.class.getName());
            sbC3.append(" class's 'keyPairFor(SignatureAlgorithm.");
            sbC3.append(name());
            sbC3.append(")' method to create a key pair guaranteed to be secure enough for ");
            sbC3.append(name());
            sbC3.append(".  See https://tools.ietf.org/html/rfc7518#section-");
            sbC3.append(str);
            sbC3.append(" for more information.");
            throw new d(sbC3.toString());
        }
    }

    public final String g() {
        return this.familyName;
    }

    public final String n() {
        return this.jcaName;
    }

    public final String o() {
        return this.value;
    }

    public final boolean p() {
        return this.familyName.equals("ECDSA");
    }

    public final boolean q() {
        return this.familyName.equals("HMAC");
    }

    public final boolean r() {
        return this.jdkStandard;
    }

    public final boolean s() {
        return this.familyName.equals("RSA");
    }
}
