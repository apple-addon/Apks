package Pi;

import Ei.InterfaceC1068a;
import Ei.InterfaceC1069b;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1078k;
import Ei.InterfaceC1088v;
import Ei.b0;
import Hi.C1216o;
import Hi.D;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.ArrayList;
import kotlin.Pair;
import p042bi.x;
import p426uj.AbstractC6333z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends C1216o implements a {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public Boolean f15488h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public Boolean f15489i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(InterfaceC1072e interfaceC1072e, b bVar, Fi.g gVar, boolean z10, InterfaceC1069b.a aVar, b0 b0Var) {
        super(interfaceC1072e, bVar, gVar, z10, aVar, b0Var);
        if (interfaceC1072e == null) {
            I0(0);
            throw null;
        }
        if (gVar == null) {
            I0(1);
            throw null;
        }
        if (aVar == null) {
            I0(2);
            throw null;
        }
        if (b0Var == null) {
            I0(3);
            throw null;
        }
        this.f15488h0 = null;
        this.f15489i0 = null;
    }

    public static /* synthetic */ void I0(int i10) {
        String str = (i10 == 11 || i10 == 18) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 11 || i10 == 18) ? 2 : 3];
        switch (i10) {
            case 1:
            case 5:
            case 9:
            case 15:
                objArr[0] = "annotations";
                break;
            case 2:
            case 8:
            case 13:
                objArr[0] = "kind";
                break;
            case 3:
            case 6:
            case 10:
                objArr[0] = "source";
                break;
            case 4:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 7:
            case 12:
                objArr[0] = "newOwner";
                break;
            case 11:
            case 18:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
                break;
            case 14:
                objArr[0] = "sourceElement";
                break;
            case 16:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 17:
                objArr[0] = "enhancedReturnType";
                break;
        }
        if (i10 == 11) {
            objArr[1] = "createSubstitutedCopy";
        } else if (i10 != 18) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i10) {
            case 4:
            case 5:
            case 6:
                objArr[2] = "createJavaConstructor";
                break;
            case 7:
            case 8:
            case 9:
            case 10:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 11:
            case 18:
                break;
            case 12:
            case 13:
            case 14:
            case 15:
                objArr[2] = "createDescriptor";
                break;
            case 16:
            case 17:
                objArr[2] = "enhance";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 11 && i10 != 18) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static b a1(InterfaceC1072e interfaceC1072e, Fi.g gVar, boolean z10, Ti.a aVar) {
        if (interfaceC1072e == null) {
            I0(4);
            throw null;
        }
        if (aVar != null) {
            return new b(interfaceC1072e, null, gVar, z10, InterfaceC1069b.a.DECLARATION, aVar);
        }
        I0(6);
        throw null;
    }

    @Override // Hi.C1216o, Hi.D
    public final /* bridge */ /* synthetic */ D N0(InterfaceC1069b.a aVar, InterfaceC1078k interfaceC1078k, InterfaceC1088v interfaceC1088v, b0 b0Var, Fi.g gVar, p087dj.f fVar) {
        return b1(interfaceC1078k, interfaceC1088v, aVar, gVar, b0Var);
    }

    @Override // Hi.D
    public final void T0(boolean z10) {
        this.f15488h0 = Boolean.valueOf(z10);
    }

    @Override // Hi.D
    public final void U0(boolean z10) {
        this.f15489i0 = Boolean.valueOf(z10);
    }

    @Override // Hi.C1216o
    /* JADX INFO: renamed from: W0 */
    public final /* bridge */ /* synthetic */ C1216o N0(InterfaceC1069b.a aVar, InterfaceC1078k interfaceC1078k, InterfaceC1088v interfaceC1088v, b0 b0Var, Fi.g gVar, p087dj.f fVar) {
        return b1(interfaceC1078k, interfaceC1088v, aVar, gVar, b0Var);
    }

    public final b b1(InterfaceC1078k interfaceC1078k, InterfaceC1088v interfaceC1088v, InterfaceC1069b.a aVar, Fi.g gVar, b0 b0Var) {
        if (interfaceC1078k == null) {
            I0(7);
            throw null;
        }
        if (aVar == null) {
            I0(8);
            throw null;
        }
        if (gVar == null) {
            I0(9);
            throw null;
        }
        if (b0Var == null) {
            I0(10);
            throw null;
        }
        if (aVar != InterfaceC1069b.a.DECLARATION && aVar != InterfaceC1069b.a.SYNTHESIZED) {
            throw new IllegalStateException("Attempt at creating a constructor that is not a declaration: \ncopy from: " + this + "\nnewOwner: " + interfaceC1078k + "\nkind: " + aVar);
        }
        b bVar = new b((InterfaceC1072e) interfaceC1078k, (b) interfaceC1088v, gVar, this.f6524g0, aVar, b0Var);
        Boolean bool = this.f15488h0;
        bool.getClass();
        bVar.f15488h0 = bool;
        Boolean bool2 = this.f15489i0;
        bool2.getClass();
        bVar.f15489i0 = bool2;
        return bVar;
    }

    @Override // Hi.D, Ei.InterfaceC1068a
    public final boolean e0() {
        return this.f15489i0.booleanValue();
    }

    @Override // Pi.a
    public final a u0(AbstractC6333z abstractC6333z, ArrayList arrayList, AbstractC6333z abstractC6333z2, Pair pair) {
        b bVarB1 = b1(d(), null, getKind(), getAnnotations(), h());
        bVarB1.Q0(abstractC6333z == null ? null : p151gj.g.h(bVarB1, abstractC6333z, Fi.g.a.f4448a), this.f6357k, x.f36258a, getTypeParameters(), C4609h0.d(arrayList, g(), bVarB1), abstractC6333z2, p(), getVisibility());
        if (pair != null) {
            bVarB1.S0((InterfaceC1068a.InterfaceC0042a) pair.getFirst(), pair.getSecond());
        }
        return bVarB1;
    }
}
