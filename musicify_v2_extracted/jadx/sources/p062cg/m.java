package p062cg;

import com.google.crypto.tink.shaded.protobuf.AbstractC4857h;
import com.google.crypto.tink.shaded.protobuf.C4864o;
import com.google.crypto.tink.shaded.protobuf.C4874z;
import com.google.crypto.tink.shaded.protobuf.P;
import java.security.GeneralSecurityException;
import p040bg.f;
import p187ig.r;
import p187ig.s;
import p187ig.y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m extends f<r> {

    /* JADX INFO: compiled from: MusicApp */
    public class a extends f.a<s, r> {
        public a() {
            super(s.class);
        }

        @Override // bg.f.a
        public final r a(P p8) throws GeneralSecurityException {
            r.b bVarU = r.u();
            m.this.getClass();
            bVarU.h();
            r.q((r) bVarU.f55534b);
            byte[] bArrA = p208jg.r.a(32);
            AbstractC4857h.f fVarF = AbstractC4857h.f(bArrA, 0, bArrA.length);
            bVarU.h();
            r.r((r) bVarU.f55534b, fVarF);
            return bVarU.f();
        }

        @Override // bg.f.a
        public final P b(AbstractC4857h abstractC4857h) throws C4874z {
            return s.p(abstractC4857h, C4864o.a());
        }

        @Override // bg.f.a
        public final /* bridge */ /* synthetic */ void c(P p8) throws GeneralSecurityException {
        }
    }

    @Override // p040bg.f
    public final String a() {
        return "type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key";
    }

    @Override // p040bg.f
    public final f.a<s, r> c() {
        return new a();
    }

    @Override // p040bg.f
    public final y.c d() {
        return y.c.SYMMETRIC;
    }

    @Override // p040bg.f
    public final P e(AbstractC4857h abstractC4857h) throws C4874z {
        return r.v(abstractC4857h, C4864o.a());
    }

    @Override // p040bg.f
    public final void f(P p8) throws GeneralSecurityException {
        r rVar = (r) p8;
        p208jg.s.c(rVar.t());
        if (rVar.s().size() != 32) {
            throw new GeneralSecurityException("invalid ChaCha20Poly1305Key: incorrect key length");
        }
    }
}
