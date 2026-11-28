package Hi;

import Ei.InterfaceC1072e;
import Ei.InterfaceC1075h;
import Ei.InterfaceC1078k;
import Ei.InterfaceC1080m;
import H.C1166h0;
import java.util.Collections;
import java.util.List;
import p426uj.k0;

/* JADX INFO: renamed from: Hi.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1205d extends J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p087dj.f f6483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p408tj.i<p426uj.H> f6484b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p408tj.i<p288nj.l> f6485c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p408tj.i<Ei.X> f6486d;

    public AbstractC1205d(p408tj.c cVar, p087dj.f fVar) {
        if (cVar == null) {
            u(0);
            throw null;
        }
        if (fVar == null) {
            u(1);
            throw null;
        }
        this.f6483a = fVar;
        this.f6484b = new tj.c.h(cVar, new C1166h0(this, 1));
        this.f6485c = new tj.c.h(cVar, new C1203b(this, 0));
        this.f6486d = new tj.c.h(cVar, new C1204c(this, 0));
    }

    public static /* synthetic */ void u(int i10) {
        String str = (i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5 || i10 == 6 || i10 == 9 || i10 == 12 || i10 == 14 || i10 == 16 || i10 == 17 || i10 == 19 || i10 == 20) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5 || i10 == 6 || i10 == 9 || i10 == 12 || i10 == 14 || i10 == 16 || i10 == 17 || i10 == 19 || i10 == 20) ? 2 : 3];
        switch (i10) {
            case 1:
                objArr[0] = "name";
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            case 17:
            case 19:
            case 20:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
                break;
            case 7:
            case 13:
                objArr[0] = "typeArguments";
                break;
            case 8:
            case 11:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 10:
            case 15:
                objArr[0] = "typeSubstitution";
                break;
            case 18:
                objArr[0] = "substitutor";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        if (i10 == 2) {
            objArr[1] = "getName";
        } else if (i10 == 3) {
            objArr[1] = "getOriginal";
        } else if (i10 == 4) {
            objArr[1] = "getUnsubstitutedInnerClassesScope";
        } else if (i10 == 5) {
            objArr[1] = "getThisAsReceiverParameter";
        } else if (i10 == 6) {
            objArr[1] = "getContextReceivers";
        } else if (i10 == 9 || i10 == 12 || i10 == 14 || i10 == 16) {
            objArr[1] = "getMemberScope";
        } else if (i10 == 17) {
            objArr[1] = "getUnsubstitutedMemberScope";
        } else if (i10 == 19) {
            objArr[1] = "substitute";
        } else if (i10 != 20) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
        } else {
            objArr[1] = "getDefaultType";
        }
        switch (i10) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            case 17:
            case 19:
            case 20:
                break;
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
                objArr[2] = "getMemberScope";
                break;
            case 18:
                objArr[2] = "substitute";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 2 && i10 != 3 && i10 != 4 && i10 != 5 && i10 != 6 && i10 != 9 && i10 != 12 && i10 != 14 && i10 != 16 && i10 != 17 && i10 != 19 && i10 != 20) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // Ei.InterfaceC1078k
    public final <R, D> R D0(InterfaceC1080m<R, D> interfaceC1080m, D d10) {
        return (R) interfaceC1080m.b(this, d10);
    }

    @Override // Ei.InterfaceC1072e
    public final Ei.X H0() {
        Ei.X xInvoke = this.f6486d.invoke();
        if (xInvoke != null) {
            return xInvoke;
        }
        u(5);
        throw null;
    }

    @Override // Ei.InterfaceC1072e
    public final p288nj.l K(p426uj.g0 g0Var) {
        p288nj.l lVarO = o(g0Var, p232kj.d.i(p151gj.h.d(this)));
        if (lVarO != null) {
            return lVarO;
        }
        u(16);
        throw null;
    }

    @Override // Ei.InterfaceC1072e
    public p288nj.l S() {
        p288nj.l lVarInvoke = this.f6485c.invoke();
        if (lVarInvoke != null) {
            return lVarInvoke;
        }
        u(4);
        throw null;
    }

    @Override // Ei.InterfaceC1072e
    public p288nj.l W() {
        p288nj.l lVarT = t(p232kj.d.i(p151gj.h.d(this)));
        if (lVarT != null) {
            return lVarT;
        }
        u(17);
        throw null;
    }

    @Override // Ei.InterfaceC1072e
    public List<Ei.X> Y() {
        List<Ei.X> list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        u(6);
        throw null;
    }

    @Override // Hi.J, Ei.InterfaceC1072e, Ei.InterfaceC1078k
    public final InterfaceC1075h a() {
        return this;
    }

    @Override // Ei.InterfaceC1078k
    public final p087dj.f getName() {
        p087dj.f fVar = this.f6483a;
        if (fVar != null) {
            return fVar;
        }
        u(2);
        throw null;
    }

    @Override // Ei.InterfaceC1072e, Ei.InterfaceC1075h
    public final p426uj.H m() {
        p426uj.H hInvoke = this.f6484b.invoke();
        if (hInvoke != null) {
            return hInvoke;
        }
        u(20);
        throw null;
    }

    @Override // Hi.J
    public p288nj.l o(p426uj.g0 g0Var, vj.g gVar) {
        if (gVar == null) {
            u(11);
            throw null;
        }
        if (!g0Var.e()) {
            return new p288nj.s(t(gVar), k0.e(g0Var));
        }
        p288nj.l lVarT = t(gVar);
        if (lVarT != null) {
            return lVarT;
        }
        u(12);
        throw null;
    }

    @Override // Ei.d0
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public InterfaceC1072e b(k0 k0Var) {
        if (k0Var != null) {
            return k0Var.f77062a.e() ? this : new I(this, k0Var);
        }
        u(18);
        throw null;
    }

    @Override // Hi.J, Ei.InterfaceC1078k
    public final InterfaceC1078k a() {
        return this;
    }

    @Override // Hi.J, Ei.InterfaceC1072e, Ei.InterfaceC1078k
    public final InterfaceC1072e a() {
        return this;
    }
}
