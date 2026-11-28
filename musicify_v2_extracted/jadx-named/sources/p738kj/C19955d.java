package p738kj;

import bi.C10075n;
import bi.C10083v;
import dj.C18163b;
import dj.C18164c;
import dj.C18165d;
import dj.C18167f;
import java.util.Collection;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p040Bi.AbstractC0422m;
import p048C4.C0558f;
import p085Dj.C0904a;
import p106Ei.InterfaceC1108D;
import p106Ei.InterfaceC1113I;
import p106Ei.InterfaceC1123T;
import p106Ei.InterfaceC1124U;
import p106Ei.InterfaceC1132b;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1144h;
import p106Ei.InterfaceC1146i;
import p106Ei.InterfaceC1150k;
import p106Ei.InterfaceC1152l;
import p106Ei.InterfaceC1157n0;
import p127Fi.InterfaceC1436b;
import p128Fj.C1457f;
import p128Fj.C1470s;
import p128Fj.C1471t;
import p128Fj.InterfaceC1460i;
import p659gj.C18789h;
import p803oi.InterfaceC21233l;
import p918vj.AbstractC23843g;

/* JADX INFO: renamed from: kj.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19955d {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f64569a = 0;

    /* JADX INFO: renamed from: kj.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends C19980k implements InterfaceC21233l<InterfaceC1157n0, Boolean> {

        /* JADX INFO: renamed from: a */
        public static final a f64570a = new a(1, InterfaceC1157n0.class, "declaresDefaultValue", "declaresDefaultValue()Z", 0);

        @Override // p803oi.InterfaceC21233l
        public final Boolean invoke(InterfaceC1157n0 interfaceC1157n0) {
            InterfaceC1157n0 p8 = interfaceC1157n0;
            C19981l.m26525g(p8, "p0");
            return Boolean.valueOf(p8.mo1908z0());
        }
    }

    static {
        C18167f.m24182o("value");
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m26447a(InterfaceC1157n0 interfaceC1157n0) {
        C19981l.m26525g(interfaceC1157n0, "<this>");
        Boolean boolM1561d = C0904a.m1561d(C0354c.m568l(interfaceC1157n0), C19952a.f64567a, a.f64570a);
        C19981l.m26524f(boolM1561d, "ifAny(...)");
        return boolM1561d.booleanValue();
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC1132b m26448b(InterfaceC1132b interfaceC1132b, InterfaceC21233l interfaceC21233l) {
        C19981l.m26525g(interfaceC1132b, "<this>");
        return (InterfaceC1132b) C0904a.m1559b(C0354c.m568l(interfaceC1132b), new C0558f(7), new C19956e(new C19964F(), interfaceC21233l));
    }

    /* JADX INFO: renamed from: c */
    public static final C18164c m26449c(InterfaceC1152l interfaceC1152l) {
        C19981l.m26525g(interfaceC1152l, "<this>");
        C18165d c18165dM26454h = m26454h(interfaceC1152l);
        if (!c18165dM26454h.m24176d()) {
            c18165dM26454h = null;
        }
        if (c18165dM26454h != null) {
            return c18165dM26454h.m24178g();
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static final InterfaceC1138e m26450d(InterfaceC1436b interfaceC1436b) {
        C19981l.m26525g(interfaceC1436b, "<this>");
        InterfaceC1144h interfaceC1144hMo1235d = interfaceC1436b.getType().mo25157n0().mo1235d();
        if (interfaceC1144hMo1235d instanceof InterfaceC1138e) {
            return (InterfaceC1138e) interfaceC1144hMo1235d;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static final AbstractC0422m m26451e(InterfaceC1150k interfaceC1150k) {
        C19981l.m26525g(interfaceC1150k, "<this>");
        return m26456j(interfaceC1150k).mo1816j();
    }

    /* JADX INFO: renamed from: f */
    public static final C18163b m26452f(InterfaceC1144h interfaceC1144h) {
        InterfaceC1150k interfaceC1150kMo1223d;
        C18163b c18163bM26452f;
        if (interfaceC1144h == null || (interfaceC1150kMo1223d = interfaceC1144h.mo1223d()) == null) {
            return null;
        }
        if (interfaceC1150kMo1223d instanceof InterfaceC1113I) {
            C18164c c18164cMo1823c = ((InterfaceC1113I) interfaceC1150kMo1223d).mo1823c();
            C18167f name = interfaceC1144h.getName();
            C19981l.m26524f(name, "getName(...)");
            return new C18163b(c18164cMo1823c, name);
        }
        if (!(interfaceC1150kMo1223d instanceof InterfaceC1146i) || (c18163bM26452f = m26452f((InterfaceC1144h) interfaceC1150kMo1223d)) == null) {
            return null;
        }
        C18167f name2 = interfaceC1144h.getName();
        C19981l.m26524f(name2, "getName(...)");
        return c18163bM26452f.m24162d(name2);
    }

    /* JADX INFO: renamed from: g */
    public static final C18164c m26453g(InterfaceC1150k interfaceC1150k) {
        C19981l.m26525g(interfaceC1150k, "<this>");
        C18164c c18164cM24932h = C18789h.m24932h(interfaceC1150k);
        return c18164cM24932h != null ? c18164cM24932h : C18789h.m24931g(interfaceC1150k.mo1223d()).m24173a(interfaceC1150k.getName()).m24178g();
    }

    /* JADX INFO: renamed from: h */
    public static final C18165d m26454h(InterfaceC1150k interfaceC1150k) {
        C19981l.m26525g(interfaceC1150k, "<this>");
        C18165d c18165dM24931g = C18789h.m24931g(interfaceC1150k);
        C19981l.m26524f(c18165dM24931g, "getFqName(...)");
        return c18165dM24931g;
    }

    /* JADX INFO: renamed from: i */
    public static final AbstractC23843g.a m26455i(InterfaceC1108D interfaceC1108D) {
        C19981l.m26525g(interfaceC1108D, "<this>");
        return AbstractC23843g.a.f79670a;
    }

    /* JADX INFO: renamed from: j */
    public static final InterfaceC1108D m26456j(InterfaceC1150k interfaceC1150k) {
        C19981l.m26525g(interfaceC1150k, "<this>");
        InterfaceC1108D interfaceC1108DM24928d = C18789h.m24928d(interfaceC1150k);
        C19981l.m26524f(interfaceC1108DM24928d, "getContainingModule(...)");
        return interfaceC1108DM24928d;
    }

    /* JADX INFO: renamed from: k */
    public static final InterfaceC1132b m26457k(InterfaceC1132b interfaceC1132b) {
        C19981l.m26525g(interfaceC1132b, "<this>");
        if (!(interfaceC1132b instanceof InterfaceC1123T)) {
            return interfaceC1132b;
        }
        InterfaceC1124U interfaceC1124UMo1843V = ((InterfaceC1123T) interfaceC1132b).mo1843V();
        C19981l.m26524f(interfaceC1124UMo1843V, "getCorrespondingProperty(...)");
        return interfaceC1124UMo1843V;
    }

    /* JADX INFO: renamed from: l */
    public static final C1457f m26458l(InterfaceC1132b interfaceC1132b) {
        C19981l.m26525g(interfaceC1132b, "<this>");
        InterfaceC1460i interfaceC1460iM14352L = C10075n.m14352L(new InterfaceC1132b[]{interfaceC1132b});
        Collection<? extends InterfaceC1132b> collectionMo1857k = interfaceC1132b.mo1857k();
        C19981l.m26524f(collectionMo1857k, "getOverriddenDescriptors(...)");
        return C1471t.m2518J(interfaceC1460iM14352L, new C1457f(C10083v.m14430Q(collectionMo1857k), new C19954c(), C1470s.f4524a));
    }
}
