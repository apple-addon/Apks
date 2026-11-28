package p062cg;

import com.google.crypto.tink.shaded.protobuf.AbstractC4857h;
import com.google.crypto.tink.shaded.protobuf.C4864o;
import com.google.crypto.tink.shaded.protobuf.C4874z;
import com.google.crypto.tink.shaded.protobuf.P;
import java.security.GeneralSecurityException;
import p040bg.f;
import p187ig.n;
import p187ig.o;
import p187ig.y;
import p208jg.r;
import p208jg.s;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends f<n> {

    /* JADX INFO: compiled from: MusicApp */
    public class a extends f.a<o, n> {
        public a() {
            super(o.class);
        }

        @Override // bg.f.a
        public final n a(P p8) throws GeneralSecurityException {
            n.b bVarU = n.u();
            byte[] bArrA = r.a(((o) p8).p());
            AbstractC4857h.f fVarF = AbstractC4857h.f(bArrA, 0, bArrA.length);
            bVarU.h();
            n.r((n) bVarU.f55534b, fVarF);
            k.this.getClass();
            bVarU.h();
            n.q((n) bVarU.f55534b);
            return bVarU.f();
        }

        @Override // bg.f.a
        public final P b(AbstractC4857h abstractC4857h) throws C4874z {
            return o.q(abstractC4857h, C4864o.a());
        }

        @Override // bg.f.a
        public final void c(P p8) throws GeneralSecurityException {
            s.a(((o) p8).p());
        }
    }

    @Override // p040bg.f
    public final String a() {
        return "type.googleapis.com/google.crypto.tink.AesGcmSivKey";
    }

    @Override // p040bg.f
    public final f.a<o, n> c() {
        return new a();
    }

    @Override // p040bg.f
    public final y.c d() {
        return y.c.SYMMETRIC;
    }

    @Override // p040bg.f
    public final P e(AbstractC4857h abstractC4857h) throws C4874z {
        return n.v(abstractC4857h, C4864o.a());
    }

    @Override // p040bg.f
    public final void f(P p8) throws GeneralSecurityException {
        n nVar = (n) p8;
        s.c(nVar.t());
        s.a(nVar.s().size());
    }
}
