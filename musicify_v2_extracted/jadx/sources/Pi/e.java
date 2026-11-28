package Pi;

import Aj.k;
import Aj.v;
import Ei.B;
import Ei.InterfaceC1068a;
import Ei.InterfaceC1069b;
import Ei.InterfaceC1078k;
import Ei.InterfaceC1088v;
import Ei.a0;
import Ei.b0;
import Ei.n0;
import Ei.r;
import Gj.n;
import Hi.D;
import Hi.W;
import Hi.X;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.l;
import p426uj.AbstractC6333z;
import p426uj.k0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends X implements Pi.a {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final a f15493i0 = new a();

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final b f15494j0 = new b();

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public c f15495g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final boolean f15496h0;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements InterfaceC1068a.InterfaceC0042a<n0> {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b implements InterfaceC1068a.InterfaceC0042a<Boolean> {
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum c {
        NON_STABLE_DECLARED(false, false),
        STABLE_DECLARED(true, false),
        NON_STABLE_SYNTHESIZED(false, true),
        STABLE_SYNTHESIZED(true, true);

        public final boolean isStable;
        public final boolean isSynthesized;

        c(boolean z10, boolean z11) {
            this.isStable = z10;
            this.isSynthesized = z11;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(InterfaceC1078k interfaceC1078k, a0 a0Var, Fi.g gVar, p087dj.f fVar, InterfaceC1069b.a aVar, b0 b0Var, boolean z10) {
        super(interfaceC1078k, a0Var, gVar, fVar, aVar, b0Var);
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
        if (b0Var == null) {
            I0(4);
            throw null;
        }
        this.f15495g0 = null;
        this.f15496h0 = z10;
    }

    public static /* synthetic */ void I0(int i10) {
        String str = (i10 == 13 || i10 == 18 || i10 == 21) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 13 || i10 == 18 || i10 == 21) ? 2 : 3];
        switch (i10) {
            case 1:
            case 6:
            case 16:
                objArr[0] = "annotations";
                break;
            case 2:
            case 7:
                objArr[0] = "name";
                break;
            case 3:
            case 15:
                objArr[0] = "kind";
                break;
            case 4:
            case 8:
            case 17:
                objArr[0] = "source";
                break;
            case 5:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 9:
                objArr[0] = "contextReceiverParameters";
                break;
            case 10:
                objArr[0] = "typeParameters";
                break;
            case 11:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 12:
                objArr[0] = "visibility";
                break;
            case 13:
            case 18:
            case 21:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
                break;
            case 14:
                objArr[0] = "newOwner";
                break;
            case 19:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 20:
                objArr[0] = "enhancedReturnType";
                break;
        }
        if (i10 == 13) {
            objArr[1] = "initialize";
        } else if (i10 == 18) {
            objArr[1] = "createSubstitutedCopy";
        } else if (i10 != 21) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i10) {
            case 5:
            case 6:
            case 7:
            case 8:
                objArr[2] = "createJavaMethod";
                break;
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "initialize";
                break;
            case 13:
            case 18:
            case 21:
                break;
            case 14:
            case 15:
            case 16:
            case 17:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 19:
            case 20:
                objArr[2] = "enhance";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 13 && i10 != 18 && i10 != 21) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static e b1(InterfaceC1078k interfaceC1078k, Qi.f fVar, p087dj.f fVar2, Ti.a aVar, boolean z10) {
        if (interfaceC1078k == null) {
            I0(5);
            throw null;
        }
        if (fVar2 == null) {
            I0(7);
            throw null;
        }
        if (aVar != null) {
            return new e(interfaceC1078k, null, fVar, fVar2, InterfaceC1069b.a.DECLARATION, aVar, z10);
        }
        I0(8);
        throw null;
    }

    @Override // Hi.X, Hi.D
    public final D N0(InterfaceC1069b.a aVar, InterfaceC1078k interfaceC1078k, InterfaceC1088v interfaceC1088v, b0 b0Var, Fi.g gVar, p087dj.f fVar) {
        if (interfaceC1078k == null) {
            I0(14);
            throw null;
        }
        if (aVar == null) {
            I0(15);
            throw null;
        }
        if (gVar == null) {
            I0(16);
            throw null;
        }
        a0 a0Var = (a0) interfaceC1088v;
        if (fVar == null) {
            fVar = getName();
        }
        e eVar = new e(interfaceC1078k, a0Var, gVar, fVar, aVar, b0Var, this.f15496h0);
        c cVar = this.f15495g0;
        eVar.c1(cVar.isStable, cVar.isSynthesized);
        return eVar;
    }

    @Override // Hi.X
    public final X a1(W w, Ei.X x10, List list, List list2, List list3, AbstractC6333z abstractC6333z, B b10, r rVar, Map map) {
        Aj.g bVar;
        if (list == null) {
            I0(9);
            throw null;
        }
        if (list2 == null) {
            I0(10);
            throw null;
        }
        if (list3 == null) {
            I0(11);
            throw null;
        }
        if (rVar == null) {
            I0(12);
            throw null;
        }
        super.a1(w, x10, list, list2, list3, abstractC6333z, b10, rVar, map);
        v.f537a.getClass();
        for (k kVar : v.f538b) {
            kVar.getClass();
            p087dj.f fVar = kVar.f518a;
            if (fVar == null || l.c(getName(), fVar)) {
                n nVar = kVar.f519b;
                if (nVar != null) {
                    String strE = getName().e();
                    l.f(strE, "asString(...)");
                    if (!nVar.e(strE)) {
                        continue;
                    }
                }
                Collection<p087dj.f> collection = kVar.f520c;
                if (collection == null || collection.contains(getName())) {
                    for (Aj.f fVar2 : kVar.f522e) {
                        if (fVar2.a(this) != null) {
                            bVar = new Aj.g.b(false);
                            this.f6359y = bVar.f512a;
                            return this;
                        }
                    }
                    bVar = kVar.f521d.invoke(this) != null ? new Aj.g.b(false) : Aj.g.c.f514b;
                    this.f6359y = bVar.f512a;
                    return this;
                }
            }
        }
        bVar = Aj.g.a.f513b;
        this.f6359y = bVar.f512a;
        return this;
    }

    public final void c1(boolean z10, boolean z11) {
        c cVar;
        if (z10) {
            cVar = z11 ? c.STABLE_SYNTHESIZED : c.STABLE_DECLARED;
        } else {
            cVar = z11 ? c.NON_STABLE_SYNTHESIZED : c.NON_STABLE_DECLARED;
        }
        if (cVar == null) {
            throw new IllegalStateException("@NotNull method kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor$ParameterNamesStatus.get must not return null");
        }
        this.f15495g0 = cVar;
    }

    @Override // Hi.D, Ei.InterfaceC1068a
    public final boolean e0() {
        return this.f15495g0.isSynthesized;
    }

    @Override // Pi.a
    public final Pi.a u0(AbstractC6333z abstractC6333z, ArrayList arrayList, AbstractC6333z abstractC6333z2, Pair pair) {
        ArrayList arrayListD = C4609h0.d(arrayList, g(), this);
        W wH = abstractC6333z == null ? null : p151gj.g.h(this, abstractC6333z, Fi.g.a.f4448a);
        D.a aVarR0 = R0(k0.f77061b);
        aVarR0.f6366g = arrayListD;
        aVarR0.f6370k = abstractC6333z2;
        aVarR0.f6368i = wH;
        aVarR0.f6374p = true;
        aVarR0.f6373o = true;
        e eVar = (e) aVarR0.f6381x.O0(aVarR0);
        if (pair != null) {
            eVar.S0((InterfaceC1068a.InterfaceC0042a) pair.getFirst(), pair.getSecond());
        }
        if (eVar != null) {
            return eVar;
        }
        I0(21);
        throw null;
    }
}
