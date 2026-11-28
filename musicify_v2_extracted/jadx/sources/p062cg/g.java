package p062cg;

import com.google.crypto.tink.shaded.protobuf.AbstractC4857h;
import com.google.crypto.tink.shaded.protobuf.C4864o;
import com.google.crypto.tink.shaded.protobuf.C4874z;
import com.google.crypto.tink.shaded.protobuf.P;
import java.security.GeneralSecurityException;
import p040bg.f;
import p187ig.C5074i;
import p187ig.C5075j;
import p187ig.C5076k;
import p187ig.y;
import p208jg.r;
import p208jg.s;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends f<C5074i> {

    /* JADX INFO: compiled from: MusicApp */
    public class a extends f.a<C5075j, C5074i> {
        public a() {
            super(C5075j.class);
        }

        @Override // bg.f.a
        public final C5074i a(P p8) throws GeneralSecurityException {
            C5075j c5075j = (C5075j) p8;
            C5074i.b bVarW = C5074i.w();
            byte[] bArrA = r.a(c5075j.p());
            AbstractC4857h.f fVarF = AbstractC4857h.f(bArrA, 0, bArrA.length);
            bVarW.h();
            C5074i.s((C5074i) bVarW.f55534b, fVarF);
            C5076k c5076kQ = c5075j.q();
            bVarW.h();
            C5074i.r((C5074i) bVarW.f55534b, c5076kQ);
            g.this.getClass();
            bVarW.h();
            C5074i.q((C5074i) bVarW.f55534b);
            return bVarW.f();
        }

        @Override // bg.f.a
        public final P b(AbstractC4857h abstractC4857h) throws C4874z {
            return C5075j.r(abstractC4857h, C4864o.a());
        }

        @Override // bg.f.a
        public final void c(P p8) throws GeneralSecurityException {
            C5075j c5075j = (C5075j) p8;
            s.a(c5075j.p());
            if (c5075j.q().q() != 12 && c5075j.q().q() != 16) {
                throw new GeneralSecurityException("invalid IV size; acceptable values have 12 or 16 bytes");
            }
        }
    }

    @Override // p040bg.f
    public final String a() {
        return "type.googleapis.com/google.crypto.tink.AesEaxKey";
    }

    @Override // p040bg.f
    public final f.a<C5075j, C5074i> c() {
        return new a();
    }

    @Override // p040bg.f
    public final y.c d() {
        return y.c.SYMMETRIC;
    }

    @Override // p040bg.f
    public final P e(AbstractC4857h abstractC4857h) throws C4874z {
        return C5074i.x(abstractC4857h, C4864o.a());
    }

    @Override // p040bg.f
    public final void f(P p8) throws GeneralSecurityException {
        C5074i c5074i = (C5074i) p8;
        s.c(c5074i.v());
        s.a(c5074i.t().size());
        if (c5074i.u().q() != 12 && c5074i.u().q() != 16) {
            throw new GeneralSecurityException("invalid IV size; acceptable values have 12 or 16 bytes");
        }
    }
}
