package cg;

import bg.AbstractC10027f;
import com.google.crypto.tink.shaded.protobuf.AbstractC17746h;
import com.google.crypto.tink.shaded.protobuf.C17760o;
import com.google.crypto.tink.shaded.protobuf.C17777z;
import com.google.crypto.tink.shaded.protobuf.InterfaceC17722P;
import java.security.GeneralSecurityException;
import p696ig.C19195i;
import p696ig.C19196j;
import p696ig.C19197k;
import p696ig.C19211y;
import p717jg.C19559r;
import p717jg.C19560s;

/* JADX INFO: renamed from: cg.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10343g extends AbstractC10027f<C19195i> {

    /* JADX INFO: renamed from: cg.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends AbstractC10027f.a<C19196j, C19195i> {
        public a() {
            super(C19196j.class);
        }

        @Override // bg.AbstractC10027f.a
        /* JADX INFO: renamed from: a */
        public final C19195i mo14273a(InterfaceC17722P interfaceC17722P) throws GeneralSecurityException {
            C19196j c19196j = (C19196j) interfaceC17722P;
            C19195i.b bVarM25510w = C19195i.m25510w();
            byte[] bArrM25939a = C19559r.m25939a(c19196j.m25516p());
            AbstractC17746h.f fVarM22794f = AbstractC17746h.m22794f(bArrM25939a, 0, bArrM25939a.length);
            bVarM25510w.m23008h();
            C19195i.m25509s((C19195i) bVarM25510w.f57008b, fVarM22794f);
            C19197k c19197kM25517q = c19196j.m25517q();
            bVarM25510w.m23008h();
            C19195i.m25508r((C19195i) bVarM25510w.f57008b, c19197kM25517q);
            C10343g.this.getClass();
            bVarM25510w.m23008h();
            C19195i.m25507q((C19195i) bVarM25510w.f57008b);
            return bVarM25510w.m23006f();
        }

        @Override // bg.AbstractC10027f.a
        /* JADX INFO: renamed from: b */
        public final InterfaceC17722P mo14274b(AbstractC17746h abstractC17746h) throws C17777z {
            return C19196j.m25515r(abstractC17746h, C17760o.m22927a());
        }

        @Override // bg.AbstractC10027f.a
        /* JADX INFO: renamed from: c */
        public final void mo14275c(InterfaceC17722P interfaceC17722P) throws GeneralSecurityException {
            C19196j c19196j = (C19196j) interfaceC17722P;
            C19560s.m25940a(c19196j.m25516p());
            if (c19196j.m25517q().m25519q() != 12 && c19196j.m25517q().m25519q() != 16) {
                throw new GeneralSecurityException("invalid IV size; acceptable values have 12 or 16 bytes");
            }
        }
    }

    @Override // bg.AbstractC10027f
    /* JADX INFO: renamed from: a */
    public final String mo14267a() {
        return "type.googleapis.com/google.crypto.tink.AesEaxKey";
    }

    @Override // bg.AbstractC10027f
    /* JADX INFO: renamed from: c */
    public final AbstractC10027f.a<C19196j, C19195i> mo14269c() {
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
        return C19195i.m25511x(abstractC17746h, C17760o.m22927a());
    }

    @Override // bg.AbstractC10027f
    /* JADX INFO: renamed from: f */
    public final void mo14272f(InterfaceC17722P interfaceC17722P) throws GeneralSecurityException {
        C19195i c19195i = (C19195i) interfaceC17722P;
        C19560s.m25942c(c19195i.m25514v());
        C19560s.m25940a(c19195i.m25512t().size());
        if (c19195i.m25513u().m25519q() != 12 && c19195i.m25513u().m25519q() != 16) {
            throw new GeneralSecurityException("invalid IV size; acceptable values have 12 or 16 bytes");
        }
    }
}
