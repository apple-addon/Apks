package p062cg;

import com.google.crypto.tink.shaded.protobuf.AbstractC4857h;
import com.google.crypto.tink.shaded.protobuf.C4864o;
import com.google.crypto.tink.shaded.protobuf.C4874z;
import com.google.crypto.tink.shaded.protobuf.P;
import java.security.GeneralSecurityException;
import p040bg.f;
import p187ig.G;
import p187ig.H;
import p187ig.y;
import p208jg.s;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r extends f<G> {

    /* JADX INFO: compiled from: MusicApp */
    public class a extends f.a<H, G> {
        public a() {
            super(H.class);
        }

        @Override // bg.f.a
        public final G a(P p8) throws GeneralSecurityException {
            G.b bVarU = G.u();
            bVarU.h();
            G.r((G) bVarU.f55534b, (H) p8);
            r.this.getClass();
            bVarU.h();
            G.q((G) bVarU.f55534b);
            return bVarU.f();
        }

        @Override // bg.f.a
        public final P b(AbstractC4857h abstractC4857h) throws C4874z {
            return H.s(abstractC4857h, C4864o.a());
        }

        @Override // bg.f.a
        public final /* bridge */ /* synthetic */ void c(P p8) throws GeneralSecurityException {
        }
    }

    @Override // p040bg.f
    public final String a() {
        return "type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey";
    }

    @Override // p040bg.f
    public final f.a<H, G> c() {
        return new a();
    }

    @Override // p040bg.f
    public final y.c d() {
        return y.c.REMOTE;
    }

    @Override // p040bg.f
    public final P e(AbstractC4857h abstractC4857h) throws C4874z {
        return G.v(abstractC4857h, C4864o.a());
    }

    @Override // p040bg.f
    public final void f(P p8) throws GeneralSecurityException {
        s.c(((G) p8).t());
    }
}
