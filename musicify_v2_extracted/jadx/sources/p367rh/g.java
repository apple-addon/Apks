package p367rh;

import A.c;
import E1.M;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.Signature;
import p307oh.h;
import p444vh.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f75146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Key f75147b;

    static {
        new SecureRandom().nextBytes(new byte[64]);
    }

    public g(Key key, h hVar) {
        M.n(hVar, "SignatureAlgorithm cannot be null.");
        M.n(key, "Key cannot be null.");
        this.f75146a = hVar;
        this.f75147b = key;
    }

    public Signature b() {
        h hVar = this.f75146a;
        try {
            return Signature.getInstance(hVar.n());
        } catch (NoSuchAlgorithmException e10) {
            String strD = "Unavailable " + hVar.g() + " Signature algorithm '" + hVar.n() + "'.";
            if (!hVar.r() && !b.f77884b) {
                strD = c.d(strD, " This is not a standard JDK algorithm. Try including BouncyCastle in the runtime classpath.");
            }
            throw new p463wh.c(strD, e10);
        }
    }
}
