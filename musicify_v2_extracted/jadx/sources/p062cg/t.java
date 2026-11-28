package p062cg;

import com.google.crypto.tink.shaded.protobuf.AbstractC4857h;
import com.google.crypto.tink.shaded.protobuf.C4864o;
import com.google.crypto.tink.shaded.protobuf.C4874z;
import com.google.crypto.tink.shaded.protobuf.P;
import java.security.GeneralSecurityException;
import p040bg.f;
import p187ig.K;
import p187ig.L;
import p187ig.y;
import p208jg.r;
import p208jg.s;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t extends f<K> {

    /* JADX INFO: compiled from: MusicApp */
    public class a extends f.a<L, K> {
        public a() {
            super(L.class);
        }

        @Override // bg.f.a
        public final K a(P p8) throws GeneralSecurityException {
            K.b bVarU = K.u();
            t.this.getClass();
            bVarU.h();
            K.q((K) bVarU.f55534b);
            byte[] bArrA = r.a(32);
            AbstractC4857h.f fVarF = AbstractC4857h.f(bArrA, 0, bArrA.length);
            bVarU.h();
            K.r((K) bVarU.f55534b, fVarF);
            return bVarU.f();
        }

        @Override // bg.f.a
        public final P b(AbstractC4857h abstractC4857h) throws C4874z {
            return L.p(abstractC4857h, C4864o.a());
        }

        @Override // bg.f.a
        public final /* bridge */ /* synthetic */ void c(P p8) throws GeneralSecurityException {
        }
    }

    @Override // p040bg.f
    public final String a() {
        return "type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key";
    }

    @Override // p040bg.f
    public final f.a<L, K> c() {
        return new a();
    }

    @Override // p040bg.f
    public final y.c d() {
        return y.c.SYMMETRIC;
    }

    @Override // p040bg.f
    public final P e(AbstractC4857h abstractC4857h) throws C4874z {
        return K.v(abstractC4857h, C4864o.a());
    }

    @Override // p040bg.f
    public final void f(P p8) throws GeneralSecurityException {
        K k10 = (K) p8;
        s.c(k10.t());
        if (k10.s().size() != 32) {
            throw new GeneralSecurityException("invalid XChaCha20Poly1305Key: incorrect key length");
        }
    }
}
