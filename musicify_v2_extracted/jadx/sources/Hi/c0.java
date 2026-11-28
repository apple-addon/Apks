package Hi;

import Ei.InterfaceC1078k;
import java.util.ArrayList;
import java.util.List;
import p426uj.AbstractC6333z;
import p426uj.p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c0 extends AbstractC1215n {
    public final ArrayList l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f6482x;

    /* JADX WARN: Illegal instructions before constructor call */
    public c0(InterfaceC1078k interfaceC1078k, Fi.g gVar, boolean z10, p0 p0Var, p087dj.f fVar, int i10, p408tj.l lVar) {
        Ei.e0.a aVar = Ei.e0.a.f3436a;
        if (interfaceC1078k == null) {
            I0(19);
            throw null;
        }
        if (gVar == null) {
            I0(20);
            throw null;
        }
        if (p0Var == null) {
            I0(21);
            throw null;
        }
        if (fVar == null) {
            I0(22);
            throw null;
        }
        if (lVar == null) {
            I0(25);
            throw null;
        }
        super(lVar, interfaceC1078k, gVar, fVar, p0Var, z10, i10, aVar);
        this.l = new ArrayList(1);
        this.f6482x = false;
    }

    public static /* synthetic */ void I0(int i10) {
        String str = (i10 == 5 || i10 == 28) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 5 || i10 == 28) ? 2 : 3];
        switch (i10) {
            case 1:
            case 7:
            case 13:
            case 20:
                objArr[0] = "annotations";
                break;
            case 2:
            case 8:
            case 14:
            case 21:
                objArr[0] = "variance";
                break;
            case 3:
            case 9:
            case 15:
            case 22:
                objArr[0] = "name";
                break;
            case 4:
            case 11:
            case 18:
            case 25:
                objArr[0] = "storageManager";
                break;
            case 5:
            case 28:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
                break;
            case 6:
            case 12:
            case 19:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case 16:
            case 23:
                objArr[0] = "source";
                break;
            case 17:
                objArr[0] = "supertypeLoopsResolver";
                break;
            case 24:
                objArr[0] = "supertypeLoopsChecker";
                break;
            case 26:
                objArr[0] = "bound";
                break;
            case 27:
                objArr[0] = "type";
                break;
        }
        if (i10 == 5) {
            objArr[1] = "createWithDefaultBound";
        } else if (i10 != 28) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
        } else {
            objArr[1] = "resolveUpperBounds";
        }
        switch (i10) {
            case 5:
            case 28:
                break;
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createForFurtherModification";
                break;
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
                objArr[2] = "<init>";
                break;
            case 26:
                objArr[2] = "addUpperBound";
                break;
            case 27:
                objArr[2] = "reportSupertypeLoopError";
                break;
            default:
                objArr[2] = "createWithDefaultBound";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 5 && i10 != 28) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static c0 P0(InterfaceC1078k interfaceC1078k, Fi.g gVar, boolean z10, p0 p0Var, p087dj.f fVar, int i10, p408tj.l lVar) {
        if (interfaceC1078k == null) {
            I0(6);
            throw null;
        }
        if (gVar == null) {
            I0(7);
            throw null;
        }
        if (p0Var == null) {
            I0(8);
            throw null;
        }
        if (fVar == null) {
            I0(9);
            throw null;
        }
        if (lVar != null) {
            return new c0(interfaceC1078k, gVar, z10, p0Var, fVar, i10, lVar);
        }
        I0(11);
        throw null;
    }

    public static c0 Q0(AbstractC1205d abstractC1205d, p0 p0Var, p087dj.f fVar, int i10, p408tj.c cVar) {
        Fi.g.a.C0051a c0051a = Fi.g.a.f4448a;
        if (abstractC1205d == null) {
            I0(0);
            throw null;
        }
        if (p0Var == null) {
            I0(2);
            throw null;
        }
        if (cVar == null) {
            I0(4);
            throw null;
        }
        c0 c0VarP0 = P0(abstractC1205d, c0051a, false, p0Var, fVar, i10, cVar);
        p426uj.H hN = p232kj.d.e(abstractC1205d).n();
        if (c0VarP0.f6482x) {
            throw new IllegalStateException("Type parameter descriptor is already initialized: " + c0VarP0.R0());
        }
        if (!p133g1.c.l(hN)) {
            c0VarP0.l.add(hN);
        }
        if (!c0VarP0.f6482x) {
            c0VarP0.f6482x = true;
            return c0VarP0;
        }
        throw new IllegalStateException("Type parameter descriptor is already initialized: " + c0VarP0.R0());
    }

    @Override // Hi.AbstractC1215n
    public final void N0(AbstractC6333z abstractC6333z) {
        if (abstractC6333z != null) {
            return;
        }
        I0(27);
        throw null;
    }

    @Override // Hi.AbstractC1215n
    public final List<AbstractC6333z> O0() {
        if (!this.f6482x) {
            throw new IllegalStateException("Type parameter descriptor is not initialized: " + R0());
        }
        ArrayList arrayList = this.l;
        if (arrayList != null) {
            return arrayList;
        }
        I0(28);
        throw null;
    }

    public final String R0() {
        return getName() + " declared in " + p151gj.h.g(d());
    }
}
