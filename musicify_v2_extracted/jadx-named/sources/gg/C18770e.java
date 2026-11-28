package gg;

import bg.C10023b;
import bg.C10033l;
import bg.InterfaceC10032k;
import bg.InterfaceC10034m;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.logging.Logger;
import p696ig.EnumC19183I;
import p717jg.C19547f;

/* JADX INFO: renamed from: gg.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18770e implements InterfaceC10034m<InterfaceC10032k, InterfaceC10032k> {

    /* JADX INFO: renamed from: a */
    public static final Logger f60410a = Logger.getLogger(C18770e.class.getName());

    /* JADX INFO: renamed from: gg.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements InterfaceC10032k {

        /* JADX INFO: renamed from: a */
        public final C10033l<InterfaceC10032k> f60411a;

        /* JADX INFO: renamed from: b */
        public final byte[] f60412b = {0};

        public a(C10033l c10033l) {
            this.f60411a = c10033l;
        }

        /* JADX INFO: Removed unreachable split cross block B:30:0x0078 */
        @Override // bg.InterfaceC10032k
        /* JADX INFO: renamed from: a */
        public final void mo14286a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            if (bArr.length <= 5) {
                throw new GeneralSecurityException("tag too short");
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArr, 5);
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 5, bArr.length);
            C10033l<InterfaceC10032k> c10033l = this.f60411a;
            for (C10033l.a<InterfaceC10032k> aVar : c10033l.m14288a(bArrCopyOf)) {
                try {
                    boolean zEquals = aVar.f36702d.equals(EnumC19183I.LEGACY);
                    InterfaceC10032k interfaceC10032k = aVar.f36699a;
                    if (zEquals) {
                        interfaceC10032k.mo14286a(bArrCopyOfRange, C19547f.m25921a(bArr2, this.f60412b));
                        return;
                    } else {
                        interfaceC10032k.mo14286a(bArrCopyOfRange, bArr2);
                        return;
                    }
                } catch (GeneralSecurityException e10) {
                    C18770e.f60410a.info("tag prefix matches a key, but cannot verify: " + e10);
                }
            }
            Iterator<C10033l.a<InterfaceC10032k>> it = c10033l.m14288a(C10023b.f36681a).iterator();
            while (it.hasNext()) {
                try {
                    it.next().f36699a.mo14286a(bArr, bArr2);
                    return;
                } catch (GeneralSecurityException unused) {
                }
            }
            throw new GeneralSecurityException("invalid MAC");
        }

        @Override // bg.InterfaceC10032k
        /* JADX INFO: renamed from: b */
        public final byte[] mo14287b(byte[] bArr) throws GeneralSecurityException {
            C10033l<InterfaceC10032k> c10033l = this.f60411a;
            return c10033l.f36697b.f36702d.equals(EnumC19183I.LEGACY) ? C19547f.m25921a(c10033l.f36697b.m14289a(), c10033l.f36697b.f36699a.mo14287b(C19547f.m25921a(bArr, this.f60412b))) : C19547f.m25921a(c10033l.f36697b.m14289a(), c10033l.f36697b.f36699a.mo14287b(bArr));
        }
    }

    @Override // bg.InterfaceC10034m
    /* JADX INFO: renamed from: a */
    public final InterfaceC10032k mo14290a(C10033l<InterfaceC10032k> c10033l) throws GeneralSecurityException {
        return new a(c10033l);
    }

    @Override // bg.InterfaceC10034m
    /* JADX INFO: renamed from: b */
    public final Class<InterfaceC10032k> mo14291b() {
        return InterfaceC10032k.class;
    }

    @Override // bg.InterfaceC10034m
    /* JADX INFO: renamed from: c */
    public final Class<InterfaceC10032k> mo14292c() {
        return InterfaceC10032k.class;
    }
}
