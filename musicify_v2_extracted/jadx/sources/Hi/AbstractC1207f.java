package Hi;

import Ei.C1084q;
import Ei.InterfaceC1068a;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1078k;
import Ei.InterfaceC1080m;
import Ei.n0;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import p426uj.AbstractC6333z;
import p426uj.k0;
import p426uj.p0;

/* JADX INFO: renamed from: Hi.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1207f extends AbstractC1219s implements Ei.X {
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
            case 11:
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
            case 11:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "substitutor";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
            default:
                objArr[0] = "annotations";
                break;
        }
        switch (i10) {
            case 4:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 5:
                objArr[1] = "getTypeParameters";
                break;
            case 6:
                objArr[1] = "getType";
                break;
            case 7:
                objArr[1] = "getValueParameters";
                break;
            case 8:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 9:
                objArr[1] = "getVisibility";
                break;
            case 10:
                objArr[1] = "getOriginal";
                break;
            case 11:
                objArr[1] = "getSource";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
        }
        switch (i10) {
            case 3:
                objArr[2] = "substitute";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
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
            case 11:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // Ei.InterfaceC1078k
    public final <R, D> R D0(InterfaceC1080m<R, D> interfaceC1080m, D d10) {
        return (R) interfaceC1080m.h(this, d10);
    }

    @Override // Ei.InterfaceC1068a
    public final Ei.X L() {
        return null;
    }

    @Override // Ei.InterfaceC1068a
    public final Ei.X O() {
        return null;
    }

    @Override // Hi.AbstractC1219s, Ei.InterfaceC1078k
    public final InterfaceC1068a a() {
        return this;
    }

    @Override // Ei.InterfaceC1068a
    public final boolean e0() {
        return false;
    }

    @Override // Ei.InterfaceC1068a
    public final List<n0> g() {
        List<n0> list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        I0(7);
        throw null;
    }

    @Override // Ei.InterfaceC1068a
    public final AbstractC6333z getReturnType() {
        return getType();
    }

    @Override // Ei.m0
    public final AbstractC6333z getType() {
        AbstractC6333z type = getValue().getType();
        if (type != null) {
            return type;
        }
        I0(6);
        throw null;
    }

    @Override // Ei.InterfaceC1068a
    public final List<Ei.g0> getTypeParameters() {
        List<Ei.g0> list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        I0(5);
        throw null;
    }

    @Override // Ei.InterfaceC1082o
    public final Ei.r getVisibility() {
        C1084q.i iVar = C1084q.f3457f;
        if (iVar != null) {
            return iVar;
        }
        I0(9);
        throw null;
    }

    @Override // Ei.InterfaceC1081n
    public final Ei.b0 h() {
        return Ei.b0.f3431a;
    }

    @Override // Ei.InterfaceC1068a
    public final Collection<? extends InterfaceC1068a> k() {
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            return set;
        }
        I0(8);
        throw null;
    }

    @Override // Hi.AbstractC1219s, Ei.InterfaceC1078k
    public final InterfaceC1078k a() {
        return this;
    }

    @Override // Ei.d0
    public final AbstractC1207f b(k0 k0Var) {
        if (k0Var == null) {
            I0(3);
            throw null;
        }
        if (!k0Var.f77062a.e()) {
            AbstractC6333z abstractC6333zJ = d() instanceof InterfaceC1072e ? k0Var.j(getType(), p0.OUT_VARIANCE) : k0Var.j(getType(), p0.INVARIANT);
            if (abstractC6333zJ == null) {
                return null;
            }
            if (abstractC6333zJ != getType()) {
                return new W(d(), new p309oj.i(abstractC6333zJ, null), getAnnotations());
            }
        }
        return this;
    }
}
