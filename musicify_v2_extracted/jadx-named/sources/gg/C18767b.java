package gg;

import bg.AbstractC10027f;
import com.google.crypto.tink.shaded.protobuf.AbstractC17746h;
import com.google.crypto.tink.shaded.protobuf.C17760o;
import com.google.crypto.tink.shaded.protobuf.C17777z;
import com.google.crypto.tink.shaded.protobuf.InterfaceC17722P;
import java.security.GeneralSecurityException;
import p696ig.C19187a;
import p696ig.C19188b;
import p696ig.C19189c;
import p696ig.C19211y;
import p717jg.C19559r;
import p717jg.C19560s;

/* JADX INFO: renamed from: gg.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18767b extends AbstractC10027f<C19187a> {

    /* JADX INFO: renamed from: gg.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends AbstractC10027f.a<C19188b, C19187a> {
        @Override // bg.AbstractC10027f.a
        /* JADX INFO: renamed from: a */
        public final C19187a mo14273a(InterfaceC17722P interfaceC17722P) throws GeneralSecurityException {
            C19188b c19188b = (C19188b) interfaceC17722P;
            C19187a.b bVarM25470w = C19187a.m25470w();
            bVarM25470w.m23008h();
            C19187a.m25467q((C19187a) bVarM25470w.f57008b);
            byte[] bArrM25939a = C19559r.m25939a(c19188b.m25476p());
            AbstractC17746h.f fVarM22794f = AbstractC17746h.m22794f(bArrM25939a, 0, bArrM25939a.length);
            bVarM25470w.m23008h();
            C19187a.m25468r((C19187a) bVarM25470w.f57008b, fVarM22794f);
            C19189c c19189cM25477q = c19188b.m25477q();
            bVarM25470w.m23008h();
            C19187a.m25469s((C19187a) bVarM25470w.f57008b, c19189cM25477q);
            return bVarM25470w.m23006f();
        }

        @Override // bg.AbstractC10027f.a
        /* JADX INFO: renamed from: b */
        public final InterfaceC17722P mo14274b(AbstractC17746h abstractC17746h) throws C17777z {
            return C19188b.m25475r(abstractC17746h, C17760o.m22927a());
        }

        @Override // bg.AbstractC10027f.a
        /* JADX INFO: renamed from: c */
        public final void mo14275c(InterfaceC17722P interfaceC17722P) throws GeneralSecurityException {
            C19188b c19188b = (C19188b) interfaceC17722P;
            C18767b.m24896g(c19188b.m25477q());
            if (c19188b.m25476p() != 32) {
                throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m24896g(C19189c c19189c) throws GeneralSecurityException {
        if (c19189c.m25479q() < 10) {
            throw new GeneralSecurityException("tag size too short");
        }
        if (c19189c.m25479q() > 16) {
            throw new GeneralSecurityException("tag size too long");
        }
    }

    @Override // bg.AbstractC10027f
    /* JADX INFO: renamed from: a */
    public final String mo14267a() {
        return "type.googleapis.com/google.crypto.tink.AesCmacKey";
    }

    @Override // bg.AbstractC10027f
    /* JADX INFO: renamed from: c */
    public final AbstractC10027f.a<C19188b, C19187a> mo14269c() {
        return new a(C19188b.class);
    }

    @Override // bg.AbstractC10027f
    /* JADX INFO: renamed from: d */
    public final C19211y.c mo14270d() {
        return C19211y.c.SYMMETRIC;
    }

    @Override // bg.AbstractC10027f
    /* JADX INFO: renamed from: e */
    public final InterfaceC17722P mo14271e(AbstractC17746h abstractC17746h) throws C17777z {
        return C19187a.m25471x(abstractC17746h, C17760o.m22927a());
    }

    @Override // bg.AbstractC10027f
    /* JADX INFO: renamed from: f */
    public final void mo14272f(InterfaceC17722P interfaceC17722P) throws GeneralSecurityException {
        C19187a c19187a = (C19187a) interfaceC17722P;
        C19560s.m25942c(c19187a.m25474v());
        if (c19187a.m25472t().size() != 32) {
            throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
        }
        m24896g(c19187a.m25473u());
    }
}
