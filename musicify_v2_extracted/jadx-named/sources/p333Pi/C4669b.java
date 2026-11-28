package p333Pi;

import bi.C10085x;
import com.google.android.gms.internal.measurement.C17167h0;
import dj.C18167f;
import java.util.ArrayList;
import kotlin.Pair;
import p106Ei.InterfaceC1130a;
import p106Ei.InterfaceC1132b;
import p106Ei.InterfaceC1133b0;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1150k;
import p106Ei.InterfaceC1168v;
import p127Fi.InterfaceC1441g;
import p168Hi.AbstractC1980D;
import p168Hi.C2023o;
import p416Ti.InterfaceC6494a;
import p659gj.C18788g;
import p903uj.AbstractC23607z;

/* JADX INFO: renamed from: Pi.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4669b extends C2023o implements InterfaceC4668a {

    /* JADX INFO: renamed from: h0 */
    public Boolean f15680h0;

    /* JADX INFO: renamed from: i0 */
    public Boolean f15681i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4669b(InterfaceC1138e interfaceC1138e, C4669b c4669b, InterfaceC1441g interfaceC1441g, boolean z10, InterfaceC1132b.a aVar, InterfaceC1133b0 interfaceC1133b0) {
        super(interfaceC1138e, c4669b, interfaceC1441g, z10, aVar, interfaceC1133b0);
        if (interfaceC1138e == null) {
            m6921I0(0);
            throw null;
        }
        if (interfaceC1441g == null) {
            m6921I0(1);
            throw null;
        }
        if (aVar == null) {
            m6921I0(2);
            throw null;
        }
        if (interfaceC1133b0 == null) {
            m6921I0(3);
            throw null;
        }
        this.f15680h0 = null;
        this.f15681i0 = null;
    }

    /* JADX INFO: renamed from: I0 */
    public static /* synthetic */ void m6921I0(int i10) {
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

    /* JADX INFO: renamed from: a1 */
    public static C4669b m6922a1(InterfaceC1138e interfaceC1138e, InterfaceC1441g interfaceC1441g, boolean z10, InterfaceC6494a interfaceC6494a) {
        if (interfaceC1138e == null) {
            m6921I0(4);
            throw null;
        }
        if (interfaceC6494a != null) {
            return new C4669b(interfaceC1138e, null, interfaceC1441g, z10, InterfaceC1132b.a.DECLARATION, interfaceC6494a);
        }
        m6921I0(6);
        throw null;
    }

    @Override // p168Hi.C2023o, p168Hi.AbstractC1980D
    /* JADX INFO: renamed from: N0 */
    public final /* bridge */ /* synthetic */ AbstractC1980D mo1242N0(InterfaceC1132b.a aVar, InterfaceC1150k interfaceC1150k, InterfaceC1168v interfaceC1168v, InterfaceC1133b0 interfaceC1133b0, InterfaceC1441g interfaceC1441g, C18167f c18167f) {
        return m6923b1(interfaceC1150k, interfaceC1168v, aVar, interfaceC1441g, interfaceC1133b0);
    }

    @Override // p168Hi.AbstractC1980D
    /* JADX INFO: renamed from: T0 */
    public final void mo3281T0(boolean z10) {
        this.f15680h0 = Boolean.valueOf(z10);
    }

    @Override // p168Hi.AbstractC1980D
    /* JADX INFO: renamed from: U0 */
    public final void mo3282U0(boolean z10) {
        this.f15681i0 = Boolean.valueOf(z10);
    }

    @Override // p168Hi.C2023o
    /* JADX INFO: renamed from: W0 */
    public final /* bridge */ /* synthetic */ C2023o mo1242N0(InterfaceC1132b.a aVar, InterfaceC1150k interfaceC1150k, InterfaceC1168v interfaceC1168v, InterfaceC1133b0 interfaceC1133b0, InterfaceC1441g interfaceC1441g, C18167f c18167f) {
        return m6923b1(interfaceC1150k, interfaceC1168v, aVar, interfaceC1441g, interfaceC1133b0);
    }

    /* JADX INFO: renamed from: b1 */
    public final C4669b m6923b1(InterfaceC1150k interfaceC1150k, InterfaceC1168v interfaceC1168v, InterfaceC1132b.a aVar, InterfaceC1441g interfaceC1441g, InterfaceC1133b0 interfaceC1133b0) {
        if (interfaceC1150k == null) {
            m6921I0(7);
            throw null;
        }
        if (aVar == null) {
            m6921I0(8);
            throw null;
        }
        if (interfaceC1441g == null) {
            m6921I0(9);
            throw null;
        }
        if (interfaceC1133b0 == null) {
            m6921I0(10);
            throw null;
        }
        if (aVar != InterfaceC1132b.a.DECLARATION && aVar != InterfaceC1132b.a.SYNTHESIZED) {
            throw new IllegalStateException("Attempt at creating a constructor that is not a declaration: \ncopy from: " + this + "\nnewOwner: " + interfaceC1150k + "\nkind: " + aVar);
        }
        C4669b c4669b = new C4669b((InterfaceC1138e) interfaceC1150k, (C4669b) interfaceC1168v, interfaceC1441g, this.f6587g0, aVar, interfaceC1133b0);
        Boolean bool = this.f15680h0;
        bool.getClass();
        c4669b.f15680h0 = bool;
        Boolean bool2 = this.f15681i0;
        bool2.getClass();
        c4669b.f15681i0 = bool2;
        return c4669b;
    }

    @Override // p168Hi.AbstractC1980D, p106Ei.InterfaceC1130a
    /* JADX INFO: renamed from: e0 */
    public final boolean mo1854e0() {
        return this.f15681i0.booleanValue();
    }

    @Override // p333Pi.InterfaceC4668a
    /* JADX INFO: renamed from: u0 */
    public final InterfaceC4668a mo6920u0(AbstractC23607z abstractC23607z, ArrayList arrayList, AbstractC23607z abstractC23607z2, Pair pair) {
        C4669b c4669bM6923b1 = m6923b1(mo1223d(), null, getKind(), getAnnotations(), mo1225h());
        c4669bM6923b1.mo3278Q0(abstractC23607z == null ? null : C18788g.m24921h(c4669bM6923b1, abstractC23607z, InterfaceC1441g.a.f4468a), this.f6411k, C10085x.f36819a, getTypeParameters(), C17167h0.m21476d(arrayList, mo1855g(), c4669bM6923b1), abstractC23607z2, mo1231p(), getVisibility());
        if (pair != null) {
            c4669bM6923b1.m3280S0((InterfaceC1130a.a) pair.getFirst(), pair.getSecond());
        }
        return c4669bM6923b1;
    }
}
