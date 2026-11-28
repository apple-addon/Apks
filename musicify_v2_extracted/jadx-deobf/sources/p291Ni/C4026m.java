package p291Ni;

import bi.C10075n;
import bi.C10076o;
import bi.C10083v;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p100Ec.C1058a;
import p106Ei.InterfaceC1130a;
import p106Ei.InterfaceC1131a0;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1143g0;
import p106Ei.InterfaceC1157n0;
import p128Fj.C1457f;
import p128Fj.C1467p;
import p128Fj.C1471t;
import p128Fj.C1475x;
import p128Fj.InterfaceC1460i;
import p168Hi.C1998W;
import p333Pi.C4672e;
import p395Si.C6214g;
import p395Si.C6216i;
import p659gj.C18793l;
import p659gj.InterfaceC18790i;
import p903uj.AbstractC23607z;
import p903uj.C23586k0;

/* JADX INFO: renamed from: Ni.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4026m implements InterfaceC18790i {

    /* JADX INFO: renamed from: Ni.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f13695a;

        static {
            int[] iArr = new int[C18793l.c.a.values().length];
            try {
                iArr[C18793l.c.a.OVERRIDABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f13695a = iArr;
        }
    }

    @Override // p659gj.InterfaceC18790i
    /* JADX INFO: renamed from: a */
    public final InterfaceC18790i.a mo6109a() {
        return InterfaceC18790i.a.SUCCESS_ONLY;
    }

    @Override // p659gj.InterfaceC18790i
    /* JADX INFO: renamed from: b */
    public final InterfaceC18790i.b mo6110b(InterfaceC1130a superDescriptor, InterfaceC1130a subDescriptor, InterfaceC1138e interfaceC1138e) {
        C19981l.m26525g(superDescriptor, "superDescriptor");
        C19981l.m26525g(subDescriptor, "subDescriptor");
        if (subDescriptor instanceof C4672e) {
            C4672e c4672e = (C4672e) subDescriptor;
            if (c4672e.getTypeParameters().isEmpty()) {
                C18793l.c cVarM24961i = C18793l.m24961i(superDescriptor, subDescriptor);
                if ((cVarM24961i != null ? cVarM24961i.m24977b() : null) != null) {
                    return InterfaceC18790i.b.UNKNOWN;
                }
                List<InterfaceC1157n0> listMo1855g = c4672e.mo1855g();
                C19981l.m26524f(listMo1855g, "getValueParameters(...)");
                C1475x c1475xM2516H = C1471t.m2516H(C10083v.m14430Q(listMo1855g), C4025l.f13694a);
                AbstractC23607z abstractC23607z = c4672e.f6408g;
                C19981l.m26522d(abstractC23607z);
                C1457f c1457fM2519K = C1471t.m2519K(c1475xM2516H, abstractC23607z);
                C1998W c1998w = c4672e.f6410j;
                C1457f.a aVar = new C1457f.a(C1467p.m2506v(C10075n.m14352L(new InterfaceC1460i[]{c1457fM2519K, C10083v.m14430Q(C10076o.m14391u(c1998w != null ? c1998w.getType() : null))}), new C1058a(1)));
                while (aVar.hasNext()) {
                    AbstractC23607z abstractC23607z2 = (AbstractC23607z) aVar.next();
                    if (!abstractC23607z2.mo25158y().isEmpty() && !(abstractC23607z2.mo29958K0() instanceof C6216i)) {
                        return InterfaceC18790i.b.UNKNOWN;
                    }
                }
                InterfaceC1130a interfaceC1130aMo1847b = superDescriptor.mo1847b(C23586k0.m29936e(new C6214g()));
                if (interfaceC1130aMo1847b == null) {
                    return InterfaceC18790i.b.UNKNOWN;
                }
                if (interfaceC1130aMo1847b instanceof InterfaceC1131a0) {
                    InterfaceC1131a0 interfaceC1131a0 = (InterfaceC1131a0) interfaceC1130aMo1847b;
                    List<InterfaceC1143g0> typeParameters = interfaceC1131a0.getTypeParameters();
                    C19981l.m26524f(typeParameters, "getTypeParameters(...)");
                    if (!typeParameters.isEmpty()) {
                        interfaceC1130aMo1847b = interfaceC1131a0.mo1969F0().mo1974d().build();
                        C19981l.m26522d(interfaceC1130aMo1847b);
                    }
                }
                C18793l.c.a aVarM24977b = C18793l.f60437e.m24973n(interfaceC1130aMo1847b, subDescriptor, false).m24977b();
                C19981l.m26524f(aVarM24977b, "getResult(...)");
                return a.f13695a[aVarM24977b.ordinal()] == 1 ? InterfaceC18790i.b.OVERRIDABLE : InterfaceC18790i.b.UNKNOWN;
            }
        }
        return InterfaceC18790i.b.UNKNOWN;
    }
}
