package cg;

import bg.AbstractC10027f;
import com.google.crypto.tink.shaded.protobuf.AbstractC17746h;
import com.google.crypto.tink.shaded.protobuf.C17760o;
import com.google.crypto.tink.shaded.protobuf.C17777z;
import com.google.crypto.tink.shaded.protobuf.InterfaceC17722P;
import java.security.GeneralSecurityException;
import p696ig.C19204r;
import p696ig.C19205s;
import p696ig.C19211y;
import p717jg.C19559r;
import p717jg.C19560s;

/* JADX INFO: renamed from: cg.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10349m extends AbstractC10027f<C19204r> {

    /* JADX INFO: renamed from: cg.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends AbstractC10027f.a<C19205s, C19204r> {
        public a() {
            super(C19205s.class);
        }

        @Override // bg.AbstractC10027f.a
        /* JADX INFO: renamed from: a */
        public final C19204r mo14273a(InterfaceC17722P interfaceC17722P) throws GeneralSecurityException {
            C19204r.b bVarM25556u = C19204r.m25556u();
            C10349m.this.getClass();
            bVarM25556u.m23008h();
            C19204r.m25554q((C19204r) bVarM25556u.f57008b);
            byte[] bArrM25939a = C19559r.m25939a(32);
            AbstractC17746h.f fVarM22794f = AbstractC17746h.m22794f(bArrM25939a, 0, bArrM25939a.length);
            bVarM25556u.m23008h();
            C19204r.m25555r((C19204r) bVarM25556u.f57008b, fVarM22794f);
            return bVarM25556u.m23006f();
        }

        @Override // bg.AbstractC10027f.a
        /* JADX INFO: renamed from: b */
        public final InterfaceC17722P mo14274b(AbstractC17746h abstractC17746h) throws C17777z {
            return C19205s.m25560p(abstractC17746h, C17760o.m22927a());
        }

        @Override // bg.AbstractC10027f.a
        /* JADX INFO: renamed from: c */
        public final /* bridge */ /* synthetic */ void mo14275c(InterfaceC17722P interfaceC17722P) throws GeneralSecurityException {
        }
    }

    @Override // bg.AbstractC10027f
    /* JADX INFO: renamed from: a */
    public final String mo14267a() {
        return "type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key";
    }

    @Override // bg.AbstractC10027f
    /* JADX INFO: renamed from: c */
    public final AbstractC10027f.a<C19205s, C19204r> mo14269c() {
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
        return C19204r.m25557v(abstractC17746h, C17760o.m22927a());
    }

    @Override // bg.AbstractC10027f
    /* JADX INFO: renamed from: f */
    public final void mo14272f(InterfaceC17722P interfaceC17722P) throws GeneralSecurityException {
        C19204r c19204r = (C19204r) interfaceC17722P;
        C19560s.m25942c(c19204r.m25559t());
        if (c19204r.m25558s().size() != 32) {
            throw new GeneralSecurityException("invalid ChaCha20Poly1305Key: incorrect key length");
        }
    }
}
