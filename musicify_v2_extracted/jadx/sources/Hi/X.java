package Hi;

import Ei.AbstractC1083p;
import Ei.InterfaceC1069b;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1078k;
import Ei.InterfaceC1088v;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p426uj.AbstractC6333z;
import p426uj.k0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class X extends D implements Ei.a0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X(InterfaceC1078k interfaceC1078k, Ei.a0 a0Var, Fi.g gVar, p087dj.f fVar, InterfaceC1069b.a aVar, Ei.b0 b0Var) {
        super(aVar, interfaceC1078k, a0Var, b0Var, gVar, fVar);
        if (interfaceC1078k == null) {
            I0(0);
            throw null;
        }
        if (gVar == null) {
            I0(1);
            throw null;
        }
        if (fVar == null) {
            I0(2);
            throw null;
        }
        if (aVar == null) {
            I0(3);
            throw null;
        }
        if (b0Var != null) {
        } else {
            I0(4);
            throw null;
        }
    }

    public static /* synthetic */ void I0(int i10) {
        String str = (i10 == 13 || i10 == 18 || i10 == 23 || i10 == 24 || i10 == 29 || i10 == 30) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 13 || i10 == 18 || i10 == 23 || i10 == 24 || i10 == 29 || i10 == 30) ? 2 : 3];
        switch (i10) {
            case 1:
            case 6:
            case 27:
                objArr[0] = "annotations";
                break;
            case 2:
            case 7:
                objArr[0] = "name";
                break;
            case 3:
            case 8:
            case 26:
                objArr[0] = "kind";
                break;
            case 4:
            case 9:
            case 28:
                objArr[0] = "source";
                break;
            case 5:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case 15:
            case 20:
                objArr[0] = "typeParameters";
                break;
            case 11:
            case 16:
            case 21:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 12:
            case 17:
            case 22:
                objArr[0] = "visibility";
                break;
            case 13:
            case 18:
            case 23:
            case 24:
            case 29:
            case 30:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
                break;
            case 14:
            case 19:
                objArr[0] = "contextReceiverParameters";
                break;
            case 25:
                objArr[0] = "newOwner";
                break;
        }
        if (i10 == 13 || i10 == 18 || i10 == 23) {
            objArr[1] = "initialize";
        } else if (i10 == 24) {
            objArr[1] = "getOriginal";
        } else if (i10 == 29) {
            objArr[1] = "copy";
        } else if (i10 != 30) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
        } else {
            objArr[1] = "newCopyBuilder";
        }
        switch (i10) {
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                objArr[2] = "create";
                break;
            case 10:
            case 11:
            case 12:
            case 14:
            case 15:
            case 16:
            case 17:
            case 19:
            case 20:
            case 21:
            case 22:
                objArr[2] = "initialize";
                break;
            case 13:
            case 18:
            case 23:
            case 24:
            case 29:
            case 30:
                break;
            case 25:
            case 26:
            case 27:
            case 28:
                objArr[2] = "createSubstitutedCopy";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 13 && i10 != 18 && i10 != 23 && i10 != 24 && i10 != 29 && i10 != 30) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static X X0(InterfaceC1072e interfaceC1072e, p087dj.f fVar, InterfaceC1069b.a aVar, Ei.b0 b0Var) {
        Fi.g.a.C0051a c0051a = Fi.g.a.f4448a;
        if (interfaceC1072e == null) {
            I0(5);
            throw null;
        }
        if (fVar == null) {
            I0(7);
            throw null;
        }
        if (aVar == null) {
            I0(8);
            throw null;
        }
        if (b0Var != null) {
            return new X(interfaceC1072e, null, c0051a, fVar, aVar, b0Var);
        }
        I0(9);
        throw null;
    }

    @Override // Hi.D, Ei.InterfaceC1088v
    public InterfaceC1088v.a<? extends Ei.a0> F0() {
        return R0(k0.f77061b);
    }

    @Override // Hi.D
    public D N0(InterfaceC1069b.a aVar, InterfaceC1078k interfaceC1078k, InterfaceC1088v interfaceC1088v, Ei.b0 b0Var, Fi.g gVar, p087dj.f fVar) {
        if (interfaceC1078k == null) {
            I0(25);
            throw null;
        }
        if (aVar == null) {
            I0(26);
            throw null;
        }
        if (gVar == null) {
            I0(27);
            throw null;
        }
        Ei.a0 a0Var = (Ei.a0) interfaceC1088v;
        if (fVar == null) {
            fVar = getName();
        }
        return new X(interfaceC1078k, a0Var, gVar, fVar, aVar, b0Var);
    }

    @Override // Hi.D
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public Ei.a0 E(InterfaceC1072e interfaceC1072e, Ei.B b10, AbstractC1083p abstractC1083p, InterfaceC1069b.a aVar) {
        return (Ei.a0) super.E(interfaceC1072e, b10, abstractC1083p, aVar);
    }

    @Override // Hi.D, Hi.AbstractC1220t, Hi.AbstractC1219s, Ei.InterfaceC1078k
    /* JADX INFO: renamed from: Y0, reason: merged with bridge method [inline-methods] */
    public final Ei.a0 a() {
        Ei.a0 a0Var = (Ei.a0) super.a();
        if (a0Var != null) {
            return a0Var;
        }
        I0(24);
        throw null;
    }

    @Override // Hi.D
    /* JADX INFO: renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public final X Q0(W w, Ei.X x10, List list, List list2, List list3, AbstractC6333z abstractC6333z, Ei.B b10, Ei.r rVar) {
        if (list == null) {
            I0(14);
            throw null;
        }
        if (list2 == null) {
            I0(15);
            throw null;
        }
        if (list3 == null) {
            I0(16);
            throw null;
        }
        if (rVar != null) {
            return a1(w, x10, list, list2, list3, abstractC6333z, b10, rVar, null);
        }
        I0(17);
        throw null;
    }

    public X a1(W w, Ei.X x10, List list, List list2, List list3, AbstractC6333z abstractC6333z, Ei.B b10, Ei.r rVar, Map map) {
        if (list == null) {
            I0(19);
            throw null;
        }
        if (list2 == null) {
            I0(20);
            throw null;
        }
        if (list3 == null) {
            I0(21);
            throw null;
        }
        if (rVar == null) {
            I0(22);
            throw null;
        }
        super.Q0(w, x10, list, list2, list3, abstractC6333z, b10, rVar);
        if (map != null && !map.isEmpty()) {
            this.f6353f0 = new LinkedHashMap(map);
        }
        return this;
    }
}
