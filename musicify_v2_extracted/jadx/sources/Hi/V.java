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
public final class V extends S implements Ei.W {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final Ei.W f6461H;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public n0 f6462y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V(Ei.U u9, Fi.g gVar, Ei.B b10, Ei.r rVar, boolean z10, boolean z11, boolean z12, InterfaceC1069b.a aVar, Ei.W w, Ei.b0 b0Var) {
        super(b10, rVar, u9, gVar, p087dj.f.q("<set-" + u9.getName() + ">"), z10, z11, z12, aVar, b0Var);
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
        this.f6461H = w != null ? w : this;
    }

    public static /* synthetic */ void I0(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 10:
            case 11:
            case 12:
            case 13:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 10:
            case 11:
            case 12:
            case 13:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case 9:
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
                objArr[0] = "parameter";
                break;
            case 7:
                objArr[0] = "setterDescriptor";
                break;
            case 8:
                objArr[0] = "type";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl";
                break;
            default:
                objArr[0] = "correspondingProperty";
                break;
        }
        switch (i10) {
            case 10:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 11:
                objArr[1] = "getValueParameters";
                break;
            case 12:
                objArr[1] = "getReturnType";
                break;
            case 13:
                objArr[1] = "getOriginal";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl";
                break;
        }
        switch (i10) {
            case 6:
                objArr[2] = "initialize";
                break;
            case 7:
            case 8:
            case 9:
                objArr[2] = "createSetterParameter";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 10:
            case 11:
            case 12:
            case 13:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public static e0 O0(V v9, AbstractC6333z abstractC6333z, Fi.g gVar) {
        if (abstractC6333z == null) {
            I0(8);
            throw null;
        }
        if (gVar != null) {
            return new e0(v9, null, 0, gVar, p087dj.h.f56915g, abstractC6333z, false, false, false, null, Ei.b0.f3431a);
        }
        I0(9);
        throw null;
    }

    @Override // Ei.InterfaceC1078k
    public final <R, D> R D0(InterfaceC1080m<R, D> interfaceC1080m, D d10) {
        return (R) interfaceC1080m.o(this, d10);
    }

    @Override // Hi.S, Hi.AbstractC1220t, Hi.AbstractC1219s, Ei.InterfaceC1078k
    /* JADX INFO: renamed from: P0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final Ei.W a() {
        Ei.W w = this.f6461H;
        if (w != null) {
            return w;
        }
        I0(13);
        throw null;
    }

    @Override // Ei.InterfaceC1068a
    public final List<n0> g() {
        n0 n0Var = this.f6462y;
        if (n0Var == null) {
            throw new IllegalStateException();
        }
        List<n0> listSingletonList = Collections.singletonList(n0Var);
        if (listSingletonList != null) {
            return listSingletonList;
        }
        I0(11);
        throw null;
    }

    @Override // Ei.InterfaceC1068a
    public final AbstractC6333z getReturnType() {
        return p232kj.d.e(this).x();
    }

    @Override // Ei.InterfaceC1069b, Ei.InterfaceC1068a
    public final Collection<? extends Ei.W> k() {
        return N0(false);
    }
}
