package Hi;

import Ei.AbstractC1083p;
import Ei.InterfaceC1069b;
import Ei.InterfaceC1071d;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1077j;
import Ei.InterfaceC1078k;
import Ei.InterfaceC1080m;
import Ei.InterfaceC1088v;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import p426uj.k0;

/* JADX INFO: renamed from: Hi.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C1216o extends D implements InterfaceC1071d {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final boolean f6524g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1216o(InterfaceC1072e interfaceC1072e, InterfaceC1077j interfaceC1077j, Fi.g gVar, boolean z10, InterfaceC1069b.a aVar, Ei.b0 b0Var) {
        super(aVar, interfaceC1072e, interfaceC1077j, b0Var, gVar, p087dj.h.f56913e);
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
        this.f6524g0 = z10;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000e  */
    public static /* synthetic */ void I0(int i10) {
        String str;
        int i11;
        if (i10 != 21 && i10 != 27) {
            switch (i10) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i10 != 21 && i10 != 27) {
            switch (i10) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    i11 = 2;
                    break;
                default:
                    i11 = 3;
                    break;
            }
        } else {
            i11 = 2;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case 5:
            case 8:
            case 25:
                objArr[0] = "annotations";
                break;
            case 2:
            case 24:
                objArr[0] = "kind";
                break;
            case 3:
            case 6:
            case 9:
            case 26:
                objArr[0] = "source";
                break;
            case 4:
            case 7:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case 13:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 11:
            case 14:
                objArr[0] = "visibility";
                break;
            case 12:
                objArr[0] = "typeParameterDescriptors";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 21:
            case 27:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassConstructorDescriptorImpl";
                break;
            case 20:
                objArr[0] = "originalSubstitutor";
                break;
            case 22:
                objArr[0] = "overriddenDescriptors";
                break;
            case 23:
                objArr[0] = "newOwner";
                break;
        }
        if (i10 == 21) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i10 != 27) {
            switch (i10) {
                case 15:
                case 16:
                    objArr[1] = "calculateContextReceiverParameters";
                    break;
                case 17:
                    objArr[1] = "getContainingDeclaration";
                    break;
                case 18:
                    objArr[1] = "getConstructedClass";
                    break;
                case 19:
                    objArr[1] = "getOriginal";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassConstructorDescriptorImpl";
                    break;
            }
        } else {
            objArr[1] = "copy";
        }
        switch (i10) {
            case 4:
            case 5:
            case 6:
                objArr[2] = "create";
                break;
            case 7:
            case 8:
            case 9:
                objArr[2] = "createSynthesized";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
                objArr[2] = "initialize";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 21:
            case 27:
                break;
            case 20:
                objArr[2] = "substitute";
                break;
            case 22:
                objArr[2] = "setOverriddenDescriptors";
                break;
            case 23:
            case 24:
            case 25:
            case 26:
                objArr[2] = "createSubstitutedCopy";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 21 && i10 != 27) {
            switch (i10) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    @Override // Hi.D, Ei.InterfaceC1069b
    public final void C0(Collection<? extends InterfaceC1069b> collection) {
        if (collection != null) {
            return;
        }
        I0(22);
        throw null;
    }

    @Override // Hi.D, Ei.InterfaceC1078k
    public final <R, D> R D0(InterfaceC1080m<R, D> interfaceC1080m, D d10) {
        return (R) interfaceC1080m.n(this, d10);
    }

    @Override // Hi.D, Ei.InterfaceC1069b
    public final InterfaceC1069b E(InterfaceC1072e interfaceC1072e, Ei.B b10, AbstractC1083p abstractC1083p, InterfaceC1069b.a aVar) {
        return (InterfaceC1071d) super.E(interfaceC1072e, b10, abstractC1083p, aVar);
    }

    @Override // Hi.D
    /* JADX INFO: renamed from: M0 */
    public final InterfaceC1088v E(InterfaceC1072e interfaceC1072e, Ei.B b10, AbstractC1083p abstractC1083p, InterfaceC1069b.a aVar) {
        return (InterfaceC1071d) super.E(interfaceC1072e, b10, abstractC1083p, aVar);
    }

    @Override // Hi.D
    /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] */
    public C1216o N0(InterfaceC1069b.a aVar, InterfaceC1078k interfaceC1078k, InterfaceC1088v interfaceC1088v, Ei.b0 b0Var, Fi.g gVar, p087dj.f fVar) {
        if (interfaceC1078k == null) {
            I0(23);
            throw null;
        }
        if (aVar == null) {
            I0(24);
            throw null;
        }
        if (gVar == null) {
            I0(25);
            throw null;
        }
        InterfaceC1069b.a aVar2 = InterfaceC1069b.a.DECLARATION;
        if (aVar == aVar2 || aVar == InterfaceC1069b.a.SYNTHESIZED) {
            return new C1216o((InterfaceC1072e) interfaceC1078k, this, gVar, this.f6524g0, aVar2, b0Var);
        }
        throw new IllegalStateException("Attempt at creating a constructor that is not a declaration: \ncopy from: " + this + "\nnewOwner: " + interfaceC1078k + "\nkind: " + aVar);
    }

    @Override // Hi.AbstractC1220t, Ei.InterfaceC1078k
    /* JADX INFO: renamed from: X0, reason: merged with bridge method [inline-methods] */
    public final InterfaceC1072e d() {
        InterfaceC1072e interfaceC1072e = (InterfaceC1072e) super.d();
        if (interfaceC1072e != null) {
            return interfaceC1072e;
        }
        I0(17);
        throw null;
    }

    public final void Y0(List list, Ei.r rVar) {
        if (list == null) {
            I0(13);
            throw null;
        }
        if (rVar != null) {
            Z0(list, rVar, d().n());
        } else {
            I0(14);
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0021  */
    public final void Z0(List list, Ei.r rVar, List list2) {
        Ei.X xH0;
        List<Ei.X> listY;
        if (list == null) {
            I0(10);
            throw null;
        }
        if (rVar == null) {
            I0(11);
            throw null;
        }
        if (list2 == null) {
            I0(12);
            throw null;
        }
        InterfaceC1072e interfaceC1072eD = d();
        if (interfaceC1072eD.A()) {
            InterfaceC1078k interfaceC1078kD = interfaceC1072eD.d();
            if (interfaceC1078kD instanceof InterfaceC1072e) {
                xH0 = ((InterfaceC1072e) interfaceC1078kD).H0();
            } else {
                xH0 = null;
            }
        } else {
            xH0 = null;
        }
        InterfaceC1072e interfaceC1072eD2 = d();
        if (interfaceC1072eD2.Y().isEmpty()) {
            listY = Collections.EMPTY_LIST;
            if (listY == null) {
                I0(16);
                throw null;
            }
        } else {
            listY = interfaceC1072eD2.Y();
            if (listY == null) {
                I0(15);
                throw null;
            }
        }
        Q0(null, xH0, listY, list2, list, null, Ei.B.FINAL, rVar);
    }

    @Override // Ei.InterfaceC1077j
    public final boolean a0() {
        return this.f6524g0;
    }

    @Override // Ei.InterfaceC1077j
    public final InterfaceC1072e b0() {
        InterfaceC1072e interfaceC1072eD = d();
        if (interfaceC1072eD != null) {
            return interfaceC1072eD;
        }
        I0(18);
        throw null;
    }

    @Override // Hi.D, Ei.InterfaceC1069b, Ei.InterfaceC1068a
    public final Collection<? extends InterfaceC1088v> k() {
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            return set;
        }
        I0(21);
        throw null;
    }

    @Override // Hi.D, Ei.InterfaceC1088v, Ei.d0
    public final InterfaceC1071d b(k0 k0Var) {
        if (k0Var != null) {
            return (InterfaceC1071d) super.b(k0Var);
        }
        I0(20);
        throw null;
    }

    @Override // Hi.D, Hi.AbstractC1220t, Hi.AbstractC1219s, Ei.InterfaceC1078k
    public final InterfaceC1071d a() {
        InterfaceC1071d interfaceC1071d = (InterfaceC1071d) super.a();
        if (interfaceC1071d != null) {
            return interfaceC1071d;
        }
        I0(19);
        throw null;
    }
}
