package cg;

import bg.AbstractC10027f;
import com.google.crypto.tink.shaded.protobuf.AbstractC17746h;
import com.google.crypto.tink.shaded.protobuf.C17760o;
import com.google.crypto.tink.shaded.protobuf.C17777z;
import com.google.crypto.tink.shaded.protobuf.InterfaceC17722P;
import java.security.GeneralSecurityException;
import p696ig.C19198l;
import p696ig.C19199m;
import p696ig.C19211y;
import p717jg.C19559r;
import p717jg.C19560s;

/* JADX INFO: renamed from: cg.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10345i extends AbstractC10027f<C19198l> {

    /* JADX INFO: renamed from: cg.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends AbstractC10027f.a<C19199m, C19198l> {
        public a() {
            super(C19199m.class);
        }

        @Override // bg.AbstractC10027f.a
        /* JADX INFO: renamed from: a */
        public final C19198l mo14273a(InterfaceC17722P interfaceC17722P) throws GeneralSecurityException {
            C19198l.b bVarM25523u = C19198l.m25523u();
            byte[] bArrM25939a = C19559r.m25939a(((C19199m) interfaceC17722P).m25531r());
            AbstractC17746h.f fVarM22794f = AbstractC17746h.m22794f(bArrM25939a, 0, bArrM25939a.length);
            bVarM25523u.m23008h();
            C19198l.m25522r((C19198l) bVarM25523u.f57008b, fVarM22794f);
            C10345i.this.getClass();
            bVarM25523u.m23008h();
            C19198l.m25521q((C19198l) bVarM25523u.f57008b);
            return bVarM25523u.m23006f();
        }

        @Override // bg.AbstractC10027f.a
        /* JADX INFO: renamed from: b */
        public final InterfaceC17722P mo14274b(AbstractC17746h abstractC17746h) throws C17777z {
            return C19199m.m25530t(abstractC17746h, C17760o.m22927a());
        }

        @Override // bg.AbstractC10027f.a
        /* JADX INFO: renamed from: c */
        public final void mo14275c(InterfaceC17722P interfaceC17722P) throws GeneralSecurityException {
            C19560s.m25940a(((C19199m) interfaceC17722P).m25531r());
        }
    }

    @Override // bg.AbstractC10027f
    /* JADX INFO: renamed from: a */
    public final String mo14267a() {
        return "type.googleapis.com/google.crypto.tink.AesGcmKey";
    }

    @Override // bg.AbstractC10027f
    /* JADX INFO: renamed from: c */
    public final AbstractC10027f.a<C19199m, C19198l> mo14269c() {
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
        return C19198l.m25524v(abstractC17746h, C17760o.m22927a());
    }

    @Override // bg.AbstractC10027f
    /* JADX INFO: renamed from: f */
    public final void mo14272f(InterfaceC17722P interfaceC17722P) throws GeneralSecurityException {
        C19198l c19198l = (C19198l) interfaceC17722P;
        C19560s.m25942c(c19198l.m25526t());
        C19560s.m25940a(c19198l.m25525s().size());
    }
}
