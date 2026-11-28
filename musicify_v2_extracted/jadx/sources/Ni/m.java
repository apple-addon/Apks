package Ni;

import Ei.InterfaceC1068a;
import Ei.InterfaceC1072e;
import Ei.a0;
import Ei.g0;
import Ei.n0;
import Hi.W;
import java.util.List;
import p426uj.AbstractC6333z;
import p426uj.k0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m implements p151gj.i {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f13521a;

        static {
            int[] iArr = new int[gj.l.c.a.values().length];
            try {
                iArr[gj.l.c.a.OVERRIDABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f13521a = iArr;
        }
    }

    @Override // p151gj.i
    public final gj.i.a a() {
        return gj.i.a.SUCCESS_ONLY;
    }

    @Override // p151gj.i
    public final gj.i.b b(InterfaceC1068a superDescriptor, InterfaceC1068a subDescriptor, InterfaceC1072e interfaceC1072e) {
        kotlin.jvm.internal.l.g(superDescriptor, "superDescriptor");
        kotlin.jvm.internal.l.g(subDescriptor, "subDescriptor");
        if (subDescriptor instanceof Pi.e) {
            Pi.e eVar = (Pi.e) subDescriptor;
            if (eVar.getTypeParameters().isEmpty()) {
                gj.l.c cVarI = p151gj.l.i(superDescriptor, subDescriptor);
                if ((cVarI != null ? cVarI.b() : null) != null) {
                    return gj.i.b.UNKNOWN;
                }
                List<n0> listG = eVar.g();
                kotlin.jvm.internal.l.f(listG, "getValueParameters(...)");
                Fj.x xVarH = Fj.t.H(p042bi.v.Q(listG), C1686l.f13520a);
                AbstractC6333z abstractC6333z = eVar.f6354g;
                kotlin.jvm.internal.l.d(abstractC6333z);
                Fj.f fVarK = Fj.t.K(xVarH, abstractC6333z);
                W w = eVar.f6356j;
                Fj.f.a aVar = new Fj.f.a(Fj.p.v(p042bi.n.L(new Fj.i[]{fVarK, p042bi.v.Q(p042bi.o.u(w != null ? w.getType() : null))}), new Ec.a(1)));
                while (aVar.hasNext()) {
                    AbstractC6333z abstractC6333z2 = (AbstractC6333z) aVar.next();
                    if (!abstractC6333z2.y().isEmpty() && !(abstractC6333z2.K0() instanceof Si.i)) {
                        return gj.i.b.UNKNOWN;
                    }
                }
                InterfaceC1068a interfaceC1068aB = superDescriptor.b(k0.e(new Si.g()));
                if (interfaceC1068aB == null) {
                    return gj.i.b.UNKNOWN;
                }
                if (interfaceC1068aB instanceof a0) {
                    a0 a0Var = (a0) interfaceC1068aB;
                    List<g0> typeParameters = a0Var.getTypeParameters();
                    kotlin.jvm.internal.l.f(typeParameters, "getTypeParameters(...)");
                    if (!typeParameters.isEmpty()) {
                        interfaceC1068aB = a0Var.F0().d().build();
                        kotlin.jvm.internal.l.d(interfaceC1068aB);
                    }
                }
                gj.l.c.a aVarB = p151gj.l.f58877e.n(interfaceC1068aB, subDescriptor, false).b();
                kotlin.jvm.internal.l.f(aVarB, "getResult(...)");
                return a.f13521a[aVarB.ordinal()] == 1 ? gj.i.b.OVERRIDABLE : gj.i.b.UNKNOWN;
            }
        }
        return gj.i.b.UNKNOWN;
    }
}
