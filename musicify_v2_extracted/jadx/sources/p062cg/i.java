package p062cg;

import com.google.crypto.tink.shaded.protobuf.AbstractC4857h;
import com.google.crypto.tink.shaded.protobuf.C4864o;
import com.google.crypto.tink.shaded.protobuf.C4874z;
import com.google.crypto.tink.shaded.protobuf.P;
import java.security.GeneralSecurityException;
import p040bg.f;
import p187ig.C5077l;
import p187ig.m;
import p187ig.y;
import p208jg.r;
import p208jg.s;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends f<C5077l> {

    /* JADX INFO: compiled from: MusicApp */
    public class a extends f.a<m, C5077l> {
        public a() {
            super(m.class);
        }

        @Override // bg.f.a
        public final C5077l a(P p8) throws GeneralSecurityException {
            C5077l.b bVarU = C5077l.u();
            byte[] bArrA = r.a(((m) p8).r());
            AbstractC4857h.f fVarF = AbstractC4857h.f(bArrA, 0, bArrA.length);
            bVarU.h();
            C5077l.r((C5077l) bVarU.f55534b, fVarF);
            i.this.getClass();
            bVarU.h();
            C5077l.q((C5077l) bVarU.f55534b);
            return bVarU.f();
        }

        @Override // bg.f.a
        public final P b(AbstractC4857h abstractC4857h) throws C4874z {
            return m.t(abstractC4857h, C4864o.a());
        }

        @Override // bg.f.a
        public final void c(P p8) throws GeneralSecurityException {
            s.a(((m) p8).r());
        }
    }

    @Override // p040bg.f
    public final String a() {
        return "type.googleapis.com/google.crypto.tink.AesGcmKey";
    }

    @Override // p040bg.f
    public final f.a<m, C5077l> c() {
        return new a();
    }

    @Override // p040bg.f
    public final y.c d() {
        return y.c.SYMMETRIC;
    }

    @Override // p040bg.f
    public final P e(AbstractC4857h abstractC4857h) throws C4874z {
        return C5077l.v(abstractC4857h, C4864o.a());
    }

    @Override // p040bg.f
    public final void f(P p8) throws GeneralSecurityException {
        C5077l c5077l = (C5077l) p8;
        s.c(c5077l.t());
        s.a(c5077l.s().size());
    }
}
