package p659gj;

import dj.C18167f;
import dj.C18168g;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p040Bi.C0428s;
import p106Ei.AbstractC1164r;
import p106Ei.C1162q;
import p106Ei.EnumC1106B;
import p106Ei.EnumC1140f;
import p106Ei.InterfaceC1108D;
import p106Ei.InterfaceC1124U;
import p106Ei.InterfaceC1130a;
import p106Ei.InterfaceC1132b;
import p106Ei.InterfaceC1133b0;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1150k;
import p106Ei.InterfaceC1168v;
import p127Fi.InterfaceC1441g;
import p149Gj.C1723n;
import p168Hi.AbstractC2008d;
import p168Hi.C1995T;
import p168Hi.C1996U;
import p168Hi.C1997V;
import p168Hi.C1998W;
import p168Hi.C1999X;
import p168Hi.C2011e0;
import p168Hi.C2023o;
import p738kj.C19955d;
import p804oj.C21246b;
import p804oj.C21247c;
import p903uj.AbstractC23547H;
import p903uj.AbstractC23607z;
import p903uj.C23542C;
import p903uj.C23561W;
import p903uj.C23576f0;
import p903uj.EnumC23596p0;
import p903uj.InterfaceC23563Y;

/* JADX INFO: renamed from: gj.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18788g {

    /* JADX INFO: renamed from: gj.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends C2023o {
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m24914a(int i10) {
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

    /* JADX INFO: renamed from: b */
    public static C1998W m24915b(InterfaceC1130a interfaceC1130a, AbstractC23607z abstractC23607z, C18167f c18167f, InterfaceC1441g interfaceC1441g, int i10) {
        if (interfaceC1441g == null) {
            m24914a(33);
            throw null;
        }
        if (abstractC23607z == null) {
            return null;
        }
        C21246b c21246b = new C21246b(interfaceC1130a, abstractC23607z, c18167f, null);
        C1723n c1723n = C18168g.f58416a;
        return new C1998W(interfaceC1130a, c21246b, interfaceC1441g, C18167f.m24182o(C18168g.f58417b + '_' + i10));
    }

    /* JADX INFO: renamed from: c */
    public static C1996U m24916c(InterfaceC1124U interfaceC1124U, InterfaceC1441g interfaceC1441g) {
        return m24922i(interfaceC1124U, interfaceC1441g, true, interfaceC1124U.mo1225h());
    }

    /* JADX INFO: renamed from: d */
    public static C1997V m24917d(InterfaceC1124U interfaceC1124U, InterfaceC1441g interfaceC1441g) {
        InterfaceC1441g.a.C25963a c25963a = InterfaceC1441g.a.f4468a;
        InterfaceC1133b0 interfaceC1133b0Mo1225h = interfaceC1124U.mo1225h();
        if (interfaceC1133b0Mo1225h != null) {
            return m24923j(interfaceC1124U, interfaceC1441g, c25963a, true, interfaceC1124U.getVisibility(), interfaceC1133b0Mo1225h);
        }
        m24914a(6);
        throw null;
    }

    /* JADX INFO: renamed from: e */
    public static C1995T m24918e(AbstractC2008d abstractC2008d) {
        if (abstractC2008d == null) {
            m24914a(26);
            throw null;
        }
        InterfaceC1108D interfaceC1108DM24928d = C18789h.m24928d(abstractC2008d);
        C19981l.m26525g(interfaceC1108DM24928d, "<this>");
        InterfaceC18800s interfaceC18800s = (InterfaceC18800s) interfaceC1108DM24928d.mo1815i0(C18801t.f60451a);
        if (interfaceC18800s == null) {
            interfaceC18800s = C18784c.f60428a;
        }
        InterfaceC1138e interfaceC1138eMo24909a = interfaceC18800s.mo24909a(interfaceC1108DM24928d);
        if (interfaceC1138eMo24909a == null) {
            return null;
        }
        InterfaceC1441g.a.C25963a c25963a = InterfaceC1441g.a.f4468a;
        EnumC1106B enumC1106B = EnumC1106B.FINAL;
        C1162q.h hVar = C1162q.f3464e;
        C18167f c18167f = C0428s.f1466b;
        InterfaceC1132b.a aVar = InterfaceC1132b.a.SYNTHESIZED;
        C1995T c1995tM3297O0 = C1995T.m3297O0(abstractC2008d, enumC1106B, hVar, false, c18167f, aVar, abstractC2008d.mo1225h());
        C1996U c1996u = new C1996U(c1995tM3297O0, c25963a, enumC1106B, hVar, false, false, false, aVar, null, abstractC2008d.mo1225h());
        c1995tM3297O0.m3300Q0(c1996u, null, null, null);
        C23561W.f78775b.getClass();
        C23561W attributes = C23561W.f78776c;
        InterfaceC23563Y constructor = interfaceC1138eMo24909a.mo1227i();
        List arguments = Collections.singletonList(new C23576f0(abstractC2008d.mo1865m()));
        C19981l.m26525g(attributes, "attributes");
        C19981l.m26525g(constructor, "constructor");
        C19981l.m26525g(arguments, "arguments");
        AbstractC23547H abstractC23547HM29870c = C23542C.m29870c(attributes, constructor, arguments, false, null);
        List list = Collections.EMPTY_LIST;
        c1995tM3297O0.m3302S0(abstractC23547HM29870c, list, null, null, list);
        c1996u.m3307P0(c1995tM3297O0.getReturnType());
        return c1995tM3297O0;
    }

    /* JADX INFO: renamed from: f */
    public static C1999X m24919f(AbstractC2008d abstractC2008d) {
        if (abstractC2008d == null) {
            m24914a(24);
            throw null;
        }
        InterfaceC1441g.a.C25963a c25963a = InterfaceC1441g.a.f4468a;
        C1999X c1999xM3313X0 = C1999X.m3313X0(abstractC2008d, C0428s.f1467c, InterfaceC1132b.a.SYNTHESIZED, abstractC2008d.mo1225h());
        C2011e0 c2011e0 = new C2011e0(c1999xM3313X0, null, 0, c25963a, C18167f.m24182o("value"), C19955d.m26451e(abstractC2008d).m788v(), false, false, false, null, abstractC2008d.mo1225h());
        List list = Collections.EMPTY_LIST;
        return c1999xM3313X0.mo3278Q0(null, null, list, list, Collections.singletonList(c2011e0), abstractC2008d.mo1865m(), EnumC1106B.FINAL, C1162q.f3464e);
    }

    /* JADX INFO: renamed from: g */
    public static C1999X m24920g(AbstractC2008d abstractC2008d) {
        if (abstractC2008d == null) {
            m24914a(22);
            throw null;
        }
        C1999X c1999xM3313X0 = C1999X.m3313X0(abstractC2008d, C0428s.f1465a, InterfaceC1132b.a.SYNTHESIZED, abstractC2008d.mo1225h());
        List list = Collections.EMPTY_LIST;
        return c1999xM3313X0.mo3278Q0(null, null, list, list, list, C19955d.m26451e(abstractC2008d).m777i(EnumC23596p0.INVARIANT, abstractC2008d.mo1865m()), EnumC1106B.FINAL, C1162q.f3464e);
    }

    /* JADX INFO: renamed from: h */
    public static C1998W m24921h(InterfaceC1130a interfaceC1130a, AbstractC23607z abstractC23607z, InterfaceC1441g interfaceC1441g) {
        if (abstractC23607z == null) {
            return null;
        }
        return new C1998W(interfaceC1130a, new C21247c(interfaceC1130a, abstractC23607z, null), interfaceC1441g);
    }

    /* JADX INFO: renamed from: i */
    public static C1996U m24922i(InterfaceC1124U interfaceC1124U, InterfaceC1441g interfaceC1441g, boolean z10, InterfaceC1133b0 interfaceC1133b0) {
        if (interfaceC1441g == null) {
            m24914a(18);
            throw null;
        }
        if (interfaceC1133b0 != null) {
            return new C1996U(interfaceC1124U, interfaceC1441g, interfaceC1124U.mo1231p(), interfaceC1124U.getVisibility(), z10, false, false, InterfaceC1132b.a.DECLARATION, null, interfaceC1133b0);
        }
        m24914a(19);
        throw null;
    }

    /* JADX INFO: renamed from: j */
    public static C1997V m24923j(InterfaceC1124U interfaceC1124U, InterfaceC1441g interfaceC1441g, InterfaceC1441g interfaceC1441g2, boolean z10, AbstractC1164r abstractC1164r, InterfaceC1133b0 interfaceC1133b0) {
        if (interfaceC1441g == null) {
            m24914a(8);
            throw null;
        }
        if (interfaceC1441g2 == null) {
            m24914a(9);
            throw null;
        }
        if (abstractC1164r == null) {
            m24914a(10);
            throw null;
        }
        if (interfaceC1133b0 == null) {
            m24914a(11);
            throw null;
        }
        C1997V c1997v = new C1997V(interfaceC1124U, interfaceC1441g, interfaceC1124U.mo1231p(), abstractC1164r, z10, false, false, InterfaceC1132b.a.DECLARATION, null, interfaceC1133b0);
        c1997v.f6523y = C1997V.m3309O0(c1997v, interfaceC1124U.getType(), interfaceC1441g2);
        return c1997v;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m24924k(InterfaceC1168v interfaceC1168v) {
        if (interfaceC1168v.getKind() != InterfaceC1132b.a.SYNTHESIZED) {
            return false;
        }
        InterfaceC1150k interfaceC1150kMo1223d = interfaceC1168v.mo1223d();
        int i10 = C18789h.f60434a;
        return C18789h.m24938n(interfaceC1150kMo1223d, EnumC1140f.ENUM_CLASS);
    }
}
