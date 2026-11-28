package Ck;

import I.C1250l0;
import Nj.C1699g;
import android.os.Build;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class b0 implements InterfaceC1029n, Fi.a, Rf.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2301a;

    public /* synthetic */ b0(Object obj) {
        this.f2301a = obj;
    }

    public static /* synthetic */ void I0(int i10) {
        String str = i10 != 1 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i10 != 1 ? 3 : 2];
        if (i10 != 1) {
            objArr[0] = "annotations";
        } else {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotatedImpl";
        }
        if (i10 != 1) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotatedImpl";
        } else {
            objArr[1] = "getAnnotations";
        }
        if (i10 != 1) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i10 == 1) {
            throw new IllegalStateException(str2);
        }
    }

    public String J0() {
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        kotlin.jvm.internal.l.d(str2);
        kotlin.jvm.internal.l.d(str);
        return Gj.w.E(str2, str, false) ? str2 : str.concat(str2);
    }

    @Override // Ck.InterfaceC1029n
    public Object U(float f10, C1250l0 c1250l0, T t9) {
        return D1.c.c((V.Z) this.f2301a, f10, c1250l0, t9);
    }

    @Override // Fi.a
    public Fi.g getAnnotations() {
        Fi.g gVar = (Fi.g) this.f2301a;
        if (gVar != null) {
            return gVar;
        }
        I0(1);
        throw null;
    }

    @Override // Ck.InterfaceC1029n
    public InterfaceC1028m n0() {
        return new C1016a0(((V.Z) this.f2301a).i());
    }

    @Override // Rf.s
    public /* bridge */ /* synthetic */ Object o() {
        return new Mf.t((Mf.p) ((Rf.p) this.f2301a).o());
    }

    @Override // Ck.InterfaceC1029n
    public int t() {
        return ((V.Z) this.f2301a).h();
    }

    @Override // Ck.InterfaceC1029n
    public int u() {
        return ((V.Z) this.f2301a).g();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Ck.InterfaceC1029n
    public Unit y(int i10, int i11) {
        V.Z z10 = (V.Z) this.f2301a;
        if (z10.f23087h.b()) {
            C1699g.c(((V.H) z10.f23084e.getValue()).f22997h, null, null, new V.Y(z10, null), 3);
        }
        z10.j(i10, i11, false);
        return Unit.f62964a;
    }

    public b0(Fi.g gVar) {
        if (gVar != null) {
            this.f2301a = gVar;
        } else {
            I0(0);
            throw null;
        }
    }
}
