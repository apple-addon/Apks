package p148gg;

import com.google.crypto.tink.shaded.protobuf.AbstractC4857h;
import com.google.crypto.tink.shaded.protobuf.C4864o;
import com.google.crypto.tink.shaded.protobuf.C4874z;
import com.google.crypto.tink.shaded.protobuf.P;
import java.security.GeneralSecurityException;
import p040bg.f;
import p187ig.C5066a;
import p187ig.C5067b;
import p187ig.C5068c;
import p187ig.y;
import p208jg.r;
import p208jg.s;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends f<C5066a> {

    /* JADX INFO: compiled from: MusicApp */
    public class a extends f.a<C5067b, C5066a> {
        @Override // bg.f.a
        public final C5066a a(P p8) throws GeneralSecurityException {
            C5067b c5067b = (C5067b) p8;
            C5066a.b bVarW = C5066a.w();
            bVarW.h();
            C5066a.q((C5066a) bVarW.f55534b);
            byte[] bArrA = r.a(c5067b.p());
            AbstractC4857h.f fVarF = AbstractC4857h.f(bArrA, 0, bArrA.length);
            bVarW.h();
            C5066a.r((C5066a) bVarW.f55534b, fVarF);
            C5068c c5068cQ = c5067b.q();
            bVarW.h();
            C5066a.s((C5066a) bVarW.f55534b, c5068cQ);
            return bVarW.f();
        }

        @Override // bg.f.a
        public final P b(AbstractC4857h abstractC4857h) throws C4874z {
            return C5067b.r(abstractC4857h, C4864o.a());
        }

        @Override // bg.f.a
        public final void c(P p8) throws GeneralSecurityException {
            C5067b c5067b = (C5067b) p8;
            b.g(c5067b.q());
            if (c5067b.p() != 32) {
                throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
            }
        }
    }

    public static void g(C5068c c5068c) throws GeneralSecurityException {
        if (c5068c.q() < 10) {
            throw new GeneralSecurityException("tag size too short");
        }
        if (c5068c.q() > 16) {
            throw new GeneralSecurityException("tag size too long");
        }
    }

    @Override // p040bg.f
    public final String a() {
        return "type.googleapis.com/google.crypto.tink.AesCmacKey";
    }

    @Override // p040bg.f
    public final f.a<C5067b, C5066a> c() {
        return new a(C5067b.class);
    }

    @Override // p040bg.f
    public final y.c d() {
        return y.c.SYMMETRIC;
    }

    @Override // p040bg.f
    public final P e(AbstractC4857h abstractC4857h) throws C4874z {
        return C5066a.x(abstractC4857h, C4864o.a());
    }

    @Override // p040bg.f
    public final void f(P p8) throws GeneralSecurityException {
        C5066a c5066a = (C5066a) p8;
        s.c(c5066a.v());
        if (c5066a.t().size() != 32) {
            throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
        }
        g(c5066a.u());
    }
}
