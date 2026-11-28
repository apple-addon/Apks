package cg;

import bg.C10023b;
import bg.C10033l;
import bg.InterfaceC10022a;
import bg.InterfaceC10034m;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.logging.Logger;
import p717jg.C19547f;

/* JADX INFO: renamed from: cg.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10338b implements InterfaceC10034m<InterfaceC10022a, InterfaceC10022a> {

    /* JADX INFO: renamed from: a */
    public static final Logger f37870a = Logger.getLogger(C10338b.class.getName());

    /* JADX INFO: renamed from: cg.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements InterfaceC10022a {

        /* JADX INFO: renamed from: a */
        public final C10033l<InterfaceC10022a> f37871a;

        public a(C10033l c10033l) {
            this.f37871a = c10033l;
        }

        @Override // bg.InterfaceC10022a
        /* JADX INFO: renamed from: a */
        public final byte[] mo14261a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            C10033l<InterfaceC10022a> c10033l = this.f37871a;
            return C19547f.m25921a(c10033l.f36697b.m14289a(), c10033l.f36697b.f36699a.mo14261a(bArr, bArr2));
        }

        @Override // bg.InterfaceC10022a
        /* JADX INFO: renamed from: b */
        public final byte[] mo14262b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            int length = bArr.length;
            C10033l<InterfaceC10022a> c10033l = this.f37871a;
            if (length > 5) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, 5);
                byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, 5, bArr.length);
                Iterator<C10033l.a<InterfaceC10022a>> it = c10033l.m14288a(bArrCopyOfRange).iterator();
                while (it.hasNext()) {
                    try {
                        return it.next().f36699a.mo14262b(bArrCopyOfRange2, bArr2);
                    } catch (GeneralSecurityException e10) {
                        C10338b.f37870a.info("ciphertext prefix matches a key, but cannot decrypt: " + e10.toString());
                    }
                }
            }
            Iterator<C10033l.a<InterfaceC10022a>> it2 = c10033l.m14288a(C10023b.f36681a).iterator();
            while (it2.hasNext()) {
                try {
                    return it2.next().f36699a.mo14262b(bArr, bArr2);
                } catch (GeneralSecurityException unused) {
                }
            }
            throw new GeneralSecurityException("decryption failed");
        }
    }

    @Override // bg.InterfaceC10034m
    /* JADX INFO: renamed from: a */
    public final InterfaceC10022a mo14290a(C10033l<InterfaceC10022a> c10033l) throws GeneralSecurityException {
        return new a(c10033l);
    }

    @Override // bg.InterfaceC10034m
    /* JADX INFO: renamed from: b */
    public final Class<InterfaceC10022a> mo14291b() {
        return InterfaceC10022a.class;
    }

    @Override // bg.InterfaceC10034m
    /* JADX INFO: renamed from: c */
    public final Class<InterfaceC10022a> mo14292c() {
        return InterfaceC10022a.class;
    }
}
