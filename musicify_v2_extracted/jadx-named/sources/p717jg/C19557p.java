package p717jg;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import p677hg.InterfaceC18959a;

/* JADX INFO: renamed from: jg.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19557p implements InterfaceC18959a {

    /* JADX INFO: renamed from: a */
    public final a f62825a;

    /* JADX INFO: renamed from: b */
    public final String f62826b;

    /* JADX INFO: renamed from: c */
    public final SecretKeySpec f62827c;

    /* JADX INFO: renamed from: d */
    public final int f62828d;

    /* JADX INFO: renamed from: jg.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends ThreadLocal<Mac> {
        public a() {
        }

        @Override // java.lang.ThreadLocal
        public final Mac initialValue() {
            C19557p c19557p = C19557p.this;
            try {
                Mac macM25937a = C19553l.f62819f.m25937a(c19557p.f62826b);
                macM25937a.init(c19557p.f62827c);
                return macM25937a;
            } catch (GeneralSecurityException e10) {
                throw new IllegalStateException(e10);
            }
        }
    }

    public C19557p(String str, SecretKeySpec secretKeySpec) throws GeneralSecurityException {
        a aVar = new a();
        this.f62825a = aVar;
        this.f62826b = str;
        this.f62827c = secretKeySpec;
        if (secretKeySpec.getEncoded().length < 16) {
            throw new InvalidAlgorithmParameterException("key size too small, need at least 16 bytes");
        }
        switch (str) {
            case "HMACSHA1":
                this.f62828d = 20;
                break;
            case "HMACSHA256":
                this.f62828d = 32;
                break;
            case "HMACSHA384":
                this.f62828d = 48;
                break;
            case "HMACSHA512":
                this.f62828d = 64;
                break;
            default:
                throw new NoSuchAlgorithmException("unknown Hmac algorithm: ".concat(str));
        }
        aVar.get();
    }

    @Override // p677hg.InterfaceC18959a
    /* JADX INFO: renamed from: a */
    public final byte[] mo25154a(int i10, byte[] bArr) throws GeneralSecurityException {
        if (i10 > this.f62828d) {
            throw new InvalidAlgorithmParameterException("tag size too big");
        }
        a aVar = this.f62825a;
        aVar.get().update(bArr);
        return Arrays.copyOf(aVar.get().doFinal(), i10);
    }
}
