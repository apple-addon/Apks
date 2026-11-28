package p333Pi;

import bi.C10085x;
import dj.C18164c;
import dj.C18167f;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p040Bi.AbstractC0422m;
import p040Bi.C0432w;
import p106Ei.AbstractC1164r;
import p106Ei.EnumC1106B;
import p106Ei.InterfaceC1124U;
import p106Ei.InterfaceC1130a;
import p106Ei.InterfaceC1132b;
import p106Ei.InterfaceC1133b0;
import p106Ei.InterfaceC1150k;
import p106Ei.InterfaceC1157n0;
import p127Fi.InterfaceC1441g;
import p168Hi.C1995T;
import p168Hi.C1996U;
import p168Hi.C1997V;
import p291Ni.C4003B;
import p354Qi.C4816f;
import p416Ti.InterfaceC6494a;
import p456Vi.C7253d0;
import p456Vi.C7255f;
import p659gj.C18788g;
import p699ij.AbstractC19227g;
import p803oi.InterfaceC21222a;
import p903uj.AbstractC23607z;
import p903uj.C23590m0;
import p918vj.InterfaceC23838b;
import tj.InterfaceC23367j;

/* JADX INFO: renamed from: Pi.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C4673f extends C1995T implements InterfaceC4668a {

    /* JADX INFO: renamed from: c0 */
    public final boolean f15689c0;

    /* JADX INFO: renamed from: d0 */
    public final Pair<InterfaceC1130a.a<?>, ?> f15690d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4673f(InterfaceC1150k interfaceC1150k, InterfaceC1441g interfaceC1441g, EnumC1106B enumC1106B, AbstractC1164r abstractC1164r, boolean z10, C18167f c18167f, InterfaceC1133b0 interfaceC1133b0, InterfaceC1124U interfaceC1124U, InterfaceC1132b.a aVar, boolean z11, Pair<InterfaceC1130a.a<?>, ?> pair) {
        super(interfaceC1150k, interfaceC1124U, interfaceC1441g, enumC1106B, abstractC1164r, z10, c18167f, aVar, interfaceC1133b0, false, false, false, false, false);
        if (interfaceC1150k == null) {
            m6927I0(0);
            throw null;
        }
        if (interfaceC1441g == null) {
            m6927I0(1);
            throw null;
        }
        if (enumC1106B == null) {
            m6927I0(2);
            throw null;
        }
        if (abstractC1164r == null) {
            m6927I0(3);
            throw null;
        }
        if (c18167f == null) {
            m6927I0(4);
            throw null;
        }
        if (interfaceC1133b0 == null) {
            m6927I0(5);
            throw null;
        }
        if (aVar == null) {
            m6927I0(6);
            throw null;
        }
        this.f15689c0 = z11;
        this.f15690d0 = pair;
    }

    /* JADX INFO: renamed from: I0 */
    public static /* synthetic */ void m6927I0(int i10) {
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

    /* JADX INFO: renamed from: T0 */
    public static C4673f m6928T0(InterfaceC1150k interfaceC1150k, C4816f c4816f, EnumC1106B enumC1106B, AbstractC1164r abstractC1164r, boolean z10, C18167f c18167f, InterfaceC6494a interfaceC6494a, boolean z11) {
        if (interfaceC1150k == null) {
            m6927I0(7);
            throw null;
        }
        if (enumC1106B == null) {
            m6927I0(9);
            throw null;
        }
        if (c18167f == null) {
            m6927I0(11);
            throw null;
        }
        if (interfaceC6494a != null) {
            return new C4673f(interfaceC1150k, c4816f, enumC1106B, abstractC1164r, z10, c18167f, interfaceC6494a, null, InterfaceC1132b.a.DECLARATION, z11, null);
        }
        m6927I0(12);
        throw null;
    }

    @Override // p168Hi.C1995T
    /* JADX INFO: renamed from: P0 */
    public final C1995T mo3299P0(InterfaceC1150k interfaceC1150k, EnumC1106B enumC1106B, AbstractC1164r abstractC1164r, InterfaceC1124U interfaceC1124U, InterfaceC1132b.a aVar, C18167f c18167f) {
        InterfaceC1133b0.a aVar2 = InterfaceC1133b0.f3439a;
        if (interfaceC1150k == null) {
            m6927I0(13);
            throw null;
        }
        if (enumC1106B == null) {
            m6927I0(14);
            throw null;
        }
        if (abstractC1164r == null) {
            m6927I0(15);
            throw null;
        }
        if (aVar == null) {
            m6927I0(16);
            throw null;
        }
        if (c18167f == null) {
            m6927I0(17);
            throw null;
        }
        return new C4673f(interfaceC1150k, getAnnotations(), enumC1106B, abstractC1164r, this.f6561f, c18167f, aVar2, interfaceC1124U, aVar, this.f15689c0, this.f15690d0);
    }

    @Override // p168Hi.AbstractC2013f0, p106Ei.InterfaceC1130a
    /* JADX INFO: renamed from: e0 */
    public final boolean mo1854e0() {
        return false;
    }

    @Override // p168Hi.C1995T, p106Ei.InterfaceC1130a
    /* JADX INFO: renamed from: g0 */
    public final <V> V mo1856g0(InterfaceC1130a.a<V> aVar) {
        Pair<InterfaceC1130a.a<?>, ?> pair = this.f15690d0;
        if (pair == null || !pair.getFirst().equals(aVar)) {
            return null;
        }
        return (V) pair.getSecond();
    }

    @Override // p168Hi.C1995T, p106Ei.InterfaceC1159o0
    public final boolean isConst() {
        AbstractC23607z type = getType();
        if (!this.f15689c0) {
            return false;
        }
        C19981l.m26525g(type, "type");
        if (((!AbstractC0422m.m761H(type) && !C0432w.m805a(type)) || C23590m0.m29947e(type)) && !AbstractC0422m.m762I(type)) {
            return false;
        }
        C7255f c7255f = C7253d0.f24624a;
        C18164c ENHANCED_NULLABILITY_ANNOTATION = C4003B.f13638p;
        C19981l.m26524f(ENHANCED_NULLABILITY_ANNOTATION, "ENHANCED_NULLABILITY_ANNOTATION");
        return !InterfaceC23838b.a.m30229t(type, ENHANCED_NULLABILITY_ANNOTATION) || AbstractC0422m.m762I(type);
    }

    @Override // p333Pi.InterfaceC4668a
    /* JADX INFO: renamed from: u0 */
    public final InterfaceC4668a mo6920u0(AbstractC23607z abstractC23607z, ArrayList arrayList, AbstractC23607z abstractC23607z2, Pair pair) {
        AbstractC23607z abstractC23607z3;
        C1996U c1996u;
        C1997V c1997v;
        InterfaceC1124U interfaceC1124UMo1846a = mo1846a() == this ? null : mo1846a();
        C4673f c4673f = new C4673f(mo1223d(), getAnnotations(), mo1231p(), getVisibility(), this.f6561f, getName(), mo1225h(), interfaceC1124UMo1846a, getKind(), this.f15689c0, pair);
        C1996U c1996u2 = this.f6500Y;
        if (c1996u2 != null) {
            C1996U c1996u3 = new C1996U(c4673f, c1996u2.getAnnotations(), c1996u2.mo1231p(), c1996u2.getVisibility(), c1996u2.f6483e, c1996u2.f6484f, c1996u2.f6487j, getKind(), interfaceC1124UMo1846a == null ? null : interfaceC1124UMo1846a.getGetter(), c1996u2.mo1225h());
            c1996u3.f6490x = c1996u2.f6490x;
            abstractC23607z3 = abstractC23607z2;
            c1996u3.f6521y = abstractC23607z3;
            c1996u = c1996u3;
        } else {
            abstractC23607z3 = abstractC23607z2;
            c1996u = null;
        }
        C1997V c1997v2 = this.f6501Z;
        if (c1997v2 != null) {
            c1997v = new C1997V(c4673f, c1997v2.getAnnotations(), c1997v2.mo1231p(), c1997v2.getVisibility(), c1997v2.f6483e, c1997v2.f6484f, c1997v2.f6487j, getKind(), interfaceC1124UMo1846a == null ? null : interfaceC1124UMo1846a.mo1848e(), c1997v2.mo1225h());
            c1997v.f6490x = c1997v.f6490x;
            InterfaceC1157n0 interfaceC1157n0 = c1997v2.mo1855g().get(0);
            if (interfaceC1157n0 == null) {
                C1997V.m3308I0(6);
                throw null;
            }
            c1997v.f6523y = interfaceC1157n0;
        } else {
            c1997v = null;
        }
        c4673f.m3300Q0(c1996u, c1997v, this.f6502a0, this.f6503b0);
        InterfaceC21222a<InterfaceC23367j<AbstractC19227g<?>>> interfaceC21222a = this.f6563h;
        if (interfaceC21222a != null) {
            c4673f.m3336M0(this.f6562g, interfaceC21222a);
        }
        c4673f.mo1859C0(mo1857k());
        c4673f.m3302S0(abstractC23607z3, getTypeParameters(), this.f6497V, abstractC23607z != null ? C18788g.m24921h(this, abstractC23607z, InterfaceC1441g.a.f4468a) : null, C10085x.f36819a);
        return c4673f;
    }

    @Override // p168Hi.C1995T
    /* JADX INFO: renamed from: R0 */
    public final void mo3301R0(AbstractC23607z abstractC23607z) {
    }
}
