package p106eg;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.logging.Logger;
import p040bg.b;
import p040bg.c;
import p040bg.l;
import p040bg.m;
import p208jg.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements m<c, c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Logger f57333a = Logger.getLogger(d.class.getName());

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public l<c> f57334a;

        @Override // p040bg.c
        public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            l<c> lVar = this.f57334a;
            return f.a(lVar.f36136b.a(), lVar.f36136b.f36138a.a(bArr, bArr2));
        }

        @Override // p040bg.c
        public final byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            int length = bArr.length;
            l<c> lVar = this.f57334a;
            if (length > 5) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, 5);
                byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, 5, bArr.length);
                Iterator<l.a<c>> it = lVar.a(bArrCopyOfRange).iterator();
                while (it.hasNext()) {
                    try {
                        return it.next().f36138a.b(bArrCopyOfRange2, bArr2);
                    } catch (GeneralSecurityException e10) {
                        d.f57333a.info("ciphertext prefix matches a key, but cannot decrypt: " + e10.toString());
                    }
                }
            }
            Iterator<l.a<c>> it2 = lVar.a(b.f36120a).iterator();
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
    public final c a(l<c> lVar) throws GeneralSecurityException {
        a aVar = new a();
        aVar.f57334a = lVar;
        return aVar;
    }

    @Override // p040bg.m
    public final Class<c> b() {
        return c.class;
    }

    @Override // p040bg.m
    public final Class<c> c() {
        return c.class;
    }
}
