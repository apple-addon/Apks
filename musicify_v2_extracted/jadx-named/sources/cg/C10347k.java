package cg;

import bg.AbstractC10027f;
import com.google.crypto.tink.shaded.protobuf.AbstractC17746h;
import com.google.crypto.tink.shaded.protobuf.C17760o;
import com.google.crypto.tink.shaded.protobuf.C17777z;
import com.google.crypto.tink.shaded.protobuf.InterfaceC17722P;
import java.security.GeneralSecurityException;
import p696ig.C19200n;
import p696ig.C19201o;
import p696ig.C19211y;
import p717jg.C19559r;
import p717jg.C19560s;

/* JADX INFO: renamed from: cg.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10347k extends AbstractC10027f<C19200n> {

    /* JADX INFO: renamed from: cg.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends AbstractC10027f.a<C19201o, C19200n> {
        public a() {
            super(C19201o.class);
        }

        @Override // bg.AbstractC10027f.a
        /* JADX INFO: renamed from: a */
        public final C19200n mo14273a(InterfaceC17722P interfaceC17722P) throws GeneralSecurityException {
            C19200n.b bVarM25535u = C19200n.m25535u();
            byte[] bArrM25939a = C19559r.m25939a(((C19201o) interfaceC17722P).m25540p());
            AbstractC17746h.f fVarM22794f = AbstractC17746h.m22794f(bArrM25939a, 0, bArrM25939a.length);
            bVarM25535u.m23008h();
            C19200n.m25534r((C19200n) bVarM25535u.f57008b, fVarM22794f);
            C10347k.this.getClass();
            bVarM25535u.m23008h();
            C19200n.m25533q((C19200n) bVarM25535u.f57008b);
            return bVarM25535u.m23006f();
        }

        @Override // bg.AbstractC10027f.a
        /* JADX INFO: renamed from: b */
        public final InterfaceC17722P mo14274b(AbstractC17746h abstractC17746h) throws C17777z {
            return C19201o.m25539q(abstractC17746h, C17760o.m22927a());
        }

        @Override // bg.AbstractC10027f.a
        /* JADX INFO: renamed from: c */
        public final void mo14275c(InterfaceC17722P interfaceC17722P) throws GeneralSecurityException {
            C19560s.m25940a(((C19201o) interfaceC17722P).m25540p());
        }
    }

    @Override // bg.AbstractC10027f
    /* JADX INFO: renamed from: a */
    public final String mo14267a() {
        return "type.googleapis.com/google.crypto.tink.AesGcmSivKey";
    }

    @Override // bg.AbstractC10027f
    /* JADX INFO: renamed from: c */
    public final AbstractC10027f.a<C19201o, C19200n> mo14269c() {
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
        return C19200n.m25536v(abstractC17746h, C17760o.m22927a());
    }

    @Override // bg.AbstractC10027f
    /* JADX INFO: renamed from: f */
    public final void mo14272f(InterfaceC17722P interfaceC17722P) throws GeneralSecurityException {
        C19200n c19200n = (C19200n) interfaceC17722P;
        C19560s.m25942c(c19200n.m25538t());
        C19560s.m25940a(c19200n.m25537s().size());
    }
}
