package cg;

import bg.AbstractC10027f;
import com.google.crypto.tink.shaded.protobuf.AbstractC17746h;
import com.google.crypto.tink.shaded.protobuf.C17760o;
import com.google.crypto.tink.shaded.protobuf.C17777z;
import com.google.crypto.tink.shaded.protobuf.InterfaceC17722P;
import java.security.GeneralSecurityException;
import p696ig.C19181G;
import p696ig.C19182H;
import p696ig.C19211y;
import p717jg.C19560s;

/* JADX INFO: renamed from: cg.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10354r extends AbstractC10027f<C19181G> {

    /* JADX INFO: renamed from: cg.r$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends AbstractC10027f.a<C19182H, C19181G> {
        public a() {
            super(C19182H.class);
        }

        @Override // bg.AbstractC10027f.a
        /* JADX INFO: renamed from: a */
        public final C19181G mo14273a(InterfaceC17722P interfaceC17722P) throws GeneralSecurityException {
            C19181G.b bVarM25449u = C19181G.m25449u();
            bVarM25449u.m23008h();
            C19181G.m25448r((C19181G) bVarM25449u.f57008b, (C19182H) interfaceC17722P);
            C10354r.this.getClass();
            bVarM25449u.m23008h();
            C19181G.m25447q((C19181G) bVarM25449u.f57008b);
            return bVarM25449u.m23006f();
        }

        @Override // bg.AbstractC10027f.a
        /* JADX INFO: renamed from: b */
        public final InterfaceC17722P mo14274b(AbstractC17746h abstractC17746h) throws C17777z {
            return C19182H.m25454s(abstractC17746h, C17760o.m22927a());
        }

        @Override // bg.AbstractC10027f.a
        /* JADX INFO: renamed from: c */
        public final /* bridge */ /* synthetic */ void mo14275c(InterfaceC17722P interfaceC17722P) throws GeneralSecurityException {
        }
    }

    @Override // bg.AbstractC10027f
    /* JADX INFO: renamed from: a */
    public final String mo14267a() {
        return "type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey";
    }

    @Override // bg.AbstractC10027f
    /* JADX INFO: renamed from: c */
    public final AbstractC10027f.a<C19182H, C19181G> mo14269c() {
        return new a();
    }

    @Override // bg.AbstractC10027f
    /* JADX INFO: renamed from: d */
    public final C19211y.c mo14270d() {
        return C19211y.c.REMOTE;
    }

    @Override // bg.AbstractC10027f
    /* JADX INFO: renamed from: e */
    public final InterfaceC17722P mo14271e(AbstractC17746h abstractC17746h) throws C17777z {
        return C19181G.m25450v(abstractC17746h, C17760o.m22927a());
    }

    @Override // bg.AbstractC10027f
    /* JADX INFO: renamed from: f */
    public final void mo14272f(InterfaceC17722P interfaceC17722P) throws GeneralSecurityException {
        C19560s.m25942c(((C19181G) interfaceC17722P).m25452t());
    }
}
