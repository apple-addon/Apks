package p802oh;

import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import java.security.Key;
import java.security.PrivateKey;
import java.security.interfaces.ECKey;
import java.security.interfaces.RSAKey;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.crypto.SecretKey;
import p150H.C1787a;
import p195J3.C2446B;
import p195J3.C2495e;
import p195J3.C2519q;
import p936wh.C24706a;
import p936wh.C24707b;
import p936wh.C24709d;

/* JADX INFO: renamed from: oh.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC21221h {
    NONE("none", "No digital signature or MAC performed", "None", null, false, 0, 0, null),
    HS256("HS256", "HMAC using SHA-256", "HMAC", "HmacSHA256", true, 256, 256, "1.2.840.113549.2.9"),
    HS384("HS384", "HMAC using SHA-384", "HMAC", "HmacSHA384", true, C13449BR.showDescription, C13449BR.showDescription, "1.2.840.113549.2.10"),
    HS512("HS512", "HMAC using SHA-512", "HMAC", "HmacSHA512", true, 512, 512, "1.2.840.113549.2.11"),
    RS256("RS256", "RSASSA-PKCS-v1_5 using SHA-256", "RSA", "SHA256withRSA", true, 256, C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, "SHA256withRSA"),
    RS384("RS384", "RSASSA-PKCS-v1_5 using SHA-384", "RSA", "SHA384withRSA", true, C13449BR.showDescription, C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, "SHA384withRSA"),
    RS512("RS512", "RSASSA-PKCS-v1_5 using SHA-512", "RSA", "SHA512withRSA", true, 512, C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, "SHA512withRSA"),
    ES256("ES256", "ECDSA using P-256 and SHA-256", "ECDSA", "SHA256withECDSA", true, 256, 256, "SHA256withECDSA"),
    ES384("ES384", "ECDSA using P-384 and SHA-384", "ECDSA", "SHA384withECDSA", true, C13449BR.showDescription, C13449BR.showDescription, "SHA384withECDSA"),
    ES512("ES512", "ECDSA using P-521 and SHA-512", "ECDSA", "SHA512withECDSA", true, 512, 521, "SHA512withECDSA"),
    PS256("PS256", "RSASSA-PSS using SHA-256 and MGF1 with SHA-256", "RSA", "RSASSA-PSS", false, 256, C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, "RSASSA-PSS"),
    PS384("PS384", "RSASSA-PSS using SHA-384 and MGF1 with SHA-384", "RSA", "RSASSA-PSS", false, C13449BR.showDescription, C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, "RSASSA-PSS"),
    PS512("PS512", "RSASSA-PSS using SHA-512 and MGF1 with SHA-512", "RSA", "RSASSA-PSS", false, 512, C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY, "RSASSA-PSS");

    private static final List<EnumC21221h> PREFERRED_EC_ALGS;
    private static final List<EnumC21221h> PREFERRED_HMAC_ALGS;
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
        EnumC21221h enumC21221h = HS256;
        EnumC21221h enumC21221h2 = HS384;
        EnumC21221h enumC21221h3 = HS512;
        EnumC21221h enumC21221h4 = ES256;
        EnumC21221h enumC21221h5 = ES384;
        EnumC21221h enumC21221h6 = ES512;
        PREFERRED_HMAC_ALGS = Collections.unmodifiableList(Arrays.asList(enumC21221h3, enumC21221h2, enumC21221h));
        PREFERRED_EC_ALGS = Collections.unmodifiableList(Arrays.asList(enumC21221h6, enumC21221h5, enumC21221h4));
    }

    EnumC21221h() {
        throw null;
    }

    EnumC21221h(String str, String str2, String str3, String str4, boolean z10, int i10, int i11, String str5) {
        this.value = str;
        this.description = str2;
        this.familyName = str3;
        this.jcaName = str4;
        this.jdkStandard = z10;
        this.digestLength = i10;
        this.minKeyLength = i11;
        this.pkcs12Name = str5;
    }

    /* JADX INFO: renamed from: e */
    public static EnumC21221h m28013e(Key key) throws C24706a {
        boolean z10 = key instanceof SecretKey;
        if (!z10 && (!(key instanceof PrivateKey) || (!(key instanceof ECKey) && !(key instanceof RSAKey)))) {
            throw new C24706a("JWT standard signing algorithms require either 1) a SecretKey for HMAC-SHA algorithms or 2) a private RSAKey for RSA algorithms or 3) a private ECKey for Elliptic Curve algorithms.  The specified key is of type ".concat(key.getClass().getName()));
        }
        if (z10) {
            byte[] encoded = ((SecretKey) key).getEncoded();
            int length = (encoded != null ? encoded.length : 0) * 8;
            for (EnumC21221h enumC21221h : PREFERRED_HMAC_ALGS) {
                if (length >= enumC21221h.minKeyLength) {
                    return enumC21221h;
                }
            }
            throw new C24709d(C2519q.m4021d(length, "The specified SecretKey is not strong enough to be used with JWT HMAC signature algorithms.  The JWT specification requires HMAC keys to be >= 256 bits long.  The specified key is ", " bits.  See https://tools.ietf.org/html/rfc7518#section-3.2 for more information."));
        }
        if (!(key instanceof RSAKey)) {
            int iBitLength = ((ECKey) key).getParams().getOrder().bitLength();
            for (EnumC21221h enumC21221h2 : PREFERRED_EC_ALGS) {
                if (iBitLength >= enumC21221h2.minKeyLength) {
                    enumC21221h2.m28014a(key);
                    return enumC21221h2;
                }
            }
            throw new C24709d(C2519q.m4021d(iBitLength, "The specified Elliptic Curve signing key is not strong enough to be used with JWT ECDSA signature algorithms.  The JWT specification requires ECDSA keys to be >= 256 bits long.  The specified ECDSA key is ", " bits.  See https://tools.ietf.org/html/rfc7518#section-3.4 for more information."));
        }
        int iBitLength2 = ((RSAKey) key).getModulus().bitLength();
        if (iBitLength2 >= 4096) {
            EnumC21221h enumC21221h3 = RS512;
            enumC21221h3.m28014a(key);
            return enumC21221h3;
        }
        if (iBitLength2 >= 3072) {
            EnumC21221h enumC21221h4 = RS384;
            enumC21221h4.m28014a(key);
            return enumC21221h4;
        }
        EnumC21221h enumC21221h5 = RS256;
        if (iBitLength2 < enumC21221h5.minKeyLength) {
            throw new C24709d(C2519q.m4021d(iBitLength2, "The specified RSA signing key is not strong enough to be used with JWT RSA signature algorithms.  The JWT specification requires RSA keys to be >= 2048 bits long.  The specified RSA key is ", " bits.  See https://tools.ietf.org/html/rfc7518#section-3.3 for more information."));
        }
        enumC21221h5.m28014a(key);
        return enumC21221h5;
    }

    /* JADX INFO: renamed from: a */
    public final void m28014a(Key key) throws C24706a {
        if (this == NONE) {
            throw new C24706a("The 'NONE' signature algorithm does not support cryptographic keys.");
        }
        if (m28019q()) {
            if (!(key instanceof SecretKey)) {
                throw new C24706a(C2446B.m3847a(new StringBuilder(), this.familyName, " signing keys must be SecretKey instances."));
            }
            SecretKey secretKey = (SecretKey) key;
            byte[] encoded = secretKey.getEncoded();
            if (encoded == null) {
                throw new C24706a("The signing key's encoded bytes cannot be null.");
            }
            String algorithm = secretKey.getAlgorithm();
            if (algorithm == null) {
                throw new C24706a("The signing key's algorithm cannot be null.");
            }
            EnumC21221h enumC21221h = HS256;
            if (!enumC21221h.jcaName.equalsIgnoreCase(algorithm)) {
                EnumC21221h enumC21221h2 = HS384;
                if (!enumC21221h2.jcaName.equalsIgnoreCase(algorithm)) {
                    EnumC21221h enumC21221h3 = HS512;
                    if (!enumC21221h3.jcaName.equalsIgnoreCase(algorithm) && !enumC21221h.pkcs12Name.equals(algorithm) && !enumC21221h2.pkcs12Name.equals(algorithm) && !enumC21221h3.pkcs12Name.equals(algorithm)) {
                        StringBuilder sbM3022h = C1787a.m3022h("The signing key's algorithm '", algorithm, "' does not equal a valid HmacSHA* algorithm name and cannot be used with ");
                        sbM3022h.append(name());
                        sbM3022h.append(".");
                        throw new C24706a(sbM3022h.toString());
                    }
                }
            }
            int length = encoded.length * 8;
            if (length >= this.minKeyLength) {
                return;
            }
            StringBuilder sbM3981c = C2495e.m3981c(length, "The signing key's size is ", " bits which is not secure enough for the ");
            sbM3981c.append(name());
            sbM3981c.append(" algorithm.  The JWT JWA Specification (RFC 7518, Section 3.2) states that keys used with ");
            sbM3981c.append(name());
            sbM3981c.append(" MUST have a size >= ");
            sbM3981c.append(this.minKeyLength);
            sbM3981c.append(" bits (the key size must be greater than or equal to the hash output size).  Consider using the ");
            sbM3981c.append(C24707b.class.getName());
            sbM3981c.append(" class's 'secretKeyFor(SignatureAlgorithm.");
            sbM3981c.append(name());
            sbM3981c.append(")' method to create a key guaranteed to be secure enough for ");
            sbM3981c.append(name());
            sbM3981c.append(".  See https://tools.ietf.org/html/rfc7518#section-3.2 for more information.");
            throw new C24709d(sbM3981c.toString());
        }
        if (!(key instanceof PrivateKey)) {
            throw new C24706a(C2446B.m3847a(new StringBuilder(), this.familyName, " signing keys must be PrivateKey instances."));
        }
        if (m28018p()) {
            if (!(key instanceof ECKey)) {
                throw new C24706a(C2446B.m3847a(new StringBuilder(), this.familyName, " signing keys must be ECKey instances."));
            }
            int iBitLength = ((ECKey) key).getParams().getOrder().bitLength();
            if (iBitLength >= this.minKeyLength) {
                return;
            }
            StringBuilder sbM3981c2 = C2495e.m3981c(iBitLength, "The signing key's size (ECParameterSpec order) is ", " bits which is not secure enough for the ");
            sbM3981c2.append(name());
            sbM3981c2.append(" algorithm.  The JWT JWA Specification (RFC 7518, Section 3.4) states that keys used with ");
            sbM3981c2.append(name());
            sbM3981c2.append(" MUST have a size >= ");
            sbM3981c2.append(this.minKeyLength);
            sbM3981c2.append(" bits.  Consider using the ");
            sbM3981c2.append(C24707b.class.getName());
            sbM3981c2.append(" class's 'keyPairFor(SignatureAlgorithm.");
            sbM3981c2.append(name());
            sbM3981c2.append(")' method to create a key pair guaranteed to be secure enough for ");
            sbM3981c2.append(name());
            sbM3981c2.append(".  See https://tools.ietf.org/html/rfc7518#section-3.4 for more information.");
            throw new C24709d(sbM3981c2.toString());
        }
        if (!(key instanceof RSAKey)) {
            throw new C24706a(C2446B.m3847a(new StringBuilder(), this.familyName, " signing keys must be RSAKey instances."));
        }
        int iBitLength2 = ((RSAKey) key).getModulus().bitLength();
        if (iBitLength2 < this.minKeyLength) {
            String str = name().startsWith("P") ? "3.5" : "3.3";
            StringBuilder sbM3981c3 = C2495e.m3981c(iBitLength2, "The signing key's size is ", " bits which is not secure enough for the ");
            sbM3981c3.append(name());
            sbM3981c3.append(" algorithm.  The JWT JWA Specification (RFC 7518, Section ");
            sbM3981c3.append(str);
            sbM3981c3.append(") states that keys used with ");
            sbM3981c3.append(name());
            sbM3981c3.append(" MUST have a size >= ");
            sbM3981c3.append(this.minKeyLength);
            sbM3981c3.append(" bits.  Consider using the ");
            sbM3981c3.append(C24707b.class.getName());
            sbM3981c3.append(" class's 'keyPairFor(SignatureAlgorithm.");
            sbM3981c3.append(name());
            sbM3981c3.append(")' method to create a key pair guaranteed to be secure enough for ");
            sbM3981c3.append(name());
            sbM3981c3.append(".  See https://tools.ietf.org/html/rfc7518#section-");
            sbM3981c3.append(str);
            sbM3981c3.append(" for more information.");
            throw new C24709d(sbM3981c3.toString());
        }
    }

    /* JADX INFO: renamed from: g */
    public final String m28015g() {
        return this.familyName;
    }

    /* JADX INFO: renamed from: n */
    public final String m28016n() {
        return this.jcaName;
    }

    /* JADX INFO: renamed from: o */
    public final String m28017o() {
        return this.value;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m28018p() {
        return this.familyName.equals("ECDSA");
    }

    /* JADX INFO: renamed from: q */
    public final boolean m28019q() {
        return this.familyName.equals("HMAC");
    }

    /* JADX INFO: renamed from: r */
    public final boolean m28020r() {
        return this.jdkStandard;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m28021s() {
        return this.familyName.equals("RSA");
    }
}
