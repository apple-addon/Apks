package p148gg;

import com.google.crypto.tink.shaded.protobuf.AbstractC4857h;
import com.google.crypto.tink.shaded.protobuf.C4864o;
import com.google.crypto.tink.shaded.protobuf.C4874z;
import com.google.crypto.tink.shaded.protobuf.P;
import java.security.GeneralSecurityException;
import javax.crypto.spec.SecretKeySpec;
import p040bg.f;
import p040bg.k;
import p187ig.u;
import p187ig.v;
import p187ig.w;
import p187ig.x;
import p187ig.y;
import p208jg.p;
import p208jg.q;
import p208jg.r;
import p208jg.s;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends f<v> {

    /* JADX INFO: compiled from: MusicApp */
    public final class a extends f.b<k, v> {
        @Override // bg.f.b
        public final Object a(P p8) throws GeneralSecurityException {
            v vVar = (v) p8;
            u uVarQ = vVar.v().q();
            SecretKeySpec secretKeySpec = new SecretKeySpec(vVar.u().y(), "HMAC");
            int iR = vVar.v().r();
            int i10 = C0696c.f58849a[uVarQ.ordinal()];
            if (i10 == 1) {
                return new q(new p("HMACSHA1", secretKeySpec), iR);
            }
            if (i10 == 2) {
                return new q(new p("HMACSHA256", secretKeySpec), iR);
            }
            if (i10 == 3) {
                return new q(new p("HMACSHA512", secretKeySpec), iR);
            }
            throw new GeneralSecurityException("unknown hash");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends f.a<w, v> {
        public b() {
            super(w.class);
        }

        @Override // bg.f.a
        public final v a(P p8) throws GeneralSecurityException {
            w wVar = (w) p8;
            v.b bVarX = v.x();
            c.this.getClass();
            bVarX.h();
            v.q((v) bVarX.f55534b);
            x xVarR = wVar.r();
            bVarX.h();
            v.r((v) bVarX.f55534b, xVarR);
            byte[] bArrA = r.a(wVar.q());
            AbstractC4857h.f fVarF = AbstractC4857h.f(bArrA, 0, bArrA.length);
            bVarX.h();
            v.s((v) bVarX.f55534b, fVarF);
            return bVarX.f();
        }

        @Override // bg.f.a
        public final P b(AbstractC4857h abstractC4857h) throws C4874z {
            return w.s(abstractC4857h, C4864o.a());
        }

        @Override // bg.f.a
        public final void c(P p8) throws GeneralSecurityException {
            w wVar = (w) p8;
            if (wVar.q() < 16) {
                throw new GeneralSecurityException("key too short");
            }
            c.g(wVar.r());
        }
    }

    /* JADX INFO: renamed from: gg.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class C0696c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f58849a;

        static {
            int[] iArr = new int[u.values().length];
            f58849a = iArr;
            try {
                iArr[u.SHA1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f58849a[u.SHA256.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f58849a[u.SHA512.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static void g(x xVar) throws GeneralSecurityException {
        if (xVar.r() < 10) {
            throw new GeneralSecurityException("tag size too small");
        }
        int i10 = C0696c.f58849a[xVar.q().ordinal()];
        if (i10 == 1) {
            if (xVar.r() > 20) {
                throw new GeneralSecurityException("tag size too big");
            }
        } else if (i10 == 2) {
            if (xVar.r() > 32) {
                throw new GeneralSecurityException("tag size too big");
            }
        } else {
            if (i10 != 3) {
                throw new GeneralSecurityException("unknown hash type");
            }
            if (xVar.r() > 64) {
                throw new GeneralSecurityException("tag size too big");
            }
        }
    }

    @Override // p040bg.f
    public final String a() {
        return "type.googleapis.com/google.crypto.tink.HmacKey";
    }

    @Override // p040bg.f
    public final f.a<w, v> c() {
        return new b();
    }

    @Override // p040bg.f
    public final y.c d() {
        return y.c.SYMMETRIC;
    }

    @Override // p040bg.f
    public final P e(AbstractC4857h abstractC4857h) throws C4874z {
        return v.y(abstractC4857h, C4864o.a());
    }

    @Override // p040bg.f
    public final void f(P p8) throws GeneralSecurityException {
        v vVar = (v) p8;
        s.c(vVar.w());
        if (vVar.u().size() < 16) {
            throw new GeneralSecurityException("key too short");
        }
        g(vVar.v());
    }
}
