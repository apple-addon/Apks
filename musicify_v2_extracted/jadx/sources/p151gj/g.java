package p151gj;

import Bi.s;
import Ei.B;
import Ei.C1084q;
import Ei.D;
import Ei.EnumC1073f;
import Ei.InterfaceC1068a;
import Ei.InterfaceC1069b;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1078k;
import Ei.InterfaceC1088v;
import Ei.b0;
import Ei.r;
import Gj.n;
import Hi.AbstractC1205d;
import Hi.C1216o;
import Hi.T;
import Hi.U;
import Hi.V;
import Hi.W;
import Hi.X;
import Hi.e0;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.l;
import p087dj.f;
import p232kj.d;
import p309oj.b;
import p309oj.c;
import p426uj.AbstractC6333z;
import p426uj.C;
import p426uj.H;
import p426uj.Y;
import p426uj.f0;
import p426uj.p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends C1216o {
    }

    public static /* synthetic */ void a(int i10) {
        String str = (i10 == 12 || i10 == 23 || i10 == 25) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 12 || i10 == 23 || i10 == 25) ? 2 : 3];
        switch (i10) {
            case 1:
            case 4:
            case 8:
            case 14:
            case 16:
            case 18:
            case 31:
            case 33:
            case 35:
                objArr[0] = "annotations";
                break;
            case 2:
            case 5:
            case 9:
                objArr[0] = "parameterAnnotations";
                break;
            case 3:
            case 7:
            case 13:
            case 15:
            case 17:
            default:
                objArr[0] = "propertyDescriptor";
                break;
            case 6:
            case 11:
            case 19:
                objArr[0] = "sourceElement";
                break;
            case 10:
                objArr[0] = "visibility";
                break;
            case 12:
            case 23:
            case 25:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
                break;
            case 20:
                objArr[0] = "containingClass";
                break;
            case 21:
                objArr[0] = "source";
                break;
            case 22:
            case 24:
            case 26:
                objArr[0] = "enumClass";
                break;
            case 27:
            case 28:
            case 29:
                objArr[0] = "descriptor";
                break;
            case 30:
            case 32:
            case 34:
                objArr[0] = "owner";
                break;
        }
        if (i10 == 12) {
            objArr[1] = "createSetter";
        } else if (i10 == 23) {
            objArr[1] = "createEnumValuesMethod";
        } else if (i10 != 25) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
        } else {
            objArr[1] = "createEnumValueOfMethod";
        }
        switch (i10) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[2] = "createSetter";
                break;
            case 12:
            case 23:
            case 25:
                break;
            case 13:
            case 14:
                objArr[2] = "createDefaultGetter";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[2] = "createGetter";
                break;
            case 20:
            case 21:
                objArr[2] = "createPrimaryConstructorForObject";
                break;
            case 22:
                objArr[2] = "createEnumValuesMethod";
                break;
            case 24:
                objArr[2] = "createEnumValueOfMethod";
                break;
            case 26:
                objArr[2] = "createEnumEntriesProperty";
                break;
            case 27:
                objArr[2] = "isEnumValuesMethod";
                break;
            case 28:
                objArr[2] = "isEnumValueOfMethod";
                break;
            case 29:
                objArr[2] = "isEnumSpecialMethod";
                break;
            case 30:
            case 31:
                objArr[2] = "createExtensionReceiverParameterForCallable";
                break;
            case 32:
            case 33:
                objArr[2] = "createContextReceiverParameterForCallable";
                break;
            case 34:
            case 35:
                objArr[2] = "createContextReceiverParameterForClass";
                break;
            default:
                objArr[2] = "createDefaultSetter";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 12 && i10 != 23 && i10 != 25) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static W b(InterfaceC1068a interfaceC1068a, AbstractC6333z abstractC6333z, f fVar, Fi.g gVar, int i10) {
        if (gVar == null) {
            a(33);
            throw null;
        }
        if (abstractC6333z == null) {
            return null;
        }
        b bVar = new b(interfaceC1068a, abstractC6333z, fVar, null);
        n nVar = p087dj.g.f56907a;
        return new W(interfaceC1068a, bVar, gVar, f.o(p087dj.g.f56908b + '_' + i10));
    }

    public static U c(Ei.U u9, Fi.g gVar) {
        return i(u9, gVar, true, u9.h());
    }

    public static V d(Ei.U u9, Fi.g gVar) {
        Fi.g.a.C0051a c0051a = Fi.g.a.f4448a;
        b0 b0VarH = u9.h();
        if (b0VarH != null) {
            return j(u9, gVar, c0051a, true, u9.getVisibility(), b0VarH);
        }
        a(6);
        throw null;
    }

    public static T e(AbstractC1205d abstractC1205d) {
        if (abstractC1205d == null) {
            a(26);
            throw null;
        }
        D d10 = h.d(abstractC1205d);
        l.g(d10, "<this>");
        s sVar = (s) d10.i0(t.f58891a);
        if (sVar == null) {
            sVar = c.f58868a;
        }
        InterfaceC1072e interfaceC1072eA = sVar.a(d10);
        if (interfaceC1072eA == null) {
            return null;
        }
        Fi.g.a.C0051a c0051a = Fi.g.a.f4448a;
        B b10 = B.FINAL;
        C1084q.h hVar = C1084q.f3456e;
        f fVar = s.f1478b;
        InterfaceC1069b.a aVar = InterfaceC1069b.a.SYNTHESIZED;
        T tO0 = T.O0(abstractC1205d, b10, hVar, false, fVar, aVar, abstractC1205d.h());
        U u9 = new U(tO0, c0051a, b10, hVar, false, false, false, aVar, null, abstractC1205d.h());
        tO0.Q0(u9, null, null, null);
        p426uj.W.f77019b.getClass();
        p426uj.W attributes = p426uj.W.f77020c;
        Y constructor = interfaceC1072eA.i();
        List arguments = Collections.singletonList(new f0(abstractC1205d.m()));
        l.g(attributes, "attributes");
        l.g(constructor, "constructor");
        l.g(arguments, "arguments");
        H hC = C.c(attributes, constructor, arguments, false, null);
        List list = Collections.EMPTY_LIST;
        tO0.S0(hC, list, null, null, list);
        u9.P0(tO0.getReturnType());
        return tO0;
    }

    public static X f(AbstractC1205d abstractC1205d) {
        if (abstractC1205d == null) {
            a(24);
            throw null;
        }
        Fi.g.a.C0051a c0051a = Fi.g.a.f4448a;
        X xX0 = X.X0(abstractC1205d, s.f1479c, InterfaceC1069b.a.SYNTHESIZED, abstractC1205d.h());
        e0 e0Var = new e0(xX0, null, 0, c0051a, f.o("value"), d.e(abstractC1205d).v(), false, false, false, null, abstractC1205d.h());
        List list = Collections.EMPTY_LIST;
        return xX0.Q0(null, null, list, list, Collections.singletonList(e0Var), abstractC1205d.m(), B.FINAL, C1084q.f3456e);
    }

    public static X g(AbstractC1205d abstractC1205d) {
        if (abstractC1205d == null) {
            a(22);
            throw null;
        }
        X xX0 = X.X0(abstractC1205d, s.f1477a, InterfaceC1069b.a.SYNTHESIZED, abstractC1205d.h());
        List list = Collections.EMPTY_LIST;
        return xX0.Q0(null, null, list, list, list, d.e(abstractC1205d).i(p0.INVARIANT, abstractC1205d.m()), B.FINAL, C1084q.f3456e);
    }

    public static W h(InterfaceC1068a interfaceC1068a, AbstractC6333z abstractC6333z, Fi.g gVar) {
        if (abstractC6333z == null) {
            return null;
        }
        return new W(interfaceC1068a, new c(interfaceC1068a, abstractC6333z, null), gVar);
    }

    public static U i(Ei.U u9, Fi.g gVar, boolean z10, b0 b0Var) {
        if (gVar == null) {
            a(18);
            throw null;
        }
        if (b0Var != null) {
            return new U(u9, gVar, u9.p(), u9.getVisibility(), z10, false, false, InterfaceC1069b.a.DECLARATION, null, b0Var);
        }
        a(19);
        throw null;
    }

    public static V j(Ei.U u9, Fi.g gVar, Fi.g gVar2, boolean z10, r rVar, b0 b0Var) {
        if (gVar == null) {
            a(8);
            throw null;
        }
        if (gVar2 == null) {
            a(9);
            throw null;
        }
        if (rVar == null) {
            a(10);
            throw null;
        }
        if (b0Var == null) {
            a(11);
            throw null;
        }
        V v9 = new V(u9, gVar, u9.p(), rVar, z10, false, false, InterfaceC1069b.a.DECLARATION, null, b0Var);
        v9.f6462y = V.O0(v9, u9.getType(), gVar2);
        return v9;
    }

    public static boolean k(InterfaceC1088v interfaceC1088v) {
        if (interfaceC1088v.getKind() != InterfaceC1069b.a.SYNTHESIZED) {
            return false;
        }
        InterfaceC1078k interfaceC1078kD = interfaceC1088v.d();
        int i10 = h.f58874a;
        return h.n(interfaceC1078kD, EnumC1073f.ENUM_CLASS);
    }
}
