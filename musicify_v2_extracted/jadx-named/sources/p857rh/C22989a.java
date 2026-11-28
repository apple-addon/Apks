package p857rh;

import com.google.android.exoplayer2.C16311C;
import java.nio.charset.Charset;
import java.security.Key;
import java.security.PrivateKey;
import java.security.interfaces.ECKey;
import java.security.interfaces.RSAKey;
import javax.crypto.SecretKey;
import p089E1.C0953M;
import p802oh.EnumC21221h;
import th.InterfaceC23349g;

/* JADX INFO: renamed from: rh.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22989a {

    /* JADX INFO: renamed from: c */
    public static final Charset f76866c = Charset.forName(C16311C.ASCII_NAME);

    /* JADX INFO: renamed from: a */
    public final AbstractC22995g f76867a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC23349g<byte[], String> f76868b;

    public C22989a(EnumC21221h enumC21221h, Key key, InterfaceC23349g<byte[], String> interfaceC23349g) {
        AbstractC22995g c22993e;
        C0953M.m1673n(interfaceC23349g, "Base64Url Encoder cannot be null.");
        this.f76868b = interfaceC23349g;
        C0953M.m1673n(enumC21221h, "SignatureAlgorithm cannot be null.");
        C0953M.m1673n(key, "Signing Key cannot be null.");
        switch (C22990b.f76869a[enumC21221h.ordinal()]) {
            case 1:
            case 2:
            case 3:
                c22993e = new C22993e(key, enumC21221h);
                C0953M.m1672m("SignatureAlgorithm must be a HMAC SHA algorithm.", enumC21221h.m28019q());
                C0953M.m1672m("The MacSigner only supports HMAC signature algorithms.", enumC21221h.m28019q());
                if (!(key instanceof SecretKey)) {
                    throw new IllegalArgumentException("MAC signatures must be computed and verified using a SecretKey.  The specified key of type " + key.getClass().getName() + " is not a SecretKey.");
                }
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                c22993e = new C22994f(key, enumC21221h);
                C0953M.m1672m("SignatureAlgorithm must be an RSASSA or RSASSA-PSS algorithm.", enumC21221h.m28021s());
                if (!(key instanceof PrivateKey) || !(key instanceof RSAKey)) {
                    throw new IllegalArgumentException("RSA signatures must be computed using an RSA PrivateKey.  The specified key of type " + key.getClass().getName() + " is not an RSA PrivateKey.");
                }
                break;
            case 10:
            case 11:
            case 12:
                c22993e = new C22992d(key, enumC21221h);
                C0953M.m1672m("SignatureAlgorithm must be an Elliptic Curve algorithm.", enumC21221h.m28018p());
                if (!(key instanceof PrivateKey) || !(key instanceof ECKey)) {
                    throw new IllegalArgumentException("Elliptic Curve signatures must be computed using an EC PrivateKey.  The specified key of type " + key.getClass().getName() + " is not an EC PrivateKey.");
                }
                break;
            default:
                throw new IllegalArgumentException("The '" + enumC21221h.name() + "' algorithm cannot be used for signing.");
        }
        this.f76867a = c22993e;
    }
}
