package p208jg;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p implements p167hg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f61236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f61237b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SecretKeySpec f61238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f61239d;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends ThreadLocal<Mac> {
        public a() {
        }

        @Override // java.lang.ThreadLocal
        public final Mac initialValue() {
            p pVar = p.this;
            try {
                Mac macA = l.f61230f.a(pVar.f61237b);
                macA.init(pVar.f61238c);
                return macA;
            } catch (GeneralSecurityException e10) {
                throw new IllegalStateException(e10);
            }
        }
    }

    public p(String str, SecretKeySpec secretKeySpec) throws GeneralSecurityException {
        a aVar = new a();
        this.f61236a = aVar;
        this.f61237b = str;
        this.f61238c = secretKeySpec;
        if (secretKeySpec.getEncoded().length < 16) {
            throw new InvalidAlgorithmParameterException("key size too small, need at least 16 bytes");
        }
        switch (str) {
            case "HMACSHA1":
                this.f61239d = 20;
                break;
            case "HMACSHA256":
                this.f61239d = 32;
                break;
            case "HMACSHA384":
                this.f61239d = 48;
                break;
            case "HMACSHA512":
                this.f61239d = 64;
                break;
            default:
                throw new NoSuchAlgorithmException("unknown Hmac algorithm: ".concat(str));
        }
        aVar.get();
    }

    @Override // p167hg.a
    public final byte[] a(int i10, byte[] bArr) throws GeneralSecurityException {
        if (i10 > this.f61239d) {
            throw new InvalidAlgorithmParameterException("tag size too big");
        }
        a aVar = this.f61236a;
        aVar.get().update(bArr);
        return Arrays.copyOf(aVar.get().doFinal(), i10);
    }
}
