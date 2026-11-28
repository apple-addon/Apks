package Hi;

import Ei.AbstractC1083p;
import Ei.InterfaceC1068a;
import Ei.InterfaceC1069b;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1078k;
import Ei.InterfaceC1079l;
import Ei.InterfaceC1088v;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p426uj.k0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class S extends AbstractC1220t implements Ei.T {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f6424e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f6425f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Ei.B f6426g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Ei.U f6427h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f6428j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final InterfaceC1069b.a f6429k;
    public Ei.r l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public InterfaceC1088v f6430x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S(Ei.B b10, Ei.r rVar, Ei.U u9, Fi.g gVar, p087dj.f fVar, boolean z10, boolean z11, boolean z12, InterfaceC1069b.a aVar, Ei.b0 b0Var) {
        super(u9.d(), gVar, fVar, b0Var);
        if (b10 == null) {
            I0(0);
            throw null;
        }
        if (rVar == null) {
            I0(1);
            throw null;
        }
        if (gVar == null) {
            I0(3);
            throw null;
        }
        if (b0Var == null) {
            I0(5);
            throw null;
        }
        this.f6430x = null;
        this.f6426g = b10;
        this.l = rVar;
        this.f6427h = u9;
        this.f6424e = z10;
        this.f6425f = z11;
        this.f6428j = z12;
        this.f6429k = aVar;
    }

    public static /* synthetic */ void I0(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 7:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                i11 = 2;
                break;
            case 7:
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
                objArr[0] = "visibility";
                break;
            case 2:
                objArr[0] = "correspondingProperty";
                break;
            case 3:
                objArr[0] = "annotations";
                break;
            case 4:
                objArr[0] = "name";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyAccessorDescriptorImpl";
                break;
            case 7:
                objArr[0] = "substitutor";
                break;
            case 16:
                objArr[0] = "overriddenDescriptors";
                break;
            default:
                objArr[0] = "modality";
                break;
        }
        switch (i10) {
            case 6:
                objArr[1] = "getKind";
                break;
            case 7:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyAccessorDescriptorImpl";
                break;
            case 8:
                objArr[1] = "substitute";
                break;
            case 9:
                objArr[1] = "getTypeParameters";
                break;
            case 10:
                objArr[1] = "getModality";
                break;
            case 11:
                objArr[1] = "getVisibility";
                break;
            case 12:
                objArr[1] = "getCorrespondingVariable";
                break;
            case 13:
                objArr[1] = "getCorrespondingProperty";
                break;
            case 14:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 15:
                objArr[1] = "getOverriddenDescriptors";
                break;
        }
        switch (i10) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                break;
            case 7:
                objArr[2] = "substitute";
                break;
            case 16:
                objArr[2] = "setOverriddenDescriptors";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                throw new IllegalStateException(str2);
            case 7:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // Ei.InterfaceC1088v
    public final boolean B0() {
        return false;
    }

    @Override // Ei.InterfaceC1069b
    public final void C0(Collection<? extends InterfaceC1069b> collection) {
        if (collection != null) {
            return;
        }
        I0(16);
        throw null;
    }

    @Override // Ei.InterfaceC1088v
    public final boolean D() {
        return false;
    }

    @Override // Ei.InterfaceC1069b
    public final InterfaceC1069b E(InterfaceC1072e interfaceC1072e, Ei.B b10, AbstractC1083p abstractC1083p, InterfaceC1069b.a aVar) {
        throw new UnsupportedOperationException("Accessors must be copied by the corresponding property");
    }

    @Override // Ei.InterfaceC1088v
    public final boolean E0() {
        return false;
    }

    @Override // Ei.InterfaceC1068a
    public final Ei.X L() {
        return V().L();
    }

    @Override // Hi.AbstractC1220t, Hi.AbstractC1219s, Ei.InterfaceC1078k
    /* JADX INFO: renamed from: M0 */
    public abstract Ei.T a();

    public final ArrayList N0(boolean z10) {
        ArrayList arrayList = new ArrayList(0);
        Iterator<? extends InterfaceC1069b> it = V().k().iterator();
        while (it.hasNext()) {
            Ei.U u9 = (Ei.U) it.next();
            InterfaceC1078k getter = z10 ? u9.getGetter() : u9.e();
            if (getter != null) {
                arrayList.add(getter);
            }
        }
        return arrayList;
    }

    @Override // Ei.InterfaceC1068a
    public final Ei.X O() {
        return V().O();
    }

    @Override // Ei.T
    public final Ei.U V() {
        Ei.U u9 = this.f6427h;
        if (u9 != null) {
            return u9;
        }
        I0(13);
        throw null;
    }

    @Override // Ei.A
    public final boolean X() {
        return false;
    }

    @Override // Ei.InterfaceC1088v, Ei.d0
    public final InterfaceC1088v b(k0 k0Var) {
        if (k0Var != null) {
            return this;
        }
        I0(7);
        throw null;
    }

    @Override // Ei.InterfaceC1068a
    public final boolean e0() {
        return false;
    }

    @Override // Ei.InterfaceC1068a
    public final <V> V g0(InterfaceC1068a.InterfaceC0042a<V> interfaceC0042a) {
        return null;
    }

    @Override // Ei.InterfaceC1069b
    public final InterfaceC1069b.a getKind() {
        InterfaceC1069b.a aVar = this.f6429k;
        if (aVar != null) {
            return aVar;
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
        I0(9);
        throw null;
    }

    @Override // Ei.InterfaceC1082o
    public final Ei.r getVisibility() {
        Ei.r rVar = this.l;
        if (rVar != null) {
            return rVar;
        }
        I0(11);
        throw null;
    }

    @Override // Ei.A
    public final boolean h0() {
        return false;
    }

    @Override // Ei.A
    public final boolean isExternal() {
        return this.f6425f;
    }

    @Override // Ei.InterfaceC1088v
    public final boolean isInfix() {
        return false;
    }

    @Override // Ei.InterfaceC1088v
    public final boolean isInline() {
        return this.f6428j;
    }

    @Override // Ei.InterfaceC1088v
    public final boolean isOperator() {
        return false;
    }

    @Override // Ei.InterfaceC1088v
    public final boolean isSuspend() {
        return false;
    }

    @Override // Ei.A
    public final Ei.B p() {
        Ei.B b10 = this.f6426g;
        if (b10 != null) {
            return b10;
        }
        I0(10);
        throw null;
    }

    @Override // Ei.InterfaceC1088v
    public final InterfaceC1088v q0() {
        return this.f6430x;
    }

    @Override // Ei.InterfaceC1068a
    public final List<Ei.X> w0() {
        List<Ei.X> listW0 = V().w0();
        if (listW0 != null) {
            return listW0;
        }
        I0(14);
        throw null;
    }

    @Override // Ei.d0
    public final /* bridge */ /* synthetic */ InterfaceC1079l b(k0 k0Var) {
        b(k0Var);
        return this;
    }
}
