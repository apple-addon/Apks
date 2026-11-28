package eg;

import bg.AbstractC10027f;
import com.google.crypto.tink.shaded.protobuf.AbstractC17746h;
import com.google.crypto.tink.shaded.protobuf.C17760o;
import com.google.crypto.tink.shaded.protobuf.C17777z;
import com.google.crypto.tink.shaded.protobuf.InterfaceC17722P;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import p696ig.C19202p;
import p696ig.C19203q;
import p696ig.C19211y;
import p717jg.C19559r;
import p717jg.C19560s;

/* JADX INFO: renamed from: eg.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18301b extends AbstractC10027f<C19202p> {

    /* JADX INFO: renamed from: eg.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends AbstractC10027f.a<C19203q, C19202p> {
        public a() {
            super(C19203q.class);
        }

        @Override // bg.AbstractC10027f.a
        /* JADX INFO: renamed from: a */
        public final C19202p mo14273a(InterfaceC17722P interfaceC17722P) throws GeneralSecurityException {
            C19202p.b bVarM25544u = C19202p.m25544u();
            byte[] bArrM25939a = C19559r.m25939a(((C19203q) interfaceC17722P).m25552r());
            AbstractC17746h.f fVarM22794f = AbstractC17746h.m22794f(bArrM25939a, 0, bArrM25939a.length);
            bVarM25544u.m23008h();
            C19202p.m25543r((C19202p) bVarM25544u.f57008b, fVarM22794f);
            C18301b.this.getClass();
            bVarM25544u.m23008h();
            C19202p.m25542q((C19202p) bVarM25544u.f57008b);
            return bVarM25544u.m23006f();
        }

        @Override // bg.AbstractC10027f.a
        /* JADX INFO: renamed from: b */
        public final InterfaceC17722P mo14274b(AbstractC17746h abstractC17746h) throws C17777z {
            return C19203q.m25551t(abstractC17746h, C17760o.m22927a());
        }

        @Override // bg.AbstractC10027f.a
        /* JADX INFO: renamed from: c */
        public final void mo14275c(InterfaceC17722P interfaceC17722P) throws GeneralSecurityException {
            C19203q c19203q = (C19203q) interfaceC17722P;
            if (c19203q.m25552r() == 64) {
                return;
            }
            throw new InvalidAlgorithmParameterException("invalid key size: " + c19203q.m25552r() + ". Valid keys must have 64 bytes.");
        }
    }

    @Override // bg.AbstractC10027f
    /* JADX INFO: renamed from: a */
    public final String mo14267a() {
        return "type.googleapis.com/google.crypto.tink.AesSivKey";
    }

    @Override // bg.AbstractC10027f
    /* JADX INFO: renamed from: c */
    public final AbstractC10027f.a<C19203q, C19202p> mo14269c() {
        return new a();
    }

    @Override // bg.AbstractC10027f
    /* JADX INFO: renamed from: d */
    public final C19211y.c mo14270d() {
        return C19211y.c.SYMMETRIC;
    }

    @Override // bg.AbstractC10027f
    /* JADX INFO: renamed from: e */
    public final InterfaceC17722P mo14271e(AbstractC17746h abstractC17746h) throws C17777z {
        return C19202p.m25545v(abstractC17746h, C17760o.m22927a());
    }

    @Override // bg.AbstractC10027f
    /* JADX INFO: renamed from: f */
    public final void mo14272f(InterfaceC17722P interfaceC17722P) throws GeneralSecurityException {
        C19202p c19202p = (C19202p) interfaceC17722P;
        C19560s.m25942c(c19202p.m25547t());
        if (c19202p.m25546s().size() == 64) {
            return;
        }
        throw new InvalidKeyException("invalid key size: " + c19202p.m25546s().size() + ". Valid keys must have 64 bytes.");
    }
}
