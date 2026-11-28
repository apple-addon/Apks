package p367rh;

import E1.M;
import com.google.android.exoplayer2.C;
import java.nio.charset.Charset;
import java.security.Key;
import java.security.PrivateKey;
import java.security.interfaces.ECKey;
import java.security.interfaces.RSAKey;
import javax.crypto.SecretKey;
import p307oh.h;
import p406th.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Charset f75140c = Charset.forName(C.ASCII_NAME);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f75141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g<byte[], String> f75142b;

    public a(h hVar, Key key, g<byte[], String> gVar) {
        g eVar;
        M.n(gVar, "Base64Url Encoder cannot be null.");
        this.f75142b = gVar;
        M.n(hVar, "SignatureAlgorithm cannot be null.");
        M.n(key, "Signing Key cannot be null.");
        switch (b.f75143a[hVar.ordinal()]) {
            case 1:
            case 2:
            case 3:
                eVar = new e(key, hVar);
                M.m("SignatureAlgorithm must be a HMAC SHA algorithm.", hVar.q());
                M.m("The MacSigner only supports HMAC signature algorithms.", hVar.q());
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
                eVar = new f(key, hVar);
                M.m("SignatureAlgorithm must be an RSASSA or RSASSA-PSS algorithm.", hVar.s());
                if (!(key instanceof PrivateKey) || !(key instanceof RSAKey)) {
                    throw new IllegalArgumentException("RSA signatures must be computed using an RSA PrivateKey.  The specified key of type " + key.getClass().getName() + " is not an RSA PrivateKey.");
                }
                break;
            case 10:
            case 11:
            case 12:
                eVar = new d(key, hVar);
                M.m("SignatureAlgorithm must be an Elliptic Curve algorithm.", hVar.p());
                if (!(key instanceof PrivateKey) || !(key instanceof ECKey)) {
                    throw new IllegalArgumentException("Elliptic Curve signatures must be computed using an EC PrivateKey.  The specified key of type " + key.getClass().getName() + " is not an EC PrivateKey.");
                }
                break;
            default:
                throw new IllegalArgumentException("The '" + hVar.name() + "' algorithm cannot be used for signing.");
        }
        this.f75141a = eVar;
    }
}
