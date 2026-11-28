package p062cg;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.logging.Logger;
import p040bg.l;
import p040bg.m;
import p208jg.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements m<p040bg.a, p040bg.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Logger f37288a = Logger.getLogger(b.class.getName());

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements p040bg.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final l<p040bg.a> f37289a;

        public a(l lVar) {
            this.f37289a = lVar;
        }

        @Override // p040bg.a
        public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            l<p040bg.a> lVar = this.f37289a;
            return f.a(lVar.f36136b.a(), lVar.f36136b.f36138a.a(bArr, bArr2));
        }

        @Override // p040bg.a
        public final byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            int length = bArr.length;
            l<p040bg.a> lVar = this.f37289a;
            if (length > 5) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, 5);
                byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, 5, bArr.length);
                Iterator<l.a<p040bg.a>> it = lVar.a(bArrCopyOfRange).iterator();
                while (it.hasNext()) {
                    try {
                        return it.next().f36138a.b(bArrCopyOfRange2, bArr2);
                    } catch (GeneralSecurityException e10) {
                        b.f37288a.info("ciphertext prefix matches a key, but cannot decrypt: " + e10.toString());
                    }
                }
            }
            Iterator<l.a<p040bg.a>> it2 = lVar.a(p040bg.b.f36120a).iterator();
            while (it2.hasNext()) {
                try {
                    return it2.next().f36138a.b(bArr, bArr2);
                } catch (GeneralSecurityException unused) {
                }
            }
            throw new GeneralSecurityException("decryption failed");
        }
    }

    @Override // p040bg.m
    public final p040bg.a a(l<p040bg.a> lVar) throws GeneralSecurityException {
        return new a(lVar);
    }

    @Override // p040bg.m
    public final Class<p040bg.a> b() {
        return p040bg.a.class;
    }

    @Override // p040bg.m
    public final Class<p040bg.a> c() {
        return p040bg.a.class;
    }
}
