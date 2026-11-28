package p377S;

import kotlin.jvm.internal.C19981l;
import p032Ba.C0306b0;
import p294O0.C4276e;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4294h;
import p731k8.C19859z1;
import p808p1.C21390G0;

/* JADX INFO: renamed from: S.f1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5589f1 {

    /* JADX INFO: renamed from: a */
    public static final C5536I f18998a;

    /* JADX INFO: renamed from: b */
    public static final C5536I f18999b;

    /* JADX INFO: renamed from: c */
    public static final C5536I f19000c;

    /* JADX INFO: renamed from: d */
    public static final C5532G1 f19001d;

    /* JADX INFO: renamed from: e */
    public static final C5532G1 f19002e;

    /* JADX INFO: renamed from: f */
    public static final C5532G1 f19003f;

    /* JADX INFO: renamed from: g */
    public static final C5532G1 f19004g;

    /* JADX INFO: renamed from: h */
    public static final C5532G1 f19005h;

    /* JADX INFO: renamed from: i */
    public static final C5532G1 f19006i;

    static {
        EnumC5530G enumC5530G = EnumC5530G.Horizontal;
        f18998a = new C5536I(enumC5530G, 1.0f);
        EnumC5530G enumC5530G2 = EnumC5530G.Vertical;
        f18999b = new C5536I(enumC5530G2, 1.0f);
        EnumC5530G enumC5530G3 = EnumC5530G.Both;
        f19000c = new C5536I(enumC5530G3, 1.0f);
        C4276e.a aVar = InterfaceC4274c.a.f14533n;
        f19001d = new C5532G1(enumC5530G, false, new C0306b0(aVar), aVar);
        C4276e.a aVar2 = InterfaceC4274c.a.f14532m;
        f19002e = new C5532G1(enumC5530G, false, new C0306b0(aVar2), aVar2);
        C4276e.b bVar = InterfaceC4274c.a.f14530k;
        f19003f = new C5532G1(enumC5530G2, false, new C5526E1(bVar, 0), bVar);
        C4276e.b bVar2 = InterfaceC4274c.a.f14529j;
        f19004g = new C5532G1(enumC5530G2, false, new C5526E1(bVar2, 0), bVar2);
        C4276e c4276e = InterfaceC4274c.a.f14524e;
        f19005h = new C5532G1(enumC5530G3, false, new C5529F1(c4276e), c4276e);
        C4276e c4276e2 = InterfaceC4274c.a.f14520a;
        f19006i = new C5532G1(enumC5530G3, false, new C5529F1(c4276e2), c4276e2);
    }

    /* JADX INFO: renamed from: a */
    public static final InterfaceC4280i m8190a(InterfaceC4280i interfaceC4280i, float f10, float f11) {
        return interfaceC4280i.mo6436d1(new C5613n1(f10, f11));
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC4280i m8191b(InterfaceC4280i interfaceC4280i, float f10, float f11, int i10) {
        if ((i10 & 1) != 0) {
            f10 = Float.NaN;
        }
        if ((i10 & 2) != 0) {
            f11 = Float.NaN;
        }
        return m8190a(interfaceC4280i, f10, f11);
    }

    /* JADX INFO: renamed from: c */
    public static final InterfaceC4280i m8192c(InterfaceC4280i interfaceC4280i, float f10) {
        return interfaceC4280i.mo6436d1(f10 == 1.0f ? f18999b : new C5536I(EnumC5530G.Vertical, f10));
    }

    /* JADX INFO: renamed from: d */
    public static final InterfaceC4280i m8193d(InterfaceC4280i interfaceC4280i, float f10) {
        return interfaceC4280i.mo6436d1(f10 == 1.0f ? f19000c : new C5536I(EnumC5530G.Both, f10));
    }

    /* JADX INFO: renamed from: e */
    public static final InterfaceC4280i m8194e(InterfaceC4280i interfaceC4280i, float f10) {
        return interfaceC4280i.mo6436d1(f10 == 1.0f ? f18998a : new C5536I(EnumC5530G.Horizontal, f10));
    }

    /* JADX INFO: renamed from: f */
    public static final InterfaceC4280i m8195f(InterfaceC4280i interfaceC4280i, float f10) {
        return interfaceC4280i.mo6436d1(new C5586e1(0.0f, f10, 0.0f, f10, true, C21390G0.f69483a, 5));
    }

    /* JADX INFO: renamed from: g */
    public static final InterfaceC4280i m8196g(InterfaceC4280i interfaceC4280i, float f10, float f11) {
        return interfaceC4280i.mo6436d1(new C5586e1(0.0f, f10, 0.0f, f11, true, C21390G0.f69483a, 5));
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ InterfaceC4280i m8197h(InterfaceC4280i interfaceC4280i, float f10, float f11, int i10) {
        if ((i10 & 1) != 0) {
            f10 = Float.NaN;
        }
        if ((i10 & 2) != 0) {
            f11 = Float.NaN;
        }
        return m8196g(interfaceC4280i, f10, f11);
    }

    /* JADX INFO: renamed from: i */
    public static final InterfaceC4280i m8198i(InterfaceC4280i interfaceC4280i, float f10) {
        return interfaceC4280i.mo6436d1(new C5586e1(0.0f, f10, 0.0f, f10, false, C21390G0.f69483a, 5));
    }

    /* JADX INFO: renamed from: j */
    public static InterfaceC4280i m8199j() {
        return new C5586e1(0.0f, C19859z1.f64196e, 0.0f, Float.NaN, false, C21390G0.f69483a, 5);
    }

    /* JADX INFO: renamed from: k */
    public static final InterfaceC4280i m8200k(InterfaceC4280i interfaceC4280i, float f10) {
        return interfaceC4280i.mo6436d1(new C5586e1(f10, f10, f10, f10, false, C21390G0.f69483a));
    }

    /* JADX INFO: renamed from: l */
    public static final InterfaceC4280i m8201l(InterfaceC4280i interfaceC4280i, float f10, float f11) {
        return interfaceC4280i.mo6436d1(new C5586e1(f10, f11, f10, f11, false, C21390G0.f69483a));
    }

    /* JADX INFO: renamed from: m */
    public static InterfaceC4280i m8202m(InterfaceC4280i interfaceC4280i, float f10, float f11, float f12, float f13, int i10) {
        return interfaceC4280i.mo6436d1(new C5586e1(f10, (i10 & 2) != 0 ? Float.NaN : f11, (i10 & 4) != 0 ? Float.NaN : f12, (i10 & 8) != 0 ? Float.NaN : f13, false, C21390G0.f69483a));
    }

    /* JADX INFO: renamed from: n */
    public static final InterfaceC4280i m8203n(InterfaceC4280i interfaceC4280i, float f10) {
        return interfaceC4280i.mo6436d1(new C5586e1(f10, f10, f10, f10, true, C21390G0.f69483a));
    }

    /* JADX INFO: renamed from: o */
    public static final InterfaceC4280i m8204o(long j10, InterfaceC4280i interfaceC4280i) {
        return m8205p(interfaceC4280i, C4294h.m6477c(j10), C4294h.m6476b(j10));
    }

    /* JADX INFO: renamed from: p */
    public static final InterfaceC4280i m8205p(InterfaceC4280i interfaceC4280i, float f10, float f11) {
        return interfaceC4280i.mo6436d1(new C5586e1(f10, f11, f10, f11, true, C21390G0.f69483a));
    }

    /* JADX INFO: renamed from: q */
    public static final InterfaceC4280i m8206q(InterfaceC4280i interfaceC4280i, float f10, float f11, float f12, float f13) {
        return interfaceC4280i.mo6436d1(new C5586e1(f10, f11, f12, f13, true, C21390G0.f69483a));
    }

    /* JADX INFO: renamed from: r */
    public static /* synthetic */ InterfaceC4280i m8207r(InterfaceC4280i interfaceC4280i, float f10, float f11, float f12, int i10) {
        if ((i10 & 2) != 0) {
            f11 = Float.NaN;
        }
        if ((i10 & 4) != 0) {
            f12 = Float.NaN;
        }
        return m8206q(interfaceC4280i, f10, f11, f12, Float.NaN);
    }

    /* JADX INFO: renamed from: s */
    public static final InterfaceC4280i m8208s(InterfaceC4280i interfaceC4280i, float f10) {
        return interfaceC4280i.mo6436d1(new C5586e1(f10, 0.0f, f10, 0.0f, true, C21390G0.f69483a, 10));
    }

    /* JADX INFO: renamed from: t */
    public static InterfaceC4280i m8209t(InterfaceC4280i interfaceC4280i, float f10, float f11, int i10) {
        return interfaceC4280i.mo6436d1(new C5586e1((i10 & 1) != 0 ? Float.NaN : f10, 0.0f, (i10 & 2) != 0 ? Float.NaN : f11, 0.0f, true, C21390G0.f69483a, 10));
    }

    /* JADX INFO: renamed from: u */
    public static final InterfaceC4280i m8210u(InterfaceC4280i interfaceC4280i, InterfaceC4274c.c cVar, boolean z10) {
        C5532G1 c5532g1;
        if (!C19981l.m26521c(cVar, InterfaceC4274c.a.f14530k) || z10) {
            c5532g1 = (!C19981l.m26521c(cVar, InterfaceC4274c.a.f14529j) || z10) ? new C5532G1(EnumC5530G.Vertical, z10, new C5526E1(cVar, 0), cVar) : f19004g;
        } else {
            c5532g1 = f19003f;
        }
        return interfaceC4280i.mo6436d1(c5532g1);
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ InterfaceC4280i m8211v(InterfaceC4280i interfaceC4280i, C4276e.b bVar, int i10) {
        if ((i10 & 1) != 0) {
            bVar = InterfaceC4274c.a.f14530k;
        }
        return m8210u(interfaceC4280i, bVar, false);
    }

    /* JADX INFO: renamed from: w */
    public static InterfaceC4280i m8212w(InterfaceC4280i interfaceC4280i, C4276e c4276e, int i10) {
        C5532G1 c5532g1;
        int i11 = i10 & 1;
        C4276e c4276e2 = InterfaceC4274c.a.f14524e;
        if (i11 != 0) {
            c4276e = c4276e2;
        }
        boolean z10 = (i10 & 2) == 0;
        if (!c4276e.equals(c4276e2) || z10) {
            c5532g1 = (!c4276e.equals(InterfaceC4274c.a.f14520a) || z10) ? new C5532G1(EnumC5530G.Both, z10, new C5529F1(c4276e), c4276e) : f19006i;
        } else {
            c5532g1 = f19005h;
        }
        return interfaceC4280i.mo6436d1(c5532g1);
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
    /* JADX INFO: renamed from: x */
    public static InterfaceC4280i m8213x(InterfaceC4280i interfaceC4280i, int i10) {
        C5532G1 c5532g1;
        C4276e.a aVar = InterfaceC4274c.a.f14533n;
        if (aVar.equals(aVar)) {
            c5532g1 = f19001d;
        } else {
            c5532g1 = aVar.equals(InterfaceC4274c.a.f14532m) ? f19002e : new C5532G1(EnumC5530G.Horizontal, false, new C0306b0(aVar), aVar);
        }
        return interfaceC4280i.mo6436d1(c5532g1);
    }
}
