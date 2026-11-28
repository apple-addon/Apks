package p333Pi;

import com.google.android.gms.internal.measurement.C17167h0;
import dj.C18167f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p019Aj.AbstractC0152g;
import p019Aj.C0156k;
import p019Aj.C0167v;
import p019Aj.InterfaceC0151f;
import p106Ei.AbstractC1164r;
import p106Ei.EnumC1106B;
import p106Ei.InterfaceC1127X;
import p106Ei.InterfaceC1130a;
import p106Ei.InterfaceC1131a0;
import p106Ei.InterfaceC1132b;
import p106Ei.InterfaceC1133b0;
import p106Ei.InterfaceC1150k;
import p106Ei.InterfaceC1157n0;
import p106Ei.InterfaceC1168v;
import p127Fi.InterfaceC1441g;
import p149Gj.C1723n;
import p168Hi.AbstractC1980D;
import p168Hi.C1998W;
import p168Hi.C1999X;
import p354Qi.C4816f;
import p416Ti.InterfaceC6494a;
import p659gj.C18788g;
import p903uj.AbstractC23607z;
import p903uj.C23586k0;

/* JADX INFO: renamed from: Pi.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4672e extends C1999X implements InterfaceC4668a {

    /* JADX INFO: renamed from: i0 */
    public static final a f15685i0 = new a();

    /* JADX INFO: renamed from: j0 */
    public static final b f15686j0 = new b();

    /* JADX INFO: renamed from: g0 */
    public c f15687g0;

    /* JADX INFO: renamed from: h0 */
    public final boolean f15688h0;

    /* JADX INFO: renamed from: Pi.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements InterfaceC1130a.a<InterfaceC1157n0> {
    }

    /* JADX INFO: renamed from: Pi.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b implements InterfaceC1130a.a<Boolean> {
    }

    /* JADX INFO: renamed from: Pi.e$c */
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
    public C4672e(InterfaceC1150k interfaceC1150k, InterfaceC1131a0 interfaceC1131a0, InterfaceC1441g interfaceC1441g, C18167f c18167f, InterfaceC1132b.a aVar, InterfaceC1133b0 interfaceC1133b0, boolean z10) {
        super(interfaceC1150k, interfaceC1131a0, interfaceC1441g, c18167f, aVar, interfaceC1133b0);
        if (interfaceC1150k == null) {
            m6924I0(0);
            throw null;
        }
        if (interfaceC1441g == null) {
            m6924I0(1);
            throw null;
        }
        if (c18167f == null) {
            m6924I0(2);
            throw null;
        }
        if (aVar == null) {
            m6924I0(3);
            throw null;
        }
        if (interfaceC1133b0 == null) {
            m6924I0(4);
            throw null;
        }
        this.f15687g0 = null;
        this.f15688h0 = z10;
    }

    /* JADX INFO: renamed from: I0 */
    public static /* synthetic */ void m6924I0(int i10) {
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

    /* JADX INFO: renamed from: b1 */
    public static C4672e m6925b1(InterfaceC1150k interfaceC1150k, C4816f c4816f, C18167f c18167f, InterfaceC6494a interfaceC6494a, boolean z10) {
        if (interfaceC1150k == null) {
            m6924I0(5);
            throw null;
        }
        if (c18167f == null) {
            m6924I0(7);
            throw null;
        }
        if (interfaceC6494a != null) {
            return new C4672e(interfaceC1150k, null, c4816f, c18167f, InterfaceC1132b.a.DECLARATION, interfaceC6494a, z10);
        }
        m6924I0(8);
        throw null;
    }

    @Override // p168Hi.C1999X, p168Hi.AbstractC1980D
    /* JADX INFO: renamed from: N0 */
    public final AbstractC1980D mo1242N0(InterfaceC1132b.a aVar, InterfaceC1150k interfaceC1150k, InterfaceC1168v interfaceC1168v, InterfaceC1133b0 interfaceC1133b0, InterfaceC1441g interfaceC1441g, C18167f c18167f) {
        if (interfaceC1150k == null) {
            m6924I0(14);
            throw null;
        }
        if (aVar == null) {
            m6924I0(15);
            throw null;
        }
        if (interfaceC1441g == null) {
            m6924I0(16);
            throw null;
        }
        InterfaceC1131a0 interfaceC1131a0 = (InterfaceC1131a0) interfaceC1168v;
        if (c18167f == null) {
            c18167f = getName();
        }
        C4672e c4672e = new C4672e(interfaceC1150k, interfaceC1131a0, interfaceC1441g, c18167f, aVar, interfaceC1133b0, this.f15688h0);
        c cVar = this.f15687g0;
        c4672e.m6926c1(cVar.isStable, cVar.isSynthesized);
        return c4672e;
    }

    @Override // p168Hi.C1999X
    /* JADX INFO: renamed from: a1 */
    public final C1999X mo3317a1(C1998W c1998w, InterfaceC1127X interfaceC1127X, List list, List list2, List list3, AbstractC23607z abstractC23607z, EnumC1106B enumC1106B, AbstractC1164r abstractC1164r, Map map) {
        AbstractC0152g bVar;
        if (list == null) {
            m6924I0(9);
            throw null;
        }
        if (list2 == null) {
            m6924I0(10);
            throw null;
        }
        if (list3 == null) {
            m6924I0(11);
            throw null;
        }
        if (abstractC1164r == null) {
            m6924I0(12);
            throw null;
        }
        super.mo3317a1(c1998w, interfaceC1127X, list, list2, list3, abstractC23607z, enumC1106B, abstractC1164r, map);
        C0167v.f509a.getClass();
        for (C0156k c0156k : C0167v.f510b) {
            c0156k.getClass();
            C18167f c18167f = c0156k.f490a;
            if (c18167f == null || C19981l.m26521c(getName(), c18167f)) {
                C1723n c1723n = c0156k.f491b;
                if (c1723n != null) {
                    String strM24185e = getName().m24185e();
                    C19981l.m26524f(strM24185e, "asString(...)");
                    if (!c1723n.m2938e(strM24185e)) {
                        continue;
                    }
                }
                Collection<C18167f> collection = c0156k.f492c;
                if (collection == null || collection.contains(getName())) {
                    for (InterfaceC0151f interfaceC0151f : c0156k.f494e) {
                        if (interfaceC0151f.mo329a(this) != null) {
                            bVar = new AbstractC0152g.b(false);
                            this.f6414y = bVar.f484a;
                            return this;
                        }
                    }
                    bVar = c0156k.f493d.invoke(this) != null ? new AbstractC0152g.b(false) : AbstractC0152g.c.f486b;
                    this.f6414y = bVar.f484a;
                    return this;
                }
            }
        }
        bVar = AbstractC0152g.a.f485b;
        this.f6414y = bVar.f484a;
        return this;
    }

    /* JADX INFO: renamed from: c1 */
    public final void m6926c1(boolean z10, boolean z11) {
        c cVar;
        if (z10) {
            cVar = z11 ? c.STABLE_SYNTHESIZED : c.STABLE_DECLARED;
        } else {
            cVar = z11 ? c.NON_STABLE_SYNTHESIZED : c.NON_STABLE_DECLARED;
        }
        if (cVar == null) {
            throw new IllegalStateException("@NotNull method kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor$ParameterNamesStatus.get must not return null");
        }
        this.f15687g0 = cVar;
    }

    @Override // p168Hi.AbstractC1980D, p106Ei.InterfaceC1130a
    /* JADX INFO: renamed from: e0 */
    public final boolean mo1854e0() {
        return this.f15687g0.isSynthesized;
    }

    @Override // p333Pi.InterfaceC4668a
    /* JADX INFO: renamed from: u0 */
    public final InterfaceC4668a mo6920u0(AbstractC23607z abstractC23607z, ArrayList arrayList, AbstractC23607z abstractC23607z2, Pair pair) {
        ArrayList arrayListM21476d = C17167h0.m21476d(arrayList, mo1855g(), this);
        C1998W c1998wM24921h = abstractC23607z == null ? null : C18788g.m24921h(this, abstractC23607z, InterfaceC1441g.a.f4468a);
        AbstractC1980D.a aVarM3279R0 = m3279R0(C23586k0.f78817b);
        aVarM3279R0.f6421g = arrayListM21476d;
        aVarM3279R0.f6425k = abstractC23607z2;
        aVarM3279R0.f6423i = c1998wM24921h;
        aVarM3279R0.f6430p = true;
        aVarM3279R0.f6429o = true;
        C4672e c4672e = (C4672e) aVarM3279R0.f6438x.mo1243O0(aVarM3279R0);
        if (pair != null) {
            c4672e.m3280S0((InterfaceC1130a.a) pair.getFirst(), pair.getSecond());
        }
        if (c4672e != null) {
            return c4672e;
        }
        m6924I0(21);
        throw null;
    }
}
