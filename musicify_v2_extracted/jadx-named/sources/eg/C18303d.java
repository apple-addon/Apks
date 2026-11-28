package eg;

import bg.C10023b;
import bg.C10033l;
import bg.InterfaceC10024c;
import bg.InterfaceC10034m;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.logging.Logger;
import p717jg.C19547f;

/* JADX INFO: renamed from: eg.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18303d implements InterfaceC10034m<InterfaceC10024c, InterfaceC10024c> {

    /* JADX INFO: renamed from: a */
    public static final Logger f58854a = Logger.getLogger(C18303d.class.getName());

    /* JADX INFO: renamed from: eg.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements InterfaceC10024c {

        /* JADX INFO: renamed from: a */
        public C10033l<InterfaceC10024c> f58855a;

        @Override // bg.InterfaceC10024c
        /* JADX INFO: renamed from: a */
        public final byte[] mo14263a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            C10033l<InterfaceC10024c> c10033l = this.f58855a;
            return C19547f.m25921a(c10033l.f36697b.m14289a(), c10033l.f36697b.f36699a.mo14263a(bArr, bArr2));
        }

        @Override // bg.InterfaceC10024c
        /* JADX INFO: renamed from: b */
        public final byte[] mo14264b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            int length = bArr.length;
            C10033l<InterfaceC10024c> c10033l = this.f58855a;
            if (length > 5) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, 5);
                byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, 5, bArr.length);
                Iterator<C10033l.a<InterfaceC10024c>> it = c10033l.m14288a(bArrCopyOfRange).iterator();
                while (it.hasNext()) {
                    try {
                        return it.next().f36699a.mo14264b(bArrCopyOfRange2, bArr2);
                    } catch (GeneralSecurityException e10) {
                        C18303d.f58854a.info("ciphertext prefix matches a key, but cannot decrypt: " + e10.toString());
                    }
                }
            }
            Iterator<C10033l.a<InterfaceC10024c>> it2 = c10033l.m14288a(C10023b.f36681a).iterator();
            while (it2.hasNext()) {
                try {
                    return it2.next().f36699a.mo14264b(bArr, bArr2);
                } catch (GeneralSecurityException unused) {
                }
            }
            throw new GeneralSecurityException("decryption failed");
        }
    }

    @Override // bg.InterfaceC10034m
    /* JADX INFO: renamed from: a */
    public final InterfaceC10024c mo14290a(C10033l<InterfaceC10024c> c10033l) throws GeneralSecurityException {
        a aVar = new a();
        aVar.f58855a = c10033l;
        return aVar;
    }

    @Override // bg.InterfaceC10034m
    /* JADX INFO: renamed from: b */
    public final Class<InterfaceC10024c> mo14291b() {
        return InterfaceC10024c.class;
    }

    @Override // bg.InterfaceC10034m
    /* JADX INFO: renamed from: c */
    public final Class<InterfaceC10024c> mo14292c() {
        return InterfaceC10024c.class;
    }
}
