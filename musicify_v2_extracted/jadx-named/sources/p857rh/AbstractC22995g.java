package p857rh;

import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.Signature;
import p000A.C0002c;
import p089E1.C0953M;
import p802oh.EnumC21221h;
import p917vh.C23809b;
import p936wh.C24708c;

/* JADX INFO: renamed from: rh.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC22995g {

    /* JADX INFO: renamed from: a */
    public final EnumC21221h f76872a;

    /* JADX INFO: renamed from: b */
    public final Key f76873b;

    static {
        new SecureRandom().nextBytes(new byte[64]);
    }

    public AbstractC22995g(Key key, EnumC21221h enumC21221h) {
        C0953M.m1673n(enumC21221h, "SignatureAlgorithm cannot be null.");
        C0953M.m1673n(key, "Key cannot be null.");
        this.f76872a = enumC21221h;
        this.f76873b = key;
    }

    /* JADX INFO: renamed from: b */
    public Signature mo29328b() {
        EnumC21221h enumC21221h = this.f76872a;
        try {
            return Signature.getInstance(enumC21221h.m28016n());
        } catch (NoSuchAlgorithmException e10) {
            String strM10d = "Unavailable " + enumC21221h.m28015g() + " Signature algorithm '" + enumC21221h.m28016n() + "'.";
            if (!enumC21221h.m28020r() && !C23809b.f79648b) {
                strM10d = C0002c.m10d(strM10d, " This is not a standard JDK algorithm. Try including BouncyCastle in the runtime classpath.");
            }
            throw new C24708c(strM10d, e10);
        }
    }
}
