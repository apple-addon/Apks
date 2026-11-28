package Pi;

import Bi.m;
import Bi.w;
import Ei.B;
import Ei.InterfaceC1068a;
import Ei.InterfaceC1069b;
import Ei.InterfaceC1078k;
import Ei.U;
import Ei.b0;
import Ei.n0;
import Ei.r;
import Hi.T;
import Hi.V;
import Vi.C2609f;
import Vi.d0;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.jvm.internal.l;
import p042bi.x;
import p408tj.j;
import p426uj.AbstractC6333z;
import p426uj.m0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class f extends T implements a {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final boolean f15497c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final Pair<InterfaceC1068a.InterfaceC0042a<?>, ?> f15498d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(InterfaceC1078k interfaceC1078k, Fi.g gVar, B b10, r rVar, boolean z10, p087dj.f fVar, b0 b0Var, U u9, InterfaceC1069b.a aVar, boolean z11, Pair<InterfaceC1068a.InterfaceC0042a<?>, ?> pair) {
        super(interfaceC1078k, u9, gVar, b10, rVar, z10, fVar, aVar, b0Var, false, false, false, false, false);
        if (interfaceC1078k == null) {
            I0(0);
            throw null;
        }
        if (gVar == null) {
            I0(1);
            throw null;
        }
        if (b10 == null) {
            I0(2);
            throw null;
        }
        if (rVar == null) {
            I0(3);
            throw null;
        }
        if (fVar == null) {
            I0(4);
            throw null;
        }
        if (b0Var == null) {
            I0(5);
            throw null;
        }
        if (aVar == null) {
            I0(6);
            throw null;
        }
        this.f15497c0 = z11;
        this.f15498d0 = pair;
    }

    public static /* synthetic */ void I0(int i10) {
        String str = i10 != 21 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i10 != 21 ? 3 : 2];
        switch (i10) {
            case 1:
            case 8:
                objArr[0] = "annotations";
                break;
            case 2:
            case 9:
                objArr[0] = "modality";
                break;
            case 3:
            case 10:
                objArr[0] = "visibility";
                break;
            case 4:
            case 11:
                objArr[0] = "name";
                break;
            case 5:
            case 12:
            case 18:
                objArr[0] = "source";
                break;
            case 6:
            case 16:
                objArr[0] = "kind";
                break;
            case 7:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 13:
                objArr[0] = "newOwner";
                break;
            case 14:
                objArr[0] = "newModality";
                break;
            case 15:
                objArr[0] = "newVisibility";
                break;
            case 17:
                objArr[0] = "newName";
                break;
            case 19:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 20:
                objArr[0] = "enhancedReturnType";
                break;
            case 21:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
                break;
            case 22:
                objArr[0] = "inType";
                break;
        }
        if (i10 != 21) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i10) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "create";
                break;
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 19:
            case 20:
                objArr[2] = "enhance";
                break;
            case 21:
                break;
            case 22:
                objArr[2] = "setInType";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 == 21) {
            throw new IllegalStateException(str2);
        }
    }

    public static f T0(InterfaceC1078k interfaceC1078k, Qi.f fVar, B b10, r rVar, boolean z10, p087dj.f fVar2, Ti.a aVar, boolean z11) {
        if (interfaceC1078k == null) {
            I0(7);
            throw null;
        }
        if (b10 == null) {
            I0(9);
            throw null;
        }
        if (fVar2 == null) {
            I0(11);
            throw null;
        }
        if (aVar != null) {
            return new f(interfaceC1078k, fVar, b10, rVar, z10, fVar2, aVar, null, InterfaceC1069b.a.DECLARATION, z11, null);
        }
        I0(12);
        throw null;
    }

    @Override // Hi.T
    public final T P0(InterfaceC1078k interfaceC1078k, B b10, r rVar, U u9, InterfaceC1069b.a aVar, p087dj.f fVar) {
        b0.a aVar2 = b0.f3431a;
        if (interfaceC1078k == null) {
            I0(13);
            throw null;
        }
        if (b10 == null) {
            I0(14);
            throw null;
        }
        if (rVar == null) {
            I0(15);
            throw null;
        }
        if (aVar == null) {
            I0(16);
            throw null;
        }
        if (fVar == null) {
            I0(17);
            throw null;
        }
        return new f(interfaceC1078k, getAnnotations(), b10, rVar, this.f6498f, fVar, aVar2, u9, aVar, this.f15497c0, this.f15498d0);
    }

    @Override // Hi.f0, Ei.InterfaceC1068a
    public final boolean e0() {
        return false;
    }

    @Override // Hi.T, Ei.InterfaceC1068a
    public final <V> V g0(InterfaceC1068a.InterfaceC0042a<V> interfaceC0042a) {
        Pair<InterfaceC1068a.InterfaceC0042a<?>, ?> pair = this.f15498d0;
        if (pair == null || !pair.getFirst().equals(interfaceC0042a)) {
            return null;
        }
        return (V) pair.getSecond();
    }

    @Override // Hi.T, Ei.o0
    public final boolean isConst() {
        AbstractC6333z type = getType();
        if (!this.f15497c0) {
            return false;
        }
        l.g(type, "type");
        if (((!m.H(type) && !w.a(type)) || m0.e(type)) && !m.I(type)) {
            return false;
        }
        C2609f c2609f = d0.f24305a;
        p087dj.c ENHANCED_NULLABILITY_ANNOTATION = Ni.B.f13467p;
        l.f(ENHANCED_NULLABILITY_ANNOTATION, "ENHANCED_NULLABILITY_ANNOTATION");
        return !vj.b.a.t(type, ENHANCED_NULLABILITY_ANNOTATION) || m.I(type);
    }

    @Override // Pi.a
    public final a u0(AbstractC6333z abstractC6333z, ArrayList arrayList, AbstractC6333z abstractC6333z2, Pair pair) {
        AbstractC6333z abstractC6333z3;
        Hi.U u9;
        V v9;
        U uA = a() == this ? null : a();
        f fVar = new f(d(), getAnnotations(), p(), getVisibility(), this.f6498f, getName(), h(), uA, getKind(), this.f15497c0, pair);
        Hi.U u10 = this.f6440Y;
        if (u10 != null) {
            Hi.U u11 = new Hi.U(fVar, u10.getAnnotations(), u10.p(), u10.getVisibility(), u10.f6424e, u10.f6425f, u10.f6428j, getKind(), uA == null ? null : uA.getGetter(), u10.h());
            u11.f6430x = u10.f6430x;
            abstractC6333z3 = abstractC6333z2;
            u11.f6460y = abstractC6333z3;
            u9 = u11;
        } else {
            abstractC6333z3 = abstractC6333z2;
            u9 = null;
        }
        V v10 = this.f6441Z;
        if (v10 != null) {
            v9 = new V(fVar, v10.getAnnotations(), v10.p(), v10.getVisibility(), v10.f6424e, v10.f6425f, v10.f6428j, getKind(), uA == null ? null : uA.e(), v10.h());
            v9.f6430x = v9.f6430x;
            n0 n0Var = v10.g().get(0);
            if (n0Var == null) {
                V.I0(6);
                throw null;
            }
            v9.f6462y = n0Var;
        } else {
            v9 = null;
        }
        fVar.Q0(u9, v9, this.f6442a0, this.f6443b0);
        p308oi.a<j<p190ij.g<?>>> aVar = this.f6500h;
        if (aVar != null) {
            fVar.M0(this.f6499g, aVar);
        }
        fVar.C0(k());
        fVar.S0(abstractC6333z3, getTypeParameters(), this.f6437V, abstractC6333z != null ? p151gj.g.h(this, abstractC6333z, Fi.g.a.f4448a) : null, x.f36258a);
        return fVar;
    }

    @Override // Hi.T
    public final void R0(AbstractC6333z abstractC6333z) {
    }
}
