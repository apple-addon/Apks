package p106eg;

import com.google.crypto.tink.shaded.protobuf.AbstractC4857h;
import com.google.crypto.tink.shaded.protobuf.C4864o;
import com.google.crypto.tink.shaded.protobuf.C4874z;
import com.google.crypto.tink.shaded.protobuf.P;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import p040bg.f;
import p187ig.p;
import p187ig.q;
import p187ig.y;
import p208jg.r;
import p208jg.s;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends f<p> {

    /* JADX INFO: compiled from: MusicApp */
    public class a extends f.a<q, p> {
        public a() {
            super(q.class);
        }

        @Override // bg.f.a
        public final p a(P p8) throws GeneralSecurityException {
            p.b bVarU = p.u();
            byte[] bArrA = r.a(((q) p8).r());
            AbstractC4857h.f fVarF = AbstractC4857h.f(bArrA, 0, bArrA.length);
            bVarU.h();
            p.r((p) bVarU.f55534b, fVarF);
            b.this.getClass();
            bVarU.h();
            p.q((p) bVarU.f55534b);
            return bVarU.f();
        }

        @Override // bg.f.a
        public final P b(AbstractC4857h abstractC4857h) throws C4874z {
            return q.t(abstractC4857h, C4864o.a());
        }

        @Override // bg.f.a
        public final void c(P p8) throws GeneralSecurityException {
            q qVar = (q) p8;
            if (qVar.r() == 64) {
                return;
            }
            throw new InvalidAlgorithmParameterException("invalid key size: " + qVar.r() + ". Valid keys must have 64 bytes.");
        }
    }

    @Override // p040bg.f
    public final String a() {
        return "type.googleapis.com/google.crypto.tink.AesSivKey";
    }

    @Override // p040bg.f
    public final f.a<q, p> c() {
        return new a();
    }

    @Override // p040bg.f
    public final y.c d() {
        return y.c.SYMMETRIC;
    }

    @Override // p040bg.f
    public final P e(AbstractC4857h abstractC4857h) throws C4874z {
        return p.v(abstractC4857h, C4864o.a());
    }

    @Override // p040bg.f
    public final void f(P p8) throws GeneralSecurityException {
        p pVar = (p) p8;
        s.c(pVar.t());
        if (pVar.s().size() == 64) {
            return;
        }
        throw new InvalidKeyException("invalid key size: " + pVar.s().size() + ". Valid keys must have 64 bytes.");
    }
}
