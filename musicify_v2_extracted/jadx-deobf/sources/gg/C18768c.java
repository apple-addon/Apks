package gg;

import bg.AbstractC10027f;
import bg.InterfaceC10032k;
import com.google.crypto.tink.shaded.protobuf.AbstractC17746h;
import com.google.crypto.tink.shaded.protobuf.C17760o;
import com.google.crypto.tink.shaded.protobuf.C17777z;
import com.google.crypto.tink.shaded.protobuf.InterfaceC17722P;
import java.security.GeneralSecurityException;
import javax.crypto.spec.SecretKeySpec;
import p696ig.C19208v;
import p696ig.C19209w;
import p696ig.C19210x;
import p696ig.C19211y;
import p696ig.EnumC19207u;
import p717jg.C19557p;
import p717jg.C19558q;
import p717jg.C19559r;
import p717jg.C19560s;

/* JADX INFO: renamed from: gg.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18768c extends AbstractC10027f<C19208v> {

    /* JADX INFO: renamed from: gg.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends AbstractC10027f.b<InterfaceC10032k, C19208v> {
        @Override // bg.AbstractC10027f.b
        /* JADX INFO: renamed from: a */
        public final Object mo14276a(InterfaceC17722P interfaceC17722P) throws GeneralSecurityException {
            C19208v c19208v = (C19208v) interfaceC17722P;
            EnumC19207u enumC19207uM25582q = c19208v.m25575v().m25582q();
            SecretKeySpec secretKeySpec = new SecretKeySpec(c19208v.m25574u().m22804y(), "HMAC");
            int iM25583r = c19208v.m25575v().m25583r();
            int i10 = c.f60409a[enumC19207uM25582q.ordinal()];
            if (i10 == 1) {
                return new C19558q(new C19557p("HMACSHA1", secretKeySpec), iM25583r);
            }
            if (i10 == 2) {
                return new C19558q(new C19557p("HMACSHA256", secretKeySpec), iM25583r);
            }
            if (i10 == 3) {
                return new C19558q(new C19557p("HMACSHA512", secretKeySpec), iM25583r);
            }
            throw new GeneralSecurityException("unknown hash");
        }
    }

    /* JADX INFO: renamed from: gg.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b extends AbstractC10027f.a<C19209w, C19208v> {
        public b() {
            super(C19209w.class);
        }

        @Override // bg.AbstractC10027f.a
        /* JADX INFO: renamed from: a */
        public final C19208v mo14273a(InterfaceC17722P interfaceC17722P) throws GeneralSecurityException {
            C19209w c19209w = (C19209w) interfaceC17722P;
            C19208v.b bVarM25572x = C19208v.m25572x();
            C18768c.this.getClass();
            bVarM25572x.m23008h();
            C19208v.m25568q((C19208v) bVarM25572x.f57008b);
            C19210x c19210xM25580r = c19209w.m25580r();
            bVarM25572x.m23008h();
            C19208v.m25569r((C19208v) bVarM25572x.f57008b, c19210xM25580r);
            byte[] bArrM25939a = C19559r.m25939a(c19209w.m25579q());
            AbstractC17746h.f fVarM22794f = AbstractC17746h.m22794f(bArrM25939a, 0, bArrM25939a.length);
            bVarM25572x.m23008h();
            C19208v.m25570s((C19208v) bVarM25572x.f57008b, fVarM22794f);
            return bVarM25572x.m23006f();
        }

        @Override // bg.AbstractC10027f.a
        /* JADX INFO: renamed from: b */
        public final InterfaceC17722P mo14274b(AbstractC17746h abstractC17746h) throws C17777z {
            return C19209w.m25578s(abstractC17746h, C17760o.m22927a());
        }

        @Override // bg.AbstractC10027f.a
        /* JADX INFO: renamed from: c */
        public final void mo14275c(InterfaceC17722P interfaceC17722P) throws GeneralSecurityException {
            C19209w c19209w = (C19209w) interfaceC17722P;
            if (c19209w.m25579q() < 16) {
                throw new GeneralSecurityException("key too short");
            }
            C18768c.m24897g(c19209w.m25580r());
        }
    }

    /* JADX INFO: renamed from: gg.c$c */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f60409a;

        static {
            int[] iArr = new int[EnumC19207u.values().length];
            f60409a = iArr;
            try {
                iArr[EnumC19207u.SHA1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f60409a[EnumC19207u.SHA256.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f60409a[EnumC19207u.SHA512.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m24897g(C19210x c19210x) throws GeneralSecurityException {
        if (c19210x.m25583r() < 10) {
            throw new GeneralSecurityException("tag size too small");
        }
        int i10 = c.f60409a[c19210x.m25582q().ordinal()];
        if (i10 == 1) {
            if (c19210x.m25583r() > 20) {
                throw new GeneralSecurityException("tag size too big");
            }
        } else if (i10 == 2) {
            if (c19210x.m25583r() > 32) {
                throw new GeneralSecurityException("tag size too big");
            }
        } else {
            if (i10 != 3) {
                throw new GeneralSecurityException("unknown hash type");
            }
            if (c19210x.m25583r() > 64) {
                throw new GeneralSecurityException("tag size too big");
            }
        }
    }

    @Override // bg.AbstractC10027f
    /* JADX INFO: renamed from: a */
    public final String mo14267a() {
        return "type.googleapis.com/google.crypto.tink.HmacKey";
    }

    @Override // bg.AbstractC10027f
    /* JADX INFO: renamed from: c */
    public final AbstractC10027f.a<C19209w, C19208v> mo14269c() {
        return new b();
    }

    @Override // bg.AbstractC10027f
    /* JADX INFO: renamed from: d */
    public final C19211y.c mo14270d() {
        return C19211y.c.SYMMETRIC;
    }

    @Override // bg.AbstractC10027f
    /* JADX INFO: renamed from: e */
    public final InterfaceC17722P mo14271e(AbstractC17746h abstractC17746h) throws C17777z {
        return C19208v.m25573y(abstractC17746h, C17760o.m22927a());
    }

    @Override // bg.AbstractC10027f
    /* JADX INFO: renamed from: f */
    public final void mo14272f(InterfaceC17722P interfaceC17722P) throws GeneralSecurityException {
        C19208v c19208v = (C19208v) interfaceC17722P;
        C19560s.m25942c(c19208v.m25576w());
        if (c19208v.m25574u().size() < 16) {
            throw new GeneralSecurityException("key too short");
        }
        m24897g(c19208v.m25575v());
    }
}
