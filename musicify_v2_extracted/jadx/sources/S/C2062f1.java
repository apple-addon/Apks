package S;

import p221k8.C5246z1;

/* JADX INFO: renamed from: S.f1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2062f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final I f18757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final I f18758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final I f18759c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final G1 f18760d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final G1 f18761e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final G1 f18762f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final G1 f18763g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final G1 f18764h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final G1 f18765i;

    static {
        G g10 = G.Horizontal;
        f18757a = new I(g10, 1.0f);
        G g11 = G.Vertical;
        f18758b = new I(g11, 1.0f);
        G g12 = G.Both;
        f18759c = new I(g12, 1.0f);
        O0.e.a aVar = O0.c.a.f14351n;
        f18760d = new G1(g10, false, new Ba.b0(aVar), aVar);
        O0.e.a aVar2 = O0.c.a.f14350m;
        f18761e = new G1(g10, false, new Ba.b0(aVar2), aVar2);
        O0.e.b bVar = O0.c.a.f14349k;
        f18762f = new G1(g11, false, new E1(bVar, 0), bVar);
        O0.e.b bVar2 = O0.c.a.f14348j;
        f18763g = new G1(g11, false, new E1(bVar2, 0), bVar2);
        O0.e eVar = O0.c.a.f14343e;
        f18764h = new G1(g12, false, new F1(eVar), eVar);
        O0.e eVar2 = O0.c.a.f14339a;
        f18765i = new G1(g12, false, new F1(eVar2), eVar2);
    }

    public static final O0.i a(O0.i iVar, float f10, float f11) {
        return iVar.d1(new n1(f10, f11));
    }

    public static /* synthetic */ O0.i b(O0.i iVar, float f10, float f11, int i10) {
        if ((i10 & 1) != 0) {
            f10 = Float.NaN;
        }
        if ((i10 & 2) != 0) {
            f11 = Float.NaN;
        }
        return a(iVar, f10, f11);
    }

    public static final O0.i c(O0.i iVar, float f10) {
        return iVar.d1(f10 == 1.0f ? f18758b : new I(G.Vertical, f10));
    }

    public static final O0.i d(O0.i iVar, float f10) {
        return iVar.d1(f10 == 1.0f ? f18759c : new I(G.Both, f10));
    }

    public static final O0.i e(O0.i iVar, float f10) {
        return iVar.d1(f10 == 1.0f ? f18757a : new I(G.Horizontal, f10));
    }

    public static final O0.i f(O0.i iVar, float f10) {
        return iVar.d1(new C2059e1(0.0f, f10, 0.0f, f10, true, p312p1.G0.f67799a, 5));
    }

    public static final O0.i g(O0.i iVar, float f10, float f11) {
        return iVar.d1(new C2059e1(0.0f, f10, 0.0f, f11, true, p312p1.G0.f67799a, 5));
    }

    public static /* synthetic */ O0.i h(O0.i iVar, float f10, float f11, int i10) {
        if ((i10 & 1) != 0) {
            f10 = Float.NaN;
        }
        if ((i10 & 2) != 0) {
            f11 = Float.NaN;
        }
        return g(iVar, f10, f11);
    }

    public static final O0.i i(O0.i iVar, float f10) {
        return iVar.d1(new C2059e1(0.0f, f10, 0.0f, f10, false, p312p1.G0.f67799a, 5));
    }

    public static O0.i j() {
        return new C2059e1(0.0f, C5246z1.f62581e, 0.0f, Float.NaN, false, p312p1.G0.f67799a, 5);
    }

    public static final O0.i k(O0.i iVar, float f10) {
        return iVar.d1(new C2059e1(f10, f10, f10, f10, false, p312p1.G0.f67799a));
    }

    public static final O0.i l(O0.i iVar, float f10, float f11) {
        return iVar.d1(new C2059e1(f10, f11, f10, f11, false, p312p1.G0.f67799a));
    }

    public static O0.i m(O0.i iVar, float f10, float f11, float f12, float f13, int i10) {
        return iVar.d1(new C2059e1(f10, (i10 & 2) != 0 ? Float.NaN : f11, (i10 & 4) != 0 ? Float.NaN : f12, (i10 & 8) != 0 ? Float.NaN : f13, false, p312p1.G0.f67799a));
    }

    public static final O0.i n(O0.i iVar, float f10) {
        return iVar.d1(new C2059e1(f10, f10, f10, f10, true, p312p1.G0.f67799a));
    }

    public static final O0.i o(long j10, O0.i iVar) {
        return p(iVar, O1.h.c(j10), O1.h.b(j10));
    }

    public static final O0.i p(O0.i iVar, float f10, float f11) {
        return iVar.d1(new C2059e1(f10, f11, f10, f11, true, p312p1.G0.f67799a));
    }

    public static final O0.i q(O0.i iVar, float f10, float f11, float f12, float f13) {
        return iVar.d1(new C2059e1(f10, f11, f12, f13, true, p312p1.G0.f67799a));
    }

    public static /* synthetic */ O0.i r(O0.i iVar, float f10, float f11, float f12, int i10) {
        if ((i10 & 2) != 0) {
            f11 = Float.NaN;
        }
        if ((i10 & 4) != 0) {
            f12 = Float.NaN;
        }
        return q(iVar, f10, f11, f12, Float.NaN);
    }

    public static final O0.i s(O0.i iVar, float f10) {
        return iVar.d1(new C2059e1(f10, 0.0f, f10, 0.0f, true, p312p1.G0.f67799a, 10));
    }

    public static O0.i t(O0.i iVar, float f10, float f11, int i10) {
        return iVar.d1(new C2059e1((i10 & 1) != 0 ? Float.NaN : f10, 0.0f, (i10 & 2) != 0 ? Float.NaN : f11, 0.0f, true, p312p1.G0.f67799a, 10));
    }

    public static final O0.i u(O0.i iVar, O0.c.InterfaceC0144c interfaceC0144c, boolean z10) {
        G1 g10;
        if (!kotlin.jvm.internal.l.c(interfaceC0144c, O0.c.a.f14349k) || z10) {
            g10 = (!kotlin.jvm.internal.l.c(interfaceC0144c, O0.c.a.f14348j) || z10) ? new G1(G.Vertical, z10, new E1(interfaceC0144c, 0), interfaceC0144c) : f18763g;
        } else {
            g10 = f18762f;
        }
        return iVar.d1(g10);
    }

    public static /* synthetic */ O0.i v(O0.i iVar, O0.e.b bVar, int i10) {
        if ((i10 & 1) != 0) {
            bVar = O0.c.a.f14349k;
        }
        return u(iVar, bVar, false);
    }

    public static O0.i w(O0.i iVar, O0.e eVar, int i10) {
        G1 g10;
        int i11 = i10 & 1;
        O0.e eVar2 = O0.c.a.f14343e;
        if (i11 != 0) {
            eVar = eVar2;
        }
        boolean z10 = (i10 & 2) == 0;
        if (!eVar.equals(eVar2) || z10) {
            g10 = (!eVar.equals(O0.c.a.f14339a) || z10) ? new G1(G.Both, z10, new F1(eVar), eVar) : f18765i;
        } else {
            g10 = f18764h;
        }
        return iVar.d1(g10);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static O0.i x(O0.i iVar, int i10) {
        G1 g10;
        O0.e.a aVar = O0.c.a.f14351n;
        if (aVar.equals(aVar)) {
            g10 = f18760d;
        } else {
            g10 = aVar.equals(O0.c.a.f14350m) ? f18761e : new G1(G.Horizontal, false, new Ba.b0(aVar), aVar);
        }
        return iVar.d1(g10);
    }
}
