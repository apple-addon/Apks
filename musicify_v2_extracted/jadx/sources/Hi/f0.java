package Hi;

import Ei.InterfaceC1078k;
import Ei.n0;
import Ei.o0;
import java.util.Collections;
import java.util.List;
import p426uj.AbstractC6333z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class f0 extends AbstractC1220t implements o0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AbstractC6333z f6495e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(InterfaceC1078k interfaceC1078k, Fi.g gVar, p087dj.f fVar, AbstractC6333z abstractC6333z, Ei.b0 b0Var) {
        super(interfaceC1078k, gVar, fVar, b0Var);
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
        if (b0Var == null) {
            I0(3);
            throw null;
        }
        this.f6495e = abstractC6333z;
    }

    public static /* synthetic */ void I0(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "source";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i10) {
            case 4:
                objArr[1] = "getType";
                break;
            case 5:
                objArr[1] = "getOriginal";
                break;
            case 6:
                objArr[1] = "getValueParameters";
                break;
            case 7:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 8:
                objArr[1] = "getTypeParameters";
                break;
            case 9:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 10:
                objArr[1] = "getReturnType";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
                break;
        }
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public Ei.X L() {
        return null;
    }

    public Ei.X O() {
        return null;
    }

    @Override // Ei.InterfaceC1068a
    public boolean e0() {
        return false;
    }

    @Override // Ei.InterfaceC1068a
    public final List<n0> g() {
        List<n0> list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        I0(6);
        throw null;
    }

    public AbstractC6333z getReturnType() {
        AbstractC6333z type = getType();
        if (type != null) {
            return type;
        }
        I0(10);
        throw null;
    }

    @Override // Ei.m0
    public final AbstractC6333z getType() {
        AbstractC6333z abstractC6333z = this.f6495e;
        if (abstractC6333z != null) {
            return abstractC6333z;
        }
        I0(4);
        throw null;
    }

    public List<Ei.g0> getTypeParameters() {
        List<Ei.g0> list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        I0(8);
        throw null;
    }
}
