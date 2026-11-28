package Hi;

import Ei.InterfaceC1069b;
import Ei.InterfaceC1080m;
import Ei.n0;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import p426uj.AbstractC6333z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class U extends S implements Ei.V {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final Ei.V f6459H;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public AbstractC6333z f6460y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U(Ei.U u9, Fi.g gVar, Ei.B b10, Ei.r rVar, boolean z10, boolean z11, boolean z12, InterfaceC1069b.a aVar, Ei.V v9, Ei.b0 b0Var) {
        super(b10, rVar, u9, gVar, p087dj.f.q("<get-" + u9.getName() + ">"), z10, z11, z12, aVar, b0Var);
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
        if (aVar == null) {
            I0(4);
            throw null;
        }
        if (b0Var == null) {
            I0(5);
            throw null;
        }
        this.f6459H = v9 != null ? v9 : this;
    }

    public static /* synthetic */ void I0(int i10) {
        String str = (i10 == 6 || i10 == 7 || i10 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 6 || i10 == 7 || i10 == 8) ? 2 : 3];
        switch (i10) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "modality";
                break;
            case 3:
                objArr[0] = "visibility";
                break;
            case 4:
                objArr[0] = "kind";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
            case 7:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl";
                break;
            default:
                objArr[0] = "correspondingProperty";
                break;
        }
        if (i10 == 6) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i10 == 7) {
            objArr[1] = "getValueParameters";
        } else if (i10 != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl";
        } else {
            objArr[1] = "getOriginal";
        }
        if (i10 != 6 && i10 != 7 && i10 != 8) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 6 && i10 != 7 && i10 != 8) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // Ei.InterfaceC1078k
    public final <R, D> R D0(InterfaceC1080m<R, D> interfaceC1080m, D d10) {
        return (R) interfaceC1080m.j(this, d10);
    }

    @Override // Hi.S, Hi.AbstractC1220t, Hi.AbstractC1219s, Ei.InterfaceC1078k
    /* JADX INFO: renamed from: O0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final Ei.V a() {
        Ei.V v9 = this.f6459H;
        if (v9 != null) {
            return v9;
        }
        I0(8);
        throw null;
    }

    public final void P0(AbstractC6333z abstractC6333z) {
        if (abstractC6333z == null) {
            abstractC6333z = V().getType();
        }
        this.f6460y = abstractC6333z;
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
        return this.f6460y;
    }

    @Override // Ei.InterfaceC1069b, Ei.InterfaceC1068a
    public final Collection<? extends Ei.V> k() {
        return N0(true);
    }
}
