package p148gg;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.logging.Logger;
import p040bg.b;
import p040bg.k;
import p040bg.l;
import p040bg.m;
import p187ig.I;
import p208jg.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements m<k, k> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Logger f58850a = Logger.getLogger(e.class.getName());

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final l<k> f58851a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f58852b = {0};

        public a(l lVar) {
            this.f58851a = lVar;
        }

        /* JADX INFO: Removed unreachable split cross block B:30:0x0078 */
        @Override // p040bg.k
        public final void a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            if (bArr.length <= 5) {
                throw new GeneralSecurityException("tag too short");
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArr, 5);
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 5, bArr.length);
            l<k> lVar = this.f58851a;
            for (l.a<k> aVar : lVar.a(bArrCopyOf)) {
                try {
                    boolean zEquals = aVar.f36141d.equals(I.LEGACY);
                    k kVar = aVar.f36138a;
                    if (zEquals) {
                        kVar.a(bArrCopyOfRange, f.a(bArr2, this.f58852b));
                        return;
                    } else {
                        kVar.a(bArrCopyOfRange, bArr2);
                        return;
                    }
                } catch (GeneralSecurityException e10) {
                    e.f58850a.info("tag prefix matches a key, but cannot verify: " + e10);
                }
            }
            Iterator<l.a<k>> it = lVar.a(b.f36120a).iterator();
            while (it.hasNext()) {
                try {
                    it.next().f36138a.a(bArr, bArr2);
                    return;
                } catch (GeneralSecurityException unused) {
                }
            }
            throw new GeneralSecurityException("invalid MAC");
        }

        @Override // p040bg.k
        public final byte[] b(byte[] bArr) throws GeneralSecurityException {
            l<k> lVar = this.f58851a;
            return lVar.f36136b.f36141d.equals(I.LEGACY) ? f.a(lVar.f36136b.a(), lVar.f36136b.f36138a.b(f.a(bArr, this.f58852b))) : f.a(lVar.f36136b.a(), lVar.f36136b.f36138a.b(bArr));
        }
    }

    @Override // p040bg.m
    public final k a(l<k> lVar) throws GeneralSecurityException {
        return new a(lVar);
    }

    @Override // p040bg.m
    public final Class<k> b() {
        return k.class;
    }

    @Override // p040bg.m
    public final Class<k> c() {
        return k.class;
    }
}
